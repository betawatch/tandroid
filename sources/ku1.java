// default package

import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ku1 implements im1 {
    public final /* synthetic */ pu1 a;

    public ku1(pu1 pu1Var) {
        this.a = pu1Var;
    }

    @Override // im1
    public final void A(long j) {
        gw1 gw1Var = this.a.R;
        int i = gw1.Pd;
        gw1Var.Ba(j);
    }

    @Override // im1
    public final void F(lm1 lm1Var) {
        gw1 gw1Var = this.a.R;
        ab7 messageObject = lm1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !lm1Var.getMessageObject().Q3() && lm1Var.getMessageObject().a5() && lm1Var.getMessageObject().U2()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var.getResourceProvider(), gw1Var.getParentActivity());
            String M0 = hi6.M0(2131745926, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = hi6.M0(2131745927, null);
            alertDialog$Builder.j(hi6.M0(2131745963, null), new ff1((Object) this, (byte) 11));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            gw1Var.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.k7, gw1Var.getResourceProvider());
            }
        }
    }

    @Override // im1
    public final void I(lm1 lm1Var) {
        gw1 gw1Var = this.a.R;
        if (gw1Var.A0 == null || gw1Var.D0 == null) {
            return;
        }
        ViewParent parent = lm1Var.getParent();
        es1 es1Var = gw1Var.A0;
        if (parent == es1Var) {
            es1Var.getClass();
            int T = RecyclerView.T(lm1Var);
            if (T != -1) {
                gw1Var.D0.g(T);
            }
        }
    }

    @Override // im1
    public final void L(lm1 lm1Var) {
        gw1 gw1Var = this.a.R;
        ab7 messageObject = lm1Var.getMessageObject();
        if (messageObject == null || gw1Var.g2 == null) {
            return;
        }
        if (bf2.p0(gw1Var.e)) {
            gw1Var.g2.k(ab7.v1(messageObject.k), true);
        } else {
            gw1Var.g2.k(messageObject.Z1(), true);
        }
    }

    @Override // im1
    public final void M(vb2 vb2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        gt1 gt1Var = this.a.R.Za;
        FrameLayout frameLayout = gt1Var.H;
        HashMap hashMap = gt1Var.f;
        Random random = gt1Var.h;
        ArrayList arrayList = gt1Var.G;
        if (arrayList.size() > 12 || !vb2Var.getPhotoImage().E()) {
            return;
        }
        float f = vb2Var.getPhotoImage().O0;
        float f2 = vb2Var.getPhotoImage().N0;
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (((ty3) arrayList.get(i3)).p == vb2Var.getMessageObject().f1()) {
                i++;
                if (((ty3) arrayList.get(i3)).r.y() == null || ((ty3) arrayList.get(i3)).r.y().u()) {
                    return;
                }
            }
            if (((ty3) arrayList.get(i3)).q != null && document != null && ((ty3) arrayList.get(i3)).q.id == document.id) {
                i2++;
            }
        }
        if (i < 4) {
            ty3 ty3Var = new ty3();
            ty3Var.h = true;
            if (!ty3Var.i) {
                ty3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                ty3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
            }
            ty3Var.p = vb2Var.getMessageObject().f1();
            ty3Var.m = true;
            ImageReceiver imageReceiver = ty3Var.r;
            imageReceiver.u0 = true;
            int f3 = uy3.f();
            if (i2 > 0) {
                Integer num = (Integer) hashMap.get(Long.valueOf(document.id));
                int intValue = num == null ? 0 : num.intValue();
                hashMap.put(Long.valueOf(document.id), Integer.valueOf((intValue + 1) % 4));
                StringBuilder sb = new StringBuilder();
                sb.append(intValue);
                sb.append("_");
                imageReceiver.w1 = ps9.k(sb, ty3Var.p, "_");
            }
            ty3Var.q = document;
            ty3Var.r.d0(st5.d(videoSize, document), io4.m(f3, f3, "_"), null, "tgs", gt1Var.c, 1);
            imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
            imageReceiver.M(0);
            if (imageReceiver.y() != null) {
                if (ty3Var.h) {
                    imageReceiver.y().J(0, false, true);
                }
                imageReceiver.y().start();
            }
            arrayList.add(ty3Var);
            if (gt1Var.n) {
                imageReceiver.I();
                imageReceiver.p0(frameLayout);
            }
            frameLayout.invalidate();
        }
    }

    @Override // im1
    public final void O(lm1 lm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        gw1 gw1Var = this.a.R;
        if (str != null) {
            b(lm1Var);
            u11 u11Var = gw1Var.Bc;
            su8 su8Var = su8.J2;
            l05.U0(LaunchActivity.Q(), str, u11Var);
            return;
        }
        i = ((e) gw1Var).currentAccount;
        eu8 eu8Var = new eu8(gw1Var, i, gw1Var.h(), new h25(tL_premiumGiftOption), null, gw1Var.Ga);
        eu8Var.A2 = false;
        eu8Var.T1 = lm1Var.getMessageObject().P3();
        gw1Var.showDialog(eu8Var);
    }

    @Override // im1
    public final boolean S(lm1 lm1Var, float f, float f2) {
        boolean z;
        gw1 gw1Var = this.a.R;
        z = ((e) gw1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return gw1Var.X5(lm1Var, false, false, f, f2, true, true, false);
    }

    @Override // im1
    public final long a() {
        return 0L;
    }

    public final void b(lm1 lm1Var) {
        gw1 gw1Var = this.a.R;
        u11 u11Var = gw1Var.Bc;
        if (u11Var != null) {
            u11Var.a(true);
        }
        gw1Var.Bc = lm1Var.getMessageObject() == null ? null : new hu1(this, lm1Var);
    }

    @Override // im1
    public final long c() {
        return this.a.R.c();
    }

    @Override // im1
    public final boolean m() {
        return false;
    }

    @Override // im1
    public final void n(lm1 lm1Var) {
        hs1 hs1Var;
        gw1 gw1Var = this.a.R;
        ab7 messageObject = lm1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        es1 es1Var = gw1Var.A0;
        if (es1Var != null && (hs1Var = gw1Var.C0) != null && hs1Var.y < 0) {
            int childCount = es1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = gw1Var.A0.getChildAt(childCount);
                gw1Var.A0.getClass();
                if (RecyclerView.T(childAt) >= 0 && b7e.d(childAt)) {
                    gw1Var.g7(childAt);
                    break;
                }
                childCount--;
            }
        }
        gw1Var.ad(messageObject, false);
    }

    @Override // im1
    public final void o(lm1 lm1Var, String str) {
        b(lm1Var);
        gw1 gw1Var = this.a.R;
        l05.U0(gw1Var, str, gw1Var.Bc);
    }

    @Override // im1
    public final void p(lm1 lm1Var, int i, int i2) {
        ir1 ir1Var = new ir1((Object) this, (Object) lm1Var, i, i2, (byte) 1);
        gw1 gw1Var = this.a.R;
        if (!gw1Var.D0.O) {
            ir1Var.run();
        } else {
            gw1Var.Ib(false, true, true);
            bm.g3(ir1Var, 80L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // im1
    public final void s(lm1 lm1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File K;
        int i;
        TLRPC.WallPaper wallPaper;
        String str;
        ab7 messageObject = lm1Var.getMessageObject();
        PhotoViewer r0 = PhotoViewer.r0();
        gw1 gw1Var = this.a.R;
        r0.T1(null, gw1Var, gw1Var.Ga);
        TLRPC.PhotoSize x = wf4.x(messageObject.p0, 640, false, null, false);
        if (lm1Var.getMessageObject().D == 24) {
            nmb orCreateStoryViewer = gw1Var.getOrCreateStoryViewer();
            es1 es1Var = gw1Var.A0;
            orCreateStoryViewer.getClass();
            ab7 messageObject2 = lm1Var.getMessageObject();
            if (gw1Var.getParentActivity() == null || messageObject2.D != 24) {
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject2.k.media;
            TL_stories.StoryItem storyItem = messageMedia.storyItem;
            storyItem.dialogId = si3.n(messageMedia.peer);
            storyItem.messageId = messageObject2.f1();
            orCreateStoryViewer.J(gw1Var.getParentActivity(), messageObject2.k.media.storyItem, jgb.a(es1Var));
            return;
        }
        if (lm1Var.getMessageObject().D != 22) {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList == null || arrayList.isEmpty()) {
                videoSize = null;
                videoSize2 = null;
            } else {
                videoSize = wf4.y(1000, messageObject.k.action.photo.video_sizes);
                ArrayList<TLRPC.VideoSize> arrayList2 = messageObject.k.action.photo.video_sizes;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if ((arrayList2.get(i2) instanceof TLRPC.TL_videoSizeEmojiMarkup) || (arrayList2.get(i2) instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                        videoSize2 = arrayList2.get(i2);
                        break;
                    }
                }
                videoSize2 = null;
            }
            if (lm1Var.getMessageObject().D != 21 || messageObject.Q3()) {
                if (videoSize != null) {
                    PhotoViewer.r0().k1(videoSize.location, st5.j(videoSize, messageObject.k.action.photo), gw1Var.ib);
                    if (lm1Var.getMessageObject().D == 21) {
                        PhotoViewer.r0().X1(hi6.M0(2131743928, null));
                        return;
                    }
                    return;
                }
                if (x == null) {
                    PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, gw1Var.ib);
                    return;
                }
                PhotoViewer.r0().k1(x.location, st5.i(x, messageObject.k.action.photo), gw1Var.ib);
                if (lm1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(hi6.M0(2131743931, null));
                    return;
                }
                return;
            }
            if (messageObject.q) {
                return;
            }
            if (videoSize2 != null) {
                iu5 iu5Var = new iu5(0, true, true);
                iu5Var.a = gw1Var;
                iu5Var.d();
                iu5Var.c.p1.R0(null, videoSize2, 0L);
                iu5Var.b = new fp1((Object) gw1Var, (Object) new TLRPC.FileLocation[1], (Object) new TLRPC.FileLocation[1], gw1Var.getUserConfig().e(), (byte) 6);
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            st5.j(videoSize, messageObject.k.action.photo);
            wf4 fileLoader = gw1Var.getFileLoader();
            if (videoSize == null) {
                TLRPC.Photo photo = messageObject.k.action.photo;
                fileLoader.getClass();
                K = wf4.K(photo);
            } else {
                fileLoader.getClass();
                K = wf4.K(videoSize);
            }
            File file = new File(wf4.A(4), K.getName());
            if (!K.exists()) {
                if (!file.exists()) {
                    return;
                } else {
                    K = file;
                }
            }
            tu6 tu6Var = new tu6(0, K.getAbsolutePath(), 0, false, 0, 0);
            tu6Var.a = gw1Var.a0.getFieldText();
            tu6Var.b = videoSize != null;
            arrayList3.add(tu6Var);
            PhotoViewer.r0().o1(arrayList3, 0, 1, false, new ju1(this, messageObject, tu6Var), null);
            if (tu6Var.b) {
                PhotoViewer.r0().X1(hi6.M0(2131743928, null));
            } else {
                PhotoViewer.r0().X1(hi6.M0(2131743931, null));
            }
            gu5 gu5Var = new gu5(1, gw1Var.getUserConfig().f());
            gu5Var.e = videoSize != null;
            gu5Var.b = gw1Var.getMessagesController().X1(Long.valueOf(gw1Var.l6));
            PhotoViewer.r0().G1(gu5Var);
            return;
        }
        i = ((e) gw1Var).currentAccount;
        lj7 s1 = lj7.s1(i);
        if (lm1Var.h0() && messageObject.f1() < 0 && (str = s1.L2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
            xxb xxbVar = s1.M2;
            if (xxbVar != null) {
                if (xxbVar.s != null) {
                    for (int i3 = 0; i3 < s1.M2.s.size(); i3++) {
                        ConnectionsManager.getInstance(s1.currentAccount).cancelRequest(((Integer) s1.M2.s.get(i3)).intValue(), true);
                    }
                }
                wf4.H(s1.currentAccount).b(s1.L2, false);
                long j = s1.M2.n;
                if (j != 0) {
                    if (j >= 0) {
                        TLRPC.UserFull Y1 = s1.Y1(j);
                        if (Y1 != null) {
                            Y1.wallpaper = s1.M2.t;
                            rv7.f(s1.currentAccount).k(70, Long.valueOf(s1.M2.n), Y1);
                        }
                    } else {
                        TLRPC.ChatFull N0 = s1.N0(-j);
                        if (N0 != null) {
                            N0.wallpaper = s1.M2.t;
                            rv7 f = rv7.f(s1.currentAccount);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, N0, 0, bool, bool);
                        }
                    }
                }
                s1.M2 = null;
                s1.L2 = null;
            }
            gw1Var.Ya(messageObject);
            return;
        }
        if (!lm1Var.V()) {
            gw1Var.Yb();
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
            TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
            if (wallPaper2.pattern || wallPaper2.document == null) {
                String str2 = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper2.settings;
                z6d z6dVar = new z6d(str2, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, bm.t1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, wallPaper2.settings.motion);
                wallPaper = z6dVar;
                if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                    z6dVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                    wallPaper = z6dVar;
                }
            } else {
                wallPaper = wallPaper2;
            }
            boolean o = cyb.I.o();
            g0c g0cVar = new g0c(wallPaper, gw1Var, o);
            TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
            if (wallPaperSettings2 != null) {
                boolean z = wallPaperSettings2.blur;
                boolean z2 = wallPaperSettings2.motion;
                g0cVar.H1 = z;
                g0cVar.G1 = z2;
                g0cVar.p1 = wallPaperSettings2.intensity / 100.0f;
            }
            g0cVar.s0 = messageObject;
            g0cVar.i1(ab7.B0(messageObject.k));
            g0cVar.a.a = gw1Var.Ga;
            g0cVar.r1 = new h0c(gw1Var, o);
            gw1Var.presentFragment(g0cVar);
        }
    }

    @Override // im1
    public final e v() {
        return this.a.R;
    }

    @Override // im1
    public final void y(lm1 lm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.n6(lm1Var, reactionCount, z, f, f2);
    }

    @Override // im1
    public final void z(lm1 lm1Var, int i) {
        pl7 pl7Var = new pl7((Object) this, (Object) lm1Var, i, (byte) 13);
        gw1 gw1Var = this.a.R;
        if (!gw1Var.D0.O) {
            pl7Var.run();
        } else {
            gw1Var.Ib(false, true, true);
            bm.g3(pl7Var, 80L);
        }
    }

    @Override // im1
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
