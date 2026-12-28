// default package

import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mla implements y55, c08, k8, z55 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rma b;

    public /* synthetic */ mla(rma rmaVar, byte b) {
        this.a = b;
        this.b = rmaVar;
    }

    @Override // z55
    public final int k() {
        return aje.u0(aje.X5, this.b.K0);
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        m8 m8Var;
        m8 m8Var2;
        byte b = this.a;
        rma rmaVar = this.b;
        switch (b) {
            case 2:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = rmaVar.D2) != null && m8Var.isShowing()) {
                    rmaVar.D2.d(true);
                    break;
                }
                break;
            default:
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var2 = rmaVar.D2) != null && m8Var2.isShowing()) {
                    rmaVar.D2.d(true);
                    break;
                }
                break;
        }
    }

    @Override // y55
    public final void q(int i) {
        rma rmaVar = this.b;
        iu3 iu3Var = rmaVar.I2;
        if (Build.VERSION.SDK_INT < 31 || iu3Var == null) {
            return;
        }
        if (esg.a(i, 4)) {
            iu3Var.h(rmaVar.Y0.e());
        }
        iu3Var.e(rmaVar.N2, rmaVar.b.getWidth(), rmaVar.b.getHeight());
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        WindowInsets g = g0gVar.g();
        rma rmaVar = this.b;
        rmaVar.n0(g);
        dx5 f = g0gVar.a.f(519);
        if (!rmaVar.A2.equals(f)) {
            rmaVar.A2 = f;
            rmaVar.c.requestLayout();
        }
        return g0g.b;
    }
}
