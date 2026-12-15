// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sk8 extends vpc {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ ov7 q0;

    public /* synthetic */ sk8(ov7 ov7Var, byte b) {
        this.p0 = b;
        this.q0 = ov7Var;
    }

    @Override // vpc
    public final void f0() {
        byte b = this.p0;
        ov7 ov7Var = this.q0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) ov7Var;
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
                ((SecretMediaViewer) ov7Var).V.a(false, true);
                break;
        }
    }

    @Override // vpc
    public final void g0() {
        byte b = this.p0;
        ov7 ov7Var = this.q0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) ov7Var;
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
                ((SecretMediaViewer) ov7Var).V.a(true, true);
                break;
        }
    }

    @Override // vpc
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

    @Override // vpc, wo8
    public final void onRenderedFirstFrame() {
        jo8 e;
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
                    r94 r94Var = this.d;
                    float f = 1.0f;
                    if (r94Var != null && (e = r94Var.e()) != null) {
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

    @Override // vpc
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

    @Override // vpc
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
