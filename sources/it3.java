// default package

import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class it3 implements xs3, sn5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ it3(int i, Object obj, boolean z) {
        this.c = obj;
        this.a = i;
        this.b = z;
    }

    @Override // sn5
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
    @Override // xs3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, long j, float[] fArr) {
        String str;
        qt3 qt3Var = (qt3) this.c;
        int i2 = this.a;
        boolean z = this.b;
        if (qt3Var.i || i2 != qt3Var.s) {
            return;
        }
        if (fArr != null && DictationAsr.O()) {
            qt3Var.d.f(DictationLid.d, fArr, i);
        }
        ys3 n = DictationLid.n(Math.min(0.6f, DictationLid.i(i)), fArr);
        re3 re3Var = null;
        boolean z2 = false;
        if (n != null && n.c) {
            boolean z3 = qt3Var.u;
            String str2 = n.a;
            re3 re3Var2 = qt3Var.m;
            re3 o0 = z3 ? DictationAsr.o0(str2, re3Var2) : DictationAsr.p0(str2, re3Var2, false);
            if (o0 != null) {
                if (n.b >= 0.6f && (str = n.a) != null && !str.equals(ep7.e1().getString("tinylid_lang", null))) {
                    ep7.e1().edit().putString("tinylid_lang", str).apply();
                }
                qt3Var.n(n.a);
            }
            re3Var = o0;
        } else if (!z && n != null && (!"other".equals(n.a) || n.b < 0.6f)) {
            re3 m0 = DictationAsr.m0(qt3Var.m, fArr, DictationLid.d);
            re3Var = (m0 == null || DictationAsr.F() || ((String) m0.c).indexOf(44) < 0) ? m0 : new re3(m0.b, (Object) m0.q(), m0.d, (byte) 4);
            if (re3Var != null) {
                qt3Var.n(re3Var.q());
            }
        }
        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop");
        sb.append(z ? y40.k(new StringBuilder(" (recheck of "), qt3Var.H, ")") : "");
        sb.append(": tinylid ");
        sb.append(i);
        sb.append(" ms speech in ");
        sb.append(j);
        sb.append(" ms: ");
        sb.append(n);
        sb.append(" → ");
        sb.append(re3Var != null ? re3Var : "-");
        pj4.b(sb.toString());
        if (n != null && "other".equals(n.a) && n.b >= 0.6f) {
            z2 = true;
        }
        if (re3Var != null) {
            if (qt3Var.u) {
                yr3 yr3Var = (yr3) re3Var.b;
                re3 re3Var3 = qt3Var.m;
                if (yr3Var == ((yr3) re3Var3.b)) {
                }
                qt3Var.j(re3Var);
                return;
            }
        }
        if (qt3Var.u || z2) {
            qt3Var.e();
            return;
        }
        re3 h = qt3Var.h();
        if (h == null) {
            qt3Var.e();
        } else {
            qt3Var.n(h.q());
            qt3Var.j(h);
        }
    }
}
