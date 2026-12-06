// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class si8 extends inc {
    public final /* synthetic */ byte o0;
    public final /* synthetic */ ut7 p0;

    public /* synthetic */ si8(ut7 ut7Var, byte b) {
        this.o0 = b;
        this.p0 = ut7Var;
    }

    @Override // inc
    public final void f0() {
        byte b = this.o0;
        ut7 ut7Var = this.p0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) ut7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.q1(false);
                }
                if (!photoViewer.U8) {
                    yo.F(S());
                    yo.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) ut7Var).V.a(false, true);
                break;
        }
    }

    @Override // inc
    public final void g0() {
        byte b = this.o0;
        ut7 ut7Var = this.p0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) ut7Var;
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.q1(true);
                if (!photoViewer.U8) {
                    yo.F(S());
                    yo.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) ut7Var).V.a(true, true);
                break;
        }
    }

    @Override // inc
    public final void o0(long j) {
        switch (this.o0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.p0;
                if (photoViewer.s1) {
                    photoViewer.B1(j);
                }
                if (!photoViewer.U8) {
                    yo.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // inc, vm8
    public final void onRenderedFirstFrame() {
        im8 j;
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
                if (!yo.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.U8) {
                    yo.F(S());
                    x84 x84Var = this.d;
                    float f = 1.0f;
                    if (x84Var != null && (j = x84Var.j()) != null) {
                        f = j.a;
                    }
                    yo.B(f);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // inc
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

    @Override // inc
    public final void u0(float f) {
        switch (this.o0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.p0).U8) {
                    yo.B(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
