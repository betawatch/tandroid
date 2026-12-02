// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gr0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j22 b;

    public /* synthetic */ gr0(j22 j22Var, byte b) {
        this.a = b;
        this.b = j22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x12 x12Var;
        c72 c72Var;
        byte b = this.a;
        boolean z = false;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                j22Var.hide();
                break;
            case 1:
                tv3 tv3Var = j22Var.h1 ? j22Var.Y1 : j22Var.N1;
                j22Var.Z0(tv3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(tv3Var.getText().toString().trim()));
                break;
            case 2:
                j22Var.s1(false);
                break;
            case 3:
                j22Var.s1(true);
                break;
            case 4:
                j22Var.s3 = false;
                j22Var.i1();
                break;
            case 5:
                j22Var.y = null;
                j22Var.E = (byte) 0;
                j22Var.d();
                break;
            case 6:
                j22 j22Var2 = this.b;
                dy1 dy1Var = j22Var2.m1;
                long i = dy1Var != null ? dy1Var.i() : 0L;
                l12 l12Var = j22Var2.R1;
                j22Var2.W1 = i;
                l12Var.setEffect(i);
                x12 x12Var2 = j22Var2.H1;
                if (x12Var2 == j22Var2.p1 || x12Var2 == j22Var2.w1) {
                    z = j22Var2.R0(false, 0, 0, i, j22Var2.w0());
                } else if (!x12Var2.W(false, 0, 0, i, j22Var2.w0())) {
                    j22Var2.dismiss();
                }
                dy1 dy1Var2 = j22Var2.m1;
                if (dy1Var2 != null) {
                    dy1Var2.f(!z);
                    j22Var2.m1 = null;
                    break;
                }
                break;
            case 7:
                j22Var.z2 = null;
                x12 x12Var3 = j22Var.H1;
                if (x12Var3 != j22Var.p1 && (x12Var = j22Var.I1) != (c72Var = j22Var.w1) && x12Var3 != x12Var && x12Var3 != c72Var) {
                    j22Var.d.removeView(x12Var3);
                }
                j22Var.H1.setVisibility(8);
                j22Var.H1.B();
                j22Var.I1.U();
                x12 x12Var4 = j22Var.I1;
                j22Var.H1 = x12Var4;
                j22Var.I1 = null;
                int[] iArr = j22Var.f3.b;
                iArr[0] = iArr[1];
                if (j22Var.A3 == null && j22Var.z3 != j22.j1(x12Var4)) {
                    j22Var.B(j22Var.H1);
                }
                j22Var.M0();
                j22Var.p1(j22Var.H1);
                j22Var.T0(j22Var.h1, false);
                j22Var.F(true);
                j22Var.V();
                j22Var.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                j22Var.q1(j22Var.H1, 0);
                break;
            default:
                j22Var.W(true);
                e eVar = j22Var.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
