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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ut9 implements oj8 {
    public final sj8 a = fe3.b().h(this);
    public tj8 b;

    @Override // oj8
    public final boolean B() {
        return false;
    }

    @Override // oj8
    public final boolean B0() {
        return false;
    }

    @Override // oj8
    public final boolean C(boolean z, float f, n4a n4aVar) {
        return false;
    }

    @Override // oj8
    public final boolean D() {
        return false;
    }

    @Override // oj8
    public final void F(Rect rect) {
        rect.setEmpty();
    }

    @Override // oj8
    public final View G(LaunchActivity launchActivity) {
        return null;
    }

    @Override // oj8
    public final View M() {
        return null;
    }

    @Override // oj8
    public final boolean N() {
        return false;
    }

    @Override // oj8
    public final int P() {
        return 1;
    }

    @Override // oj8
    public final int S() {
        return 1;
    }

    @Override // oj8
    public final boolean W() {
        return false;
    }

    @Override // oj8
    public final boolean X() {
        return false;
    }

    public final void a() {
        this.a.b();
    }

    @Override // oj8
    public final jl8 a0() {
        return null;
    }

    @Override // oj8
    public final void b() {
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null) {
            MediaController.z().U(u87Var, true);
        }
    }

    @Override // oj8
    public final boolean c0() {
        return false;
    }

    @Override // oj8
    public final void d(long j) {
        u87 u87Var = MediaController.z().v0;
        long duration = getDuration();
        if (u87Var == null || duration <= 0) {
            return;
        }
        MediaController.z().k0(u87Var, j / duration);
    }

    @Override // oj8
    public final void e0() {
        this.b = null;
        MediaController z = MediaController.z();
        boolean z2 = this.a.f;
        if (z.I0 == this) {
            z.I0 = null;
            mlc mlcVar = z.F0;
            if (mlcVar != null) {
                mlcVar.z0(null);
            }
            if (z2) {
                z.m(true, true, false, false);
            }
        }
    }

    @Override // oj8
    public final boolean g() {
        return (MediaController.z().v0 == null || MediaController.z().G()) ? false : true;
    }

    @Override // oj8
    public final long getDuration() {
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null) {
            return (long) (u87Var.M0() * 1000.0d);
        }
        return 0L;
    }

    @Override // oj8
    public final void j() {
        u87 u87Var = MediaController.z().v0;
        if (u87Var != null) {
            MediaController.z().V(u87Var);
        }
    }

    @Override // oj8
    public final long k() {
        u87 u87Var = MediaController.z().v0;
        if (u87Var == null) {
            return 0L;
        }
        return (long) (u87Var.M0() * u87Var.b0 * 1000.0d);
    }

    @Override // oj8
    public final int o0() {
        return 1;
    }

    @Override // oj8
    public final int p() {
        return 0;
    }

    @Override // oj8
    public final float q0() {
        return 0.0f;
    }

    @Override // oj8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // oj8
    public final boolean u() {
        TLRPC.Message message;
        u87 u87Var = MediaController.z().v0;
        if (u87Var == null) {
            return false;
        }
        if (!u87Var.g4() && ((message = u87Var.k) == null || !message.noforwards)) {
            long B0 = u87.B0(message);
            if (!vh3.B(B0) && !ah7.s1(u87Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override // oj8
    public final boolean x0() {
        return false;
    }

    @Override // oj8
    public final void C0(int i) {
    }

    @Override // oj8
    public final void H(View view) {
    }

    @Override // oj8
    public final void L(View view) {
    }

    @Override // oj8
    public final void O(tj8 tj8Var) {
    }

    @Override // oj8
    public final void R() {
    }

    @Override // oj8
    public final void T(float f) {
    }

    @Override // oj8
    public final void l(View view) {
    }

    @Override // oj8
    public final void l0(View view) {
    }

    @Override // oj8
    public final void n0() {
    }

    @Override // oj8
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override // oj8
    public final void w0(Canvas canvas, int i, int i2) {
    }
}
