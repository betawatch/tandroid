// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mg8 extends okc {
    public final /* synthetic */ byte o0;
    public final /* synthetic */ jr7 p0;

    public /* synthetic */ mg8(jr7 jr7Var, byte b) {
        this.o0 = b;
        this.p0 = jr7Var;
    }

    @Override // okc
    public final void f0() {
        byte b = this.o0;
        jr7 jr7Var = this.p0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) jr7Var;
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
                ((SecretMediaViewer) jr7Var).V.a(false, true);
                break;
        }
    }

    @Override // okc
    public final void g0() {
        byte b = this.o0;
        jr7 jr7Var = this.p0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) jr7Var;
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
                ((SecretMediaViewer) jr7Var).V.a(true, true);
                break;
        }
    }

    @Override // okc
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

    @Override // okc, pk8
    public final void onRenderedFirstFrame() {
        ck8 i;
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
                    z74 z74Var = this.d;
                    float f = 1.0f;
                    if (z74Var != null && (i = z74Var.i()) != null) {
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

    @Override // okc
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

    @Override // okc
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
