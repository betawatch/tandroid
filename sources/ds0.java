// default package

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f32 b;

    public /* synthetic */ ds0(f32 f32Var, byte b) {
        this.a = b;
        this.b = f32Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t22 t22Var;
        y72 y72Var;
        byte b = this.a;
        boolean z = false;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                f32Var.hide();
                break;
            case 1:
                xw3 xw3Var = f32Var.h1 ? f32Var.Y1 : f32Var.N1;
                f32Var.Z0(xw3Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(xw3Var.getText().toString().trim()));
                break;
            case 2:
                f32Var.s1(false);
                break;
            case 3:
                f32Var.s1(true);
                break;
            case 4:
                f32Var.s3 = false;
                f32Var.i1();
                break;
            case 5:
                f32Var.y = null;
                f32Var.E = (byte) 0;
                f32Var.d();
                break;
            case 6:
                f32 f32Var2 = this.b;
                az1 az1Var = f32Var2.m1;
                long i = az1Var != null ? az1Var.i() : 0L;
                h22 h22Var = f32Var2.R1;
                f32Var2.W1 = i;
                h22Var.setEffect(i);
                t22 t22Var2 = f32Var2.H1;
                if (t22Var2 == f32Var2.p1 || t22Var2 == f32Var2.w1) {
                    z = f32Var2.R0(false, 0, 0, i, f32Var2.w0());
                } else if (!t22Var2.W(false, 0, 0, i, f32Var2.w0())) {
                    f32Var2.dismiss();
                }
                az1 az1Var2 = f32Var2.m1;
                if (az1Var2 != null) {
                    az1Var2.f(!z);
                    f32Var2.m1 = null;
                    break;
                }
                break;
            case 7:
                f32Var.z2 = null;
                t22 t22Var3 = f32Var.H1;
                if (t22Var3 != f32Var.p1 && (t22Var = f32Var.I1) != (y72Var = f32Var.w1) && t22Var3 != t22Var && t22Var3 != y72Var) {
                    f32Var.d.removeView(t22Var3);
                }
                f32Var.H1.setVisibility(8);
                f32Var.H1.B();
                f32Var.I1.U();
                t22 t22Var4 = f32Var.I1;
                f32Var.H1 = t22Var4;
                f32Var.I1 = null;
                int[] iArr = f32Var.f3.b;
                iArr[0] = iArr[1];
                if (f32Var.A3 == null && f32Var.z3 != f32.j1(t22Var4)) {
                    f32Var.B(f32Var.H1);
                }
                f32Var.M0();
                f32Var.p1(f32Var.H1);
                f32Var.T0(f32Var.h1, false);
                f32Var.F(true);
                f32Var.V();
                f32Var.Y3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                f32Var.q1(f32Var.H1, 0);
                break;
            default:
                f32Var.W(true);
                e eVar = f32Var.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
        }
    }
}
