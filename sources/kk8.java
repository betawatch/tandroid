// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kk8 extends ccf {
    public final /* synthetic */ byte v0;
    public final /* synthetic */ uv7 w0;

    public /* synthetic */ kk8(uv7 uv7Var, byte b) {
        this.v0 = b;
        this.w0 = uv7Var;
    }

    @Override // ccf
    public final void f0() {
        byte b = this.v0;
        uv7 uv7Var = this.w0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) uv7Var;
                if (photoViewer.w4 == 0) {
                    photoViewer.r1(false);
                }
                if (!photoViewer.Y8) {
                    sp.F(S());
                    sp.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) uv7Var).Y.a(false, true);
                break;
        }
    }

    @Override // ccf
    public final void g0() {
        byte b = this.v0;
        uv7 uv7Var = this.w0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) uv7Var;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.r1(true);
                if (!photoViewer.Y8) {
                    sp.F(S());
                    sp.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) uv7Var).Y.a(true, true);
                break;
        }
    }

    @Override // ccf
    public final void o0(long j) {
        switch (this.v0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                if (photoViewer.v1) {
                    photoViewer.C1(j);
                }
                if (!photoViewer.Y8) {
                    sp.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // ccf, no8
    public final void onRenderedFirstFrame() {
        zn8 j;
        switch (this.v0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                boolean z = true;
                photoViewer.V = true;
                if (photoViewer.H2) {
                    photoViewer.i0.invalidate();
                }
                photoViewer.O2();
                if (!sp.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.Y8) {
                    sp.F(S());
                    ea4 ea4Var = this.d;
                    float f = 1.0f;
                    if (ea4Var != null && (j = ea4Var.j()) != null) {
                        f = j.a;
                    }
                    sp.B(f);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // ccf
    public final void t0(boolean z) {
        switch (this.v0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.w0).Y.a(z, true);
                break;
            default:
                super.t0(z);
                break;
        }
    }

    @Override // ccf
    public final void u0(float f) {
        switch (this.v0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.w0).Y8) {
                    sp.B(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
