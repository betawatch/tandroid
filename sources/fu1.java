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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fu1 implements bm1 {
    public final /* synthetic */ ku1 a;

    public fu1(ku1 ku1Var) {
        this.a = ku1Var;
    }

    @Override // bm1
    public final void C(em1 em1Var, int i) {
        fj7 fj7Var = new fj7((Object) this, (Object) em1Var, i, (byte) 13);
        bw1 bw1Var = this.a.R;
        if (!bw1Var.D0.O) {
            fj7Var.run();
        } else {
            bw1Var.Kb(false, true, true);
            ol.e3(fj7Var, 80L);
        }
    }

    @Override // bm1
    public final void I(long j) {
        bw1 bw1Var = this.a.R;
        int i = bw1.Ed;
        bw1Var.Ea(j);
    }

    @Override // bm1
    public final void J(em1 em1Var) {
        bw1 bw1Var = this.a.R;
        t87 messageObject = em1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !em1Var.getMessageObject().O3() && em1Var.getMessageObject().X4() && em1Var.getMessageObject().S2()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bw1Var.getResourceProvider(), bw1Var.getParentActivity());
            String M0 = pf6.M0(2131745998, null);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = M0;
            pdVar.U = pf6.M0(2131745999, null);
            alertDialog$Builder.j(pf6.M0(2131746035, null), new re1((Object) this, (byte) 12));
            alertDialog$Builder.g(pf6.M0(2131752562, null), null);
            bw1Var.showDialog(pdVar);
            TextView textView = (TextView) pdVar.c(-1);
            if (textView != null) {
                vub.X(textView, xtb.q7, bw1Var.getResourceProvider());
            }
        }
    }

    @Override // bm1
    public final long a() {
        return 0L;
    }

    public final void b(em1 em1Var) {
        bw1 bw1Var = this.a.R;
        j11 j11Var = bw1Var.tc;
        if (j11Var != null) {
            j11Var.a(true);
        }
        bw1Var.tc = em1Var.getMessageObject() == null ? null : new cu1(this, em1Var);
    }

    @Override // bm1
    public final void b0(em1 em1Var) {
        bw1 bw1Var = this.a.R;
        t87 messageObject = em1Var.getMessageObject();
        if (messageObject == null || bw1Var.g2 == null) {
            return;
        }
        if (ne2.p0(bw1Var.e)) {
            bw1Var.g2.k(t87.u1(messageObject.k), true);
        } else {
            bw1Var.g2.k(messageObject.Y1(), true);
        }
    }

    @Override // bm1
    public final long c() {
        return this.a.R.c();
    }

    @Override // bm1
    public final void f0(em1 em1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        bw1 bw1Var = this.a.R;
        if (str != null) {
            b(em1Var);
            j11 j11Var = bw1Var.tc;
            dr8 dr8Var = dr8.J2;
            cz4.U0(LaunchActivity.Q(), str, j11Var);
            return;
        }
        i = ((e) bw1Var).currentAccount;
        qq8 qq8Var = new qq8(bw1Var, i, bw1Var.i(), new yz4(tL_premiumGiftOption), null, bw1Var.Da);
        qq8Var.A2 = false;
        qq8Var.T1 = em1Var.getMessageObject().N3();
        bw1Var.showDialog(qq8Var);
    }

    @Override // bm1
    public final boolean g() {
        return false;
    }

    @Override // bm1
    public final void i(em1 em1Var) {
        zr1 zr1Var;
        bw1 bw1Var = this.a.R;
        t87 messageObject = em1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        wr1 wr1Var = bw1Var.A0;
        if (wr1Var != null && (zr1Var = bw1Var.C0) != null && zr1Var.y < 0) {
            int childCount = wr1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = bw1Var.A0.getChildAt(childCount);
                bw1Var.A0.getClass();
                if (RecyclerView.S(childAt) >= 0) {
                    if (childAt instanceof ld2) {
                        if (((ld2) childAt).getCurrentMessagesGroup() == null) {
                            bw1Var.h7(childAt);
                            break;
                        }
                    } else if (childAt instanceof em1) {
                        bw1Var.h7(childAt);
                        break;
                    }
                }
                childCount--;
            }
        }
        bw1Var.Zc(messageObject, false);
    }

    @Override // bm1
    public final boolean i0(em1 em1Var, float f, float f2) {
        boolean z;
        bw1 bw1Var = this.a.R;
        z = ((e) bw1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return bw1Var.Y5(em1Var, false, false, f, f2, true, true, false);
    }

    @Override // bm1
    public final void k(em1 em1Var, String str) {
        b(em1Var);
        bw1 bw1Var = this.a.R;
        cz4.U0(bw1Var, str, bw1Var.tc);
    }

    @Override // bm1
    public final void m(em1 em1Var, int i, int i2) {
        br1 br1Var = new br1((Object) this, (Object) em1Var, i, i2, (byte) 1);
        bw1 bw1Var = this.a.R;
        if (!bw1Var.D0.O) {
            br1Var.run();
        } else {
            bw1Var.Kb(false, true, true);
            ol.e3(br1Var, 80L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bm1
    public final void n(em1 em1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File J;
        int i;
        TLRPC.WallPaper wallPaper;
        String str;
        t87 messageObject = em1Var.getMessageObject();
        PhotoViewer r0 = PhotoViewer.r0();
        bw1 bw1Var = this.a.R;
        r0.T1(null, bw1Var, bw1Var.Da);
        TLRPC.PhotoSize x = qe4.x(messageObject.p0, 640, false, null, false);
        if (em1Var.getMessageObject().D == 24) {
            hib orCreateStoryViewer = bw1Var.getOrCreateStoryViewer();
            wr1 wr1Var = bw1Var.A0;
            orCreateStoryViewer.getClass();
            t87 messageObject2 = em1Var.getMessageObject();
            if (bw1Var.getParentActivity() == null || messageObject2.D != 24) {
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject2.k.media;
            TL_stories.StoryItem storyItem = messageMedia.storyItem;
            storyItem.dialogId = uh3.n(messageMedia.peer);
            storyItem.messageId = messageObject2.e1();
            orCreateStoryViewer.J(bw1Var.getParentActivity(), messageObject2.k.media.storyItem, fcb.a(wr1Var));
            return;
        }
        if (em1Var.getMessageObject().D != 22) {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList == null || arrayList.isEmpty()) {
                videoSize = null;
                videoSize2 = null;
            } else {
                videoSize = qe4.y(1000, messageObject.k.action.photo.video_sizes);
                ArrayList<TLRPC.VideoSize> arrayList2 = messageObject.k.action.photo.video_sizes;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if ((arrayList2.get(i2) instanceof TLRPC.TL_videoSizeEmojiMarkup) || (arrayList2.get(i2) instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                        videoSize2 = arrayList2.get(i2);
                        break;
                    }
                }
                videoSize2 = null;
            }
            if (em1Var.getMessageObject().D != 21 || messageObject.O3()) {
                if (videoSize != null) {
                    PhotoViewer.r0().k1(videoSize.location, dr5.j(videoSize, messageObject.k.action.photo), bw1Var.fb);
                    if (em1Var.getMessageObject().D == 21) {
                        PhotoViewer.r0().X1(pf6.M0(2131744011, null));
                        return;
                    }
                    return;
                }
                if (x == null) {
                    PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, bw1Var.fb);
                    return;
                }
                PhotoViewer.r0().k1(x.location, dr5.i(x, messageObject.k.action.photo), bw1Var.fb);
                if (em1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(pf6.M0(2131744014, null));
                    return;
                }
                return;
            }
            if (messageObject.q) {
                return;
            }
            if (videoSize2 != null) {
                tr5 tr5Var = new tr5(0, true, true);
                tr5Var.a = bw1Var;
                tr5Var.d();
                tr5Var.c.p1.K0(null, videoSize2, 0L);
                tr5Var.b = new ko1((Object) bw1Var, (Object) new TLRPC.FileLocation[1], (Object) new TLRPC.FileLocation[1], bw1Var.getUserConfig().e(), (byte) 6);
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            dr5.j(videoSize, messageObject.k.action.photo);
            qe4 fileLoader = bw1Var.getFileLoader();
            if (videoSize == null) {
                TLRPC.Photo photo = messageObject.k.action.photo;
                fileLoader.getClass();
                J = qe4.J(photo);
            } else {
                fileLoader.getClass();
                J = qe4.J(videoSize);
            }
            File file = new File(qe4.A(4), J.getName());
            if (!J.exists()) {
                if (!file.exists()) {
                    return;
                } else {
                    J = file;
                }
            }
            ls6 ls6Var = new ls6(0, J.getAbsolutePath(), 0, false, 0, 0);
            ls6Var.a = bw1Var.a0.getFieldText();
            ls6Var.b = videoSize != null;
            arrayList3.add(ls6Var);
            PhotoViewer.r0().o1(arrayList3, 0, 1, false, new eu1(this, messageObject, ls6Var), null);
            if (ls6Var.b) {
                PhotoViewer.r0().X1(pf6.M0(2131744011, null));
            } else {
                PhotoViewer.r0().X1(pf6.M0(2131744014, null));
            }
            rr5 rr5Var = new rr5(1, bw1Var.getUserConfig().f());
            rr5Var.e = videoSize != null;
            rr5Var.b = bw1Var.getMessagesController().X1(Long.valueOf(bw1Var.l6));
            PhotoViewer.r0().G1(rr5Var);
            return;
        }
        i = ((e) bw1Var).currentAccount;
        zg7 s1 = zg7.s1(i);
        RadialProgress2 radialProgress2 = em1Var.K1;
        if (radialProgress2 != null && radialProgress2.i.q == 3 && messageObject.e1() < 0 && (str = s1.J2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
            rtb rtbVar = s1.K2;
            if (rtbVar != null) {
                if (rtbVar.s != null) {
                    for (int i3 = 0; i3 < s1.K2.s.size(); i3++) {
                        ConnectionsManager.getInstance(s1.currentAccount).cancelRequest(((Integer) s1.K2.s.get(i3)).intValue(), true);
                    }
                }
                qe4.H(s1.currentAccount).b(s1.J2, false);
                long j = s1.K2.n;
                if (j != 0) {
                    if (j >= 0) {
                        TLRPC.UserFull Y1 = s1.Y1(j);
                        if (Y1 != null) {
                            Y1.wallpaper = s1.K2.t;
                            es7.f(s1.currentAccount).k(68, Long.valueOf(s1.K2.n), Y1);
                        }
                    } else {
                        TLRPC.ChatFull N0 = s1.N0(-j);
                        if (N0 != null) {
                            N0.wallpaper = s1.K2.t;
                            es7 f = es7.f(s1.currentAccount);
                            Boolean bool = Boolean.FALSE;
                            f.k(31, N0, 0, bool, bool);
                        }
                    }
                }
                s1.K2 = null;
                s1.J2 = null;
            }
            bw1Var.bb(messageObject);
            return;
        }
        t87 t87Var = em1Var.Q0;
        if (t87Var == null || !em1Var.X(t87Var) || em1Var.y1 == null) {
            bw1Var.Zb();
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
            TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
            if (wallPaper2.pattern || wallPaper2.document == null) {
                String str2 = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper2.settings;
                o2d o2dVar = new o2d(str2, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, ol.r1(wallPaperSettings.rotation, false), r1.intensity / 100.0f, wallPaper2.settings.motion);
                wallPaper = o2dVar;
                if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                    o2dVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                    wallPaper = o2dVar;
                }
            } else {
                wallPaper = wallPaper2;
            }
            boolean o = xtb.I.o();
            xvb xvbVar = new xvb(wallPaper, bw1Var, o);
            TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
            if (wallPaperSettings2 != null) {
                boolean z = wallPaperSettings2.blur;
                boolean z2 = wallPaperSettings2.motion;
                xvbVar.H1 = z;
                xvbVar.G1 = z2;
                xvbVar.p1 = wallPaperSettings2.intensity / 100.0f;
            }
            xvbVar.s0 = messageObject;
            xvbVar.h1(t87.B0(messageObject.k));
            xvbVar.a.a = bw1Var.Da;
            xvbVar.r1 = new yvb(bw1Var, o);
            bw1Var.presentFragment(xvbVar);
        }
    }

    @Override // bm1
    public final void q(em1 em1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        ys1 ys1Var = this.a.R.Wa;
        FrameLayout frameLayout = ys1Var.H;
        HashMap hashMap = ys1Var.f;
        Random random = ys1Var.h;
        ArrayList arrayList = ys1Var.G;
        if (arrayList.size() > 12 || !em1Var.getPhotoImage().E()) {
            return;
        }
        float f = em1Var.getPhotoImage().O0;
        float f2 = em1Var.getPhotoImage().N0;
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (((vx3) arrayList.get(i3)).p == em1Var.getMessageObject().e1()) {
                i++;
                if (((vx3) arrayList.get(i3)).r.y() == null || ((vx3) arrayList.get(i3)).r.y().t()) {
                    return;
                }
            }
            if (((vx3) arrayList.get(i3)).q != null && document != null && ((vx3) arrayList.get(i3)).q.id == document.id) {
                i2++;
            }
        }
        if (i < 4) {
            vx3 vx3Var = new vx3();
            vx3Var.h = true;
            if (!vx3Var.i) {
                vx3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                vx3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
            }
            vx3Var.p = em1Var.getMessageObject().e1();
            vx3Var.m = true;
            ImageReceiver imageReceiver = vx3Var.r;
            imageReceiver.u0 = true;
            int f3 = wx3.f();
            if (i2 > 0) {
                Integer num = (Integer) hashMap.get(Long.valueOf(document.id));
                int intValue = num == null ? 0 : num.intValue();
                hashMap.put(Long.valueOf(document.id), Integer.valueOf((intValue + 1) % 4));
                StringBuilder sb = new StringBuilder();
                sb.append(intValue);
                sb.append("_");
                imageReceiver.w1 = dn9.l(sb, vx3Var.p, "_");
            }
            vx3Var.q = document;
            vx3Var.r.d0(dr5.d(videoSize, document), jg4.m(f3, f3, "_"), null, "tgs", ys1Var.c, 1);
            imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
            imageReceiver.M(0);
            if (imageReceiver.y() != null) {
                if (vx3Var.h) {
                    imageReceiver.y().I(0, false, true);
                }
                imageReceiver.y().start();
            }
            arrayList.add(vx3Var);
            if (ys1Var.n) {
                imageReceiver.I();
                imageReceiver.p0(frameLayout);
            }
            frameLayout.invalidate();
        }
    }

    @Override // bm1
    public final e w() {
        return this.a.R;
    }

    @Override // bm1
    public final void y(em1 em1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.o6(em1Var, reactionCount, z, f, f2);
    }

    @Override // bm1
    public final void x(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
