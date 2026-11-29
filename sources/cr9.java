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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cr9 implements ug8 {
    public final xg8 a = nd3.b().k(this);
    public yg8 b;

    @Override // ug8
    public final boolean D() {
        return false;
    }

    @Override // ug8
    public final boolean F(boolean z, float f, v1a v1aVar) {
        return false;
    }

    @Override // ug8
    public final boolean G() {
        return false;
    }

    @Override // ug8
    public final void I(Rect rect) {
        rect.setEmpty();
    }

    @Override // ug8
    public final View J(LaunchActivity launchActivity) {
        return null;
    }

    @Override // ug8
    public final View O() {
        return null;
    }

    @Override // ug8
    public final boolean P() {
        return false;
    }

    @Override // ug8
    public final int R() {
        return 1;
    }

    @Override // ug8
    public final int T() {
        return 1;
    }

    @Override // ug8
    public final boolean W() {
        return false;
    }

    @Override // ug8
    public final boolean X() {
        return false;
    }

    @Override // ug8
    public final oi8 Z() {
        return null;
    }

    public final void a() {
        this.a.b();
    }

    @Override // ug8
    public final void b() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            MediaController.z().U(s67Var, true);
        }
    }

    @Override // ug8
    public final boolean b0() {
        return false;
    }

    @Override // ug8
    public final void e0() {
        this.b = null;
        MediaController z = MediaController.z();
        boolean z2 = this.a.f;
        if (z.I0 == this) {
            z.I0 = null;
            mic micVar = z.F0;
            if (micVar != null) {
                micVar.z0(null);
            }
            if (z2) {
                z.m(true, true, false, false);
            }
        }
    }

    @Override // ug8
    public final void g(long j) {
        s67 s67Var = MediaController.z().v0;
        long duration = getDuration();
        if (s67Var == null || duration <= 0) {
            return;
        }
        MediaController.z().k0(s67Var, j / duration);
    }

    @Override // ug8
    public final long getDuration() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            return (long) (s67Var.L0() * 1000.0d);
        }
        return 0L;
    }

    @Override // ug8
    public final boolean i() {
        return (MediaController.z().v0 == null || MediaController.z().G()) ? false : true;
    }

    @Override // ug8
    public final void j() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var != null) {
            MediaController.z().V(s67Var);
        }
    }

    @Override // ug8
    public final long k() {
        s67 s67Var = MediaController.z().v0;
        if (s67Var == null) {
            return 0L;
        }
        return (long) (s67Var.L0() * s67Var.b0 * 1000.0d);
    }

    @Override // ug8
    public final int o0() {
        return 1;
    }

    @Override // ug8
    public final float p0() {
        return 0.0f;
    }

    @Override // ug8
    public final int q() {
        return 0;
    }

    @Override // ug8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // ug8
    public final boolean v() {
        TLRPC.Message message;
        s67 s67Var = MediaController.z().v0;
        if (s67Var == null) {
            return false;
        }
        if (!s67Var.f4() && ((message = s67Var.k) == null || !message.noforwards)) {
            long B0 = s67.B0(message);
            if (!fh3.B(B0) && !ye7.t1(s67Var.K1).F2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override // ug8
    public final boolean y0() {
        return false;
    }

    @Override // ug8
    public final boolean z0() {
        return false;
    }

    @Override // ug8
    public final void S() {
    }

    @Override // ug8
    public final void n0() {
    }

    @Override // ug8
    public final void B0(int i) {
    }

    @Override // ug8
    public final void K(View view) {
    }

    @Override // ug8
    public final void M(View view) {
    }

    @Override // ug8
    public final void Q(yg8 yg8Var) {
    }

    @Override // ug8
    public final void U(float f) {
    }

    @Override // ug8
    public final void l(View view) {
    }

    @Override // ug8
    public final void m0(View view) {
    }

    @Override // ug8
    public final void r0(int i, ArrayList arrayList) {
    }

    @Override // ug8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
