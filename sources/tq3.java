// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tq3 implements iq3, wi5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tq3(int i, Object obj, boolean z) {
        this.c = obj;
        this.a = i;
        this.b = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0129, code lost:
    
        if (r13 >= 1000) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0144, code lost:
    
        if (((java.lang.String) r3.c).equals((java.lang.String) r10.c) != false) goto L71;
     */
    @Override // iq3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float[] fArr, long j, int i) {
        String str;
        br3 br3Var = (br3) this.c;
        int i2 = this.a;
        boolean z = this.b;
        if (br3Var.i || i2 != br3Var.s) {
            return;
        }
        if (fArr != null && DictationAsr.N()) {
            br3Var.d.d(DictationLid.d, fArr, i);
        }
        jq3 l = DictationLid.l(Math.min(0.6f, DictationLid.h(i)), fArr);
        lp3 lp3Var = null;
        byte b = 0;
        if (l != null && l.c) {
            boolean z2 = br3Var.u;
            String str2 = l.a;
            lp3 lp3Var2 = br3Var.m;
            lp3 n0 = z2 ? DictationAsr.n0(str2, lp3Var2) : DictationAsr.o0(str2, lp3Var2, false);
            if (n0 != null) {
                if (l.b >= 0.6f && (str = l.a) != null && !str.equals(lj7.e1().getString("tinylid_lang", null))) {
                    lj7.e1().edit().putString("tinylid_lang", str).apply();
                }
                br3Var.n(l.a);
            }
            lp3Var = n0;
        } else if (!z && l != null && (!"other".equals(l.a) || l.b < 0.6f)) {
            lp3 l0 = DictationAsr.l0(br3Var.m, fArr, DictationLid.d);
            lp3Var = (l0 == null || DictationAsr.E() || ((String) l0.c).indexOf(44) < 0) ? l0 : new lp3((jp3) l0.b, l0.s(), (List) l0.d, b);
            if (lp3Var != null) {
                br3Var.n(lp3Var.s());
            }
        }
        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop");
        sb.append(z ? o40.l(new StringBuilder(" (recheck of "), br3Var.H, ")") : "");
        sb.append(": tinylid ");
        sb.append(i);
        sb.append(" ms speech in ");
        sb.append(j);
        sb.append(" ms: ");
        sb.append(l);
        sb.append(" → ");
        sb.append(lp3Var != null ? lp3Var : "-");
        bg4.b(sb.toString());
        if (l != null && "other".equals(l.a) && l.b >= 0.6f) {
            b = 1;
        }
        if (lp3Var != null) {
            if (br3Var.u) {
                jp3 jp3Var = (jp3) lp3Var.b;
                lp3 lp3Var3 = br3Var.m;
                if (jp3Var == ((jp3) lp3Var3.b)) {
                }
                br3Var.j(lp3Var);
                return;
            }
        }
        if (br3Var.u || b != 0) {
            br3Var.e();
            return;
        }
        lp3 h = br3Var.h();
        if (h == null) {
            br3Var.e();
        } else {
            br3Var.n(h.s());
            br3Var.j(h);
        }
    }

    @Override // wi5
    public final void b(ArrayList arrayList, boolean z, boolean z2) {
        PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.c;
        boolean[] zArr = privacyControlActivity.G;
        int i = privacyControlActivity.V;
        int i2 = this.a;
        boolean z3 = this.b;
        int i3 = 0;
        if (i2 == i) {
            privacyControlActivity.J = arrayList;
            zArr[privacyControlActivity.K] = z3 && z2;
            while (i3 < privacyControlActivity.J.size()) {
                privacyControlActivity.I.remove(privacyControlActivity.J.get(i3));
                i3++;
            }
        } else {
            boolean[] zArr2 = privacyControlActivity.F;
            byte b = privacyControlActivity.K;
            zArr2[b == 2 ? (char) 0 : (char) 1] = z;
            zArr[b] = z3 && z2;
            privacyControlActivity.I = arrayList;
            while (i3 < privacyControlActivity.I.size()) {
                privacyControlActivity.J.remove(privacyControlActivity.I.get(i3));
                i3++;
            }
        }
        privacyControlActivity.P0();
        privacyControlActivity.a.f();
    }
}
