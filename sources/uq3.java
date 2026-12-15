// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uq3 implements jq3, xi5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uq3(int i, Object obj, boolean z) {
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
    @Override // jq3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float[] fArr, long j, int i) {
        String str;
        cr3 cr3Var = (cr3) this.c;
        int i2 = this.a;
        boolean z = this.b;
        if (cr3Var.i || i2 != cr3Var.s) {
            return;
        }
        if (fArr != null && DictationAsr.O()) {
            cr3Var.d.d(DictationLid.d, fArr, i);
        }
        kq3 n = DictationLid.n(Math.min(0.6f, DictationLid.i(i)), fArr);
        lp3 lp3Var = null;
        byte b = 0;
        if (n != null && n.c) {
            boolean z2 = cr3Var.u;
            String str2 = n.a;
            lp3 lp3Var2 = cr3Var.m;
            lp3 o0 = z2 ? DictationAsr.o0(str2, lp3Var2) : DictationAsr.p0(str2, lp3Var2, false);
            if (o0 != null) {
                if (n.b >= 0.6f && (str = n.a) != null && !str.equals(mj7.e1().getString("tinylid_lang", null))) {
                    mj7.e1().edit().putString("tinylid_lang", str).apply();
                }
                cr3Var.n(n.a);
            }
            lp3Var = o0;
        } else if (!z && n != null && (!"other".equals(n.a) || n.b < 0.6f)) {
            lp3 m0 = DictationAsr.m0(cr3Var.m, fArr, DictationLid.d);
            lp3Var = (m0 == null || DictationAsr.F() || ((String) m0.c).indexOf(44) < 0) ? m0 : new lp3((jp3) m0.b, m0.s(), (List) m0.d, b);
            if (lp3Var != null) {
                cr3Var.n(lp3Var.s());
            }
        }
        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop");
        sb.append(z ? o40.l(new StringBuilder(" (recheck of "), cr3Var.H, ")") : "");
        sb.append(": tinylid ");
        sb.append(i);
        sb.append(" ms speech in ");
        sb.append(j);
        sb.append(" ms: ");
        sb.append(n);
        sb.append(" → ");
        sb.append(lp3Var != null ? lp3Var : "-");
        cg4.b(sb.toString());
        if (n != null && "other".equals(n.a) && n.b >= 0.6f) {
            b = 1;
        }
        if (lp3Var != null) {
            if (cr3Var.u) {
                jp3 jp3Var = (jp3) lp3Var.b;
                lp3 lp3Var3 = cr3Var.m;
                if (jp3Var == ((jp3) lp3Var3.b)) {
                }
                cr3Var.j(lp3Var);
                return;
            }
        }
        if (cr3Var.u || b != 0) {
            cr3Var.e();
            return;
        }
        lp3 h = cr3Var.h();
        if (h == null) {
            cr3Var.e();
        } else {
            cr3Var.n(h.s());
            cr3Var.j(h);
        }
    }

    @Override // xi5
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
