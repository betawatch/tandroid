// default package

import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir3 implements xq3, ej5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ir3(int i, Object obj, boolean z) {
        this.c = obj;
        this.a = i;
        this.b = z;
    }

    @Override // ej5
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
    @Override // xq3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, long j, float[] fArr) {
        String str;
        qr3 qr3Var = (qr3) this.c;
        int i2 = this.a;
        boolean z = this.b;
        if (qr3Var.i || i2 != qr3Var.s) {
            return;
        }
        if (fArr != null && DictationAsr.Y()) {
            qr3Var.d.i(DictationLid.d, fArr, i);
        }
        yq3 n = DictationLid.n(Math.min(0.6f, DictationLid.i(i)), fArr);
        bl2 bl2Var = null;
        boolean z2 = false;
        if (n != null && n.c) {
            boolean z3 = qr3Var.u;
            String str2 = n.a;
            bl2 bl2Var2 = qr3Var.m;
            bl2 z0 = z3 ? DictationAsr.z0(str2, bl2Var2) : DictationAsr.A0(str2, bl2Var2, false);
            if (z0 != null) {
                if (n.b >= 0.6f && (str = n.a) != null && !str.equals(gj7.g1().getString("tinylid_lang", null))) {
                    gj7.g1().edit().putString("tinylid_lang", str).apply();
                }
                qr3Var.n(n.a);
            }
            bl2Var = z0;
        } else if (!z && n != null && (!"other".equals(n.a) || n.b < 0.6f)) {
            bl2 x0 = DictationAsr.x0(qr3Var.m, fArr, DictationLid.d);
            bl2Var = (x0 == null || DictationAsr.P() || ((String) x0.c).indexOf(44) < 0) ? x0 : new bl2(x0.b, (Object) x0.o(), x0.d, (byte) 8);
            if (bl2Var != null) {
                qr3Var.n(bl2Var.o());
            }
        }
        StringBuilder sb = new StringBuilder("Dictation: tinyasr stop");
        sb.append(z ? h50.k(new StringBuilder(" (recheck of "), qr3Var.H, ")") : "");
        sb.append(": tinylid ");
        sb.append(i);
        sb.append(" ms speech in ");
        sb.append(j);
        sb.append(" ms: ");
        sb.append(n);
        sb.append(" → ");
        sb.append(bl2Var != null ? bl2Var : "-");
        tg4.b(sb.toString());
        if (n != null && "other".equals(n.a) && n.b >= 0.6f) {
            z2 = true;
        }
        if (bl2Var != null) {
            if (qr3Var.u) {
                xp3 xp3Var = (xp3) bl2Var.b;
                bl2 bl2Var3 = qr3Var.m;
                if (xp3Var == ((xp3) bl2Var3.b)) {
                }
                qr3Var.j(bl2Var);
                return;
            }
        }
        if (qr3Var.u || z2) {
            qr3Var.e();
            return;
        }
        bl2 h = qr3Var.h();
        if (h == null) {
            qr3Var.e();
        } else {
            qr3Var.n(h.o());
            qr3Var.j(h);
        }
    }
}
