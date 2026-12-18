// default package

import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.video.VideoAds;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ hp8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.N2();
                break;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                photoViewer2.o2(0);
                break;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                photoViewer3.H1.b(photoViewer3.M2, photoViewer3.N2, photoViewer3.O2, photoViewer3.S2, photoViewer3.U2, photoViewer3.R2, photoViewer3.z1(true), photoViewer3.z1(true), photoViewer3.P2, photoViewer3.Q2, 0.0f, 0.0f, photoViewer3.T2);
                photoViewer3.o2(0);
                break;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                if (!photoViewer4.W4.isPopupShown()) {
                    b0d b0dVar = photoViewer4.J2;
                    if (b0dVar != null && photoViewer4.W4.videoWasPlaying) {
                        b0dVar.g0();
                        break;
                    }
                } else {
                    VideoAds videoAds = photoViewer4.W4;
                    b0d b0dVar2 = photoViewer4.J2;
                    videoAds.videoWasPlaying = b0dVar2 != null ? b0dVar2.c0() : true;
                    b0d b0dVar3 = photoViewer4.J2;
                    if (b0dVar3 != null) {
                        b0dVar3.f0();
                        break;
                    }
                }
                break;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                photoViewer5.s5.b.setLoading(false);
                photoViewer5.o2(0);
                break;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.i9;
                photoViewer6.s5.b.setLoading(false);
                photoViewer6.o2(0);
                break;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.i9;
                photoViewer7.e();
                break;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.i9;
                photoViewer8.p2(1, false);
                break;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.i9;
                photoViewer9.p2(-1, false);
                break;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.i9;
                photoViewer10.r5.c0 = false;
                break;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.i9;
                photoViewer11.I0();
                break;
            case 11:
                PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.i9;
                photoViewer12.A4.setBackground(null);
                break;
            case 12:
                PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.i9;
                photoViewer13.l7 = null;
                photoViewer13.e();
                photoViewer13.o2(0);
                break;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.i9;
                photoViewer14.o2(0);
                break;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.i9;
                photoViewer15.q(false);
                break;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.i9;
                photoViewer16.s5.b.setLoading(false);
                photoViewer16.o2(0);
                break;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.i9;
                photoViewer17.s5.b.setLoading(false);
                photoViewer17.o2(0);
                break;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.i9;
                if (photoViewer18.J3 == 2) {
                    photoViewer18.q(false);
                    break;
                }
                break;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.i9;
                photoViewer19.c();
                break;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.i9;
                photoViewer20.D2();
                break;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.i9;
                photoViewer21.y2(true);
                break;
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.i9;
                if (photoViewer22.z0.isEnabled()) {
                    Activity activity = photoViewer22.H;
                    Typeface typeface = cm.a;
                    if (Settings.canDrawOverlays(activity) && vg3.c().a() == null && photoViewer22.S3) {
                        if (!photoViewer22.v4) {
                            photoViewer22.N3 = false;
                            photoViewer22.r2();
                            break;
                        } else {
                            yr8 yr8Var = photoViewer22.j0;
                            if (yr8Var != null && !yr8Var.c() && photoViewer22.j0.d()) {
                                photoViewer22.N3 = false;
                                if (PhotoViewer.p9 != null) {
                                    PhotoViewer.p9.K();
                                }
                                photoViewer22.M3 = true;
                                PhotoViewer.p9 = PhotoViewer.o9;
                                PhotoViewer.o9 = null;
                                photoViewer22.e = false;
                                qs8 qs8Var = photoViewer22.f5;
                                if (qs8Var != null) {
                                    ImageReceiver imageReceiver = qs8Var.a;
                                    if (!imageReceiver.U0) {
                                        imageReceiver.u0(true, true);
                                    }
                                }
                                photoViewer22.o6 = 1.0f;
                                photoViewer22.i0.invalidate();
                                photoViewer22.O();
                                break;
                            }
                        }
                    }
                }
                break;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.i9;
                if (photoViewer23.e && photoViewer23.p4 == 0) {
                    photoViewer23.H2(photoViewer23.N);
                    break;
                }
                break;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.i9;
                photoViewer24.H0();
                break;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.i9;
                photoViewer25.L2();
                break;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                b0d b0dVar4 = photoViewer26.J2;
                if (b0dVar4 != null && photoViewer26.c6 <= 1.35f) {
                    long S = b0dVar4.S();
                    long U = photoViewer26.J2.U();
                    if (S != -9223372036854775807L && U >= 8000) {
                        float f = photoViewer26.O7;
                        int h0 = photoViewer26.h0(photoViewer26.w4);
                        if (U <= 180000) {
                            photoViewer26.f4.startRewind(photoViewer26.J2, f > ((float) (h0 / 3)), photoViewer26.O7, photoViewer26.x1, photoViewer26.E1);
                            break;
                        } else {
                            int i = h0 / 3;
                            if (f < (i << 1)) {
                                z = f >= ((float) i);
                            }
                            photoViewer26.d4.startRewind(photoViewer26.J2, z, photoViewer26.x1);
                            break;
                        }
                    }
                }
                break;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.i9;
                photoViewer27.f9 = false;
                photoViewer27.I0();
                break;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.i9;
                tn8 tn8Var = photoViewer28.G1;
                r73 r73Var = tn8Var.c;
                r73Var.b(0.0f);
                r73Var.setMirrored(false);
                r73Var.setRotated(false);
                tn8Var.b.l(true);
                break;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.i9;
                photoViewer29.F1(true, 0, 0, false, true, false);
                break;
            default:
                PhotoViewer photoViewer30 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.i9;
                photoViewer30.F1(true, 0, 0, false, false, false);
                break;
        }
    }
}
