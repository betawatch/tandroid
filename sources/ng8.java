// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ng8 extends rkc {
    public final /* synthetic */ byte o0;
    public final /* synthetic */ kr7 p0;

    public /* synthetic */ ng8(kr7 kr7Var, byte b) {
        this.o0 = b;
        this.p0 = kr7Var;
    }

    @Override // rkc
    public final void f0() {
        byte b = this.o0;
        kr7 kr7Var = this.p0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) kr7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.U8) {
                    fo.F(S());
                    fo.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) kr7Var).V.a(false, true);
                break;
        }
    }

    @Override // rkc
    public final void g0() {
        byte b = this.o0;
        kr7 kr7Var = this.p0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) kr7Var;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q1(true);
                if (!photoViewer.U8) {
                    fo.F(S());
                    fo.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) kr7Var).V.a(true, true);
                break;
        }
    }

    @Override // rkc
    public final void o0(long j) {
        switch (this.o0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.p0;
                if (photoViewer.s1) {
                    photoViewer.B1(j);
                }
                if (!photoViewer.U8) {
                    fo.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // rkc, rk8
    public final void onRenderedFirstFrame() {
        ek8 i;
        switch (this.o0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.p0;
                boolean z = true;
                photoViewer.S = true;
                if (photoViewer.E2) {
                    photoViewer.f0.invalidate();
                }
                photoViewer.N2();
                if (!fo.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.U8) {
                    fo.F(S());
                    y74 y74Var = this.d;
                    float f = 1.0f;
                    if (y74Var != null && (i = y74Var.i()) != null) {
                        f = i.a;
                    }
                    fo.B(f);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // rkc
    public final void t0(boolean z) {
        switch (this.o0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.p0).V.a(z, true);
                break;
            default:
                super.t0(z);
                break;
        }
    }

    @Override // rkc
    public final void u0(float f) {
        switch (this.o0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.p0).U8) {
                    fo.B(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
