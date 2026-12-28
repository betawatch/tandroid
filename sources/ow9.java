// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ow9 implements um8 {
    public final xm8 a = we3.b().h(this);
    public ym8 b;
    public yw9 c;

    @Override // um8
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override // um8
    public final View C(LaunchActivity launchActivity) {
        return null;
    }

    @Override // um8
    public final boolean E() {
        xa7 xa7Var = MediaController.x().y0;
        xx9 W1 = (xa7Var == null || !xa7Var.t4() || xa7Var.I0() == null) ? null : xa7Var.W1(wx9.a(xa7Var.I0().id));
        return W1 != null && MediaController.x().A(xa7Var) <= W1.e + 100;
    }

    @Override // um8
    public final View G() {
        return null;
    }

    @Override // um8
    public final boolean H() {
        return false;
    }

    @Override // um8
    public final int J() {
        return 1;
    }

    @Override // um8
    public final int L() {
        return 1;
    }

    @Override // um8
    public final boolean P() {
        return false;
    }

    @Override // um8
    public final boolean Q() {
        return false;
    }

    @Override // um8
    public final po8 S() {
        return null;
    }

    @Override // um8
    public final boolean T() {
        return false;
    }

    @Override // um8
    public final void U() {
        this.b = null;
        MediaController x = MediaController.x();
        boolean z = this.a.f;
        if (x.L0 == this) {
            x.L0 = null;
            ccf ccfVar = x.I0;
            if (ccfVar != null) {
                ccfVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    @Override // um8
    public final int Z() {
        return 1;
    }

    public final void a() {
        this.a.b();
    }

    @Override // um8
    public final yw9 a0() {
        xa7 xa7Var = MediaController.x().y0;
        xx9 W1 = (xa7Var == null || !xa7Var.t4() || xa7Var.I0() == null) ? null : xa7Var.W1(wx9.a(xa7Var.I0().id));
        if (W1 == null) {
            return null;
        }
        yw9 yw9Var = this.c;
        if (yw9Var == null) {
            yw9Var = new yw9();
            this.c = yw9Var;
        }
        yw9Var.f(W1, Math.max(0L, MediaController.x().A(xa7Var)));
        return this.c;
    }

    @Override // um8
    public final void b() {
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null) {
            MediaController.x().P(xa7Var, true);
        }
    }

    @Override // um8
    public final float b0() {
        return 0.0f;
    }

    @Override // um8
    public final void d(long j) {
        xa7 xa7Var = MediaController.x().y0;
        long duration = getDuration();
        if (xa7Var == null || duration <= 0) {
            return;
        }
        MediaController.x().f0(xa7Var, j / duration);
    }

    @Override // um8
    public final boolean g() {
        return (MediaController.x().y0 == null || MediaController.x().G()) ? false : true;
    }

    @Override // um8
    public final long getDuration() {
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null) {
            return (long) (xa7Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override // um8
    public final void i() {
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null) {
            MediaController.x().Q(xa7Var);
        }
    }

    @Override // um8
    public final boolean i0() {
        TLRPC.Document I0;
        xa7 xa7Var = MediaController.x().y0;
        return (xa7Var == null || (I0 = xa7Var.I0()) == null || xa7Var.W1(wx9.a(I0.id)) == null) ? false : true;
    }

    @Override // um8
    public final boolean j0() {
        return false;
    }

    @Override // um8
    public final long k() {
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var == null) {
            return 0L;
        }
        return (long) (xa7Var.P0() * xa7Var.b0 * 1000.0d);
    }

    @Override // um8
    public final boolean k0() {
        return false;
    }

    @Override // um8
    public final int q() {
        return 0;
    }

    @Override // um8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // um8
    public final boolean s() {
        TLRPC.Message message;
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var == null) {
            return false;
        }
        if (!xa7Var.s4() && ((message = xa7Var.k) == null || !message.noforwards)) {
            long E0 = xa7.E0(message);
            if (!fj3.B(E0) && !gj7.w1(xa7Var.K1).I2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override // um8
    public final boolean u() {
        return false;
    }

    @Override // um8
    public final boolean x(boolean z, float f, j7a j7aVar) {
        return false;
    }

    @Override // um8
    public final boolean z() {
        return false;
    }

    @Override // um8
    public final void K() {
    }

    @Override // um8
    public final void Y() {
    }

    @Override // um8
    public final void D(View view) {
    }

    @Override // um8
    public final void F(View view) {
    }

    @Override // um8
    public final void I(ym8 ym8Var) {
    }

    @Override // um8
    public final void N(float f) {
    }

    @Override // um8
    public final void X(View view) {
    }

    @Override // um8
    public final void l(View view) {
    }

    @Override // um8
    public final void l0(int i) {
    }

    @Override // um8
    public final void d0(int i, ArrayList arrayList) {
    }

    @Override // um8
    public final void h0(Canvas canvas, int i, int i2) {
    }
}
