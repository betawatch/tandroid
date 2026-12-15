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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dx9 implements an8 {
    public final dn8 a = bf3.c().k(this);
    public en8 b;

    @Override // an8
    public final boolean C2() {
        return false;
    }

    @Override // an8
    public final View E0() {
        return null;
    }

    @Override // an8
    public final boolean F() {
        TLRPC.Message message;
        xa7 xa7Var = MediaController.y().v0;
        if (xa7Var == null) {
            return false;
        }
        if (!xa7Var.h4() && ((message = xa7Var.k) == null || !message.noforwards)) {
            long B0 = xa7.B0(message);
            if (!ri3.B(B0) && !ij7.s1(xa7Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override // an8
    public final boolean J0() {
        return false;
    }

    @Override // an8
    public final int L0() {
        return 1;
    }

    @Override // an8
    public final int R1() {
        return 1;
    }

    @Override // an8
    public final boolean S() {
        return false;
    }

    @Override // an8
    public final boolean T(boolean z, float f, x7a x7aVar) {
        return false;
    }

    @Override // an8
    public final boolean U() {
        return false;
    }

    @Override // an8
    public final int U0() {
        return 1;
    }

    @Override // an8
    public final float Z1() {
        return 0.0f;
    }

    public final void a() {
        this.a.b();
    }

    @Override // an8
    public final boolean d1() {
        return false;
    }

    @Override // an8
    public final void f() {
        xa7 xa7Var = MediaController.y().v0;
        if (xa7Var != null) {
            MediaController.y().P(xa7Var, true);
        }
    }

    @Override // an8
    public final void g(long j) {
        xa7 xa7Var = MediaController.y().v0;
        long duration = getDuration();
        if (xa7Var == null || duration <= 0) {
            return;
        }
        MediaController.y().f0(xa7Var, j / duration);
    }

    @Override // an8
    public final boolean g1() {
        return false;
    }

    @Override // an8
    public final long getDuration() {
        xa7 xa7Var = MediaController.y().v0;
        if (xa7Var != null) {
            return (long) (xa7Var.M0() * 1000.0d);
        }
        return 0L;
    }

    @Override // an8
    public final boolean k() {
        return (MediaController.y().v0 == null || MediaController.y().G()) ? false : true;
    }

    @Override // an8
    public final void l() {
        xa7 xa7Var = MediaController.y().v0;
        if (xa7Var != null) {
            MediaController.y().Q(xa7Var);
        }
    }

    @Override // an8
    public final uo8 m1() {
        return null;
    }

    @Override // an8
    public final long n() {
        xa7 xa7Var = MediaController.y().v0;
        if (xa7Var == null) {
            return 0L;
        }
        return (long) (xa7Var.M0() * xa7Var.b0 * 1000.0d);
    }

    @Override // an8
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override // an8
    public final View r0(LaunchActivity launchActivity) {
        return null;
    }

    @Override // an8
    public final boolean r1() {
        return false;
    }

    @Override // an8
    public final int v() {
        return 0;
    }

    @Override // an8
    public final void v1() {
        this.b = null;
        MediaController y = MediaController.y();
        boolean z = this.a.f;
        if (y.I0 == this) {
            y.I0 = null;
            mpc mpcVar = y.F0;
            if (mpcVar != null) {
                mpcVar.z0(null);
            }
            if (z) {
                y.l(true, true, false, false);
            }
        }
    }

    @Override // an8
    public final boolean v2() {
        return false;
    }

    @Override // an8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // an8
    public final void A0(View view) {
    }

    @Override // an8
    public final void D2(int i) {
    }

    @Override // an8
    public final void K0(en8 en8Var) {
    }

    @Override // an8
    public final void K1(View view) {
    }

    @Override // an8
    public final void O1() {
    }

    @Override // an8
    public final void P0() {
    }

    @Override // an8
    public final void W0(float f) {
    }

    @Override // an8
    public final void o(View view) {
    }

    @Override // an8
    public final void s0(View view) {
    }

    @Override // an8
    public final void m2(int i, ArrayList arrayList) {
    }

    @Override // an8
    public final void p2(Canvas canvas, int i, int i2) {
    }
}
