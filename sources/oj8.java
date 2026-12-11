// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oj8 extends tnc {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ nu7 q0;

    public /* synthetic */ oj8(nu7 nu7Var, byte b) {
        this.p0 = b;
        this.q0 = nu7Var;
    }

    @Override // tnc
    public final void f0() {
        byte b = this.p0;
        nu7 nu7Var = this.q0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) nu7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.V8) {
                    fp.F(S());
                    fp.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) nu7Var).V.a(false, true);
                break;
        }
    }

    @Override // tnc
    public final void g0() {
        byte b = this.p0;
        nu7 nu7Var = this.q0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) nu7Var;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.q1(true);
                if (!photoViewer.V8) {
                    fp.F(S());
                    fp.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) nu7Var).V.a(true, true);
                break;
        }
    }

    @Override // tnc
    public final void o0(long j) {
        switch (this.p0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.q0;
                if (photoViewer.s1) {
                    photoViewer.B1(j);
                }
                if (!photoViewer.V8) {
                    fp.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // tnc, sn8
    public final void onRenderedFirstFrame() {
        fn8 j;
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
                if (!fp.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.V8) {
                    fp.F(S());
                    a94 a94Var = this.d;
                    float f = 1.0f;
                    if (a94Var != null && (j = a94Var.j()) != null) {
                        f = j.a;
                    }
                    fp.B(f);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // tnc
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

    @Override // tnc
    public final void u0(float f) {
        switch (this.p0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.q0).V8) {
                    fp.B(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
