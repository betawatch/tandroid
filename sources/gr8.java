// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ gr8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        hs8 hs8Var;
        Bitmap bitmap;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                if (photoViewer.o3 && photoViewer.S3 && !a.x) {
                    t7 t7Var = this.b.s0;
                    if (t7Var == null || !t7Var.y()) {
                        t7 t7Var2 = this.b.t0;
                        if (t7Var2 == null || !t7Var2.y()) {
                            cs8 cs8Var = this.b.X1;
                            if (cs8Var == null || cs8Var.getScrollY() == 0) {
                                bl1 bl1Var = this.b.b1;
                                if (bl1Var == null || bl1Var.getVisibility() != 0) {
                                    PhotoViewer photoViewer2 = PhotoViewer.p9;
                                    PhotoViewer photoViewer3 = this.b;
                                    if (photoViewer2 != photoViewer3) {
                                        photoViewer3.u2(false, true);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                PhotoViewer photoViewer4 = this.b;
                if (photoViewer4.J2 != null || ((hs8Var = photoViewer4.j0) != null && hs8Var.y)) {
                    if (!photoViewer4.v1) {
                        float n0 = photoViewer4.n0() / this.b.A0();
                        if (this.b.j5) {
                            f = 1.0f;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.b.V3) >= 500) {
                                PhotoViewer photoViewer5 = this.b;
                                hs8 hs8Var2 = photoViewer5.j0;
                                if (hs8Var2 != null && hs8Var2.y) {
                                    f = hs8Var2.getBufferedPosition();
                                } else if (photoViewer5.T3) {
                                    gk4 I = gk4.I(photoViewer5.X);
                                    PhotoViewer photoViewer6 = this.b;
                                    float f2 = photoViewer6.d3;
                                    if (f2 == 0.0f) {
                                        f2 = n0;
                                    }
                                    f = I.v(photoViewer6.e5[0], f2);
                                } else {
                                    f = 1.0f;
                                }
                                this.b.V3 = elapsedRealtime;
                            } else {
                                f = -1.0f;
                            }
                        }
                        PhotoViewer photoViewer7 = this.b;
                        if (photoViewer7.L8 || photoViewer7.b8.getVisibility() != 0) {
                            PhotoViewer photoViewer8 = this.b;
                            if (photoViewer8.d3 == 0.0f) {
                                mf2 mf2Var = photoViewer8.d4;
                                if (mf2Var.rewindCount == 0 || (!mf2Var.rewindByBackSeek && !photoViewer8.f4.rewindByBackSeek)) {
                                    photoViewer8.t3.h(false, n0);
                                }
                            }
                            if (f != -1.0f) {
                                this.b.t3.f(f);
                                this.b.a9 = f;
                            }
                        } else {
                            float rightProgress = this.b.c8.getRightProgress();
                            PhotoViewer photoViewer9 = this.b;
                            if (n0 >= rightProgress) {
                                photoViewer9.K2 = false;
                                photoViewer9.q1();
                                this.b.t3.h(false, 0.0f);
                                this.b.D1((int) (r1.c8.getLeftProgress() * this.b.A0()));
                                this.b.i0.invalidate();
                            } else {
                                float leftProgress = n0 - photoViewer9.c8.getLeftProgress();
                                if (leftProgress < 0.0f) {
                                    leftProgress = 0.0f;
                                }
                                n0 = leftProgress / (this.b.c8.getRightProgress() - this.b.c8.getLeftProgress());
                                if (n0 > 1.0f) {
                                    n0 = 1.0f;
                                }
                                this.b.t3.h(false, n0);
                            }
                        }
                        this.b.u3.invalidate();
                        if (this.b.e3 != null && n0 >= 0.0f) {
                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                            PhotoViewer photoViewer10 = this.b;
                            if (elapsedRealtime2 - photoViewer10.g3 >= 1000) {
                                String str = photoViewer10.e3;
                                photoViewer10.g3 = SystemClock.elapsedRealtime();
                                hh7 hh7Var = this.b.V4;
                                if (hh7Var != null) {
                                    hh7Var.t3 = Float.valueOf(n0);
                                }
                                Utilities.e.b(new t07(str, n0, (byte) 1));
                            }
                        }
                        this.b.R2();
                    } else if (!photoViewer4.c8.r) {
                        float n02 = photoViewer4.n0() / this.b.A0();
                        PhotoViewer photoViewer11 = this.b;
                        if (photoViewer11.L8 || (photoViewer11.w4 == 0 && photoViewer11.b8.getVisibility() != 0)) {
                            PhotoViewer photoViewer12 = this.b;
                            if (photoViewer12.g2 != 1) {
                                photoViewer12.c8.setProgress(n02);
                            }
                        } else {
                            float rightProgress2 = this.b.c8.getRightProgress();
                            er8 er8Var = this.b.c8;
                            if (n02 >= rightProgress2) {
                                er8Var.setProgress(er8Var.getLeftProgress());
                                this.b.J2.o0((int) (r0.c8.getLeftProgress() * this.b.A0()));
                                PhotoViewer photoViewer13 = this.b;
                                photoViewer13.K2 = false;
                                photoViewer13.n();
                                PhotoViewer photoViewer14 = this.b;
                                if (photoViewer14.r || photoViewer14.g2 == 1 || photoViewer14.w4 != 0 || photoViewer14.q6 > 0) {
                                    photoViewer14.s1();
                                } else {
                                    photoViewer14.q1();
                                }
                                this.b.i0.invalidate();
                            } else {
                                er8Var.setProgress(n02);
                            }
                        }
                        this.b.R2();
                    }
                }
                ts8 ts8Var = this.b.I2;
                if (ts8Var != null) {
                    int i = ts8.r;
                    ts8Var.a();
                }
                PhotoViewer photoViewer15 = this.b;
                if (photoViewer15.S3) {
                    an.i3(photoViewer15.k4, 17L);
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer16 = this.b;
                hu8 b = qh3.c().b();
                if (b != null && b != photoViewer16.Z8) {
                    b.b();
                    an.i3(this, 250L);
                    break;
                } else {
                    photoViewer16.O3 = false;
                    Bitmap bitmap2 = photoViewer16.F3;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        photoViewer16.F3 = null;
                    }
                    photoViewer16.I3 = true;
                    try {
                    } catch (Throwable th) {
                        Bitmap bitmap3 = photoViewer16.F3;
                        if (bitmap3 != null) {
                            bitmap3.recycle();
                            photoViewer16.F3 = null;
                        }
                        lk4.g(th, true);
                    }
                    if (photoViewer16.H2) {
                        Drawable drawable = photoViewer16.A3.getDrawable();
                        if (drawable instanceof BitmapDrawable) {
                            Bitmap bitmap4 = ((BitmapDrawable) drawable).getBitmap();
                            photoViewer16.F3 = bitmap4;
                            if (bitmap4 != null) {
                                ImageView imageView = photoViewer16.A3;
                                if (imageView != null) {
                                    imageView.setVisibility(0);
                                    photoViewer16.A3.setImageBitmap(photoViewer16.F3);
                                }
                                bitmap = photoViewer16.F3;
                            }
                        }
                        bitmap = null;
                    } else {
                        int width = photoViewer16.F2.getWidth();
                        int height = photoViewer16.F2.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap a = x33.a(width, height);
                        photoViewer16.F3 = a;
                        photoViewer16.F2.getBitmap(a);
                        if (photoViewer16.F3 != null) {
                            ImageView imageView2 = photoViewer16.A3;
                            if (imageView2 != null) {
                                imageView2.setVisibility(0);
                                photoViewer16.A3.setImageBitmap(photoViewer16.F3);
                            }
                            bitmap = photoViewer16.F3;
                        }
                        bitmap = null;
                    }
                    photoViewer16.M3 = true;
                    photoViewer16.W();
                    photoViewer16.z3 = photoViewer16.Z8.i(photoViewer16.H, bitmap, !photoViewer16.N3);
                    photoViewer16.N3 = true;
                    if (!photoViewer16.H2) {
                        photoViewer16.F3 = null;
                        photoViewer16.J2.z0(null);
                        xr8 xr8Var = photoViewer16.C2;
                        if (xr8Var != null) {
                            xr8Var.removeView(photoViewer16.F2);
                            photoViewer16.C2.removeView(photoViewer16.G2);
                        }
                        photoViewer16.J2.z0(photoViewer16.z3);
                        photoViewer16.I3 = false;
                        photoViewer16.r(true);
                        break;
                    } else {
                        xr8 xr8Var2 = photoViewer16.C2;
                        if (xr8Var2 != null) {
                            xr8Var2.removeView(photoViewer16.F2);
                            photoViewer16.C2.removeView(photoViewer16.G2);
                        }
                        photoViewer16.J2.y0(null);
                        photoViewer16.J2.z0(null);
                        photoViewer16.J2.g0();
                        photoViewer16.J2.z0(photoViewer16.z3);
                        photoViewer16.r(true);
                        photoViewer16.z3.setVisibility(0);
                        break;
                    }
                }
                break;
        }
    }
}
