// default package

import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu3 implements eu3, zo5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pu3(int i, Object obj, boolean z) {
        this.c = obj;
        this.a = i;
        this.b = z;
    }

    @Override // zo5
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
    @Override // eu3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, long j, float[] fArr) {
        String str;
        xu3 xu3Var = (xu3) this.c;
        int i2 = this.a;
        boolean z = this.b;
        if (xu3Var.i || i2 != xu3Var.s) {
            return;
        }
        if (fArr != null && DictationAsr.Y()) {
            xu3Var.d.f(DictationLid.d, fArr, i);
        }
        fu3 n = DictationLid.n(Math.min(0.6f, DictationLid.i(i)), fArr);
        b73 b73Var = null;
        boolean z2 = false;
        if (n != null && n.c) {
            boolean z3 = xu3Var.u;
            String str2 = n.a;
            b73 b73Var2 = xu3Var.m;
            b73 z0 = z3 ? DictationAsr.z0(str2, b73Var2) : DictationAsr.A0(str2, b73Var2, false);
            if (z0 != null) {
                if (n.b >= 0.6f && (str = n.a) != null && !str.equals(pq7.f1().getString("tinylid_lang", null))) {
                    pq7.f1().edit().putString("tinylid_lang", str).apply();
                }
                xu3Var.n(n.a);
            }
            b73Var = z0;
        } else if (!z && n != null && (!"other".equals(n.a) || n.b < 0.6f)) {
            b73 x0 = DictationAsr.x0(xu3Var.m, fArr, DictationLid.d);
            b73Var = (x0 == null || DictationAsr.P() || ((String) x0.c).indexOf(44) < 0) ? x0 : new b73(x0.b, (Object) x0.o(), x0.d, (byte) 5);
            if (b73Var != null) {
                xu3Var.n(b73Var.o());
            }
        }
        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop");
        sb.append(z ? y50.k(new StringBuilder(" (recheck of "), xu3Var.H, ")") : "");
        sb.append(": tinylid ");
        sb.append(i);
        sb.append(" ms speech in ");
        sb.append(j);
        sb.append(" ms: ");
        sb.append(n);
        sb.append(" → ");
        sb.append(b73Var != null ? b73Var : "-");
        tk4.b(sb.toString());
        if (n != null && "other".equals(n.a) && n.b >= 0.6f) {
            z2 = true;
        }
        if (b73Var != null) {
            if (xu3Var.u) {
                ft3 ft3Var = (ft3) b73Var.b;
                b73 b73Var3 = xu3Var.m;
                if (ft3Var == ((ft3) b73Var3.b)) {
                }
                xu3Var.j(b73Var);
                return;
            }
        }
        if (xu3Var.u || z2) {
            xu3Var.e();
            return;
        }
        b73 h = xu3Var.h();
        if (h == null) {
            xu3Var.e();
        } else {
            xu3Var.n(h.o());
            xu3Var.j(h);
        }
    }
}
