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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e5a implements iu8 {
    public final lu8 a = xh3.c().h(this);
    public mu8 b;
    public o5a c;

    @Override // iu8
    public final boolean A0() {
        TLRPC.Document I0;
        qh7 qh7Var = MediaController.x().y0;
        return (qh7Var == null || (I0 = qh7Var.I0()) == null || qh7Var.V1(m6a.a(I0.id)) == null) ? false : true;
    }

    @Override // iu8
    public final boolean B() {
        return false;
    }

    @Override // iu8
    public final boolean D0() {
        return false;
    }

    @Override // iu8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // iu8
    public final boolean E0() {
        return false;
    }

    @Override // iu8
    public final View H(LaunchActivity launchActivity) {
        return null;
    }

    @Override // iu8
    public final boolean N() {
        qh7 qh7Var = MediaController.x().y0;
        n6a V1 = (qh7Var == null || !qh7Var.s4() || qh7Var.I0() == null) ? null : qh7Var.V1(m6a.a(qh7Var.I0().id));
        return V1 != null && MediaController.x().A(qh7Var) <= V1.e + 100;
    }

    @Override // iu8
    public final View Q() {
        return null;
    }

    @Override // iu8
    public final boolean R() {
        return false;
    }

    @Override // iu8
    public final int T() {
        return 1;
    }

    @Override // iu8
    public final int Y() {
        return 1;
    }

    @Override // iu8
    public final void a() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            MediaController.x().P(qh7Var, true);
        }
    }

    @Override // iu8
    public final boolean a0() {
        return false;
    }

    public final void b() {
        this.a.b();
    }

    @Override // iu8
    public final boolean b0() {
        return false;
    }

    @Override // iu8
    public final void c(long j) {
        qh7 qh7Var = MediaController.x().y0;
        long duration = getDuration();
        if (qh7Var == null || duration <= 0) {
            return;
        }
        MediaController.x().f0(qh7Var, j / duration);
    }

    @Override // iu8
    public final ew8 c0() {
        return null;
    }

    @Override // iu8
    public final boolean d0() {
        return false;
    }

    @Override // iu8
    public final boolean g() {
        return (MediaController.x().y0 == null || MediaController.x().G()) ? false : true;
    }

    @Override // iu8
    public final void g0() {
        this.b = null;
        MediaController x = MediaController.x();
        boolean z = this.a.f;
        if (x.L0 == this) {
            x.L0 = null;
            a1d a1dVar = x.I0;
            if (a1dVar != null) {
                a1dVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    @Override // iu8
    public final long getDuration() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            return (long) (qh7Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override // iu8
    public final void i() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var != null) {
            MediaController.x().Q(qh7Var);
        }
    }

    @Override // iu8
    public final long k() {
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var == null) {
            return 0L;
        }
        return (long) (qh7Var.P0() * qh7Var.b0 * 1000.0d);
    }

    @Override // iu8
    public final int p() {
        return 0;
    }

    @Override // iu8
    public final int q0() {
        return 1;
    }

    @Override // iu8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // iu8
    public final boolean s() {
        TLRPC.Message message;
        qh7 qh7Var = MediaController.x().y0;
        if (qh7Var == null) {
            return false;
        }
        if (!qh7Var.r4() && ((message = qh7Var.k) == null || !message.noforwards)) {
            long E0 = qh7.E0(message);
            if (!im3.B(E0) && !cq7.w1(qh7Var.K1).I2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override // iu8
    public final o5a s0() {
        qh7 qh7Var = MediaController.x().y0;
        n6a V1 = (qh7Var == null || !qh7Var.s4() || qh7Var.I0() == null) ? null : qh7Var.V1(m6a.a(qh7Var.I0().id));
        if (V1 == null) {
            return null;
        }
        o5a o5aVar = this.c;
        if (o5aVar == null) {
            o5aVar = new o5a();
            this.c = o5aVar;
        }
        o5aVar.f(V1, Math.max(0L, MediaController.x().A(qh7Var)));
        return this.c;
    }

    @Override // iu8
    public final float t0() {
        return 0.0f;
    }

    @Override // iu8
    public final boolean y() {
        return false;
    }

    @Override // iu8
    public final boolean z(boolean z, float f, lga lgaVar) {
        return false;
    }

    @Override // iu8
    public final void W() {
    }

    @Override // iu8
    public final void n0() {
    }

    @Override // iu8
    public final void F0(int i) {
    }

    @Override // iu8
    public final void I(View view) {
    }

    @Override // iu8
    public final void O(View view) {
    }

    @Override // iu8
    public final void S(mu8 mu8Var) {
    }

    @Override // iu8
    public final void Z(float f) {
    }

    @Override // iu8
    public final void j0(View view) {
    }

    @Override // iu8
    public final void l(View view) {
    }

    @Override // iu8
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override // iu8
    public final void z0(Canvas canvas, int i, int i2) {
    }
}
