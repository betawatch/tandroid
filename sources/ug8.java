// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ug8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ ug8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        uh8 uh8Var;
        Bitmap bitmap;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                if (photoViewer.o3 && photoViewer.S3 && !a.x) {
                    t7 t7Var = this.b.s0;
                    if (t7Var == null || !t7Var.z()) {
                        t7 t7Var2 = this.b.t0;
                        if (t7Var2 == null || !t7Var2.z()) {
                            ph8 ph8Var = this.b.X1;
                            if (ph8Var == null || ph8Var.getScrollY() == 0) {
                                bj1 bj1Var = this.b.b1;
                                if (bj1Var == null || bj1Var.getVisibility() != 0) {
                                    PhotoViewer photoViewer2 = PhotoViewer.t9;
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
                if (photoViewer4.J2 != null || ((uh8Var = photoViewer4.j0) != null && uh8Var.y)) {
                    if (!photoViewer4.v1) {
                        float l0 = photoViewer4.l0() / this.b.y0();
                        if (this.b.j5) {
                            f = 1.0f;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.b.V3) >= 500) {
                                PhotoViewer photoViewer5 = this.b;
                                uh8 uh8Var2 = photoViewer5.j0;
                                if (uh8Var2 != null && uh8Var2.y) {
                                    f = uh8Var2.getBufferedPosition();
                                } else if (photoViewer5.T3) {
                                    le4 I = le4.I(photoViewer5.X);
                                    PhotoViewer photoViewer6 = this.b;
                                    float f2 = photoViewer6.d3;
                                    if (f2 == 0.0f) {
                                        f2 = l0;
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
                        if (photoViewer7.P8 || photoViewer7.f8.getVisibility() != 0) {
                            PhotoViewer photoViewer8 = this.b;
                            if (photoViewer8.d3 == 0.0f) {
                                yb2 yb2Var = photoViewer8.d4;
                                if (yb2Var.rewindCount == 0 || (!yb2Var.rewindByBackSeek && !photoViewer8.f4.rewindByBackSeek)) {
                                    photoViewer8.t3.h(false, l0);
                                }
                            }
                            if (f != -1.0f) {
                                this.b.t3.f(f);
                                this.b.e9 = f;
                            }
                        } else {
                            float rightProgress = this.b.g8.getRightProgress();
                            PhotoViewer photoViewer9 = this.b;
                            if (l0 >= rightProgress) {
                                photoViewer9.K2 = false;
                                photoViewer9.q1();
                                this.b.t3.h(false, 0.0f);
                                this.b.D1((int) (r1.g8.getLeftProgress() * this.b.y0()));
                                this.b.i0.invalidate();
                            } else {
                                float leftProgress = l0 - photoViewer9.g8.getLeftProgress();
                                if (leftProgress < 0.0f) {
                                    leftProgress = 0.0f;
                                }
                                l0 = leftProgress / (this.b.g8.getRightProgress() - this.b.g8.getLeftProgress());
                                if (l0 > 1.0f) {
                                    l0 = 1.0f;
                                }
                                this.b.t3.h(false, l0);
                            }
                        }
                        this.b.u3.invalidate();
                        if (this.b.e3 != null && l0 >= 0.0f) {
                            long elapsedRealtime2 = SystemClock.elapsedRealtime();
                            PhotoViewer photoViewer10 = this.b;
                            if (elapsedRealtime2 - photoViewer10.g3 >= 1000) {
                                String str = photoViewer10.e3;
                                photoViewer10.g3 = SystemClock.elapsedRealtime();
                                z77 z77Var = this.b.V4;
                                if (z77Var != null) {
                                    z77Var.u3 = Float.valueOf(l0);
                                }
                                Utilities.e.b(new sr6(str, l0, (byte) 1));
                            }
                        }
                        this.b.S2();
                    } else if (!photoViewer4.g8.r) {
                        float l02 = photoViewer4.l0() / this.b.y0();
                        PhotoViewer photoViewer11 = this.b;
                        if (photoViewer11.P8 || (photoViewer11.w4 == 0 && photoViewer11.f8.getVisibility() != 0)) {
                            PhotoViewer photoViewer12 = this.b;
                            if (photoViewer12.g2 != 1) {
                                photoViewer12.g8.setProgress(l02);
                            }
                        } else {
                            float rightProgress2 = this.b.g8.getRightProgress();
                            sg8 sg8Var = this.b.g8;
                            if (l02 >= rightProgress2) {
                                sg8Var.setProgress(sg8Var.getLeftProgress());
                                this.b.J2.o0((int) (r0.g8.getLeftProgress() * this.b.y0()));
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
                                sg8Var.setProgress(l02);
                            }
                        }
                        this.b.S2();
                    }
                }
                fi8 fi8Var = this.b.I2;
                if (fi8Var != null) {
                    int i = fi8.r;
                    fi8Var.a();
                }
                PhotoViewer photoViewer15 = this.b;
                if (photoViewer15.S3) {
                    pm.i3(photoViewer15.k4, 17L);
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer16 = this.b;
                vj8 a = gd3.c().a();
                if (a != null && a != photoViewer16.d9) {
                    a.b();
                    pm.i3(this, 250L);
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
                        qe4.g(th, true);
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
                        Bitmap a2 = pz2.a(width, height);
                        photoViewer16.F3 = a2;
                        photoViewer16.F2.getBitmap(a2);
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
                    photoViewer16.V();
                    photoViewer16.z3 = photoViewer16.d9.i(photoViewer16.H, bitmap, !photoViewer16.N3);
                    photoViewer16.N3 = true;
                    if (!photoViewer16.H2) {
                        photoViewer16.F3 = null;
                        photoViewer16.J2.z0(null);
                        kh8 kh8Var = photoViewer16.C2;
                        if (kh8Var != null) {
                            kh8Var.removeView(photoViewer16.F2);
                            photoViewer16.C2.removeView(photoViewer16.G2);
                        }
                        photoViewer16.J2.z0(photoViewer16.z3);
                        photoViewer16.I3 = false;
                        photoViewer16.r(true);
                        break;
                    } else {
                        kh8 kh8Var2 = photoViewer16.C2;
                        if (kh8Var2 != null) {
                            kh8Var2.removeView(photoViewer16.F2);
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
