// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s42 b;

    public /* synthetic */ pt0(s42 s42Var, byte b) {
        this.a = b;
        this.b = s42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g42 g42Var;
        n92 n92Var;
        byte b = this.a;
        boolean z = false;
        s42 s42Var = this.b;
        switch (b) {
            case 0:
                s42Var.hide();
                break;
            case 1:
                a14 a14Var = s42Var.k1 ? s42Var.b2 : s42Var.Q1;
                s42Var.Z0(a14Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(a14Var.getText().toString().trim()));
                break;
            case 2:
                s42Var.s1(false);
                break;
            case 3:
                s42Var.s1(true);
                break;
            case 4:
                s42Var.v3 = false;
                s42Var.i1();
                break;
            case 5:
                s42Var.y = null;
                s42Var.H = (byte) 0;
                s42Var.d();
                break;
            case 6:
                s42 s42Var2 = this.b;
                l02 l02Var = s42Var2.p1;
                long i = l02Var != null ? l02Var.i() : 0L;
                u32 u32Var = s42Var2.U1;
                s42Var2.Z1 = i;
                u32Var.setEffect(i);
                g42 g42Var2 = s42Var2.K1;
                if (g42Var2 == s42Var2.s1 || g42Var2 == s42Var2.z1) {
                    z = s42Var2.R0(false, 0, 0, i, s42Var2.w0());
                } else if (!g42Var2.W(false, 0, 0, i, s42Var2.w0())) {
                    s42Var2.dismiss();
                }
                l02 l02Var2 = s42Var2.p1;
                if (l02Var2 != null) {
                    l02Var2.f(!z);
                    s42Var2.p1 = null;
                    break;
                }
                break;
            case 7:
                s42Var.C2 = null;
                g42 g42Var3 = s42Var.K1;
                if (g42Var3 != s42Var.s1 && (g42Var = s42Var.L1) != (n92Var = s42Var.z1) && g42Var3 != g42Var && g42Var3 != n92Var) {
                    s42Var.d.removeView(g42Var3);
                }
                s42Var.K1.setVisibility(8);
                s42Var.K1.B();
                s42Var.L1.U();
                g42 g42Var4 = s42Var.L1;
                s42Var.K1 = g42Var4;
                s42Var.L1 = null;
                int[] iArr = s42Var.i3.b;
                iArr[0] = iArr[1];
                if (s42Var.D3 == null && s42Var.C3 != s42.j1(g42Var4)) {
                    s42Var.A(s42Var.K1);
                }
                s42Var.M0();
                s42Var.p1(s42Var.K1);
                s42Var.T0(s42Var.k1, false);
                s42Var.D(true);
                s42Var.U();
                s42Var.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                s42Var.q1(s42Var.K1, 0);
                break;
            default:
                s42Var.V(true);
                e eVar = s42Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
