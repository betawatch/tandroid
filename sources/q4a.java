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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q4a implements wt8 {
    public final zt8 a = vg3.c().h(this);
    public au8 b;
    public a5a c;

    @Override // wt8
    public final boolean A() {
        return false;
    }

    @Override // wt8
    public final void C(Rect rect) {
        rect.setEmpty();
    }

    @Override // wt8
    public final View E(LaunchActivity launchActivity) {
        return null;
    }

    @Override // wt8
    public final boolean I() {
        ug7 ug7Var = MediaController.x().y0;
        z5a R1 = (ug7Var == null || !ug7Var.l4() || ug7Var.F0() == null) ? null : ug7Var.R1(y5a.a(ug7Var.F0().id));
        return R1 != null && MediaController.x().A(ug7Var) <= R1.e + 100;
    }

    @Override // wt8
    public final View L() {
        return null;
    }

    @Override // wt8
    public final boolean M() {
        return false;
    }

    @Override // wt8
    public final int Q() {
        return 1;
    }

    @Override // wt8
    public final int V() {
        return 1;
    }

    @Override // wt8
    public final boolean X() {
        return false;
    }

    @Override // wt8
    public final boolean Y() {
        return false;
    }

    @Override // wt8
    public final rv8 Z() {
        return null;
    }

    @Override // wt8
    public final void a() {
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null) {
            MediaController.x().P(ug7Var, true);
        }
    }

    @Override // wt8
    public final boolean a0() {
        return false;
    }

    public final void b() {
        this.a.b();
    }

    @Override // wt8
    public final void c(long j) {
        ug7 ug7Var = MediaController.x().y0;
        long duration = getDuration();
        if (ug7Var == null || duration <= 0) {
            return;
        }
        MediaController.x().f0(ug7Var, j / duration);
    }

    @Override // wt8
    public final void e0() {
        this.b = null;
        MediaController x = MediaController.x();
        boolean z = this.a.f;
        if (x.L0 == this) {
            x.L0 = null;
            b0d b0dVar = x.I0;
            if (b0dVar != null) {
                b0dVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    @Override // wt8
    public final boolean g() {
        return (MediaController.x().y0 == null || MediaController.x().G()) ? false : true;
    }

    @Override // wt8
    public final long getDuration() {
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null) {
            return (long) (ug7Var.M0() * 1000.0d);
        }
        return 0L;
    }

    @Override // wt8
    public final void i() {
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var != null) {
            MediaController.x().Q(ug7Var);
        }
    }

    @Override // wt8
    public final int i0() {
        return 1;
    }

    @Override // wt8
    public final long k() {
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var == null) {
            return 0L;
        }
        return (long) (ug7Var.M0() * ug7Var.b0 * 1000.0d);
    }

    @Override // wt8
    public final a5a o0() {
        ug7 ug7Var = MediaController.x().y0;
        z5a R1 = (ug7Var == null || !ug7Var.l4() || ug7Var.F0() == null) ? null : ug7Var.R1(y5a.a(ug7Var.F0().id));
        if (R1 == null) {
            return null;
        }
        a5a a5aVar = this.c;
        if (a5aVar == null) {
            a5aVar = new a5a();
            this.c = a5aVar;
        }
        a5aVar.f(R1, Math.max(0L, MediaController.x().A(ug7Var)));
        return this.c;
    }

    @Override // wt8
    public final int p() {
        return 0;
    }

    @Override // wt8
    public final float p0() {
        return 0.0f;
    }

    @Override // wt8
    public final void q(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // wt8
    public final boolean s() {
        TLRPC.Message message;
        ug7 ug7Var = MediaController.x().y0;
        if (ug7Var == null) {
            return false;
        }
        if (!ug7Var.k4() && ((message = ug7Var.k) == null || !message.noforwards)) {
            long B0 = ug7.B0(message);
            if (!gl3.B(B0) && !ep7.s1(ug7Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override // wt8
    public final boolean t() {
        return false;
    }

    @Override // wt8
    public final boolean u0() {
        TLRPC.Document F0;
        ug7 ug7Var = MediaController.x().y0;
        return (ug7Var == null || (F0 = ug7Var.F0()) == null || ug7Var.R1(y5a.a(F0.id)) == null) ? false : true;
    }

    @Override // wt8
    public final boolean x0() {
        return false;
    }

    @Override // wt8
    public final boolean y(boolean z, float f, vfa vfaVar) {
        return false;
    }

    @Override // wt8
    public final boolean y0() {
        return false;
    }

    @Override // wt8
    public final void T() {
    }

    @Override // wt8
    public final void h0() {
    }

    @Override // wt8
    public final void G(View view) {
    }

    @Override // wt8
    public final void J(View view) {
    }

    @Override // wt8
    public final void P(au8 au8Var) {
    }

    @Override // wt8
    public final void W(float f) {
    }

    @Override // wt8
    public final void f0(View view) {
    }

    @Override // wt8
    public final void l(View view) {
    }

    @Override // wt8
    public final void z0(int i) {
    }

    @Override // wt8
    public final void q0(int i, ArrayList arrayList) {
    }

    @Override // wt8
    public final void t0(Canvas canvas, int i, int i2) {
    }
}
