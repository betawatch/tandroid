// default package

import android.text.TextUtils;
import android.view.View;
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
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class st1 implements ol1 {
    public final /* synthetic */ xt1 a;

    public st1(xt1 xt1Var) {
        this.a = xt1Var;
    }

    @Override // ol1
    public final void C(rl1 rl1Var, int i) {
        li7 li7Var = new li7((Object) this, (Object) rl1Var, i, (byte) 13);
        ov1 ov1Var = this.a.R;
        if (!ov1Var.D0.O) {
            li7Var.run();
        } else {
            ov1Var.Kb(false, true, true);
            gl.e3(li7Var, 80L);
        }
    }

    @Override // ol1
    public final void I(long j) {
        ov1 ov1Var = this.a.R;
        int i = ov1.Ed;
        ov1Var.Ea(j);
    }

    @Override // ol1
    public final void J(rl1 rl1Var) {
        ov1 ov1Var = this.a.R;
        z77 messageObject = rl1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !rl1Var.getMessageObject().O3() && rl1Var.getMessageObject().X4() && rl1Var.getMessageObject().S2()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var.getResourceProvider(), ov1Var.getParentActivity());
            String M0 = ue6.M0(2131745998, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131745999, null);
            alertDialog$Builder.j(ue6.M0(2131746035, null), new fe1((Object) this, (byte) 12));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            ov1Var.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.q7, ov1Var.getResourceProvider());
            }
        }
    }

    @Override // ol1
    public final long a() {
        return 0L;
    }

    public final void b(rl1 rl1Var) {
        ov1 ov1Var = this.a.R;
        x01 x01Var = ov1Var.tc;
        if (x01Var != null) {
            x01Var.a(true);
        }
        ov1Var.tc = rl1Var.getMessageObject() == null ? null : new pt1(this, rl1Var);
    }

    @Override // ol1
    public final void b0(rl1 rl1Var) {
        ov1 ov1Var = this.a.R;
        z77 messageObject = rl1Var.getMessageObject();
        if (messageObject == null || ov1Var.g2 == null) {
            return;
        }
        if (ae2.p0(ov1Var.e)) {
            ov1Var.g2.k(z77.u1(messageObject.k), true);
        } else {
            ov1Var.g2.k(messageObject.Y1(), true);
        }
    }

    @Override // ol1
    public final long c() {
        return this.a.R.c();
    }

    @Override // ol1
    public final boolean g() {
        return false;
    }

    @Override // ol1
    public final void g0(rl1 rl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        ov1 ov1Var = this.a.R;
        if (str != null) {
            b(rl1Var);
            x01 x01Var = ov1Var.tc;
            oq8 oq8Var = oq8.J2;
            hy4.U0(LaunchActivity.Q(), str, x01Var);
            return;
        }
        i = ((e) ov1Var).currentAccount;
        bq8 bq8Var = new bq8(ov1Var, i, ov1Var.i(), new dz4(tL_premiumGiftOption), null, ov1Var.Da);
        bq8Var.A2 = false;
        bq8Var.T1 = rl1Var.getMessageObject().N3();
        ov1Var.showDialog(bq8Var);
    }

    @Override // ol1
    public final void i(rl1 rl1Var) {
        mr1 mr1Var;
        ov1 ov1Var = this.a.R;
        z77 messageObject = rl1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        jr1 jr1Var = ov1Var.A0;
        if (jr1Var != null && (mr1Var = ov1Var.C0) != null && mr1Var.y < 0) {
            int childCount = jr1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = ov1Var.A0.getChildAt(childCount);
                ov1Var.A0.getClass();
                if (RecyclerView.S(childAt) >= 0) {
                    if (childAt instanceof yc2) {
                        if (((yc2) childAt).getCurrentMessagesGroup() == null) {
                            ov1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof rl1) {
                        ov1Var.h7(childAt);
                        break;
                    }
                }
                childCount--;
            }
        }
        ov1Var.Yc(messageObject, false);
    }

    @Override // ol1
    public final boolean j0(rl1 rl1Var, float f, float f2) {
        boolean z;
        ov1 ov1Var = this.a.R;
        z = ((e) ov1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return ov1Var.Y5(rl1Var, false, false, f, f2, true, true, false);
    }

    @Override // ol1
    public final void k(rl1 rl1Var, String str) {
        b(rl1Var);
        ov1 ov1Var = this.a.R;
        hy4.U0(ov1Var, str, ov1Var.tc);
    }

    @Override // ol1
    public final void n(rl1 rl1Var, int i, int i2) {
        oq1 oq1Var = new oq1((Object) this, (Object) rl1Var, i, i2, (byte) 1);
        ov1 ov1Var = this.a.R;
        if (!ov1Var.D0.O) {
            oq1Var.run();
        } else {
            ov1Var.Kb(false, true, true);
            gl.e3(oq1Var, 80L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ol1
    public final void o(rl1 rl1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File J;
        int i;
        TLRPC.WallPaper wallPaper;
        String str;
        z77 messageObject = rl1Var.getMessageObject();
        PhotoViewer r0 = PhotoViewer.r0();
        ov1 ov1Var = this.a.R;
        r0.T1(null, ov1Var, ov1Var.Da);
        TLRPC.PhotoSize x = ud4.x(messageObject.p0, 640, false, null, false);
        if (rl1Var.getMessageObject().D == 24) {
            ohb orCreateStoryViewer = ov1Var.getOrCreateStoryViewer();
            jr1 jr1Var = ov1Var.A0;
            orCreateStoryViewer.getClass();
            z77 messageObject2 = rl1Var.getMessageObject();
            if (ov1Var.getParentActivity() == null || messageObject2.D != 24) {
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject2.k.media;
            TL_stories.StoryItem storyItem = messageMedia.storyItem;
            storyItem.dialogId = bh3.n(messageMedia.peer);
            storyItem.messageId = messageObject2.e1();
            orCreateStoryViewer.J(ov1Var.getParentActivity(), messageObject2.k.media.storyItem, mbb.a(jr1Var));
            return;
        }
        if (rl1Var.getMessageObject().D != 22) {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList == null || arrayList.isEmpty()) {
                videoSize = null;
                videoSize2 = null;
            } else {
                videoSize = ud4.y(1000, messageObject.k.action.photo.video_sizes);
                ArrayList<TLRPC.VideoSize> arrayList2 = messageObject.k.action.photo.video_sizes;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if ((arrayList2.get(i2) instanceof TLRPC.TL_videoSizeEmojiMarkup) || (arrayList2.get(i2) instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                        videoSize2 = arrayList2.get(i2);
                        break;
                    }
                }
                videoSize2 = null;
            }
            if (rl1Var.getMessageObject().D != 21 || messageObject.O3()) {
                if (videoSize != null) {
                    PhotoViewer.r0().k1(videoSize.location, iq5.j(videoSize, messageObject.k.action.photo), ov1Var.fb);
                    if (rl1Var.getMessageObject().D == 21) {
                        PhotoViewer.r0().X1(ue6.M0(2131744012, null));
                        return;
                    }
                    return;
                }
                if (x == null) {
                    PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, ov1Var.fb);
                    return;
                }
                PhotoViewer.r0().k1(x.location, iq5.i(x, messageObject.k.action.photo), ov1Var.fb);
                if (rl1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(ue6.M0(2131744015, null));
                    return;
                }
                return;
            }
            if (messageObject.q) {
                return;
            }
            if (videoSize2 != null) {
                yq5 yq5Var = new yq5(0, true, true);
                yq5Var.a = ov1Var;
                yq5Var.d();
                yq5Var.c.p1.K0(null, videoSize2, 0L);
                yq5Var.b = new xn1((Object) ov1Var, (Object) new TLRPC.FileLocation[1], (Object) new TLRPC.FileLocation[1], ov1Var.getUserConfig().e(), (byte) 6);
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            iq5.j(videoSize, messageObject.k.action.photo);
            ud4 fileLoader = ov1Var.getFileLoader();
            if (videoSize == null) {
                TLRPC.Photo photo = messageObject.k.action.photo;
                fileLoader.getClass();
                J = ud4.J(photo);
            } else {
                fileLoader.getClass();
                J = ud4.J(videoSize);
            }
            File file = new File(ud4.A(4), J.getName());
            if (!J.exists()) {
                if (!file.exists()) {
                    return;
                } else {
                    J = file;
                }
            }
            rr6 rr6Var = new rr6(0, J.getAbsolutePath(), 0, false, 0, 0);
            rr6Var.a = ov1Var.a0.getFieldText();
            rr6Var.b = videoSize != null;
            arrayList3.add(rr6Var);
            PhotoViewer.r0().o1(arrayList3, 0, 1, false, new rt1(this, messageObject, rr6Var), null);
            if (rr6Var.b) {
                PhotoViewer.r0().X1(ue6.M0(2131744012, null));
            } else {
                PhotoViewer.r0().X1(ue6.M0(2131744015, null));
            }
            wq5 wq5Var = new wq5(1, ov1Var.getUserConfig().f());
            wq5Var.e = videoSize != null;
            wq5Var.b = ov1Var.getMessagesController().X1(Long.valueOf(ov1Var.l6));
            PhotoViewer.r0().G1(wq5Var);
            return;
        }
        i = ((e) ov1Var).currentAccount;
        fg7 s1 = fg7.s1(i);
        RadialProgress2 radialProgress2 = rl1Var.K1;
        if (radialProgress2 != null && radialProgress2.i.q == 3 && messageObject.e1() < 0 && (str = s1.J2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
            zsb zsbVar = s1.K2;
            if (zsbVar != null) {
                if (zsbVar.s != null) {
                    for (int i3 = 0; i3 < s1.K2.s.size(); i3++) {
                        ConnectionsManager.getInstance(s1.currentAccount).cancelRequest(((Integer) s1.K2.s.get(i3)).intValue(), true);
                    }
                }
                ud4.H(s1.currentAccount).b(s1.J2, false);
                long j = s1.K2.n;
                if (j != 0) {
                    if (j >= 0) {
                        TLRPC.UserFull Y1 = s1.Y1(j);
                        if (Y1 != null) {
                            Y1.wallpaper = s1.K2.t;
                            or7.f(s1.currentAccount).k(68, Long.valueOf(s1.K2.n), Y1);
                        }
                    } else {
                        TLRPC.ChatFull N0 = s1.N0(-j);
                        if (N0 != null) {
                            N0.wallpaper = s1.K2.t;
                            or7 f = or7.f(s1.currentAccount);
                            Boolean bool = Boolean.FALSE;
                            f.k(31, N0, 0, bool, bool);
                        }
                    }
                }
                s1.K2 = null;
                s1.J2 = null;
            }
            ov1Var.bb(messageObject);
            return;
        }
        z77 z77Var = rl1Var.Q0;
        if (z77Var == null || !rl1Var.V(z77Var) || rl1Var.y1 == null) {
            ov1Var.Zb();
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
            TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
            if (wallPaper2.pattern || wallPaper2.document == null) {
                String str2 = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper2.settings;
                p1d p1dVar = new p1d(str2, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, gl.r1(wallPaperSettings.rotation, false), r1.intensity / 100.0f, wallPaper2.settings.motion);
                wallPaper = p1dVar;
                if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                    p1dVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                    wallPaper = p1dVar;
                }
            } else {
                wallPaper = wallPaper2;
            }
            boolean o = etb.I.o();
            evb evbVar = new evb(wallPaper, ov1Var, o);
            TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
            if (wallPaperSettings2 != null) {
                boolean z = wallPaperSettings2.blur;
                boolean z2 = wallPaperSettings2.motion;
                evbVar.H1 = z;
                evbVar.G1 = z2;
                evbVar.p1 = wallPaperSettings2.intensity / 100.0f;
            }
            evbVar.s0 = messageObject;
            evbVar.h1(z77.B0(messageObject.k));
            evbVar.a.a = ov1Var.Da;
            evbVar.r1 = new fvb(ov1Var, o);
            ov1Var.presentFragment(evbVar);
        }
    }

    @Override // ol1
    public final void r(rl1 rl1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        ls1 ls1Var = this.a.R.Wa;
        FrameLayout frameLayout = ls1Var.H;
        HashMap hashMap = ls1Var.f;
        Random random = ls1Var.h;
        ArrayList arrayList = ls1Var.G;
        if (arrayList.size() > 12 || !rl1Var.getPhotoImage().E()) {
            return;
        }
        float f = rl1Var.getPhotoImage().O0;
        float f2 = rl1Var.getPhotoImage().N0;
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (((cx3) arrayList.get(i3)).p == rl1Var.getMessageObject().e1()) {
                i++;
                if (((cx3) arrayList.get(i3)).r.y() == null || ((cx3) arrayList.get(i3)).r.y().t()) {
                    return;
                }
            }
            if (((cx3) arrayList.get(i3)).q != null && document != null && ((cx3) arrayList.get(i3)).q.id == document.id) {
                i2++;
            }
        }
        if (i < 4) {
            cx3 cx3Var = new cx3();
            cx3Var.h = true;
            if (!cx3Var.i) {
                cx3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                cx3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
            }
            cx3Var.p = rl1Var.getMessageObject().e1();
            cx3Var.m = true;
            ImageReceiver imageReceiver = cx3Var.r;
            imageReceiver.u0 = true;
            int f3 = dx3.f();
            if (i2 > 0) {
                Integer num = (Integer) hashMap.get(Long.valueOf(document.id));
                int intValue = num == null ? 0 : num.intValue();
                hashMap.put(Long.valueOf(document.id), Integer.valueOf((intValue + 1) % 4));
                StringBuilder sb = new StringBuilder();
                sb.append(intValue);
                sb.append("_");
                imageReceiver.w1 = nm9.k(sb, cx3Var.p, "_");
            }
            cx3Var.q = document;
            cx3Var.r.d0(iq5.d(videoSize, document), nf4.n(f3, f3, "_"), null, "tgs", ls1Var.c, 1);
            imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
            imageReceiver.M(0);
            if (imageReceiver.y() != null) {
                if (cx3Var.h) {
                    imageReceiver.y().I(0, false, true);
                }
                imageReceiver.y().start();
            }
            arrayList.add(cx3Var);
            if (ls1Var.n) {
                imageReceiver.I();
                imageReceiver.p0(frameLayout);
            }
            frameLayout.invalidate();
        }
    }

    @Override // ol1
    public final e w() {
        return this.a.R;
    }

    @Override // ol1
    public final void y(rl1 rl1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.o6(rl1Var, reactionCount, z, f, f2);
    }

    @Override // ol1
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
