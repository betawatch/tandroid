// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v22 b;

    public /* synthetic */ rs0(v22 v22Var, byte b) {
        this.a = b;
        this.b = v22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j22 j22Var;
        o72 o72Var;
        byte b = this.a;
        boolean z = false;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                v22Var.hide();
                break;
            case 1:
                zx3 zx3Var = v22Var.k1 ? v22Var.b2 : v22Var.Q1;
                v22Var.Z0(zx3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(zx3Var.getText().toString().trim()));
                break;
            case 2:
                v22Var.s1(false);
                break;
            case 3:
                v22Var.s1(true);
                break;
            case 4:
                v22Var.v3 = false;
                v22Var.i1();
                break;
            case 5:
                v22Var.y = null;
                v22Var.H = (byte) 0;
                v22Var.d();
                break;
            case 6:
                v22 v22Var2 = this.b;
                ry1 ry1Var = v22Var2.p1;
                long i = ry1Var != null ? ry1Var.i() : 0L;
                z12 z12Var = v22Var2.U1;
                v22Var2.Z1 = i;
                z12Var.setEffect(i);
                j22 j22Var2 = v22Var2.K1;
                if (j22Var2 == v22Var2.s1 || j22Var2 == v22Var2.z1) {
                    z = v22Var2.R0(false, 0, 0, i, v22Var2.w0());
                } else if (!j22Var2.W(false, 0, 0, i, v22Var2.w0())) {
                    v22Var2.dismiss();
                }
                ry1 ry1Var2 = v22Var2.p1;
                if (ry1Var2 != null) {
                    ry1Var2.f(!z);
                    v22Var2.p1 = null;
                    break;
                }
                break;
            case 7:
                v22Var.C2 = null;
                j22 j22Var3 = v22Var.K1;
                if (j22Var3 != v22Var.s1 && (j22Var = v22Var.L1) != (o72Var = v22Var.z1) && j22Var3 != j22Var && j22Var3 != o72Var) {
                    v22Var.d.removeView(j22Var3);
                }
                v22Var.K1.setVisibility(8);
                v22Var.K1.B();
                v22Var.L1.U();
                j22 j22Var4 = v22Var.L1;
                v22Var.K1 = j22Var4;
                v22Var.L1 = null;
                int[] iArr = v22Var.i3.b;
                iArr[0] = iArr[1];
                if (v22Var.D3 == null && v22Var.C3 != v22.j1(j22Var4)) {
                    v22Var.A(v22Var.K1);
                }
                v22Var.M0();
                v22Var.p1(v22Var.K1);
                v22Var.T0(v22Var.k1, false);
                v22Var.D(true);
                v22Var.U();
                v22Var.b4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                v22Var.q1(v22Var.K1, 0);
                break;
            default:
                v22Var.V(true);
                e eVar = v22Var.n1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
