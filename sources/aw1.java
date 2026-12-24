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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class aw1 implements co1 {
    public final /* synthetic */ gw1 a;

    public aw1(gw1 gw1Var) {
        this.a = gw1Var;
    }

    @Override // co1
    public final void B0(fo1 fo1Var) {
        yx1 yx1Var = this.a.U;
        fi7 messageObject = fo1Var.getMessageObject();
        if (messageObject == null || yx1Var.k2 == null) {
            return;
        }
        if (hh2.p0(yx1Var.e)) {
            yx1Var.k2.k(fi7.y1(messageObject.k), true);
        } else {
            yx1Var.k2.k(messageObject.f2(), true);
        }
    }

    @Override // co1
    public final void D0(zd2 zd2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
        vu1 vu1Var = this.a.U.fb;
        FrameLayout frameLayout = vu1Var.K;
        HashMap hashMap = vu1Var.f;
        Random random = vu1Var.h;
        ArrayList arrayList = vu1Var.J;
        if (arrayList.size() > 12 || !zd2Var.getPhotoImage().D()) {
            return;
        }
        float f = zd2Var.getPhotoImage().R0;
        float f2 = zd2Var.getPhotoImage().Q0;
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (((x24) arrayList.get(i3)).p == zd2Var.getMessageObject().i1()) {
                i++;
                if (((x24) arrayList.get(i3)).r.x() == null || ((x24) arrayList.get(i3)).r.x().u()) {
                    return;
                }
            }
            if (((x24) arrayList.get(i3)).q != null && document != null && ((x24) arrayList.get(i3)).q.id == document.id) {
                i2++;
            }
        }
        if (i < 4) {
            x24 x24Var = new x24();
            x24Var.h = true;
            if (!x24Var.i) {
                x24Var.f = ((random.nextInt() % 101) / 100.0f) * (f2 / 4.0f);
                x24Var.g = ((random.nextInt() % 101) / 100.0f) * (f / 4.0f);
            }
            x24Var.p = zd2Var.getMessageObject().i1();
            x24Var.m = true;
            ImageReceiver imageReceiver = x24Var.r;
            imageReceiver.x0 = true;
            int f3 = y24.f();
            if (i2 > 0) {
                Integer num = (Integer) hashMap.get(Long.valueOf(document.id));
                int intValue = num == null ? 0 : num.intValue();
                hashMap.put(Long.valueOf(document.id), Integer.valueOf((intValue + 1) % 4));
                StringBuilder sb = new StringBuilder();
                sb.append(intValue);
                sb.append("_");
                imageReceiver.y1 = xyb.i(sb, x24Var.p, "_");
            }
            x24Var.q = document;
            x24Var.r.c0(xz5.d(videoSize, document), rl4.o(f3, f3, "_"), null, "tgs", vu1Var.c, 1);
            imageReceiver.l0(ConnectionsManager.DEFAULT_DATACENTER_ID);
            imageReceiver.L(0);
            if (imageReceiver.x() != null) {
                if (x24Var.h) {
                    imageReceiver.x().J(0, false, true);
                }
                imageReceiver.x().start();
            }
            arrayList.add(x24Var);
            if (vu1Var.n) {
                imageReceiver.H();
                imageReceiver.o0(frameLayout);
            }
            frameLayout.invalidate();
        }
    }

    @Override // co1
    public final void K(fo1 fo1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.U.u6(fo1Var, reactionCount, z, f, f2);
    }

    @Override // co1
    public final void L(fo1 fo1Var, int i) {
        us7 us7Var = new us7((Object) this, (Object) fo1Var, i, (byte) 13);
        yx1 yx1Var = this.a.U;
        if (!yx1Var.H0.R) {
            us7Var.run();
        } else {
            yx1Var.Tb(false, true, true);
            cn.h3(us7Var, 80L);
        }
    }

    @Override // co1
    public final void N0(fo1 fo1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
        int i;
        yx1 yx1Var = this.a.U;
        if (str != null) {
            b(fo1Var);
            l31 l31Var = yx1Var.Jc;
            a39 a39Var = a39.M2;
            v55.V0(LaunchActivity.R(), str, l31Var);
            return;
        }
        i = ((e) yx1Var).currentAccount;
        n29 n29Var = new n29(yx1Var, i, yx1Var.j(), new v75(tL_premiumGiftOption), null, yx1Var.Ma);
        n29Var.D2 = false;
        n29Var.W1 = fo1Var.getMessageObject().Z3();
        yx1Var.showDialog(n29Var);
    }

    @Override // co1
    public final boolean Y0(fo1 fo1Var, float f, float f2) {
        boolean z;
        yx1 yx1Var = this.a.U;
        z = ((e) yx1Var).inPreviewMode;
        if (z) {
            return false;
        }
        return yx1Var.e6(fo1Var, false, false, f, f2, true, true, false);
    }

    @Override // co1
    public final long a() {
        return 0L;
    }

    public final void b(fo1 fo1Var) {
        yx1 yx1Var = this.a.U;
        l31 l31Var = yx1Var.Jc;
        if (l31Var != null) {
            l31Var.a(true);
        }
        yx1Var.Jc = fo1Var.getMessageObject() == null ? null : new xv1(this, fo1Var);
    }

    @Override // co1
    public final long c() {
        return this.a.U.c();
    }

    @Override // co1
    public final boolean f() {
        return false;
    }

    @Override // co1
    public final void l(fo1 fo1Var) {
        yt1 yt1Var;
        yx1 yx1Var = this.a.U;
        fi7 messageObject = fo1Var.getMessageObject();
        if (messageObject == null) {
            return;
        }
        messageObject.M1 = true;
        vt1 vt1Var = yx1Var.E0;
        if (vt1Var != null && (yt1Var = yx1Var.G0) != null && yt1Var.y < 0) {
            int childCount = vt1Var.getChildCount() - 1;
            while (true) {
                if (childCount < 0) {
                    break;
                }
                View childAt = yx1Var.E0.getChildAt(childCount);
                yx1Var.E0.getClass();
                if (RecyclerView.U(childAt) >= 0 && rke.d(childAt)) {
                    yx1Var.o7(childAt);
                    break;
                }
                childCount--;
            }
        }
        yx1Var.nd(messageObject, false);
    }

    @Override // co1
    public final void n(fo1 fo1Var, String str) {
        b(fo1Var);
        yx1 yx1Var = this.a.U;
        v55.V0(yx1Var, str, yx1Var.Jc);
    }

    @Override // co1
    public final void p(fo1 fo1Var, int i, int i2) {
        at1 at1Var = new at1((Object) this, (Object) fo1Var, i, i2, (byte) 1);
        yx1 yx1Var = this.a.U;
        if (!yx1Var.H0.R) {
            at1Var.run();
        } else {
            yx1Var.Tb(false, true, true);
            cn.h3(at1Var, 80L);
        }
    }

    @Override // co1
    public final void q0(long j) {
        yx1 yx1Var = this.a.U;
        int i = yx1.Xd;
        yx1Var.La(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co1
    public final void r(fo1 fo1Var) {
        TLRPC.VideoSize videoSize;
        TLRPC.VideoSize videoSize2;
        File L;
        int i;
        TLRPC.WallPaper wallPaper;
        String str;
        fi7 messageObject = fo1Var.getMessageObject();
        PhotoViewer r0 = PhotoViewer.r0();
        yx1 yx1Var = this.a.U;
        r0.U1(null, yx1Var, yx1Var.Ma);
        TLRPC.PhotoSize y = ok4.y(messageObject.p0, 640, false, null, false);
        if (fo1Var.getMessageObject().D == 24) {
            lwb orCreateStoryViewer = yx1Var.getOrCreateStoryViewer();
            vt1 vt1Var = yx1Var.E0;
            orCreateStoryViewer.getClass();
            fi7 messageObject2 = fo1Var.getMessageObject();
            if (yx1Var.getParentActivity() == null || messageObject2.D != 24) {
                return;
            }
            TLRPC.MessageMedia messageMedia = messageObject2.k.media;
            TL_stories.StoryItem storyItem = messageMedia.storyItem;
            storyItem.dialogId = km3.n(messageMedia.peer);
            storyItem.messageId = messageObject2.i1();
            orCreateStoryViewer.J(yx1Var.getParentActivity(), messageObject2.k.media.storyItem, cqb.a(vt1Var));
            return;
        }
        if (fo1Var.getMessageObject().D != 22) {
            ArrayList<TLRPC.VideoSize> arrayList = messageObject.k.action.photo.video_sizes;
            if (arrayList == null || arrayList.isEmpty()) {
                videoSize = null;
                videoSize2 = null;
            } else {
                videoSize = ok4.z(1000, messageObject.k.action.photo.video_sizes);
                ArrayList<TLRPC.VideoSize> arrayList2 = messageObject.k.action.photo.video_sizes;
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if ((arrayList2.get(i2) instanceof TLRPC.TL_videoSizeEmojiMarkup) || (arrayList2.get(i2) instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                        videoSize2 = arrayList2.get(i2);
                        break;
                    }
                }
                videoSize2 = null;
            }
            if (fo1Var.getMessageObject().D != 21 || messageObject.a4()) {
                if (videoSize != null) {
                    PhotoViewer.r0().l1(videoSize.location, xz5.j(videoSize, messageObject.k.action.photo), yx1Var.ob);
                    if (fo1Var.getMessageObject().D == 21) {
                        PhotoViewer.r0().Y1(xo6.M0(2131743818, null));
                        return;
                    }
                    return;
                }
                if (y == null) {
                    PhotoViewer.r0().m1(messageObject, null, 0L, 0L, 0L, yx1Var.ob);
                    return;
                }
                PhotoViewer.r0().l1(y.location, xz5.i(y, messageObject.k.action.photo), yx1Var.ob);
                if (fo1Var.getMessageObject().D == 21) {
                    PhotoViewer.r0().Y1(xo6.M0(2131743821, null));
                    return;
                }
                return;
            }
            if (messageObject.q) {
                return;
            }
            if (videoSize2 != null) {
                m06 m06Var = new m06(0, true, true);
                m06Var.a = yx1Var;
                m06Var.d();
                m06Var.c.s1.Q0(null, videoSize2, 0L);
                m06Var.b = new vq1((Object) yx1Var, (Object) new TLRPC.FileLocation[1], (Object) new TLRPC.FileLocation[1], yx1Var.getUserConfig().e(), (byte) 6);
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            xz5.j(videoSize, messageObject.k.action.photo);
            ok4 fileLoader = yx1Var.getFileLoader();
            if (videoSize == null) {
                TLRPC.Photo photo = messageObject.k.action.photo;
                fileLoader.getClass();
                L = ok4.L(photo);
            } else {
                fileLoader.getClass();
                L = ok4.L(videoSize);
            }
            File file = new File(ok4.B(4), L.getName());
            if (!L.exists()) {
                if (!file.exists()) {
                    return;
                } else {
                    L = file;
                }
            }
            a27 a27Var = new a27(0, L.getAbsolutePath(), 0, false, 0, 0);
            a27Var.a = yx1Var.e0.getFieldText();
            a27Var.b = videoSize != null;
            arrayList3.add(a27Var);
            PhotoViewer.r0().p1(arrayList3, 0, 1, false, new zv1(this, messageObject, a27Var), null);
            if (a27Var.b) {
                PhotoViewer.r0().Y1(xo6.M0(2131743818, null));
            } else {
                PhotoViewer.r0().Y1(xo6.M0(2131743821, null));
            }
            k06 k06Var = new k06(1, yx1Var.getUserConfig().f());
            k06Var.e = videoSize != null;
            k06Var.b = yx1Var.getMessagesController().a2(Long.valueOf(yx1Var.p6));
            PhotoViewer.r0().H1(k06Var);
            return;
        }
        i = ((e) yx1Var).currentAccount;
        pq7 v1 = pq7.v1(i);
        if (fo1Var.g0() && messageObject.i1() < 0 && (str = v1.O2) != null && TextUtils.equals(messageObject.k.action.wallpaper.uploadingImage, str)) {
            g8c g8cVar = v1.P2;
            if (g8cVar != null) {
                if (g8cVar.s != null) {
                    for (int i3 = 0; i3 < v1.P2.s.size(); i3++) {
                        ConnectionsManager.getInstance(v1.currentAccount).cancelRequest(((Integer) v1.P2.s.get(i3)).intValue(), true);
                    }
                }
                ok4.I(v1.currentAccount).b(v1.O2, false);
                long j = v1.P2.n;
                if (j != 0) {
                    if (j >= 0) {
                        TLRPC.UserFull b2 = v1.b2(j);
                        if (b2 != null) {
                            b2.wallpaper = v1.P2.t;
                            j38.f(v1.currentAccount).k(70, Long.valueOf(v1.P2.n), b2);
                        }
                    } else {
                        TLRPC.ChatFull O0 = v1.O0(-j);
                        if (O0 != null) {
                            O0.wallpaper = v1.P2.t;
                            j38 f = j38.f(v1.currentAccount);
                            Boolean bool = Boolean.FALSE;
                            f.k(33, O0, 0, bool, bool);
                        }
                    }
                }
                v1.P2 = null;
                v1.O2 = null;
            }
            yx1Var.ib(messageObject);
            return;
        }
        if (!fo1Var.R()) {
            yx1Var.kc();
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
            TLRPC.WallPaper wallPaper2 = ((TLRPC.TL_messageActionSetChatWallPaper) messageAction).wallpaper;
            if (wallPaper2.pattern || wallPaper2.document == null) {
                String str2 = wallPaper2.slug;
                TLRPC.WallPaperSettings wallPaperSettings = wallPaper2.settings;
                zjd zjdVar = new zjd(str2, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, cn.u1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, wallPaper2.settings.motion);
                wallPaper = zjdVar;
                if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                    zjdVar.g = (TLRPC.TL_wallPaper) wallPaper2;
                    wallPaper = zjdVar;
                }
            } else {
                wallPaper = wallPaper2;
            }
            boolean o = l8c.I.o();
            rac racVar = new rac(wallPaper, yx1Var, o);
            TLRPC.WallPaperSettings wallPaperSettings2 = wallPaper2.settings;
            if (wallPaperSettings2 != null) {
                boolean z = wallPaperSettings2.blur;
                boolean z2 = wallPaperSettings2.motion;
                racVar.K1 = z;
                racVar.J1 = z2;
                racVar.s1 = wallPaperSettings2.intensity / 100.0f;
            }
            racVar.v0 = messageObject;
            racVar.p1(fi7.E0(messageObject.k));
            racVar.a.a = yx1Var.Ma;
            racVar.u1 = new sac(yx1Var, o);
            yx1Var.presentFragment(racVar);
        }
    }

    @Override // co1
    public final void u0(fo1 fo1Var) {
        yx1 yx1Var = this.a.U;
        fi7 messageObject = fo1Var.getMessageObject();
        if (messageObject != null && messageObject.D == 22 && !fo1Var.getMessageObject().a4() && fo1Var.getMessageObject().k5() && fo1Var.getMessageObject().e3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx1Var.getResourceProvider(), yx1Var.getParentActivity());
            String M0 = xo6.M0(2131745845, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131745846, null);
            alertDialog$Builder.j(xo6.M0(2131745882, null), new af1((Object) this, (byte) 13));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            yx1Var.showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.k7, yx1Var.getResourceProvider());
            }
        }
    }

    @Override // co1
    public final e x() {
        return this.a.U;
    }

    @Override // co1
    public final void z0(fo1 fo1Var) {
        yx1 yx1Var = this.a.U;
        if (yx1Var.E0 == null || yx1Var.H0 == null) {
            return;
        }
        ViewParent parent = fo1Var.getParent();
        vt1 vt1Var = yx1Var.E0;
        if (parent == vt1Var) {
            vt1Var.getClass();
            int U = RecyclerView.U(fo1Var);
            if (U != -1) {
                yx1Var.H0.g(U);
            }
        }
    }

    @Override // co1
    public final void C(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
    }
}
