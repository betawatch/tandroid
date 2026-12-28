// default package

import android.graphics.RectF;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.PhotoSize b;
    public final /* synthetic */ p3c c;
    public final /* synthetic */ p3c d;
    public final /* synthetic */ TLRPC.VideoSize e;
    public final /* synthetic */ TLRPC.PhotoSize f;
    public final /* synthetic */ double h;
    public final /* synthetic */ String n;
    public final /* synthetic */ nu5 r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kj1(e eVar, p3c p3cVar, p3c p3cVar2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (nu5) eVar;
        this.c = p3cVar;
        this.d = p3cVar2;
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
        p3c p3cVar = this.d;
        p3c p3cVar2 = this.c;
        TLRPC.PhotoSize photoSize = this.f;
        TLRPC.PhotoSize photoSize2 = this.b;
        byte b2 = 1;
        nu5 nu5Var = this.r;
        switch (b) {
            case 0:
                uj1 uj1Var = (uj1) nu5Var;
                if (p3cVar2 != null || p3cVar != null) {
                    uj1Var.p0 = p3cVar2;
                    uj1Var.q0 = p3cVar;
                    uj1Var.r0 = videoSize;
                    uj1Var.s0 = str;
                    uj1Var.t0 = d;
                    if (uj1Var.u0) {
                        ze zeVar = uj1Var.y0;
                        if (zeVar != null) {
                            try {
                                zeVar.dismiss();
                                uj1Var.y0 = null;
                            } catch (Exception e) {
                                tg4.g(e, true);
                            }
                        }
                        uj1Var.t0(false);
                        uj1Var.v0 = false;
                        uj1Var.p0();
                    }
                    uj1Var.q0(false, true);
                    uj1Var.h.setImageDrawable(null);
                    break;
                } else {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    uj1Var.y = fileLocation;
                    uj1Var.H = photoSize.location;
                    uj1Var.e.m(yt5.e(fileLocation), "50_50", uj1Var.s, null);
                    uj1Var.q0(true, false);
                    break;
                }
            case 1:
                ab2 ab2Var = (ab2) nu5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                ab2Var.z0 = fileLocation2;
                p3c p3cVar3 = this.c;
                p3c p3cVar4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (p3cVar3 != null || p3cVar4 != null || videoSize2 != null) {
                    long j = ab2Var.G0;
                    double d2 = this.h;
                    if (j != 0) {
                        qzc qzcVar = ab2Var.H0;
                        if (qzcVar != null) {
                            qzcVar.photo = new TLRPC.TL_userProfilePhoto();
                            TLRPC.UserProfilePhoto userProfilePhoto = ab2Var.H0.photo;
                            userProfilePhoto.photo_id = p3cVar3 != null ? p3cVar3.id : p3cVar4 != null ? p3cVar4.id : 0L;
                            userProfilePhoto.photo_big = photoSize.location;
                            userProfilePhoto.photo_small = photoSize2.location;
                            ab2Var.getMessagesController().p4(ab2Var.H0, true, false);
                        }
                        e9e e9eVar = new e9e();
                        if (p3cVar3 != null) {
                            e9eVar.file = p3cVar3;
                            e9eVar.flags |= 1;
                        }
                        if (p3cVar4 != null) {
                            e9eVar.video = p3cVar4;
                            int i = e9eVar.flags;
                            e9eVar.video_start_ts = d2;
                            e9eVar.flags = i | 6;
                        }
                        if (videoSize2 != null) {
                            e9eVar.video_emoji_markup = videoSize2;
                            e9eVar.flags |= 16;
                        }
                        e9eVar.bot = ab2Var.getMessagesController().u1(ab2Var.H0);
                        e9eVar.flags |= 32;
                        ab2Var.getConnectionsManager().sendRequest(e9eVar, new ra2(ab2Var, b2));
                    } else {
                        ab2Var.getMessagesController().z(ab2Var.A0, null, p3cVar3, p3cVar4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                    }
                    if (ab2Var.R0) {
                        try {
                            ze zeVar2 = ab2Var.b;
                            if (zeVar2 != null && zeVar2.isShowing()) {
                                ab2Var.b.dismiss();
                                ab2Var.b = null;
                            }
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                        ab2Var.S0 = false;
                        ab2Var.a.performClick();
                    }
                    ab2Var.A0(false, true);
                    break;
                } else {
                    od0 od0Var = ab2Var.e;
                    yt5 e3 = yt5.e(fileLocation2);
                    sd0 sd0Var = ab2Var.r;
                    Object obj = ab2Var.H0;
                    if (obj == null) {
                        obj = ab2Var.B0;
                    }
                    od0Var.m(e3, "50_50", sd0Var, obj);
                    ab2Var.g0.o(R.drawable.msg_addphoto, ki6.M0(2131752137, "ChatSetNewPhoto"), true);
                    if (ab2Var.W0 == null) {
                        ab2Var.W0 = new pa9(R.raw.camera_outline, nm.M(50.0f), nm.M(50.0f), false, null);
                    }
                    ab2Var.g0.e.setTranslationX(-nm.M(8.0f));
                    ab2Var.g0.e.setAnimation(ab2Var.W0);
                    ab2Var.A0(true, false);
                    break;
                }
                break;
            case 2:
                tp2 tp2Var = (tp2) nu5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                tp2Var.K = fileLocation3;
                p3c p3cVar5 = this.c;
                p3c p3cVar6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (p3cVar5 == null && p3cVar6 == null && videoSize3 == null) {
                    tp2Var.x.m(yt5.e(fileLocation3), "50_50", tp2Var.I, tp2Var.M);
                    tp2Var.n0(true, false);
                } else {
                    tp2Var.getMessagesController().z(tp2Var.c, null, p3cVar5, p3cVar6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    tp2Var.n0(false, true);
                }
                tp2Var.e.j3.O(true);
                break;
            case 3:
                xf5 xf5Var = (xf5) nu5Var;
                long j2 = xf5Var.e;
                mg5 mg5Var = xf5Var.f;
                j5 j5Var = mg5Var.m1;
                p3c p3cVar7 = this.c;
                p3c p3cVar8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (p3cVar7 != null || p3cVar8 != null || videoSize4 != null) {
                    double d3 = this.h;
                    String str2 = this.n;
                    if (j2 <= 0) {
                        gj7.w1(j5Var.a).z(-j2, null, p3cVar7, p3cVar8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new r45(xf5Var, (byte) 11));
                        break;
                    } else {
                        e9e e9eVar2 = new e9e();
                        if (p3cVar7 != null) {
                            e9eVar2.file = p3cVar7;
                            e9eVar2.flags |= 1;
                        }
                        if (p3cVar8 != null) {
                            e9eVar2.video = p3cVar8;
                            int i2 = e9eVar2.flags;
                            e9eVar2.video_start_ts = d3;
                            e9eVar2.flags = i2 | 6;
                        }
                        if (videoSize4 != null) {
                            e9eVar2.video_emoji_markup = videoSize4;
                            e9eVar2.flags |= 16;
                        }
                        ConnectionsManager.getInstance(j5Var.a).sendRequest(e9eVar2, new i04(xf5Var, str2, (byte) 10));
                        break;
                    }
                } else {
                    xf5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    xf5Var.b = fileLocation4;
                    yt5 e4 = yt5.e(fileLocation4);
                    xf5Var.d = e4;
                    mg5Var.k1.A(e4, yt5.e(xf5Var.c));
                    nm.a4(mg5Var.I1);
                    break;
                }
            case 4:
                nj5 nj5Var = (nj5) nu5Var;
                if (p3cVar2 != null || p3cVar != null || videoSize != null) {
                    nj5Var.H = p3cVar2;
                    nj5Var.I = p3cVar;
                    nj5Var.J = videoSize;
                    nj5Var.K = str;
                    nj5Var.L = d;
                    if (nj5Var.N) {
                        nj5Var.getMessagesController().S(nj5Var.c.getText().toString(), nj5Var.M, null, nj5Var.R, nj5Var.U, nj5Var.W, nj5Var.V, nj5Var.Y, nj5Var);
                    }
                    nj5Var.m0(false, true);
                    nj5Var.f.setImageDrawable(null);
                    break;
                } else {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    nj5Var.x = fileLocation5;
                    nj5Var.y = photoSize.location;
                    nj5Var.d.m(yt5.e(fileLocation5), "50_50", nj5Var.r, null);
                    nj5Var.m0(true, false);
                    break;
                }
            case 5:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) nu5Var).Y2(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                break;
            default:
                ((zja) nu5Var).n0(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                break;
        }
    }

    public /* synthetic */ kj1(tp2 tp2Var, TLRPC.PhotoSize photoSize, p3c p3cVar, p3c p3cVar2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = tp2Var;
        this.b = photoSize;
        this.c = p3cVar;
        this.d = p3cVar2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public /* synthetic */ kj1(xf5 xf5Var, p3c p3cVar, p3c p3cVar2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 3;
        this.r = xf5Var;
        this.c = p3cVar;
        this.d = p3cVar2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public /* synthetic */ kj1(ab2 ab2Var, TLRPC.PhotoSize photoSize, p3c p3cVar, p3c p3cVar2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = ab2Var;
        this.b = photoSize;
        this.c = p3cVar;
        this.d = p3cVar2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kj1(e eVar, p3c p3cVar, p3c p3cVar2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str, byte b) {
        this.a = b;
        this.r = (nu5) eVar;
        this.c = p3cVar;
        this.d = p3cVar2;
        this.e = videoSize;
        this.b = photoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
