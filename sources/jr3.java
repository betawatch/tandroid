// default package

import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jr3 implements yq3, gj5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jr3(int i, Object obj, boolean z) {
        this.c = obj;
        this.a = i;
        this.b = z;
    }

    @Override // gj5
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

    /* JADX WARN: Code restructure failed: missing block: B:43:0x012b, code lost:
    
        if (r10 >= 1000) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0146, code lost:
    
        if (((java.lang.String) r3.c).equals((java.lang.String) r10.c) != false) goto L71;
     */
    @Override // yq3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, long j, float[] fArr) {
        String str;
        rr3 rr3Var = (rr3) this.c;
        int i2 = this.a;
        boolean z = this.b;
        if (rr3Var.i || i2 != rr3Var.s) {
            return;
        }
        if (fArr != null && DictationAsr.Y()) {
            rr3Var.d.i(DictationLid.d, fArr, i);
        }
        zq3 n = DictationLid.n(Math.min(0.6f, DictationLid.i(i)), fArr);
        cl2 cl2Var = null;
        boolean z2 = false;
        if (n != null && n.c) {
            boolean z3 = rr3Var.u;
            String str2 = n.a;
            cl2 cl2Var2 = rr3Var.m;
            cl2 z0 = z3 ? DictationAsr.z0(str2, cl2Var2) : DictationAsr.A0(str2, cl2Var2, false);
            if (z0 != null) {
                if (n.b >= 0.6f && (str = n.a) != null && !str.equals(mk7.g1().getString("tinylid_lang", null))) {
                    mk7.g1().edit().putString("tinylid_lang", str).apply();
                }
                rr3Var.n(n.a);
            }
            cl2Var = z0;
        } else if (!z && n != null && (!"other".equals(n.a) || n.b < 0.6f)) {
            cl2 x0 = DictationAsr.x0(rr3Var.m, fArr, DictationLid.d);
            cl2Var = (x0 == null || DictationAsr.P() || ((String) x0.c).indexOf(44) < 0) ? x0 : new cl2(x0.b, (Object) x0.o(), x0.d, (byte) 8);
            if (cl2Var != null) {
                rr3Var.n(cl2Var.o());
            }
        }
        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop");
        sb.append(z ? h50.k(new StringBuilder(" (recheck of "), rr3Var.H, ")") : "");
        sb.append(": tinylid ");
        sb.append(i);
        sb.append(" ms speech in ");
        sb.append(j);
        sb.append(" ms: ");
        sb.append(n);
        sb.append(" → ");
        sb.append(cl2Var != null ? cl2Var : "-");
        ug4.b(sb.toString());
        if (n != null && "other".equals(n.a) && n.b >= 0.6f) {
            z2 = true;
        }
        if (cl2Var != null) {
            if (rr3Var.u) {
                yp3 yp3Var = (yp3) cl2Var.b;
                cl2 cl2Var3 = rr3Var.m;
                if (yp3Var == ((yp3) cl2Var3.b)) {
                }
                rr3Var.j(cl2Var);
                return;
            }
        }
        if (rr3Var.u || z2) {
            rr3Var.e();
            return;
        }
        cl2 h = rr3Var.h();
        if (h == null) {
            rr3Var.e();
        } else {
            rr3Var.n(h.o());
            rr3Var.j(h);
        }
    }
}
