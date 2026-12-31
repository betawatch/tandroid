// default package

import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tp3 implements ip3, hg5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tp3(int i, Object obj, boolean z) {
        this.c = obj;
        this.a = i;
        this.b = z;
    }

    @Override // hg5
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
    @Override // ip3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, long j, float[] fArr) {
        String str;
        bq3 bq3Var = (bq3) this.c;
        int i2 = this.a;
        boolean z = this.b;
        if (bq3Var.i || i2 != bq3Var.s) {
            return;
        }
        if (fArr != null && DictationAsr.Y()) {
            bq3Var.d.g(DictationLid.d, fArr, i);
        }
        jp3 n = DictationLid.n(Math.min(0.6f, DictationLid.i(i)), fArr);
        oh2 oh2Var = null;
        boolean z2 = false;
        if (n != null && n.c) {
            boolean z3 = bq3Var.u;
            String str2 = n.a;
            oh2 oh2Var2 = bq3Var.m;
            oh2 z0 = z3 ? DictationAsr.z0(str2, oh2Var2) : DictationAsr.A0(str2, oh2Var2, false);
            if (z0 != null) {
                if (n.b >= 0.6f && (str = n.a) != null && !str.equals(gg7.g1().getString("tinylid_lang", null))) {
                    gg7.g1().edit().putString("tinylid_lang", str).apply();
                }
                bq3Var.n(n.a);
            }
            oh2Var = z0;
        } else if (!z && n != null && (!"other".equals(n.a) || n.b < 0.6f)) {
            oh2 x0 = DictationAsr.x0(bq3Var.m, fArr, DictationLid.d);
            oh2Var = (x0 == null || DictationAsr.P() || ((String) x0.c).indexOf(44) < 0) ? x0 : new oh2(x0.b, (Object) x0.o(), x0.d, (byte) 10);
            if (oh2Var != null) {
                bq3Var.n(oh2Var.o());
            }
        }
        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop");
        sb.append(z ? c50.k(new StringBuilder(" (recheck of "), bq3Var.H, ")") : "");
        sb.append(": tinylid ");
        sb.append(i);
        sb.append(" ms speech in ");
        sb.append(j);
        sb.append(" ms: ");
        sb.append(n);
        sb.append(" → ");
        sb.append(oh2Var != null ? oh2Var : "-");
        qe4.b(sb.toString());
        if (n != null && "other".equals(n.a) && n.b >= 0.6f) {
            z2 = true;
        }
        if (oh2Var != null) {
            if (bq3Var.u) {
                io3 io3Var = (io3) oh2Var.b;
                oh2 oh2Var3 = bq3Var.m;
                if (io3Var == ((io3) oh2Var3.b)) {
                }
                bq3Var.j(oh2Var);
                return;
            }
        }
        if (bq3Var.u || z2) {
            bq3Var.e();
            return;
        }
        oh2 h = bq3Var.h();
        if (h == null) {
            bq3Var.e();
        } else {
            bq3Var.n(h.o());
            bq3Var.j(h);
        }
    }
}
