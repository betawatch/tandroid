// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class if8 extends jjc {
    public final /* synthetic */ byte n0;
    public final /* synthetic */ hq7 o0;

    public /* synthetic */ if8(hq7 hq7Var, byte b) {
        this.n0 = b;
        this.o0 = hq7Var;
    }

    @Override // jjc
    public final void f0() {
        byte b = this.n0;
        hq7 hq7Var = this.o0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) hq7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.U8) {
                    go.F(S());
                    go.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) hq7Var).V.a(false, true);
                break;
        }
    }

    @Override // jjc
    public final void g0() {
        byte b = this.n0;
        hq7 hq7Var = this.o0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) hq7Var;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q1(true);
                if (!photoViewer.U8) {
                    go.F(S());
                    go.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) hq7Var).V.a(true, true);
                break;
        }
    }

    @Override // jjc
    public final void o0(long j) {
        switch (this.n0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.o0;
                if (photoViewer.s1) {
                    photoViewer.B1(j);
                }
                if (!photoViewer.U8) {
                    go.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // jjc, lj8
    public final void onRenderedFirstFrame() {
        yi8 f;
        switch (this.n0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.o0;
                boolean z = true;
                photoViewer.S = true;
                if (photoViewer.E2) {
                    photoViewer.f0.invalidate();
                }
                photoViewer.N2();
                if (!go.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.U8) {
                    go.F(S());
                    d74 d74Var = this.d;
                    float f2 = 1.0f;
                    if (d74Var != null && (f = d74Var.f()) != null) {
                        f2 = f.a;
                    }
                    go.B(f2);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // jjc
    public final void t0(boolean z) {
        switch (this.n0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.o0).V.a(z, true);
                break;
            default:
                super.t0(z);
                break;
        }
    }

    @Override // jjc
    public final void u0(float f) {
        switch (this.n0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.o0).U8) {
                    go.B(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
