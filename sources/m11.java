// default package

import android.graphics.drawable.Drawable;
import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m11 implements hle {
    public int a;
    public boolean b;
    public Object c;
    public Object d;

    public m11(byte b) {
        switch (b) {
            case 3:
                this.c = new Object();
                this.d = new pu(0);
                break;
            default:
                this.c = ByteBuffer.allocateDirect(2048).order(ByteOrder.nativeOrder());
                this.d = new float[4];
                break;
        }
    }

    public final tpa a(vra vraVar) {
        tpa tpaVar;
        synchronized (this.c) {
            int d = d();
            tpaVar = new tpa(d, vraVar);
            if (this.b) {
                tpaVar.o();
            } else {
                ((pu) this.d).put(Integer.valueOf(d), tpaVar);
            }
        }
        return tpaVar;
    }

    public final void b(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        Object obj = ile.v0;
        if (i == 2) {
            Drawable[] drawableArr = PhotoViewer.i9;
            photoViewer.n();
            boolean z = true;
            if (photoViewer.g2 == 1) {
                photoViewer.l();
                photoViewer.f8 = -1L;
            }
            hs8 hs8Var = photoViewer.j0;
            if (hs8Var == null || !hs8Var.y) {
                cke ckeVar = photoViewer.J2;
                if (ckeVar == null || !ckeVar.c0()) {
                    z = false;
                }
            } else {
                z = hs8Var.K;
            }
            this.b = z;
            if (z) {
                photoViewer.K2 = false;
                photoViewer.q1();
                photoViewer.i0.invalidate();
            }
        }
    }

    public final void c(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        vo8 vo8Var = (vo8) this.c;
        if (vo8Var != null) {
            an.r(vo8Var);
            ((vo8) this.c).run();
        }
        Drawable[] drawableArr = PhotoViewer.i9;
        photoViewer.n();
        int i2 = photoViewer.g2;
        if (i2 == 1 && photoViewer.D2 != null) {
            Object obj = ile.v0;
            if (i == 2) {
                photoViewer.l();
                photoViewer.f8 = photoViewer.F8;
                if (photoViewer.g8 == this.a) {
                    photoViewer.o();
                    return;
                }
                return;
            }
        }
        if (i2 == 1 || this.b) {
            photoViewer.K2 = false;
            photoViewer.s1();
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
        if (photoViewer.J2 == null) {
            return;
        }
        if (photoViewer.g2 == 1) {
            i(0);
        }
        g(f);
    }

    public final void f(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        cke ckeVar = photoViewer.J2;
        if (ckeVar == null) {
            return;
        }
        if (ckeVar.c0()) {
            photoViewer.K2 = false;
            photoViewer.J2.f0();
            photoViewer.i0.invalidate();
        }
        i(2);
        g(f);
        photoViewer.t3.h(false, 1.0f);
        photoViewer.c8.setProgress(f);
        photoViewer.Q2();
    }

    public final void g(float f) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        this.a = (int) (photoViewer.s8 * f);
        byte b = 2;
        if (pwa.o() != 2) {
            if (((vo8) this.c) == null) {
                vo8 vo8Var = new vo8(this, b);
                this.c = vo8Var;
                an.i3(vo8Var, 100L);
                return;
            }
            return;
        }
        photoViewer.D1(this.a);
        if (photoViewer.g2 == 1) {
            long j = this.a;
            photoViewer.h8 = j;
            if (photoViewer.g8 != j) {
                photoViewer.g8 = -1L;
            }
        }
        this.c = null;
    }

    public final int h(float[] fArr) {
        float[] fArr2 = (float[]) this.d;
        ByteBuffer byteBuffer = (ByteBuffer) this.c;
        if (this.a == 0) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            int i = iArr[0];
            this.a = i;
            GLES20.glBindTexture(3553, i);
            GLES20.glTexParameteri(3553, 10241, 9728);
            GLES20.glTexParameteri(3553, 10240, 9728);
            GLES20.glTexParameteri(3553, 10242, 10497);
            GLES20.glTexParameteri(3553, 10243, 33071);
        }
        boolean z = this.b;
        int i2 = 0;
        while (true) {
            if (!z) {
                System.arraycopy(fArr, 0, fArr2, 0, 4);
                byteBuffer.position(0);
                for (int i3 = 0; i3 < 512; i3++) {
                    int max = Math.max(0, Math.min(65535, Math.round(b6a.b(i3, fArr) * 2.0f * 65535.0f)));
                    byteBuffer.put((byte) (max >> 8)).put((byte) (max & q28.d4)).put((byte) 0).put((byte) -1);
                }
                byteBuffer.position(0);
                GLES20.glBindTexture(3553, this.a);
                GLES20.glTexImage2D(3553, 0, 6408, 512, 1, 0, 6408, 5121, (ByteBuffer) this.c);
                this.b = true;
            } else {
                if (i2 >= 4) {
                    break;
                }
                z = fArr2[i2] == fArr[i2];
                i2++;
            }
        }
        return this.a;
    }

    public final void i(int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.d;
        if (photoViewer.g2 == 1) {
            if (i == 0) {
                float progress = photoViewer.c8.getProgress();
                photoViewer.G8 = progress;
                photoViewer.F8 = (long) (photoViewer.s8 * 1000.0f * progress);
            } else if (photoViewer.G1 != null) {
                if (photoViewer.c8.getLeftProgress() > photoViewer.G8 || photoViewer.c8.getRightProgress() < photoViewer.G8) {
                    photoViewer.G1.setVideoThumbVisible(false);
                    float f = photoViewer.s8 * 1000.0f;
                    if (i == 1) {
                        photoViewer.F8 = (long) (photoViewer.c8.getLeftProgress() * f);
                    } else {
                        photoViewer.F8 = (long) (photoViewer.c8.getRightProgress() * f);
                    }
                    photoViewer.f8 = -1L;
                }
            }
        }
    }

    public m11(PhotoViewer photoViewer) {
        this.d = photoViewer;
    }
}
