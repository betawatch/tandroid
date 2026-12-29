// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cm8 extends yff {
    public final /* synthetic */ byte v0;
    public final /* synthetic */ ax7 w0;

    public /* synthetic */ cm8(ax7 ax7Var, byte b) {
        this.v0 = b;
        this.w0 = ax7Var;
    }

    @Override // yff
    public final void f0() {
        byte b = this.v0;
        ax7 ax7Var = this.w0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) ax7Var;
                if (photoViewer.w4 == 0) {
                    photoViewer.r1(false);
                }
                if (!photoViewer.c9) {
                    sp.F(S());
                    sp.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) ax7Var).Y.a(false, true);
                break;
        }
    }

    @Override // yff
    public final void g0() {
        byte b = this.v0;
        ax7 ax7Var = this.w0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) ax7Var;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.r1(true);
                if (!photoViewer.c9) {
                    sp.F(S());
                    sp.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) ax7Var).Y.a(true, true);
                break;
        }
    }

    @Override // yff
    public final void o0(long j) {
        switch (this.v0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                if (photoViewer.v1) {
                    photoViewer.C1(j);
                }
                if (!photoViewer.c9) {
                    sp.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // yff, fq8
    public final void onRenderedFirstFrame() {
        rp8 j;
        switch (this.v0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                boolean z = true;
                photoViewer.V = true;
                if (photoViewer.H2) {
                    photoViewer.i0.invalidate();
                }
                photoViewer.P2();
                if (!sp.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.c9) {
                    sp.F(S());
                    fa4 fa4Var = this.d;
                    float f = 1.0f;
                    if (fa4Var != null && (j = fa4Var.j()) != null) {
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

    @Override // yff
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

    @Override // yff
    public final void u0(float f) {
        switch (this.v0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.w0).c9) {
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
