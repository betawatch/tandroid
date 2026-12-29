// default package

import android.graphics.RectF;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.PhotoSize b;
    public final /* synthetic */ g6c c;
    public final /* synthetic */ g6c d;
    public final /* synthetic */ TLRPC.VideoSize e;
    public final /* synthetic */ TLRPC.PhotoSize f;
    public final /* synthetic */ double h;
    public final /* synthetic */ String n;
    public final /* synthetic */ pu5 r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lj1(e eVar, g6c g6cVar, g6c g6cVar2, TLRPC.VideoSize videoSize, String str, double d, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, byte b) {
        this.a = b;
        this.r = (pu5) eVar;
        this.c = g6cVar;
        this.d = g6cVar2;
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
        g6c g6cVar = this.d;
        g6c g6cVar2 = this.c;
        TLRPC.PhotoSize photoSize = this.f;
        TLRPC.PhotoSize photoSize2 = this.b;
        byte b2 = 1;
        pu5 pu5Var = this.r;
        switch (b) {
            case 0:
                vj1 vj1Var = (vj1) pu5Var;
                if (g6cVar2 != null || g6cVar != null) {
                    vj1Var.p0 = g6cVar2;
                    vj1Var.q0 = g6cVar;
                    vj1Var.r0 = videoSize;
                    vj1Var.s0 = str;
                    vj1Var.t0 = d;
                    if (vj1Var.u0) {
                        ze zeVar = vj1Var.y0;
                        if (zeVar != null) {
                            try {
                                zeVar.dismiss();
                                vj1Var.y0 = null;
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                        }
                        vj1Var.t0(false);
                        vj1Var.v0 = false;
                        vj1Var.p0();
                    }
                    vj1Var.q0(false, true);
                    vj1Var.h.setImageDrawable(null);
                    break;
                } else {
                    TLRPC.FileLocation fileLocation = photoSize2.location;
                    vj1Var.y = fileLocation;
                    vj1Var.H = photoSize.location;
                    vj1Var.e.m(au5.e(fileLocation), "50_50", vj1Var.s, null);
                    vj1Var.q0(true, false);
                    break;
                }
            case 1:
                bb2 bb2Var = (bb2) pu5Var;
                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                bb2Var.z0 = fileLocation2;
                g6c g6cVar3 = this.c;
                g6c g6cVar4 = this.d;
                TLRPC.VideoSize videoSize2 = this.e;
                if (g6cVar3 != null || g6cVar4 != null || videoSize2 != null) {
                    long j = bb2Var.G0;
                    double d2 = this.h;
                    if (j != 0) {
                        k2d k2dVar = bb2Var.H0;
                        if (k2dVar != null) {
                            k2dVar.photo = new TLRPC.TL_userProfilePhoto();
                            TLRPC.UserProfilePhoto userProfilePhoto = bb2Var.H0.photo;
                            userProfilePhoto.photo_id = g6cVar3 != null ? g6cVar3.id : g6cVar4 != null ? g6cVar4.id : 0L;
                            userProfilePhoto.photo_big = photoSize.location;
                            userProfilePhoto.photo_small = photoSize2.location;
                            bb2Var.getMessagesController().n4(bb2Var.H0, true, false);
                        }
                        bce bceVar = new bce();
                        if (g6cVar3 != null) {
                            bceVar.file = g6cVar3;
                            bceVar.flags |= 1;
                        }
                        if (g6cVar4 != null) {
                            bceVar.video = g6cVar4;
                            int i = bceVar.flags;
                            bceVar.video_start_ts = d2;
                            bceVar.flags = i | 6;
                        }
                        if (videoSize2 != null) {
                            bceVar.video_emoji_markup = videoSize2;
                            bceVar.flags |= 16;
                        }
                        bceVar.bot = bb2Var.getMessagesController().u1(bb2Var.H0);
                        bceVar.flags |= 32;
                        bb2Var.getConnectionsManager().sendRequest(bceVar, new sa2(bb2Var, b2));
                    } else {
                        bb2Var.getMessagesController().z(bb2Var.A0, null, g6cVar3, g6cVar4, videoSize2, d2, this.n, photoSize2.location, photoSize.location, null);
                    }
                    if (bb2Var.R0) {
                        try {
                            ze zeVar2 = bb2Var.b;
                            if (zeVar2 != null && zeVar2.isShowing()) {
                                bb2Var.b.dismiss();
                                bb2Var.b = null;
                            }
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                        }
                        bb2Var.S0 = false;
                        bb2Var.a.performClick();
                    }
                    bb2Var.A0(false, true);
                    break;
                } else {
                    od0 od0Var = bb2Var.e;
                    au5 e3 = au5.e(fileLocation2);
                    sd0 sd0Var = bb2Var.r;
                    Object obj = bb2Var.H0;
                    if (obj == null) {
                        obj = bb2Var.B0;
                    }
                    od0Var.m(e3, "50_50", sd0Var, obj);
                    bb2Var.g0.o(R.drawable.msg_addphoto, fj6.M0(2131752137, "ChatSetNewPhoto"), true);
                    if (bb2Var.W0 == null) {
                        bb2Var.W0 = new ic9(R.raw.camera_outline, nm.M(50.0f), nm.M(50.0f), false, null);
                    }
                    bb2Var.g0.e.setTranslationX(-nm.M(8.0f));
                    bb2Var.g0.e.setAnimation(bb2Var.W0);
                    bb2Var.A0(true, false);
                    break;
                }
                break;
            case 2:
                up2 up2Var = (up2) pu5Var;
                TLRPC.FileLocation fileLocation3 = photoSize2.location;
                up2Var.K = fileLocation3;
                g6c g6cVar5 = this.c;
                g6c g6cVar6 = this.d;
                TLRPC.VideoSize videoSize3 = this.e;
                if (g6cVar5 == null && g6cVar6 == null && videoSize3 == null) {
                    up2Var.x.m(au5.e(fileLocation3), "50_50", up2Var.I, up2Var.M);
                    up2Var.n0(true, false);
                } else {
                    up2Var.getMessagesController().z(up2Var.c, null, g6cVar5, g6cVar6, videoSize3, this.h, this.n, photoSize2.location, photoSize.location, null);
                    up2Var.n0(false, true);
                }
                up2Var.e.j3.O(true);
                break;
            case 3:
                zf5 zf5Var = (zf5) pu5Var;
                long j2 = zf5Var.e;
                og5 og5Var = zf5Var.f;
                j5 j5Var = og5Var.m1;
                g6c g6cVar7 = this.c;
                g6c g6cVar8 = this.d;
                TLRPC.VideoSize videoSize4 = this.e;
                if (g6cVar7 != null || g6cVar8 != null || videoSize4 != null) {
                    double d3 = this.h;
                    String str2 = this.n;
                    if (j2 <= 0) {
                        mk7.w1(j5Var.a).z(-j2, null, g6cVar7, g6cVar8, videoSize4, d3, str2, photoSize2.location, photoSize.location, new s45(zf5Var, (byte) 11));
                        break;
                    } else {
                        bce bceVar2 = new bce();
                        if (g6cVar7 != null) {
                            bceVar2.file = g6cVar7;
                            bceVar2.flags |= 1;
                        }
                        if (g6cVar8 != null) {
                            bceVar2.video = g6cVar8;
                            int i2 = bceVar2.flags;
                            bceVar2.video_start_ts = d3;
                            bceVar2.flags = i2 | 6;
                        }
                        if (videoSize4 != null) {
                            bceVar2.video_emoji_markup = videoSize4;
                            bceVar2.flags |= 16;
                        }
                        ConnectionsManager.getInstance(j5Var.a).sendRequest(bceVar2, new j04(zf5Var, str2, (byte) 10));
                        break;
                    }
                } else {
                    zf5Var.c = photoSize2.location;
                    TLRPC.FileLocation fileLocation4 = photoSize.location;
                    zf5Var.b = fileLocation4;
                    au5 e4 = au5.e(fileLocation4);
                    zf5Var.d = e4;
                    og5Var.k1.A(e4, au5.e(zf5Var.c));
                    nm.a4(og5Var.I1);
                    break;
                }
            case 4:
                pj5 pj5Var = (pj5) pu5Var;
                if (g6cVar2 != null || g6cVar != null || videoSize != null) {
                    pj5Var.H = g6cVar2;
                    pj5Var.I = g6cVar;
                    pj5Var.J = videoSize;
                    pj5Var.K = str;
                    pj5Var.L = d;
                    if (pj5Var.N) {
                        pj5Var.getMessagesController().S(pj5Var.c.getText().toString(), pj5Var.M, null, pj5Var.R, pj5Var.U, pj5Var.W, pj5Var.V, pj5Var.Y, pj5Var);
                    }
                    pj5Var.m0(false, true);
                    pj5Var.f.setImageDrawable(null);
                    break;
                } else {
                    TLRPC.FileLocation fileLocation5 = photoSize2.location;
                    pj5Var.x = fileLocation5;
                    pj5Var.y = photoSize.location;
                    pj5Var.d.m(au5.e(fileLocation5), "50_50", pj5Var.r, null);
                    pj5Var.m0(true, false);
                    break;
                }
            case 5:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) pu5Var).Y2(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                break;
            default:
                ((ula) pu5Var).n0(this.c, this.d, this.e, this.b, this.f, this.h, this.n);
                break;
        }
    }

    public /* synthetic */ lj1(up2 up2Var, TLRPC.PhotoSize photoSize, g6c g6cVar, g6c g6cVar2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 2;
        this.r = up2Var;
        this.b = photoSize;
        this.c = g6cVar;
        this.d = g6cVar2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.f = photoSize2;
    }

    public /* synthetic */ lj1(zf5 zf5Var, g6c g6cVar, g6c g6cVar2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        this.a = (byte) 3;
        this.r = zf5Var;
        this.c = g6cVar;
        this.d = g6cVar2;
        this.e = videoSize;
        this.h = d;
        this.n = str;
        this.b = photoSize;
        this.f = photoSize2;
    }

    public /* synthetic */ lj1(bb2 bb2Var, TLRPC.PhotoSize photoSize, g6c g6cVar, g6c g6cVar2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        this.a = (byte) 1;
        this.r = bb2Var;
        this.b = photoSize;
        this.c = g6cVar;
        this.d = g6cVar2;
        this.e = videoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lj1(e eVar, g6c g6cVar, g6c g6cVar2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str, byte b) {
        this.a = b;
        this.r = (pu5) eVar;
        this.c = g6cVar;
        this.d = g6cVar2;
        this.e = videoSize;
        this.b = photoSize;
        this.f = photoSize2;
        this.h = d;
        this.n = str;
    }
}
