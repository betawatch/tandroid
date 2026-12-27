// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class us8 extends rle {
    public final /* synthetic */ byte v0;
    public final /* synthetic */ a38 w0;

    public /* synthetic */ us8(a38 a38Var, byte b) {
        this.v0 = b;
        this.w0 = a38Var;
    }

    @Override // rle
    public final void f0() {
        byte b = this.v0;
        a38 a38Var = this.w0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) a38Var;
                if (photoViewer.w4 == 0) {
                    photoViewer.r1(false);
                }
                if (!photoViewer.Y8) {
                    fq.F(S());
                    fq.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) a38Var).Y.a(false, true);
                break;
        }
    }

    @Override // rle
    public final void g0() {
        byte b = this.v0;
        a38 a38Var = this.w0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) a38Var;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.r1(true);
                if (!photoViewer.Y8) {
                    fq.F(S());
                    fq.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) a38Var).Y.a(true, true);
                break;
        }
    }

    @Override // rle
    public final void o0(long j) {
        switch (this.v0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                if (photoViewer.v1) {
                    photoViewer.C1(j);
                }
                if (!photoViewer.Y8) {
                    fq.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // rle, xw8
    public final void onRenderedFirstFrame() {
        jw8 k;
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
                if (!fq.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.Y8) {
                    fq.F(S());
                    td4 td4Var = this.d;
                    float f = 1.0f;
                    if (td4Var != null && (k = td4Var.k()) != null) {
                        f = k.a;
                    }
                    fq.B(f);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // rle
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

    @Override // rle
    public final void u0(float f) {
        switch (this.v0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.w0).Y8) {
                    fq.B(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
