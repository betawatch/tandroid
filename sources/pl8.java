// default package

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ pl8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        pm8 pm8Var;
        Bitmap bitmap;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                if (photoViewer.o3 && photoViewer.S3 && !a.x) {
                    r7 r7Var = this.b.s0;
                    if (r7Var == null || !r7Var.z()) {
                        r7 r7Var2 = this.b.t0;
                        if (r7Var2 == null || !r7Var2.z()) {
                            km8 km8Var = this.b.X1;
                            if (km8Var == null || km8Var.getScrollY() == 0) {
                                sj1 sj1Var = this.b.b1;
                                if (sj1Var == null || sj1Var.getVisibility() != 0) {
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
                if (photoViewer4.J2 != null || ((pm8Var = photoViewer4.j0) != null && pm8Var.y)) {
                    if (!photoViewer4.v1) {
                        float n0 = photoViewer4.n0() / this.b.A0();
                        if (this.b.j5) {
                            f = 1.0f;
                        } else {
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            if (Math.abs(elapsedRealtime - this.b.V3) >= 500) {
                                PhotoViewer photoViewer5 = this.b;
                                pm8 pm8Var2 = photoViewer5.j0;
                                if (pm8Var2 != null && pm8Var2.y) {
                                    f = pm8Var2.getBufferedPosition();
                                } else if (photoViewer5.T3) {
                                    pg4 I = pg4.I(photoViewer5.X);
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
                        if (photoViewer7.P8 || photoViewer7.f8.getVisibility() != 0) {
                            PhotoViewer photoViewer8 = this.b;
                            if (photoViewer8.d3 == 0.0f) {
                                gd2 gd2Var = photoViewer8.d4;
                                if (gd2Var.rewindCount == 0 || (!gd2Var.rewindByBackSeek && !photoViewer8.f4.rewindByBackSeek)) {
                                    photoViewer8.t3.h(false, n0);
                                }
                            }
                            if (f != -1.0f) {
                                this.b.t3.f(f);
                                this.b.e9 = f;
                            }
                        } else {
                            float rightProgress = this.b.g8.getRightProgress();
                            PhotoViewer photoViewer9 = this.b;
                            if (n0 >= rightProgress) {
                                photoViewer9.K2 = false;
                                photoViewer9.q1();
                                this.b.t3.h(false, 0.0f);
                                this.b.D1((int) (r1.g8.getLeftProgress() * this.b.A0()));
                                this.b.i0.invalidate();
                            } else {
                                float leftProgress = n0 - photoViewer9.g8.getLeftProgress();
                                if (leftProgress < 0.0f) {
                                    leftProgress = 0.0f;
                                }
                                n0 = leftProgress / (this.b.g8.getRightProgress() - this.b.g8.getLeftProgress());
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
                                dc7 dc7Var = this.b.V4;
                                if (dc7Var != null) {
                                    dc7Var.u3 = Float.valueOf(n0);
                                }
                                Utilities.e.b(new pv6(str, n0, (byte) 1));
                            }
                        }
                        this.b.S2();
                    } else if (!photoViewer4.g8.r) {
                        float n02 = photoViewer4.n0() / this.b.A0();
                        PhotoViewer photoViewer11 = this.b;
                        if (photoViewer11.P8 || (photoViewer11.w4 == 0 && photoViewer11.f8.getVisibility() != 0)) {
                            PhotoViewer photoViewer12 = this.b;
                            if (photoViewer12.g2 != 1) {
                                photoViewer12.g8.setProgress(n02);
                            }
                        } else {
                            float rightProgress2 = this.b.g8.getRightProgress();
                            nl8 nl8Var = this.b.g8;
                            if (n02 >= rightProgress2) {
                                nl8Var.setProgress(nl8Var.getLeftProgress());
                                this.b.J2.o0((int) (r0.g8.getLeftProgress() * this.b.A0()));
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
                                nl8Var.setProgress(n02);
                            }
                        }
                        this.b.S2();
                    }
                }
                an8 an8Var = this.b.I2;
                if (an8Var != null) {
                    int i = an8.r;
                    an8Var.a();
                }
                PhotoViewer photoViewer15 = this.b;
                if (photoViewer15.S3) {
                    nm.i3(photoViewer15.k4, 17L);
                    break;
                }
                break;
            default:
                PhotoViewer photoViewer16 = this.b;
                po8 a = xe3.b().a();
                if (a != null && a != photoViewer16.d9) {
                    a.b();
                    nm.i3(this, 250L);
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
                        ug4.g(th, true);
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
                        Bitmap a2 = e13.a(width, height);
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
                    photoViewer16.W();
                    photoViewer16.z3 = photoViewer16.d9.i(photoViewer16.H, bitmap, !photoViewer16.N3);
                    photoViewer16.N3 = true;
                    if (!photoViewer16.H2) {
                        photoViewer16.F3 = null;
                        photoViewer16.J2.z0(null);
                        fm8 fm8Var = photoViewer16.C2;
                        if (fm8Var != null) {
                            fm8Var.removeView(photoViewer16.F2);
                            photoViewer16.C2.removeView(photoViewer16.G2);
                        }
                        photoViewer16.J2.z0(photoViewer16.z3);
                        photoViewer16.I3 = false;
                        photoViewer16.r(true);
                        break;
                    } else {
                        fm8 fm8Var2 = photoViewer16.C2;
                        if (fm8Var2 != null) {
                            fm8Var2.removeView(photoViewer16.F2);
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
