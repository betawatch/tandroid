// default package

import android.graphics.RectF;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.PhotoSize b;
    public final /* synthetic */ TLRPC.InputFile c;
    public final /* synthetic */ TLRPC.InputFile d;
    public final /* synthetic */ TLRPC.VideoSize e;
    public final /* synthetic */ TLRPC.PhotoSize f;
    public final /* synthetic */ double h;
    public final /* synthetic */ String n;
    public final /* synthetic */ kt5 r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kj1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (kt5) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.n = str;
        this.h = d;
        this.b = photoSize;
        this.f = photoSize2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        double d = this.h;
        String str = this.n;
        TLRPC.VideoSize videoSize = this.e;
        TLRPC.InputFile inputFile = this.d;
        TLRPC.InputFile inputFile2 = this.c;
        TLRPC.PhotoSize photoSize = this.f;
        TLRPC.PhotoSize photoSize2 = this.b;
        byte b2 = 1;
        kt5 kt5Var = this.r;
        switch (b) {
            case 0:
                pj1 pj1Var = (pj1) kt5Var;
                if (inputFile2 != null || inputFile != null) {
                    pj1Var.m0 = inputFile2;
                    pj1Var.n0 = inputFile;
                    pj1Var.o0 = videoSize;
                    pj1Var.p0 = str;
                    pj1Var.q0 = d;
                    if (pj1Var.r0) {
                        ce ceVar = pj1Var.v0;
                        if (ceVar != null) {
                            try {
                                ceVar.dismiss();
                                pj1Var.v0 = null;
                            } catch (Exception e) {
                                lf4.g(e, true);
                            }
                        }
                        pj1Var.m0(false);
                        pj1Var.s0 = false;
                        pj1Var.i0();
                    }
                    pj1Var.j0(false, true);
                    pj1Var.h.setImageDrawable(null);
                    break;
                } else {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    pj1Var.y = fileLocation;
                    pj1Var.E = photoSize.location;
                    pj1Var.e.n(vs5.e(fileLocation), "50_50", pj1Var.s, null);
                    pj1Var.j0(true, false);
                    break;
                }
            case 1:
                cb2 cb2Var = (cb2) kt5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                cb2Var.v0 = fileLocation2;
                TLRPC.InputFile inputFile3 = this.c;
                TLRPC.InputFile inputFile4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (inputFile3 != null || inputFile4 != null || videoSize2 != null) {
                    long j = cb2Var.C0;
                    double d2 = this.h;
                    if (j != 0) {
                        TLRPC.User user = cb2Var.D0;
                        if (user != null) {
                            user.photo = new TLRPC.TL_userProfilePhoto();
                            TLRPC.UserProfilePhoto userProfilePhoto = cb2Var.D0.photo;
                            userProfilePhoto.photo_id = inputFile3 != null ? inputFile3.id : inputFile4 != null ? inputFile4.id : 0L;
                            userProfilePhoto.photo_big = photoSize.location;
                            userProfilePhoto.photo_small = photoSize2.location;
                            cb2Var.getMessagesController().j4(cb2Var.D0, true, false);
                        }
                        TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
                        if (inputFile3 != null) {
                            tL_photos_uploadProfilePhoto.file = inputFile3;
                            tL_photos_uploadProfilePhoto.flags |= 1;
                        }
                        if (inputFile4 != null) {
                            tL_photos_uploadProfilePhoto.video = inputFile4;
                            int i = tL_photos_uploadProfilePhoto.flags;
                            tL_photos_uploadProfilePhoto.video_start_ts = d2;
                            tL_photos_uploadProfilePhoto.flags = i | 6;
                        }
                        if (videoSize2 != null) {
                            tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize2;
                            tL_photos_uploadProfilePhoto.flags |= 16;
                        }
                        tL_photos_uploadProfilePhoto.bot = cb2Var.getMessagesController().q1(cb2Var.D0);
                        tL_photos_uploadProfilePhoto.flags |= 32;
                        cb2Var.getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new ua2(cb2Var, b2));
                    } else {
                        cb2Var.getMessagesController().z(cb2Var.w0, null, inputFile3, inputFile4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                    }
                    if (cb2Var.N0) {
                        try {
                            ce ceVar2 = cb2Var.b;
                            if (ceVar2 != null && ceVar2.isShowing()) {
                                cb2Var.b.dismiss();
                                cb2Var.b = null;
                            }
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                        }
                        cb2Var.O0 = false;
                        cb2Var.a.performClick();
                    }
                    cb2Var.t0(false, true);
                    break;
                } else {
                    uc0 uc0Var = cb2Var.e;
                    vs5 e3 = vs5.e(fileLocation2);
                    zc0 zc0Var = cb2Var.r;
                    Object obj = cb2Var.D0;
                    if (obj == null) {
                        obj = cb2Var.x0;
                    }
                    uc0Var.n(e3, "50_50", zc0Var, obj);
                    cb2Var.c0.o(R.drawable.msg_addphoto, jh6.M0(2131752172, "ChatSetNewPhoto"), true);
                    if (cb2Var.S0 == null) {
                        cb2Var.S0 = new z99(R.raw.camera_outline, am.M(50.0f), am.M(50.0f), false, null);
                    }
                    cb2Var.c0.e.setTranslationX(-am.M(8.0f));
                    cb2Var.c0.e.setAnimation(cb2Var.S0);
                    cb2Var.t0(true, false);
                    break;
                }
                break;
            case 2:
                wp2 wp2Var = (wp2) kt5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                wp2Var.H = fileLocation3;
                TLRPC.InputFile inputFile5 = this.c;
                TLRPC.InputFile inputFile6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (inputFile5 == null && inputFile6 == null && videoSize3 == null) {
                    wp2Var.x.n(vs5.e(fileLocation3), "50_50", wp2Var.F, wp2Var.J);
                    wp2Var.g0(true, false);
                } else {
                    wp2Var.getMessagesController().z(wp2Var.c, null, inputFile5, inputFile6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    wp2Var.g0(false, true);
                }
                wp2Var.e.h3.O(true);
                break;
            case 3:
                ie5 ie5Var = (ie5) kt5Var;
                long j2 = ie5Var.e;
                xe5 xe5Var = ie5Var.f;
                k5 k5Var = xe5Var.j1;
                TLRPC.InputFile inputFile7 = this.c;
                TLRPC.InputFile inputFile8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (inputFile7 != null || inputFile8 != null || videoSize4 != null) {
                    double d3 = this.h;
                    String str2 = this.n;
                    if (j2 <= 0) {
                        li7.s1(k5Var.a).z(-j2, null, inputFile7, inputFile8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new cb5(ie5Var, b2));
                        break;
                    } else {
                        TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto2 = new TLRPC.TL_photos_uploadProfilePhoto();
                        if (inputFile7 != null) {
                            tL_photos_uploadProfilePhoto2.file = inputFile7;
                            tL_photos_uploadProfilePhoto2.flags |= 1;
                        }
                        if (inputFile8 != null) {
                            tL_photos_uploadProfilePhoto2.video = inputFile8;
                            int i2 = tL_photos_uploadProfilePhoto2.flags;
                            tL_photos_uploadProfilePhoto2.video_start_ts = d3;
                            tL_photos_uploadProfilePhoto2.flags = i2 | 6;
                        }
                        if (videoSize4 != null) {
                            tL_photos_uploadProfilePhoto2.video_emoji_markup = videoSize4;
                            tL_photos_uploadProfilePhoto2.flags |= 16;
                        }
                        ConnectionsManager.getInstance(k5Var.a).sendRequest(tL_photos_uploadProfilePhoto2, new xy3(ie5Var, str2, (byte) 9));
                        break;
                    }
                } else {
                    ie5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    ie5Var.b = fileLocation4;
                    vs5 e4 = vs5.e(fileLocation4);
                    ie5Var.d = e4;
                    xe5Var.h1.A(e4, vs5.e(ie5Var.c));
                    am.Y3(xe5Var.F1);
                    break;
                }
            case 4:
                ji5 ji5Var = (ji5) kt5Var;
                if (inputFile2 != null || inputFile != null || videoSize != null) {
                    ji5Var.E = inputFile2;
                    ji5Var.F = inputFile;
                    ji5Var.G = videoSize;
                    ji5Var.H = str;
                    ji5Var.I = d;
                    if (ji5Var.K) {
                        ji5Var.getMessagesController().S(ji5Var.c.getText().toString(), ji5Var.J, null, ji5Var.O, ji5Var.R, ji5Var.T, ji5Var.S, ji5Var.V, ji5Var);
                    }
                    ji5Var.f0(false, true);
                    ji5Var.f.setImageDrawable(null);
                    break;
                } else {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    ji5Var.x = fileLocation5;
                    ji5Var.y = photoSize.location;
                    ji5Var.d.n(vs5.e(fileLocation5), "50_50", ji5Var.r, null);
                    ji5Var.f0(true, false);
                    break;
                }
            case 5:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) kt5Var).N2(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                break;
            default:
                ((mja) kt5Var).g0(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                break;
        }
    }

    public /* synthetic */ kj1(wp2 wp2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = wp2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public /* synthetic */ kj1(ie5 ie5Var, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 3;
        this.r = ie5Var;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public /* synthetic */ kj1(cb2 cb2Var, TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = cb2Var;
        this.b = photoSize;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kj1(e eVar, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str, byte b) {
        this.a = b;
        this.r = (kt5) eVar;
        this.c = inputFile;
        this.d = inputFile2;
        this.e = videoSize;
        this.b = photoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
