// default package

import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq3 implements gq3, ui5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rq3(int i, Object obj, boolean z) {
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
    @Override // gq3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float[] fArr, long j, int i) {
        String str;
        zq3 zq3Var = (zq3) this.c;
        int i2 = this.a;
        boolean z = this.b;
        if (zq3Var.i || i2 != zq3Var.s) {
            return;
        }
        if (fArr != null && DictationAsr.M()) {
            zq3Var.d.d(DictationLid.d, fArr, i);
        }
        hq3 l = DictationLid.l(Math.min(0.6f, DictationLid.h(i)), fArr);
        jp3 jp3Var = null;
        byte b = 0;
        if (l != null && l.c) {
            boolean z2 = zq3Var.u;
            String str2 = l.a;
            jp3 jp3Var2 = zq3Var.m;
            jp3 l0 = z2 ? DictationAsr.l0(str2, jp3Var2) : DictationAsr.m0(str2, jp3Var2, false);
            if (l0 != null) {
                if (l.b >= 0.6f && (str = l.a) != null && !str.equals(ij7.e1().getString("tinylid_lang", null))) {
                    ij7.e1().edit().putString("tinylid_lang", str).apply();
                }
                zq3Var.n(l.a);
            }
            jp3Var = l0;
        } else if (!z && l != null && (!"other".equals(l.a) || l.b < 0.6f)) {
            jp3 j0 = DictationAsr.j0(DictationLid.d, fArr, zq3Var.m);
            jp3Var = (j0 == null || DictationAsr.D() || ((String) j0.c).indexOf(44) < 0) ? j0 : new jp3((hp3) j0.b, j0.s(), (ArrayList) j0.d, b);
            if (jp3Var != null) {
                zq3Var.n(jp3Var.s());
            }
        }
        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop");
        sb.append(z ? o40.l(new StringBuilder(" (recheck of "), zq3Var.H, ")") : "");
        sb.append(": tinylid ");
        sb.append(i);
        sb.append(" ms speech in ");
        sb.append(j);
        sb.append(" ms: ");
        sb.append(l);
        sb.append(" → ");
        sb.append(jp3Var != null ? jp3Var : "-");
        zf4.b(sb.toString());
        if (l != null && "other".equals(l.a) && l.b >= 0.6f) {
            b = 1;
        }
        if (jp3Var != null) {
            if (zq3Var.u) {
                hp3 hp3Var = (hp3) jp3Var.b;
                jp3 jp3Var3 = zq3Var.m;
                if (hp3Var == ((hp3) jp3Var3.b)) {
                }
                zq3Var.j(jp3Var);
                return;
            }
        }
        if (zq3Var.u || b != 0) {
            zq3Var.e();
            return;
        }
        jp3 h = zq3Var.h();
        if (h == null) {
            zq3Var.e();
        } else {
            zq3Var.n(h.s());
            zq3Var.j(h);
        }
    }

    @Override // ui5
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
