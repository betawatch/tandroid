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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class js9 implements sj8 {
    public final vj8 a = gd3.c().h(this);
    public wj8 b;
    public ts9 c;

    @Override // sj8
    public final boolean B(boolean z, float f, d3a d3aVar) {
        return false;
    }

    @Override // sj8
    public final boolean D() {
        return false;
    }

    @Override // sj8
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override // sj8
    public final View J(LaunchActivity launchActivity) {
        return null;
    }

    @Override // sj8
    public final boolean M() {
        z77 z77Var = MediaController.x().y0;
        st9 W1 = (z77Var == null || !z77Var.u4() || z77Var.I0() == null) ? null : z77Var.W1(rt9.a(z77Var.I0().id));
        return W1 != null && MediaController.x().A(z77Var) <= W1.e + 100;
    }

    @Override // sj8
    public final View O() {
        return null;
    }

    @Override // sj8
    public final boolean P() {
        return false;
    }

    @Override // sj8
    public final int S() {
        return 1;
    }

    @Override // sj8
    public final int X() {
        return 1;
    }

    @Override // sj8
    public final boolean Z() {
        return false;
    }

    public final void a() {
        this.a.b();
    }

    @Override // sj8
    public final boolean c0() {
        return false;
    }

    @Override // sj8
    public final nl8 d0() {
        return null;
    }

    @Override // sj8
    public final void e() {
        z77 z77Var = MediaController.x().y0;
        if (z77Var != null) {
            MediaController.x().P(z77Var, true);
        }
    }

    @Override // sj8
    public final boolean e0() {
        return false;
    }

    @Override // sj8
    public final void f(long j) {
        z77 z77Var = MediaController.x().y0;
        long duration = getDuration();
        if (z77Var == null || duration <= 0) {
            return;
        }
        MediaController.x().f0(z77Var, j / duration);
    }

    @Override // sj8
    public final void f0() {
        this.b = null;
        MediaController x = MediaController.x();
        boolean z = this.a.f;
        if (x.L0 == this) {
            x.L0 = null;
            bof bofVar = x.I0;
            if (bofVar != null) {
                bofVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    @Override // sj8
    public final boolean g() {
        return (MediaController.x().y0 == null || MediaController.x().G()) ? false : true;
    }

    @Override // sj8
    public final long getDuration() {
        z77 z77Var = MediaController.x().y0;
        if (z77Var != null) {
            return (long) (z77Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override // sj8
    public final void i() {
        z77 z77Var = MediaController.x().y0;
        if (z77Var != null) {
            MediaController.x().Q(z77Var);
        }
    }

    @Override // sj8
    public final long k() {
        z77 z77Var = MediaController.x().y0;
        if (z77Var == null) {
            return 0L;
        }
        return (long) (z77Var.P0() * z77Var.b0 * 1000.0d);
    }

    @Override // sj8
    public final int m() {
        return 0;
    }

    @Override // sj8
    public final int m0() {
        return 1;
    }

    @Override // sj8
    public final ts9 p0() {
        z77 z77Var = MediaController.x().y0;
        st9 W1 = (z77Var == null || !z77Var.u4() || z77Var.I0() == null) ? null : z77Var.W1(rt9.a(z77Var.I0().id));
        if (W1 == null) {
            return null;
        }
        ts9 ts9Var = this.c;
        if (ts9Var == null) {
            ts9Var = new ts9();
            this.c = ts9Var;
        }
        ts9Var.f(W1, Math.max(0L, MediaController.x().A(z77Var)));
        return this.c;
    }

    @Override // sj8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // sj8
    public final float q0() {
        return 0.0f;
    }

    @Override // sj8
    public final boolean t() {
        fac facVar;
        z77 z77Var = MediaController.x().y0;
        if (z77Var == null) {
            return false;
        }
        if (!z77Var.t4() && ((facVar = z77Var.k) == null || !facVar.noforwards)) {
            long E0 = z77.E0(facVar);
            if (!nth.B(E0) && !gg7.w1(z77Var.K1).I2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override // sj8
    public final boolean u0() {
        TLRPC.Document I0;
        z77 z77Var = MediaController.x().y0;
        return (z77Var == null || (I0 = z77Var.I0()) == null || z77Var.W1(rt9.a(I0.id)) == null) ? false : true;
    }

    @Override // sj8
    public final boolean w0() {
        return false;
    }

    @Override // sj8
    public final boolean x() {
        return false;
    }

    @Override // sj8
    public final boolean y0() {
        return false;
    }

    @Override // sj8
    public final void U() {
    }

    @Override // sj8
    public final void k0() {
    }

    @Override // sj8
    public final void K(View view) {
    }

    @Override // sj8
    public final void N(View view) {
    }

    @Override // sj8
    public final void R(wj8 wj8Var) {
    }

    @Override // sj8
    public final void Y(float f) {
    }

    @Override // sj8
    public final void i0(View view) {
    }

    @Override // sj8
    public final void l(View view) {
    }

    @Override // sj8
    public final void z0(int i) {
    }

    @Override // sj8
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override // sj8
    public final void t0(Canvas canvas, int i, int i2) {
    }
}
