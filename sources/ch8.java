// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ch8 extends llc {
    public final /* synthetic */ byte o0;
    public final /* synthetic */ zr7 p0;

    public /* synthetic */ ch8(zr7 zr7Var, byte b) {
        this.o0 = b;
        this.p0 = zr7Var;
    }

    @Override // llc
    public final void f0() {
        byte b = this.o0;
        zr7 zr7Var = this.p0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) zr7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.U8) {
                    so.F(S());
                    so.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) zr7Var).V.a(false, true);
                break;
        }
    }

    @Override // llc
    public final void g0() {
        byte b = this.o0;
        zr7 zr7Var = this.p0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) zr7Var;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q1(true);
                if (!photoViewer.U8) {
                    so.F(S());
                    so.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) zr7Var).V.a(true, true);
                break;
        }
    }

    @Override // llc
    public final void o0(long j) {
        switch (this.o0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.p0;
                if (photoViewer.s1) {
                    photoViewer.B1(j);
                }
                if (!photoViewer.U8) {
                    so.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // llc, gl8
    public final void onRenderedFirstFrame() {
        tk8 i;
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
                if (!so.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.U8) {
                    so.F(S());
                    t84 t84Var = this.d;
                    float f = 1.0f;
                    if (t84Var != null && (i = t84Var.i()) != null) {
                        f = i.a;
                    }
                    so.B(f);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // llc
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

    @Override // llc
    public final void u0(float f) {
        switch (this.o0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.p0).U8) {
                    so.B(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
