// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hz0 implements tlc {
    public int a;
    public boolean b;
    public Object c;
    public Object d;

    public hz0(PhotoViewer photoViewer) {
        this.d = photoViewer;
    }

    public final hda a(efa efaVar) {
        hda hdaVar;
        synchronized (this.c) {
            int d = d();
            hdaVar = new hda(d, efaVar);
            if (this.b) {
                hdaVar.o();
            } else {
                ((os) this.d).put(Integer.valueOf(d), hdaVar);
            }
        }
        return hdaVar;
    }

    public final void b(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        Object obj = ulc.g0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.e9;
            photoViewer.m();
            boolean z = true;
            if (photoViewer.d2 == 1) {
                photoViewer.k();
                photoViewer.b8 = -1L;
            }
            ah8 ah8Var = photoViewer.g0;
            if (ah8Var == null || !ah8Var.y) {
                rkc rkcVar = photoViewer.G2;
                if (rkcVar == null || !rkcVar.c0()) {
                    z = false;
                }
            } else {
                z = ah8Var.H;
            }
            this.b = z;
            if (z) {
                photoViewer.H2 = false;
                photoViewer.p1();
                photoViewer.f0.invalidate();
            }
        }
    }

    public final void c(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        f58 f58Var = (f58) this.c;
        if (f58Var != null) {
            gl.r(f58Var);
            ((f58) this.c).run();
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        photoViewer.m();
        int i2 = photoViewer.d2;
        if (i2 == 1 && photoViewer.A2 != null) {
            Object obj = ulc.g0;
            if (i == 2) {
                photoViewer.k();
                photoViewer.b8 = photoViewer.B8;
                if (photoViewer.c8 == this.a) {
                    photoViewer.n();
                    return;
                }
                return;
            }
        }
        if (i2 == 1 || this.b) {
            photoViewer.H2 = false;
            photoViewer.r1();
        }
    }

    public final int d() {
        int i;
        synchronized (this.c) {
            i = this.a;
            this.a = i + 1;
        }
        return i;
    }

    public final void e(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        rkc rkcVar = photoViewer.G2;
        if (rkcVar == null) {
            return;
        }
        if (rkcVar.c0()) {
            photoViewer.H2 = false;
            photoViewer.G2.f0();
            photoViewer.f0.invalidate();
        }
        g(2);
        f(f);
        photoViewer.q3.h(false, 1.0f);
        photoViewer.Y7.setProgress(f);
        photoViewer.P2();
    }

    public final void f(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        this.a = (int) (photoViewer.o8 * f);
        if (wja.o() != 2) {
            if (((f58) this.c) == null) {
                f58 f58Var = new f58(this, (byte) 16);
                this.c = f58Var;
                gl.e3(f58Var, 100L);
                return;
            }
            return;
        }
        photoViewer.C1(this.a);
        if (photoViewer.d2 == 1) {
            long j = this.a;
            photoViewer.d8 = j;
            if (photoViewer.c8 != j) {
                photoViewer.c8 = -1L;
            }
        }
        this.c = null;
    }

    public final void g(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        if (photoViewer.d2 == 1) {
            if (i == 0) {
                float progress = photoViewer.Y7.getProgress();
                photoViewer.C8 = progress;
                photoViewer.B8 = (long) (photoViewer.o8 * 1000.0f * progress);
            } else if (photoViewer.D1 != null) {
                if (photoViewer.Y7.getLeftProgress() > photoViewer.C8 || photoViewer.Y7.getRightProgress() < photoViewer.C8) {
                    photoViewer.D1.setVideoThumbVisible(false);
                    float f = photoViewer.o8 * 1000.0f;
                    if (i == 1) {
                        photoViewer.B8 = (long) (photoViewer.Y7.getLeftProgress() * f);
                    } else {
                        photoViewer.B8 = (long) (photoViewer.Y7.getRightProgress() * f);
                    }
                    photoViewer.b8 = -1L;
                }
            }
        }
    }
}
