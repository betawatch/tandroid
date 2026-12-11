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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lu1 implements jm1 {
    public final /* synthetic */ qu1 a;

    public lu1(qu1 qu1Var) {
        this.a = qu1Var;
    }

    @Override // jm1
    public final void A(mm1 mm1Var, int i) {
        pk7 pk7Var = new pk7((Object) this, (Object) mm1Var, i, (byte) 13);
        hw1 hw1Var = this.a.R;
        if (!hw1Var.D0.O) {
            pk7Var.run();
        } else {
            hw1Var.Mb(false, true, true);
            am.g3(pk7Var, 80L);
        }
    }

    @Override // jm1
    public final void H(long j) {
        hw1 hw1Var = this.a.R;
        int i = hw1.Qd;
        hw1Var.Fa(j);
    }

    @Override // jm1
    public final void I(mm1 mm1Var) {
        hw1 hw1Var = this.a.R;
        ca7 messageObject = mm1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !mm1Var.getMessageObject().P3() && mm1Var.getMessageObject().Y4() && mm1Var.getMessageObject().T2()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hw1Var.getResourceProvider(), hw1Var.getParentActivity());
            String M0 = jh6.M0(2131745942, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131745943, null);
            alertDialog$Builder.j(jh6.M0(2131745979, null), new bf1((Object) this, (byte) 12));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            hw1Var.showDialog(ceVar);
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, hw1Var.getResourceProvider());
            }
        }
    }

    @Override // jm1
    public final void W(mm1 mm1Var) {
        hw1 hw1Var = this.a.R;
        ca7 messageObject = mm1Var.getMessageObject();
        if (messageObject == null || hw1Var.g2 == null) {
            return;
        }
        if (ve2.p0(hw1Var.e)) {
            hw1Var.g2.k(ca7.v1(messageObject.k), true);
        } else {
            hw1Var.g2.k(messageObject.Z1(), true);
        }
    }

    @Override // jm1
    public final long a() {
        return 0L;
    }

    @Override // jm1
    public final void a0(mm1 mm1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        hw1 hw1Var = this.a.R;
        if (str != null) {
            b(mm1Var);
            u11 u11Var = hw1Var.Cc;
            pt8 pt8Var = pt8.J2;
            tz4.U0(LaunchActivity.Q(), str, u11Var);
            return;
        }
        i = ((e) hw1Var).currentAccount;
        bt8 bt8Var = new bt8(hw1Var, i, hw1Var.i(), new r15(tL_premiumGiftOption), null, hw1Var.Ha);
        bt8Var.A2 = false;
        bt8Var.T1 = mm1Var.getMessageObject().O3();
        hw1Var.showDialog(bt8Var);
    }

    public final void b(mm1 mm1Var) {
        hw1 hw1Var = this.a.R;
        u11 u11Var = hw1Var.Cc;
        if (u11Var != null) {
            u11Var.a(true);
        }
        hw1Var.Cc = mm1Var.getMessageObject() == null ? null : new iu1(this, mm1Var);
    }

    @Override // jm1
    public final long c() {
        return this.a.R.c();
    }

    @Override // jm1
    public final boolean e0(mm1 mm1Var, float f, float f2) {
        boolean z;
        hw1 hw1Var = this.a.R;
        z = ((e) hw1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return hw1Var.Z5(mm1Var, false, false, f, f2, true, true, false);
    }

    @Override // jm1
    public final boolean f() {
        return false;
    }

    @Override // jm1
    public final void h(mm1 mm1Var) {
        is1 is1Var;
        hw1 hw1Var = this.a.R;
        ca7 messageObject = mm1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        fs1 fs1Var = hw1Var.A0;
        if (fs1Var != null && (is1Var = hw1Var.C0) != null && is1Var.y < 0) {
            int childCount = fs1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = hw1Var.A0.getChildAt(childCount);
                hw1Var.A0.getClass();
                if (RecyclerView.S(childAt) >= 0) {
                    if (childAt instanceof td2) {
                        if (((td2) childAt).getCurrentMessagesGroup() == null) {
                            hw1Var.i7(childAt);
                            break;
                        }
                    } else if (childAt instanceof mm1) {
                        hw1Var.i7(childAt);
                        break;
                    }
                }
                childCount--;
            }
        }
        hw1Var.cd(messageObject, false);
    }

    @Override // jm1
    public final void j(mm1 mm1Var, String str) {
        b(mm1Var);
        hw1 hw1Var = this.a.R;
        tz4.U0(hw1Var, str, hw1Var.Cc);
    }

    @Override // jm1
    public final void l(mm1 mm1Var, int i, int i2) {
        kr1 kr1Var = new kr1((Object) this, (Object) mm1Var, i, i2, (byte) 1);
        hw1 hw1Var = this.a.R;
        if (!hw1Var.D0.O) {
            kr1Var.run();
        } else {
            hw1Var.Mb(false, true, true);
            am.g3(kr1Var, 80L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jm1
    public final void m(mm1 mm1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File K;
        int i;
        TLRPC.WallPaper wallPaper;
        String str;
        ca7 messageObject = mm1Var.getMessageObject();
        PhotoViewer r0 = PhotoViewer.r0();
        hw1 hw1Var = this.a.R;
        r0.T1(null, hw1Var, hw1Var.Ha);
        TLRPC.PhotoSize x = gf4.x(messageObject.p0, 640, false, null, false);
        if (mm1Var.getMessageObject().D == 24) {
            ukb orCreateStoryViewer = hw1Var.getOrCreateStoryViewer();
            fs1 fs1Var = hw1Var.A0;
            orCreateStoryViewer.getClass();
            ca7 messageObject2 = mm1Var.getMessageObject();
            if (hw1Var.getParentActivity() == null || messageObject2.D != 24) {
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject2.k.media;
            TL_stories.StoryItem storyItem = messageMedia.storyItem;
            storyItem.dialogId = fi3.n(messageMedia.peer);
            storyItem.messageId = messageObject2.f1();
            orCreateStoryViewer.J(hw1Var.getParentActivity(), messageObject2.k.media.storyItem, ueb.a(fs1Var));
            return;
        }
        if (mm1Var.getMessageObject().D != 22) {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList == null || arrayList.isEmpty()) {
                videoSize = null;
                videoSize2 = null;
            } else {
                videoSize = gf4.y(1000, messageObject.k.action.photo.video_sizes);
                ArrayList<TLRPC.VideoSize> arrayList2 = messageObject.k.action.photo.video_sizes;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if ((arrayList2.get(i2) instanceof TLRPC.TL_videoSizeEmojiMarkup) || (arrayList2.get(i2) instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                        videoSize2 = arrayList2.get(i2);
                        break;
                    }
                }
                videoSize2 = null;
            }
            if (mm1Var.getMessageObject().D != 21 || messageObject.P3()) {
                if (videoSize != null) {
                    PhotoViewer.r0().k1(videoSize.location, vs5.j(videoSize, messageObject.k.action.photo), hw1Var.jb);
                    if (mm1Var.getMessageObject().D == 21) {
                        PhotoViewer.r0().X1(jh6.M0(2131743944, null));
                        return;
                    }
                    return;
                }
                if (x == null) {
                    PhotoViewer.r0().l1(messageObject, null, 0L, 0L, 0L, hw1Var.jb);
                    return;
                }
                PhotoViewer.r0().k1(x.location, vs5.i(x, messageObject.k.action.photo), hw1Var.jb);
                if (mm1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().X1(jh6.M0(2131743947, null));
                    return;
                }
                return;
            }
            if (messageObject.q) {
                return;
            }
            if (videoSize2 != null) {
                lt5 lt5Var = new lt5(0, true, true);
                lt5Var.a = hw1Var;
                lt5Var.d();
                lt5Var.c.p1.K0(null, videoSize2, 0L);
                lt5Var.b = new hp1((Object) hw1Var, (Object) new TLRPC.FileLocation[1], (Object) new TLRPC.FileLocation[1], hw1Var.getUserConfig().e(), (byte) 6);
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            vs5.j(videoSize, messageObject.k.action.photo);
            gf4 fileLoader = hw1Var.getFileLoader();
            if (videoSize == null) {
                TLRPC.Photo photo = messageObject.k.action.photo;
                fileLoader.getClass();
                K = gf4.K(photo);
            } else {
                fileLoader.getClass();
                K = gf4.K(videoSize);
            }
            File file = new File(gf4.A(4), K.getName());
            if (!K.exists()) {
                if (!file.exists()) {
                    return;
                } else {
                    K = file;
                }
            }
            vt6 vt6Var = new vt6(0, K.getAbsolutePath(), 0, false, 0, 0);
            vt6Var.a = hw1Var.a0.getFieldText();
            vt6Var.b = videoSize != null;
            arrayList3.add(vt6Var);
            PhotoViewer.r0().o1(arrayList3, 0, 1, false, new ku1(this, messageObject, vt6Var), null);
            if (vt6Var.b) {
                PhotoViewer.r0().X1(jh6.M0(2131743944, null));
            } else {
                PhotoViewer.r0().X1(jh6.M0(2131743947, null));
            }
            jt5 jt5Var = new jt5(1, hw1Var.getUserConfig().f());
            jt5Var.e = videoSize != null;
            jt5Var.b = hw1Var.getMessagesController().X1(Long.valueOf(hw1Var.l6));
            PhotoViewer.r0().G1(jt5Var);
            return;
        }
        i = ((e) hw1Var).currentAccount;
        li7 s1 = li7.s1(i);
        RadialProgress2 radialProgress2 = mm1Var.J1;
        if (radialProgress2 != null && radialProgress2.i.q == 3 && messageObject.f1() < 0 && (str = s1.L2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
            dwb dwbVar = s1.M2;
            if (dwbVar != null) {
                if (dwbVar.s != null) {
                    for (int i3 = 0; i3 < s1.M2.s.size(); i3++) {
                        ConnectionsManager.getInstance(s1.currentAccount).cancelRequest(((Integer) s1.M2.s.get(i3)).intValue(), true);
                    }
                }
                gf4.H(s1.currentAccount).b(s1.L2, false);
                long j = s1.M2.n;
                if (j != 0) {
                    if (j >= 0) {
                        TLRPC.UserFull Y1 = s1.Y1(j);
                        if (Y1 != null) {
                            Y1.wallpaper = s1.M2.t;
                            ru7.f(s1.currentAccount).k(70, Long.valueOf(s1.M2.n), Y1);
                        }
                    } else {
                        TLRPC.ChatFull N0 = s1.N0(-j);
                        if (N0 != null) {
                            N0.wallpaper = s1.M2.t;
                            ru7 f = ru7.f(s1.currentAccount);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, N0, 0, bool, bool);
                        }
                    }
                }
                s1.M2 = null;
                s1.L2 = null;
            }
            hw1Var.cb(messageObject);
            return;
        }
        ca7 ca7Var = mm1Var.P0;
        if (ca7Var == null || !mm1Var.U(ca7Var) || mm1Var.x1 == null) {
            hw1Var.bc();
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
            TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
            if (wallPaper2.pattern || wallPaper2.document == null) {
                String str2 = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper2.settings;
                w4d w4dVar = new w4d(str2, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, am.t1(wallPaperSettings.rotation, false), r1.intensity / 100.0f, wallPaper2.settings.motion);
                wallPaper = w4dVar;
                if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                    w4dVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                    wallPaper = w4dVar;
                }
            } else {
                wallPaper = wallPaper2;
            }
            boolean o = jwb.I.o();
            jyb jybVar = new jyb(wallPaper, hw1Var, o);
            TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
            if (wallPaperSettings2 != null) {
                boolean z = wallPaperSettings2.blur;
                boolean z2 = wallPaperSettings2.motion;
                jybVar.H1 = z;
                jybVar.G1 = z2;
                jybVar.p1 = wallPaperSettings2.intensity / 100.0f;
            }
            jybVar.s0 = messageObject;
            jybVar.i1(ca7.B0(messageObject.k));
            jybVar.a.a = hw1Var.Ha;
            jybVar.r1 = new kyb(hw1Var, o);
            hw1Var.presentFragment(jybVar);
        }
    }

    @Override // jm1
    public final void p(mm1 mm1Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        gt1 gt1Var = this.a.R.ab;
        FrameLayout frameLayout = gt1Var.H;
        HashMap hashMap = gt1Var.f;
        Random random = gt1Var.h;
        ArrayList arrayList = gt1Var.G;
        if (arrayList.size() > 12 || !mm1Var.getPhotoImage().E()) {
            return;
        }
        float f = mm1Var.getPhotoImage().O0;
        float f2 = mm1Var.getPhotoImage().N0;
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (((dy3) arrayList.get(i3)).p == mm1Var.getMessageObject().f1()) {
                i++;
                if (((dy3) arrayList.get(i3)).r.y() == null || ((dy3) arrayList.get(i3)).r.y().u()) {
                    return;
                }
            }
            if (((dy3) arrayList.get(i3)).q != null && document != null && ((dy3) arrayList.get(i3)).q.id == document.id) {
                i2++;
            }
        }
        if (i < 4) {
            dy3 dy3Var = new dy3();
            dy3Var.h = true;
            if (!dy3Var.i) {
                dy3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                dy3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
            }
            dy3Var.p = mm1Var.getMessageObject().f1();
            dy3Var.m = true;
            ImageReceiver imageReceiver = dy3Var.r;
            imageReceiver.u0 = true;
            int f3 = ey3.f();
            if (i2 > 0) {
                Integer num = (Integer) hashMap.get(Long.valueOf(document.id));
                int intValue = num == null ? 0 : num.intValue();
                hashMap.put(Long.valueOf(document.id), Integer.valueOf((intValue + 1) % 4));
                StringBuilder sb = new StringBuilder();
                sb.append(intValue);
                sb.append("_");
                imageReceiver.w1 = gp9.l(sb, dy3Var.p, "_");
            }
            dy3Var.q = document;
            dy3Var.r.d0(vs5.d(videoSize, document), ah4.m(f3, f3, "_"), null, "tgs", gt1Var.c, 1);
            imageReceiver.m0(ConnectionsManager.DEFAULT_DATACENTER_ID);
            imageReceiver.M(0);
            if (imageReceiver.y() != null) {
                if (dy3Var.h) {
                    imageReceiver.y().J(0, false, true);
                }
                imageReceiver.y().start();
            }
            arrayList.add(dy3Var);
            if (gt1Var.n) {
                imageReceiver.I();
                imageReceiver.p0(frameLayout);
            }
            frameLayout.invalidate();
        }
    }

    @Override // jm1
    public final e v() {
        return this.a.R;
    }

    @Override // jm1
    public final void x(mm1 mm1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.p6(mm1Var, reactionCount, z, f, f2);
    }

    @Override // jm1
    public final void w(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
