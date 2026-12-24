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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class du1 implements fm1 {
    public final /* synthetic */ iu1 a;

    public du1(iu1 iu1Var) {
        this.a = iu1Var;
    }

    @Override // fm1
    public final void A(im1 im1Var) {
        zv1 zv1Var = this.a.R;
        fc7 messageObject = im1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !im1Var.getMessageObject().Y3() && im1Var.getMessageObject().i5() && im1Var.getMessageObject().c3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var.getResourceProvider(), zv1Var.getParentActivity());
            String M0 = wi6.M0(2131745876, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131745877, null);
            alertDialog$Builder.j(wi6.M0(2131745913, null), new bf1((Object) this, (byte) 11));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            zv1Var.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, zv1Var.getResourceProvider());
            }
        }
    }

    @Override // fm1
    public final void I(im1 im1Var) {
        zv1 zv1Var = this.a.R;
        if (zv1Var.B0 == null || zv1Var.E0 == null) {
            return;
        }
        ViewParent parent = im1Var.getParent();
        yr1 yr1Var = zv1Var.B0;
        if (parent == yr1Var) {
            yr1Var.getClass();
            int U = RecyclerView.U(im1Var);
            if (U != -1) {
                zv1Var.E0.g(U);
            }
        }
    }

    @Override // fm1
    public final void J(im1 im1Var) {
        zv1 zv1Var = this.a.R;
        fc7 messageObject = im1Var.getMessageObject();
        if (messageObject == null || zv1Var.h2 == null) {
            return;
        }
        if (bf2.p0(zv1Var.e)) {
            zv1Var.h2.k(fc7.y1(messageObject.k), true);
        } else {
            zv1Var.h2.k(messageObject.c2(), true);
        }
    }

    @Override // fm1
    public final void M(ub2 ub2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        zs1 zs1Var = this.a.R.bb;
        FrameLayout frameLayout = zs1Var.H;
        HashMap hashMap = zs1Var.f;
        Random random = zs1Var.h;
        ArrayList arrayList = zs1Var.G;
        if (arrayList.size() > 12 || !ub2Var.getPhotoImage().D()) {
            return;
        }
        float f = ub2Var.getPhotoImage().O0;
        float f2 = ub2Var.getPhotoImage().N0;
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (((vy3) arrayList.get(i3)).p == ub2Var.getMessageObject().i1()) {
                i++;
                if (((vy3) arrayList.get(i3)).r.x() == null || ((vy3) arrayList.get(i3)).r.x().u()) {
                    return;
                }
            }
            if (((vy3) arrayList.get(i3)).q != null && document != null && ((vy3) arrayList.get(i3)).q.id == document.id) {
                i2++;
            }
        }
        if (i < 4) {
            vy3 vy3Var = new vy3();
            vy3Var.h = true;
            if (!vy3Var.i) {
                vy3Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                vy3Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
            }
            vy3Var.p = ub2Var.getMessageObject().i1();
            vy3Var.m = true;
            ImageReceiver imageReceiver = vy3Var.r;
            imageReceiver.u0 = true;
            int f3 = wy3.f();
            if (i2 > 0) {
                Integer num = (Integer) hashMap.get(Long.valueOf(document.id));
                int intValue = num == null ? 0 : num.intValue();
                hashMap.put(Long.valueOf(document.id), Integer.valueOf((intValue + 1) % 4));
                StringBuilder sb = new StringBuilder();
                sb.append(intValue);
                sb.append("_");
                imageReceiver.v1 = nu9.l(sb, vy3Var.p, "_");
            }
            vy3Var.q = document;
            vy3Var.r.b0(gu5.d(videoSize, document), ho4.m(f3, f3, "_"), null, "tgs", zs1Var.c, 1);
            imageReceiver.k0(ConnectionsManager.DEFAULT_DATACENTER_ID);
            imageReceiver.L(0);
            if (imageReceiver.x() != null) {
                if (vy3Var.h) {
                    imageReceiver.x().J(0, false, true);
                }
                imageReceiver.x().start();
            }
            arrayList.add(vy3Var);
            if (zs1Var.n) {
                imageReceiver.H();
                imageReceiver.n0(frameLayout);
            }
            frameLayout.invalidate();
        }
    }

    @Override // fm1
    public final void Q(im1 im1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        zv1 zv1Var = this.a.R;
        if (str != null) {
            b(im1Var);
            r11 r11Var = zv1Var.Ec;
            mw8 mw8Var = mw8.J2;
            u05.V0(LaunchActivity.R(), str, r11Var);
            return;
        }
        i = ((e) zv1Var).currentAccount;
        yv8 yv8Var = new yv8(zv1Var, i, zv1Var.i(), new t25(tL_premiumGiftOption), null, zv1Var.Ia);
        yv8Var.A2 = false;
        yv8Var.T1 = im1Var.getMessageObject().X3();
        zv1Var.showDialog(yv8Var);
    }

    @Override // fm1
    public final boolean R(im1 im1Var, float f, float f2) {
        boolean z;
        zv1 zv1Var = this.a.R;
        z = ((e) zv1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return zv1Var.X5(im1Var, false, false, f, f2, true, true, false);
    }

    @Override // fm1
    public final long a() {
        return 0L;
    }

    public final void b(im1 im1Var) {
        zv1 zv1Var = this.a.R;
        r11 r11Var = zv1Var.Ec;
        if (r11Var != null) {
            r11Var.a(true);
        }
        zv1Var.Ec = im1Var.getMessageObject() == null ? null : new au1(this, im1Var);
    }

    @Override // fm1
    public final long c() {
        return this.a.R.c();
    }

    @Override // fm1
    public final boolean i() {
        return false;
    }

    @Override // fm1
    public final void j(im1 im1Var) {
        bs1 bs1Var;
        zv1 zv1Var = this.a.R;
        fc7 messageObject = im1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        yr1 yr1Var = zv1Var.B0;
        if (yr1Var != null && (bs1Var = zv1Var.D0) != null && bs1Var.y < 0) {
            int childCount = yr1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = zv1Var.B0.getChildAt(childCount);
                zv1Var.B0.getClass();
                if (RecyclerView.U(childAt) >= 0 && hae.d(childAt)) {
                    zv1Var.g7(childAt);
                    break;
                }
                childCount--;
            }
        }
        zv1Var.ed(messageObject, false);
    }

    @Override // fm1
    public final void l(im1 im1Var, String str) {
        b(im1Var);
        zv1 zv1Var = this.a.R;
        u05.V0(zv1Var, str, zv1Var.Ec);
    }

    @Override // fm1
    public final void m(im1 im1Var, int i, int i2) {
        cr1 cr1Var = new cr1((Object) this, (Object) im1Var, i, i2, (byte) 1);
        zv1 zv1Var = this.a.R;
        if (!zv1Var.E0.O) {
            cr1Var.run();
        } else {
            zv1Var.Lb(false, true, true);
            bm.h3(cr1Var, 80L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fm1
    public final void n(im1 im1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File L;
        int i;
        TLRPC.WallPaper wallPaper;
        String str;
        fc7 messageObject = im1Var.getMessageObject();
        PhotoViewer s0 = PhotoViewer.s0();
        zv1 zv1Var = this.a.R;
        s0.U1(null, zv1Var, zv1Var.Ia);
        TLRPC.PhotoSize y = uf4.y(messageObject.p0, 640, false, null, false);
        if (im1Var.getMessageObject().D == 24) {
            qob orCreateStoryViewer = zv1Var.getOrCreateStoryViewer();
            yr1 yr1Var = zv1Var.B0;
            orCreateStoryViewer.getClass();
            fc7 messageObject2 = im1Var.getMessageObject();
            if (zv1Var.getParentActivity() == null || messageObject2.D != 24) {
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject2.k.media;
            TL_stories.StoryItem storyItem = messageMedia.storyItem;
            storyItem.dialogId = qi3.n(messageMedia.peer);
            storyItem.messageId = messageObject2.i1();
            orCreateStoryViewer.J(zv1Var.getParentActivity(), messageObject2.k.media.storyItem, gib.a(yr1Var));
            return;
        }
        if (im1Var.getMessageObject().D != 22) {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList == null || arrayList.isEmpty()) {
                videoSize = null;
                videoSize2 = null;
            } else {
                videoSize = uf4.z(1000, messageObject.k.action.photo.video_sizes);
                ArrayList<TLRPC.VideoSize> arrayList2 = messageObject.k.action.photo.video_sizes;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if ((arrayList2.get(i2) instanceof TLRPC.TL_videoSizeEmojiMarkup) || (arrayList2.get(i2) instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                        videoSize2 = arrayList2.get(i2);
                        break;
                    }
                }
                videoSize2 = null;
            }
            if (im1Var.getMessageObject().D != 21 || messageObject.Y3()) {
                if (videoSize != null) {
                    PhotoViewer.s0().l1(videoSize.location, gu5.j(videoSize, messageObject.k.action.photo), zv1Var.kb);
                    if (im1Var.getMessageObject().D == 21) {
                        PhotoViewer.s0().Y1(wi6.M0(2131743849, null));
                        return;
                    }
                    return;
                }
                if (y == null) {
                    PhotoViewer.s0().m1(messageObject, null, 0L, 0L, 0L, zv1Var.kb);
                    return;
                }
                PhotoViewer.s0().l1(y.location, gu5.i(y, messageObject.k.action.photo), zv1Var.kb);
                if (im1Var.getMessageObject().D == 21) {
                    PhotoViewer.s0().Y1(wi6.M0(2131743852, null));
                    return;
                }
                return;
            }
            if (messageObject.q) {
                return;
            }
            if (videoSize2 != null) {
                vu5 vu5Var = new vu5(0, true, true);
                vu5Var.a = zv1Var;
                vu5Var.d();
                vu5Var.c.p1.Q0(null, videoSize2, 0L);
                vu5Var.b = new cp1((Object) zv1Var, (Object) new TLRPC.FileLocation[1], (Object) new TLRPC.FileLocation[1], zv1Var.getUserConfig().e(), (byte) 6);
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            gu5.j(videoSize, messageObject.k.action.photo);
            uf4 fileLoader = zv1Var.getFileLoader();
            if (videoSize == null) {
                TLRPC.Photo photo = messageObject.k.action.photo;
                fileLoader.getClass();
                L = uf4.L(photo);
            } else {
                fileLoader.getClass();
                L = uf4.L(videoSize);
            }
            File file = new File(uf4.B(4), L.getName());
            if (!L.exists()) {
                if (!file.exists()) {
                    return;
                } else {
                    L = file;
                }
            }
            xv6 xv6Var = new xv6(0, L.getAbsolutePath(), 0, false, 0, 0);
            xv6Var.a = zv1Var.b0.getFieldText();
            xv6Var.b = videoSize != null;
            arrayList3.add(xv6Var);
            PhotoViewer.s0().p1(arrayList3, 0, 1, false, new cu1(this, messageObject, xv6Var), null);
            if (xv6Var.b) {
                PhotoViewer.s0().Y1(wi6.M0(2131743849, null));
            } else {
                PhotoViewer.s0().Y1(wi6.M0(2131743852, null));
            }
            tu5 tu5Var = new tu5(1, zv1Var.getUserConfig().f());
            tu5Var.e = videoSize != null;
            tu5Var.b = zv1Var.getMessagesController().Z1(Long.valueOf(zv1Var.m6));
            PhotoViewer.s0().H1(tu5Var);
            return;
        }
        i = ((e) zv1Var).currentAccount;
        pk7 u1 = pk7.u1(i);
        if (im1Var.h0() && messageObject.i1() < 0 && (str = u1.L2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
            j0c j0cVar = u1.M2;
            if (j0cVar != null) {
                if (j0cVar.s != null) {
                    for (int i3 = 0; i3 < u1.M2.s.size(); i3++) {
                        ConnectionsManager.getInstance(u1.currentAccount).cancelRequest(((Integer) u1.M2.s.get(i3)).intValue(), true);
                    }
                }
                uf4.I(u1.currentAccount).b(u1.L2, false);
                long j = u1.M2.n;
                if (j != 0) {
                    if (j >= 0) {
                        TLRPC.UserFull a2 = u1.a2(j);
                        if (a2 != null) {
                            a2.wallpaper = u1.M2.t;
                            xw7.f(u1.currentAccount).k(70, Long.valueOf(u1.M2.n), a2);
                        }
                    } else {
                        TLRPC.ChatFull N0 = u1.N0(-j);
                        if (N0 != null) {
                            N0.wallpaper = u1.M2.t;
                            xw7 f = xw7.f(u1.currentAccount);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, N0, 0, bool, bool);
                        }
                    }
                }
                u1.M2 = null;
                u1.L2 = null;
            }
            zv1Var.ab(messageObject);
            return;
        }
        if (!im1Var.U()) {
            zv1Var.bc();
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
            TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
            if (wallPaper2.pattern || wallPaper2.document == null) {
                String str2 = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper2.settings;
                kad kadVar = new kad(str2, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, bm.u1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, wallPaper2.settings.motion);
                wallPaper = kadVar;
                if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                    kadVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                    wallPaper = kadVar;
                }
            } else {
                wallPaper = wallPaper2;
            }
            boolean o = p0c.I.o();
            u2c u2cVar = new u2c(wallPaper, zv1Var, o);
            TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
            if (wallPaperSettings2 != null) {
                boolean z = wallPaperSettings2.blur;
                boolean z2 = wallPaperSettings2.motion;
                u2cVar.H1 = z;
                u2cVar.G1 = z2;
                u2cVar.p1 = wallPaperSettings2.intensity / 100.0f;
            }
            u2cVar.s0 = messageObject;
            u2cVar.i1(fc7.E0(messageObject.k));
            u2cVar.a.a = zv1Var.Ia;
            u2cVar.r1 = new v2c(zv1Var, o);
            zv1Var.presentFragment(u2cVar);
        }
    }

    @Override // fm1
    public final e q() {
        return this.a.R;
    }

    @Override // fm1
    public final void u(im1 im1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.R.n6(im1Var, reactionCount, z, f, f2);
    }

    @Override // fm1
    public final void v(im1 im1Var, int i) {
        um7 um7Var = new um7((Object) this, (Object) im1Var, i, (byte) 13);
        zv1 zv1Var = this.a.R;
        if (!zv1Var.E0.O) {
            um7Var.run();
        } else {
            zv1Var.Lb(false, true, true);
            bm.h3(um7Var, 80L);
        }
    }

    @Override // fm1
    public final void y(long j) {
        zv1 zv1Var = this.a.R;
        int i = zv1.Sd;
        zv1Var.Da(j);
    }

    @Override // fm1
    public final void s(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
