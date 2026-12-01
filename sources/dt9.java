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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dt9 implements xi8 {
    public final aj8 a = ld3.b().h(this);
    public bj8 b;

    @Override // xi8
    public final boolean B() {
        return false;
    }

    @Override // xi8
    public final boolean B0() {
        return false;
    }

    @Override // xi8
    public final boolean C(boolean z, float f, w3a w3aVar) {
        return false;
    }

    @Override // xi8
    public final boolean D() {
        return false;
    }

    @Override // xi8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // xi8
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    @Override // xi8
    public final View L() {
        return null;
    }

    @Override // xi8
    public final boolean M() {
        return false;
    }

    @Override // xi8
    public final int O() {
        return 1;
    }

    @Override // xi8
    public final int R() {
        return 1;
    }

    @Override // xi8
    public final boolean T() {
        return false;
    }

    @Override // xi8
    public final boolean U() {
        return false;
    }

    @Override // xi8
    public final rk8 Y() {
        return null;
    }

    public final void a() {
        this.a.b();
    }

    @Override // xi8
    public final void b() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null) {
            MediaController.z().U(a87Var, true);
        }
    }

    @Override // xi8
    public final boolean b0() {
        return false;
    }

    @Override // xi8
    public final void d(long j) {
        a87 a87Var = MediaController.z().v0;
        long duration = getDuration();
        if (a87Var == null || duration <= 0) {
            return;
        }
        MediaController.z().k0(a87Var, j / duration);
    }

    @Override // xi8
    public final void d0() {
        this.b = null;
        MediaController z = MediaController.z();
        boolean z2 = this.a.f;
        if (z.I0 == this) {
            z.I0 = null;
            okc okcVar = z.F0;
            if (okcVar != null) {
                okcVar.z0(null);
            }
            if (z2) {
                z.m(true, true, false, false);
            }
        }
    }

    @Override // xi8
    public final boolean g() {
        return (MediaController.z().v0 == null || MediaController.z().G()) ? false : true;
    }

    @Override // xi8
    public final long getDuration() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null) {
            return (long) (a87Var.L0() * 1000.0d);
        }
        return 0L;
    }

    @Override // xi8
    public final void j() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var != null) {
            MediaController.z().V(a87Var);
        }
    }

    @Override // xi8
    public final long k() {
        a87 a87Var = MediaController.z().v0;
        if (a87Var == null) {
            return 0L;
        }
        return (long) (a87Var.L0() * a87Var.b0 * 1000.0d);
    }

    @Override // xi8
    public final int n0() {
        return 1;
    }

    @Override // xi8
    public final float o0() {
        return 0.0f;
    }

    @Override // xi8
    public final int p() {
        return 0;
    }

    @Override // xi8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // xi8
    public final boolean u() {
        TLRPC.Message message;
        a87 a87Var = MediaController.z().v0;
        if (a87Var == null) {
            return false;
        }
        if (!a87Var.f4() && ((message = a87Var.k) == null || !message.noforwards)) {
            long B0 = a87.B0(message);
            if (!bh3.B(B0) && !fg7.s1(a87Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override // xi8
    public final boolean y0() {
        return false;
    }

    @Override // xi8
    public final void D0(int i) {
    }

    @Override // xi8
    public final void G(View view) {
    }

    @Override // xi8
    public final void K(View view) {
    }

    @Override // xi8
    public final void N(bj8 bj8Var) {
    }

    @Override // xi8
    public final void Q() {
    }

    @Override // xi8
    public final void S(float f) {
    }

    @Override // xi8
    public final void g0(View view) {
    }

    @Override // xi8
    public final void l(View view) {
    }

    @Override // xi8
    public final void m0() {
    }

    @Override // xi8
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override // xi8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
