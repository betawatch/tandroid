// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ne8 extends aof {
    public final /* synthetic */ byte v0;
    public final /* synthetic */ fq7 w0;

    public /* synthetic */ ne8(fq7 fq7Var, byte b) {
        this.v0 = b;
        this.w0 = fq7Var;
    }

    @Override // aof
    public final void f0() {
        byte b = this.v0;
        fq7 fq7Var = this.w0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) fq7Var;
                if (photoViewer.w4 == 0) {
                    photoViewer.r1(false);
                }
                if (!photoViewer.c9) {
                    up.H(S());
                    up.B(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) fq7Var).Y.a(false, true);
                break;
        }
    }

    @Override // aof
    public final void g0() {
        byte b = this.v0;
        fq7 fq7Var = this.w0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) fq7Var;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.r1(true);
                if (!photoViewer.c9) {
                    up.H(S());
                    up.B(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) fq7Var).Y.a(true, true);
                break;
        }
    }

    @Override // aof
    public final void o0(long j) {
        switch (this.v0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.w0;
                if (photoViewer.v1) {
                    photoViewer.C1(j);
                }
                if (!photoViewer.c9) {
                    up.H(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // aof, ri8
    public final void onRenderedFirstFrame() {
        di8 g;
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
                if (!up.x() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.c9) {
                    up.H(S());
                    m64 m64Var = this.d;
                    float f = 1.0f;
                    if (m64Var != null && (g = m64Var.g()) != null) {
                        f = g.a;
                    }
                    up.D(f);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // aof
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

    @Override // aof
    public final void u0(float f) {
        switch (this.v0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.w0).c9) {
                    up.D(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
