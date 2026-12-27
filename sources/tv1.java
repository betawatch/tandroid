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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tv1 implements wn1 {
    public final /* synthetic */ zv1 a;

    public tv1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // wn1
    public final void A0(rd2 rd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        ou1 ou1Var = this.a.U.gb;
        FrameLayout frameLayout = ou1Var.K;
        HashMap hashMap = ou1Var.f;
        Random random = ou1Var.h;
        ArrayList arrayList = ou1Var.J;
        if (arrayList.size() > 12 || !rd2Var.getPhotoImage().D()) {
            return;
        }
        float f = rd2Var.getPhotoImage().R0;
        float f2 = rd2Var.getPhotoImage().Q0;
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (((s24) arrayList.get(i3)).p == rd2Var.getMessageObject().i1()) {
                i++;
                if (((s24) arrayList.get(i3)).r.x() == null || ((s24) arrayList.get(i3)).r.x().u()) {
                    return;
                }
            }
            if (((s24) arrayList.get(i3)).q != null && document != null && ((s24) arrayList.get(i3)).q.id == document.id) {
                i2++;
            }
        }
        if (i < 4) {
            s24 s24Var = new s24();
            s24Var.h = true;
            if (!s24Var.i) {
                s24Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                s24Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
            }
            s24Var.p = rd2Var.getMessageObject().i1();
            s24Var.m = true;
            ImageReceiver imageReceiver = s24Var.r;
            imageReceiver.x0 = true;
            int f3 = t24.f();
            if (i2 > 0) {
                Integer num = (Integer) hashMap.get(Long.valueOf(document.id));
                int intValue = num == null ? 0 : num.intValue();
                hashMap.put(Long.valueOf(document.id), Integer.valueOf((intValue + 1) % 4));
                StringBuilder sb = new StringBuilder();
                sb.append(intValue);
                sb.append("_");
                imageReceiver.y1 = ayb.j(sb, s24Var.p, "_");
            }
            s24Var.q = document;
            s24Var.r.c0(oz5.d(videoSize, document), kl4.o(f3, f3, "_"), null, "tgs", ou1Var.c, 1);
            imageReceiver.l0(ConnectionsManager.DEFAULT_DATACENTER_ID);
            imageReceiver.L(0);
            if (imageReceiver.x() != null) {
                if (s24Var.h) {
                    imageReceiver.x().J(0, false, true);
                }
                imageReceiver.x().start();
            }
            arrayList.add(s24Var);
            if (ou1Var.n) {
                imageReceiver.H();
                imageReceiver.o0(frameLayout);
            }
            frameLayout.invalidate();
        }
    }

    @Override // wn1
    public final void D(zn1 zn1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.U.v6(zn1Var, reactionCount, z, f, f2);
    }

    @Override // wn1
    public final void G(zn1 zn1Var, int i) {
        ps7 ps7Var = new ps7((Object) this, (Object) zn1Var, i, (byte) 13);
        rx1 rx1Var = this.a.U;
        if (!rx1Var.H0.R) {
            ps7Var.run();
        } else {
            rx1Var.Xb(false, true, true);
            an.i3(ps7Var, 80L);
        }
    }

    @Override // wn1
    public final void X0(zn1 zn1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        rx1 rx1Var = this.a.U;
        if (str != null) {
            b(zn1Var);
            f31 f31Var = rx1Var.Kc;
            w29 w29Var = w29.M2;
            q55.V0(LaunchActivity.R(), str, f31Var);
            return;
        }
        i = ((e) rx1Var).currentAccount;
        j29 j29Var = new j29(rx1Var, i, rx1Var.j(), new p75(tL_premiumGiftOption), null, rx1Var.Na);
        j29Var.D2 = false;
        j29Var.W1 = zn1Var.getMessageObject().Z3();
        rx1Var.showDialog(j29Var);
    }

    @Override // wn1
    public final boolean Y0(zn1 zn1Var, float f, float f2) {
        boolean z;
        rx1 rx1Var = this.a.U;
        z = ((e) rx1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return rx1Var.f6(zn1Var, false, false, f, f2, true, true, false);
    }

    @Override // wn1
    public final long a() {
        return 0L;
    }

    public final void b(zn1 zn1Var) {
        rx1 rx1Var = this.a.U;
        f31 f31Var = rx1Var.Kc;
        if (f31Var != null) {
            f31Var.a(true);
        }
        rx1Var.Kc = zn1Var.getMessageObject() == null ? null : new qv1(this, zn1Var);
    }

    @Override // wn1
    public final long c() {
        return this.a.U.c();
    }

    @Override // wn1
    public final void c0(long j) {
        rx1 rx1Var = this.a.U;
        int i = rx1.Yd;
        rx1Var.Pa(j);
    }

    @Override // wn1
    public final void h0(zn1 zn1Var) {
        rx1 rx1Var = this.a.U;
        vh7 messageObject = zn1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !zn1Var.getMessageObject().a4() && zn1Var.getMessageObject().k5() && zn1Var.getMessageObject().e3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var.getResourceProvider(), rx1Var.getParentActivity());
            String M0 = qo6.M0(2131745848, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131745849, null);
            alertDialog$Builder.j(qo6.M0(2131745885, null), new ue1((Object) this, (byte) 13));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            rx1Var.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, rx1Var.getResourceProvider());
            }
        }
    }

    @Override // wn1
    public final boolean i() {
        return false;
    }

    @Override // wn1
    public final void k(zn1 zn1Var) {
        st1 st1Var;
        rx1 rx1Var = this.a.U;
        vh7 messageObject = zn1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        pt1 pt1Var = rx1Var.E0;
        if (pt1Var != null && (st1Var = rx1Var.G0) != null && st1Var.y < 0) {
            int childCount = pt1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = rx1Var.E0.getChildAt(childCount);
                rx1Var.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && a4g.d(childAt)) {
                    rx1Var.r7(childAt);
                    break;
                }
                childCount--;
            }
        }
        rx1Var.sd(messageObject, false);
    }

    @Override // wn1
    public final void m(zn1 zn1Var, String str) {
        b(zn1Var);
        rx1 rx1Var = this.a.U;
        q55.V0(rx1Var, str, rx1Var.Kc);
    }

    @Override // wn1
    public final void o(zn1 zn1Var, int i, int i2) {
        us1 us1Var = new us1((Object) this, (Object) zn1Var, i, i2, (byte) 1);
        rx1 rx1Var = this.a.U;
        if (!rx1Var.H0.R) {
            us1Var.run();
        } else {
            rx1Var.Xb(false, true, true);
            an.i3(us1Var, 80L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wn1
    public final void p(zn1 zn1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File L;
        int i;
        TLRPC.WallPaper wallPaper;
        String str;
        vh7 messageObject = zn1Var.getMessageObject();
        PhotoViewer s0 = PhotoViewer.s0();
        rx1 rx1Var = this.a.U;
        s0.U1(null, rx1Var, rx1Var.Na);
        TLRPC.PhotoSize y = hk4.y(messageObject.p0, 640, false, null, false);
        if (zn1Var.getMessageObject().D == 24) {
            ewb orCreateStoryViewer = rx1Var.getOrCreateStoryViewer();
            pt1 pt1Var = rx1Var.E0;
            orCreateStoryViewer.getClass();
            vh7 messageObject2 = zn1Var.getMessageObject();
            if (rx1Var.getParentActivity() == null || messageObject2.D != 24) {
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject2.k.media;
            TL_stories.StoryItem storyItem = messageMedia.storyItem;
            storyItem.dialogId = dm3.n(messageMedia.peer);
            storyItem.messageId = messageObject2.i1();
            orCreateStoryViewer.J(rx1Var.getParentActivity(), messageObject2.k.media.storyItem, vpb.a(pt1Var));
            return;
        }
        if (zn1Var.getMessageObject().D != 22) {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList == null || arrayList.isEmpty()) {
                videoSize = null;
                videoSize2 = null;
            } else {
                videoSize = hk4.z(1000, messageObject.k.action.photo.video_sizes);
                ArrayList<TLRPC.VideoSize> arrayList2 = messageObject.k.action.photo.video_sizes;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if ((arrayList2.get(i2) instanceof TLRPC.TL_videoSizeEmojiMarkup) || (arrayList2.get(i2) instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                        videoSize2 = arrayList2.get(i2);
                        break;
                    }
                }
                videoSize2 = null;
            }
            if (zn1Var.getMessageObject().D != 21 || messageObject.a4()) {
                if (videoSize != null) {
                    PhotoViewer.s0().l1(videoSize.location, oz5.j(videoSize, messageObject.k.action.photo), rx1Var.pb);
                    if (zn1Var.getMessageObject().D == 21) {
                        PhotoViewer.s0().Y1(qo6.M0(2131743821, null));
                        return;
                    }
                    return;
                }
                if (y == null) {
                    PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, rx1Var.pb);
                    return;
                }
                PhotoViewer.s0().l1(y.location, oz5.i(y, messageObject.k.action.photo), rx1Var.pb);
                if (zn1Var.getMessageObject().D == 21) {
                    PhotoViewer.s0().Y1(qo6.M0(2131743824, null));
                    return;
                }
                return;
            }
            if (messageObject.q) {
                return;
            }
            if (videoSize2 != null) {
                e06 e06Var = new e06(0, true, true);
                e06Var.a = rx1Var;
                e06Var.d();
                e06Var.c.s1.Q0(null, videoSize2, 0L);
                e06Var.b = new pq1((Object) rx1Var, (Object) new TLRPC.FileLocation[1], (Object) new TLRPC.FileLocation[1], rx1Var.getUserConfig().e(), (byte) 6);
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            oz5.j(videoSize, messageObject.k.action.photo);
            hk4 fileLoader = rx1Var.getFileLoader();
            if (videoSize == null) {
                TLRPC.Photo photo = messageObject.k.action.photo;
                fileLoader.getClass();
                L = hk4.L(photo);
            } else {
                fileLoader.getClass();
                L = hk4.L(videoSize);
            }
            File file = new File(hk4.B(4), L.getName());
            if (!L.exists()) {
                if (!file.exists()) {
                    return;
                } else {
                    L = file;
                }
            }
            t17 t17Var = new t17(0, L.getAbsolutePath(), 0, false, 0, 0);
            t17Var.a = rx1Var.e0.getFieldText();
            t17Var.b = videoSize != null;
            arrayList3.add(t17Var);
            PhotoViewer.s0().p1(arrayList3, 0, 1, false, new sv1(this, messageObject, t17Var), null);
            if (t17Var.b) {
                PhotoViewer.s0().Y1(qo6.M0(2131743821, null));
            } else {
                PhotoViewer.s0().Y1(qo6.M0(2131743824, null));
            }
            c06 c06Var = new c06(1, rx1Var.getUserConfig().f());
            c06Var.e = videoSize != null;
            c06Var.b = rx1Var.getMessagesController().b2(Long.valueOf(rx1Var.q6));
            PhotoViewer.s0().H1(c06Var);
            return;
        }
        i = ((e) rx1Var).currentAccount;
        kq7 w1 = kq7.w1(i);
        if (zn1Var.h0() && messageObject.i1() < 0 && (str = w1.O2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
            jrd jrdVar = w1.P2;
            if (jrdVar != null) {
                if (jrdVar.s != null) {
                    for (int i3 = 0; i3 < w1.P2.s.size(); i3++) {
                        ConnectionsManager.getInstance(w1.currentAccount).cancelRequest(((Integer) w1.P2.s.get(i3)).intValue(), true);
                    }
                }
                hk4.I(w1.currentAccount).b(w1.O2, false);
                long j = w1.P2.n;
                if (j != 0) {
                    if (j >= 0) {
                        TLRPC.UserFull c2 = w1.c2(j);
                        if (c2 != null) {
                            c2.wallpaper = w1.P2.t;
                            e38.f(w1.currentAccount).k(70, Long.valueOf(w1.P2.n), c2);
                        }
                    } else {
                        TLRPC.ChatFull P0 = w1.P0(-j);
                        if (P0 != null) {
                            P0.wallpaper = w1.P2.t;
                            e38 f = e38.f(w1.currentAccount);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, P0, 0, bool, bool);
                        }
                    }
                }
                w1.P2 = null;
                w1.O2 = null;
            }
            rx1Var.mb(messageObject);
            return;
        }
        if (!zn1Var.R()) {
            rx1Var.oc();
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
            TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
            if (wallPaper2.pattern || wallPaper2.document == null) {
                String str2 = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper2.settings;
                g3f g3fVar = new g3f(str2, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, an.u1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, wallPaper2.settings.motion);
                wallPaper = g3fVar;
                if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                    g3fVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                    wallPaper = g3fVar;
                }
            } else {
                wallPaper = wallPaper2;
            }
            boolean o = ord.I.o();
            ttd ttdVar = new ttd(wallPaper, rx1Var, o);
            TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
            if (wallPaperSettings2 != null) {
                boolean z = wallPaperSettings2.blur;
                boolean z2 = wallPaperSettings2.motion;
                ttdVar.K1 = z;
                ttdVar.J1 = z2;
                ttdVar.s1 = wallPaperSettings2.intensity / 100.0f;
            }
            ttdVar.v0 = messageObject;
            ttdVar.p1(vh7.E0(messageObject.k));
            ttdVar.a.a = rx1Var.Na;
            ttdVar.u1 = new utd(rx1Var, o);
            rx1Var.presentFragment(ttdVar);
        }
    }

    @Override // wn1
    public final void w0(zn1 zn1Var) {
        rx1 rx1Var = this.a.U;
        if (rx1Var.E0 == null || rx1Var.H0 == null) {
            return;
        }
        ViewParent parent = zn1Var.getParent();
        pt1 pt1Var = rx1Var.E0;
        if (parent == pt1Var) {
            pt1Var.getClass();
            int U = RecyclerView.U(zn1Var);
            if (U != -1) {
                rx1Var.H0.g(U);
            }
        }
    }

    @Override // wn1
    public final void x0(zn1 zn1Var) {
        rx1 rx1Var = this.a.U;
        vh7 messageObject = zn1Var.getMessageObject();
        if (messageObject == null || rx1Var.k2 == null) {
            return;
        }
        if (yg2.p0(rx1Var.e)) {
            rx1Var.k2.k(vh7.y1(messageObject.k), true);
        } else {
            rx1Var.k2.k(messageObject.f2(), true);
        }
    }

    @Override // wn1
    public final e y() {
        return this.a.U;
    }

    @Override // wn1
    public final void z(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
