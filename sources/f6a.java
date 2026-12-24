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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f6a implements iv8 {
    public final lv8 a = zh3.c().h(this);
    public mv8 b;
    public p6a c;

    @Override // iv8
    public final boolean A0() {
        TLRPC.Document I0;
        fi7 fi7Var = MediaController.x().y0;
        return (fi7Var == null || (I0 = fi7Var.I0()) == null || fi7Var.V1(m7a.a(I0.id)) == null) ? false : true;
    }

    @Override // iv8
    public final boolean B() {
        return false;
    }

    @Override // iv8
    public final boolean C0() {
        return false;
    }

    @Override // iv8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // iv8
    public final boolean E0() {
        return false;
    }

    @Override // iv8
    public final View H(LaunchActivity launchActivity) {
        return null;
    }

    @Override // iv8
    public final boolean N() {
        fi7 fi7Var = MediaController.x().y0;
        n7a V1 = (fi7Var == null || !fi7Var.s4() || fi7Var.I0() == null) ? null : fi7Var.V1(m7a.a(fi7Var.I0().id));
        return V1 != null && MediaController.x().A(fi7Var) <= V1.e + 100;
    }

    @Override // iv8
    public final View Q() {
        return null;
    }

    @Override // iv8
    public final boolean R() {
        return false;
    }

    @Override // iv8
    public final int T() {
        return 1;
    }

    @Override // iv8
    public final int Y() {
        return 1;
    }

    @Override // iv8
    public final void a() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            MediaController.x().P(fi7Var, true);
        }
    }

    @Override // iv8
    public final boolean a0() {
        return false;
    }

    public final void b() {
        this.a.b();
    }

    @Override // iv8
    public final boolean b0() {
        return false;
    }

    @Override // iv8
    public final void c(long j) {
        fi7 fi7Var = MediaController.x().y0;
        long duration = getDuration();
        if (fi7Var == null || duration <= 0) {
            return;
        }
        MediaController.x().f0(fi7Var, j / duration);
    }

    @Override // iv8
    public final ex8 c0() {
        return null;
    }

    @Override // iv8
    public final boolean d0() {
        return false;
    }

    @Override // iv8
    public final boolean g() {
        return (MediaController.x().y0 == null || MediaController.x().G()) ? false : true;
    }

    @Override // iv8
    public final long getDuration() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            return (long) (fi7Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override // iv8
    public final void h0() {
        this.b = null;
        MediaController x = MediaController.x();
        boolean z = this.a.f;
        if (x.L0 == this) {
            x.L0 = null;
            m2d m2dVar = x.I0;
            if (m2dVar != null) {
                m2dVar.z0(null);
            }
            if (z) {
                x.l(true, true, false, false);
            }
        }
    }

    @Override // iv8
    public final void i() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var != null) {
            MediaController.x().Q(fi7Var);
        }
    }

    @Override // iv8
    public final long k() {
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var == null) {
            return 0L;
        }
        return (long) (fi7Var.P0() * fi7Var.b0 * 1000.0d);
    }

    @Override // iv8
    public final int p() {
        return 0;
    }

    @Override // iv8
    public final int p0() {
        return 1;
    }

    @Override // iv8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // iv8
    public final boolean s() {
        TLRPC.Message message;
        fi7 fi7Var = MediaController.x().y0;
        if (fi7Var == null) {
            return false;
        }
        if (!fi7Var.r4() && ((message = fi7Var.k) == null || !message.noforwards)) {
            long E0 = fi7.E0(message);
            if (!km3.B(E0) && !pq7.v1(fi7Var.K1).H2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override // iv8
    public final p6a s0() {
        fi7 fi7Var = MediaController.x().y0;
        n7a V1 = (fi7Var == null || !fi7Var.s4() || fi7Var.I0() == null) ? null : fi7Var.V1(m7a.a(fi7Var.I0().id));
        if (V1 == null) {
            return null;
        }
        p6a p6aVar = this.c;
        if (p6aVar == null) {
            p6aVar = new p6a();
            this.c = p6aVar;
        }
        p6aVar.f(V1, Math.max(0L, MediaController.x().A(fi7Var)));
        return this.c;
    }

    @Override // iv8
    public final float t0() {
        return 0.0f;
    }

    @Override // iv8
    public final boolean y() {
        return false;
    }

    @Override // iv8
    public final boolean z(boolean z, float f, lha lhaVar) {
        return false;
    }

    @Override // iv8
    public final void W() {
    }

    @Override // iv8
    public final void n0() {
    }

    @Override // iv8
    public final void F0(int i) {
    }

    @Override // iv8
    public final void I(View view) {
    }

    @Override // iv8
    public final void O(View view) {
    }

    @Override // iv8
    public final void S(mv8 mv8Var) {
    }

    @Override // iv8
    public final void Z(float f) {
    }

    @Override // iv8
    public final void j0(View view) {
    }

    @Override // iv8
    public final void l(View view) {
    }

    @Override // iv8
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override // iv8
    public final void z0(Canvas canvas, int i, int i2) {
    }
}
