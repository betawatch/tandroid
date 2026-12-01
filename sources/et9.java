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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class et9 implements yi8 {
    public final cj8 a = ld3.b().h(this);
    public dj8 b;

    @Override // yi8
    public final boolean B() {
        return false;
    }

    @Override // yi8
    public final boolean B0() {
        return false;
    }

    @Override // yi8
    public final boolean C(boolean z, float f, x3a x3aVar) {
        return false;
    }

    @Override // yi8
    public final boolean D() {
        return false;
    }

    @Override // yi8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // yi8
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override // yi8
    public final View L() {
        return null;
    }

    @Override // yi8
    public final boolean M() {
        return false;
    }

    @Override // yi8
    public final int O() {
        return 1;
    }

    @Override // yi8
    public final int R() {
        return 1;
    }

    @Override // yi8
    public final boolean T() {
        return false;
    }

    @Override // yi8
    public final boolean U() {
        return false;
    }

    @Override // yi8
    public final tk8 Y() {
        return null;
    }

    public final void a() {
        this.a.b();
    }

    @Override // yi8
    public final void b() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            MediaController.z().U(z77Var, true);
        }
    }

    @Override // yi8
    public final boolean b0() {
        return false;
    }

    @Override // yi8
    public final void d(long j) {
        z77 z77Var = MediaController.z().v0;
        long duration = getDuration();
        if (z77Var == null || duration <= 0) {
            return;
        }
        MediaController.z().k0(z77Var, j / duration);
    }

    @Override // yi8
    public final void d0() {
        this.b = null;
        MediaController z = MediaController.z();
        boolean z2 = this.a.f;
        if (z.I0 == this) {
            z.I0 = null;
            rkc rkcVar = z.F0;
            if (rkcVar != null) {
                rkcVar.z0(null);
            }
            if (z2) {
                z.m(true, true, false, false);
            }
        }
    }

    @Override // yi8
    public final boolean g() {
        return (MediaController.z().v0 == null || MediaController.z().G()) ? false : true;
    }

    @Override // yi8
    public final long getDuration() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            return (long) (z77Var.L0() * 1000.0d);
        }
        return 0L;
    }

    @Override // yi8
    public final void j() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var != null) {
            MediaController.z().V(z77Var);
        }
    }

    @Override // yi8
    public final long k() {
        z77 z77Var = MediaController.z().v0;
        if (z77Var == null) {
            return 0L;
        }
        return (long) (z77Var.L0() * z77Var.b0 * 1000.0d);
    }

    @Override // yi8
    public final int n0() {
        return 1;
    }

    @Override // yi8
    public final float o0() {
        return 0.0f;
    }

    @Override // yi8
    public final int p() {
        return 0;
    }

    @Override // yi8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // yi8
    public final boolean u() {
        TLRPC.Message message;
        z77 z77Var = MediaController.z().v0;
        if (z77Var == null) {
            return false;
        }
        if (!z77Var.f4() && ((message = z77Var.k) == null || !message.noforwards)) {
            long B0 = z77.B0(message);
            if (!bh3.B(B0) && !fg7.s1(z77Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override // yi8
    public final boolean y0() {
        return false;
    }

    @Override // yi8
    public final void Q() {
    }

    @Override // yi8
    public final void m0() {
    }

    @Override // yi8
    public final void D0(int i) {
    }

    @Override // yi8
    public final void G(View view) {
    }

    @Override // yi8
    public final void K(View view) {
    }

    @Override // yi8
    public final void N(dj8 dj8Var) {
    }

    @Override // yi8
    public final void S(float f) {
    }

    @Override // yi8
    public final void g0(View view) {
    }

    @Override // yi8
    public final void l(View view) {
    }

    @Override // yi8
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override // yi8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
