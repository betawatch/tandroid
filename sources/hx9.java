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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hx9 implements en8 {
    public final hn8 a = bf3.c().k(this);
    public in8 b;

    @Override // en8
    public final boolean C2() {
        return false;
    }

    @Override // en8
    public final View E0() {
        return null;
    }

    @Override // en8
    public final boolean F() {
        TLRPC.Message message;
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var == null) {
            return false;
        }
        if (!bb7Var.h4() && ((message = bb7Var.k) == null || !message.noforwards)) {
            long B0 = bb7.B0(message);
            if (!si3.B(B0) && !mj7.s1(bb7Var.K1).E2(B0)) {
                return false;
            }
        }
        return true;
    }

    @Override // en8
    public final boolean J0() {
        return false;
    }

    @Override // en8
    public final int L0() {
        return 1;
    }

    @Override // en8
    public final int R1() {
        return 1;
    }

    @Override // en8
    public final boolean S() {
        return false;
    }

    @Override // en8
    public final boolean T(boolean z, float f, b8a b8aVar) {
        return false;
    }

    @Override // en8
    public final boolean U() {
        return false;
    }

    @Override // en8
    public final int U0() {
        return 1;
    }

    @Override // en8
    public final float Z1() {
        return 0.0f;
    }

    public final void a() {
        this.a.b();
    }

    @Override // en8
    public final boolean d1() {
        return false;
    }

    @Override // en8
    public final void f() {
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var != null) {
            MediaController.y().P(bb7Var, true);
        }
    }

    @Override // en8
    public final void g(long j) {
        bb7 bb7Var = MediaController.y().v0;
        long duration = getDuration();
        if (bb7Var == null || duration <= 0) {
            return;
        }
        MediaController.y().f0(bb7Var, j / duration);
    }

    @Override // en8
    public final boolean g1() {
        return false;
    }

    @Override // en8
    public final long getDuration() {
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var != null) {
            return (long) (bb7Var.M0() * 1000.0d);
        }
        return 0L;
    }

    @Override // en8
    public final boolean k() {
        return (MediaController.y().v0 == null || MediaController.y().G()) ? false : true;
    }

    @Override // en8
    public final void l() {
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var != null) {
            MediaController.y().Q(bb7Var);
        }
    }

    @Override // en8
    public final yo8 m1() {
        return null;
    }

    @Override // en8
    public final long n() {
        bb7 bb7Var = MediaController.y().v0;
        if (bb7Var == null) {
            return 0L;
        }
        return (long) (bb7Var.M0() * bb7Var.b0 * 1000.0d);
    }

    @Override // en8
    public final void p0(Rect rect) {
        rect.setEmpty();
    }

    @Override // en8
    public final View r0(LaunchActivity launchActivity) {
        return null;
    }

    @Override // en8
    public final boolean r1() {
        return false;
    }

    @Override // en8
    public final int v() {
        return 0;
    }

    @Override // en8
    public final void v1() {
        this.b = null;
        MediaController y = MediaController.y();
        boolean z = this.a.f;
        if (y.I0 == this) {
            y.I0 = null;
            vpc vpcVar = y.F0;
            if (vpcVar != null) {
                vpcVar.z0(null);
            }
            if (z) {
                y.l(true, true, false, false);
            }
        }
    }

    @Override // en8
    public final boolean v2() {
        return false;
    }

    @Override // en8
    public final void y(SurfaceTexture surfaceTexture, Bitmap bitmap) {
        surfaceTexture.release();
    }

    @Override // en8
    public final void A0(View view) {
    }

    @Override // en8
    public final void D2(int i) {
    }

    @Override // en8
    public final void K0(in8 in8Var) {
    }

    @Override // en8
    public final void K1(View view) {
    }

    @Override // en8
    public final void O1() {
    }

    @Override // en8
    public final void P0() {
    }

    @Override // en8
    public final void W0(float f) {
    }

    @Override // en8
    public final void o(View view) {
    }

    @Override // en8
    public final void s0(View view) {
    }

    @Override // en8
    public final void m2(int i, ArrayList arrayList) {
    }

    @Override // en8
    public final void p2(Canvas canvas, int i, int i2) {
    }
}
