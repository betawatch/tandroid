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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sq9 implements lg8 {
    public final og8 a = oc3.b().k(this);
    public pg8 b;

    @Override // lg8
    public final boolean A0() {
        return false;
    }

    @Override // lg8
    public final boolean E() {
        return false;
    }

    @Override // lg8
    public final boolean E0() {
        return false;
    }

    @Override // lg8
    public final boolean G(boolean z, float f, n1a n1aVar) {
        return false;
    }

    @Override // lg8
    public final boolean H() {
        return false;
    }

    @Override // lg8
    public final void J(Rect rect) {
        rect.setEmpty();
    }

    @Override // lg8
    public final View K(LaunchActivity launchActivity) {
        return null;
    }

    @Override // lg8
    public final View P() {
        return null;
    }

    @Override // lg8
    public final boolean Q() {
        return false;
    }

    @Override // lg8
    public final int S() {
        return 1;
    }

    @Override // lg8
    public final int U() {
        return 1;
    }

    @Override // lg8
    public final boolean X() {
        return false;
    }

    @Override // lg8
    public final boolean Y() {
        return false;
    }

    public final void a() {
        this.a.b();
    }

    @Override // lg8
    public final fi8 a0() {
        return null;
    }

    @Override // lg8
    public final void b() {
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null) {
            MediaController.z().V(y57Var, true);
        }
    }

    @Override // lg8
    public final boolean d0() {
        return false;
    }

    @Override // lg8
    public final void g(long j) {
        y57 y57Var = MediaController.z().v0;
        long duration = getDuration();
        if (y57Var == null || duration <= 0) {
            return;
        }
        MediaController.z().l0(y57Var, j / duration);
    }

    @Override // lg8
    public final void g0() {
        this.b = null;
        MediaController z = MediaController.z();
        boolean z2 = this.a.f;
        if (z.I0 == this) {
            z.I0 = null;
            bic bicVar = z.F0;
            if (bicVar != null) {
                bicVar.z0(null);
            }
            if (z2) {
                z.m(true, true, false, false);
            }
        }
    }

    @Override // lg8
    public final long getDuration() {
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null) {
            return (long) (y57Var.L0() * 1000.0d);
        }
        return 0L;
    }

    @Override // lg8
    public final boolean i() {
        return (MediaController.z().v0 == null || MediaController.z().G()) ? false : true;
    }

    @Override // lg8
    public final void j() {
        y57 y57Var = MediaController.z().v0;
        if (y57Var != null) {
            MediaController.z().W(y57Var);
        }
    }

    @Override // lg8
    public final long k() {
        y57 y57Var = MediaController.z().v0;
        if (y57Var == null) {
            return 0L;
        }
        return (long) (y57Var.L0() * y57Var.b0 * 1000.0d);
    }

    @Override // lg8
    public final int q() {
        return 0;
    }

    @Override // lg8
    public final int q0() {
        return 1;
    }

    @Override // lg8
    public final float r0() {
        return 0.0f;
    }

    @Override // lg8
    public final void s(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // lg8
    public final boolean v() {
        TLRPC.Message message;
        y57 y57Var = MediaController.z().v0;
        if (y57Var == null) {
            return false;
        }
        if (!y57Var.f4() && ((message = y57Var.k) == null || !message.noforwards)) {
            long B0 = y57.B0(message);
            if (!fg3.B(B0) && !ce7.s1(y57Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override // lg8
    public final void T() {
    }

    @Override // lg8
    public final void p0() {
    }

    @Override // lg8
    public final void G0(int i) {
    }

    @Override // lg8
    public final void L(View view) {
    }

    @Override // lg8
    public final void N(View view) {
    }

    @Override // lg8
    public final void R(pg8 pg8Var) {
    }

    @Override // lg8
    public final void V(float f) {
    }

    @Override // lg8
    public final void l(View view) {
    }

    @Override // lg8
    public final void o0(View view) {
    }

    @Override // lg8
    public final void u0(int i, ArrayList arrayList) {
    }

    @Override // lg8
    public final void v0(Canvas canvas, int i, int i2) {
    }
}
