// default package

import android.app.Activity;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.video.VideoAds;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ lc8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        switch (this.a) {
            case 0:
                PhotoViewer photoViewer = this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.p2(0);
                break;
            case 1:
                PhotoViewer photoViewer2 = this.b;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                xa8 xa8Var = photoViewer2.G1;
                z23 z23Var = xa8Var.c;
                z23Var.b(0.0f);
                z23Var.setMirrored(false);
                z23Var.setRotated(false);
                xa8Var.b.l(true);
                break;
            case 2:
                PhotoViewer photoViewer3 = this.b;
                Drawable[] drawableArr3 = PhotoViewer.m9;
                photoViewer3.G1(true, 0, 0, false, true, false);
                break;
            case 3:
                PhotoViewer photoViewer4 = this.b;
                Drawable[] drawableArr4 = PhotoViewer.m9;
                photoViewer4.G1(true, 0, 0, false, false, false);
                break;
            case 4:
                PhotoViewer photoViewer5 = this.b;
                Drawable[] drawableArr5 = PhotoViewer.m9;
                photoViewer5.G1(false, 0, 0, true, false, false);
                break;
            case 5:
                PhotoViewer photoViewer6 = this.b;
                Drawable[] drawableArr6 = PhotoViewer.m9;
                photoViewer6.j2();
                break;
            case 6:
                PhotoViewer photoViewer7 = this.b;
                Drawable[] drawableArr7 = PhotoViewer.m9;
                photoViewer7.G1(false, 0, 0, false, false, false);
                break;
            case 7:
                PhotoViewer photoViewer8 = this.b;
                Drawable[] drawableArr8 = PhotoViewer.m9;
                if (!photoViewer8.W4.isPopupShown()) {
                    aof aofVar = photoViewer8.J2;
                    if (aofVar != null && photoViewer8.W4.videoWasPlaying) {
                        aofVar.g0();
                        break;
                    }
                } else {
                    VideoAds videoAds = photoViewer8.W4;
                    aof aofVar2 = photoViewer8.J2;
                    videoAds.videoWasPlaying = aofVar2 != null ? aofVar2.c0() : true;
                    aof aofVar3 = photoViewer8.J2;
                    if (aofVar3 != null) {
                        aofVar3.f0();
                        break;
                    }
                }
                break;
            case 8:
                PhotoViewer photoViewer9 = this.b;
                Drawable[] drawableArr9 = PhotoViewer.m9;
                photoViewer9.e();
                break;
            case 9:
                PhotoViewer photoViewer10 = this.b;
                Drawable[] drawableArr10 = PhotoViewer.m9;
                photoViewer10.q2(1, false);
                break;
            case 10:
                PhotoViewer photoViewer11 = this.b;
                Drawable[] drawableArr11 = PhotoViewer.m9;
                photoViewer11.q2(-1, false);
                break;
            case 11:
                PhotoViewer photoViewer12 = this.b;
                Drawable[] drawableArr12 = PhotoViewer.m9;
                photoViewer12.r5.c0 = false;
                break;
            case 12:
                PhotoViewer photoViewer13 = this.b;
                Drawable[] drawableArr13 = PhotoViewer.m9;
                photoViewer13.J0();
                break;
            case 13:
                PhotoViewer photoViewer14 = this.b;
                Drawable[] drawableArr14 = PhotoViewer.m9;
                photoViewer14.s5.b.setLoading(false);
                photoViewer14.p2(0);
                break;
            case 14:
                PhotoViewer photoViewer15 = this.b;
                Drawable[] drawableArr15 = PhotoViewer.m9;
                photoViewer15.s5.b.setLoading(false);
                photoViewer15.p2(0);
                break;
            case 15:
                PhotoViewer photoViewer16 = this.b;
                Drawable[] drawableArr16 = PhotoViewer.m9;
                photoViewer16.A4.setBackground(null);
                break;
            case 16:
                PhotoViewer photoViewer17 = this.b;
                Drawable[] drawableArr17 = PhotoViewer.m9;
                photoViewer17.l7 = null;
                photoViewer17.e();
                photoViewer17.p2(0);
                break;
            case 17:
                PhotoViewer photoViewer18 = this.b;
                Drawable[] drawableArr18 = PhotoViewer.m9;
                photoViewer18.r(false);
                break;
            case 18:
                PhotoViewer photoViewer19 = this.b;
                Drawable[] drawableArr19 = PhotoViewer.m9;
                photoViewer19.s5.b.setLoading(false);
                photoViewer19.p2(0);
                break;
            case 19:
                PhotoViewer photoViewer20 = this.b;
                Drawable[] drawableArr20 = PhotoViewer.m9;
                photoViewer20.s5.b.setLoading(false);
                photoViewer20.p2(0);
                break;
            case 20:
                PhotoViewer photoViewer21 = this.b;
                Drawable[] drawableArr21 = PhotoViewer.m9;
                if (photoViewer21.J3 == 2) {
                    photoViewer21.r(false);
                    break;
                }
                break;
            case 21:
                PhotoViewer photoViewer22 = this.b;
                Drawable[] drawableArr22 = PhotoViewer.m9;
                photoViewer22.p2(0);
                break;
            case 22:
                PhotoViewer photoViewer23 = this.b;
                Drawable[] drawableArr23 = PhotoViewer.m9;
                photoViewer23.c();
                break;
            case 23:
                PhotoViewer photoViewer24 = this.b;
                Drawable[] drawableArr24 = PhotoViewer.m9;
                photoViewer24.E2();
                break;
            case 24:
                PhotoViewer photoViewer25 = this.b;
                Drawable[] drawableArr25 = PhotoViewer.m9;
                photoViewer25.z2(true);
                break;
            case 25:
                PhotoViewer photoViewer26 = this.b;
                Drawable[] drawableArr26 = PhotoViewer.m9;
                if (photoViewer26.z0.isEnabled()) {
                    Activity activity = photoViewer26.H;
                    Typeface typeface = pm.a;
                    if (Settings.canDrawOverlays(activity) && cc3.b().a() == null && photoViewer26.S3) {
                        if (!photoViewer26.v4) {
                            photoViewer26.N3 = false;
                            photoViewer26.s2();
                            break;
                        } else {
                            af8 af8Var = photoViewer26.j0;
                            if (af8Var != null) {
                                if ((!af8Var.y || !"inapp".equals((String) rd7.w1(af8Var.a).r4.a1.g)) && photoViewer26.j0.c()) {
                                    photoViewer26.N3 = false;
                                    if (PhotoViewer.t9 != null) {
                                        PhotoViewer.t9.M();
                                    }
                                    photoViewer26.M3 = true;
                                    PhotoViewer.t9 = PhotoViewer.s9;
                                    PhotoViewer.s9 = null;
                                    photoViewer26.e = false;
                                    rf8 rf8Var = photoViewer26.f5;
                                    if (rf8Var != null) {
                                        ImageReceiver imageReceiver = rf8Var.a;
                                        if (!imageReceiver.U0) {
                                            imageReceiver.t0(true, true);
                                        }
                                    }
                                    photoViewer26.o6 = 1.0f;
                                    photoViewer26.i0.invalidate();
                                    photoViewer26.P();
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 26:
                PhotoViewer photoViewer27 = this.b;
                Drawable[] drawableArr27 = PhotoViewer.m9;
                if (photoViewer27.e && photoViewer27.p4 == 0) {
                    photoViewer27.I2(photoViewer27.N);
                    break;
                }
                break;
            case 27:
                PhotoViewer photoViewer28 = this.b;
                Drawable[] drawableArr28 = PhotoViewer.m9;
                photoViewer28.I0();
                break;
            case 28:
                PhotoViewer photoViewer29 = this.b;
                Drawable[] drawableArr29 = PhotoViewer.m9;
                photoViewer29.N2();
                break;
            default:
                PhotoViewer photoViewer30 = this.b;
                aof aofVar4 = photoViewer30.J2;
                if (aofVar4 != null && photoViewer30.c6 <= 1.35f) {
                    long S = aofVar4.S();
                    long U = photoViewer30.J2.U();
                    if (S != -9223372036854775807L && U >= 8000) {
                        float f = photoViewer30.S7;
                        int j0 = photoViewer30.j0(photoViewer30.w4);
                        if (U <= 180000) {
                            photoViewer30.f4.startRewind(photoViewer30.J2, f > ((float) (j0 / 3)), photoViewer30.S7, photoViewer30.x1, photoViewer30.E1);
                            break;
                        } else {
                            int i = j0 / 3;
                            if (f < (i << 1)) {
                                z = f >= ((float) i);
                            }
                            photoViewer30.d4.startRewind(photoViewer30.J2, z, photoViewer30.x1);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
