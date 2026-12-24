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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ez9 implements wo8 {
    public final zo8 a = xe3.c().k(this);
    public ap8 b;

    @Override // wo8
    public final boolean C() {
        return false;
    }

    @Override // wo8
    public final boolean E(boolean z, float f, y9a y9aVar) {
        return false;
    }

    @Override // wo8
    public final boolean F() {
        return false;
    }

    @Override // wo8
    public final void H(Rect rect) {
        rect.setEmpty();
    }

    @Override // wo8
    public final View J(LaunchActivity launchActivity) {
        return null;
    }

    @Override // wo8
    public final View O() {
        return null;
    }

    @Override // wo8
    public final boolean P() {
        return false;
    }

    @Override // wo8
    public final int S() {
        return 1;
    }

    @Override // wo8
    public final int X() {
        return 1;
    }

    public final void a() {
        this.a.b();
    }

    @Override // wo8
    public final boolean a0() {
        return false;
    }

    @Override // wo8
    public final boolean b0() {
        return false;
    }

    @Override // wo8
    public final void c() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            MediaController.y().P(fc7Var, true);
        }
    }

    @Override // wo8
    public final void d(long j) {
        fc7 fc7Var = MediaController.y().v0;
        long duration = getDuration();
        if (fc7Var == null || duration <= 0) {
            return;
        }
        MediaController.y().f0(fc7Var, j / duration);
    }

    @Override // wo8
    public final qq8 d0() {
        return null;
    }

    @Override // wo8
    public final boolean f0() {
        return false;
    }

    @Override // wo8
    public final void g0() {
        this.b = null;
        MediaController y = MediaController.y();
        boolean z = this.a.f;
        if (y.I0 == this) {
            y.I0 = null;
            ctc ctcVar = y.F0;
            if (ctcVar != null) {
                ctcVar.z0(null);
            }
            if (z) {
                y.l(true, true, false, false);
            }
        }
    }

    @Override // wo8
    public final long getDuration() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            return (long) (fc7Var.P0() * 1000.0d);
        }
        return 0L;
    }

    @Override // wo8
    public final boolean i() {
        return (MediaController.y().v0 == null || MediaController.y().G()) ? false : true;
    }

    @Override // wo8
    public final void j() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var != null) {
            MediaController.y().Q(fc7Var);
        }
    }

    @Override // wo8
    public final long k() {
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var == null) {
            return 0L;
        }
        return (long) (fc7Var.P0() * fc7Var.b0 * 1000.0d);
    }

    @Override // wo8
    public final int n() {
        return 0;
    }

    @Override // wo8
    public final int n0() {
        return 1;
    }

    @Override // wo8
    public final float o0() {
        return 0.0f;
    }

    @Override // wo8
    public final void p(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // wo8
    public final boolean t() {
        TLRPC.Message message;
        fc7 fc7Var = MediaController.y().v0;
        if (fc7Var == null) {
            return false;
        }
        if (!fc7Var.p4() && ((message = fc7Var.k) == null || !message.noforwards)) {
            long E0 = fc7.E0(message);
            if (!qi3.B(E0) && !pk7.u1(fc7Var.K1).F2(E0)) {
                return false;
            }
        }
        return true;
    }

    @Override // wo8
    public final boolean w0() {
        return false;
    }

    @Override // wo8
    public final boolean x0() {
        return false;
    }

    @Override // wo8
    public final void V() {
    }

    @Override // wo8
    public final void k0() {
    }

    @Override // wo8
    public final void L(View view) {
    }

    @Override // wo8
    public final void M(View view) {
    }

    @Override // wo8
    public final void R(ap8 ap8Var) {
    }

    @Override // wo8
    public final void Y(float f) {
    }

    @Override // wo8
    public final void h0(View view) {
    }

    @Override // wo8
    public final void l(View view) {
    }

    @Override // wo8
    public final void z0(int i) {
    }

    @Override // wo8
    public final void q0(int i, ArrayList arrayList) {
    }

    @Override // wo8
    public final void s0(Canvas canvas, int i, int i2) {
    }
}
