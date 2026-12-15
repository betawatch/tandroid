// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rk8 extends tpc {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ nv7 q0;

    public /* synthetic */ rk8(nv7 nv7Var, byte b) {
        this.p0 = b;
        this.q0 = nv7Var;
    }

    @Override // tpc
    public final void f0() {
        byte b = this.p0;
        nv7 nv7Var = this.q0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) nv7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.V8) {
                    gp.F(S());
                    gp.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) nv7Var).V.a(false, true);
                break;
        }
    }

    @Override // tpc
    public final void g0() {
        byte b = this.p0;
        nv7 nv7Var = this.q0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) nv7Var;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.q1(true);
                if (!photoViewer.V8) {
                    gp.F(S());
                    gp.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) nv7Var).V.a(true, true);
                break;
        }
    }

    @Override // tpc
    public final void o0(long j) {
        switch (this.p0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.q0;
                if (photoViewer.s1) {
                    photoViewer.B1(j);
                }
                if (!photoViewer.V8) {
                    gp.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // tpc, vo8
    public final void onRenderedFirstFrame() {
        io8 e;
        switch (this.p0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.q0;
                boolean z = true;
                photoViewer.S = true;
                if (photoViewer.E2) {
                    photoViewer.f0.invalidate();
                }
                photoViewer.N2();
                if (!gp.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.V8) {
                    gp.F(S());
                    q94 q94Var = this.d;
                    float f = 1.0f;
                    if (q94Var != null && (e = q94Var.e()) != null) {
                        f = e.a;
                    }
                    gp.B(f);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // tpc
    public final void t0(boolean z) {
        switch (this.p0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.q0).V.a(z, true);
                break;
            default:
                super.t0(z);
                break;
        }
    }

    @Override // tpc
    public final void u0(float f) {
        switch (this.p0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.q0).V8) {
                    gp.B(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
