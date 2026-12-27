// default package

import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iu3 implements xt3, oo5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iu3(int i, Object obj, boolean z) {
        this.c = obj;
        this.a = i;
        this.b = z;
    }

    @Override // oo5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.c;
        boolean[] zArr = privacyControlActivity.J;
        int i = privacyControlActivity.Y;
        int i2 = this.a;
        boolean z3 = this.b;
        int i3 = 0;
        if (i2 == i) {
            privacyControlActivity.M = arrayList;
            zArr[privacyControlActivity.N] = z3 && z2;
            while (i3 < privacyControlActivity.M.size()) {
                privacyControlActivity.L.remove(privacyControlActivity.M.get(i3));
                i3++;
            }
        } else {
            boolean[] zArr2 = privacyControlActivity.I;
            byte b = privacyControlActivity.N;
            zArr2[b == 2 ? (char) 0 : (char) 1] = z;
            zArr[b] = z3 && z2;
            privacyControlActivity.L = arrayList;
            while (i3 < privacyControlActivity.L.size()) {
                privacyControlActivity.M.remove(privacyControlActivity.L.get(i3));
                i3++;
            }
        }
        privacyControlActivity.W0();
        privacyControlActivity.a.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x012a, code lost:
    
        if (r10 >= 1000) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0145, code lost:
    
        if (((java.lang.String) r3.c).equals((java.lang.String) r10.c) != false) goto L71;
     */
    @Override // xt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, long j, float[] fArr) {
        String str;
        qu3 qu3Var = (qu3) this.c;
        int i2 = this.a;
        boolean z = this.b;
        if (qu3Var.i || i2 != qu3Var.s) {
            return;
        }
        if (fArr != null && DictationAsr.Y()) {
            qu3Var.d.f(DictationLid.d, fArr, i);
        }
        yt3 n = DictationLid.n(Math.min(0.6f, DictationLid.i(i)), fArr);
        s63 s63Var = null;
        boolean z2 = false;
        if (n != null && n.c) {
            boolean z3 = qu3Var.u;
            String str2 = n.a;
            s63 s63Var2 = qu3Var.m;
            s63 z0 = z3 ? DictationAsr.z0(str2, s63Var2) : DictationAsr.A0(str2, s63Var2, false);
            if (z0 != null) {
                if (n.b >= 0.6f && (str = n.a) != null && !str.equals(wp7.g1().getString("tinylid_lang", null))) {
                    wp7.g1().edit().putString("tinylid_lang", str).apply();
                }
                qu3Var.n(n.a);
            }
            s63Var = z0;
        } else if (!z && n != null && (!"other".equals(n.a) || n.b < 0.6f)) {
            s63 x0 = DictationAsr.x0(qu3Var.m, fArr, DictationLid.d);
            s63Var = (x0 == null || DictationAsr.P() || ((String) x0.c).indexOf(44) < 0) ? x0 : new s63(x0.b, (Object) x0.o(), x0.d, (byte) 5);
            if (s63Var != null) {
                qu3Var.n(s63Var.o());
            }
        }
        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop");
        sb.append(z ? w50.k(new StringBuilder(" (recheck of "), qu3Var.H, ")") : "");
        sb.append(": tinylid ");
        sb.append(i);
        sb.append(" ms speech in ");
        sb.append(j);
        sb.append(" ms: ");
        sb.append(n);
        sb.append(" → ");
        sb.append(s63Var != null ? s63Var : "-");
        lk4.b(sb.toString());
        if (n != null && "other".equals(n.a) && n.b >= 0.6f) {
            z2 = true;
        }
        if (s63Var != null) {
            if (qu3Var.u) {
                xs3 xs3Var = (xs3) s63Var.b;
                s63 s63Var3 = qu3Var.m;
                if (xs3Var == ((xs3) s63Var3.b)) {
                }
                qu3Var.j(s63Var);
                return;
            }
        }
        if (qu3Var.u || z2) {
            qu3Var.e();
            return;
        }
        s63 h = qu3Var.h();
        if (h == null) {
            qu3Var.e();
        } else {
            qu3Var.n(h.o());
            qu3Var.j(h);
        }
    }
}
