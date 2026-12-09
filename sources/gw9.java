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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gw9 implements km8 {
    public final nm8 a = pe3.b().h(this);
    public om8 b;

    @Override // km8
    public final boolean B() {
        TLRPC.Message message;
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var == null) {
            return false;
        }
        if (!pa7Var.g4() && ((message = pa7Var.k) == null || !message.noforwards)) {
            long B0 = pa7.B0(message);
            if (!gi3.B(B0) && !xi7.s1(pa7Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override // km8
    public final boolean H0() {
        return false;
    }

    @Override // km8
    public final boolean I() {
        return false;
    }

    @Override // km8
    public final boolean J(boolean z, float f, z6a z6aVar) {
        return false;
    }

    @Override // km8
    public final boolean K() {
        return false;
    }

    @Override // km8
    public final boolean K0() {
        return false;
    }

    @Override // km8
    public final void N(Rect rect) {
        rect.setEmpty();
    }

    @Override // km8
    public final View O(LaunchActivity launchActivity) {
        return null;
    }

    @Override // km8
    public final View T() {
        return null;
    }

    @Override // km8
    public final boolean U() {
        return false;
    }

    @Override // km8
    public final int W() {
        return 1;
    }

    @Override // km8
    public final int Z() {
        return 1;
    }

    public final void a() {
        this.a.b();
    }

    @Override // km8
    public final void b() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            MediaController.z().U(pa7Var, true);
        }
    }

    @Override // km8
    public final boolean d0() {
        return false;
    }

    @Override // km8
    public final boolean e0() {
        return false;
    }

    @Override // km8
    public final void f(long j) {
        pa7 pa7Var = MediaController.z().v0;
        long duration = getDuration();
        if (pa7Var == null || duration <= 0) {
            return;
        }
        MediaController.z().k0(pa7Var, j / duration);
    }

    @Override // km8
    public final boolean g() {
        return (MediaController.z().v0 == null || MediaController.z().G()) ? false : true;
    }

    @Override // km8
    public final long getDuration() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            return (long) (pa7Var.M0() * 1000.0d);
        }
        return 0L;
    }

    @Override // km8
    public final eo8 h0() {
        return null;
    }

    @Override // km8
    public final void i() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var != null) {
            MediaController.z().V(pa7Var);
        }
    }

    @Override // km8
    public final long k() {
        pa7 pa7Var = MediaController.z().v0;
        if (pa7Var == null) {
            return 0L;
        }
        return (long) (pa7Var.M0() * pa7Var.b0 * 1000.0d);
    }

    @Override // km8
    public final boolean k0() {
        return false;
    }

    @Override // km8
    public final void m0() {
        this.b = null;
        MediaController z = MediaController.z();
        boolean z2 = this.a.f;
        if (z.I0 == this) {
            z.I0 = null;
            doc docVar = z.F0;
            if (docVar != null) {
                docVar.z0(null);
            }
            if (z2) {
                z.m(true, true, false, false);
            }
        }
    }

    @Override // km8
    public final int q() {
        return 0;
    }

    @Override // km8
    public final void t(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // km8
    public final int x0() {
        return 1;
    }

    @Override // km8
    public final float y0() {
        return 0.0f;
    }

    @Override // km8
    public final void L0(int i) {
    }

    @Override // km8
    public final void P(View view) {
    }

    @Override // km8
    public final void S(View view) {
    }

    @Override // km8
    public final void V(om8 om8Var) {
    }

    @Override // km8
    public final void Y() {
    }

    @Override // km8
    public final void a0(float f) {
    }

    @Override // km8
    public final void l(View view) {
    }

    @Override // km8
    public final void t0(View view) {
    }

    @Override // km8
    public final void v0() {
    }

    @Override // km8
    public final void B0(int i, ArrayList arrayList) {
    }

    @Override // km8
    public final void D0(Canvas canvas, int i, int i2) {
    }
}
