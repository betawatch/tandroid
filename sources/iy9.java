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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class iy9 implements mo8 {
    public final po8 a = xe3.b().h(this);
    public qo8 b;
    public sy9 c;

    @Override // mo8
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    @Override // mo8
    public final View C(LaunchActivity launchActivity) {
        return null;
    }

    @Override // mo8
    public final boolean E() {
        dc7 dc7Var = MediaController.x().y0;
        qz9 W1 = (dc7Var == null || !dc7Var.u4() || dc7Var.I0() == null) ? null : dc7Var.W1(pz9.a(dc7Var.I0().id));
        return W1 != null && MediaController.x().A(dc7Var) <= W1.e + 100;
    }

    @Override // mo8
    public final View G() {
        return null;
    }

    @Override // mo8
    public final boolean H() {
        return false;
    }

    @Override // mo8
    public final int J() {
        return 1;
    }

    @Override // mo8
    public final int L() {
        return 1;
    }

    @Override // mo8
    public final boolean P() {
        return false;
    }

    @Override // mo8
    public final boolean Q() {
        return false;
    }

    @Override // mo8
    public final hq8 S() {
        return null;
    }

    @Override // mo8
    public final boolean T() {
        return false;
    }

    @Override // mo8
    public final void U() {
        this.b = null;
        MediaController x = MediaController.x();
        boolean z = this.a.f;
        if (x.L0 == this) {
            x.L0 = null;
            yff yffVar = x.I0;
            if (yffVar != null) {
                yffVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    public final void a() {
        this.a.b();
    }

    @Override // mo8
    public final int a0() {
        return 1;
    }

    @Override // mo8
    public final void b() {
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var != null) {
            MediaController.x().P(dc7Var, true);
        }
    }

    @Override // mo8
    public final sy9 b0() {
        dc7 dc7Var = MediaController.x().y0;
        qz9 W1 = (dc7Var == null || !dc7Var.u4() || dc7Var.I0() == null) ? null : dc7Var.W1(pz9.a(dc7Var.I0().id));
        if (W1 == null) {
            return null;
        }
        sy9 sy9Var = this.c;
        if (sy9Var == null) {
            sy9Var = new sy9();
            this.c = sy9Var;
        }
        sy9Var.f(W1, Math.max(0L, MediaController.x().A(dc7Var)));
        return this.c;
    }

    @Override // mo8
    public final void d(long j) {
        dc7 dc7Var = MediaController.x().y0;
        long duration = getDuration();
        if (dc7Var == null || duration <= 0) {
            return;
        }
        MediaController.x().f0(dc7Var, j / duration);
    }

    @Override // mo8
    public final float d0() {
        return 0.0f;
    }

    @Override // mo8
    public final boolean g() {
        return (MediaController.x().y0 == null || MediaController.x().G()) ? false : true;
    }

    @Override // mo8
    public final long getDuration() {
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var != null) {
            return (long) (dc7Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override // mo8
    public final void i() {
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var != null) {
            MediaController.x().Q(dc7Var);
        }
    }

    @Override // mo8
    public final boolean j0() {
        TLRPC.Document I0;
        dc7 dc7Var = MediaController.x().y0;
        return (dc7Var == null || (I0 = dc7Var.I0()) == null || dc7Var.W1(pz9.a(I0.id)) == null) ? false : true;
    }

    @Override // mo8
    public final long k() {
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var == null) {
            return 0L;
        }
        return (long) (dc7Var.P0() * dc7Var.b0 * 1000.0d);
    }

    @Override // mo8
    public final boolean k0() {
        return false;
    }

    @Override // mo8
    public final boolean l0() {
        return false;
    }

    @Override // mo8
    public final int q() {
        return 0;
    }

    @Override // mo8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // mo8
    public final boolean s() {
        TLRPC.Message message;
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var == null) {
            return false;
        }
        if (!dc7Var.t4() && ((message = dc7Var.k) == null || !message.noforwards)) {
            long E0 = dc7.E0(message);
            if (!gj3.B(E0) && !mk7.w1(dc7Var.K1).I2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override // mo8
    public final boolean u() {
        return false;
    }

    @Override // mo8
    public final boolean x(boolean z, float f, e9a e9aVar) {
        return false;
    }

    @Override // mo8
    public final boolean z() {
        return false;
    }

    @Override // mo8
    public final void K() {
    }

    @Override // mo8
    public final void Y() {
    }

    @Override // mo8
    public final void D(View view) {
    }

    @Override // mo8
    public final void F(View view) {
    }

    @Override // mo8
    public final void I(qo8 qo8Var) {
    }

    @Override // mo8
    public final void N(float f) {
    }

    @Override // mo8
    public final void X(View view) {
    }

    @Override // mo8
    public final void l(View view) {
    }

    @Override // mo8
    public final void m0(int i) {
    }

    @Override // mo8
    public final void g0(int i, ArrayList arrayList) {
    }

    @Override // mo8
    public final void i0(Canvas canvas, int i, int i2) {
    }
}
