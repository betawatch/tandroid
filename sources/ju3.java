// default package

import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ju3 implements yt3, qo5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ju3(int i, Object obj, boolean z) {
        this.c = obj;
        this.a = i;
        this.b = z;
    }

    @Override // qo5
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
    @Override // yt3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i, long j, float[] fArr) {
        String str;
        ru3 ru3Var = (ru3) this.c;
        int i2 = this.a;
        boolean z = this.b;
        if (ru3Var.i || i2 != ru3Var.s) {
            return;
        }
        if (fArr != null && DictationAsr.Y()) {
            ru3Var.d.f(DictationLid.d, fArr, i);
        }
        zt3 n = DictationLid.n(Math.min(0.6f, DictationLid.i(i)), fArr);
        t63 t63Var = null;
        boolean z2 = false;
        if (n != null && n.c) {
            boolean z3 = ru3Var.u;
            String str2 = n.a;
            t63 t63Var2 = ru3Var.m;
            t63 z0 = z3 ? DictationAsr.z0(str2, t63Var2) : DictationAsr.A0(str2, t63Var2, false);
            if (z0 != null) {
                if (n.b >= 0.6f && (str = n.a) != null && !str.equals(kq7.g1().getString("tinylid_lang", null))) {
                    kq7.g1().edit().putString("tinylid_lang", str).apply();
                }
                ru3Var.n(n.a);
            }
            t63Var = z0;
        } else if (!z && n != null && (!"other".equals(n.a) || n.b < 0.6f)) {
            t63 x0 = DictationAsr.x0(ru3Var.m, fArr, DictationLid.d);
            t63Var = (x0 == null || DictationAsr.P() || ((String) x0.c).indexOf(44) < 0) ? x0 : new t63(x0.b, (Object) x0.o(), x0.d, (byte) 5);
            if (t63Var != null) {
                ru3Var.n(t63Var.o());
            }
        }
        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop");
        sb.append(z ? w50.k(new StringBuilder(" (recheck of "), ru3Var.H, ")") : "");
        sb.append(": tinylid ");
        sb.append(i);
        sb.append(" ms speech in ");
        sb.append(j);
        sb.append(" ms: ");
        sb.append(n);
        sb.append(" → ");
        sb.append(t63Var != null ? t63Var : "-");
        mk4.b(sb.toString());
        if (n != null && "other".equals(n.a) && n.b >= 0.6f) {
            z2 = true;
        }
        if (t63Var != null) {
            if (ru3Var.u) {
                ys3 ys3Var = (ys3) t63Var.b;
                t63 t63Var3 = ru3Var.m;
                if (ys3Var == ((ys3) t63Var3.b)) {
                }
                ru3Var.j(t63Var);
                return;
            }
        }
        if (ru3Var.u || z2) {
            ru3Var.e();
            return;
        }
        t63 h = ru3Var.h();
        if (h == null) {
            ru3Var.e();
        } else {
            ru3Var.n(h.o());
            ru3Var.j(h);
        }
    }
}
