// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dh8 extends mlc {
    public final /* synthetic */ byte o0;
    public final /* synthetic */ as7 p0;

    public /* synthetic */ dh8(as7 as7Var, byte b) {
        this.o0 = b;
        this.p0 = as7Var;
    }

    @Override // mlc
    public final void f0() {
        byte b = this.o0;
        as7 as7Var = this.p0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) as7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.U8) {
                    to.F(S());
                    to.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) as7Var).V.a(false, true);
                break;
        }
    }

    @Override // mlc
    public final void g0() {
        byte b = this.o0;
        as7 as7Var = this.p0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) as7Var;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q1(true);
                if (!photoViewer.U8) {
                    to.F(S());
                    to.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) as7Var).V.a(true, true);
                break;
        }
    }

    @Override // mlc
    public final void o0(long j) {
        switch (this.o0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.p0;
                if (photoViewer.s1) {
                    photoViewer.B1(j);
                }
                if (!photoViewer.U8) {
                    to.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // mlc, hl8
    public final void onRenderedFirstFrame() {
        uk8 i;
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
                if (!to.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.U8) {
                    to.F(S());
                    u84 u84Var = this.d;
                    float f = 1.0f;
                    if (u84Var != null && (i = u84Var.i()) != null) {
                        f = i.a;
                    }
                    to.B(f);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // mlc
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

    @Override // mlc
    public final void u0(float f) {
        switch (this.o0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.p0).U8) {
                    to.B(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
