// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lm8 extends ctc {
    public final /* synthetic */ byte q0;
    public final /* synthetic */ tw7 r0;

    public /* synthetic */ lm8(tw7 tw7Var, byte b) {
        this.q0 = b;
        this.r0 = tw7Var;
    }

    @Override // ctc
    public final void f0() {
        byte b = this.q0;
        tw7 tw7Var = this.r0;
        switch (b) {
            case 0:
                super.f0();
                PhotoViewer photoViewer = (PhotoViewer) tw7Var;
                if (photoViewer.t4 == 0) {
                    photoViewer.r1(false);
                }
                if (!photoViewer.V8) {
                    gp.F(S());
                    gp.z(false);
                    break;
                }
                break;
            default:
                super.f0();
                ((SecretMediaViewer) tw7Var).V.a(false, true);
                break;
        }
    }

    @Override // ctc
    public final void g0() {
        byte b = this.q0;
        tw7 tw7Var = this.r0;
        switch (b) {
            case 0:
                super.g0();
                PhotoViewer photoViewer = (PhotoViewer) tw7Var;
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.r1(true);
                if (!photoViewer.V8) {
                    gp.F(S());
                    gp.z(true);
                    break;
                }
                break;
            default:
                super.g0();
                ((SecretMediaViewer) tw7Var).V.a(true, true);
                break;
        }
    }

    @Override // ctc
    public final void o0(long j) {
        switch (this.q0) {
            case 0:
                p0(j, false);
                PhotoViewer photoViewer = (PhotoViewer) this.r0;
                if (photoViewer.s1) {
                    photoViewer.C1(j);
                }
                if (!photoViewer.V8) {
                    gp.F(j);
                    break;
                }
                break;
            default:
                super.o0(j);
                break;
        }
    }

    @Override // ctc, oq8
    public final void onRenderedFirstFrame() {
        bq8 f;
        switch (this.q0) {
            case 0:
                super.onRenderedFirstFrame();
                PhotoViewer photoViewer = (PhotoViewer) this.r0;
                boolean z = true;
                photoViewer.S = true;
                if (photoViewer.E2) {
                    photoViewer.f0.invalidate();
                }
                photoViewer.O2();
                if (!gp.w() && !photoViewer.r) {
                    z = false;
                }
                s0(z);
                if (!photoViewer.V8) {
                    gp.F(S());
                    o94 o94Var = this.d;
                    float f2 = 1.0f;
                    if (o94Var != null && (f = o94Var.f()) != null) {
                        f2 = f.a;
                    }
                    gp.B(f2);
                    break;
                }
                break;
            default:
                super.onRenderedFirstFrame();
                break;
        }
    }

    @Override // ctc
    public final void t0(boolean z) {
        switch (this.q0) {
            case 1:
                super.t0(z);
                ((SecretMediaViewer) this.r0).V.a(z, true);
                break;
            default:
                super.t0(z);
                break;
        }
    }

    @Override // ctc
    public final void u0(float f) {
        switch (this.q0) {
            case 0:
                super.u0(f);
                if (!((PhotoViewer) this.r0).V8) {
                    gp.B(f);
                    break;
                }
                break;
            default:
                super.u0(f);
                break;
        }
    }
}
