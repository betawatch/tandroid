// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tz0 implements nmc {
    public int a;
    public boolean b;
    public Object c;
    public Object d;

    public tz0(PhotoViewer photoViewer) {
        this.d = photoViewer;
    }

    public final vda a(sfa sfaVar) {
        vda vdaVar;
        synchronized (this.c) {
            int d = d();
            vdaVar = new vda(d, sfaVar);
            if (this.b) {
                vdaVar.o();
            } else {
                ((bt) this.d).put(Integer.valueOf(d), vdaVar);
            }
        }
        return vdaVar;
    }

    public final void b(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        Object obj = omc.g0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.e9;
            photoViewer.m();
            boolean z = true;
            if (photoViewer.d2 == 1) {
                photoViewer.k();
                photoViewer.b8 = -1L;
            }
            ph8 ph8Var = photoViewer.g0;
            if (ph8Var == null || !ph8Var.y) {
                llc llcVar = photoViewer.G2;
                if (llcVar == null || !llcVar.c0()) {
                    z = false;
                }
            } else {
                z = ph8Var.H;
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
        u58 u58Var = (u58) this.c;
        if (u58Var != null) {
            ol.r(u58Var);
            ((u58) this.c).run();
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        photoViewer.m();
        int i2 = photoViewer.d2;
        if (i2 == 1 && photoViewer.A2 != null) {
            Object obj = omc.g0;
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
        llc llcVar = photoViewer.G2;
        if (llcVar == null) {
            return;
        }
        if (llcVar.c0()) {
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
        if (lka.o() != 2) {
            if (((u58) this.c) == null) {
                u58 u58Var = new u58(this, (byte) 15);
                this.c = u58Var;
                ol.e3(u58Var, 100L);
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
