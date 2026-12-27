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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sv1 implements vn1 {
    public final /* synthetic */ yv1 a;

    public sv1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override // vn1
    public final void D(yn1 yn1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.U.v6(yn1Var, reactionCount, z, f, f2);
    }

    @Override // vn1
    public final void G(yn1 yn1Var, int i) {
        bs7 bs7Var = new bs7((Object) this, (Object) yn1Var, i, (byte) 13);
        qx1 qx1Var = this.a.U;
        if (!qx1Var.H0.R) {
            bs7Var.run();
        } else {
            qx1Var.Xb(false, true, true);
            an.i3(bs7Var, 80L);
        }
    }

    @Override // vn1
    public final void W0(yn1 yn1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        qx1 qx1Var = this.a.U;
        if (str != null) {
            b(yn1Var);
            e31 e31Var = qx1Var.Kc;
            w19 w19Var = w19.M2;
            p55.V0(LaunchActivity.R(), str, e31Var);
            return;
        }
        i = ((e) qx1Var).currentAccount;
        j19 j19Var = new j19(qx1Var, i, qx1Var.j(), new o75(tL_premiumGiftOption), null, qx1Var.Na);
        j19Var.D2 = false;
        j19Var.W1 = yn1Var.getMessageObject().Z3();
        qx1Var.showDialog(j19Var);
    }

    @Override // vn1
    public final boolean X0(yn1 yn1Var, float f, float f2) {
        boolean z;
        qx1 qx1Var = this.a.U;
        z = ((e) qx1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return qx1Var.f6(yn1Var, false, false, f, f2, true, true, false);
    }

    @Override // vn1
    public final long a() {
        return 0L;
    }

    public final void b(yn1 yn1Var) {
        qx1 qx1Var = this.a.U;
        e31 e31Var = qx1Var.Kc;
        if (e31Var != null) {
            e31Var.a(true);
        }
        qx1Var.Kc = yn1Var.getMessageObject() == null ? null : new pv1(this, yn1Var);
    }

    @Override // vn1
    public final void b0(long j) {
        qx1 qx1Var = this.a.U;
        int i = qx1.Yd;
        qx1Var.Pa(j);
    }

    @Override // vn1
    public final long c() {
        return this.a.U.c();
    }

    @Override // vn1
    public final void g0(yn1 yn1Var) {
        qx1 qx1Var = this.a.U;
        hh7 messageObject = yn1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !yn1Var.getMessageObject().a4() && yn1Var.getMessageObject().k5() && yn1Var.getMessageObject().e3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qx1Var.getResourceProvider(), qx1Var.getParentActivity());
            String M0 = oo6.M0(2131745848, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = oo6.M0(2131745849, null);
            alertDialog$Builder.j(oo6.M0(2131745885, null), new te1((Object) this, (byte) 13));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            qx1Var.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                hrd.X(textView, fqd.k7, qx1Var.getResourceProvider());
            }
        }
    }

    @Override // vn1
    public final boolean i() {
        return false;
    }

    @Override // vn1
    public final void k(yn1 yn1Var) {
        rt1 rt1Var;
        qx1 qx1Var = this.a.U;
        hh7 messageObject = yn1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        ot1 ot1Var = qx1Var.E0;
        if (ot1Var != null && (rt1Var = qx1Var.G0) != null && rt1Var.y < 0) {
            int childCount = ot1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = qx1Var.E0.getChildAt(childCount);
                qx1Var.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && p2g.d(childAt)) {
                    qx1Var.r7(childAt);
                    break;
                }
                childCount--;
            }
        }
        qx1Var.sd(messageObject, false);
    }

    @Override // vn1
    public final void m(yn1 yn1Var, String str) {
        b(yn1Var);
        qx1 qx1Var = this.a.U;
        p55.V0(qx1Var, str, qx1Var.Kc);
    }

    @Override // vn1
    public final void o(yn1 yn1Var, int i, int i2) {
        ts1 ts1Var = new ts1((Object) this, (Object) yn1Var, i, i2, (byte) 1);
        qx1 qx1Var = this.a.U;
        if (!qx1Var.H0.R) {
            ts1Var.run();
        } else {
            qx1Var.Xb(false, true, true);
            an.i3(ts1Var, 80L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vn1
    public final void p(yn1 yn1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File L;
        int i;
        TLRPC.WallPaper wallPaper;
        String str;
        hh7 messageObject = yn1Var.getMessageObject();
        PhotoViewer s0 = PhotoViewer.s0();
        qx1 qx1Var = this.a.U;
        s0.U1(null, qx1Var, qx1Var.Na);
        TLRPC.PhotoSize y = gk4.y(messageObject.p0, 640, false, null, false);
        if (yn1Var.getMessageObject().D == 24) {
            gvb orCreateStoryViewer = qx1Var.getOrCreateStoryViewer();
            ot1 ot1Var = qx1Var.E0;
            orCreateStoryViewer.getClass();
            hh7 messageObject2 = yn1Var.getMessageObject();
            if (qx1Var.getParentActivity() == null || messageObject2.D != 24) {
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject2.k.media;
            TL_stories.StoryItem storyItem = messageMedia.storyItem;
            storyItem.dialogId = cm3.n(messageMedia.peer);
            storyItem.messageId = messageObject2.i1();
            orCreateStoryViewer.J(qx1Var.getParentActivity(), messageObject2.k.media.storyItem, vob.a(ot1Var));
            return;
        }
        if (yn1Var.getMessageObject().D != 22) {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList == null || arrayList.isEmpty()) {
                videoSize = null;
                videoSize2 = null;
            } else {
                videoSize = gk4.z(1000, messageObject.k.action.photo.video_sizes);
                ArrayList<TLRPC.VideoSize> arrayList2 = messageObject.k.action.photo.video_sizes;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if ((arrayList2.get(i2) instanceof TLRPC.TL_videoSizeEmojiMarkup) || (arrayList2.get(i2) instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                        videoSize2 = arrayList2.get(i2);
                        break;
                    }
                }
                videoSize2 = null;
            }
            if (yn1Var.getMessageObject().D != 21 || messageObject.a4()) {
                if (videoSize != null) {
                    PhotoViewer.s0().l1(videoSize.location, mz5.j(videoSize, messageObject.k.action.photo), qx1Var.pb);
                    if (yn1Var.getMessageObject().D == 21) {
                        PhotoViewer.s0().Y1(oo6.M0(2131743821, null));
                        return;
                    }
                    return;
                }
                if (y == null) {
                    PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, qx1Var.pb);
                    return;
                }
                PhotoViewer.s0().l1(y.location, mz5.i(y, messageObject.k.action.photo), qx1Var.pb);
                if (yn1Var.getMessageObject().D == 21) {
                    PhotoViewer.s0().Y1(oo6.M0(2131743824, null));
                    return;
                }
                return;
            }
            if (messageObject.q) {
                return;
            }
            if (videoSize2 != null) {
                c06 c06Var = new c06(0, true, true);
                c06Var.a = qx1Var;
                c06Var.d();
                c06Var.c.s1.Q0(null, videoSize2, 0L);
                c06Var.b = new oq1((Object) qx1Var, (Object) new TLRPC.FileLocation[1], (Object) new TLRPC.FileLocation[1], qx1Var.getUserConfig().e(), (byte) 6);
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            mz5.j(videoSize, messageObject.k.action.photo);
            gk4 fileLoader = qx1Var.getFileLoader();
            if (videoSize == null) {
                TLRPC.Photo photo = messageObject.k.action.photo;
                fileLoader.getClass();
                L = gk4.L(photo);
            } else {
                fileLoader.getClass();
                L = gk4.L(videoSize);
            }
            File file = new File(gk4.B(4), L.getName());
            if (!L.exists()) {
                if (!file.exists()) {
                    return;
                } else {
                    L = file;
                }
            }
            f17 f17Var = new f17(0, L.getAbsolutePath(), 0, false, 0, 0);
            f17Var.a = qx1Var.e0.getFieldText();
            f17Var.b = videoSize != null;
            arrayList3.add(f17Var);
            PhotoViewer.s0().p1(arrayList3, 0, 1, false, new rv1(this, messageObject, f17Var), null);
            if (f17Var.b) {
                PhotoViewer.s0().Y1(oo6.M0(2131743821, null));
            } else {
                PhotoViewer.s0().Y1(oo6.M0(2131743824, null));
            }
            a06 a06Var = new a06(1, qx1Var.getUserConfig().f());
            a06Var.e = videoSize != null;
            a06Var.b = qx1Var.getMessagesController().b2(Long.valueOf(qx1Var.q6));
            PhotoViewer.s0().H1(a06Var);
            return;
        }
        i = ((e) qx1Var).currentAccount;
        wp7 w1 = wp7.w1(i);
        if (yn1Var.h0() && messageObject.i1() < 0 && (str = w1.O2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
            aqd aqdVar = w1.P2;
            if (aqdVar != null) {
                if (aqdVar.s != null) {
                    for (int i3 = 0; i3 < w1.P2.s.size(); i3++) {
                        ConnectionsManager.getInstance(w1.currentAccount).cancelRequest(((Integer) w1.P2.s.get(i3)).intValue(), true);
                    }
                }
                gk4.I(w1.currentAccount).b(w1.O2, false);
                long j = w1.P2.n;
                if (j != 0) {
                    if (j >= 0) {
                        TLRPC.UserFull c2 = w1.c2(j);
                        if (c2 != null) {
                            c2.wallpaper = w1.P2.t;
                            q28.f(w1.currentAccount).k(70, Long.valueOf(w1.P2.n), c2);
                        }
                    } else {
                        TLRPC.ChatFull P0 = w1.P0(-j);
                        if (P0 != null) {
                            P0.wallpaper = w1.P2.t;
                            q28 f = q28.f(w1.currentAccount);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, P0, 0, bool, bool);
                        }
                    }
                }
                w1.P2 = null;
                w1.O2 = null;
            }
            qx1Var.mb(messageObject);
            return;
        }
        if (!yn1Var.R()) {
            qx1Var.oc();
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
            TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
            if (wallPaper2.pattern || wallPaper2.document == null) {
                String str2 = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper2.settings;
                r1f r1fVar = new r1f(str2, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, an.u1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, wallPaper2.settings.motion);
                wallPaper = r1fVar;
                if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                    r1fVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                    wallPaper = r1fVar;
                }
            } else {
                wallPaper = wallPaper2;
            }
            boolean o = fqd.I.o();
            ksd ksdVar = new ksd(wallPaper, qx1Var, o);
            TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
            if (wallPaperSettings2 != null) {
                boolean z = wallPaperSettings2.blur;
                boolean z2 = wallPaperSettings2.motion;
                ksdVar.K1 = z;
                ksdVar.J1 = z2;
                ksdVar.s1 = wallPaperSettings2.intensity / 100.0f;
            }
            ksdVar.v0 = messageObject;
            ksdVar.p1(hh7.E0(messageObject.k));
            ksdVar.a.a = qx1Var.Na;
            ksdVar.u1 = new lsd(qx1Var, o);
            qx1Var.presentFragment(ksdVar);
        }
    }

    @Override // vn1
    public final void v0(yn1 yn1Var) {
        qx1 qx1Var = this.a.U;
        if (qx1Var.E0 == null || qx1Var.H0 == null) {
            return;
        }
        ViewParent parent = yn1Var.getParent();
        ot1 ot1Var = qx1Var.E0;
        if (parent == ot1Var) {
            ot1Var.getClass();
            int U = RecyclerView.U(yn1Var);
            if (U != -1) {
                qx1Var.H0.g(U);
            }
        }
    }

    @Override // vn1
    public final void w0(yn1 yn1Var) {
        qx1 qx1Var = this.a.U;
        hh7 messageObject = yn1Var.getMessageObject();
        if (messageObject == null || qx1Var.k2 == null) {
            return;
        }
        if (xg2.p0(qx1Var.e)) {
            qx1Var.k2.k(hh7.y1(messageObject.k), true);
        } else {
            qx1Var.k2.k(messageObject.f2(), true);
        }
    }

    @Override // vn1
    public final e y() {
        return this.a.U;
    }

    @Override // vn1
    public final void z0(qd2 qd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        nu1 nu1Var = this.a.U.gb;
        FrameLayout frameLayout = nu1Var.K;
        HashMap hashMap = nu1Var.f;
        Random random = nu1Var.h;
        ArrayList arrayList = nu1Var.J;
        if (arrayList.size() > 12 || !qd2Var.getPhotoImage().D()) {
            return;
        }
        float f = qd2Var.getPhotoImage().R0;
        float f2 = qd2Var.getPhotoImage().Q0;
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (((r24) arrayList.get(i3)).p == qd2Var.getMessageObject().i1()) {
                i++;
                if (((r24) arrayList.get(i3)).r.x() == null || ((r24) arrayList.get(i3)).r.x().u()) {
                    return;
                }
            }
            if (((r24) arrayList.get(i3)).q != null && document != null && ((r24) arrayList.get(i3)).q.id == document.id) {
                i2++;
            }
        }
        if (i < 4) {
            r24 r24Var = new r24();
            r24Var.h = true;
            if (!r24Var.i) {
                r24Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                r24Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
            }
            r24Var.p = qd2Var.getMessageObject().i1();
            r24Var.m = true;
            ImageReceiver imageReceiver = r24Var.r;
            imageReceiver.x0 = true;
            int f3 = s24.f();
            if (i2 > 0) {
                Integer num = (Integer) hashMap.get(Long.valueOf(document.id));
                int intValue = num == null ? 0 : num.intValue();
                hashMap.put(Long.valueOf(document.id), Integer.valueOf((intValue + 1) % 4));
                StringBuilder sb = new StringBuilder();
                sb.append(intValue);
                sb.append("_");
                imageReceiver.y1 = uwb.j(sb, r24Var.p, "_");
            }
            r24Var.q = document;
            r24Var.r.c0(mz5.d(videoSize, document), jl4.o(f3, f3, "_"), null, "tgs", nu1Var.c, 1);
            imageReceiver.l0(ConnectionsManager.DEFAULT_DATACENTER_ID);
            imageReceiver.L(0);
            if (imageReceiver.x() != null) {
                if (r24Var.h) {
                    imageReceiver.x().J(0, false, true);
                }
                imageReceiver.x().start();
            }
            arrayList.add(r24Var);
            if (nu1Var.n) {
                imageReceiver.H();
                imageReceiver.o0(frameLayout);
            }
            frameLayout.invalidate();
        }
    }

    @Override // vn1
    public final void z(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
