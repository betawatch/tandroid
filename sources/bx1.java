// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.Base64;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bx1 implements pf2 {
    public final /* synthetic */ rx1 a;

    public bx1(rx1 rx1Var) {
        this.a = rx1Var;
    }

    @Override // pf2
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        oz5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        rx1 rx1Var = this.a;
        if (!isEmpty) {
            g31.u(rx1Var.getParentActivity(), "https://" + rx1Var.getMessagesController().S2 + "/nft/" + str);
            return;
        }
        i = ((e) rx1Var).currentAccount;
        j29 j29Var = new j29(rx1Var, i, user, null, null, rx1Var.Na);
        wf2Var.getLocationOnScreen(new int[2]);
        j29Var.p2 = wf2Var.getNameStatusX();
        j29Var.q2 = wf2Var.getNameStatusY();
        j29Var.t2 = wf2Var.getScaleX();
        j29Var.r2 = wf2Var.getLeft();
        j29Var.s2 = wf2Var.getTop();
        j29Var.u2 = wf2Var;
        int f = zfe.f(user);
        if (f < 7) {
            j29Var.o2 = Integer.valueOf(rx1Var.getThemedColor(ord.l8[f]));
        } else {
            i2 = ((e) rx1Var).currentAccount;
            bq7 bq7Var = kq7.w1(i2).K3;
            aq7 d = bq7Var != null ? bq7Var.d(f) : null;
            j29Var.o2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        nn nnVar = wf2Var.Pa;
        if (nnVar != null && (nnVar.f[0] instanceof pn)) {
            j29Var.t2 *= 0.95f;
            if (document != null) {
                vg0 vg0Var = new vg0(rx1Var.getParentActivity());
                j0c d2 = bw3.d(document.thumbs, ord.g6, 0.2f, false);
                TLRPC.PhotoSize y = hk4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = oz5.b(document);
                    if (d2 != null) {
                        d2.d = 512;
                        d2.e = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && vh7.U2(document, false)) {
                        d2.d = 512;
                        d2.e = 512;
                    }
                    b = oz5.b(document);
                    str2 = "160_160";
                }
                oz5 oz5Var = b;
                String str3 = str2;
                vg0Var.setLayerNum(7);
                vg0Var.setRoundRadius(an.M(4.0f));
                vg0Var.k(oz5Var, str3, oz5.c(y, document), "140_140", d2, document);
                if (vh7.N4(document)) {
                    Integer num = j29Var.o2;
                    vg0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : rx1Var.getThemedColor(ord.p6), PorterDuff.Mode.SRC_IN));
                    j29Var.w2 = vh7.m1(document);
                } else {
                    j29Var.w2 = vh7.m1(document);
                }
                j29Var.v2 = vg0Var;
                j29Var.y2 = true;
            }
        }
        rx1Var.showDialog(j29Var);
    }

    @Override // pf2
    public final void A1() {
        krd krdVar;
        rx1 rx1Var = this.a;
        if (rx1Var.q1 == null || rx1Var.getParentActivity() == null) {
            return;
        }
        Context context = rx1Var.q1.getContext();
        krdVar = ((e) rx1Var).resourceProvider;
        zp5.V0(context, rx1Var, krdVar, null);
    }

    @Override // pf2
    public final void B(wf2 wf2Var) {
        vh7 messageObject;
        if (wf2Var == null || (messageObject = wf2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int i1 = messageObject.i1();
        rx1 rx1Var = this.a;
        if (rx1Var.Gc == i1 && rx1Var.Hc == 7) {
            return;
        }
        TLRPC.InputPeer n1 = rx1Var.getMessagesController().n1(vh7.E0(messageObject.k));
        w7d w7dVar = new w7d();
        w7dVar.peer = n1;
        w7dVar.id = i1;
        f31 f31Var = rx1Var.Kc;
        if (f31Var != null) {
            f31Var.a(true);
            rx1Var.Kc = null;
        }
        int[] iArr = new int[1];
        xs1 xs1Var = new xs1(rx1Var, i1, wf2Var, (byte) 2);
        xs1Var.b = new xk1(rx1Var, iArr, (byte) 14);
        rx1Var.Kc = xs1Var;
        xs1Var.d();
        iArr[0] = rx1Var.getConnectionsManager().sendRequestTyped(w7dVar, new oc((byte) 0), new kp1(rx1Var, xs1Var, iArr, wf2Var, messageObject, (byte) 2));
    }

    @Override // pf2
    public final void B0(wf2 wf2Var, boolean z) {
        e(wf2Var, z, true, false);
    }

    @Override // pf2
    public final boolean B1(ao aoVar) {
        TLRPC.InputStickerSet m1;
        int i;
        rx1 rx1Var = this.a;
        if (!rx1Var.getMessagesController().T3() && aoVar != null && !aoVar.standard) {
            long documentId = aoVar.getDocumentId();
            TLRPC.Document document = aoVar.document;
            if (document == null) {
                i = ((e) rx1Var).currentAccount;
                document = pn.e(i, documentId);
            }
            if (document != null && (m1 = vh7.m1(document)) != null) {
                q57.e0(mfe.w0).o0(m1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(m1);
                i54 i54Var = new i54(rx1Var, rx1Var.getParentActivity(), rx1Var.Na, arrayList);
                a54 a54Var = i54Var.o1;
                a54Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(a54Var);
                a54Var.r = imageReceiver;
                if (a54Var.d) {
                    imageReceiver.H();
                }
                a54Var.s = true;
                a54Var.w.f(true, 1.0f);
                a54Var.r.Y(oz5.b(document), "140_140", oz5.c(hk4.y(document.thumbs, 90, false, null, false), document), "140_140", bw3.d(document.thumbs, ord.g6, 0.2f, true), 0L, null, null, 0);
                a54Var.r.l0(7);
                ImageReceiver imageReceiver2 = a54Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = a54Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.o0(a54Var);
                boolean g8 = rx1Var.g8();
                i54Var.j0 = g8;
                i54Var.h = g8;
                rx1Var.showDialog(i54Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // pf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(wf2 wf2Var) {
        vh7 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (vh7) arrayList.get(0);
                vh7 vh7Var = messageObject;
                messageReplies = vh7Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                rx1 rx1Var = this.a;
                rx1Var.Aa(rx1Var.e.id, vh7Var, vh7Var.i1(), j2, i2, 0, null);
            }
        }
        messageObject = wf2Var.getMessageObject();
        vh7 vh7Var2 = messageObject;
        messageReplies = vh7Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        rx1 rx1Var2 = this.a;
        rx1Var2.Aa(rx1Var2.e.id, vh7Var2, vh7Var2.i1(), j22, i22, 0, null);
    }

    @Override // pf2
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
        if (wf2Var == null || document == null) {
            return;
        }
        rx1 rx1Var = this.a;
        if (rx1Var.getParentLayout() == null || !Y1(wf2Var)) {
            return;
        }
        boolean V3 = vh7.V3(document);
        wf2Var.setScrimBlockBounds(rectF);
        y66 K = y66.K(rx1Var, wf2Var);
        K.b(R.drawable.msg_download, qo6.M0(V3 ? 2131745473 : 2131745493, null), new dr1(this, wf2Var, document, (byte) 3), false);
        K.p = new kw1(wf2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // pf2
    public final void F(wf2 wf2Var) {
        vh7 messageObject = wf2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.u6(true);
        rx1 rx1Var = this.a;
        rx1Var.getMessagesStorage().d2(vh7.E0(messageObject.k), messageObject.k);
        rx1Var.getMessagesController().o4.h(messageObject, true, false);
        e(wf2Var, true, false, true);
    }

    @Override // pf2
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
        yw5 yw5Var;
        int i;
        int i2;
        yw5 yw5Var2;
        rx1 rx1Var = this.a;
        if (rx1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        yw5Var = ((e) rx1Var).parentLayout;
        if (yw5Var != null) {
            yw5Var2 = ((e) rx1Var).parentLayout;
            if (((ActionBarLayout) yw5Var2).w()) {
                return;
            }
        }
        Bundle bundle = new Bundle();
        boolean z2 = tLObject instanceof TLRPC.Chat;
        if (z2) {
            bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
        } else if (!(tLObject instanceof TLRPC.User)) {
            return;
        } else {
            bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
        }
        if (!z || !z2) {
            if (yg2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) rx1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) rx1Var).currentAccount;
                qi4 qi4Var = new qi4(j, j2, 0, "open_channel", null, "channel_rec", null, ni4.g(i2), Utilities.b.nextLong());
                String i3 = ni4.i(i);
                if (i3 != null) {
                    ni4.e.postRunnable(new hi4(i3, qi4Var, (byte) 0));
                }
            }
            rx1Var.presentFragment(new rx1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, rx1Var.getResourceProvider(), rx1Var.getParentActivity());
        qsd.h(ord.A8, rx1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        c8 c8Var = new c8(rx1Var.getParentActivity(), false, false);
        c8Var.k(qo6.M0(2131747376, null), R.drawable.msg_channel, null);
        c8Var.setMinimumWidth(e38.p2);
        c8Var.setOnClickListener(new t91(this, (byte) 11));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(rx1Var.getParentActivity(), false, false);
        c8Var2.k(qo6.M0(2131746226, null), R.drawable.msg_addbot, null);
        c8Var2.setMinimumWidth(e38.p2);
        c8Var2.setOnClickListener(new b0(this, (TLRPC.Chat) tLObject, wf2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        rx1 rx1Var2 = new rx1(bundle);
        rx1Var2.sa = true;
        rx1Var.presentFragmentAsPreviewWithMenu(rx1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        rx1Var.w5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (dm3.n(r5) != r8.q6) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
    @Override // pf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(wf2 wf2Var, int i, float f, float f2, boolean z) {
        Integer num;
        String str;
        TLRPC.MessageReplyHeader messageReplyHeader;
        String str2;
        byte[] bArr;
        TLRPC.MessageReplyHeader messageReplyHeader2;
        byte[] bArr2;
        TLRPC.Message message;
        String str3;
        long j;
        boolean z2;
        TLRPC.Chat O0;
        TLRPC.Message message2;
        TLRPC.MessageReplyHeader messageReplyHeader3;
        TLRPC.MessageReplyHeader messageReplyHeader4;
        TLRPC.Chat O02;
        TLRPC.MessageReplyHeader messageReplyHeader5;
        vh7 vh7Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        rx1 rx1Var = this.a;
        if (!b && !z) {
            aVar = ((e) rx1Var).actionBar;
            if ((aVar.D() || rx1Var.m8()) && !rx1Var.D9.y(wf2Var.getMessageObject())) {
                rx1Var.cb(wf2Var, f, f2, !wf2Var.O2(f));
                return;
            }
            return;
        }
        if (zfe.B(rx1Var.f)) {
            Z0(wf2Var);
            return;
        }
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.q4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    sw2.v(null, 2131744056, x51.b0(rx1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = dm3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.i1();
                storyItem.messageType = 3;
                dqb.b(storyItem, rx1Var.f);
                rx1Var.getOrCreateStoryViewer().J(rx1Var.getParentActivity(), storyItem, vpb.a(rx1Var.E0));
                return;
            }
            TLRPC.Message message4 = messageObject.k;
            if (message4 == null || (messageReplyHeader7 = message4.reply_to) == null || (messageReplyHeader7.flags & 2048) == 0) {
                if (message4 != null && (messageReplyHeader2 = message4.reply_to) != null && (bArr2 = messageReplyHeader2.poll_option) != null) {
                    num = null;
                    str2 = null;
                    bArr = bArr2;
                } else if (message4 == null || (messageReplyHeader = message4.reply_to) == null || !messageReplyHeader.quote) {
                    num = null;
                    str = null;
                } else {
                    String str4 = messageReplyHeader.quote_text;
                    r9 = (messageReplyHeader.flags & 1024) != 0 ? messageReplyHeader.quote_offset : -1;
                    num = null;
                    str2 = str4;
                    bArr = 0;
                }
                long j2 = rx1Var.q6;
                message = messageObject.k;
                if (message == null && (messageReplyHeader6 = message.reply_to) != null) {
                    TLRPC.Peer peer = messageReplyHeader6.reply_to_peer_id;
                    if (peer == null) {
                        str3 = str2;
                        TLRPC.MessageFwdHeader messageFwdHeader = messageReplyHeader6.reply_from;
                        if (messageFwdHeader != null) {
                            TLRPC.Peer peer2 = messageFwdHeader.from_id;
                            if (peer2 != null) {
                                if (!(peer2 instanceof TLRPC.TL_peerUser)) {
                                    j2 = dm3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = dm3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = dm3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            O0 = j >= 0 ? rx1Var.getMessagesController().O0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == rx1Var.q6 || O0 == null || yg2.t0(O0) || (!O0.left && !O0.kicked)) {
                                    if (((j == rx1Var.q6 && (!yg2.c0(rx1Var.e) || !z3)) || j == Long.MAX_VALUE) && (rx1Var.k4 != 3 || ((vh7Var = messageObject.C) != null && vh7Var.W1() == rx1Var.c()))) {
                                        int i2 = rx1Var.k4;
                                        if (i2 == 2 || i2 == 1) {
                                            rx1Var.w9.n(i);
                                            rx1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            rx1Var.q8 = bArr;
                                        } else if (num != null) {
                                            rx1Var.p8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                rx1Var.m8 = true;
                                                rx1Var.o8 = messageReplyHeader5.quote_text;
                                                rx1Var.r8 = r9;
                                                rx1Var.l8 = true;
                                            }
                                        }
                                        tk7 tk7Var = new tk7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!rx1Var.H0.R) {
                                            tk7Var.run();
                                            return;
                                        }
                                        rx1Var.K3 = false;
                                        rx1Var.Xb(false, true, false);
                                        rx1Var.Gd(rx1Var.getMediaDataController().f0(), rx1Var.getMediaDataController().i1, rx1Var.getMediaDataController().l0());
                                        an.i3(tk7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.N1 != null) {
                                        f31 f31Var = rx1Var.Kc;
                                        if (f31Var != null) {
                                            f31Var.a(false);
                                            rx1Var.Kc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        final sv svVar = new sv(this, messageObject, wf2Var);
                                        rx1Var.Kc = svVar;
                                        int i1 = messageObject.i1();
                                        ArrayList arrayList = launchActivity.h0;
                                        if (j < 0 && (O02 = kq7.w1(launchActivity.S).O0(Long.valueOf(-j))) != null && yg2.c0(O02)) {
                                            svVar.d();
                                            final byte b2 = 0;
                                            launchActivity.m0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: nd6
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    sv svVar2 = svVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.I1;
                                                            svVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.I1;
                                                            svVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, i1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        svVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat O03 = kq7.w1(launchActivity.S).O0(Long.valueOf(j3));
                                            if (O03 != null && O03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.m0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: nd6
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        sv svVar2 = svVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.I1;
                                                                svVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.I1;
                                                                svVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, i1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) w50.g(1, arrayList) : null;
                                        if (eVar == null || kq7.w1(launchActivity.S).C(bundle, eVar, null, null)) {
                                            an.h3(new jd6(launchActivity, bundle, bArr3, i, num2, str5, i3, j, svVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.d6()) {
                                TLRPC.Message message6 = messageObject.k;
                                x51.b0(rx1Var).Q(R.raw.error, 36, qo6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? yg2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !yg2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                rx1Var.rd(messageObject, true);
                                return;
                            }
                        }
                        str3 = str2;
                    }
                    z2 = false;
                    if (j >= 0) {
                    }
                    if (j != Long.MAX_VALUE) {
                    }
                    message2 = messageObject.k;
                    if (message2 != null) {
                    }
                    TLRPC.Message message62 = messageObject.k;
                    x51.b0(rx1Var).Q(R.raw.error, 36, qo6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? yg2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !yg2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
                }
                str3 = str2;
                j = j2;
                z2 = false;
                if (j >= 0) {
                }
                if (j != Long.MAX_VALUE) {
                }
                message2 = messageObject.k;
                if (message2 != null) {
                }
                TLRPC.Message message622 = messageObject.k;
                x51.b0(rx1Var).Q(R.raw.error, 36, qo6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? yg2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !yg2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = rx1Var.q6;
            message = messageObject.k;
            if (message == null) {
            }
            str3 = str2;
            j = j22;
            z2 = false;
            if (j >= 0) {
            }
            if (j != Long.MAX_VALUE) {
            }
            message2 = messageObject.k;
            if (message2 != null) {
            }
            TLRPC.Message message6222 = messageObject.k;
            x51.b0(rx1Var).Q(R.raw.error, 36, qo6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? yg2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !yg2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [bx1] */
    @Override // pf2
    public final void H1(wf2 wf2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull P0;
        TLRPC.User currentUser = wf2Var.getCurrentUser();
        rx1 rx1Var = this.a;
        if (!an.G1(rx1Var.getParentActivity()) || (chat = rx1Var.e) == null || currentUser == null || yg2.V(chat)) {
            return;
        }
        kq7 messagesController = rx1Var.getMessagesController();
        long j = rx1Var.e.id;
        long j2 = currentUser.id;
        fv6 fv6Var = (fv6) messagesController.v1.f(j);
        if (fv6Var == null && (P0 = messagesController.P0(j)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) fv6Var.f(j2);
        d(wf2Var, chatParticipant);
    }

    @Override // pf2
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        rx1 rx1Var = this.a;
        if (rx1Var.l8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) erc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (rx1Var.getParentActivity() != null) {
            if (rx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                eu1 eu1Var = rx1Var.e0;
                vh7 messageObject = wf2Var.getMessageObject();
                vh7 messageObject2 = wf2Var.getMessageObject();
                ws1 ws1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                f31 f31Var = rx1Var.Kc;
                if (f31Var != null) {
                    f31Var.a(true);
                    rx1Var.Kc = null;
                }
                if (str == null || wf2Var.getMessageObject() == null) {
                    rx1Var.Kc = null;
                } else {
                    ws1Var = new ws1(rx1Var, wf2Var.getMessageObject().i1(), str, wf2Var, (byte) 1);
                    rx1Var.Kc = ws1Var;
                }
                eu1Var.w0(keyboardButtonProto, messageObject, messageObject2, ws1Var);
            }
        }
    }

    @Override // pf2
    public final boolean J() {
        SparseArray[] sparseArrayArr = this.a.t6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // pf2
    public final void J1(wf2 wf2Var) {
        vh7 messageObject = wf2Var.getMessageObject();
        rx1 rx1Var = this.a;
        rx1Var.A5 = messageObject;
        rx1Var.L7();
    }

    @Override // pf2
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
        r22 r22Var;
        rx1 rx1Var = this.a;
        if (!z && (r22Var = rx1Var.g4) != null) {
            r22Var.b(wf2Var.getMessageObject(), characterStyle instanceof sce ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof fx4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        rx1Var.t6(characterStyle, z, wf2Var.getMessageObject(), wf2Var);
    }

    @Override // pf2
    public final yu8 K1() {
        return this.a.fb;
    }

    @Override // pf2
    public final boolean L() {
        rx1 rx1Var = this.a;
        return zfe.B(rx1Var.f) || zfe.D(rx1Var.f);
    }

    @Override // pf2
    public final void L0(wf2 wf2Var) {
        int i;
        int i2;
        st1 st1Var;
        vh7 primaryMessageObject = wf2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.k3 = !primaryMessageObject.k3;
            primaryMessageObject.M1 = true;
            rx1 rx1Var = this.a;
            pt1 pt1Var = rx1Var.E0;
            if (pt1Var != null && (st1Var = rx1Var.G0) != null && st1Var.y < 0) {
                for (int childCount = pt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = rx1Var.E0.getChildAt(childCount);
                    rx1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && a4g.d(childAt)) {
                        i2 = rx1Var.r7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            rx1Var.sd(primaryMessageObject, false);
            ns5 ns5Var = rx1Var.T1;
            if (ns5Var != null) {
                ns5Var.f(true);
            }
            if (i < 0 || wf2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            rx1Var.G0.g1(i, i2);
        }
    }

    @Override // pf2
    public final void L1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ro2(str2, str, false), 0, spannableString.length(), 33);
        an.g(spannableString);
        x51.b0(this.a).i(qo6.M0(2131751945, null)).j();
    }

    @Override // pf2
    public final void M0(wf2 wf2Var, float f, float f2) {
        this.a.f6(wf2Var, true, false, f, f2, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // pf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M1(long j) {
        TLRPC.ChatFull P0;
        rx1 rx1Var = this.a;
        TLRPC.Chat chat = rx1Var.e;
        if (chat != null && !yg2.V(chat)) {
            kq7 messagesController = rx1Var.getMessagesController();
            long j2 = rx1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            fv6 fv6Var = (fv6) messagesController.v1.f(j2);
            if (fv6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
                for (int i = 0; i < P0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) fv6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // pf2
    public final int O() {
        return this.a.k4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x04f4, code lost:
    
        if (r0.paid_reactions_available == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x04fa, code lost:
    
        if (r11.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0534, code lost:
    
        if (r6.f != null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x053c, code lost:
    
        if (yg2.p0(r6.e) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0542, code lost:
    
        if (r11.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0824 A[LOOP:2: B:227:0x0822->B:228:0x0824, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0888  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x092d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04c5  */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v56 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, byte] */
    @Override // pf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        lxd lxdVar;
        q9c q9cVar2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        vh7 vh7Var;
        boolean z;
        String str;
        rx1 rx1Var;
        lxd lxdVar2;
        int i2;
        vh7 vh7Var2;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        lxd lxdVar3;
        boolean z4;
        boolean z5;
        y66 y66Var;
        co1 co1Var;
        boolean z6;
        go0 go0Var;
        ArrayList arrayList2;
        rx1 rx1Var2;
        ArrayList arrayList3;
        vh7 vh7Var3;
        byte b;
        nxd nxdVar;
        int size;
        int i3;
        ViewGroup viewGroup;
        nxd nxdVar2;
        boolean z7;
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        String str2;
        boolean z8;
        final byte b2;
        String str3;
        Calendar calendar;
        int i4;
        int i5;
        final rx1 rx1Var3 = this.a;
        if (rx1Var3.getParentActivity() != null && rx1Var3.getParentActivity() != null) {
            ns5 ns5Var = rx1Var3.Q1;
            if (ns5Var != null && ns5Var.c0) {
                ns5Var.f(true);
            }
            ov1 ov1Var = rx1Var3.U1;
            if (ov1Var != null && ov1Var.c0) {
                ov1Var.f(true);
            }
            vh7 primaryMessageObject = wf2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia q1 = vh7.q1(primaryMessageObject);
            if (primaryMessageObject != null && (q1 instanceof TLRPC.TL_messageMediaToDo)) {
                rx1Var3.A5 = primaryMessageObject;
                rx1Var3.B5 = null;
                final nxd nxdVar3 = new nxd(rx1Var3.getParentActivity(), rx1Var3.getResourceProvider());
                final int i6 = q9cVar.id;
                nxdVar3.O = wf2Var;
                nxdVar3.S = i6;
                vh7 messageObject = wf2Var.getMessageObject();
                nxdVar3.K = messageObject;
                nxdVar3.L = messageObject != null && messageObject.a4();
                wf2 wf2Var2 = nxdVar3.O;
                lxd lxdVar4 = nxdVar3.c;
                if (wf2Var2 != null) {
                    nxdVar3.P = rx1Var3.Y9 - an.M(4.0f);
                    nxdVar3.Q = wf2Var.h;
                    if (wf2Var.getParent() instanceof View) {
                        View view = (View) wf2Var.getParent();
                        nxdVar3.P = view.getY() + nxdVar3.P;
                        nxdVar3.Q = view.getY() + nxdVar3.Q;
                    }
                    int width = nxdVar3.O.getWidth();
                    int height = nxdVar3.O.getHeight();
                    nxdVar3.O.getHeight();
                    mxd mxdVar = new mxd(nxdVar3, nxdVar3.getContext(), mfe.w0, nxdVar3.O.getResourcesProvider(), i6, width, height);
                    nxdVar3.M = mxdVar;
                    nxdVar3.O.s0(mxdVar);
                    nxdVar3.M.t0(nxdVar3.O);
                    nxdVar3.M.setDelegate(new qs8((Object) nxdVar3, (byte) 22));
                    mxd mxdVar2 = nxdVar3.M;
                    vh7 vh7Var4 = nxdVar3.K;
                    qh7 currentMessagesGroup = nxdVar3.O.getCurrentMessagesGroup();
                    wf2 wf2Var3 = nxdVar3.O;
                    mxdVar2.N3(vh7Var4, currentMessagesGroup, wf2Var3.I, wf2Var3.H, wf2Var3.J, false);
                    lxdVar4.addView(nxdVar3.M, new FrameLayout.LayoutParams(nxdVar3.O.getWidth(), height, 51));
                    ez8 ez8Var = new ez8(nxdVar3.getContext(), mfe.w0, nxdVar3.O.getResourcesProvider(), width, height, (byte) 1);
                    nxdVar3.N = ez8Var;
                    nxdVar3.O.u0(ez8Var);
                    nxdVar3.O.s0(nxdVar3.N);
                    nxdVar3.N.t0(nxdVar3.O);
                    nxdVar3.N.setDelegate(new ihh((byte) 28));
                    ez8 ez8Var2 = nxdVar3.N;
                    vh7 vh7Var5 = nxdVar3.K;
                    qh7 currentMessagesGroup2 = nxdVar3.O.getCurrentMessagesGroup();
                    wf2 wf2Var4 = nxdVar3.O;
                    ez8Var2.N3(vh7Var5, currentMessagesGroup2, wf2Var4.I, wf2Var4.H, wf2Var4.J, false);
                    lxdVar4.addView(nxdVar3.N, new FrameLayout.LayoutParams(nxdVar3.O.getWidth(), height, 51));
                }
                zt1 zt1Var = nxdVar3.e;
                zt1Var.bringToFront();
                lxd lxdVar5 = nxdVar3.d;
                lxdVar5.bringToFront();
                nxdVar3.h.bringToFront();
                zt1Var.v(false);
                krd krdVar = nxdVar3.a;
                y66 I = y66.I(lxdVar4, krdVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) vh7.q1(nxdVar3.K);
                int i7 = 0;
                while (true) {
                    lxdVar = lxdVar4;
                    if (i7 >= tL_messageMediaToDo.todo.list.size()) {
                        q9cVar2 = null;
                        i = -1;
                        break;
                    }
                    if (tL_messageMediaToDo.todo.list.get(i7).id == i6) {
                        q9cVar2 = tL_messageMediaToDo.todo.list.get(i7);
                        i = i7;
                        break;
                    }
                    i7++;
                    lxdVar4 = lxdVar;
                }
                int i8 = 0;
                while (true) {
                    if (i8 >= tL_messageMediaToDo.completions.size()) {
                        todoCompletion = null;
                        break;
                    }
                    if (tL_messageMediaToDo.completions.get(i8).id == i6) {
                        todoCompletion = tL_messageMediaToDo.completions.get(i8);
                        break;
                    }
                    i8++;
                }
                if (!nxdVar3.K.q()) {
                    vh7Var = primaryMessageObject;
                    z = false;
                    str = null;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        i4 = calendar.get(6);
                        i5 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        vh7Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        vh7Var = primaryMessageObject;
                    }
                    try {
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i4 && i5 == i10) ? qo6.a0(null, null, 2131743528, qo6.D0().o0().format(new Date(j))) : (i9 + 1 == i4 && i5 == i10) ? qo6.a0(null, null, 2131743527, qo6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? qo6.a0(null, null, 2131743529, qo6.D0().p0().format(new Date(j)), qo6.D0().o0().format(new Date(j))) : qo6.a0(null, null, 2131743529, qo6.D0().B0().format(new Date(j)), qo6.D0().o0().format(new Date(j)));
                        b2 = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b2 = 1;
                        mk4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, qo6.M0(2131743499, null), new Runnable() { // from class: ixd
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                int i11 = i6;
                                rx1 rx1Var4 = rx1Var3;
                                nxd nxdVar4 = nxdVar3;
                                switch (b3) {
                                    case 0:
                                        sy8 sy8Var = new sy8(rx1Var4);
                                        sy8Var.A0(vh7.q1(nxdVar4.K), false, i11);
                                        sy8Var.i0 = new m6a(nxdVar4, rx1Var4, (byte) 18);
                                        rx1Var4.presentFragment(sy8Var);
                                        nxdVar4.b(false);
                                        break;
                                    case 1:
                                        if (rx1Var4.f8()) {
                                            Toast.makeText(nxdVar4.getContext(), qo6.M0(2131748132, null), 1).show();
                                        } else {
                                            mxd mxdVar3 = nxdVar4.M;
                                            mxdVar3.g4(mxdVar3.j2(i11), false);
                                        }
                                        nxdVar4.b(true);
                                        break;
                                    default:
                                        if (rx1Var4.f8()) {
                                            Toast.makeText(nxdVar4.getContext(), qo6.M0(2131748132, null), 1).show();
                                        } else {
                                            mxd mxdVar4 = nxdVar4.M;
                                            mxdVar4.g4(mxdVar4.j2(i11), false);
                                        }
                                        nxdVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        byte b3 = 3;
                        byte b4 = 16;
                        final ?? r10 = z;
                        if (q9cVar2 != null) {
                        }
                        if (nxdVar3.K.u(rx1Var3.e)) {
                        }
                        rx1Var = rx1Var3;
                        lxdVar2 = lxdVar;
                        i2 = 51;
                        I.W(ord.q1(0.06f, ord.u0(ord.y8, krdVar)));
                        jo0 k = r1g.k(krdVar);
                        go0 go0Var2 = nxdVar3.J;
                        I.T(go0Var2, k, r10);
                        I.b0();
                        ViewGroup viewGroup2 = I.H;
                        nxdVar3.U = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        nxdVar3.U.setPivotY(0.0f);
                        lxdVar5.addView(nxdVar3.U, tzg.e(-2, -2, i2));
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        rx1Var.Q6(vh7Var, arrayList4, arrayList5, arrayList6);
                        co1 co1Var2 = new co1(rx1Var, (byte) 11);
                        vh7Var2 = nxdVar3.K;
                        ArrayList arrayList7 = rx1Var.getMediaDataController().n;
                        if (rx1Var.B()) {
                        }
                        if (vh7Var2.w3()) {
                        }
                        if (!z2) {
                        }
                        if (rx1Var.e == null) {
                        }
                        lxdVar3 = lxdVar2;
                        if (!z2) {
                        }
                        z4 = false;
                        TLRPC.User user3 = rx1Var.f;
                        if (user3 == null) {
                        }
                        z5 = r1;
                        y66 J = y66.J(lxdVar3, rx1Var.getResourceProvider(), null, !z2 || r1);
                        if (z5) {
                        }
                        size = arrayList.size();
                        while (i3 < size) {
                        }
                        y66Var.W(ord.q1(0.06f, ord.u0(ord.y8, krdVar)));
                        y66Var.T(go0Var, r1g.k(krdVar), false);
                        y66Var.b0();
                        ViewGroup viewGroup3 = y66Var.H;
                        nxdVar.W = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        nxdVar.W.setPivotY(0.0f);
                        lxdVar5.addView(nxdVar.W, tzg.e(-2, -2, 51));
                        viewGroup = nxdVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        nxdVar2.e();
                        nxdVar2.g0 = new jw1(this, (byte) 6);
                        nxdVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, qo6.M0(2131743499, null), new Runnable() { // from class: ixd
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b2;
                            int i11 = i6;
                            rx1 rx1Var4 = rx1Var3;
                            nxd nxdVar4 = nxdVar3;
                            switch (b32) {
                                case 0:
                                    sy8 sy8Var = new sy8(rx1Var4);
                                    sy8Var.A0(vh7.q1(nxdVar4.K), false, i11);
                                    sy8Var.i0 = new m6a(nxdVar4, rx1Var4, (byte) 18);
                                    rx1Var4.presentFragment(sy8Var);
                                    nxdVar4.b(false);
                                    break;
                                case 1:
                                    if (rx1Var4.f8()) {
                                        Toast.makeText(nxdVar4.getContext(), qo6.M0(2131748132, null), 1).show();
                                    } else {
                                        mxd mxdVar3 = nxdVar4.M;
                                        mxdVar3.g4(mxdVar3.j2(i11), false);
                                    }
                                    nxdVar4.b(true);
                                    break;
                                default:
                                    if (rx1Var4.f8()) {
                                        Toast.makeText(nxdVar4.getContext(), qo6.M0(2131748132, null), 1).show();
                                    } else {
                                        mxd mxdVar4 = nxdVar4.M;
                                        mxdVar4.g4(mxdVar4.j2(i11), false);
                                    }
                                    nxdVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    vh7Var = primaryMessageObject;
                    z = false;
                    str = null;
                    final byte b5 = 2;
                    I.b(R.drawable.msg_select, qo6.M0(2131743536, null), new Runnable() { // from class: ixd
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b5;
                            int i11 = i6;
                            rx1 rx1Var4 = rx1Var3;
                            nxd nxdVar4 = nxdVar3;
                            switch (b32) {
                                case 0:
                                    sy8 sy8Var = new sy8(rx1Var4);
                                    sy8Var.A0(vh7.q1(nxdVar4.K), false, i11);
                                    sy8Var.i0 = new m6a(nxdVar4, rx1Var4, (byte) 18);
                                    rx1Var4.presentFragment(sy8Var);
                                    nxdVar4.b(false);
                                    break;
                                case 1:
                                    if (rx1Var4.f8()) {
                                        Toast.makeText(nxdVar4.getContext(), qo6.M0(2131748132, null), 1).show();
                                    } else {
                                        mxd mxdVar3 = nxdVar4.M;
                                        mxdVar3.g4(mxdVar3.j2(i11), false);
                                    }
                                    nxdVar4.b(true);
                                    break;
                                default:
                                    if (rx1Var4.f8()) {
                                        Toast.makeText(nxdVar4.getContext(), qo6.M0(2131748132, null), 1).show();
                                    } else {
                                        mxd mxdVar4 = nxdVar4.M;
                                        mxdVar4.g4(mxdVar4.j2(i11), false);
                                    }
                                    nxdVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                byte b32 = 3;
                byte b42 = 16;
                final ?? r102 = z;
                if (q9cVar2 != null) {
                    I.b(R.drawable.menu_reply, qo6.M0(2131743520, str), new yob(nxdVar3, rx1Var3, q9cVar2, b42), z);
                    if (vh7.E0(nxdVar3.K.k) < 0) {
                        kq7 w1 = kq7.w1(nxdVar3.K.K1);
                        String q = dm3.q(w1.f2(vh7.E0(nxdVar3.K.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-vh7.E0(nxdVar3.K.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(nxdVar3.K.i1());
                        sb.append("?task=");
                        sb.append(q9cVar2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z8 = false;
                        I.b(R.drawable.msg_link, qo6.M0(2131751685, null), new rud(nxdVar3, sb2, b32), false);
                    } else {
                        str2 = null;
                        z8 = false;
                    }
                    I.b(R.drawable.msg_copy, qo6.M0(2131751690, str2), new rud((Object) nxdVar3, (Object) q9cVar2, (byte) 4), z8);
                    r102 = z8;
                }
                if (nxdVar3.K.u(rx1Var3.e)) {
                    I.b(R.drawable.msg_edit, qo6.M0(2131743523, null), new Runnable() { // from class: ixd
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b322 = r102;
                            int i11 = i;
                            rx1 rx1Var4 = rx1Var3;
                            nxd nxdVar4 = nxdVar3;
                            switch (b322) {
                                case 0:
                                    sy8 sy8Var = new sy8(rx1Var4);
                                    sy8Var.A0(vh7.q1(nxdVar4.K), false, i11);
                                    sy8Var.i0 = new m6a(nxdVar4, rx1Var4, (byte) 18);
                                    rx1Var4.presentFragment(sy8Var);
                                    nxdVar4.b(false);
                                    break;
                                case 1:
                                    if (rx1Var4.f8()) {
                                        Toast.makeText(nxdVar4.getContext(), qo6.M0(2131748132, null), 1).show();
                                    } else {
                                        mxd mxdVar3 = nxdVar4.M;
                                        mxdVar3.g4(mxdVar3.j2(i11), false);
                                    }
                                    nxdVar4.b(true);
                                    break;
                                default:
                                    if (rx1Var4.f8()) {
                                        Toast.makeText(nxdVar4.getContext(), qo6.M0(2131748132, null), 1).show();
                                    } else {
                                        mxd mxdVar4 = nxdVar4.M;
                                        mxdVar4.g4(mxdVar4.j2(i11), false);
                                    }
                                    nxdVar4.b(true);
                                    break;
                            }
                        }
                    }, r102);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        rx1Var = rx1Var3;
                        lxdVar2 = lxdVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, qo6.M0(2131743524, null), new ixa((Object) nxdVar3, (Object) tL_messageMediaToDo, i6, (Object) rx1Var, (byte) 15), r102);
                        I.W(ord.q1(0.06f, ord.u0(ord.y8, krdVar)));
                        jo0 k2 = r1g.k(krdVar);
                        go0 go0Var22 = nxdVar3.J;
                        I.T(go0Var22, k2, r102);
                        I.b0();
                        ViewGroup viewGroup22 = I.H;
                        nxdVar3.U = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        nxdVar3.U.setPivotY(0.0f);
                        lxdVar5.addView(nxdVar3.U, tzg.e(-2, -2, i2));
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        ArrayList arrayList62 = new ArrayList();
                        rx1Var.Q6(vh7Var, arrayList42, arrayList52, arrayList62);
                        co1 co1Var22 = new co1(rx1Var, (byte) 11);
                        vh7Var2 = nxdVar3.K;
                        ArrayList arrayList72 = rx1Var.getMediaDataController().n;
                        z2 = rx1Var.B() && !rx1Var.f8() && rx1Var.f == null && vh7Var2.F2() && !((yg2.T(rx1Var.e) && !rx1Var.e.megagroup) || yg2.p0(rx1Var.e) || arrayList72.isEmpty() || !vh7Var2.k.reactions.can_see_list || vh7Var2.w4());
                        if (vh7Var2.w3()) {
                            arrayList = arrayList42;
                            TLRPC.ChatFull P0 = rx1Var.getMessagesController().P0(-vh7Var2.d1());
                            if (P0 != null) {
                                if (!rx1Var.B()) {
                                    if (rx1Var.k4 != 5) {
                                        if (!rx1Var.f8()) {
                                            if (vh7Var2.o4()) {
                                                if (P0.available_reactions instanceof g2c) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        } else {
                            arrayList = arrayList42;
                            if (!vh7Var2.w4() && rx1Var.k4 != 5 && !rx1Var.B() && !rx1Var.f8() && vh7Var2.o4()) {
                                if ((r0 = rx1Var.y8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z9 = (!z2 || rx1Var.f8() || rx1Var.e == null || !vh7Var2.a4() || !vh7Var2.B4() || vh7Var2.k3() || vh7Var2.z4() || vh7Var2.y4() || vh7Var2.k.media_unread || vh7Var2.R4() || ConnectionsManager.getInstance(rx1Var.getCurrentAccount()).getCurrentTime() - vh7Var2.k.date >= rx1Var.getMessagesController().r4.f1.f() || (!yg2.n0(rx1Var.e) && yg2.T(rx1Var.e)) || (chatFull = rx1Var.y8) == null || chatFull.participants_count > rx1Var.getMessagesController().r4.e1.f() || (vh7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || rx1Var.k4 == 3 || !vh7Var2.z() || yg2.p0(rx1Var.e)) ? false : true;
                        if (rx1Var.e == null && !vh7Var2.Z3() && yg2.p0(rx1Var.e) && yg2.A(rx1Var.getCurrentAccount(), rx1Var.e, 24)) {
                            lxdVar3 = lxdVar2;
                            long j2 = rx1Var.e.linked_monoforum_id;
                            vh7Var2.d1();
                        } else {
                            lxdVar3 = lxdVar2;
                        }
                        if (!z2 && rx1Var.e == null && rx1Var.h == null && (user = rx1Var.f) != null && !zfe.D(user) && !zfe.B(rx1Var.f) && !zfe.u(rx1Var.f)) {
                            user2 = rx1Var.f;
                            if (!user2.bot && !zfe.C(user2.id) && (((userFull = rx1Var.z8) == null || !userFull.read_dates_private) && !rx1Var.f8() && vh7Var2.a4() && vh7Var2.B4() && !vh7Var2.k3() && !vh7Var2.z4() && !vh7Var2.y4() && !vh7Var2.k.media_unread && !vh7Var2.R4() && rx1Var.getConnectionsManager().getCurrentTime() - vh7Var2.k.date < rx1Var.getMessagesController().r4.g1.f() && !(vh7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                z4 = true;
                                TLRPC.User user32 = rx1Var.f;
                                boolean z10 = ((user32 == null && (zfe.B(user32) || zfe.u(rx1Var.f))) || rx1Var.f8() || !vh7Var2.j3() || (vh7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                z5 = z9;
                                y66 J2 = y66.J(lxdVar3, rx1Var.getResourceProvider(), null, !z2 || z9);
                                if (z5) {
                                    fj7 fj7Var = new fj7(nxdVar3.getContext(), rx1Var.getCurrentAccount(), vh7Var2, rx1Var.e);
                                    FrameLayout frameLayout = new FrameLayout(nxdVar3.getContext());
                                    frameLayout.addView(fj7Var, tzg.c(36.0f, -1));
                                    y66 M = J2.M();
                                    c8 c8Var = new c8(0, nxdVar3.a, nxdVar3.getContext(), true, false);
                                    c8Var.setItemHeight(44);
                                    z6 = z3;
                                    c8Var.k(qo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                                    c8Var.getTextView().setPadding(qo6.a0 ? 0 : an.M(40.0f), 0, qo6.a0 ? an.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(nxdVar3.getContext());
                                    LinearLayout linearLayout = new LinearLayout(nxdVar3.getContext());
                                    qsd.h(ord.A8, krdVar, linearLayout);
                                    linearLayout.setOrientation(1);
                                    arrayList2 = arrayList52;
                                    rx1Var2 = rx1Var;
                                    oo9 a = fj7Var.a();
                                    frameLayout2.addView(c8Var);
                                    linearLayout.addView(frameLayout2);
                                    linearLayout.addView(new l8(nxdVar3.getContext(), krdVar), tzg.o(-1, 8));
                                    frameLayout2.setOnClickListener(new az8(J2, (byte) 1));
                                    go0Var = go0Var22;
                                    arrayList3 = arrayList62;
                                    b = 2;
                                    vh7Var3 = vh7Var2;
                                    co1Var = co1Var22;
                                    y66Var = J2;
                                    nxdVar = nxdVar3;
                                    fj7Var.setOnClickListener(new kxd(nxdVar3, fj7Var, rx1Var2, a, linearLayout, J2, M));
                                    linearLayout.addView(a, tzg.o(-1, -2));
                                    M.q(linearLayout);
                                    y66Var.q(frameLayout);
                                    y66Var.k();
                                } else {
                                    y66Var = J2;
                                    co1Var = co1Var22;
                                    z6 = z3;
                                    go0Var = go0Var22;
                                    arrayList2 = arrayList52;
                                    rx1Var2 = rx1Var;
                                    arrayList3 = arrayList62;
                                    vh7Var3 = vh7Var2;
                                    b = 2;
                                    nxdVar = nxdVar3;
                                    boolean z11 = z10;
                                    if (z4) {
                                        y66Var.r(new zi7(nxdVar.getContext(), 0, vh7Var3, new hxd(nxdVar, (byte) 0), nxdVar.a), tzg.o(-1, 36));
                                        y66Var.k();
                                    } else if (z11) {
                                        y66Var.r(new zi7(nxdVar.getContext(), 1, vh7Var3, new hxd(nxdVar, (byte) 2), nxdVar.a), tzg.o(-1, 36));
                                        y66Var.k();
                                    }
                                }
                                size = arrayList.size();
                                for (i3 = 0; i3 < size; i3++) {
                                    y66Var.b(((Integer) arrayList.get(i3)).intValue(), (CharSequence) arrayList2.get(i3), new uud(nxdVar, co1Var, ((Integer) arrayList3.get(i3)).intValue(), b), false);
                                }
                                y66Var.W(ord.q1(0.06f, ord.u0(ord.y8, krdVar)));
                                y66Var.T(go0Var, r1g.k(krdVar), false);
                                y66Var.b0();
                                ViewGroup viewGroup32 = y66Var.H;
                                nxdVar.W = viewGroup32;
                                viewGroup32.setPivotX(0.0f);
                                nxdVar.W.setPivotY(0.0f);
                                lxdVar5.addView(nxdVar.W, tzg.e(-2, -2, 51));
                                viewGroup = nxdVar.W;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new ryb((Object) nxdVar, (byte) 9));
                                    nxdVar.W.setOnTouchListener(new c7(nxdVar, (byte) 16));
                                }
                                if (z6) {
                                    rx1 rx1Var4 = rx1Var2;
                                    vl9 vl9Var = new vl9((rx1Var2.getUserConfig().e() > rx1Var2.a() ? 1 : (rx1Var2.getUserConfig().e() == rx1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, rx1Var2.getCurrentAccount(), nxdVar.a, nxdVar.getContext(), rx1Var4);
                                    vl9Var.a = true;
                                    vl9Var.setPadding(an.M(4.0f) + (qo6.a0 ? 0 : 24), an.M(4.0f), an.M(4.0f) + (qo6.a0 ? 24 : 0), an.M(22.0f));
                                    nxdVar2 = nxdVar;
                                    vh7 vh7Var6 = vh7Var3;
                                    vl9Var.setDelegate(new ira(nxdVar2, rx1Var4, vh7Var6, vl9Var, (byte) 18));
                                    nxdVar2.T = vl9Var;
                                    lxdVar5.addView(vl9Var, tzg.e(-2, (int) ((vl9Var.getTopOffset() / an.p) + 52.0f + 22.0f), 51));
                                    z7 = true;
                                    vl9Var.m(vh7Var6, rx1Var4.y8, true);
                                    nxdVar2.T.setTransitionProgress(1.0f);
                                } else {
                                    nxdVar2 = nxdVar;
                                    z7 = true;
                                }
                                nxdVar2.e();
                                nxdVar2.g0 = new jw1(this, (byte) 6);
                                nxdVar2.show();
                                return z7;
                            }
                        }
                        z4 = false;
                        TLRPC.User user322 = rx1Var.f;
                        if (user322 == null) {
                        }
                        z5 = z9;
                        y66 J22 = y66.J(lxdVar3, rx1Var.getResourceProvider(), null, !z2 || z9);
                        if (z5) {
                        }
                        size = arrayList.size();
                        while (i3 < size) {
                        }
                        y66Var.W(ord.q1(0.06f, ord.u0(ord.y8, krdVar)));
                        y66Var.T(go0Var, r1g.k(krdVar), false);
                        y66Var.b0();
                        ViewGroup viewGroup322 = y66Var.H;
                        nxdVar.W = viewGroup322;
                        viewGroup322.setPivotX(0.0f);
                        nxdVar.W.setPivotY(0.0f);
                        lxdVar5.addView(nxdVar.W, tzg.e(-2, -2, 51));
                        viewGroup = nxdVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        nxdVar2.e();
                        nxdVar2.g0 = new jw1(this, (byte) 6);
                        nxdVar2.show();
                        return z7;
                    }
                }
                rx1Var = rx1Var3;
                lxdVar2 = lxdVar;
                i2 = 51;
                I.W(ord.q1(0.06f, ord.u0(ord.y8, krdVar)));
                jo0 k22 = r1g.k(krdVar);
                go0 go0Var222 = nxdVar3.J;
                I.T(go0Var222, k22, r102);
                I.b0();
                ViewGroup viewGroup222 = I.H;
                nxdVar3.U = viewGroup222;
                viewGroup222.setPivotX(0.0f);
                nxdVar3.U.setPivotY(0.0f);
                lxdVar5.addView(nxdVar3.U, tzg.e(-2, -2, i2));
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                ArrayList arrayList622 = new ArrayList();
                rx1Var.Q6(vh7Var, arrayList422, arrayList522, arrayList622);
                co1 co1Var222 = new co1(rx1Var, (byte) 11);
                vh7Var2 = nxdVar3.K;
                ArrayList arrayList722 = rx1Var.getMediaDataController().n;
                if (rx1Var.B()) {
                }
                if (vh7Var2.w3()) {
                }
                if (!z2) {
                }
                if (rx1Var.e == null) {
                }
                lxdVar3 = lxdVar2;
                if (!z2) {
                    user2 = rx1Var.f;
                    if (!user2.bot) {
                        z4 = true;
                        TLRPC.User user3222 = rx1Var.f;
                        if (user3222 == null) {
                        }
                        z5 = z9;
                        y66 J222 = y66.J(lxdVar3, rx1Var.getResourceProvider(), null, !z2 || z9);
                        if (z5) {
                        }
                        size = arrayList.size();
                        while (i3 < size) {
                        }
                        y66Var.W(ord.q1(0.06f, ord.u0(ord.y8, krdVar)));
                        y66Var.T(go0Var, r1g.k(krdVar), false);
                        y66Var.b0();
                        ViewGroup viewGroup3222 = y66Var.H;
                        nxdVar.W = viewGroup3222;
                        viewGroup3222.setPivotX(0.0f);
                        nxdVar.W.setPivotY(0.0f);
                        lxdVar5.addView(nxdVar.W, tzg.e(-2, -2, 51));
                        viewGroup = nxdVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        nxdVar2.e();
                        nxdVar2.g0 = new jw1(this, (byte) 6);
                        nxdVar2.show();
                        return z7;
                    }
                }
                z4 = false;
                TLRPC.User user32222 = rx1Var.f;
                if (user32222 == null) {
                }
                z5 = z9;
                y66 J2222 = y66.J(lxdVar3, rx1Var.getResourceProvider(), null, !z2 || z9);
                if (z5) {
                }
                size = arrayList.size();
                while (i3 < size) {
                }
                y66Var.W(ord.q1(0.06f, ord.u0(ord.y8, krdVar)));
                y66Var.T(go0Var, r1g.k(krdVar), false);
                y66Var.b0();
                ViewGroup viewGroup32222 = y66Var.H;
                nxdVar.W = viewGroup32222;
                viewGroup32222.setPivotX(0.0f);
                nxdVar.W.setPivotY(0.0f);
                lxdVar5.addView(nxdVar.W, tzg.e(-2, -2, 51));
                viewGroup = nxdVar.W;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                nxdVar2.e();
                nxdVar2.g0 = new jw1(this, (byte) 6);
                nxdVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // pf2
    public final void P(wf2 wf2Var) {
        vh7 primaryMessageObject = wf2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.sd(primaryMessageObject, false);
    }

    @Override // pf2
    public final String P0(wf2 wf2Var) {
        rx1 rx1Var;
        int i;
        if (wf2Var.getMessageObject() == null || (i = (rx1Var = this.a).Gc) == 0 || i != wf2Var.getMessageObject().i1() || rx1Var.Hc != 3) {
            return null;
        }
        return rx1Var.Jc;
    }

    @Override // pf2
    public final void P1(wf2 wf2Var) {
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.m6();
        messageObject.M1 = true;
        wf2Var.N1();
        wf2Var.requestLayout();
        this.a.H0.M(messageObject, false, false);
    }

    @Override // pf2
    public final int Q(wf2 wf2Var) {
        tx8 tx8Var;
        rx1 rx1Var = this.a;
        if (!rx1Var.Nd.f || (tx8Var = rx1Var.Wd) == null || tx8Var.n != wf2Var || tx8Var.a.getWidth() <= 0) {
            return 0;
        }
        return rx1Var.Wd.a.getHeight();
    }

    @Override // pf2
    public final void Q0(wf2 wf2Var) {
        if (wf2Var.getMessageObject().K3()) {
            S0();
            return;
        }
        rx1 rx1Var = this.a;
        if (rx1Var.E3 || rx1Var.E0 == null || rx1Var.getParentActivity() == null || rx1Var.fragmentView == null) {
            return;
        }
        if (rx1Var.N2 == null) {
            int indexOfChild = rx1Var.q1.indexOfChild(rx1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            ns5 D4 = rx1Var.D4(250.0f, 3, indexOfChild + 1, false);
            rx1Var.N2 = D4;
            D4.v(qo6.M0(2131748971, null));
        }
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = wf2Var.getCurrentUser();
            float compactForwardHintTop = wf2Var.getCompactForwardHintTop();
            if (Float.isNaN(compactForwardHintTop)) {
                if (currentUser == null || currentUser.id != 0) {
                    compactForwardHintTop = an.M(22.0f);
                    if (!messageObject.a4() && wf2Var.E9 && wf2Var.p9 != null) {
                        compactForwardHintTop += an.M(20.0f);
                    }
                } else {
                    compactForwardHintTop = (wf2Var.getMeasuredHeight() - Math.max(0, wf2Var.getBottom() - ((View) wf2Var.getParent()).getMeasuredHeight())) - an.M(50.0f);
                }
            }
            if (rx1Var.F7(wf2Var, compactForwardHintTop) > an.M(80.0f)) {
                rx1Var.N2.z(rx1Var.E7(wf2Var, wf2Var.getForwardNameCenterX()), rx1Var.F7(wf2Var, compactForwardHintTop) - an.M(4.0f), true);
            }
        }
    }

    @Override // pf2
    public final void R(wf2 wf2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        rx1 rx1Var = this.a;
        if (rx1Var.getParentActivity() != null) {
            if (rx1Var.Ga == null) {
                yi9 yi9Var = new yi9(rx1Var.getParentActivity());
                rx1Var.Ga = yi9Var;
                rx1Var.q1.addView(yi9Var, tzg.e(-1, -1, 48));
            }
            yi9 yi9Var2 = rx1Var.Ga;
            HashMap hashMap = yi9Var2.a;
            ArrayList arrayList = yi9Var2.c;
            arrayList.clear();
            int i = yi9Var2.d;
            mfe h = mfe.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = q57.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    t9c t9cVar = (t9c) obj;
                    long j2 = t9cVar.peer.user_id;
                    if (j2 != 0 && kq7.w1(i).b2(Long.valueOf(t9cVar.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = kq7.w1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !dm3.B(j3)) {
                        if (dm3.D(dialog.id)) {
                            TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(dialog.id));
                            if (b2 != null && !zfe.v(b2) && !zfe.z(b2) && !zfe.C(b2.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-dialog.id));
                            if (O0 != null && !O0.forum && !yg2.r0(O0) && ((!O0.gigagroup || yg2.N(O0)) && (!yg2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                                int i5 = dialog.folder_id;
                                long j5 = dialog.id;
                                if (i5 == 1) {
                                    arrayList3.add(Long.valueOf(j5));
                                } else {
                                    arrayList.add(Long.valueOf(j5));
                                }
                            }
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
            String b = yi9.b(wf2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && dm3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                xi9 xi9Var = new xi9(yi9Var2, wf2Var, arrayList5, new wg9(yi9Var2, b, (byte) 11));
                xi9Var.setBounds(0, 0, yi9Var2.getMeasuredWidth(), yi9Var2.getMeasuredHeight());
                xi9Var.setCallback(yi9Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, xi9Var);
            }
        }
    }

    @Override // pf2
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        vh7 messageObject;
        TLRPC.Message message;
        r7c r7cVar;
        if (wf2Var != null && pageBlock != null) {
            rx1 rx1Var = this.a;
            if (rx1Var.getParentActivity() != null && (messageObject = wf2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (r7cVar = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    i1a i1aVar = (i1a) arrayList2.get(i);
                    if (i1aVar instanceof v1a) {
                        arrayList.add(((v1a) i1aVar).w0);
                    } else if (i1aVar instanceof h2a) {
                        arrayList.add(((h2a) i1aVar).w0);
                    } else if (i1aVar instanceof n1a) {
                        ArrayList arrayList3 = ((n1a) i1aVar).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((c1a) obj).b);
                        }
                    } else if (i1aVar instanceof z1a) {
                        ArrayList arrayList4 = ((z1a) i1aVar).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((c1a) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.U1(null, rx1Var, null);
                    return s0.n1(null, null, null, null, null, null, null, indexOf, new hw1(rx1Var, arrayList), null, 0L, 0L, 0L, true, new gw1(r7cVar, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // pf2
    public final void S0() {
        rx1 rx1Var = this.a;
        rx1Var.o6();
        UndoView undoView = rx1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, rx1Var.q6, null);
    }

    @Override // pf2
    public final boolean S1(vh7 vh7Var) {
        return !this.a.s.containsKey(vh7Var);
    }

    @Override // pf2
    public final by1 T() {
        return this.a.ad;
    }

    @Override // pf2
    public final void T0(wf2 wf2Var) {
        rx1 rx1Var = this.a;
        if (!rx1Var.getMessagesController().n5()) {
            df dfVar = new df(3, null, rx1Var.getParentActivity());
            dfVar.r(200L);
            rx1Var.getMessagesController().T0(new vo7(this, dfVar, wf2Var, (byte) 12));
        } else {
            if (wf2Var.getMessageObject() != null) {
                wf2Var.getMessageObject().u2 = Boolean.FALSE;
            }
            wf2Var.b4();
        }
    }

    @Override // pf2
    public final void U(vh7 vh7Var) {
        this.a.s.put(vh7Var, Boolean.TRUE);
    }

    @Override // pf2
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.v6(wf2Var, reactionCount, z, f, f2);
    }

    @Override // pf2
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        vh7 messageObject;
        if (chat == null) {
            return;
        }
        rx1 rx1Var = this.a;
        aVar = ((e) rx1Var).actionBar;
        if (aVar.D() || rx1Var.m8()) {
            rx1Var.cb(wf2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = wf2Var.getMessageObject()) == null || vh7.E0(messageObject.k) == 1271266957) {
            g(wf2Var, chat, i, z);
        } else {
            rx1Var.Pa(dm3.n(messageObject.k.from_id));
        }
    }

    @Override // pf2
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        xs1 xs1Var;
        int i;
        xr7 xr7Var;
        vh7 messageObject = wf2Var.getMessageObject();
        byte b = 1;
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview)) {
            TLRPC.Message message = messageObject.k;
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                ArrayList arrayList = new ArrayList();
                int i2 = -1;
                for (int i3 = 0; i3 < tL_messageMediaPaidMedia.extended_media.size(); i3++) {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia.extended_media.get(i3);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia = (TLRPC.TL_messageExtendedMedia) messageExtendedMedia2;
                        if (tL_messageExtendedMedia == messageExtendedMedia) {
                            i2 = arrayList.size();
                        }
                        TLRPC.TL_message V5 = rx1.V5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            V5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            V5.attachPath = message.attachPath;
                        }
                        V5.media = tL_messageExtendedMedia.media;
                        V5.noforwards = true;
                        arrayList.add(new vh7(messageObject.K1, V5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer s0 = PhotoViewer.s0();
                rx1 rx1Var = this.a;
                s0.U1(null, rx1Var, rx1Var.Na);
                PhotoViewer.s0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.qb);
                return;
            }
            return;
        }
        rx1 rx1Var2 = this.a;
        f31 f31Var = rx1Var2.Kc;
        if (f31Var != null) {
            f31Var.a(true);
            rx1Var2.Kc = null;
        }
        if (wf2Var.getMessageObject() == null) {
            rx1Var2.Kc = null;
            xs1Var = null;
        } else {
            xs1Var = new xs1(rx1Var2, wf2Var.getMessageObject().i1(), wf2Var, b);
            rx1Var2.Kc = xs1Var;
        }
        i = ((e) this.a).currentAccount;
        sgb v = sgb.v(i, false);
        Objects.requireNonNull(xs1Var);
        tq1 tq1Var = new tq1(xs1Var, (byte) 11);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        krd F = sgb.F();
        if (messageObject == null || context == null) {
            xr7Var = null;
        } else {
            long E0 = vh7.E0(messageObject.k);
            int i1 = messageObject.i1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = kq7.w1(v.a).n1(E0);
            tL_inputInvoiceMessage.msg_id = i1;
            sdd sddVar = new sdd();
            JSONObject u = nz0.u(F, false);
            if (u != null) {
                l2c l2cVar = new l2c();
                sddVar.theme_params = l2cVar;
                l2cVar.data = u.toString();
            }
            sddVar.invoice = tL_inputInvoiceMessage;
            xr7Var = new xr7(v, ConnectionsManager.getInstance(v.a).sendRequest(sddVar, new rw0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) tq1Var, (byte) 23)), (byte) 24);
        }
        if (xr7Var != null) {
            xs1Var.b = xr7Var;
            xs1Var.d();
        }
    }

    @Override // pf2
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        rx1 rx1Var = this.a;
        rx1Var.getSendMessagesHelper().m0(true, wf2Var.getMessageObject(), keyboardInlineButton, null, null, rx1Var);
    }

    @Override // pf2
    public final void W(wf2 wf2Var, vc8 vc8Var) {
        TLRPC.Message message;
        if (wf2Var == null) {
            vc8Var.run();
            return;
        }
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject == null || ((messageObject.z4() && !messageObject.k3()) || (message = messageObject.k) == null || message.rich_message == null)) {
            vc8Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // pf2
    public final void W0(wf2 wf2Var) {
        int i;
        zi2 zi2Var;
        qh7 qh7Var;
        int i2;
        rx1 rx1Var = this.a;
        yi9 yi9Var = rx1Var.Ga;
        if (yi9Var != null) {
            HashMap hashMap = yi9Var.a;
            xi9 xi9Var = (xi9) hashMap.get(yi9.b(wf2Var));
            q51 q51Var = null;
            vh7 vh7Var = xi9Var != null ? xi9Var.I : null;
            xi9 xi9Var2 = (xi9) rx1Var.Ga.a.get(yi9.b(wf2Var));
            long j = (xi9Var2 == null || (i2 = xi9Var2.V) == -1) ? 0L : xi9Var2.x[i2].d;
            if (vh7Var != null && j != 0) {
                Activity parentActivity = rx1Var.getParentActivity();
                i = ((e) rx1Var).currentAccount;
                if (!dl.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (vh7Var.g1() == 0 || (qh7Var = (qh7) rx1Var.U6.f(vh7Var.g1())) == null) ? null : qh7Var.d;
                    if (arrayList == null) {
                        arrayList = qz6.s(vh7Var);
                    }
                    boolean z = j == mfe.h(mfe.w0).n;
                    long j2 = j;
                    zi2 zi2Var2 = new zi2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        zi2Var2.run();
                        zi2Var = null;
                    } else {
                        zi2Var = zi2Var2;
                    }
                    q51Var = x51.v(rx1Var.getParentActivity(), rx1Var, null, 1, j2, 1, rx1Var.getThemedColor(ord.oj), rx1Var.getThemedColor(ord.qj), 5000, false, zi2Var);
                    q51Var.k = true;
                    q51Var.k(q51Var.e instanceof b51);
                }
            }
            xi9 xi9Var3 = (xi9) hashMap.get(yi9.b(wf2Var));
            if (xi9Var3 != null) {
                if (q51Var == null) {
                    xi9Var3.V = -1;
                    xi9Var3.d();
                    return;
                }
                u41 u41Var = q51Var.e;
                if (!(u41Var instanceof x41)) {
                    xi9Var3.d();
                    return;
                }
                x41 x41Var = (x41) u41Var;
                xi9Var3.a0 = x41Var;
                x41Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = xi9Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(xi9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // pf2
    public final boolean W1(wf2 wf2Var, final TLRPC.User user) {
        char c;
        int i;
        qe0 b;
        int i2;
        iu1 iu1Var;
        hu1 hu1Var;
        final byte b2 = 0;
        if (!f()) {
            return false;
        }
        rx1 rx1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (rx1Var.e == null || ((iu1Var = rx1Var.h1) != null && iu1Var.getVisibility() == 0) || ((hu1Var = rx1Var.X) != null && hu1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = rx1Var.e;
        ?? r4 = (chat == null || !(rx1Var.w4 == 0 || rx1Var.B4) || (yg2.T(chat) && !rx1Var.e.megagroup)) ? 0 : 1;
        we0[] we0VarArr = new we0[r2 + 2 + r4];
        we0VarArr[0] = we0.d;
        we0VarArr[1] = we0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            we0VarArr[2] = we0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            we0VarArr[c] = we0.r;
        }
        TLRPC.UserFull c2 = rx1Var.getMessagesController().c2(user.id);
        if (c2 != null) {
            b = qe0.c(user, c2, we0VarArr);
            if (!mq4.h(b)) {
                i2 = ((e) rx1Var).classGuid;
                b = qe0.b(user, i2, we0VarArr);
            }
        } else {
            i = ((e) rx1Var).classGuid;
            b = qe0.b(user, i, we0VarArr);
        }
        if (mq4.h(b)) {
            mq4.p().H((ViewGroup) rx1Var.fragmentView, rx1Var.Na, b, new dg((Object) this, (Object) wf2Var, (Object) user, (byte) 15));
            return true;
        }
        y66 K = y66.K(rx1Var, wf2Var);
        K.b(R.drawable.msg_openprofile, qo6.M0(2131747351, null), new Runnable(this) { // from class: ow1
            public final /* synthetic */ bx1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                bx1 bx1Var = this.b;
                switch (b5) {
                    case 0:
                        bx1Var.l(user2, false);
                        break;
                    case 1:
                        bx1Var.c(user2);
                        break;
                    default:
                        bx1Var.a.Na(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, qo6.M0(2131745157, null), new dr1(this, wf2Var, user, (byte) 4), false);
        K.l(R.drawable.msg_mention, qo6.M0(2131748248, null), new Runnable(this) { // from class: ow1
            public final /* synthetic */ bx1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                bx1 bx1Var = this.b;
                switch (b5) {
                    case 0:
                        bx1Var.l(user2, false);
                        break;
                    case 1:
                        bx1Var.c(user2);
                        break;
                    default:
                        bx1Var.a.Na(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, qo6.M0(2131753712, null), new Runnable(this) { // from class: ow1
            public final /* synthetic */ bx1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                bx1 bx1Var = this.b;
                switch (b5) {
                    case 0:
                        bx1Var.l(user2, false);
                        break;
                    case 1:
                        bx1Var.c(user2);
                        break;
                    default:
                        bx1Var.a.Na(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -an.M(48.0f));
        K.c0();
        return true;
    }

    @Override // pf2
    public final void X(wf2 wf2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        rx1 rx1Var = this.a;
        aVar = ((e) rx1Var).actionBar;
        boolean z = true;
        if (aVar.D() || rx1Var.m8()) {
            rx1Var.cb(wf2Var, f, f2, true);
            return;
        }
        if (wf2Var != null && wf2Var.getMessageObject() != null && wf2Var.getMessageObject().C4()) {
            r1(wf2Var, 10);
            return;
        }
        if (!yg2.c0(rx1Var.e) && !rx1Var.u8()) {
            z = false;
        }
        l(user, z);
    }

    @Override // pf2
    public final boolean Y1(wf2 wf2Var) {
        vh7 messageObject = wf2Var == null ? null : wf2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        rx1 rx1Var = this.a;
        return (rx1Var.k4 == 1 || rx1Var.i8() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // pf2
    public final void Z(int i) {
        int i2;
        SpannableStringBuilder X2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        rx1 rx1Var = this.a;
        try {
            if (i == 0) {
                rx1Var.A5();
                bv1 bv1Var = rx1Var.S3;
                if (bv1Var != null) {
                    bv1Var.l(0L, 84, null, new jw1(this, b3));
                    rx1Var.S3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = qo6.x(rx1Var.getMessagesController().N3, true);
                if (rx1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) rx1Var).currentAccount;
                    X2 = an.X2(qo6.G(v6e.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) rx1Var).currentAccount;
                    X2 = an.X2(qo6.G(v6e.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                x51.b0(rx1Var).G(R.raw.transcribe, 6, X2).k(true);
                rx1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = qo6.x(rx1Var.getMessagesController().N3, true);
                x51 b0 = x51.b0(rx1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) an.X2(qo6.G(rx1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? an.S2(qo6.M0(2131743417, null), -1, 0, new jw1(this, b2), null) : rx1Var.getMessagesController().N3 <= 0 ? "" : an.S2(qo6.a0(null, null, 2131743416, x2), -1, 0, new jw1(this, b), null));
                b0.getClass();
                x41 x41Var = new x41(b0.X(), b0.c);
                x41Var.g(R.raw.transcribe, 36, 36, new String[0]);
                if (append != null) {
                    String charSequence = append.toString();
                    int i4 = 0;
                    for (int indexOf = charSequence.indexOf(10); indexOf >= 0 && indexOf < append.length(); indexOf = charSequence.indexOf(10, indexOf + 1)) {
                        if (i4 >= 6) {
                            append.replace(indexOf, indexOf + 1, (CharSequence) " ");
                        }
                        i4++;
                    }
                }
                x41Var.b.setText(append);
                x41Var.b.setSingleLine(false);
                x41Var.b.setMaxLines(6);
                b0.b(x41Var, 7000).k(true);
                oz0.H.a();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (yg2.t0(r1) != false) goto L82;
     */
    @Override // pf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z0(wf2 wf2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        qh7 qh7Var;
        int i4;
        rx1 rx1Var = this.a;
        if (rx1Var.getParentActivity() == null) {
            return;
        }
        m5e m5eVar = rx1Var.k2;
        boolean z = true;
        if (m5eVar != null && rx1Var.w4 == 0 && (wf2Var.r6 || wf2Var.s6)) {
            m5eVar.k(wf2Var.getMessageObject().f2(), true);
            return;
        }
        if (rx1Var.getMessagesController().B2()) {
            i4 = ((e) rx1Var).currentAccount;
            i5.b(i4);
            return;
        }
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null) {
            eu1Var.W();
        }
        vh7 messageObject = wf2Var.getMessageObject();
        int i5 = rx1Var.k4;
        if (i5 == 2) {
            rx1Var.w9.n(messageObject.i1());
            rx1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && rx1Var.h4 == 2) || !((!zfe.B(rx1Var.f) && !zfe.D(rx1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (zfe.B(rx1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                rx1Var.Aa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (rx1Var.k4 == 7 && rx1Var.h4 == 2) {
                rx1Var.Fa(messageObject);
                return;
            } else {
                rx1Var.Ga(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.g1() == 0 || (qh7Var = (qh7) rx1Var.U6.f(messageObject.g1())) == null) ? null : qh7Var.d;
        if (arrayList == null) {
            arrayList = qz6.s(messageObject);
        }
        if (rx1Var.getMessagesController().r5()) {
            int i6 = messageObject.K1;
            if (!messageObject.C4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long E0 = vh7.E0(message2);
                TLRPC.Chat O0 = kq7.w1(i6).O0(Long.valueOf(-E0));
                if (O0 == null || !O0.noforwards) {
                    if (E0 >= 0 || !yg2.V(O0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = dm3.n(peer);
                            TLRPC.Chat O02 = kq7.w1(i6).O0(Long.valueOf(-n));
                            if (n < 0) {
                                if (O02 != null) {
                                }
                                if (yg2.V(O02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    rx1Var.showDialog(new vw1(this, rx1Var.getParentActivity(), rx1Var, arrayList, yg2.T(rx1Var.e), z2, rx1Var.Na, z2, messageObject));
                    Activity parentActivity = rx1Var.getParentActivity();
                    i2 = ((e) rx1Var).classGuid;
                    an.l3(parentActivity, i2);
                    rx1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        rx1Var.showDialog(new vw1(this, rx1Var.getParentActivity(), rx1Var, arrayList, yg2.T(rx1Var.e), z22, rx1Var.Na, z22, messageObject));
        Activity parentActivity2 = rx1Var.getParentActivity();
        i2 = ((e) rx1Var).classGuid;
        an.l3(parentActivity2, i2);
        rx1Var.fragmentView.requestLayout();
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        rx1 rx1Var = this.a;
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null) {
            CharSequence fieldText = eu1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String K = yg2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                rx1Var.e0.setFieldText(spannableStringBuilder);
                an.i3(new jw1(this, (byte) 7), 200L);
            }
        }
    }

    @Override // pf2
    public final boolean a0() {
        return this.a.k4 == 0;
    }

    @Override // pf2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        rx1 rx1Var = this.a;
        aVar = ((e) rx1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) rx1Var).actionBar;
        if (aVar2.D() || rx1Var.m8()) {
            return false;
        }
        z = ((e) rx1Var).inPreviewMode;
        return !z;
    }

    @Override // pf2
    public final CharacterStyle b0(wf2 wf2Var) {
        rx1 rx1Var;
        int i;
        if (wf2Var.getMessageObject() == null || (i = (rx1Var = this.a).Gc) == 0 || i != wf2Var.getMessageObject().i1() || rx1Var.Hc != 1) {
            return null;
        }
        return rx1Var.Ic;
    }

    @Override // pf2
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject != null) {
            int a = jz8.a(messageObject);
            boolean a2 = e1g.a(a, 7);
            rx1 rx1Var = this.a;
            if (a2) {
                x51.b0(rx1Var).Q(R.raw.e_hand_2, 36, jz8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                rx1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                wf2Var.X(true);
                return;
            }
            if (rx1Var.getParentActivity() != null) {
                if (rx1Var.G2 == null) {
                    int indexOfChild = rx1Var.q1.indexOfChild(rx1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ns5 D4 = rx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    rx1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<uf2> pollButtons = wf2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        uf2 uf2Var = pollButtons.get(i4);
                        float y = ((wf2Var.getY() + uf2Var.b) - an.M(4.0f)) - rx1Var.Y9;
                        rx1Var.J2 = an.M(13.3f) + uf2Var.a;
                        int h = xr1.h(6.0f, uf2Var.b, i3);
                        rx1Var.K2 = h;
                        if (y > 0.0f) {
                            i2 = rx1Var.J2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        rx1Var.E0.C0(0, (int) f, null);
                        rx1Var.I2 = wf2Var;
                        return;
                    }
                }
                rx1Var.Fc(wf2Var, i, i2, i3);
            }
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        rx1 rx1Var = this.a;
        eu1 eu1Var = rx1Var.e0;
        if (eu1Var != null) {
            CharSequence fieldText = eu1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String p = zfe.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(kl4.q(zfe.k(user, false), " "));
                spannableString.setSpan(new sce(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            rx1Var.e0.setFieldText(spannableStringBuilder);
            an.i3(new jw1(this, (byte) 8), 200L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pf2
    public final void c2(wf2 wf2Var, float f, float f2) {
        vh7 messageObject = wf2Var.getMessageObject();
        int i = messageObject.D;
        rx1 rx1Var = this.a;
        if (i != 16) {
            rx1Var.f6(wf2Var, true, false, f, f2, messageObject.U3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = rx1Var.f;
            if (user != null) {
                boolean V4 = messageObject.V4();
                TLRPC.UserFull userFull = rx1Var.z8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                lre.m(user, V4, i2, rx1Var.getParentActivity(), rx1Var.getMessagesController().c2(rx1Var.f.id), rx1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(rx1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(dm3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.i1();
        df dfVar = new df(3, null, rx1Var.getParentActivity());
        agd agdVar = new agd();
        agdVar.call = tL_inputGroupCallInviteMessage;
        agdVar.limit = rx1Var.getMessagesController().r4.N3.f();
        dfVar.setOnCancelListener(new xv0(this, rx1Var.getConnectionsManager().sendRequest(agdVar, new dq0((Object) this, (Object) dfVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        dfVar.r(600L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(wf2 wf2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        krd krdVar;
        TLRPC.User currentUser = wf2Var.getCurrentUser();
        rx1 rx1Var = this.a;
        rx1Var.getUserConfig().f();
        if (!an.G1(rx1Var.getParentActivity()) || (chat = rx1Var.e) == null || currentUser == null || yg2.V(chat)) {
            return;
        }
        boolean z4 = true;
        byte b = 0;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                z = false;
                b = 1;
            } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                z = channelParticipant.promoted_by == rx1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = channelParticipant.rank;
        } else {
            if (tLObject instanceof TLRPC.TL_chatChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) tLObject).channelParticipant;
                if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                    z2 = false;
                    b = 1;
                } else if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                    z2 = channelParticipant2.promoted_by == rx1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = rx1Var.getParentActivity();
                i = ((e) rx1Var).currentAccount;
                long j = -rx1Var.e.id;
                krdVar = ((e) rx1Var).resourceProvider;
                gnd.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, krdVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (yg2.T(rx1Var.e)) {
                    vyc vycVar = new vyc();
                    rx1Var.getMessagesController();
                    vycVar.channel = kq7.k1(rx1Var.e);
                    vycVar.participant = rx1Var.getMessagesController().n1(currentUser.id);
                    rx1Var.getConnectionsManager().sendRequestTyped(vycVar, new oc(b), new vi2((Object) this, (Object) wf2Var, (byte) 8));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == rx1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = ((TLRPC.ChatParticipant) tLObject).rank;
        }
        z3 = z;
        str2 = str;
        boolean z52 = z4;
        boolean z62 = b;
        Activity parentActivity2 = rx1Var.getParentActivity();
        i = ((e) rx1Var).currentAccount;
        long j2 = -rx1Var.e.id;
        krdVar = ((e) rx1Var).resourceProvider;
        gnd.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, krdVar);
    }

    @Override // pf2
    public final boolean d0() {
        boolean z;
        rx1 rx1Var = this.a;
        if (rx1Var.m8()) {
            return false;
        }
        z = ((e) rx1Var).inPreviewMode;
        return !z;
    }

    @Override // pf2
    public final void d2() {
        this.a.Y7();
    }

    public final void e(wf2 wf2Var, boolean z, boolean z2, boolean z3) {
        vh7 primaryMessageObject;
        int i;
        int i2;
        st1 st1Var;
        if (wf2Var == null || (primaryMessageObject = wf2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        rx1 rx1Var = this.a;
        pt1 pt1Var = rx1Var.E0;
        if (pt1Var != null && (st1Var = rx1Var.G0) != null && st1Var.y < 0) {
            for (int childCount = pt1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = rx1Var.E0.getChildAt(childCount);
                rx1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && a4g.d(childAt)) {
                    i2 = rx1Var.r7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && wf2Var.getCurrentMessagesGroup() == null) {
            st1 st1Var2 = rx1Var.G0;
            if (z3) {
                rx1Var.E0.getClass();
                st1Var2.h1(RecyclerView.U(wf2Var), wf2Var.getTop() - ((int) rx1Var.Y9), false);
            } else {
                st1Var2.g1(i, i2);
            }
        }
        rx1Var.g1 = z2;
        rx1Var.sd(primaryMessageObject, false);
        rx1Var.g1 = false;
    }

    @Override // pf2
    public final void e0(vh7 vh7Var) {
        if (vh7.X4(vh7Var.k)) {
            this.a.Pb(vh7Var, true);
        }
    }

    @Override // pf2
    public final void e2(wf2 wf2Var) {
        rx1 rx1Var = this.a;
        rx1Var.gb.k(wf2Var, rx1Var, true);
        rx1Var.E0.P0(false);
    }

    public final boolean f() {
        rx1 rx1Var = this.a;
        if (zfe.D(rx1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = rx1Var.e;
        if (chat != null) {
            return !yg2.T(chat) || rx1Var.e.megagroup;
        }
        return false;
    }

    @Override // pf2
    public final void f0(String str) {
        rx1 rx1Var = this.a;
        iu1 iu1Var = rx1Var.h1;
        if (iu1Var == null || iu1Var.getVisibility() != 0) {
            hu1 hu1Var = rx1Var.X;
            if ((hu1Var == null || hu1Var.getVisibility() != 0) && rx1Var.e0 != null && str != null && str.length() > 0) {
                rx1Var.e0.setFieldText("@" + str + " ");
                rx1Var.e0.u1();
            }
        }
    }

    @Override // pf2
    public final void f1(wf2 wf2Var, float f, float f2) {
        xi9 xi9Var;
        yi9 yi9Var = this.a.Ga;
        if (yi9Var == null || (xi9Var = (xi9) yi9Var.a.get(yi9.b(wf2Var))) == null) {
            return;
        }
        ti9[] ti9VarArr = xi9Var.x;
        RectF rectF = xi9Var.r;
        if (xi9Var.Q) {
            float f3 = (f - rectF.left) + xi9Var.Y;
            float f4 = (f2 - rectF.top) + xi9Var.Z;
            int b = (((float) (-an.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : x0h.b((int) Math.floor((f3 - (an.M(9.0f) - (an.M(11.0f) / 2.0f))) / an.M(53.0f)), 0, ti9VarArr.length - 1);
            if (xi9Var.V != b) {
                xi9Var.a.performHapticFeedback(3, 1);
                xi9Var.V = b;
                int i = 0;
                while (i < ti9VarArr.length) {
                    ti9 ti9Var = ti9VarArr[i];
                    boolean z = b == i;
                    if (ti9Var.p != z) {
                        ValueAnimator valueAnimator = ti9Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ti9Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(ti9Var.o, z ? 1.0f : 0.0f);
                        ti9Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        ti9Var.n.addUpdateListener(ti9Var);
                        ti9Var.n.setInterpolator(wi9.a);
                        ti9Var.n.start();
                    }
                    ti9 ti9Var2 = ti9VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (ti9Var2.m != z2) {
                        ValueAnimator valueAnimator2 = ti9Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        ti9Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ti9Var2.l, z2 ? 1.0f : 0.0f);
                        ti9Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        ti9Var2.k.addUpdateListener(ti9Var2);
                        ti9Var2.k.setInterpolator(wi9.a);
                        ti9Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(wf2 wf2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        xs1 xs1Var;
        xs1 xs1Var2;
        qi4 qi4Var;
        rx1 rx1Var = this.a;
        TLRPC.Chat chat2 = rx1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                kt1 kt1Var = rx1Var.t1;
                if (kt1Var != null && i == 0) {
                    kt1Var.e(false, false);
                    return;
                } else {
                    if (wf2Var.getMessageObject() != null) {
                        rx1Var.l(i, wf2Var.getMessageObject().i1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !rx1Var.u8()) {
                return;
            }
        } else {
            i2 = i;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i2 != 0) {
            bundle.putInt("message_id", i2);
        }
        r22 r22Var = rx1Var.g4;
        if (r22Var != null) {
            vh7 messageObject = wf2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.i1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = r22Var.r.getCurrentAccount();
                    String str = r22Var.y;
                    long E0 = vh7.E0(messageObject.k);
                    int i1 = messageObject.i1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = ni4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        qi4Var = null;
                    } else {
                        qi4Var = new qi4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        qi4Var.k = E0;
                        qi4Var.l = i1;
                    }
                    if (qi4Var != null) {
                        ti4 ti4Var = ni4.h;
                        bf bfVar = new bf(currentAccount, (Object) qi4Var, (byte) 25);
                        ti4Var.b = bundle;
                        ti4Var.c = bfVar;
                    }
                }
            }
        }
        if (z) {
            f31 f31Var = rx1Var.Kc;
            if (f31Var != null) {
                f31Var.a(true);
                rx1Var.Kc = null;
            }
            if (wf2Var != null && wf2Var.getMessageObject() != null) {
                xs1Var2 = new xs1(rx1Var, wf2Var.getMessageObject().i1(), wf2Var, (byte) 0);
                rx1Var.Kc = xs1Var2;
                if (rx1Var.getMessagesController().C(bundle, rx1Var, wf2Var.getMessageObject(), xs1Var2)) {
                    return;
                }
                rx1 rx1Var2 = new rx1(bundle);
                if (xs1Var2 == null || i2 == 0) {
                    rx1Var.presentFragment(rx1Var2);
                    return;
                }
                xs1 xs1Var3 = xs1Var2;
                an.i3(new tk7((Object) this, (Object) xs1Var3, (Object) chat, i2, (Object) rx1Var2, (byte) 9), 5000L);
                xs1Var3.d();
                return;
            }
            xs1Var = null;
            rx1Var.Kc = null;
        } else {
            xs1Var = null;
        }
        xs1Var2 = xs1Var;
        if (rx1Var.getMessagesController().C(bundle, rx1Var, wf2Var.getMessageObject(), xs1Var2)) {
        }
    }

    @Override // pf2
    public final void g0(wf2 wf2Var, int i) {
        boolean z = wf2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        rx1 rx1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) wf2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (rx1Var.q6 != j) {
                rx1Var.presentFragment(rx1.ra(j));
            } else {
                rx1Var.t1.e(false, false);
            }
        }
        if (wf2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            rx1Var.presentFragment(ProfileActivity.m3(((TLRPC.TL_messageMediaGiveawayResults) wf2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // pf2
    public final void g1(wf2 wf2Var) {
        tx8 tx8Var = this.a.Wd;
        if (tx8Var == null || tx8Var.n != wf2Var) {
            return;
        }
        tx8Var.x.getClass();
    }

    public final void h(wf2 wf2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, wf2Var.getMessageObject(), null)) {
                eVar.presentFragment(new rx1(bundle));
            }
        }
    }

    @Override // pf2
    public final boolean h1(wf2 wf2Var, final q9c q9cVar, final boolean z) {
        int i;
        int i2;
        boolean x3 = vh7.x3(wf2Var.getMessageObject().k);
        rx1 rx1Var = this.a;
        if (x3) {
            TLRPC.Message message = wf2Var.getMessageObject().k;
            long n = dm3.n(message != null ? message.from_id : null);
            x51 b0 = x51.b0(rx1Var);
            i2 = ((e) rx1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, an.X2(qo6.a0(null, null, 2131743534, dm3.k(i2, n)))).k(true);
            return false;
        }
        if (!wf2Var.getMessageObject().q()) {
            TLRPC.Message message2 = wf2Var.getMessageObject().k;
            long n2 = dm3.n(message2 != null ? message2.from_id : null);
            x51 b02 = x51.b0(rx1Var);
            i = ((e) rx1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, an.X2(qo6.a0(null, null, 2131743535, dm3.k(i, n2)))).k(true);
            return false;
        }
        if (!rx1Var.getUserConfig().p()) {
            x51.b0(rx1Var).Q(R.raw.star_premium_2, 36, an.S2(qo6.M0(2131743511, null), -1, 2, new jw1(this, (byte) 5), null)).k(true);
            return false;
        }
        final long M = yg2.M(rx1Var.e, rx1Var.y8, true);
        final wpa sendMessagesHelper = rx1Var.getSendMessagesHelper();
        final vh7 messageObject = wf2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(vh7.E0(messageObject.k)), Integer.valueOf(messageObject.i1()), Integer.valueOf(q9cVar.id));
        sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
        bcd bcdVar = new bcd();
        bcdVar.completed = new ArrayList<>();
        bcdVar.incompleted = new ArrayList<>();
        bcdVar.msg_id = messageObject.i1();
        bcdVar.peer = sendMessagesHelper.getMessagesController().n1(vh7.E0(messageObject.k));
        if (z) {
            bcdVar.completed.add(Integer.valueOf(q9cVar.id));
        } else {
            bcdVar.incompleted.add(Integer.valueOf(q9cVar.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(bcdVar, new RequestDelegate() { // from class: kna
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                wpa wpaVar = wpa.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final at7 messagesStorage = wpaVar.getMessagesStorage();
                    vh7 vh7Var = messageObject;
                    final long E0 = vh7.E0(vh7Var.k);
                    final int i1 = vh7Var.i1();
                    final int i3 = q9cVar.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    jv3 jv3Var = messagesStorage.a;
                    final long j = M;
                    jv3Var.b(new Runnable() { // from class: es7
                        /* JADX WARN: Removed duplicated region for block: B:104:0x01a7  */
                        /* JADX WARN: Removed duplicated region for block: B:106:0x01ac  */
                        /* JADX WARN: Removed duplicated region for block: B:31:0x01a0 A[ORIG_RETURN, RETURN] */
                        /* JADX WARN: Removed duplicated region for block: B:33:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:55:0x0168  */
                        /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:66:0x018b  */
                        /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:72:0x0197  */
                        /* JADX WARN: Removed duplicated region for block: B:74:0x019c  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            SQLitePreparedStatement sQLitePreparedStatement;
                            SQLiteCursor sQLiteCursor;
                            SQLitePreparedStatement sQLitePreparedStatement2;
                            SQLitePreparedStatement sQLitePreparedStatement3;
                            SQLiteCursor sQLiteCursor2;
                            SQLiteCursor queryFinalized;
                            NativeByteBuffer byteBufferValue;
                            NativeByteBuffer byteBufferValue2;
                            at7 at7Var = at7.this;
                            long j2 = E0;
                            int i4 = i1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = at7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            vh7.n6(at7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = at7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                vh7.E5(TLdeserialize);
                                                TLdeserialize.serializeToStream(nativeByteBuffer);
                                                sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                                                sQLitePreparedStatement.bindInteger(2, i4);
                                                sQLitePreparedStatement.bindLong(3, j2);
                                                sQLitePreparedStatement.step();
                                                sQLitePreparedStatement.dispose();
                                                nativeByteBuffer.reuse();
                                            } catch (Exception e2) {
                                                e = e2;
                                                sQLitePreparedStatement2 = sQLitePreparedStatement;
                                                sQLiteCursor = null;
                                                try {
                                                    mk4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (at7Var.v0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (at7Var.v0(5, j2)) {
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    sQLiteCursor3 = sQLiteCursor;
                                                    sQLitePreparedStatement = sQLitePreparedStatement2;
                                                    if (sQLiteCursor3 != null) {
                                                        sQLiteCursor3.dispose();
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                        sQLitePreparedStatement.dispose();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                if (sQLiteCursor3 != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        sQLiteCursor = null;
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        sQLiteCursor = null;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLitePreparedStatement2 = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    sQLiteCursor3 = sQLiteCursor;
                                    sQLitePreparedStatement = null;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                sQLiteCursor = null;
                                sQLitePreparedStatement2 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                sQLitePreparedStatement = null;
                            }
                            sQLitePreparedStatement3 = null;
                            try {
                                if (at7Var.v0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = at7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                            try {
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor3 = queryFinalized;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor3 = queryFinalized;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            mk4.g(e, true);
                                            if (sQLiteCursor3 != null) {
                                            }
                                            if (sQLitePreparedStatement3 == null) {
                                            }
                                            sQLitePreparedStatement3.dispose();
                                        } catch (Throwable th6) {
                                            th = th6;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            if (sQLiteCursor3 != null) {
                                            }
                                            if (sQLitePreparedStatement3 != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLiteCursor2 = sQLiteCursor;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        sQLiteCursor2 = sQLiteCursor;
                                    }
                                    if (queryFinalized.next() && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize2.readAttachPath(byteBufferValue, j3);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                            vh7.n6(at7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = at7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                                try {
                                                    executeFast.requery();
                                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(TLdeserialize2.getObjectSize());
                                                    TLdeserialize2.serializeToStream(nativeByteBuffer2);
                                                    executeFast.bindByteBuffer(1, nativeByteBuffer2);
                                                    executeFast.bindInteger(2, i4);
                                                    executeFast.bindLong(3, j2);
                                                    executeFast.step();
                                                    executeFast.dispose();
                                                    try {
                                                        nativeByteBuffer2.reuse();
                                                        sQLitePreparedStatement3 = null;
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 == null) {
                                                            return;
                                                        }
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        sQLitePreparedStatement3 = null;
                                                        mk4.g(e, true);
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 == null) {
                                                            return;
                                                        }
                                                        sQLitePreparedStatement3.dispose();
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        sQLitePreparedStatement3 = null;
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 != null) {
                                                            sQLitePreparedStatement3.dispose();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Exception e9) {
                                                    e = e9;
                                                    sQLitePreparedStatement3 = executeFast;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    sQLitePreparedStatement3 = executeFast;
                                                }
                                            } catch (Exception e10) {
                                                e = e10;
                                            }
                                            sQLitePreparedStatement3.dispose();
                                        }
                                    }
                                    sQLiteCursor3 = queryFinalized;
                                    if (sQLiteCursor3 != null) {
                                    }
                                    if (sQLitePreparedStatement3 == null) {
                                    }
                                    sQLitePreparedStatement3.dispose();
                                }
                            } catch (Throwable th10) {
                                th = th10;
                            }
                        }
                    });
                    wpaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                }
                an.h3(new ud4((Object) wpaVar, hash, z2, (byte) 4));
            }
        });
        return true;
    }

    @Override // pf2
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
        e(wf2Var, z, true, z2);
    }

    @Override // pf2
    public final boolean i() {
        return false;
    }

    @Override // pf2
    public final void i0(wf2 wf2Var) {
        vh7 messageObject = wf2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = qo6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = qo6.M0(2131746158, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        vh7.d(spannableStringBuilder, false);
        qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
        rx1 rx1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((nh7) arrayList.get(i)).l & 1) != 0) {
                    vh7 vh7Var = (vh7) currentMessagesGroup.d.get(i);
                    if (vh7Var != messageObject) {
                        int childCount = rx1Var.E0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = rx1Var.E0.getChildAt(i2);
                            if (childAt instanceof wf2) {
                                wf2 wf2Var2 = (wf2) childAt;
                                if (vh7Var.U(wf2Var2.getMessageObject())) {
                                    wf2Var = wf2Var2;
                                }
                            }
                        }
                        messageObject = vh7Var;
                    }
                } else {
                    i++;
                }
            }
        }
        rx1Var.Ac(messageObject, spannableStringBuilder, 1);
        wf2Var.a4(1, false, true);
    }

    @Override // pf2
    public final boolean i1() {
        rx1 rx1Var = this.a;
        return rx1Var.q1.getMeasuredWidth() > rx1Var.q1.getMeasuredHeight();
    }

    @Override // pf2
    public final boolean i2(int i) {
        boolean z;
        yw5 yw5Var;
        yw5 yw5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        rx1 rx1Var = this.a;
        z = ((e) rx1Var).inPreviewMode;
        if (!z || !rx1Var.sa) {
            return !b();
        }
        yw5Var = ((e) rx1Var).parentLayout;
        if (yw5Var != null) {
            yw5Var2 = ((e) rx1Var).parentLayout;
            ((ActionBarLayout) yw5Var2).p();
        }
        return true;
    }

    @Override // pf2
    public final void j() {
        org.telegram.messenger.a.t();
        boolean z = a41.a;
        org.telegram.messenger.a.q();
        g31.u(this.a.getParentActivity(), a41.g);
    }

    @Override // pf2
    public final boolean j1(vh7 vh7Var) {
        zv1 zv1Var;
        rx1 rx1Var = this.a;
        if (rx1Var.Pb != 0 && vh7Var.i1() == rx1Var.Pb && vh7.E0(vh7Var.k) == rx1Var.q6 && rx1Var.k4 == 0) {
            return true;
        }
        return (vh7.E0(vh7Var.k) == 1271266957 || ((zv1Var = rx1Var.H0) != null && zv1Var.R)) && rx1Var.k4 != 7;
    }

    @Override // pf2
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        hga hgaVar;
        ns5 ns5Var;
        r22 r22Var;
        boolean z;
        long j2;
        r22 r22Var2;
        if (vh7Var.e5() || vh7Var.r4()) {
            iga igaVar = this.a.Ia;
            if (igaVar == null || igaVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!vh7Var.a4()) {
                            x51.b0(this.a).w(R.drawable.tooltip_sound, qo6.M0(2131742959, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ia = new iga(this.a.getParentActivity());
                iga igaVar2 = this.a.Ia;
                bp1 Pb = !vh7Var.a4() ? this.a.Pb(vh7Var, true) : null;
                zi2 Ob = !vh7Var.a4() ? this.a.Ob(vh7Var) : null;
                Activity activity = igaVar2.a;
                gga ggaVar = igaVar2.c;
                igaVar2.c0 = Pb;
                igaVar2.d0 = Ob;
                hga hgaVar2 = igaVar2.R;
                if (hgaVar2 != null) {
                    ggaVar.removeView(hgaVar2);
                    igaVar2.R = null;
                }
                igaVar2.S = wf2Var;
                vh7 messageObject = wf2Var.getMessageObject();
                igaVar2.Q = messageObject;
                igaVar2.W = messageObject != null && messageObject.s4();
                wf2 wf2Var2 = igaVar2.S;
                igaVar2.P = wf2Var2 != null ? wf2Var2.getResourcesProvider() : null;
                if (igaVar2.S != null) {
                    igaVar2.Y = 0.0f;
                    igaVar2.Z = wf2Var.h;
                    if (wf2Var.getParent() instanceof View) {
                        View view = (View) wf2Var.getParent();
                        igaVar2.Y = view.getY() + igaVar2.Y;
                        igaVar2.Z = view.getY() + igaVar2.Z;
                    }
                    int width = igaVar2.S.getWidth();
                    int height = igaVar2.S.getHeight();
                    if (igaVar2.W) {
                        height = Math.min(an.M(360.0f), Math.min(width, an.q.y));
                    }
                    igaVar2.O = height - igaVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / an.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = ggaVar;
                    hga hgaVar3 = new hga(igaVar2, igaVar2.getContext(), mfe.w0, igaVar2.S.getResourcesProvider(), width, i2);
                    igaVar2.R = hgaVar3;
                    igaVar2.S.u0(hgaVar3);
                    igaVar2.R.t0(igaVar2.S);
                    igaVar2.R.setDelegate(new ihh((byte) 26));
                    hga hgaVar4 = igaVar2.R;
                    vh7 vh7Var2 = igaVar2.Q;
                    qh7 currentMessagesGroup = igaVar2.S.getCurrentMessagesGroup();
                    wf2 wf2Var3 = igaVar2.S;
                    hgaVar4.N3(vh7Var2, currentMessagesGroup, wf2Var3.I, wf2Var3.H, false, false);
                    if (!igaVar2.W) {
                        g70 g70Var = new g70();
                        igaVar2.a0 = g70Var;
                        hga hgaVar5 = igaVar2.R;
                        g70Var.i = hgaVar5;
                        hgaVar5.gd = g70Var;
                        if (hgaVar5.getSeekBarWaveform() != null) {
                            yga seekBarWaveform = igaVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = igaVar2.s;
                            wf2 wf2Var4 = seekBarWaveform.n;
                            if (wf2Var4 != null) {
                                wf2Var4.invalidate();
                            }
                        }
                    }
                    igaVar2.L = false;
                    viewGroup.addView(igaVar2.R, new FrameLayout.LayoutParams(igaVar2.S.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = ggaVar;
                    i = 360;
                }
                TextureView textureView = igaVar2.T;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    igaVar2.T = null;
                }
                if (igaVar2.W) {
                    igaVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    igaVar2.T = textureView2;
                    viewGroup.addView(textureView2, 0, tzg.c(i, i));
                }
                rle rleVar = MediaController.x().m0;
                if (rleVar != null) {
                    rleVar.f0();
                }
                rle rleVar2 = igaVar2.x;
                if (rleVar2 != null) {
                    rleVar2.f0();
                    igaVar2.x.l0();
                    igaVar2.x = null;
                }
                wf2 wf2Var5 = igaVar2.S;
                if (wf2Var5 != null && wf2Var5.getMessageObject() != null) {
                    hk4.I(igaVar2.S.getMessageObject().K1);
                    File L = hk4.L(igaVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        hk4.I(igaVar2.S.getMessageObject().K1);
                        L = hk4.P(igaVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && igaVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(igaVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        igaVar2.x = new rle();
                        d5a h = igaVar2.W ? d5a.h(igaVar2.S.getMessageObject(), L) : null;
                        igaVar2.X = h;
                        if (h != null) {
                            igaVar2.x.A0(Collections.singletonList(h));
                        }
                        rle rleVar3 = igaVar2.x;
                        rleVar3.N = new c89(igaVar2, (byte) 12);
                        if (igaVar2.a0 != null) {
                            rleVar3.O = new g9a(igaVar2, (byte) 2);
                        }
                        if (igaVar2.W) {
                            rleVar3.z0(igaVar2.T);
                        }
                        igaVar2.x.i0(Uri.fromFile(L), "other");
                        igaVar2.x.g0();
                        sz3 sz3Var = igaVar2.I;
                        if (sz3Var != null) {
                            sz3Var.s = igaVar2.x;
                            sz3Var.a();
                        }
                    }
                    rx1 rx1Var = this.a;
                    rx1Var.showDialog(rx1Var.Ia);
                    return false;
                }
                ns5 ns5Var2 = igaVar2.y;
                if (ns5Var2 != null) {
                    viewGroup.removeView(ns5Var2);
                    igaVar2.y = null;
                }
                vh7 vh7Var3 = igaVar2.Q;
                boolean z2 = vh7Var3 != null && vh7Var3.a4();
                vh7 vh7Var4 = igaVar2.Q;
                if (vh7Var4 != null && vh7.E0(vh7Var4.k) != mfe.h(igaVar2.Q.K1).e()) {
                    ns5 ns5Var3 = new ns5(activity, 3);
                    igaVar2.y = ns5Var3;
                    ns5Var3.r(true);
                    if (z2) {
                        long E0 = vh7.E0(igaVar2.Q.k);
                        vh7 vh7Var5 = igaVar2.Q;
                        String str = "";
                        if (E0 > j) {
                            TLRPC.User b2 = kq7.w1(vh7Var5.K1).b2(Long.valueOf(E0));
                            if (b2 != null) {
                                str = zfe.k(b2, true);
                            }
                        } else {
                            TLRPC.Chat O0 = kq7.w1(vh7Var5.K1).O0(Long.valueOf(-E0));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        igaVar2.y.v(an.X2(qo6.a0(null, null, igaVar2.W ? 2131743039 : 2131742960, str)));
                    } else {
                        igaVar2.y.v(an.X2(qo6.M0(igaVar2.W ? 2131743040 : 2131742961, null)));
                    }
                    igaVar2.y.s(12.0f);
                    igaVar2.y.setPadding(an.M((z2 || igaVar2.S.I) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = igaVar2.W;
                    ns5 ns5Var4 = igaVar2.y;
                    if (z3) {
                        ns5Var4.q(0.5f, 0.0f);
                        ns5Var = igaVar2.y;
                        ns5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ns5Var4.q(0.0f, an.M(34.0f));
                        ns5Var = igaVar2.y;
                        ns5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ns5Var.x(14.0f);
                    ns5 ns5Var5 = igaVar2.y;
                    ns5Var5.h = ns5.a(ns5Var5.getText(), igaVar2.y.getTextPaint());
                    boolean z4 = igaVar2.W;
                    ns5 ns5Var6 = igaVar2.y;
                    wf2 wf2Var6 = igaVar2.S;
                    if (z4) {
                        viewGroup.addView(ns5Var6, tzg.d((int) ((wf2Var6.getWidth() / an.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((igaVar2.S.getHeight() + igaVar2.O) / an.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(ns5Var6, tzg.d((int) ((wf2Var6.getWidth() / an.p) * 0.6f), 150.0f, 17, ((((igaVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + igaVar2.S.getBoundsLeft()) / an.p) + 1.0f, ((-75.0f) - ((igaVar2.S.getHeight() / an.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    igaVar2.y.y();
                }
                TextView textView = igaVar2.H;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    igaVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                igaVar2.H = textView2;
                textView2.setTextColor(-1);
                igaVar2.H.setTypeface(an.o());
                boolean o = ord.I.o();
                TextView textView3 = igaVar2.H;
                if (o) {
                    textView3.setBackground(ord.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(ord.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                igaVar2.H.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(6.0f));
                m6h.a(igaVar2.H);
                igaVar2.H.setText(qo6.M0(z2 ? 2131742965 : 2131742962, null));
                igaVar2.H.setOnClickListener(new dga(igaVar2, (byte) 1));
                viewGroup.addView(igaVar2.H, tzg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (hgaVar = igaVar2.R) != null && hgaVar.getMessageObject() != null && igaVar2.R.getMessageObject().k != null) {
                    igaVar2.R.getMessageObject().k.media_unread = false;
                    igaVar2.R.invalidate();
                }
                rx1 rx1Var2 = this.a;
                rx1Var2.showDialog(rx1Var2.Ia);
                return false;
            }
        } else {
            if (vh7.d5(vh7Var.k) || vh7Var.s4()) {
                if (wf2Var.R2()) {
                    float voiceHeaderTop = wf2Var.getVoiceHeaderTop() + wf2Var.getY();
                    rx1 rx1Var3 = this.a;
                    if (voiceHeaderTop >= rx1Var3.Y9) {
                        rx1Var3.ga = vh7Var.i1();
                        this.a.ha = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(vh7Var);
                if (!Q) {
                    this.a.ga = 0;
                }
                MediaController.x().q0(Q ? this.a.p6(vh7Var, false) : null, false);
                if (Q && (r22Var = this.a.g4) != null) {
                    r22Var.a(vh7Var, "open_media", ni4.f(vh7Var), null, true);
                }
                return Q;
            }
            if (vh7Var.U3()) {
                MediaController x = MediaController.x();
                ArrayList G = this.a.H0.G();
                rx1 rx1Var4 = this.a;
                long j3 = rx1Var4.i7;
                boolean z5 = !rx1Var4.H0.R;
                if (rx1Var4.B4) {
                    long c = rx1Var4.c();
                    z = z5;
                    j2 = c;
                } else {
                    z = z5;
                    j2 = 0;
                }
                boolean m0 = x.m0(G, vh7Var, j3, z, null, j2);
                if (m0 && (r22Var2 = this.a.g4) != null) {
                    r22Var2.a(vh7Var, "open_media", ni4.f(vh7Var), null, true);
                }
                return m0;
            }
        }
        return false;
    }

    public final void k(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // pf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k0(wf2 wf2Var, boolean z) {
        vh7 messageObject;
        qh7 currentMessagesGroup = wf2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (vh7) arrayList.get(0);
                if (messageObject != null) {
                    rx1 rx1Var = this.a;
                    boolean z2 = !rx1Var.zd && messageObject.i1() == rx1Var.yd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - rx1Var.Ad > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = wf2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // pf2
    public final boolean k1(wf2 wf2Var, int i) {
        rx1 rx1Var = this.a;
        return rx1Var.Gc != 0 && wf2Var.getMessageObject() != null && rx1Var.Gc == wf2Var.getMessageObject().i1() && rx1Var.Hc == i;
    }

    @Override // pf2
    public final void k2() {
        rx1 rx1Var = this.a;
        if (!rx1Var.getUserConfig().p()) {
            x51.b0(rx1Var).Q(R.raw.star_premium_2, 36, an.S2(qo6.H(',', "UnlockSimilarChannelsPremium", rx1Var.getMessagesController().r4.i2.f()), -1, 0, new jw1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", rx1Var.q6);
        bundle.putInt("start_from", 10);
        rx1Var.presentFragment(new xz6(bundle, rx1Var.t1.getSharedMediaPreloader()));
    }

    public final void l(TLRPC.User user, boolean z) {
        int i;
        int i2;
        int i3;
        if (user != null) {
            long j = user.id;
            if (j != 489000) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                int i4 = 0;
                if (userProfilePhoto == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                    z = false;
                }
                rx1 rx1Var = this.a;
                TLRPC.User user2 = rx1Var.f;
                if (user2 != null && user2.id == j && rx1Var.k4 == 0 && rx1Var.t1 != null) {
                    i3 = ((e) rx1Var).currentAccount;
                    if (iu0.n0(i3, user.id) != null) {
                        rx1Var.t1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) rx1Var).currentAccount;
                    iu0 n0 = iu0.n0(i, user.id);
                    if (n0 != null) {
                        rx1Var.presentFragment(n0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = rx1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.V3(i4);
                Activity parentActivity = rx1Var.getParentActivity();
                i2 = ((e) rx1Var).classGuid;
                an.l3(parentActivity, i2);
                rx1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // pf2
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        rx1 rx1Var = this.a;
        if (rx1Var.l8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) erc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) erc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (rx1Var.getParentActivity() != null) {
            if (rx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || erc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        rx1Var.za(null, tL_inlineButtonTypeUrl.url, true, wf2Var, wf2Var.getMessageObject());
                        try {
                            wf2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                d01 d01Var = new d01(1, (krd) rx1Var.Na, (Context) rx1Var.getParentActivity(), false);
                d01Var.D();
                d01Var.R = str;
                d01Var.S = false;
                d01Var.T = true;
                CharSequence[] charSequenceArr = {qo6.M0(2131751690, null)};
                ij ijVar = new ij((Object) rx1Var, (Object) str, (byte) 3);
                d01Var.O = charSequenceArr;
                d01Var.N = ijVar;
                rx1Var.showDialog(d01Var);
            }
        }
    }

    @Override // pf2
    public final void l1(wf2 wf2Var, boolean z) {
        e(wf2Var, z, false, false);
    }

    @Override // pf2
    public final rpd l2() {
        return this.a.D9;
    }

    @Override // pf2
    public final void m1(sh7 sh7Var) {
        StaticLayout staticLayout = sh7Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = sh7Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new ro2(sh7Var.O, charSequence, false), 0, spannableString.length(), 33);
        an.g(spannableString);
        x51.b0(this.a).i(qo6.M0(2131751945, null)).j();
    }

    @Override // pf2
    public final void m2(wf2 wf2Var) {
        this.a.Wa(wf2Var);
    }

    @Override // pf2
    public final void n(wf2 wf2Var) {
        rx1 rx1Var = this.a;
        rx1Var.getNotificationCenter().k(e38.t3, Long.valueOf(rx1Var.q6), wf2Var);
    }

    @Override // pf2
    public final void n0(wf2 wf2Var, int i, int i2) {
        vh7 messageObject;
        c3c V0;
        String str;
        rx1 rx1Var = this.a;
        ns5 ns5Var = rx1Var.T1;
        if (ns5Var != null) {
            ns5Var.f(true);
        }
        if (rx1Var.getParentActivity() == null || (messageObject = wf2Var.getMessageObject()) == null || (V0 = messageObject.V0()) == null || V0.country == null) {
            return;
        }
        try {
            str = new Locale("", V0.country).getDisplayCountry(qo6.D0().y);
        } catch (Exception e) {
            mk4.g(e, true);
            str = V0.country;
        }
        ns5 ns5Var2 = new ns5(rx1Var.getParentActivity(), 3);
        ns5Var2.r(true);
        ns5Var2.O = Layout.Alignment.ALIGN_NORMAL;
        ns5Var2.d = -1L;
        ns5Var2.a0 = true;
        ns5Var2.e = true;
        ns5Var2.s(12.0f);
        rx1Var.T1 = ns5Var2;
        ns5Var2.u0 = new xk1(this, ns5Var2, (byte) 23);
        ns5Var2.v(an.X2(qo6.a0(null, null, 2131750771, str)));
        rx1Var.T1.l(rx1Var.P, null);
        rx1Var.q1.addView(rx1Var.T1, tzg.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        rx1Var.q1.post(new us1((Object) this, (Object) wf2Var, i2, i, (byte) 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pf2
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        qe0 qe0Var;
        int i6;
        int i7;
        iu1 iu1Var;
        hu1 hu1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(yg2.K(chat, false));
        rx1 rx1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || rx1Var.e == null || ((iu1Var = rx1Var.h1) != null && iu1Var.getVisibility() == 0) || ((hu1Var = rx1Var.X) != null && hu1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = rx1Var.e;
        int i9 = (chat2 == null || !(rx1Var.w4 == 0 || rx1Var.B4) || (yg2.T(chat2) && !rx1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = rx1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || rx1Var.u8()) ? 1 : 0;
        we0[] we0VarArr = new we0[i10 + 1 + i8 + i9];
        we0VarArr[0] = we0.d;
        if (i10 != 0) {
            we0VarArr[1] = chat.broadcast ? we0.e : we0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            we0VarArr[i] = we0.n;
            i++;
        }
        if (i9 != 0) {
            we0VarArr[i] = we0.r;
        }
        TLRPC.ChatFull P0 = rx1Var.getMessagesController().P0(chat.id);
        if (P0 != null) {
            qe0Var = qe0.a(chat, P0, we0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) rx1Var).classGuid;
            oz5 m = oz5.m(mfe.w0, 0, chat);
            oz5 m2 = oz5.m(mfe.w0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            qe0Var = new qe0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, we0VarArr, new pe0(i2, e38.V, chat));
        }
        if (mq4.h(qe0Var)) {
            mq4.p().H((ViewGroup) rx1Var.fragmentView, rx1Var.Na, qe0Var, new dg((Object) this, (Object) chat, (Object) wf2Var, (byte) 16));
            return true;
        }
        y66 K = y66.K(rx1Var, wf2Var);
        K.b(R.drawable.msg_openprofile, qo6.M0(2131747351, str), new mw1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747376;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747364;
        }
        K.l(i6, qo6.M0(i7, str), new dr1(this, wf2Var, chat, (byte) 5), i3);
        K.l(R.drawable.msg_mention, qo6.M0(2131748248, str), new mw1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, qo6.M0(2131753712, str), new mw1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -an.M(48.0f));
        K.c0();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x066a, code lost:
    
        if (r0.exists() == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x072d, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L203;
     */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0772 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    @Override // pf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0(wf2 wf2Var, float f, float f2, boolean z) {
        r22 r22Var;
        int i;
        vh7 vh7Var;
        boolean z2;
        vh7 vh7Var2;
        long j;
        long j2;
        long j3;
        File file;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        vh7 messageObject = wf2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = dm3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.i1();
            storyItem.messageType = 2;
            dqb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, vpb.a(this.a.E0));
            return;
        }
        byte b = 1;
        if (vh7.X4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (cx3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.y4()) {
            this.a.f6(wf2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.z4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            an.L0(str, false);
            if (this.a.Ea(str, wf2Var, null, messageObject.i1(), 2)) {
                return;
            }
            f31 f31Var = this.a.Kc;
            if (f31Var != null) {
                f31Var.a(true);
            }
            this.a.Kc = wf2Var.getMessageObject() != null ? new uw1(this, wf2Var, b2) : null;
            g31.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.Kc, null, false, true, false, false);
            return;
        }
        byte b3 = 13;
        if (messageObject.f3()) {
            lw1 lw1Var = new lw1(this, messageObject, b);
            TLRPC.MessageMedia r1 = vh7.r1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(r1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(r1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                lw1Var.run();
                return;
            }
            kq7 messagesController = this.a.getMessagesController();
            vo7 vo7Var = new vo7(this, messageObject, lw1Var, b3);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.u5;
            if (emojiGameInfo != null) {
                vo7Var.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.t5;
            if (arrayList != null) {
                arrayList.add(vo7Var);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.t5 = arrayList2;
            arrayList2.add(vo7Var);
            messagesController.getConnectionsManager().sendRequestTyped(new a6d(), new oc(b2), new ol7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.Q2() && (!messageObject.P2() || (this.a.gb.e.containsKey(t24.p(vh7.V(messageObject.I0()))) && this.a.f != null))) || messageObject.h4()) {
            this.a.tb(wf2Var);
            rx1 rx1Var = this.a;
            rx1Var.gb.k(wf2Var, rx1Var, true);
            this.a.E0.P0(false);
            return;
        }
        byte b4 = 6;
        if (messageObject.A5()) {
            bp1 Pb = this.a.Pb(messageObject, false);
            zi2 Ob = this.a.Ob(messageObject);
            wf2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = mfe.w0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.i1 = new zca(parentActivity, null);
                af6 af6Var = new af6((byte) 19, parentActivity, d);
                d.d = af6Var;
                af6Var.setBackgroundDrawable(d.n0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new pga(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, tzg.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new uy0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.N0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                n40 n40Var = new n40(b4, parentActivity, d);
                d.J = n40Var;
                n40Var.setTitleColor(-1);
                d.J.setSubtitleColor(-1);
                d.J.setBackgroundColor(2130706432);
                d.J.setOccupyStatusBar(true);
                d.J.K(1090519039, false);
                d.J.L(-1, false);
                d.J.setBackButtonImage(R.drawable.ic_ab_back);
                d.J.setTitleRightMargin(an.M(70.0f));
                d.e.addView(d.J, tzg.c(-2.0f, -1));
                d.J.setActionBarMenuOnItemClick(new q49(d, (byte) 13));
                ns5 ns5Var = new ns5(parentActivity, 1);
                d.r = ns5Var;
                ns5Var.p(1.0f, -26.0f);
                d.r.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                d.e.addView(d.r, tzg.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                aga agaVar = new aga(d, parentActivity);
                d.n = agaVar;
                d.e.addView(agaVar, tzg.d(e38.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                qs8 qs8Var = new qs8((Object) d, (byte) 12);
                d.W = new bga(d, parentActivity);
                View view2 = new View(parentActivity);
                d.V = view2;
                view2.setBackgroundColor(2130706432);
                d.W.addView(d.V, tzg.e(-1, -1, e38.D1));
                i5b i5bVar = new i5b(d.e.getContext());
                d.U = i5bVar;
                i5bVar.setTextColor(-1);
                d.U.setGravity(53);
                d.U.setTextSize(14);
                d.U.setImportantForAccessibility(2);
                d.W.addView(d.U, tzg.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                u79 u79Var = new u79((byte) 4, parentActivity, d);
                d.T = u79Var;
                ame ameVar = new ame(u79Var);
                d.S = ameVar;
                ameVar.z = an.M(2.0f);
                ame ameVar2 = d.S;
                ameVar2.k = 872415231;
                ameVar2.l = 872415231;
                ameVar2.m = -1;
                ameVar2.n = -1;
                ameVar2.A = 1509949439;
                ameVar2.j = qs8Var;
                d.W.addView(d.T);
                d.e.addView(d.W, tzg.e(-1, 48, 80));
                cs8 cs8Var = new cs8(null, new ua3(), (byte) 1);
                d.a0 = cs8Var;
                cs8Var.j0 = true;
                cs8Var.h0 = false;
                qt8 qt8Var = new qt8(d.e.getContext());
                d.b0 = qt8Var;
                qt8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: wfa
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new pt8(parentActivity, secretMediaViewer.c0, secretMediaViewer.a0, new js0(secretMediaViewer, (byte) 3), new vfa());
                    }
                });
                d.b0.setVisibility(4);
                if (!d.y1) {
                    d.y1 = true;
                    d.b0.setLayerType(2, null);
                    d.b0.getCurrentView().setLayerType(2, null);
                    d.b0.getNextView().setLayerType(2, null);
                }
                ImageView imageView = new ImageView(parentActivity);
                d.X = imageView;
                imageView.setBackground(ord.I(an.M(64.0f), 1711276032));
                hw8 hw8Var = new hw8(28);
                d.Y = hw8Var;
                hw8Var.setCallback(d.X);
                d.X.setImageDrawable(d.Y);
                d.X.setScaleType(ImageView.ScaleType.CENTER);
                d.X.setScaleX(0.6f);
                d.X.setScaleY(0.6f);
                d.X.setAlpha(0.0f);
                d.X.setPivotX(an.M(32.0f));
                d.X.setPivotY(an.M(32.0f));
                d.e.addView(d.X, tzg.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                an.j2();
                imageReceiver.o0(d.e);
                imageReceiver.Y0 = true;
                bqd m = d.a0.m(d.d.getContext());
                an.F2(m);
                d.e.addView(m);
                d.a0.Q(d.e);
                d.a0.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.pb, Pb, Ob);
            return;
        }
        if (vh7.R2(messageObject.I0()) && vh7.m1(messageObject.I0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(vh7.m1(messageObject.I0()));
            rx1 rx1Var2 = this.a;
            i54 i54Var = new i54(rx1Var2, rx1Var2.getParentActivity(), this.a.Na, arrayList3);
            boolean g8 = this.a.g8();
            i54Var.j0 = g8;
            i54Var.h = g8;
            this.a.showDialog(i54Var);
            return;
        }
        if (vh7.n1(messageObject.k) != null) {
            bob bobVar = new bob(this.a.getParentActivity(), this.a, vh7.n1(messageObject.k), null, (this.a.h1.getVisibility() == 0 || !((chat = this.a.e) == null || yg2.t(chat))) ? null : this.a.e0, this.a.Na);
            boolean g82 = this.a.g8();
            bobVar.j0 = g82;
            bobVar.h = g82;
            this.a.showDialog(bobVar);
            return;
        }
        if (vh7.X4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.m5()) || vh7.F3(messageObject.k))) {
            if (messageObject.C4()) {
                if (vh7.F3(messageObject.k) || vh7.d4(messageObject.k)) {
                    this.a.ja(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        f31 f31Var2 = this.a.Kc;
                        if (f31Var2 != null) {
                            f31Var2.a(true);
                        }
                        this.a.Kc = wf2Var.getMessageObject() == null ? null : new uw1(this, wf2Var, b);
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        rx1 rx1Var3 = this.a;
                        g31.t(parentActivity2, parse, true, false, false, rx1Var3.Kc, null, false, rx1Var3.getMessagesController().r4.R2.f, false, false);
                        return;
                    }
                    return;
                }
                if (vh7.X4(messageObject.k)) {
                    this.a.ja(messageObject, true, false);
                }
            }
            if (messageObject.P0() > 0.0d && messageObject.o2() > 0 && !messageObject.r3) {
                messageObject.c0 = (float) (messageObject.o2() / messageObject.P0());
            }
            if (!this.a.Ha(wf2Var, messageObject) || (r22Var = this.a.g4) == null) {
                return;
            }
            r22Var.a(messageObject, "open_media", ni4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Pb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    hk4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = hk4.P(message3, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity3 = this.a.getParentActivity();
                    org.telegram.messenger.a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity3, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                this.a.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception e) {
                mk4.g(e, true);
                this.a.L4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (an.L1(this.a)) {
                boolean O3 = messageObject.O3();
                rx1 rx1Var4 = this.a;
                if (!O3) {
                    xp6 xp6Var = new xp6(rx1Var4.h != null ? 0 : 3);
                    xp6Var.P0 = this.a;
                    xp6Var.O0(messageObject);
                    this.a.presentFragment(xp6Var);
                    return;
                }
                TLRPC.Chat chat2 = rx1Var4.e;
                if (chat2 != null && !yg2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                xp6 xp6Var2 = new xp6(i4);
                xp6Var2.P0 = this.a;
                xp6Var2.O0(messageObject);
                this.a.presentFragment(xp6Var2);
                return;
            }
            return;
        }
        if (i6 != 9 && i6 != 0) {
            return;
        }
        if (messageObject.M0().toLowerCase().endsWith("attheme")) {
            String str3 = messageObject.k.attachPath;
            if (str3 != null && str3.length() != 0) {
                file = new File(messageObject.k.attachPath);
            }
            file = null;
            if (file == null) {
                hk4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                File P = hk4.P(message4, false, true);
                if (P.exists()) {
                    file = P;
                }
            }
            nrd r = ord.r(file, messageObject.M0(), null, true);
            rx1 rx1Var5 = this.a;
            if (r != null) {
                rx1Var5.presentFragment(new jud(r));
                return;
            }
            rx1Var5.S4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer s0 = PhotoViewer.s0();
            rx1 rx1Var6 = this.a;
            s0.U1(null, rx1Var6, rx1Var6.Na);
            PhotoViewer s02 = PhotoViewer.s0();
            rx1 rx1Var7 = this.a;
            if (messageObject.D != 0) {
                j = rx1Var7.q6;
                j2 = rx1Var7.i7;
                j3 = rx1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            vh7Var = messageObject;
            s02.m1(vh7Var, rx1Var7, j, j2, j3, this.a.pb);
            z2 = true;
        } else {
            vh7Var = messageObject;
            z2 = false;
        }
        Pattern pattern = uy6.a;
        String U0 = vh7Var.U0();
        if (!"md".equalsIgnoreCase(U0) && !"mkd".equalsIgnoreCase(U0) && !"mdwn".equalsIgnoreCase(U0) && !"mkdn".equalsIgnoreCase(U0) && !"mdown".equalsIgnoreCase(U0) && !"markdown".equalsIgnoreCase(U0)) {
            String x1 = vh7Var.x1();
            if (x1 != null) {
                String lowerCase = x1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!uy6.g(vh7Var)) {
                vh7Var2 = vh7Var;
                if (z2) {
                    try {
                        an.v2(vh7Var2, this.a.getParentActivity(), this.a.Na, false);
                        return;
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                        this.a.L4(vh7Var2);
                        return;
                    }
                }
                return;
            }
        }
        vh7Var2 = vh7Var;
        rx1 rx1Var8 = this.a;
        if (rx1Var8.getParentActivity() != null) {
            df dfVar = new df(3, rx1Var8.Na, rx1Var8.getParentActivity());
            dfVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            dfVar.setOnCancelListener(new wq1(zArr, (byte) 0));
            dfVar.r(150L);
            new Thread(new xq1(rx1Var8, vh7Var2, dfVar, zArr, (byte) 0)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // pf2
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Document document;
        int i3;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        int i4;
        TLRPC.Document document3;
        int i5;
        int i6;
        int i7;
        long j;
        long j2;
        long j3;
        int i8;
        krd krdVar;
        krd krdVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        vh7 messageObject = wf2Var.getMessageObject();
        TLRPC.MessageMedia q1 = vh7.q1(messageObject);
        if (messageMedia == null || messageObject == null || !(q1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            v1(wf2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        rx1 rx1Var = this.a;
        if (geoPoint != null) {
            if (an.L1(rx1Var)) {
                yw1 yw1Var = new yw1(3);
                krdVar2 = ((e) rx1Var).resourceProvider;
                yw1Var.setResourceProvider(krdVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = rx1Var.getMessagesController().C1(rx1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                yw1Var.Y0 = false;
                yw1Var.O0(new vh7(mfe.w0, tL_message, false, false));
                rx1Var.presentFragment(yw1Var);
                return;
            }
            return;
        }
        if (vh7.X2(messageMedia.document)) {
            h13.e().m(rx1Var.getParentActivity());
            h13.e().l(new zw1(this, tL_messageMediaPoll, pollAnswer, wf2Var));
            h13 e = h13.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = vh7.R2(document4) ? 2 : 0;
            vh7 messageObject2 = wf2Var.getMessageObject();
            krdVar = ((e) rx1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, krdVar, e38.d3);
            return;
        }
        if (vh7.V3(messageMedia.document)) {
            vh7 vh7Var = MediaController.x().y0;
            if (MediaController.x().H(messageObject) && vh7Var != null) {
                if (vh7Var.m0 == (i == -3)) {
                    if (MediaController.x().G()) {
                        MediaController.x().Q(vh7Var);
                        return;
                    } else {
                        MediaController.x().P(vh7Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message V5 = rx1.V5(message);
            V5.media = messageMedia;
            V5.attachPath = ey8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) rx1Var).currentAccount;
            vh7 vh7Var2 = new vh7(i8, V5, false, true);
            vh7Var2.m0 = i == -3;
            arrayList.add(vh7Var2);
            if (MediaController.x().H(messageObject)) {
                MediaController.x().l(false, true, false, false);
            }
            MediaController.x().m0(arrayList, vh7Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !vh7.W4(document5)) {
            i6 = ((e) rx1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            ll4 ll4Var = new ll4(i6, messageObject, document6, ey8.c(i, messageObject.k));
            if (ll4Var.g) {
                hk4.I(i6).g(document6);
                ll4Var.a();
                wf2Var.W();
                return;
            }
            if (!ll4Var.f) {
                hk4.I(i6).a0(document6, messageObject, 2, 0);
                ll4Var.a();
                wf2Var.W();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message V52 = rx1.V5(message2);
            V52.media = messageMedia;
            V52.attachPath = ey8.c(i, message2);
            i7 = ((e) rx1Var).currentAccount;
            ax1 ax1Var = new ax1(i7, V52, false, true);
            if (!vh7.y(messageMedia.document)) {
                try {
                    an.v2(ax1Var, rx1Var.getParentActivity(), rx1Var.Na, false);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    rx1Var.L4(ax1Var);
                    return;
                }
            }
            PhotoViewer.s0().U1(null, rx1Var, rx1Var.Na);
            PhotoViewer s0 = PhotoViewer.s0();
            if (ax1Var.D != 0) {
                j = rx1Var.q6;
                j2 = rx1Var.i7;
                j3 = rx1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            s0.m1(ax1Var, rx1Var, j, j2, j3, rx1Var.pb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || vh7.W4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message V53 = rx1.V5(message3);
            V53.media = messageMedia3;
            V53.attachPath = ey8.c(-2, message3);
            i5 = ((e) rx1Var).currentAccount;
            arrayList3.add(new rw1(i5, V53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || vh7.W4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message V54 = rx1.V5(message3);
            V54.media = messageMedia2;
            V54.attachPath = ey8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            V54.message = pollResults2.solution;
            V54.entities = pollResults2.solution_entities;
            i4 = ((e) rx1Var).currentAccount;
            arrayList3.add(new sw1(i4, V54, false, true));
            arrayList2.add(-3);
        }
        fxd.b(tL_messageMediaPoll.poll, rx1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || vh7.W4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message V55 = rx1.V5(message3);
                V55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                V55.message = tL_textWithEntities2.text;
                V55.entities = tL_textWithEntities2.entities;
                V55.attachPath = ey8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) rx1Var).currentAccount;
                arrayList3.add(new tw1(i3, V55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.s0().U1(null, rx1Var, rx1Var.Na);
        PhotoViewer.s0().o1(arrayList3, i10, rx1Var.a(), 0L, 0L, rx1Var.qb);
    }

    @Override // pf2
    public final void q0() {
        wf2 wf2Var;
        vh7 messageObject;
        fo l;
        rx1 rx1Var = this.a;
        if (rx1Var.E3 || pxa.u0 || rx1Var.E0 == null || rx1Var.getParentActivity() == null || rx1Var.fragmentView == null) {
            return;
        }
        ns5 ns5Var = rx1Var.M2;
        if (ns5Var == null) {
            int indexOfChild = rx1Var.q1.indexOfChild(rx1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            ns5 D4 = rx1Var.D4(250.0f, 3, indexOfChild + 1, false);
            rx1Var.M2 = D4;
            D4.d = 10000L;
            D4.n(rx1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            rx1Var.M2.v(qo6.M0(2131753716, null));
        } else if (ns5Var.c0) {
            return;
        }
        int childCount = rx1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = rx1Var.E0.getChildAt(i);
            if ((childAt instanceof wf2) && (messageObject = (wf2Var = (wf2) childAt).getMessageObject()) != null && vh7.X4(messageObject.k) && (l = wf2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !rx1Var.M2.c0) {
                ImageReceiver photoImage = wf2Var.getPhotoImage();
                float F7 = rx1Var.F7(wf2Var, photoImage.P0);
                float f = photoImage.R0;
                View view = (View) wf2Var.getParent();
                float F72 = rx1Var.F7(wf2Var, -wf2Var.getTop());
                if (F7 <= an.M(80.0f)) {
                    continue;
                } else if ((F7 + f) - F72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    rx1Var.pc = wf2Var;
                    ns5 ns5Var2 = rx1Var.M2;
                    ns5Var2.u0 = new bq1(rx1Var, (byte) 11);
                    ns5Var2.z(rx1Var.E7(wf2Var, wf2Var.getNoSoundIconCenterX()), F7, true);
                    pxa.E(true);
                    return;
                }
            }
        }
    }

    @Override // pf2
    public final void r() {
        this.a.Tc();
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x068c, code lost:
    
        if (r8.paid_reactions_available == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0692, code lost:
    
        if (r6.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x06cc, code lost:
    
        if (r5.f != null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x06d4, code lost:
    
        if (yg2.p0(r5.e) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x06da, code lost:
    
        if (r6.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09a9 A[LOOP:3: B:262:0x09a7->B:263:0x09a9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a15  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0aba  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x094c  */
    @Override // pf2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        fz8 fz8Var;
        TLRPC.PollAnswer pollAnswer2;
        fz8 fz8Var2;
        rx1 rx1Var;
        cz8 cz8Var;
        vh7 vh7Var;
        ViewGroup viewGroup;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        vh7 vh7Var2;
        rx1 rx1Var2;
        y66 y66Var;
        fz8 fz8Var3;
        ArrayList arrayList2;
        int size;
        int i;
        ViewGroup viewGroup2;
        fz8 fz8Var4;
        boolean z3;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        boolean z4;
        byte[] bArr;
        cz8 cz8Var2;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z5;
        fz8 fz8Var5;
        ArrayList arrayList3;
        byte[] bArr2;
        TLRPC.PollAnswer pollAnswer3;
        boolean z6;
        String str;
        ArrayList<TLRPC.PollAnswerVoters> arrayList4;
        cz8 cz8Var3;
        rx1 rx1Var3 = this.a;
        if (rx1Var3.getParentActivity() != null && rx1Var3.getParentActivity() != null) {
            ns5 ns5Var = rx1Var3.Q1;
            if (ns5Var != null && ns5Var.c0) {
                ns5Var.f(true);
            }
            ov1 ov1Var = rx1Var3.U1;
            if (ov1Var != null && ov1Var.c0) {
                ov1Var.f(true);
            }
            vh7 primaryMessageObject = wf2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia q1 = vh7.q1(primaryMessageObject);
            if (primaryMessageObject != null && (q1 instanceof TLRPC.TL_messageMediaPoll)) {
                rx1Var3.A5 = primaryMessageObject;
                rx1Var3.B5 = null;
                fz8 fz8Var6 = new fz8(rx1Var3.getParentActivity(), rx1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                fz8Var6.P = wf2Var;
                fz8Var6.T = bArr3;
                vh7 messageObject = wf2Var.getMessageObject();
                fz8Var6.L = messageObject;
                fz8Var6.M = messageObject != null && messageObject.a4();
                wf2 wf2Var2 = fz8Var6.P;
                cz8 cz8Var4 = fz8Var6.d;
                if (wf2Var2 != null) {
                    fz8Var6.Q = rx1Var3.Y9 - an.M(4.0f);
                    fz8Var6.R = wf2Var.h;
                    if (wf2Var.getParent() instanceof View) {
                        View view = (View) wf2Var.getParent();
                        fz8Var6.Q = view.getY() + fz8Var6.Q;
                        fz8Var6.R = view.getY() + fz8Var6.R;
                    }
                    int width = fz8Var6.P.getWidth();
                    int height = fz8Var6.P.getHeight();
                    fz8Var6.P.getHeight();
                    dz8 dz8Var = new dz8(fz8Var6, fz8Var6.getContext(), mfe.w0, fz8Var6.P.getResourcesProvider(), bArr3, width, height);
                    fz8Var = fz8Var6;
                    fz8Var.N = dz8Var;
                    fz8Var.P.s0(dz8Var);
                    fz8Var.N.t0(fz8Var.P);
                    fz8Var.N.setDelegate(new bbh((byte) 24));
                    dz8 dz8Var2 = fz8Var.N;
                    vh7 vh7Var3 = fz8Var.L;
                    qh7 currentMessagesGroup = fz8Var.P.getCurrentMessagesGroup();
                    wf2 wf2Var3 = fz8Var.P;
                    dz8Var2.N3(vh7Var3, currentMessagesGroup, wf2Var3.I, wf2Var3.H, wf2Var3.J, false);
                    dz8 dz8Var3 = fz8Var.N;
                    dz8Var3.k6 = bArr3;
                    cz8Var4.addView(dz8Var3, new FrameLayout.LayoutParams(fz8Var.P.getWidth(), height, 51));
                    ez8 ez8Var = new ez8(fz8Var.getContext(), mfe.w0, fz8Var.P.getResourcesProvider(), width, height, (byte) 0);
                    fz8Var.O = ez8Var;
                    fz8Var.P.u0(ez8Var);
                    fz8Var.P.s0(fz8Var.O);
                    fz8Var.O.t0(fz8Var.P);
                    fz8Var.O.setDelegate(new yhg());
                    ez8 ez8Var2 = fz8Var.O;
                    vh7 vh7Var4 = fz8Var.L;
                    qh7 currentMessagesGroup2 = fz8Var.P.getCurrentMessagesGroup();
                    wf2 wf2Var4 = fz8Var.P;
                    ez8Var2.N3(vh7Var4, currentMessagesGroup2, wf2Var4.I, wf2Var4.H, wf2Var4.J, false);
                    cz8Var4.addView(fz8Var.O, new FrameLayout.LayoutParams(fz8Var.P.getWidth(), height, 51));
                } else {
                    fz8Var = fz8Var6;
                }
                zt1 zt1Var = fz8Var.f;
                zt1Var.bringToFront();
                cz8 cz8Var5 = fz8Var.e;
                cz8Var5.bringToFront();
                fz8Var.n.bringToFront();
                zt1Var.v(false);
                Activity activity = fz8Var.a;
                View view2 = new View(activity);
                krd krdVar = fz8Var.b;
                y66 J = y66.J(cz8Var4, krdVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) vh7.q1(fz8Var.L);
                fz8Var.Z = vh7.i5(tL_messageMediaPoll);
                int i2 = 0;
                while (true) {
                    if (i2 >= tL_messageMediaPoll.poll.answers.size()) {
                        pollAnswer2 = null;
                        break;
                    }
                    if (Arrays.equals(tL_messageMediaPoll.poll.answers.get(i2).option, bArr3)) {
                        pollAnswer2 = tL_messageMediaPoll.poll.answers.get(i2);
                        break;
                    }
                    i2++;
                }
                go0 go0Var = fz8Var.K;
                if (pollAnswer2 != null) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    boolean z7 = (poll.closed || poll.revoting_disabled) ? false : true;
                    boolean z8 = poll.multiple_choice;
                    ArrayList arrayList5 = new ArrayList();
                    TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                    if (pollResults == null || (arrayList4 = pollResults.results) == null) {
                        z4 = z8;
                        bArr = bArr3;
                        cz8Var2 = cz8Var4;
                        pollAnswerVoters = null;
                        z5 = false;
                    } else {
                        int size2 = arrayList4.size();
                        z4 = z8;
                        int i3 = 0;
                        z5 = false;
                        TLRPC.PollAnswerVoters pollAnswerVoters2 = null;
                        while (i3 < size2) {
                            TLRPC.PollAnswerVoters pollAnswerVoters3 = arrayList4.get(i3);
                            int i4 = i3 + 1;
                            TLRPC.PollAnswerVoters pollAnswerVoters4 = pollAnswerVoters3;
                            ArrayList<TLRPC.PollAnswerVoters> arrayList6 = arrayList4;
                            boolean equals = Arrays.equals(pollAnswerVoters4.option, bArr3);
                            if (equals) {
                                pollAnswerVoters2 = pollAnswerVoters4;
                            }
                            byte[] bArr4 = bArr3;
                            if (pollAnswerVoters4.chosen) {
                                if (equals) {
                                    z5 = true;
                                }
                                ArrayList<TLRPC.PollAnswer> arrayList7 = tL_messageMediaPoll.poll.answers;
                                int size3 = arrayList7.size();
                                cz8Var3 = cz8Var4;
                                int i5 = 0;
                                while (i5 < size3) {
                                    TLRPC.PollAnswer pollAnswer4 = arrayList7.get(i5);
                                    int i6 = i5 + 1;
                                    ArrayList<TLRPC.PollAnswer> arrayList8 = arrayList7;
                                    TLRPC.PollAnswer pollAnswer5 = pollAnswer4;
                                    int i7 = size3;
                                    if (Arrays.equals(pollAnswer5.option, pollAnswerVoters4.option)) {
                                        arrayList5.add(pollAnswer5);
                                    }
                                    size3 = i7;
                                    arrayList7 = arrayList8;
                                    i5 = i6;
                                }
                            } else {
                                cz8Var3 = cz8Var4;
                            }
                            arrayList4 = arrayList6;
                            i3 = i4;
                            bArr3 = bArr4;
                            cz8Var4 = cz8Var3;
                        }
                        bArr = bArr3;
                        cz8Var2 = cz8Var4;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !vh7.A(tL_messageMediaPoll)) {
                        fz8Var5 = fz8Var;
                        arrayList3 = arrayList5;
                        vh7Var = primaryMessageObject;
                        bArr2 = bArr;
                        cz8Var = cz8Var2;
                    } else {
                        en9 en9Var = new en9(rx1Var3.getCurrentAccount(), krdVar, activity);
                        y66 M = J.M();
                        M.W(ord.q1(0.06f, ord.u0(ord.y8, krdVar)));
                        wn0 k = r1g.k(krdVar);
                        View view3 = M.I;
                        arrayList3 = arrayList5;
                        byte b = 0;
                        if (view3 != null) {
                            eo0 c = go0Var.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, qo6.M0(2131753710, null), new sq1(J, b), false);
                        M.k();
                        fz8Var5 = fz8Var;
                        vh7Var = primaryMessageObject;
                        byte[] bArr5 = bArr;
                        cz8Var = cz8Var2;
                        View a = en9Var.a(rx1Var3, vh7.E0(fz8Var.L.k), fz8Var.L.i1(), bArr5, pollAnswerVoters.voters, new ee5((Object) fz8Var, (Object) rx1Var3, (byte) 24));
                        rx1Var3 = rx1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        en9Var.setMinimumHeight(an.M(48.0f));
                        en9Var.setText(qo6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        en9Var.a.d(pollAnswerVoters.recent_voters, false);
                        en9Var.setLayoutParams(tzg.o(-1, 48));
                        int i8 = ord.C5;
                        e4a W = ord.W(ord.v0(null, i8, false), 12, 0);
                        msd M2 = qsd.M(i8);
                        en9Var.setBackground(W);
                        qsd.j(en9Var, W, null, M2, null);
                        en9Var.setOnClickListener(new j46(J, M, (byte) 27));
                        J.q(en9Var);
                        J.k();
                    }
                    if (!z7) {
                        rx1Var = rx1Var3;
                        pollAnswer3 = pollAnswer2;
                        fz8Var2 = fz8Var5;
                    } else if (z5) {
                        CharSequence M0 = qo6.M0(2131743273, null);
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        fz8Var2 = fz8Var5;
                        Runnable zy8Var = new zy8(fz8Var2, z4, rx1Var3, arrayList3, pollAnswer6);
                        rx1Var = rx1Var3;
                        pollAnswer3 = pollAnswer6;
                        J.b(R.drawable.msg_unvote, M0, zy8Var, false);
                    } else {
                        rx1Var = rx1Var3;
                        pollAnswer3 = pollAnswer2;
                        fz8Var2 = fz8Var5;
                        if (jz8.a(fz8Var2.L) == 0) {
                            J.b(R.drawable.msg_select, qo6.M0(2131746720, null), new zy8(fz8Var2, z4, pollAnswer3, rx1Var, arrayList3), false);
                        }
                    }
                    byte b2 = 20;
                    if (rx1Var.U4()) {
                        J.b(R.drawable.menu_reply, qo6.M0(2131746734, null), new m98(fz8Var2, rx1Var, pollAnswer3, b2), false);
                    }
                    if (vh7.E0(fz8Var2.L.k) >= 0 || pollAnswer3.option == null) {
                        viewGroup = cz8Var5;
                        z6 = false;
                        str = null;
                    } else {
                        kq7 w1 = kq7.w1(fz8Var2.L.K1);
                        viewGroup = cz8Var5;
                        String q = dm3.q(w1.f2(vh7.E0(fz8Var2.L.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-vh7.E0(fz8Var2.L.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(fz8Var2.L.i1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        String sb2 = sb.toString();
                        str = null;
                        CharSequence M02 = qo6.M0(2131751685, null);
                        Runnable wi8Var = new wi8(fz8Var2, sb2, b2);
                        z6 = false;
                        J.b(R.drawable.msg_link, M02, wi8Var, false);
                    }
                    J.b(R.drawable.msg_copy, qo6.M0(2131751690, str), new wi8(fz8Var2, pollAnswer3, (byte) 21), z6);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = dm3.n(peer);
                        long e = mfe.h(fz8Var2.L.K1).e();
                        rx1 rx1Var4 = rx1Var;
                        long currentTime = ConnectionsManager.getInstance(fz8Var2.L.K1).getCurrentTime();
                        long g = kq7.w1(fz8Var2.L.K1).r4.c0.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!vh7.x3(fz8Var2.L.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, qo6.M0(2131751521, null), new wi8(fz8Var2, bArr2, (byte) 22), true);
                            }
                        }
                        J.k();
                        TLObject f2 = kq7.w1(fz8Var2.L.K1).f2(n);
                        SpannableStringBuilder W2 = an.W2(qo6.V(null, null, 2131746745, dm3.t(f2), qo6.x(pollAnswer3.date, true)));
                        rx1Var = rx1Var4;
                        zo6 zo6Var = new zo6((Object) fz8Var2, n, (Object) rx1Var, (byte) 25);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = ord.c6;
                        krd krdVar2 = J.d;
                        e4a W3 = ord.W(ord.u0(i9, krdVar2), 0, 12);
                        msd M3 = qsd.M(i9);
                        frameLayout.setBackground(W3);
                        qsd.j(frameLayout, W3, null, M3, krdVar2);
                        vg0 vg0Var = new vg0(context);
                        vg0Var.setRoundRadius(an.M(17.0f));
                        je0 je0Var = new je0((krd) null);
                        je0Var.k(f2);
                        vg0Var.g(f2, je0Var);
                        frameLayout.addView(vg0Var, tzg.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        qsd.X(textView, ord.d5, krdVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(W2);
                        textView.setMaxWidth(an.M(150.0f));
                        textView.setLineSpacing(an.M(3.0f), 1.0f);
                        frameLayout.addView(textView, tzg.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new j46(J, zo6Var, (byte) 2));
                        J.r(frameLayout, tzg.o(-1, -2));
                    }
                } else {
                    fz8Var2 = fz8Var;
                    rx1Var = rx1Var3;
                    cz8Var = cz8Var4;
                    vh7Var = primaryMessageObject;
                    viewGroup = cz8Var5;
                }
                J.W(ord.q1(0.06f, ord.u0(ord.y8, krdVar)));
                J.T(go0Var, r1g.k(krdVar), false);
                J.b0();
                ViewGroup viewGroup3 = J.H;
                fz8Var2.V = viewGroup3;
                viewGroup3.setPivotX(0.0f);
                fz8Var2.V.setPivotY(0.0f);
                viewGroup.addView(fz8Var2.V, tzg.e(-2, -2, 51));
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                rx1Var.Q6(vh7Var, arrayList9, arrayList10, arrayList11);
                co1 co1Var = new co1(rx1Var, (byte) 11);
                vh7 vh7Var5 = fz8Var2.L;
                ArrayList arrayList12 = rx1Var.getMediaDataController().n;
                boolean z9 = (rx1Var.B() || rx1Var.f8() || rx1Var.f != null || !vh7Var5.F2() || (yg2.T(rx1Var.e) && !rx1Var.e.megagroup) || yg2.p0(rx1Var.e) || arrayList12.isEmpty() || !vh7Var5.k.reactions.can_see_list || vh7Var5.w4()) ? false : true;
                if (vh7Var5.w3()) {
                    arrayList = arrayList10;
                    TLRPC.ChatFull P0 = rx1Var.getMessagesController().P0(-vh7Var5.d1());
                    if (P0 != null) {
                        if (!rx1Var.B()) {
                            if (rx1Var.k4 != 5) {
                                if (!rx1Var.f8()) {
                                    if (vh7Var5.o4()) {
                                        if (P0.available_reactions instanceof g2c) {
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    arrayList = arrayList10;
                    if (!vh7Var5.w4() && rx1Var.k4 != 5 && !rx1Var.B() && !rx1Var.f8() && vh7Var5.o4()) {
                        if ((r8 = rx1Var.y8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z10 = z;
                boolean z11 = (z9 || rx1Var.f8() || rx1Var.e == null || !vh7Var5.a4() || !vh7Var5.B4() || vh7Var5.k3() || vh7Var5.z4() || vh7Var5.y4() || vh7Var5.k.media_unread || vh7Var5.R4() || ConnectionsManager.getInstance(rx1Var.getCurrentAccount()).getCurrentTime() - vh7Var5.k.date >= rx1Var.getMessagesController().r4.f1.f() || (!yg2.n0(rx1Var.e) && yg2.T(rx1Var.e)) || (chatFull = rx1Var.y8) == null || chatFull.participants_count > rx1Var.getMessagesController().r4.e1.f() || (vh7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || rx1Var.k4 == 3 || !vh7Var5.z() || yg2.p0(rx1Var.e)) ? false : true;
                if (rx1Var.e != null && !vh7Var5.Z3() && yg2.p0(rx1Var.e) && yg2.A(rx1Var.getCurrentAccount(), rx1Var.e, 24)) {
                    long j = rx1Var.e.linked_monoforum_id;
                    vh7Var5.d1();
                }
                if (!z9 && rx1Var.e == null && rx1Var.h == null && (user = rx1Var.f) != null && !zfe.D(user) && !zfe.B(rx1Var.f) && !zfe.u(rx1Var.f)) {
                    TLRPC.User user2 = rx1Var.f;
                    if (!user2.bot && !zfe.C(user2.id) && (((userFull = rx1Var.z8) == null || !userFull.read_dates_private) && !rx1Var.f8() && vh7Var5.a4() && vh7Var5.B4() && !vh7Var5.k3() && !vh7Var5.z4() && !vh7Var5.y4() && !vh7Var5.k.media_unread && !vh7Var5.R4() && rx1Var.getConnectionsManager().getCurrentTime() - vh7Var5.k.date < rx1Var.getMessagesController().r4.g1.f() && !(vh7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = rx1Var.f;
                        boolean z12 = ((user3 == null && (zfe.B(user3) || zfe.u(rx1Var.f))) || rx1Var.f8() || !vh7Var5.j3() || (vh7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        y66 J2 = y66.J(cz8Var, rx1Var.getResourceProvider(), null, !z9 || z11);
                        if (z11) {
                            vh7Var2 = vh7Var5;
                            rx1Var2 = rx1Var;
                            y66Var = J2;
                            fz8Var3 = fz8Var2;
                            arrayList2 = arrayList11;
                            if (z2) {
                                y66Var.r(new zi7(fz8Var3.getContext(), 0, vh7Var2, new xy8(fz8Var3, (byte) 1), fz8Var3.b), tzg.o(-1, 36));
                                y66Var.k();
                            } else if (z12) {
                                y66Var.r(new zi7(fz8Var3.getContext(), 1, vh7Var2, new xy8(fz8Var3, (byte) 2), fz8Var3.b), tzg.o(-1, 36));
                                y66Var.k();
                            }
                        } else {
                            fj7 fj7Var = new fj7(fz8Var2.getContext(), rx1Var.getCurrentAccount(), vh7Var5, rx1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(fz8Var2.getContext());
                            frameLayout2.addView(fj7Var, tzg.c(36.0f, -1));
                            y66 M4 = J2.M();
                            c8 c8Var = new c8(0, fz8Var2.b, fz8Var2.getContext(), true, false);
                            c8Var.setItemHeight(44);
                            c8Var.k(qo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                            fz8 fz8Var7 = fz8Var2;
                            c8Var.getTextView().setPadding(qo6.a0 ? 0 : an.M(40.0f), 0, qo6.a0 ? an.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(fz8Var7.getContext());
                            LinearLayout linearLayout = new LinearLayout(fz8Var7.getContext());
                            qsd.h(ord.A8, krdVar, linearLayout);
                            linearLayout.setOrientation(1);
                            vh7Var2 = vh7Var5;
                            rx1Var2 = rx1Var;
                            oo9 a2 = fj7Var.a();
                            frameLayout3.addView(c8Var);
                            linearLayout.addView(frameLayout3);
                            linearLayout.addView(new l8(fz8Var7.getContext(), krdVar), tzg.o(-1, 8));
                            frameLayout3.setOnClickListener(new az8(J2, (byte) 0));
                            bz8 bz8Var = new bz8(fz8Var7, fj7Var, rx1Var2, a2, linearLayout, J2, M4);
                            y66Var = J2;
                            fz8Var3 = fz8Var7;
                            fj7Var.setOnClickListener(bz8Var);
                            linearLayout.addView(a2, tzg.o(-1, -2));
                            M4.q(linearLayout);
                            y66Var.q(frameLayout2);
                            y66Var.k();
                            co1Var = co1Var;
                            arrayList2 = arrayList11;
                        }
                        size = arrayList9.size();
                        i = 0;
                        while (i < size) {
                            y66Var.b(((Integer) arrayList9.get(i)).intValue(), (CharSequence) arrayList.get(i), new pf5(fz8Var3, co1Var, ((Integer) arrayList2.get(i)).intValue(), (byte) 28), false);
                            i++;
                            arrayList9 = arrayList9;
                            arrayList2 = arrayList2;
                        }
                        y66Var.W(ord.q1(0.06f, ord.u0(ord.y8, krdVar)));
                        y66Var.T(go0Var, r1g.k(krdVar), false);
                        y66Var.b0();
                        ViewGroup viewGroup4 = y66Var.H;
                        fz8Var3.X = viewGroup4;
                        viewGroup4.setPivotX(0.0f);
                        fz8Var3.X.setPivotY(0.0f);
                        viewGroup.addView(fz8Var3.X, tzg.e(-2, -2, 51));
                        viewGroup2 = fz8Var3.X;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setOnSizeChangedListener(new ha8(fz8Var3, (byte) 17));
                            fz8Var3.X.setOnTouchListener(new c7(fz8Var3, (byte) 13));
                        }
                        if (z10) {
                            fz8Var4 = fz8Var3;
                            z3 = true;
                        } else {
                            rx1 rx1Var5 = rx1Var2;
                            vl9 vl9Var = new vl9((rx1Var2.getUserConfig().e() > rx1Var2.a() ? 1 : (rx1Var2.getUserConfig().e() == rx1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, rx1Var2.getCurrentAccount(), fz8Var3.b, fz8Var3.getContext(), rx1Var5);
                            vl9Var.a = true;
                            vl9Var.setPadding(an.M(4.0f) + (qo6.a0 ? 0 : 24), an.M(4.0f), an.M(4.0f) + (qo6.a0 ? 24 : 0), an.M(22.0f));
                            fz8Var4 = fz8Var3;
                            vh7 vh7Var6 = vh7Var2;
                            vl9Var.setDelegate(new ira(fz8Var4, rx1Var5, vh7Var6, vl9Var, (byte) 14));
                            fz8Var4.U = vl9Var;
                            viewGroup.addView(vl9Var, tzg.e(-2, (int) ((vl9Var.getTopOffset() / an.p) + 52.0f + 22.0f), 51));
                            z3 = true;
                            vl9Var.m(vh7Var6, rx1Var5.y8, true);
                            fz8Var4.U.setTransitionProgress(1.0f);
                        }
                        fz8Var4.e();
                        fz8Var4.i0 = new jw1(this, (byte) 0);
                        fz8Var4.show();
                        return z3;
                    }
                }
                z2 = false;
                TLRPC.User user32 = rx1Var.f;
                if (user32 == null) {
                }
                y66 J22 = y66.J(cz8Var, rx1Var.getResourceProvider(), null, !z9 || z11);
                if (z11) {
                }
                size = arrayList9.size();
                i = 0;
                while (i < size) {
                }
                y66Var.W(ord.q1(0.06f, ord.u0(ord.y8, krdVar)));
                y66Var.T(go0Var, r1g.k(krdVar), false);
                y66Var.b0();
                ViewGroup viewGroup42 = y66Var.H;
                fz8Var3.X = viewGroup42;
                viewGroup42.setPivotX(0.0f);
                fz8Var3.X.setPivotY(0.0f);
                viewGroup.addView(fz8Var3.X, tzg.e(-2, -2, 51));
                viewGroup2 = fz8Var3.X;
                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z10) {
                }
                fz8Var4.e();
                fz8Var4.i0 = new jw1(this, (byte) 0);
                fz8Var4.show();
                return z3;
            }
        }
        return false;
    }

    @Override // pf2
    public final void r1(wf2 wf2Var, int i) {
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.User user;
        String f;
        int i4;
        TLRPC.User user2;
        int i5;
        TLRPC.WebPage webPage;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        vh7 messageObject = wf2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            f31 f31Var = this.a.Kc;
            if (f31Var != null) {
                f31Var.a(true);
            }
            this.a.Kc = wf2Var.getMessageObject() != null ? new uw1(this, wf2Var, (byte) 2) : null;
            rx1 rx1Var = this.a;
            final f31 f31Var2 = rx1Var.Kc;
            final Activity parentActivity = rx1Var.getParentActivity();
            final krd resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            f31Var2.d();
            f31Var2.b = new pp0(atomicBoolean, (byte) 0);
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) messageMedia3;
                tL_messageMediaGiveaway = new TLRPC.TL_messageMediaGiveaway();
                tL_messageMediaGiveaway.prize_description = tL_messageMediaGiveawayResults.prize_description;
                tL_messageMediaGiveaway.months = tL_messageMediaGiveawayResults.months;
                tL_messageMediaGiveaway.quantity = tL_messageMediaGiveawayResults.winners_count + tL_messageMediaGiveawayResults.unclaimed_count;
                tL_messageMediaGiveaway.only_new_subscribers = tL_messageMediaGiveawayResults.only_new_subscribers;
                tL_messageMediaGiveaway.until_date = tL_messageMediaGiveawayResults.until_date;
                tL_messageMediaGiveaway.stars = tL_messageMediaGiveawayResults.stars;
                tL_messageMediaGiveaway.flags = tL_messageMediaGiveawayResults.flags;
            } else {
                tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) messageMedia3;
            }
            final TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = tL_messageMediaGiveaway;
            final String b2 = tp0.b(messageObject);
            TLRPC.Chat O0 = kq7.w1(mfe.w0).O0(Long.valueOf(-messageObject.d1()));
            final boolean z = O0 != null && yg2.V(O0);
            final long j = messageObject.k.date * 1000;
            jq0.e(messageObject, new qhe(atomicBoolean, f31Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: qp0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ f31 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ krd g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // qhe
                public final void a(Object obj) {
                    TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                    if (this.a.get()) {
                        return;
                    }
                    this.b.b();
                    boolean z2 = payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo;
                    boolean z3 = this.c;
                    String str = this.d;
                    TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway3 = this.e;
                    Activity activity = this.f;
                    krd krdVar = this.g;
                    if (z2) {
                        tp0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, krdVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        tp0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, krdVar);
                    }
                }
            }, new jp0(atomicBoolean, f31Var2, r7 ? (byte) 1 : (byte) 0));
            return;
        }
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = a41.a;
            org.telegram.messenger.a.q();
            g31.u(this.a.getParentActivity(), a41.g);
            return;
        }
        if (i == 84) {
            this.a.Va(wf2Var);
            return;
        }
        if (i == 80) {
            rx1 rx1Var2 = this.a;
            po poVar = sz8.K1;
            if (rx1Var2.getParentActivity() != null) {
                rx1Var2.showDialog(new sz8(rx1Var2.getContext(), rx1Var2.getCurrentAccount(), messageObject, rx1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            r22 r22Var = this.a.g4;
            if (r22Var != null) {
                String str = webPage.url;
                wi4 wi4Var = r22Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(wi4Var.a) || uptimeMillis - wi4Var.b >= 1000) {
                    wi4Var.a = str;
                    wi4Var.b = uptimeMillis;
                    r22Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(messageObject) == null) {
                this.a.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        byte b3 = 5;
        if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = kq7.w1(i5).b2(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            rx1 rx1Var3 = this.a;
            TLRPC.MessageMedia messageMedia5 = messageObject.k.media;
            String str2 = messageMedia5.phone_number;
            String str3 = messageMedia5.vcard;
            String str4 = messageMedia5.first_name;
            String str5 = messageMedia5.last_name;
            if (user2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                rx1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File j1 = an.j1();
                    j1.mkdirs();
                    file = new File(j1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                rx1Var3.showDialog(new io8(rx1Var3, null, user2, null, file, wn8.i(str2, false), str4, str5, rx1Var3.Na));
                return;
            } catch (Exception e) {
                mk4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new rx1(qz6.j(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = kq7.w1(i4).b2(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    f = messageObject.a2.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = vh7.r1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? wn8.g().f(str6) : qo6.M0(2131747397, null);
                } else {
                    f = ayb.k(new StringBuilder("+"), user.phone, wn8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new ty2(bundle2));
                return;
            }
            return;
        }
        if (i == 23 || i == 24) {
            r7 = i == 24;
            TLRPC.Message message2 = messageObject.k;
            TLRPC.WebPage webPage2 = (message2 == null || (messageMedia = message2.media) == null) ? null : messageMedia.webpage;
            if (webPage2 == null || webPage2.url == null) {
                return;
            }
            Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(webPage2.url);
            f31 f31Var3 = this.a.Kc;
            if (f31Var3 != null) {
                f31Var3.a(true);
            }
            this.a.Kc = wf2Var.getMessageObject() != null ? new uw1(this, wf2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (q57.e0(i2).r0(group) == null) {
                    this.a.Kc.d();
                    j8d j8dVar = new j8d();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    j8dVar.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.Kc.b = new bf((Object) this, ConnectionsManager.getInstance(i3).sendRequest(j8dVar, new pb1(b, this, r7)), (byte) 22);
                    return;
                }
            }
            g31.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.Kc, null, false, true, false, false);
            return;
        }
        if (messageObject.C4()) {
            this.a.ja(messageObject, false, false);
            if (messageObject.T0 != null) {
                f31 f31Var4 = this.a.Kc;
                if (f31Var4 != null) {
                    f31Var4.a(true);
                }
                this.a.Kc = wf2Var.getMessageObject() != null ? new uw1(this, wf2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                rx1 rx1Var4 = this.a;
                g31.t(parentActivity2, parse, true, false, false, rx1Var4.Kc, null, false, rx1Var4.getMessagesController().r4.R2.f, false, false);
                return;
            }
            return;
        }
        TLRPC.WebPage d2 = messageObject.d2();
        if (d2 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
            d2 = messageMedia2.webpage;
        }
        TLRPC.WebPage webPage3 = d2;
        if (webPage3 != null) {
            if (webPage3.attributes != null) {
                for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                    if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                        storyItem.dialogId = dm3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.i1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, vpb.a(this.a.E0));
                        return;
                    }
                }
            }
            if (this.a.Ea(webPage3.url, wf2Var, null, messageObject.i1(), 2)) {
                return;
            }
            f31 f31Var5 = this.a.Kc;
            if (f31Var5 != null) {
                f31Var5.a(true);
            }
            this.a.Kc = wf2Var.getMessageObject() != null ? new uw1(this, wf2Var, b3) : null;
            g31.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Kc, null, false, true, false, false);
        }
    }

    @Override // pf2
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
        e(wf2Var, z, false, z2);
    }

    @Override // pf2
    public final void t0(wf2 wf2Var, long j) {
        Bundle j2 = qz6.j(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(j2, eVar, wf2Var.getMessageObject(), null)) {
            eVar.presentFragment(new rx1(j2));
        }
    }

    @Override // pf2
    public final String u(long j) {
        TLRPC.Peer peer;
        String D0;
        rx1 rx1Var = this.a;
        if (!zfe.w(rx1Var.f)) {
            TLRPC.Chat chat = rx1Var.e;
            if (chat != null && !yg2.V(chat) && (D0 = rx1Var.getMessagesController().D0(rx1Var.e.id, j)) != null) {
                return D0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = rx1Var.v4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return qo6.M0(2131743471, null);
            }
        }
        return null;
    }

    @Override // pf2
    public final boolean u0(wf2 wf2Var) {
        int i;
        vh7 messageObject;
        TLRPC.Message message;
        if (wf2Var == null) {
            return false;
        }
        rx1 rx1Var = this.a;
        if (rx1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) rx1Var).currentAccount;
        if (!kq7.w1(i).K4() || (messageObject = wf2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.M2 || message.translatedRichMessage == null) {
            return messageObject.u(rx1Var.e);
        }
        return false;
    }

    @Override // pf2
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            rx1 rx1Var = this.a;
            i24.E0(rx1Var, vh7Var, rx1Var.pb, str2, str3, str4, str, i, i2, -1, rx1Var.g8());
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    @Override // pf2
    public final int v0() {
        rx1 rx1Var = this.a;
        pt1 pt1Var = rx1Var.E0;
        if (pt1Var == null) {
            return 0;
        }
        return (pt1Var.getMeasuredHeight() - rx1Var.E0.getPaddingBottom()) - ((int) rx1Var.Y9);
    }

    @Override // pf2
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !g31.j(str, false, false)) ? z : true;
        rx1 rx1Var = this.a;
        r22 r22Var = rx1Var.g4;
        if (r22Var != null) {
            r22Var.b(wf2Var.getMessageObject(), str);
        }
        f31 f31Var = rx1Var.Kc;
        if (f31Var != null) {
            f31Var.a(true);
        }
        rx1Var.Kc = wf2Var.getMessageObject() == null ? null : new xw1(this, wf2Var);
        if (z2 || g31.g(parse, false, null)) {
            g31.t(rx1Var.getParentActivity(), parse, true, true, false, rx1Var.Kc, null, false, true, false, false);
        } else {
            dl.o0(rx1Var, str, true, true, true, !z2, rx1Var.Kc, webPage, rx1Var.Na);
        }
    }

    @Override // pf2
    public final void w(wf2 wf2Var, float f, float f2) {
        rx1 rx1Var = this.a;
        rx1Var.f6(wf2Var, false, false, f, f2, true, false, false);
        rx1Var.E0.getClass();
        rx1Var.Vc(RecyclerView.U(wf2Var));
    }

    @Override // pf2
    public final void w1(wf2 wf2Var) {
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // pf2
    public final boolean x1() {
        rx1 rx1Var = this.a;
        return rx1Var.q1.getKeyboardHeight() + rx1Var.Xa >= an.M(20.0f);
    }

    @Override // pf2
    public final boolean y0(long j) {
        TLRPC.ChatFull P0;
        rx1 rx1Var = this.a;
        TLRPC.Chat chat = rx1Var.e;
        if (chat == null || yg2.V(chat)) {
            return false;
        }
        kq7 messagesController = rx1Var.getMessagesController();
        long j2 = rx1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && O0 != null && O0.creator) {
            return true;
        }
        fv6 fv6Var = (fv6) messagesController.v1.f(j2);
        if (fv6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) fv6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // pf2
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        vh7 messageObject = wf2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = ct0Var.a;
        byte b2 = 4;
        rx1 rx1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    rx1Var.f6(wf2Var, true, false, wf2Var.getLastTouchX(), wf2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        rx1Var.k2.k(messageObject.f2(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) rx1Var).currentAccount;
                boolean A = yg2.A(i, rx1Var.e, 24);
                if (A) {
                    i2 = ((e) rx1Var).currentAccount;
                    yg2.A(i2, rx1Var.e, 5);
                }
                fi fiVar = new fi((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                rx1Var.z5(fiVar, hl.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = dm3.n(message.from_id);
        byte b3 = 0;
        pw1 pw1Var = new pw1(this, message, b3);
        Pattern pattern = dl.a;
        Activity parentActivity = rx1Var.getParentActivity();
        jf jfVar = new jf(0, null, parentActivity);
        String M0 = qo6.M0(2131743836, null);
        df dfVar = jfVar.a;
        dfVar.V = M0;
        dfVar.X = an.X2(qo6.a0(null, null, 2131743835, kq7.w1(mfe.w0).E1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        qsd.X(editText, ord.A6, null);
        editText.setHint(qo6.M0(2131743834, null));
        qsd.D(editText, ord.B6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(ord.R(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new uk(parentActivity)});
        editText.setPadding(qo6.a0 ? an.M(24.0f) : 0, an.M(8.0f), qo6.a0 ? 0 : an.M(24.0f), an.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        jfVar.n(frameLayout);
        jfVar.j(qo6.M0(2131751527, null), new n(pw1Var, editText, b2));
        jfVar.g(qo6.M0(2131752532, null), null);
        dfVar.R = new rg(editText, b3);
        frameLayout.addView(editText, tzg.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        an.i3(new b1(editText, (byte) 15), 100L);
        rx1Var.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, null);
        }
    }
}
