// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ur8 extends cke {
    public final /* synthetic */ byte v0;
    public final /* synthetic */ m28 w0;

    public /* synthetic */ ur8(m28 m28Var, byte b) {
        this.v0 = b;
        this.w0 = m28Var;
    }

    @Override // cke
    public final void f0() {
        byte b = this.v0;
        m28 m28Var = this.w0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) m28Var;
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
                ((SecretMediaViewer) m28Var).Y.a(false, true);
                break;
        }
    }

    @Override // cke
    public final void g0() {
        byte b = this.v0;
        m28 m28Var = this.w0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) m28Var;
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
                ((SecretMediaViewer) m28Var).Y.a(true, true);
                break;
        }
    }

    @Override // cke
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

    @Override // cke, xv8
    public final void onRenderedFirstFrame() {
        jv8 k;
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
                    sd4 sd4Var = this.d;
                    float f = 1.0f;
                    if (sd4Var != null && (k = sd4Var.k()) != null) {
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

    @Override // cke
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

    @Override // cke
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
