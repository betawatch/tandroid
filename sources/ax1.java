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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ax1 implements of2 {
    public final /* synthetic */ qx1 a;

    public ax1(qx1 qx1Var) {
        this.a = qx1Var;
    }

    @Override // of2
    public final void A(vf2 vf2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        mz5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        qx1 qx1Var = this.a;
        if (!isEmpty) {
            f31.u(qx1Var.getParentActivity(), "https://" + qx1Var.getMessagesController().S2 + "/nft/" + str);
            return;
        }
        i = ((e) qx1Var).currentAccount;
        j19 j19Var = new j19(qx1Var, i, user, null, null, qx1Var.Na);
        vf2Var.getLocationOnScreen(new int[2]);
        j19Var.p2 = vf2Var.getNameStatusX();
        j19Var.q2 = vf2Var.getNameStatusY();
        j19Var.t2 = vf2Var.getScaleX();
        j19Var.r2 = vf2Var.getLeft();
        j19Var.s2 = vf2Var.getTop();
        j19Var.u2 = vf2Var;
        int f = nee.f(user);
        if (f < 7) {
            j19Var.o2 = Integer.valueOf(qx1Var.getThemedColor(fqd.l8[f]));
        } else {
            i2 = ((e) qx1Var).currentAccount;
            np7 np7Var = wp7.w1(i2).K3;
            mp7 d = np7Var != null ? np7Var.d(f) : null;
            j19Var.o2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        nn nnVar = vf2Var.Pa;
        if (nnVar != null && (nnVar.f[0] instanceof pn)) {
            j19Var.t2 *= 0.95f;
            if (document != null) {
                vg0 vg0Var = new vg0(qx1Var.getParentActivity());
                czb d2 = aw3.d(document.thumbs, fqd.g6, 0.2f, false);
                TLRPC.PhotoSize y = gk4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = mz5.b(document);
                    if (d2 != null) {
                        d2.d = 512;
                        d2.e = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && hh7.U2(document, false)) {
                        d2.d = 512;
                        d2.e = 512;
                    }
                    b = mz5.b(document);
                    str2 = "160_160";
                }
                mz5 mz5Var = b;
                String str3 = str2;
                vg0Var.setLayerNum(7);
                vg0Var.setRoundRadius(an.M(4.0f));
                vg0Var.k(mz5Var, str3, mz5.c(y, document), "140_140", d2, document);
                if (hh7.N4(document)) {
                    Integer num = j19Var.o2;
                    vg0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : qx1Var.getThemedColor(fqd.p6), PorterDuff.Mode.SRC_IN));
                    j19Var.w2 = hh7.m1(document);
                } else {
                    j19Var.w2 = hh7.m1(document);
                }
                j19Var.v2 = vg0Var;
                j19Var.y2 = true;
            }
        }
        qx1Var.showDialog(j19Var);
    }

    @Override // of2
    public final void A0(vf2 vf2Var, boolean z) {
        e(vf2Var, z, true, false);
    }

    @Override // of2
    public final boolean A1(ao aoVar) {
        TLRPC.InputStickerSet m1;
        int i;
        qx1 qx1Var = this.a;
        if (!qx1Var.getMessagesController().T3() && aoVar != null && !aoVar.standard) {
            long documentId = aoVar.getDocumentId();
            TLRPC.Document document = aoVar.document;
            if (document == null) {
                i = ((e) qx1Var).currentAccount;
                document = pn.e(i, documentId);
            }
            if (document != null && (m1 = hh7.m1(document)) != null) {
                c57.e0(aee.w0).o0(m1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(m1);
                h54 h54Var = new h54(qx1Var, qx1Var.getParentActivity(), qx1Var.Na, arrayList);
                z44 z44Var = h54Var.o1;
                z44Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(z44Var);
                z44Var.r = imageReceiver;
                if (z44Var.d) {
                    imageReceiver.H();
                }
                z44Var.s = true;
                z44Var.w.f(true, 1.0f);
                z44Var.r.Y(mz5.b(document), "140_140", mz5.c(gk4.y(document.thumbs, 90, false, null, false), document), "140_140", aw3.d(document.thumbs, fqd.g6, 0.2f, true), 0L, null, null, 0);
                z44Var.r.l0(7);
                ImageReceiver imageReceiver2 = z44Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = z44Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.o0(z44Var);
                boolean g8 = qx1Var.g8();
                h54Var.j0 = g8;
                h54Var.h = g8;
                qx1Var.showDialog(h54Var);
                return true;
            }
        }
        return false;
    }

    @Override // of2
    public final void B(vf2 vf2Var) {
        hh7 messageObject;
        if (vf2Var == null || (messageObject = vf2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int i1 = messageObject.i1();
        qx1 qx1Var = this.a;
        if (qx1Var.Gc == i1 && qx1Var.Hc == 7) {
            return;
        }
        TLRPC.InputPeer n1 = qx1Var.getMessagesController().n1(hh7.E0(messageObject.k));
        m6d m6dVar = new m6d();
        m6dVar.peer = n1;
        m6dVar.id = i1;
        e31 e31Var = qx1Var.Kc;
        if (e31Var != null) {
            e31Var.a(true);
            qx1Var.Kc = null;
        }
        int[] iArr = new int[1];
        ws1 ws1Var = new ws1(qx1Var, i1, vf2Var, (byte) 2);
        ws1Var.b = new wk1(qx1Var, iArr, (byte) 14);
        qx1Var.Kc = ws1Var;
        ws1Var.d();
        iArr[0] = qx1Var.getConnectionsManager().sendRequestTyped(m6dVar, new oc((byte) 0), new jp1(qx1Var, ws1Var, iArr, vf2Var, messageObject, (byte) 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // of2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(vf2 vf2Var) {
        hh7 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        ch7 currentMessagesGroup = vf2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (hh7) arrayList.get(0);
                hh7 hh7Var = messageObject;
                messageReplies = hh7Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                qx1 qx1Var = this.a;
                qx1Var.Aa(qx1Var.e.id, hh7Var, hh7Var.i1(), j2, i2, 0, null);
            }
        }
        messageObject = vf2Var.getMessageObject();
        hh7 hh7Var2 = messageObject;
        messageReplies = hh7Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        qx1 qx1Var2 = this.a;
        qx1Var2.Aa(qx1Var2.e.id, hh7Var2, hh7Var2.i1(), j22, i22, 0, null);
    }

    @Override // of2
    public final void E(vf2 vf2Var, TLRPC.Document document, RectF rectF) {
        if (vf2Var == null || document == null) {
            return;
        }
        qx1 qx1Var = this.a;
        if (qx1Var.getParentLayout() == null || !Y1(vf2Var)) {
            return;
        }
        boolean V3 = hh7.V3(document);
        vf2Var.setScrimBlockBounds(rectF);
        w66 K = w66.K(qx1Var, vf2Var);
        K.b(R.drawable.msg_download, oo6.M0(V3 ? 2131745473 : 2131745493, null), new cr1(this, vf2Var, document, (byte) 3), false);
        K.p = new jw1(vf2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // of2
    public final void E1(vf2 vf2Var, TLObject tLObject, boolean z) {
        ww5 ww5Var;
        int i;
        int i2;
        ww5 ww5Var2;
        qx1 qx1Var = this.a;
        if (qx1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        ww5Var = ((e) qx1Var).parentLayout;
        if (ww5Var != null) {
            ww5Var2 = ((e) qx1Var).parentLayout;
            if (((ActionBarLayout) ww5Var2).w()) {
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
            if (xg2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) qx1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) qx1Var).currentAccount;
                pi4 pi4Var = new pi4(j, j2, 0, "open_channel", null, "channel_rec", null, mi4.g(i2), Utilities.b.nextLong());
                String i3 = mi4.i(i);
                if (i3 != null) {
                    mi4.e.postRunnable(new gi4(i3, pi4Var, (byte) 0));
                }
            }
            qx1Var.presentFragment(new qx1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, qx1Var.getResourceProvider(), qx1Var.getParentActivity());
        hrd.h(fqd.A8, qx1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        c8 c8Var = new c8(qx1Var.getParentActivity(), false, false);
        c8Var.k(oo6.M0(2131747376, null), R.drawable.msg_channel, null);
        c8Var.setMinimumWidth(q28.p2);
        c8Var.setOnClickListener(new s91(this, (byte) 11));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(qx1Var.getParentActivity(), false, false);
        c8Var2.k(oo6.M0(2131746226, null), R.drawable.msg_addbot, null);
        c8Var2.setMinimumWidth(q28.p2);
        c8Var2.setOnClickListener(new b0(this, (TLRPC.Chat) tLObject, vf2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        qx1 qx1Var2 = new qx1(bundle);
        qx1Var2.sa = true;
        qx1Var.presentFragmentAsPreviewWithMenu(qx1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        qx1Var.w5();
    }

    @Override // of2
    public final void F(vf2 vf2Var) {
        hh7 messageObject = vf2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.u6(true);
        qx1 qx1Var = this.a;
        qx1Var.getMessagesStorage().d2(hh7.E0(messageObject.k), messageObject.k);
        qx1Var.getMessagesController().o4.h(messageObject, true, false);
        e(vf2Var, true, false, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [ax1] */
    @Override // of2
    public final void G1(vf2 vf2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull P0;
        TLRPC.User currentUser = vf2Var.getCurrentUser();
        qx1 qx1Var = this.a;
        if (!an.G1(qx1Var.getParentActivity()) || (chat = qx1Var.e) == null || currentUser == null || xg2.V(chat)) {
            return;
        }
        wp7 messagesController = qx1Var.getMessagesController();
        long j = qx1Var.e.id;
        long j2 = currentUser.id;
        dv6 dv6Var = (dv6) messagesController.v1.f(j);
        if (dv6Var == null && (P0 = messagesController.P0(j)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) dv6Var.f(j2);
        d(vf2Var, chatParticipant);
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (cm3.n(r5) != r8.q6) goto L77;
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
    @Override // of2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(vf2 vf2Var, int i, float f, float f2, boolean z) {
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
        hh7 hh7Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean b = b();
        qx1 qx1Var = this.a;
        if (!b && !z) {
            aVar = ((e) qx1Var).actionBar;
            if ((aVar.D() || qx1Var.m8()) && !qx1Var.D9.y(vf2Var.getMessageObject())) {
                qx1Var.cb(vf2Var, f, f2, !vf2Var.O2(f));
                return;
            }
            return;
        }
        if (nee.B(qx1Var.f)) {
            Y0(vf2Var);
            return;
        }
        hh7 messageObject = vf2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.q4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    rw2.v(null, 2131744056, w51.b0(qx1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = cm3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.i1();
                storyItem.messageType = 3;
                epb.b(storyItem, qx1Var.f);
                qx1Var.getOrCreateStoryViewer().J(qx1Var.getParentActivity(), storyItem, vob.a(qx1Var.E0));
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
                long j2 = qx1Var.q6;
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
                                    j2 = cm3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = cm3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = cm3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            O0 = j >= 0 ? qx1Var.getMessagesController().O0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == qx1Var.q6 || O0 == null || xg2.t0(O0) || (!O0.left && !O0.kicked)) {
                                    if (((j == qx1Var.q6 && (!xg2.c0(qx1Var.e) || !z3)) || j == Long.MAX_VALUE) && (qx1Var.k4 != 3 || ((hh7Var = messageObject.C) != null && hh7Var.W1() == qx1Var.c()))) {
                                        int i2 = qx1Var.k4;
                                        if (i2 == 2 || i2 == 1) {
                                            qx1Var.w9.n(i);
                                            qx1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            qx1Var.q8 = bArr;
                                        } else if (num != null) {
                                            qx1Var.p8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                qx1Var.m8 = true;
                                                qx1Var.o8 = messageReplyHeader5.quote_text;
                                                qx1Var.r8 = r9;
                                                qx1Var.l8 = true;
                                            }
                                        }
                                        ek7 ek7Var = new ek7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!qx1Var.H0.R) {
                                            ek7Var.run();
                                            return;
                                        }
                                        qx1Var.K3 = false;
                                        qx1Var.Xb(false, true, false);
                                        qx1Var.Gd(qx1Var.getMediaDataController().f0(), qx1Var.getMediaDataController().i1, qx1Var.getMediaDataController().l0());
                                        an.i3(ek7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.N1 != null) {
                                        e31 e31Var = qx1Var.Kc;
                                        if (e31Var != null) {
                                            e31Var.a(false);
                                            qx1Var.Kc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        final sv svVar = new sv(this, messageObject, vf2Var);
                                        qx1Var.Kc = svVar;
                                        int i1 = messageObject.i1();
                                        ArrayList arrayList = launchActivity.h0;
                                        if (j < 0 && (O02 = wp7.w1(launchActivity.S).O0(Long.valueOf(-j))) != null && xg2.c0(O02)) {
                                            svVar.d();
                                            final byte b2 = 0;
                                            launchActivity.m0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: ld6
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
                                            TLRPC.Chat O03 = wp7.w1(launchActivity.S).O0(Long.valueOf(j3));
                                            if (O03 != null && O03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.m0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: ld6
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
                                        if (eVar == null || wp7.w1(launchActivity.S).C(bundle, eVar, null, null)) {
                                            an.h3(new hd6(launchActivity, bundle, bArr3, i, num2, str5, i3, j, svVar, eVar));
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
                                w51.b0(qx1Var).Q(R.raw.error, 36, oo6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? xg2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !xg2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                qx1Var.rd(messageObject, true);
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
                    w51.b0(qx1Var).Q(R.raw.error, 36, oo6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? xg2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !xg2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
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
                w51.b0(qx1Var).Q(R.raw.error, 36, oo6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? xg2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !xg2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = qx1Var.q6;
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
            w51.b0(qx1Var).Q(R.raw.error, 36, oo6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? xg2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !xg2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
        }
    }

    @Override // of2
    public final void H0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        qx1 qx1Var = this.a;
        if (qx1Var.l8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) wpc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (qx1Var.getParentActivity() != null) {
            if (qx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                du1 du1Var = qx1Var.e0;
                hh7 messageObject = vf2Var.getMessageObject();
                hh7 messageObject2 = vf2Var.getMessageObject();
                vs1 vs1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                e31 e31Var = qx1Var.Kc;
                if (e31Var != null) {
                    e31Var.a(true);
                    qx1Var.Kc = null;
                }
                if (str == null || vf2Var.getMessageObject() == null) {
                    qx1Var.Kc = null;
                } else {
                    vs1Var = new vs1(qx1Var, vf2Var.getMessageObject().i1(), str, vf2Var, (byte) 1);
                    qx1Var.Kc = vs1Var;
                }
                du1Var.w0(keyboardButtonProto, messageObject, messageObject2, vs1Var);
            }
        }
    }

    @Override // of2
    public final void I1(vf2 vf2Var) {
        hh7 messageObject = vf2Var.getMessageObject();
        qx1 qx1Var = this.a;
        qx1Var.A5 = messageObject;
        qx1Var.L7();
    }

    @Override // of2
    public final boolean J() {
        SparseArray[] sparseArrayArr = this.a.t6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // of2
    public final yt8 J1() {
        return this.a.fb;
    }

    @Override // of2
    public final void K(vf2 vf2Var, CharacterStyle characterStyle, boolean z) {
        q22 q22Var;
        qx1 qx1Var = this.a;
        if (!z && (q22Var = qx1Var.g4) != null) {
            q22Var.b(vf2Var.getMessageObject(), characterStyle instanceof gbe ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof ex4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        qx1Var.t6(characterStyle, z, vf2Var.getMessageObject(), vf2Var);
    }

    @Override // of2
    public final void K0(vf2 vf2Var) {
        int i;
        int i2;
        rt1 rt1Var;
        hh7 primaryMessageObject = vf2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.k3 = !primaryMessageObject.k3;
            primaryMessageObject.M1 = true;
            qx1 qx1Var = this.a;
            ot1 ot1Var = qx1Var.E0;
            if (ot1Var != null && (rt1Var = qx1Var.G0) != null && rt1Var.y < 0) {
                for (int childCount = ot1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = qx1Var.E0.getChildAt(childCount);
                    qx1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && p2g.d(childAt)) {
                        i2 = qx1Var.r7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            qx1Var.sd(primaryMessageObject, false);
            ls5 ls5Var = qx1Var.T1;
            if (ls5Var != null) {
                ls5Var.f(true);
            }
            if (i < 0 || vf2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            qx1Var.G0.g1(i, i2);
        }
    }

    @Override // of2
    public final void K1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new qo2(str2, str, false), 0, spannableString.length(), 33);
        an.g(spannableString);
        w51.b0(this.a).i(oo6.M0(2131751945, null)).j();
    }

    @Override // of2
    public final boolean L() {
        qx1 qx1Var = this.a;
        return nee.B(qx1Var.f) || nee.D(qx1Var.f);
    }

    @Override // of2
    public final void L0(vf2 vf2Var, float f, float f2) {
        this.a.f6(vf2Var, true, false, f, f2, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // of2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean L1(long j) {
        TLRPC.ChatFull P0;
        qx1 qx1Var = this.a;
        TLRPC.Chat chat = qx1Var.e;
        if (chat != null && !xg2.V(chat)) {
            wp7 messagesController = qx1Var.getMessagesController();
            long j2 = qx1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            dv6 dv6Var = (dv6) messagesController.v1.f(j2);
            if (dv6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
                for (int i = 0; i < P0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) dv6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x04f5, code lost:
    
        if (r11.paid_reactions_available == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x04fb, code lost:
    
        if (r1.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0536, code lost:
    
        if (r6.f != null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x053e, code lost:
    
        if (xg2.p0(r6.e) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0544, code lost:
    
        if (r1.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x06c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x081b A[LOOP:2: B:226:0x0819->B:227:0x081b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0921  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x07b9  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x04c5  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r11v50 */
    @Override // of2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N0(vf2 vf2Var, i8c i8cVar) {
        zvd zvdVar;
        i8c i8cVar2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        hh7 hh7Var;
        boolean z;
        String str;
        final ?? r11;
        qx1 qx1Var;
        zvd zvdVar2;
        int i2;
        hh7 hh7Var2;
        boolean z2;
        zvd zvdVar3;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        bo1 bo1Var;
        w66 w66Var;
        bwd bwdVar;
        go0 go0Var;
        ArrayList arrayList;
        qx1 qx1Var2;
        ArrayList arrayList2;
        hh7 hh7Var3;
        byte b;
        int size;
        int i3;
        ViewGroup viewGroup;
        bwd bwdVar2;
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
        final qx1 qx1Var3 = this.a;
        if (qx1Var3.getParentActivity() != null && qx1Var3.getParentActivity() != null) {
            ls5 ls5Var = qx1Var3.Q1;
            if (ls5Var != null && ls5Var.c0) {
                ls5Var.f(true);
            }
            nv1 nv1Var = qx1Var3.U1;
            if (nv1Var != null && nv1Var.c0) {
                nv1Var.f(true);
            }
            hh7 primaryMessageObject = vf2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia q1 = hh7.q1(primaryMessageObject);
            if (primaryMessageObject != null && (q1 instanceof TLRPC.TL_messageMediaToDo)) {
                qx1Var3.A5 = primaryMessageObject;
                qx1Var3.B5 = null;
                final bwd bwdVar3 = new bwd(qx1Var3.getParentActivity(), qx1Var3.getResourceProvider());
                final int i6 = i8cVar.id;
                bwdVar3.O = vf2Var;
                bwdVar3.S = i6;
                hh7 messageObject = vf2Var.getMessageObject();
                bwdVar3.K = messageObject;
                bwdVar3.L = messageObject != null && messageObject.a4();
                vf2 vf2Var2 = bwdVar3.O;
                zvd zvdVar4 = bwdVar3.c;
                if (vf2Var2 != null) {
                    bwdVar3.P = qx1Var3.Y9 - an.M(4.0f);
                    bwdVar3.Q = vf2Var.h;
                    if (vf2Var.getParent() instanceof View) {
                        View view = (View) vf2Var.getParent();
                        bwdVar3.P = view.getY() + bwdVar3.P;
                        bwdVar3.Q = view.getY() + bwdVar3.Q;
                    }
                    int width = bwdVar3.O.getWidth();
                    int height = bwdVar3.O.getHeight();
                    bwdVar3.O.getHeight();
                    awd awdVar = new awd(bwdVar3, bwdVar3.getContext(), aee.w0, bwdVar3.O.getResourcesProvider(), i6, width, height);
                    bwdVar3.M = awdVar;
                    bwdVar3.O.s0(awdVar);
                    bwdVar3.M.t0(bwdVar3.O);
                    bwdVar3.M.setDelegate(new qr8((Object) bwdVar3, (byte) 22));
                    awd awdVar2 = bwdVar3.M;
                    hh7 hh7Var4 = bwdVar3.K;
                    ch7 currentMessagesGroup = bwdVar3.O.getCurrentMessagesGroup();
                    vf2 vf2Var3 = bwdVar3.O;
                    awdVar2.N3(hh7Var4, currentMessagesGroup, vf2Var3.I, vf2Var3.H, vf2Var3.J, false);
                    zvdVar4.addView(bwdVar3.M, new FrameLayout.LayoutParams(bwdVar3.O.getWidth(), height, 51));
                    ey8 ey8Var = new ey8(bwdVar3.getContext(), aee.w0, bwdVar3.O.getResourcesProvider(), width, height, (byte) 1);
                    bwdVar3.N = ey8Var;
                    bwdVar3.O.u0(ey8Var);
                    bwdVar3.O.s0(bwdVar3.N);
                    bwdVar3.N.t0(bwdVar3.O);
                    bwdVar3.N.setDelegate(new tfh((byte) 28));
                    ey8 ey8Var2 = bwdVar3.N;
                    hh7 hh7Var5 = bwdVar3.K;
                    ch7 currentMessagesGroup2 = bwdVar3.O.getCurrentMessagesGroup();
                    vf2 vf2Var4 = bwdVar3.O;
                    ey8Var2.N3(hh7Var5, currentMessagesGroup2, vf2Var4.I, vf2Var4.H, vf2Var4.J, false);
                    zvdVar4.addView(bwdVar3.N, new FrameLayout.LayoutParams(bwdVar3.O.getWidth(), height, 51));
                }
                yt1 yt1Var = bwdVar3.e;
                yt1Var.bringToFront();
                zvd zvdVar5 = bwdVar3.d;
                zvdVar5.bringToFront();
                bwdVar3.h.bringToFront();
                yt1Var.v(false);
                bqd bqdVar = bwdVar3.a;
                w66 I = w66.I(zvdVar4, bqdVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) hh7.q1(bwdVar3.K);
                int i7 = 0;
                while (true) {
                    zvdVar = zvdVar4;
                    if (i7 >= tL_messageMediaToDo.todo.list.size()) {
                        i8cVar2 = null;
                        i = -1;
                        break;
                    }
                    if (tL_messageMediaToDo.todo.list.get(i7).id == i6) {
                        i8cVar2 = tL_messageMediaToDo.todo.list.get(i7);
                        i = i7;
                        break;
                    }
                    i7++;
                    zvdVar4 = zvdVar;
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
                if (!bwdVar3.K.q()) {
                    hh7Var = primaryMessageObject;
                    z = false;
                    str = null;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        i4 = calendar.get(6);
                        i5 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        hh7Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        hh7Var = primaryMessageObject;
                    }
                    try {
                        int i9 = calendar.get(6);
                        int i10 = calendar.get(1);
                        str3 = (i9 == i4 && i5 == i10) ? oo6.a0(null, null, 2131743528, oo6.D0().o0().format(new Date(j))) : (i9 + 1 == i4 && i5 == i10) ? oo6.a0(null, null, 2131743527, oo6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? oo6.a0(null, null, 2131743529, oo6.D0().p0().format(new Date(j)), oo6.D0().o0().format(new Date(j))) : oo6.a0(null, null, 2131743529, oo6.D0().B0().format(new Date(j)), oo6.D0().o0().format(new Date(j)));
                        b2 = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b2 = 1;
                        lk4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, oo6.M0(2131743499, null), new Runnable() { // from class: wvd
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                int i11 = i6;
                                qx1 qx1Var4 = qx1Var3;
                                bwd bwdVar4 = bwdVar3;
                                switch (b3) {
                                    case 0:
                                        sx8 sx8Var = new sx8(qx1Var4);
                                        sx8Var.A0(hh7.q1(bwdVar4.K), false, i11);
                                        sx8Var.i0 = new m5a(bwdVar4, qx1Var4, (byte) 18);
                                        qx1Var4.presentFragment(sx8Var);
                                        bwdVar4.b(false);
                                        break;
                                    case 1:
                                        if (qx1Var4.f8()) {
                                            Toast.makeText(bwdVar4.getContext(), oo6.M0(2131748132, null), 1).show();
                                        } else {
                                            awd awdVar3 = bwdVar4.M;
                                            awdVar3.g4(awdVar3.j2(i11), false);
                                        }
                                        bwdVar4.b(true);
                                        break;
                                    default:
                                        if (qx1Var4.f8()) {
                                            Toast.makeText(bwdVar4.getContext(), oo6.M0(2131748132, null), 1).show();
                                        } else {
                                            awd awdVar4 = bwdVar4.M;
                                            awdVar4.g4(awdVar4.j2(i11), false);
                                        }
                                        bwdVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        if (i8cVar2 == null) {
                        }
                        if (bwdVar3.K.u(qx1Var3.e)) {
                        }
                        qx1Var = qx1Var3;
                        zvdVar2 = zvdVar;
                        i2 = 51;
                        I.W(fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar)));
                        jo0 k = d0g.k(bqdVar);
                        go0 go0Var2 = bwdVar3.J;
                        I.T(go0Var2, k, r11);
                        I.b0();
                        ViewGroup viewGroup2 = I.H;
                        bwdVar3.U = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        bwdVar3.U.setPivotY(0.0f);
                        zvdVar5.addView(bwdVar3.U, hyg.e(-2, -2, i2));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        qx1Var.Q6(hh7Var, arrayList3, arrayList4, arrayList5);
                        bo1 bo1Var2 = new bo1(qx1Var, (byte) 11);
                        hh7Var2 = bwdVar3.K;
                        ArrayList arrayList6 = qx1Var.getMediaDataController().n;
                        if (qx1Var.B()) {
                        }
                        if (hh7Var2.w3()) {
                        }
                        if (!z2) {
                        }
                        if (qx1Var.e != null) {
                        }
                        if (!z2) {
                        }
                        z5 = false;
                        TLRPC.User user3 = qx1Var.f;
                        if (user3 == null) {
                        }
                        z6 = z3;
                        w66 J = w66.J(zvdVar2, qx1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList3.size();
                        while (i3 < size) {
                        }
                        w66Var.W(fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar)));
                        w66Var.T(go0Var, d0g.k(bqdVar), false);
                        w66Var.b0();
                        ViewGroup viewGroup3 = w66Var.H;
                        bwdVar.W = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        bwdVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup4 = zvdVar3;
                        viewGroup4.addView(bwdVar.W, hyg.e(-2, -2, 51));
                        viewGroup = bwdVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        bwdVar2.e();
                        bwdVar2.g0 = new iw1(this, (byte) 6);
                        bwdVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, oo6.M0(2131743499, null), new Runnable() { // from class: wvd
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            int i11 = i6;
                            qx1 qx1Var4 = qx1Var3;
                            bwd bwdVar4 = bwdVar3;
                            switch (b3) {
                                case 0:
                                    sx8 sx8Var = new sx8(qx1Var4);
                                    sx8Var.A0(hh7.q1(bwdVar4.K), false, i11);
                                    sx8Var.i0 = new m5a(bwdVar4, qx1Var4, (byte) 18);
                                    qx1Var4.presentFragment(sx8Var);
                                    bwdVar4.b(false);
                                    break;
                                case 1:
                                    if (qx1Var4.f8()) {
                                        Toast.makeText(bwdVar4.getContext(), oo6.M0(2131748132, null), 1).show();
                                    } else {
                                        awd awdVar3 = bwdVar4.M;
                                        awdVar3.g4(awdVar3.j2(i11), false);
                                    }
                                    bwdVar4.b(true);
                                    break;
                                default:
                                    if (qx1Var4.f8()) {
                                        Toast.makeText(bwdVar4.getContext(), oo6.M0(2131748132, null), 1).show();
                                    } else {
                                        awd awdVar4 = bwdVar4.M;
                                        awdVar4.g4(awdVar4.j2(i11), false);
                                    }
                                    bwdVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    hh7Var = primaryMessageObject;
                    z = false;
                    str = null;
                    final byte b3 = 2;
                    I.b(R.drawable.msg_select, oo6.M0(2131743536, null), new Runnable() { // from class: wvd
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            int i11 = i6;
                            qx1 qx1Var4 = qx1Var3;
                            bwd bwdVar4 = bwdVar3;
                            switch (b32) {
                                case 0:
                                    sx8 sx8Var = new sx8(qx1Var4);
                                    sx8Var.A0(hh7.q1(bwdVar4.K), false, i11);
                                    sx8Var.i0 = new m5a(bwdVar4, qx1Var4, (byte) 18);
                                    qx1Var4.presentFragment(sx8Var);
                                    bwdVar4.b(false);
                                    break;
                                case 1:
                                    if (qx1Var4.f8()) {
                                        Toast.makeText(bwdVar4.getContext(), oo6.M0(2131748132, null), 1).show();
                                    } else {
                                        awd awdVar3 = bwdVar4.M;
                                        awdVar3.g4(awdVar3.j2(i11), false);
                                    }
                                    bwdVar4.b(true);
                                    break;
                                default:
                                    if (qx1Var4.f8()) {
                                        Toast.makeText(bwdVar4.getContext(), oo6.M0(2131748132, null), 1).show();
                                    } else {
                                        awd awdVar4 = bwdVar4.M;
                                        awdVar4.g4(awdVar4.j2(i11), false);
                                    }
                                    bwdVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                if (i8cVar2 == null) {
                    I.b(R.drawable.menu_reply, oo6.M0(2131743520, str), new znb(bwdVar3, qx1Var3, i8cVar2, (byte) 15), z);
                    if (hh7.E0(bwdVar3.K.k) < 0) {
                        wp7 w1 = wp7.w1(bwdVar3.K.K1);
                        String q = cm3.q(w1.f2(hh7.E0(bwdVar3.K.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-hh7.E0(bwdVar3.K.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(bwdVar3.K.i1());
                        sb.append("?task=");
                        sb.append(i8cVar2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z8 = false;
                        I.b(R.drawable.msg_link, oo6.M0(2131751685, null), new vvd((Object) bwdVar3, (Object) sb2, (byte) (false ? 1 : 0)), false);
                    } else {
                        str2 = null;
                        z8 = false;
                    }
                    I.b(R.drawable.msg_copy, oo6.M0(2131751690, str2), new vvd((Object) bwdVar3, (Object) i8cVar2, (byte) 1), z8);
                    r11 = z8;
                } else {
                    r11 = z;
                }
                if (bwdVar3.K.u(qx1Var3.e)) {
                    I.b(R.drawable.msg_edit, oo6.M0(2131743523, null), new Runnable() { // from class: wvd
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = r11;
                            int i11 = i;
                            qx1 qx1Var4 = qx1Var3;
                            bwd bwdVar4 = bwdVar3;
                            switch (b32) {
                                case 0:
                                    sx8 sx8Var = new sx8(qx1Var4);
                                    sx8Var.A0(hh7.q1(bwdVar4.K), false, i11);
                                    sx8Var.i0 = new m5a(bwdVar4, qx1Var4, (byte) 18);
                                    qx1Var4.presentFragment(sx8Var);
                                    bwdVar4.b(false);
                                    break;
                                case 1:
                                    if (qx1Var4.f8()) {
                                        Toast.makeText(bwdVar4.getContext(), oo6.M0(2131748132, null), 1).show();
                                    } else {
                                        awd awdVar3 = bwdVar4.M;
                                        awdVar3.g4(awdVar3.j2(i11), false);
                                    }
                                    bwdVar4.b(true);
                                    break;
                                default:
                                    if (qx1Var4.f8()) {
                                        Toast.makeText(bwdVar4.getContext(), oo6.M0(2131748132, null), 1).show();
                                    } else {
                                        awd awdVar4 = bwdVar4.M;
                                        awdVar4.g4(awdVar4.j2(i11), false);
                                    }
                                    bwdVar4.b(true);
                                    break;
                            }
                        }
                    }, r11);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        qx1Var = qx1Var3;
                        zvdVar2 = zvdVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, oo6.M0(2131743524, null), new iwa((Object) bwdVar3, (Object) tL_messageMediaToDo, i6, (Object) qx1Var, (byte) 15), r11);
                        I.W(fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar)));
                        jo0 k2 = d0g.k(bqdVar);
                        go0 go0Var22 = bwdVar3.J;
                        I.T(go0Var22, k2, r11);
                        I.b0();
                        ViewGroup viewGroup22 = I.H;
                        bwdVar3.U = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        bwdVar3.U.setPivotY(0.0f);
                        zvdVar5.addView(bwdVar3.U, hyg.e(-2, -2, i2));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        qx1Var.Q6(hh7Var, arrayList32, arrayList42, arrayList52);
                        bo1 bo1Var22 = new bo1(qx1Var, (byte) 11);
                        hh7Var2 = bwdVar3.K;
                        ArrayList arrayList62 = qx1Var.getMediaDataController().n;
                        z2 = qx1Var.B() && !qx1Var.f8() && qx1Var.f == null && hh7Var2.F2() && !((xg2.T(qx1Var.e) && !qx1Var.e.megagroup) || xg2.p0(qx1Var.e) || arrayList62.isEmpty() || !hh7Var2.k.reactions.can_see_list || hh7Var2.w4());
                        if (hh7Var2.w3()) {
                            zvdVar3 = zvdVar5;
                            TLRPC.ChatFull P0 = qx1Var.getMessagesController().P0(-hh7Var2.d1());
                            if (P0 != null) {
                                if (!qx1Var.B()) {
                                    if (qx1Var.k4 != 5) {
                                        if (!qx1Var.f8()) {
                                            if (hh7Var2.o4()) {
                                                if (P0.available_reactions instanceof z0c) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        } else {
                            zvdVar3 = zvdVar5;
                            if (!hh7Var2.w4() && qx1Var.k4 != 5 && !qx1Var.B() && !qx1Var.f8() && hh7Var2.o4()) {
                                if ((r11 = qx1Var.y8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        z4 = (!z2 || qx1Var.f8() || qx1Var.e == null || !hh7Var2.a4() || !hh7Var2.B4() || hh7Var2.k3() || hh7Var2.z4() || hh7Var2.y4() || hh7Var2.k.media_unread || hh7Var2.R4() || ConnectionsManager.getInstance(qx1Var.getCurrentAccount()).getCurrentTime() - hh7Var2.k.date >= qx1Var.getMessagesController().r4.e1.f() || (!xg2.n0(qx1Var.e) && xg2.T(qx1Var.e)) || (chatFull = qx1Var.y8) == null || chatFull.participants_count > qx1Var.getMessagesController().r4.d1.f() || (hh7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || qx1Var.k4 == 3 || !hh7Var2.z() || xg2.p0(qx1Var.e)) ? false : true;
                        if (qx1Var.e != null && !hh7Var2.Z3() && xg2.p0(qx1Var.e) && xg2.A(qx1Var.getCurrentAccount(), qx1Var.e, 24)) {
                            long j2 = qx1Var.e.linked_monoforum_id;
                            hh7Var2.d1();
                        }
                        if (!z2 && qx1Var.e == null && qx1Var.h == null && (user = qx1Var.f) != null && !nee.D(user) && !nee.B(qx1Var.f) && !nee.u(qx1Var.f)) {
                            user2 = qx1Var.f;
                            if (!user2.bot && !nee.C(user2.id) && (((userFull = qx1Var.z8) == null || !userFull.read_dates_private) && !qx1Var.f8() && hh7Var2.a4() && hh7Var2.B4() && !hh7Var2.k3() && !hh7Var2.z4() && !hh7Var2.y4() && !hh7Var2.k.media_unread && !hh7Var2.R4() && qx1Var.getConnectionsManager().getCurrentTime() - hh7Var2.k.date < qx1Var.getMessagesController().r4.f1.f() && !(hh7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                z5 = true;
                                TLRPC.User user32 = qx1Var.f;
                                boolean z9 = ((user32 == null && (nee.B(user32) || nee.u(qx1Var.f))) || qx1Var.f8() || !hh7Var2.j3() || (hh7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                z6 = z3;
                                w66 J2 = w66.J(zvdVar2, qx1Var.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                    ri7 ri7Var = new ri7(bwdVar3.getContext(), qx1Var.getCurrentAccount(), hh7Var2, qx1Var.e);
                                    FrameLayout frameLayout = new FrameLayout(bwdVar3.getContext());
                                    frameLayout.addView(ri7Var, hyg.c(36.0f, -1));
                                    hh7Var3 = hh7Var2;
                                    w66 M = J2.M();
                                    c8 c8Var = new c8(0, bwdVar3.a, bwdVar3.getContext(), true, false);
                                    c8Var.setItemHeight(44);
                                    c8Var.k(oo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                                    c8Var.getTextView().setPadding(oo6.a0 ? 0 : an.M(40.0f), 0, oo6.a0 ? an.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(bwdVar3.getContext());
                                    LinearLayout linearLayout = new LinearLayout(bwdVar3.getContext());
                                    hrd.h(fqd.A8, bqdVar, linearLayout);
                                    linearLayout.setOrientation(1);
                                    qx1Var2 = qx1Var;
                                    pn9 a = ri7Var.a();
                                    frameLayout2.addView(c8Var);
                                    linearLayout.addView(frameLayout2);
                                    linearLayout.addView(new l8(bwdVar3.getContext(), bqdVar), hyg.o(-1, 8));
                                    frameLayout2.setOnClickListener(new ay8(J2, (byte) 1));
                                    arrayList = arrayList42;
                                    go0Var = go0Var22;
                                    arrayList2 = arrayList52;
                                    yvd yvdVar = new yvd(bwdVar3, ri7Var, qx1Var2, a, linearLayout, J2, M);
                                    w66Var = J2;
                                    bwdVar = bwdVar3;
                                    ri7Var.setOnClickListener(yvdVar);
                                    linearLayout.addView(a, hyg.o(-1, -2));
                                    M.q(linearLayout);
                                    w66Var.q(frameLayout);
                                    w66Var.k();
                                    bo1Var = bo1Var22;
                                    b = 2;
                                } else {
                                    bo1Var = bo1Var22;
                                    w66Var = J2;
                                    bwdVar = bwdVar3;
                                    boolean z10 = z9;
                                    go0Var = go0Var22;
                                    arrayList = arrayList42;
                                    qx1Var2 = qx1Var;
                                    arrayList2 = arrayList52;
                                    hh7Var3 = hh7Var2;
                                    b = 2;
                                    if (z5) {
                                        w66Var.r(new li7(bwdVar.getContext(), 0, hh7Var3, new uvd(bwdVar, (byte) 0), bwdVar.a), hyg.o(-1, 36));
                                        w66Var.k();
                                    } else if (z10) {
                                        w66Var.r(new li7(bwdVar.getContext(), 1, hh7Var3, new uvd(bwdVar, (byte) 2), bwdVar.a), hyg.o(-1, 36));
                                        w66Var.k();
                                    }
                                }
                                size = arrayList32.size();
                                for (i3 = 0; i3 < size; i3++) {
                                    w66Var.b(((Integer) arrayList32.get(i3)).intValue(), (CharSequence) arrayList.get(i3), new ktd(bwdVar, bo1Var, ((Integer) arrayList2.get(i3)).intValue(), b), false);
                                }
                                w66Var.W(fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar)));
                                w66Var.T(go0Var, d0g.k(bqdVar), false);
                                w66Var.b0();
                                ViewGroup viewGroup32 = w66Var.H;
                                bwdVar.W = viewGroup32;
                                viewGroup32.setPivotX(0.0f);
                                bwdVar.W.setPivotY(0.0f);
                                ViewGroup viewGroup42 = zvdVar3;
                                viewGroup42.addView(bwdVar.W, hyg.e(-2, -2, 51));
                                viewGroup = bwdVar.W;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new tjd((Object) bwdVar, (byte) 7));
                                    bwdVar.W.setOnTouchListener(new c7(bwdVar, (byte) 16));
                                }
                                if (z6) {
                                    qx1 qx1Var4 = qx1Var2;
                                    wk9 wk9Var = new wk9((qx1Var2.getUserConfig().e() > qx1Var2.a() ? 1 : (qx1Var2.getUserConfig().e() == qx1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, qx1Var2.getCurrentAccount(), bwdVar.a, bwdVar.getContext(), qx1Var4);
                                    wk9Var.a = true;
                                    wk9Var.setPadding(an.M(4.0f) + (oo6.a0 ? 0 : 24), an.M(4.0f), an.M(4.0f) + (oo6.a0 ? 24 : 0), an.M(22.0f));
                                    bwdVar2 = bwdVar;
                                    hh7 hh7Var6 = hh7Var3;
                                    wk9Var.setDelegate(new jqa(bwdVar2, qx1Var4, hh7Var6, wk9Var, (byte) 18));
                                    bwdVar2.T = wk9Var;
                                    viewGroup42.addView(wk9Var, hyg.e(-2, (int) ((wk9Var.getTopOffset() / an.p) + 52.0f + 22.0f), 51));
                                    z7 = true;
                                    wk9Var.m(hh7Var6, qx1Var4.y8, true);
                                    bwdVar2.T.setTransitionProgress(1.0f);
                                } else {
                                    bwdVar2 = bwdVar;
                                    z7 = true;
                                }
                                bwdVar2.e();
                                bwdVar2.g0 = new iw1(this, (byte) 6);
                                bwdVar2.show();
                                return z7;
                            }
                        }
                        z5 = false;
                        TLRPC.User user322 = qx1Var.f;
                        if (user322 == null) {
                        }
                        z6 = z3;
                        w66 J22 = w66.J(zvdVar2, qx1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList32.size();
                        while (i3 < size) {
                        }
                        w66Var.W(fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar)));
                        w66Var.T(go0Var, d0g.k(bqdVar), false);
                        w66Var.b0();
                        ViewGroup viewGroup322 = w66Var.H;
                        bwdVar.W = viewGroup322;
                        viewGroup322.setPivotX(0.0f);
                        bwdVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup422 = zvdVar3;
                        viewGroup422.addView(bwdVar.W, hyg.e(-2, -2, 51));
                        viewGroup = bwdVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        bwdVar2.e();
                        bwdVar2.g0 = new iw1(this, (byte) 6);
                        bwdVar2.show();
                        return z7;
                    }
                }
                qx1Var = qx1Var3;
                zvdVar2 = zvdVar;
                i2 = 51;
                I.W(fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar)));
                jo0 k22 = d0g.k(bqdVar);
                go0 go0Var222 = bwdVar3.J;
                I.T(go0Var222, k22, r11);
                I.b0();
                ViewGroup viewGroup222 = I.H;
                bwdVar3.U = viewGroup222;
                viewGroup222.setPivotX(0.0f);
                bwdVar3.U.setPivotY(0.0f);
                zvdVar5.addView(bwdVar3.U, hyg.e(-2, -2, i2));
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                qx1Var.Q6(hh7Var, arrayList322, arrayList422, arrayList522);
                bo1 bo1Var222 = new bo1(qx1Var, (byte) 11);
                hh7Var2 = bwdVar3.K;
                ArrayList arrayList622 = qx1Var.getMediaDataController().n;
                if (qx1Var.B()) {
                }
                if (hh7Var2.w3()) {
                }
                if (!z2) {
                }
                if (qx1Var.e != null) {
                    long j22 = qx1Var.e.linked_monoforum_id;
                    hh7Var2.d1();
                }
                if (!z2) {
                    user2 = qx1Var.f;
                    if (!user2.bot) {
                        z5 = true;
                        TLRPC.User user3222 = qx1Var.f;
                        if (user3222 == null) {
                        }
                        z6 = z3;
                        w66 J222 = w66.J(zvdVar2, qx1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList322.size();
                        while (i3 < size) {
                        }
                        w66Var.W(fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar)));
                        w66Var.T(go0Var, d0g.k(bqdVar), false);
                        w66Var.b0();
                        ViewGroup viewGroup3222 = w66Var.H;
                        bwdVar.W = viewGroup3222;
                        viewGroup3222.setPivotX(0.0f);
                        bwdVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup4222 = zvdVar3;
                        viewGroup4222.addView(bwdVar.W, hyg.e(-2, -2, 51));
                        viewGroup = bwdVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        bwdVar2.e();
                        bwdVar2.g0 = new iw1(this, (byte) 6);
                        bwdVar2.show();
                        return z7;
                    }
                }
                z5 = false;
                TLRPC.User user32222 = qx1Var.f;
                if (user32222 == null) {
                }
                z6 = z3;
                w66 J2222 = w66.J(zvdVar2, qx1Var.getResourceProvider(), null, !z2 || z4);
                if (z4) {
                }
                size = arrayList322.size();
                while (i3 < size) {
                }
                w66Var.W(fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar)));
                w66Var.T(go0Var, d0g.k(bqdVar), false);
                w66Var.b0();
                ViewGroup viewGroup32222 = w66Var.H;
                bwdVar.W = viewGroup32222;
                viewGroup32222.setPivotX(0.0f);
                bwdVar.W.setPivotY(0.0f);
                ViewGroup viewGroup42222 = zvdVar3;
                viewGroup42222.addView(bwdVar.W, hyg.e(-2, -2, 51));
                viewGroup = bwdVar.W;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                bwdVar2.e();
                bwdVar2.g0 = new iw1(this, (byte) 6);
                bwdVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // of2
    public final void N1(vf2 vf2Var, hj8 hj8Var) {
        TLRPC.Message message;
        if (vf2Var == null) {
            hj8Var.run();
            return;
        }
        hh7 messageObject = vf2Var.getMessageObject();
        if (messageObject == null || ((messageObject.z4() && !messageObject.k3()) || (message = messageObject.k) == null || message.rich_message == null)) {
            hj8Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // of2
    public final int O() {
        return this.a.k4;
    }

    @Override // of2
    public final String O0(vf2 vf2Var) {
        qx1 qx1Var;
        int i;
        if (vf2Var.getMessageObject() == null || (i = (qx1Var = this.a).Gc) == 0 || i != vf2Var.getMessageObject().i1() || qx1Var.Hc != 3) {
            return null;
        }
        return qx1Var.Jc;
    }

    @Override // of2
    public final void P(vf2 vf2Var) {
        hh7 primaryMessageObject = vf2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.sd(primaryMessageObject, false);
    }

    @Override // of2
    public final void P0(vf2 vf2Var) {
        if (vf2Var.getMessageObject().K3()) {
            R0();
            return;
        }
        qx1 qx1Var = this.a;
        if (qx1Var.E3 || qx1Var.E0 == null || qx1Var.getParentActivity() == null || qx1Var.fragmentView == null) {
            return;
        }
        if (qx1Var.N2 == null) {
            int indexOfChild = qx1Var.q1.indexOfChild(qx1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            ls5 D4 = qx1Var.D4(250.0f, 3, indexOfChild + 1, false);
            qx1Var.N2 = D4;
            D4.v(oo6.M0(2131748971, null));
        }
        hh7 messageObject = vf2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = vf2Var.getCurrentUser();
            float compactForwardHintTop = vf2Var.getCompactForwardHintTop();
            if (Float.isNaN(compactForwardHintTop)) {
                if (currentUser == null || currentUser.id != 0) {
                    compactForwardHintTop = an.M(22.0f);
                    if (!messageObject.a4() && vf2Var.E9 && vf2Var.p9 != null) {
                        compactForwardHintTop += an.M(20.0f);
                    }
                } else {
                    compactForwardHintTop = (vf2Var.getMeasuredHeight() - Math.max(0, vf2Var.getBottom() - ((View) vf2Var.getParent()).getMeasuredHeight())) - an.M(50.0f);
                }
            }
            if (qx1Var.F7(vf2Var, compactForwardHintTop) > an.M(80.0f)) {
                qx1Var.N2.z(qx1Var.E7(vf2Var, vf2Var.getForwardNameCenterX()), qx1Var.F7(vf2Var, compactForwardHintTop) - an.M(4.0f), true);
            }
        }
    }

    @Override // of2
    public final void P1(vf2 vf2Var) {
        hh7 messageObject = vf2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.m6();
        messageObject.M1 = true;
        vf2Var.N1();
        vf2Var.requestLayout();
        this.a.H0.M(messageObject, false, false);
    }

    @Override // of2
    public final int Q(vf2 vf2Var) {
        tw8 tw8Var;
        qx1 qx1Var = this.a;
        if (!qx1Var.Nd.f || (tw8Var = qx1Var.Wd) == null || tw8Var.n != vf2Var || tw8Var.a.getWidth() <= 0) {
            return 0;
        }
        return qx1Var.Wd.a.getHeight();
    }

    @Override // of2
    public final boolean Q0(vf2 vf2Var, TL_iv.PageBlock pageBlock) {
        hh7 messageObject;
        TLRPC.Message message;
        j6c j6cVar;
        if (vf2Var != null && pageBlock != null) {
            qx1 qx1Var = this.a;
            if (qx1Var.getParentActivity() != null && (messageObject = vf2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (j6cVar = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    j0a j0aVar = (j0a) arrayList2.get(i);
                    if (j0aVar instanceof w0a) {
                        arrayList.add(((w0a) j0aVar).w0);
                    } else if (j0aVar instanceof i1a) {
                        arrayList.add(((i1a) j0aVar).w0);
                    } else if (j0aVar instanceof o0a) {
                        ArrayList arrayList3 = ((o0a) j0aVar).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((d0a) obj).b);
                        }
                    } else if (j0aVar instanceof a1a) {
                        ArrayList arrayList4 = ((a1a) j0aVar).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((d0a) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.U1(null, qx1Var, null);
                    return s0.n1(null, null, null, null, null, null, null, indexOf, new gw1(qx1Var, arrayList), null, 0L, 0L, 0L, true, new fw1(j6cVar, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    @Override // of2
    public final void R(vf2 vf2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        qx1 qx1Var = this.a;
        if (qx1Var.getParentActivity() != null) {
            if (qx1Var.Ga == null) {
                yh9 yh9Var = new yh9(qx1Var.getParentActivity());
                qx1Var.Ga = yh9Var;
                qx1Var.q1.addView(yh9Var, hyg.e(-1, -1, 48));
            }
            yh9 yh9Var2 = qx1Var.Ga;
            HashMap hashMap = yh9Var2.a;
            ArrayList arrayList = yh9Var2.c;
            arrayList.clear();
            int i = yh9Var2.d;
            aee h = aee.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = c57.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    l8c l8cVar = (l8c) obj;
                    long j2 = l8cVar.peer.user_id;
                    if (j2 != 0 && wp7.w1(i).b2(Long.valueOf(l8cVar.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = wp7.w1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !cm3.B(j3)) {
                        if (cm3.D(dialog.id)) {
                            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(dialog.id));
                            if (b2 != null && !nee.v(b2) && !nee.z(b2) && !nee.C(b2.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-dialog.id));
                            if (O0 != null && !O0.forum && !xg2.r0(O0) && ((!O0.gigagroup || xg2.N(O0)) && (!xg2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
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
            String b = yh9.b(vf2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && cm3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                xh9 xh9Var = new xh9(yh9Var2, vf2Var, arrayList5, new eg9(yh9Var2, b, (byte) 8));
                xh9Var.setBounds(0, 0, yh9Var2.getMeasuredWidth(), yh9Var2.getMeasuredHeight());
                xh9Var.setCallback(yh9Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, xh9Var);
            }
        }
    }

    @Override // of2
    public final void R0() {
        qx1 qx1Var = this.a;
        qx1Var.o6();
        UndoView undoView = qx1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, qx1Var.q6, null);
    }

    @Override // of2
    public final void S0(vf2 vf2Var) {
        qx1 qx1Var = this.a;
        if (!qx1Var.getMessagesController().n5()) {
            df dfVar = new df(3, null, qx1Var.getParentActivity());
            dfVar.r(200L);
            qx1Var.getMessagesController().T0(new ho7(this, dfVar, vf2Var, (byte) 12));
        } else {
            if (vf2Var.getMessageObject() != null) {
                vf2Var.getMessageObject().u2 = Boolean.FALSE;
            }
            vf2Var.b4();
        }
    }

    @Override // of2
    public final boolean S1(hh7 hh7Var) {
        return !this.a.s.containsKey(hh7Var);
    }

    @Override // of2
    public final ay1 T() {
        return this.a.ad;
    }

    @Override // of2
    public final void T0(vf2 vf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.v6(vf2Var, reactionCount, z, f, f2);
    }

    @Override // of2
    public final void U(hh7 hh7Var) {
        this.a.s.put(hh7Var, Boolean.TRUE);
    }

    @Override // of2
    public final void U1(vf2 vf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        a aVar;
        hh7 messageObject;
        if (chat == null) {
            return;
        }
        qx1 qx1Var = this.a;
        aVar = ((e) qx1Var).actionBar;
        if (aVar.D() || qx1Var.m8()) {
            qx1Var.cb(vf2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = vf2Var.getMessageObject()) == null || hh7.E0(messageObject.k) == 1271266957) {
            g(vf2Var, chat, i, z);
        } else {
            qx1Var.Pa(cm3.n(messageObject.k.from_id));
        }
    }

    @Override // of2
    public final void V(vf2 vf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        ws1 ws1Var;
        int i;
        jr7 jr7Var;
        hh7 messageObject = vf2Var.getMessageObject();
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
                        TLRPC.TL_message V5 = qx1.V5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            V5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            V5.attachPath = message.attachPath;
                        }
                        V5.media = tL_messageExtendedMedia.media;
                        V5.noforwards = true;
                        arrayList.add(new hh7(messageObject.K1, V5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer s0 = PhotoViewer.s0();
                qx1 qx1Var = this.a;
                s0.U1(null, qx1Var, qx1Var.Na);
                PhotoViewer.s0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.qb);
                return;
            }
            return;
        }
        qx1 qx1Var2 = this.a;
        e31 e31Var = qx1Var2.Kc;
        if (e31Var != null) {
            e31Var.a(true);
            qx1Var2.Kc = null;
        }
        if (vf2Var.getMessageObject() == null) {
            qx1Var2.Kc = null;
            ws1Var = null;
        } else {
            ws1Var = new ws1(qx1Var2, vf2Var.getMessageObject().i1(), vf2Var, b);
            qx1Var2.Kc = ws1Var;
        }
        i = ((e) this.a).currentAccount;
        tfb v = tfb.v(i, false);
        Objects.requireNonNull(ws1Var);
        sq1 sq1Var = new sq1(ws1Var, (byte) 11);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        bqd F = tfb.F();
        if (messageObject == null || context == null) {
            jr7Var = null;
        } else {
            long E0 = hh7.E0(messageObject.k);
            int i1 = messageObject.i1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = wp7.w1(v.a).n1(E0);
            tL_inputInvoiceMessage.msg_id = i1;
            icd icdVar = new icd();
            JSONObject u = nz0.u(F, false);
            if (u != null) {
                e1c e1cVar = new e1c();
                icdVar.theme_params = e1cVar;
                e1cVar.data = u.toString();
            }
            icdVar.invoice = tL_inputInvoiceMessage;
            jr7Var = new jr7(v, ConnectionsManager.getInstance(v.a).sendRequest(icdVar, new rw0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) sq1Var, (byte) 23)), (byte) 24);
        }
        if (jr7Var != null) {
            ws1Var.b = jr7Var;
            ws1Var.d();
        }
    }

    @Override // of2
    public final void V0(vf2 vf2Var) {
        int i;
        yi2 yi2Var;
        ch7 ch7Var;
        int i2;
        qx1 qx1Var = this.a;
        yh9 yh9Var = qx1Var.Ga;
        if (yh9Var != null) {
            HashMap hashMap = yh9Var.a;
            xh9 xh9Var = (xh9) hashMap.get(yh9.b(vf2Var));
            p51 p51Var = null;
            hh7 hh7Var = xh9Var != null ? xh9Var.I : null;
            xh9 xh9Var2 = (xh9) qx1Var.Ga.a.get(yh9.b(vf2Var));
            long j = (xh9Var2 == null || (i2 = xh9Var2.V) == -1) ? 0L : xh9Var2.x[i2].d;
            if (hh7Var != null && j != 0) {
                Activity parentActivity = qx1Var.getParentActivity();
                i = ((e) qx1Var).currentAccount;
                if (!dl.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (hh7Var.g1() == 0 || (ch7Var = (ch7) qx1Var.U6.f(hh7Var.g1())) == null) ? null : ch7Var.d;
                    if (arrayList == null) {
                        arrayList = cz6.s(hh7Var);
                    }
                    boolean z = j == aee.h(aee.w0).n;
                    long j2 = j;
                    yi2 yi2Var2 = new yi2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        yi2Var2.run();
                        yi2Var = null;
                    } else {
                        yi2Var = yi2Var2;
                    }
                    p51Var = w51.v(qx1Var.getParentActivity(), qx1Var, null, 1, j2, 1, qx1Var.getThemedColor(fqd.oj), qx1Var.getThemedColor(fqd.qj), 5000, false, yi2Var);
                    p51Var.k = true;
                    p51Var.k(p51Var.e instanceof a51);
                }
            }
            xh9 xh9Var3 = (xh9) hashMap.get(yh9.b(vf2Var));
            if (xh9Var3 != null) {
                if (p51Var == null) {
                    xh9Var3.V = -1;
                    xh9Var3.d();
                    return;
                }
                t41 t41Var = p51Var.e;
                if (!(t41Var instanceof w41)) {
                    xh9Var3.d();
                    return;
                }
                w41 w41Var = (w41) t41Var;
                xh9Var3.a0 = w41Var;
                w41Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = xh9Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(xh9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // of2
    public final void V1(vf2 vf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        qx1 qx1Var = this.a;
        qx1Var.getSendMessagesHelper().m0(true, vf2Var.getMessageObject(), keyboardInlineButton, null, null, qx1Var);
    }

    @Override // of2
    public final void W(vf2 vf2Var, TLRPC.User user, float f, float f2) {
        a aVar;
        qx1 qx1Var = this.a;
        aVar = ((e) qx1Var).actionBar;
        boolean z = true;
        if (aVar.D() || qx1Var.m8()) {
            qx1Var.cb(vf2Var, f, f2, true);
            return;
        }
        if (vf2Var != null && vf2Var.getMessageObject() != null && vf2Var.getMessageObject().C4()) {
            q1(vf2Var, 10);
            return;
        }
        if (!xg2.c0(qx1Var.e) && !qx1Var.u8()) {
            z = false;
        }
        l(user, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // of2
    public final boolean W1(vf2 vf2Var, final TLRPC.User user) {
        char c;
        int i;
        qe0 b;
        int i2;
        hu1 hu1Var;
        gu1 gu1Var;
        final byte b2 = 0;
        if (!f()) {
            return false;
        }
        qx1 qx1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (qx1Var.e == null || ((hu1Var = qx1Var.h1) != null && hu1Var.getVisibility() == 0) || ((gu1Var = qx1Var.X) != null && gu1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = qx1Var.e;
        ?? r4 = (chat == null || !(qx1Var.w4 == 0 || qx1Var.B4) || (xg2.T(chat) && !qx1Var.e.megagroup)) ? 0 : 1;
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
        TLRPC.UserFull c2 = qx1Var.getMessagesController().c2(user.id);
        if (c2 != null) {
            b = qe0.c(user, c2, we0VarArr);
            if (!lq4.h(b)) {
                i2 = ((e) qx1Var).classGuid;
                b = qe0.b(user, i2, we0VarArr);
            }
        } else {
            i = ((e) qx1Var).classGuid;
            b = qe0.b(user, i, we0VarArr);
        }
        if (lq4.h(b)) {
            lq4.p().H((ViewGroup) qx1Var.fragmentView, qx1Var.Na, b, new dg((Object) this, (Object) vf2Var, (Object) user, (byte) 15));
            return true;
        }
        w66 K = w66.K(qx1Var, vf2Var);
        K.b(R.drawable.msg_openprofile, oo6.M0(2131747351, null), new Runnable(this) { // from class: nw1
            public final /* synthetic */ ax1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                ax1 ax1Var = this.b;
                switch (b5) {
                    case 0:
                        ax1Var.l(user2, false);
                        break;
                    case 1:
                        ax1Var.c(user2);
                        break;
                    default:
                        ax1Var.a.Na(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, oo6.M0(2131745157, null), new cr1(this, vf2Var, user, (byte) 4), false);
        K.l(R.drawable.msg_mention, oo6.M0(2131748248, null), new Runnable(this) { // from class: nw1
            public final /* synthetic */ ax1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                ax1 ax1Var = this.b;
                switch (b5) {
                    case 0:
                        ax1Var.l(user2, false);
                        break;
                    case 1:
                        ax1Var.c(user2);
                        break;
                    default:
                        ax1Var.a.Na(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, oo6.M0(2131753712, null), new Runnable(this) { // from class: nw1
            public final /* synthetic */ ax1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                ax1 ax1Var = this.b;
                switch (b5) {
                    case 0:
                        ax1Var.l(user2, false);
                        break;
                    case 1:
                        ax1Var.c(user2);
                        break;
                    default:
                        ax1Var.a.Na(user2);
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

    @Override // of2
    public final void Y(int i) {
        int i2;
        SpannableStringBuilder X2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        qx1 qx1Var = this.a;
        try {
            if (i == 0) {
                qx1Var.A5();
                av1 av1Var = qx1Var.S3;
                if (av1Var != null) {
                    av1Var.l(0L, 84, null, new iw1(this, b3));
                    qx1Var.S3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = oo6.x(qx1Var.getMessagesController().N3, true);
                if (qx1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) qx1Var).currentAccount;
                    X2 = an.X2(oo6.G(j5e.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) qx1Var).currentAccount;
                    X2 = an.X2(oo6.G(j5e.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                w51.b0(qx1Var).G(R.raw.transcribe, 6, X2).k(true);
                qx1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = oo6.x(qx1Var.getMessagesController().N3, true);
                w51 b0 = w51.b0(qx1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) an.X2(oo6.G(qx1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? an.S2(oo6.M0(2131743417, null), -1, 0, new iw1(this, b2), null) : qx1Var.getMessagesController().N3 <= 0 ? "" : an.S2(oo6.a0(null, null, 2131743416, x2), -1, 0, new iw1(this, b), null));
                b0.getClass();
                w41 w41Var = new w41(b0.X(), b0.c);
                w41Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                w41Var.b.setText(append);
                w41Var.b.setSingleLine(false);
                w41Var.b.setMaxLines(6);
                b0.b(w41Var, 7000).k(true);
                oz0.H.a();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (xg2.t0(r1) != false) goto L82;
     */
    @Override // of2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y0(vf2 vf2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        ch7 ch7Var;
        int i4;
        qx1 qx1Var = this.a;
        if (qx1Var.getParentActivity() == null) {
            return;
        }
        z3e z3eVar = qx1Var.k2;
        boolean z = true;
        if (z3eVar != null && qx1Var.w4 == 0 && (vf2Var.r6 || vf2Var.s6)) {
            z3eVar.k(vf2Var.getMessageObject().f2(), true);
            return;
        }
        if (qx1Var.getMessagesController().B2()) {
            i4 = ((e) qx1Var).currentAccount;
            i5.b(i4);
            return;
        }
        du1 du1Var = qx1Var.e0;
        if (du1Var != null) {
            du1Var.W();
        }
        hh7 messageObject = vf2Var.getMessageObject();
        int i5 = qx1Var.k4;
        if (i5 == 2) {
            qx1Var.w9.n(messageObject.i1());
            qx1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && qx1Var.h4 == 2) || !((!nee.B(qx1Var.f) && !nee.D(qx1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (nee.B(qx1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                qx1Var.Aa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (qx1Var.k4 == 7 && qx1Var.h4 == 2) {
                qx1Var.Fa(messageObject);
                return;
            } else {
                qx1Var.Ga(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.g1() == 0 || (ch7Var = (ch7) qx1Var.U6.f(messageObject.g1())) == null) ? null : ch7Var.d;
        if (arrayList == null) {
            arrayList = cz6.s(messageObject);
        }
        if (qx1Var.getMessagesController().r5()) {
            int i6 = messageObject.K1;
            if (!messageObject.C4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long E0 = hh7.E0(message2);
                TLRPC.Chat O0 = wp7.w1(i6).O0(Long.valueOf(-E0));
                if (O0 == null || !O0.noforwards) {
                    if (E0 >= 0 || !xg2.V(O0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = cm3.n(peer);
                            TLRPC.Chat O02 = wp7.w1(i6).O0(Long.valueOf(-n));
                            if (n < 0) {
                                if (O02 != null) {
                                }
                                if (xg2.V(O02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    qx1Var.showDialog(new uw1(this, qx1Var.getParentActivity(), qx1Var, arrayList, xg2.T(qx1Var.e), z2, qx1Var.Na, z2, messageObject));
                    Activity parentActivity = qx1Var.getParentActivity();
                    i2 = ((e) qx1Var).classGuid;
                    an.l3(parentActivity, i2);
                    qx1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        qx1Var.showDialog(new uw1(this, qx1Var.getParentActivity(), qx1Var, arrayList, xg2.T(qx1Var.e), z22, qx1Var.Na, z22, messageObject));
        Activity parentActivity2 = qx1Var.getParentActivity();
        i2 = ((e) qx1Var).classGuid;
        an.l3(parentActivity2, i2);
        qx1Var.fragmentView.requestLayout();
    }

    @Override // of2
    public final boolean Y1(vf2 vf2Var) {
        hh7 messageObject = vf2Var == null ? null : vf2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        qx1 qx1Var = this.a;
        return (qx1Var.k4 == 1 || qx1Var.i8() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // of2
    public final boolean Z() {
        return this.a.k4 == 0;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        qx1 qx1Var = this.a;
        du1 du1Var = qx1Var.e0;
        if (du1Var != null) {
            CharSequence fieldText = du1Var.getFieldText();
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
            String K = xg2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                qx1Var.e0.setFieldText(spannableStringBuilder);
                an.i3(new iw1(this, (byte) 7), 200L);
            }
        }
    }

    @Override // of2
    public final CharacterStyle a0(vf2 vf2Var) {
        qx1 qx1Var;
        int i;
        if (vf2Var.getMessageObject() == null || (i = (qx1Var = this.a).Gc) == 0 || i != vf2Var.getMessageObject().i1() || qx1Var.Hc != 1) {
            return null;
        }
        return qx1Var.Ic;
    }

    @Override // of2
    public final void a1(vf2 vf2Var, ArrayList arrayList, int i, int i2, int i3) {
        hh7 messageObject = vf2Var.getMessageObject();
        if (messageObject != null) {
            int a = jy8.a(messageObject);
            boolean a2 = wzf.a(a, 7);
            qx1 qx1Var = this.a;
            if (a2) {
                w51.b0(qx1Var).Q(R.raw.e_hand_2, 36, jy8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                qx1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                vf2Var.Y(true);
                return;
            }
            if (qx1Var.getParentActivity() != null) {
                if (qx1Var.G2 == null) {
                    int indexOfChild = qx1Var.q1.indexOfChild(qx1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ls5 D4 = qx1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    qx1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<tf2> pollButtons = vf2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        tf2 tf2Var = pollButtons.get(i4);
                        float y = ((vf2Var.getY() + tf2Var.b) - an.M(4.0f)) - qx1Var.Y9;
                        qx1Var.J2 = an.M(13.3f) + tf2Var.a;
                        int h = wr1.h(6.0f, tf2Var.b, i3);
                        qx1Var.K2 = h;
                        if (y > 0.0f) {
                            i2 = qx1Var.J2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        qx1Var.E0.C0(0, (int) f, null);
                        qx1Var.I2 = vf2Var;
                        return;
                    }
                }
                qx1Var.Fc(vf2Var, i, i2, i3);
            }
        }
    }

    @Override // of2
    public final boolean b() {
        a aVar;
        a aVar2;
        boolean z;
        qx1 qx1Var = this.a;
        aVar = ((e) qx1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) qx1Var).actionBar;
        if (aVar2.D() || qx1Var.m8()) {
            return false;
        }
        z = ((e) qx1Var).inPreviewMode;
        return !z;
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        qx1 qx1Var = this.a;
        du1 du1Var = qx1Var.e0;
        if (du1Var != null) {
            CharSequence fieldText = du1Var.getFieldText();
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
            String p = nee.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(jl4.q(nee.k(user, false), " "));
                spannableString.setSpan(new gbe(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            qx1Var.e0.setFieldText(spannableStringBuilder);
            an.i3(new iw1(this, (byte) 8), 200L);
        }
    }

    @Override // of2
    public final boolean c0() {
        boolean z;
        qx1 qx1Var = this.a;
        if (qx1Var.m8()) {
            return false;
        }
        z = ((e) qx1Var).inPreviewMode;
        return !z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // of2
    public final void c2(vf2 vf2Var, float f, float f2) {
        hh7 messageObject = vf2Var.getMessageObject();
        int i = messageObject.D;
        qx1 qx1Var = this.a;
        if (i != 16) {
            qx1Var.f6(vf2Var, true, false, f, f2, messageObject.U3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = qx1Var.f;
            if (user != null) {
                boolean V4 = messageObject.V4();
                TLRPC.UserFull userFull = qx1Var.z8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                wpe.m(user, V4, i2, qx1Var.getParentActivity(), qx1Var.getMessagesController().c2(qx1Var.f.id), qx1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(qx1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(cm3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.i1();
        df dfVar = new df(3, null, qx1Var.getParentActivity());
        qed qedVar = new qed();
        qedVar.call = tL_inputGroupCallInviteMessage;
        qedVar.limit = qx1Var.getMessagesController().r4.M3.f();
        dfVar.setOnCancelListener(new xv0(this, qx1Var.getConnectionsManager().sendRequest(qedVar, new dq0((Object) this, (Object) dfVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        dfVar.r(600L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(vf2 vf2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        bqd bqdVar;
        TLRPC.User currentUser = vf2Var.getCurrentUser();
        qx1 qx1Var = this.a;
        qx1Var.getUserConfig().f();
        if (!an.G1(qx1Var.getParentActivity()) || (chat = qx1Var.e) == null || currentUser == null || xg2.V(chat)) {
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
                z = channelParticipant.promoted_by == qx1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == qx1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = qx1Var.getParentActivity();
                i = ((e) qx1Var).currentAccount;
                long j = -qx1Var.e.id;
                bqdVar = ((e) qx1Var).resourceProvider;
                xld.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, bqdVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (xg2.T(qx1Var.e)) {
                    nxc nxcVar = new nxc();
                    qx1Var.getMessagesController();
                    nxcVar.channel = wp7.k1(qx1Var.e);
                    nxcVar.participant = qx1Var.getMessagesController().n1(currentUser.id);
                    qx1Var.getConnectionsManager().sendRequestTyped(nxcVar, new oc(b), new ui2((Object) this, (Object) vf2Var, (byte) 8));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == qx1Var.getUserConfig().e();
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
        Activity parentActivity2 = qx1Var.getParentActivity();
        i = ((e) qx1Var).currentAccount;
        long j2 = -qx1Var.e.id;
        bqdVar = ((e) qx1Var).resourceProvider;
        xld.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, bqdVar);
    }

    @Override // of2
    public final void d0(hh7 hh7Var) {
        if (hh7.X4(hh7Var.k)) {
            this.a.Pb(hh7Var, true);
        }
    }

    @Override // of2
    public final void d2() {
        this.a.Y7();
    }

    public final void e(vf2 vf2Var, boolean z, boolean z2, boolean z3) {
        hh7 primaryMessageObject;
        int i;
        int i2;
        rt1 rt1Var;
        if (vf2Var == null || (primaryMessageObject = vf2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        qx1 qx1Var = this.a;
        ot1 ot1Var = qx1Var.E0;
        if (ot1Var != null && (rt1Var = qx1Var.G0) != null && rt1Var.y < 0) {
            for (int childCount = ot1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = qx1Var.E0.getChildAt(childCount);
                qx1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && p2g.d(childAt)) {
                    i2 = qx1Var.r7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && vf2Var.getCurrentMessagesGroup() == null) {
            rt1 rt1Var2 = qx1Var.G0;
            if (z3) {
                qx1Var.E0.getClass();
                rt1Var2.h1(RecyclerView.U(vf2Var), vf2Var.getTop() - ((int) qx1Var.Y9), false);
            } else {
                rt1Var2.g1(i, i2);
            }
        }
        qx1Var.g1 = z2;
        qx1Var.sd(primaryMessageObject, false);
        qx1Var.g1 = false;
    }

    @Override // of2
    public final void e0(String str) {
        qx1 qx1Var = this.a;
        hu1 hu1Var = qx1Var.h1;
        if (hu1Var == null || hu1Var.getVisibility() != 0) {
            gu1 gu1Var = qx1Var.X;
            if ((gu1Var == null || gu1Var.getVisibility() != 0) && qx1Var.e0 != null && str != null && str.length() > 0) {
                qx1Var.e0.setFieldText("@" + str + " ");
                qx1Var.e0.u1();
            }
        }
    }

    @Override // of2
    public final void e1(vf2 vf2Var, float f, float f2) {
        xh9 xh9Var;
        yh9 yh9Var = this.a.Ga;
        if (yh9Var == null || (xh9Var = (xh9) yh9Var.a.get(yh9.b(vf2Var))) == null) {
            return;
        }
        uh9[] uh9VarArr = xh9Var.x;
        RectF rectF = xh9Var.r;
        if (xh9Var.Q) {
            float f3 = (f - rectF.left) + xh9Var.Y;
            float f4 = (f2 - rectF.top) + xh9Var.Z;
            int b = (((float) (-an.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : lzg.b((int) Math.floor((f3 - (an.M(9.0f) - (an.M(11.0f) / 2.0f))) / an.M(53.0f)), 0, uh9VarArr.length - 1);
            if (xh9Var.V != b) {
                xh9Var.a.performHapticFeedback(3, 1);
                xh9Var.V = b;
                int i = 0;
                while (i < uh9VarArr.length) {
                    uh9 uh9Var = uh9VarArr[i];
                    boolean z = b == i;
                    if (uh9Var.p != z) {
                        ValueAnimator valueAnimator = uh9Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        uh9Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(uh9Var.o, z ? 1.0f : 0.0f);
                        uh9Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        uh9Var.n.addUpdateListener(uh9Var);
                        uh9Var.n.setInterpolator(wh9.a);
                        uh9Var.n.start();
                    }
                    uh9 uh9Var2 = uh9VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (uh9Var2.m != z2) {
                        ValueAnimator valueAnimator2 = uh9Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        uh9Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(uh9Var2.l, z2 ? 1.0f : 0.0f);
                        uh9Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        uh9Var2.k.addUpdateListener(uh9Var2);
                        uh9Var2.k.setInterpolator(wh9.a);
                        uh9Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    @Override // of2
    public final void e2(vf2 vf2Var) {
        qx1 qx1Var = this.a;
        qx1Var.gb.k(vf2Var, qx1Var, true);
        qx1Var.E0.P0(false);
    }

    public final boolean f() {
        qx1 qx1Var = this.a;
        if (nee.D(qx1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = qx1Var.e;
        if (chat != null) {
            return !xg2.T(chat) || qx1Var.e.megagroup;
        }
        return false;
    }

    @Override // of2
    public final void f0(vf2 vf2Var, int i) {
        boolean z = vf2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        qx1 qx1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) vf2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (qx1Var.q6 != j) {
                qx1Var.presentFragment(qx1.ra(j));
            } else {
                qx1Var.t1.e(false, false);
            }
        }
        if (vf2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            qx1Var.presentFragment(ProfileActivity.m3(((TLRPC.TL_messageMediaGiveawayResults) vf2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // of2
    public final void f1(vf2 vf2Var) {
        tw8 tw8Var = this.a.Wd;
        if (tw8Var == null || tw8Var.n != vf2Var) {
            return;
        }
        tw8Var.x.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(vf2 vf2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        ws1 ws1Var;
        ws1 ws1Var2;
        pi4 pi4Var;
        qx1 qx1Var = this.a;
        TLRPC.Chat chat2 = qx1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                jt1 jt1Var = qx1Var.t1;
                if (jt1Var != null && i == 0) {
                    jt1Var.e(false, false);
                    return;
                } else {
                    if (vf2Var.getMessageObject() != null) {
                        qx1Var.l(i, vf2Var.getMessageObject().i1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !qx1Var.u8()) {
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
        q22 q22Var = qx1Var.g4;
        if (q22Var != null) {
            hh7 messageObject = vf2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.i1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = q22Var.r.getCurrentAccount();
                    String str = q22Var.y;
                    long E0 = hh7.E0(messageObject.k);
                    int i1 = messageObject.i1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = mi4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        pi4Var = null;
                    } else {
                        pi4Var = new pi4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        pi4Var.k = E0;
                        pi4Var.l = i1;
                    }
                    if (pi4Var != null) {
                        si4 si4Var = mi4.h;
                        bf bfVar = new bf(currentAccount, (Object) pi4Var, (byte) 25);
                        si4Var.b = bundle;
                        si4Var.c = bfVar;
                    }
                }
            }
        }
        if (z) {
            e31 e31Var = qx1Var.Kc;
            if (e31Var != null) {
                e31Var.a(true);
                qx1Var.Kc = null;
            }
            if (vf2Var != null && vf2Var.getMessageObject() != null) {
                ws1Var2 = new ws1(qx1Var, vf2Var.getMessageObject().i1(), vf2Var, (byte) 0);
                qx1Var.Kc = ws1Var2;
                if (qx1Var.getMessagesController().C(bundle, qx1Var, vf2Var.getMessageObject(), ws1Var2)) {
                    return;
                }
                qx1 qx1Var2 = new qx1(bundle);
                if (ws1Var2 == null || i2 == 0) {
                    qx1Var.presentFragment(qx1Var2);
                    return;
                }
                ws1 ws1Var3 = ws1Var2;
                an.i3(new ek7((Object) this, (Object) ws1Var3, (Object) chat, i2, (Object) qx1Var2, (byte) 9), 5000L);
                ws1Var3.d();
                return;
            }
            ws1Var = null;
            qx1Var.Kc = null;
        } else {
            ws1Var = null;
        }
        ws1Var2 = ws1Var;
        if (qx1Var.getMessagesController().C(bundle, qx1Var, vf2Var.getMessageObject(), ws1Var2)) {
        }
    }

    @Override // of2
    public final boolean g1(vf2 vf2Var, final i8c i8cVar, final boolean z) {
        int i;
        int i2;
        boolean x3 = hh7.x3(vf2Var.getMessageObject().k);
        qx1 qx1Var = this.a;
        if (x3) {
            TLRPC.Message message = vf2Var.getMessageObject().k;
            long n = cm3.n(message != null ? message.from_id : null);
            w51 b0 = w51.b0(qx1Var);
            i2 = ((e) qx1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, an.X2(oo6.a0(null, null, 2131743534, cm3.k(i2, n)))).k(true);
            return false;
        }
        if (!vf2Var.getMessageObject().q()) {
            TLRPC.Message message2 = vf2Var.getMessageObject().k;
            long n2 = cm3.n(message2 != null ? message2.from_id : null);
            w51 b02 = w51.b0(qx1Var);
            i = ((e) qx1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, an.X2(oo6.a0(null, null, 2131743535, cm3.k(i, n2)))).k(true);
            return false;
        }
        if (!qx1Var.getUserConfig().p()) {
            w51.b0(qx1Var).Q(R.raw.star_premium_2, 36, an.S2(oo6.M0(2131743511, null), -1, 2, new iw1(this, (byte) 5), null)).k(true);
            return false;
        }
        final long M = xg2.M(qx1Var.e, qx1Var.y8, true);
        final xoa sendMessagesHelper = qx1Var.getSendMessagesHelper();
        final hh7 messageObject = vf2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(hh7.E0(messageObject.k)), Integer.valueOf(messageObject.i1()), Integer.valueOf(i8cVar.id));
        sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
        rad radVar = new rad();
        radVar.completed = new ArrayList<>();
        radVar.incompleted = new ArrayList<>();
        radVar.msg_id = messageObject.i1();
        radVar.peer = sendMessagesHelper.getMessagesController().n1(hh7.E0(messageObject.k));
        if (z) {
            radVar.completed.add(Integer.valueOf(i8cVar.id));
        } else {
            radVar.incompleted.add(Integer.valueOf(i8cVar.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(radVar, new RequestDelegate() { // from class: kma
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                xoa xoaVar = xoa.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final ms7 messagesStorage = xoaVar.getMessagesStorage();
                    hh7 hh7Var = messageObject;
                    final long E0 = hh7.E0(hh7Var.k);
                    final int i1 = hh7Var.i1();
                    final int i3 = i8cVar.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    iv3 iv3Var = messagesStorage.a;
                    final long j = M;
                    iv3Var.b(new Runnable() { // from class: qr7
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
                            ms7 ms7Var = ms7.this;
                            long j2 = E0;
                            int i4 = i1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = ms7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            hh7.n6(ms7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = ms7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                hh7.E5(TLdeserialize);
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
                                                    lk4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (ms7Var.v0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (ms7Var.v0(5, j2)) {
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
                                if (ms7Var.v0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = ms7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            lk4.g(e, true);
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
                                            hh7.n6(ms7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = ms7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        lk4.g(e, true);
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
                    xoaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                }
                an.h3(new td4((Object) xoaVar, hash, z2, (byte) 4));
            }
        });
        return true;
    }

    public final void h(vf2 vf2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, vf2Var.getMessageObject(), null)) {
                eVar.presentFragment(new qx1(bundle));
            }
        }
    }

    @Override // of2
    public final void h0(vf2 vf2Var) {
        hh7 messageObject = vf2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = oo6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = oo6.M0(2131746158, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        hh7.d(spannableStringBuilder, false);
        ch7 currentMessagesGroup = vf2Var.getCurrentMessagesGroup();
        qx1 qx1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((zg7) arrayList.get(i)).l & 1) != 0) {
                    hh7 hh7Var = (hh7) currentMessagesGroup.d.get(i);
                    if (hh7Var != messageObject) {
                        int childCount = qx1Var.E0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = qx1Var.E0.getChildAt(i2);
                            if (childAt instanceof vf2) {
                                vf2 vf2Var2 = (vf2) childAt;
                                if (hh7Var.U(vf2Var2.getMessageObject())) {
                                    vf2Var = vf2Var2;
                                }
                            }
                        }
                        messageObject = hh7Var;
                    }
                } else {
                    i++;
                }
            }
        }
        qx1Var.Ac(messageObject, spannableStringBuilder, 1);
        vf2Var.a4(1, false, true);
    }

    @Override // of2
    public final boolean h1() {
        qx1 qx1Var = this.a;
        return qx1Var.q1.getMeasuredWidth() > qx1Var.q1.getMeasuredHeight();
    }

    @Override // of2
    public final void h2(vf2 vf2Var, boolean z, boolean z2) {
        e(vf2Var, z, true, z2);
    }

    @Override // of2
    public final boolean i() {
        return false;
    }

    @Override // of2
    public final boolean i1(hh7 hh7Var) {
        yv1 yv1Var;
        qx1 qx1Var = this.a;
        if (qx1Var.Pb != 0 && hh7Var.i1() == qx1Var.Pb && hh7.E0(hh7Var.k) == qx1Var.q6 && qx1Var.k4 == 0) {
            return true;
        }
        return (hh7.E0(hh7Var.k) == 1271266957 || ((yv1Var = qx1Var.H0) != null && yv1Var.R)) && qx1Var.k4 != 7;
    }

    @Override // of2
    public final boolean i2(int i) {
        boolean z;
        ww5 ww5Var;
        ww5 ww5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        qx1 qx1Var = this.a;
        z = ((e) qx1Var).inPreviewMode;
        if (!z || !qx1Var.sa) {
            return !b();
        }
        ww5Var = ((e) qx1Var).parentLayout;
        if (ww5Var != null) {
            ww5Var2 = ((e) qx1Var).parentLayout;
            ((ActionBarLayout) ww5Var2).p();
        }
        return true;
    }

    @Override // of2
    public final void j() {
        org.telegram.messenger.a.t();
        boolean z = z31.a;
        org.telegram.messenger.a.q();
        f31.u(this.a.getParentActivity(), z31.g);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // of2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j0(vf2 vf2Var, boolean z) {
        hh7 messageObject;
        ch7 currentMessagesGroup = vf2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (hh7) arrayList.get(0);
                if (messageObject != null) {
                    qx1 qx1Var = this.a;
                    boolean z2 = !qx1Var.zd && messageObject.i1() == qx1Var.yd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - qx1Var.Ad > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = vf2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // of2
    public final boolean j1(vf2 vf2Var, int i) {
        qx1 qx1Var = this.a;
        return qx1Var.Gc != 0 && vf2Var.getMessageObject() != null && qx1Var.Gc == vf2Var.getMessageObject().i1() && qx1Var.Hc == i;
    }

    @Override // of2
    public final boolean j2(vf2 vf2Var, hh7 hh7Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        ifa ifaVar;
        ls5 ls5Var;
        q22 q22Var;
        boolean z;
        long j2;
        q22 q22Var2;
        if (hh7Var.e5() || hh7Var.r4()) {
            jfa jfaVar = this.a.Ia;
            if (jfaVar == null || jfaVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!hh7Var.a4()) {
                            w51.b0(this.a).w(R.drawable.tooltip_sound, oo6.M0(2131742959, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ia = new jfa(this.a.getParentActivity());
                jfa jfaVar2 = this.a.Ia;
                ap1 Pb = !hh7Var.a4() ? this.a.Pb(hh7Var, true) : null;
                yi2 Ob = !hh7Var.a4() ? this.a.Ob(hh7Var) : null;
                Activity activity = jfaVar2.a;
                hfa hfaVar = jfaVar2.c;
                jfaVar2.c0 = Pb;
                jfaVar2.d0 = Ob;
                ifa ifaVar2 = jfaVar2.R;
                if (ifaVar2 != null) {
                    hfaVar.removeView(ifaVar2);
                    jfaVar2.R = null;
                }
                jfaVar2.S = vf2Var;
                hh7 messageObject = vf2Var.getMessageObject();
                jfaVar2.Q = messageObject;
                jfaVar2.W = messageObject != null && messageObject.s4();
                vf2 vf2Var2 = jfaVar2.S;
                jfaVar2.P = vf2Var2 != null ? vf2Var2.getResourcesProvider() : null;
                if (jfaVar2.S != null) {
                    jfaVar2.Y = 0.0f;
                    jfaVar2.Z = vf2Var.h;
                    if (vf2Var.getParent() instanceof View) {
                        View view = (View) vf2Var.getParent();
                        jfaVar2.Y = view.getY() + jfaVar2.Y;
                        jfaVar2.Z = view.getY() + jfaVar2.Z;
                    }
                    int width = jfaVar2.S.getWidth();
                    int height = jfaVar2.S.getHeight();
                    if (jfaVar2.W) {
                        height = Math.min(an.M(360.0f), Math.min(width, an.q.y));
                    }
                    jfaVar2.O = height - jfaVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / an.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = hfaVar;
                    ifa ifaVar3 = new ifa(jfaVar2, jfaVar2.getContext(), aee.w0, jfaVar2.S.getResourcesProvider(), width, i2);
                    jfaVar2.R = ifaVar3;
                    jfaVar2.S.u0(ifaVar3);
                    jfaVar2.R.t0(jfaVar2.S);
                    jfaVar2.R.setDelegate(new tfh((byte) 26));
                    ifa ifaVar4 = jfaVar2.R;
                    hh7 hh7Var2 = jfaVar2.Q;
                    ch7 currentMessagesGroup = jfaVar2.S.getCurrentMessagesGroup();
                    vf2 vf2Var3 = jfaVar2.S;
                    ifaVar4.N3(hh7Var2, currentMessagesGroup, vf2Var3.I, vf2Var3.H, false, false);
                    if (!jfaVar2.W) {
                        g70 g70Var = new g70();
                        jfaVar2.a0 = g70Var;
                        ifa ifaVar5 = jfaVar2.R;
                        g70Var.i = ifaVar5;
                        ifaVar5.gd = g70Var;
                        if (ifaVar5.getSeekBarWaveform() != null) {
                            zfa seekBarWaveform = jfaVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = jfaVar2.s;
                            vf2 vf2Var4 = seekBarWaveform.n;
                            if (vf2Var4 != null) {
                                vf2Var4.invalidate();
                            }
                        }
                    }
                    jfaVar2.L = false;
                    viewGroup.addView(jfaVar2.R, new FrameLayout.LayoutParams(jfaVar2.S.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = hfaVar;
                    i = 360;
                }
                TextureView textureView = jfaVar2.T;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    jfaVar2.T = null;
                }
                if (jfaVar2.W) {
                    jfaVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    jfaVar2.T = textureView2;
                    viewGroup.addView(textureView2, 0, hyg.c(i, i));
                }
                cke ckeVar = MediaController.x().m0;
                if (ckeVar != null) {
                    ckeVar.f0();
                }
                cke ckeVar2 = jfaVar2.x;
                if (ckeVar2 != null) {
                    ckeVar2.f0();
                    jfaVar2.x.l0();
                    jfaVar2.x = null;
                }
                vf2 vf2Var5 = jfaVar2.S;
                if (vf2Var5 != null && vf2Var5.getMessageObject() != null) {
                    gk4.I(jfaVar2.S.getMessageObject().K1);
                    File L = gk4.L(jfaVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        gk4.I(jfaVar2.S.getMessageObject().K1);
                        L = gk4.P(jfaVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && jfaVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(jfaVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        jfaVar2.x = new cke();
                        e4a h = jfaVar2.W ? e4a.h(jfaVar2.S.getMessageObject(), L) : null;
                        jfaVar2.X = h;
                        if (h != null) {
                            jfaVar2.x.A0(Collections.singletonList(h));
                        }
                        cke ckeVar3 = jfaVar2.x;
                        ckeVar3.N = new d79(jfaVar2, (byte) 12);
                        if (jfaVar2.a0 != null) {
                            ckeVar3.O = new h8a(jfaVar2, (byte) 2);
                        }
                        if (jfaVar2.W) {
                            ckeVar3.z0(jfaVar2.T);
                        }
                        jfaVar2.x.i0(Uri.fromFile(L), "other");
                        jfaVar2.x.g0();
                        rz3 rz3Var = jfaVar2.I;
                        if (rz3Var != null) {
                            rz3Var.s = jfaVar2.x;
                            rz3Var.a();
                        }
                    }
                    qx1 qx1Var = this.a;
                    qx1Var.showDialog(qx1Var.Ia);
                    return false;
                }
                ls5 ls5Var2 = jfaVar2.y;
                if (ls5Var2 != null) {
                    viewGroup.removeView(ls5Var2);
                    jfaVar2.y = null;
                }
                hh7 hh7Var3 = jfaVar2.Q;
                boolean z2 = hh7Var3 != null && hh7Var3.a4();
                hh7 hh7Var4 = jfaVar2.Q;
                if (hh7Var4 != null && hh7.E0(hh7Var4.k) != aee.h(jfaVar2.Q.K1).e()) {
                    ls5 ls5Var3 = new ls5(activity, 3);
                    jfaVar2.y = ls5Var3;
                    ls5Var3.r(true);
                    if (z2) {
                        long E0 = hh7.E0(jfaVar2.Q.k);
                        hh7 hh7Var5 = jfaVar2.Q;
                        String str = "";
                        if (E0 > j) {
                            TLRPC.User b2 = wp7.w1(hh7Var5.K1).b2(Long.valueOf(E0));
                            if (b2 != null) {
                                str = nee.k(b2, true);
                            }
                        } else {
                            TLRPC.Chat O0 = wp7.w1(hh7Var5.K1).O0(Long.valueOf(-E0));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        jfaVar2.y.v(an.X2(oo6.a0(null, null, jfaVar2.W ? 2131743039 : 2131742960, str)));
                    } else {
                        jfaVar2.y.v(an.X2(oo6.M0(jfaVar2.W ? 2131743040 : 2131742961, null)));
                    }
                    jfaVar2.y.s(12.0f);
                    jfaVar2.y.setPadding(an.M((z2 || jfaVar2.S.I) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = jfaVar2.W;
                    ls5 ls5Var4 = jfaVar2.y;
                    if (z3) {
                        ls5Var4.q(0.5f, 0.0f);
                        ls5Var = jfaVar2.y;
                        ls5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ls5Var4.q(0.0f, an.M(34.0f));
                        ls5Var = jfaVar2.y;
                        ls5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ls5Var.x(14.0f);
                    ls5 ls5Var5 = jfaVar2.y;
                    ls5Var5.h = ls5.a(ls5Var5.getText(), jfaVar2.y.getTextPaint());
                    boolean z4 = jfaVar2.W;
                    ls5 ls5Var6 = jfaVar2.y;
                    vf2 vf2Var6 = jfaVar2.S;
                    if (z4) {
                        viewGroup.addView(ls5Var6, hyg.d((int) ((vf2Var6.getWidth() / an.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((jfaVar2.S.getHeight() + jfaVar2.O) / an.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(ls5Var6, hyg.d((int) ((vf2Var6.getWidth() / an.p) * 0.6f), 150.0f, 17, ((((jfaVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + jfaVar2.S.getBoundsLeft()) / an.p) + 1.0f, ((-75.0f) - ((jfaVar2.S.getHeight() / an.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    jfaVar2.y.y();
                }
                TextView textView = jfaVar2.H;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    jfaVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                jfaVar2.H = textView2;
                textView2.setTextColor(-1);
                jfaVar2.H.setTypeface(an.o());
                boolean o = fqd.I.o();
                TextView textView3 = jfaVar2.H;
                if (o) {
                    textView3.setBackground(fqd.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(fqd.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                jfaVar2.H.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(6.0f));
                y4h.a(jfaVar2.H);
                jfaVar2.H.setText(oo6.M0(z2 ? 2131742965 : 2131742962, null));
                jfaVar2.H.setOnClickListener(new efa(jfaVar2, (byte) 1));
                viewGroup.addView(jfaVar2.H, hyg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (ifaVar = jfaVar2.R) != null && ifaVar.getMessageObject() != null && jfaVar2.R.getMessageObject().k != null) {
                    jfaVar2.R.getMessageObject().k.media_unread = false;
                    jfaVar2.R.invalidate();
                }
                qx1 qx1Var2 = this.a;
                qx1Var2.showDialog(qx1Var2.Ia);
                return false;
            }
        } else {
            if (hh7.d5(hh7Var.k) || hh7Var.s4()) {
                if (vf2Var.R2()) {
                    float voiceHeaderTop = vf2Var.getVoiceHeaderTop() + vf2Var.getY();
                    qx1 qx1Var3 = this.a;
                    if (voiceHeaderTop >= qx1Var3.Y9) {
                        qx1Var3.ga = hh7Var.i1();
                        this.a.ha = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(hh7Var);
                if (!Q) {
                    this.a.ga = 0;
                }
                MediaController.x().q0(Q ? this.a.p6(hh7Var, false) : null, false);
                if (Q && (q22Var = this.a.g4) != null) {
                    q22Var.a(hh7Var, "open_media", mi4.f(hh7Var), null, true);
                }
                return Q;
            }
            if (hh7Var.U3()) {
                MediaController x = MediaController.x();
                ArrayList G = this.a.H0.G();
                qx1 qx1Var4 = this.a;
                long j3 = qx1Var4.i7;
                boolean z5 = !qx1Var4.H0.R;
                if (qx1Var4.B4) {
                    long c = qx1Var4.c();
                    z = z5;
                    j2 = c;
                } else {
                    z = z5;
                    j2 = 0;
                }
                boolean m0 = x.m0(G, hh7Var, j3, z, null, j2);
                if (m0 && (q22Var2 = this.a.g4) != null) {
                    q22Var2.a(hh7Var, "open_media", mi4.f(hh7Var), null, true);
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

    @Override // of2
    public final void k0(vf2 vf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        qx1 qx1Var = this.a;
        if (qx1Var.l8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) wpc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) wpc.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (qx1Var.getParentActivity() != null) {
            if (qx1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || wpc.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        qx1Var.za(null, tL_inlineButtonTypeUrl.url, true, vf2Var, vf2Var.getMessageObject());
                        try {
                            vf2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                d01 d01Var = new d01(1, (bqd) qx1Var.Na, (Context) qx1Var.getParentActivity(), false);
                d01Var.D();
                d01Var.R = str;
                d01Var.S = false;
                d01Var.T = true;
                CharSequence[] charSequenceArr = {oo6.M0(2131751690, null)};
                ij ijVar = new ij((Object) qx1Var, (Object) str, (byte) 3);
                d01Var.O = charSequenceArr;
                d01Var.N = ijVar;
                qx1Var.showDialog(d01Var);
            }
        }
    }

    @Override // of2
    public final void k1(vf2 vf2Var, boolean z) {
        e(vf2Var, z, false, false);
    }

    @Override // of2
    public final void k2() {
        qx1 qx1Var = this.a;
        if (!qx1Var.getUserConfig().p()) {
            w51.b0(qx1Var).Q(R.raw.star_premium_2, 36, an.S2(oo6.H(',', "UnlockSimilarChannelsPremium", qx1Var.getMessagesController().r4.h2.f()), -1, 0, new iw1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", qx1Var.q6);
        bundle.putInt("start_from", 10);
        qx1Var.presentFragment(new jz6(bundle, qx1Var.t1.getSharedMediaPreloader()));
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
                qx1 qx1Var = this.a;
                TLRPC.User user2 = qx1Var.f;
                if (user2 != null && user2.id == j && qx1Var.k4 == 0 && qx1Var.t1 != null) {
                    i3 = ((e) qx1Var).currentAccount;
                    if (iu0.n0(i3, user.id) != null) {
                        qx1Var.t1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) qx1Var).currentAccount;
                    iu0 n0 = iu0.n0(i, user.id);
                    if (n0 != null) {
                        qx1Var.presentFragment(n0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = qx1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.V3(i4);
                Activity parentActivity = qx1Var.getParentActivity();
                i2 = ((e) qx1Var).classGuid;
                an.l3(parentActivity, i2);
                qx1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // of2
    public final void l1(eh7 eh7Var) {
        StaticLayout staticLayout = eh7Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = eh7Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new qo2(eh7Var.O, charSequence, false), 0, spannableString.length(), 33);
        an.g(spannableString);
        w51.b0(this.a).i(oo6.M0(2131751945, null)).j();
    }

    @Override // of2
    public final iod l2() {
        return this.a.D9;
    }

    @Override // of2
    public final void m0(vf2 vf2Var, int i, int i2) {
        hh7 messageObject;
        v1c V0;
        String str;
        qx1 qx1Var = this.a;
        ls5 ls5Var = qx1Var.T1;
        if (ls5Var != null) {
            ls5Var.f(true);
        }
        if (qx1Var.getParentActivity() == null || (messageObject = vf2Var.getMessageObject()) == null || (V0 = messageObject.V0()) == null || V0.country == null) {
            return;
        }
        try {
            str = new Locale("", V0.country).getDisplayCountry(oo6.D0().y);
        } catch (Exception e) {
            lk4.g(e, true);
            str = V0.country;
        }
        ls5 ls5Var2 = new ls5(qx1Var.getParentActivity(), 3);
        ls5Var2.r(true);
        ls5Var2.O = Layout.Alignment.ALIGN_NORMAL;
        ls5Var2.d = -1L;
        ls5Var2.a0 = true;
        ls5Var2.e = true;
        ls5Var2.s(12.0f);
        qx1Var.T1 = ls5Var2;
        ls5Var2.u0 = new wk1(this, ls5Var2, (byte) 23);
        ls5Var2.v(an.X2(oo6.a0(null, null, 2131750771, str)));
        qx1Var.T1.l(qx1Var.P, null);
        qx1Var.q1.addView(qx1Var.T1, hyg.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        qx1Var.q1.post(new ts1((Object) this, (Object) vf2Var, i2, i, (byte) 2));
    }

    @Override // of2
    public final void m2(vf2 vf2Var) {
        this.a.Wa(vf2Var);
    }

    @Override // of2
    public final void n(vf2 vf2Var) {
        qx1 qx1Var = this.a;
        qx1Var.getNotificationCenter().k(q28.t3, Long.valueOf(qx1Var.q6), vf2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // of2
    public final boolean n0(vf2 vf2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        qe0 qe0Var;
        int i6;
        int i7;
        hu1 hu1Var;
        gu1 gu1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(xg2.K(chat, false));
        qx1 qx1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || qx1Var.e == null || ((hu1Var = qx1Var.h1) != null && hu1Var.getVisibility() == 0) || ((gu1Var = qx1Var.X) != null && gu1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = qx1Var.e;
        int i9 = (chat2 == null || !(qx1Var.w4 == 0 || qx1Var.B4) || (xg2.T(chat2) && !qx1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = qx1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || qx1Var.u8()) ? 1 : 0;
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
        TLRPC.ChatFull P0 = qx1Var.getMessagesController().P0(chat.id);
        if (P0 != null) {
            qe0Var = qe0.a(chat, P0, we0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) qx1Var).classGuid;
            mz5 m = mz5.m(aee.w0, 0, chat);
            mz5 m2 = mz5.m(aee.w0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            qe0Var = new qe0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, we0VarArr, new pe0(i2, q28.V, chat));
        }
        if (lq4.h(qe0Var)) {
            lq4.p().H((ViewGroup) qx1Var.fragmentView, qx1Var.Na, qe0Var, new dg((Object) this, (Object) chat, (Object) vf2Var, (byte) 16));
            return true;
        }
        w66 K = w66.K(qx1Var, vf2Var);
        K.b(R.drawable.msg_openprofile, oo6.M0(2131747351, str), new lw1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747376;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747364;
        }
        K.l(i6, oo6.M0(i7, str), new cr1(this, vf2Var, chat, (byte) 5), i3);
        K.l(R.drawable.msg_mention, oo6.M0(2131748248, str), new lw1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, oo6.M0(2131753712, str), new lw1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -an.M(48.0f));
        K.c0();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x066d, code lost:
    
        if (r0.exists() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0733, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0779 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    @Override // of2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(vf2 vf2Var, float f, float f2, boolean z) {
        q22 q22Var;
        int i;
        hh7 hh7Var;
        boolean z2;
        hh7 hh7Var2;
        long j;
        long j2;
        long j3;
        File file;
        boolean z3;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        hh7 messageObject = vf2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = cm3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.i1();
            storyItem.messageType = 2;
            epb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, vob.a(this.a.E0));
            return;
        }
        byte b = 1;
        if (hh7.X4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (bx3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.y4()) {
            this.a.f6(vf2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.z4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            an.L0(str, false);
            if (this.a.Ea(str, vf2Var, null, messageObject.i1(), 2)) {
                return;
            }
            e31 e31Var = this.a.Kc;
            if (e31Var != null) {
                e31Var.a(true);
            }
            this.a.Kc = vf2Var.getMessageObject() != null ? new tw1(this, vf2Var, b2) : null;
            f31.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.Kc, null, false, true, false, false);
            return;
        }
        if (messageObject.f3()) {
            kw1 kw1Var = new kw1(this, messageObject, b);
            TLRPC.MessageMedia r1 = hh7.r1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(r1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(r1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                kw1Var.run();
                return;
            }
            wp7 messagesController = this.a.getMessagesController();
            ho7 ho7Var = new ho7(this, messageObject, kw1Var, (byte) 13);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.u5;
            if (emojiGameInfo != null) {
                ho7Var.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.t5;
            if (arrayList != null) {
                arrayList.add(ho7Var);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.t5 = arrayList2;
            arrayList2.add(ho7Var);
            messagesController.getConnectionsManager().sendRequestTyped(new s4d(), new oc(b2), new zk7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.Q2() && (!messageObject.P2() || (this.a.gb.e.containsKey(s24.p(hh7.V(messageObject.I0()))) && this.a.f != null))) || messageObject.h4()) {
            this.a.tb(vf2Var);
            qx1 qx1Var = this.a;
            qx1Var.gb.k(vf2Var, qx1Var, true);
            this.a.E0.P0(false);
            return;
        }
        byte b3 = 6;
        if (messageObject.A5()) {
            ap1 Pb = this.a.Pb(messageObject, false);
            yi2 Ob = this.a.Ob(messageObject);
            vf2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = aee.w0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.i1 = new aca(parentActivity, null);
                ye6 ye6Var = new ye6((byte) 19, parentActivity, d);
                d.d = ye6Var;
                ye6Var.setBackgroundDrawable(d.n0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new qfa(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, hyg.e(-1, -2, 80));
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
                n40 n40Var = new n40(b3, parentActivity, d);
                d.J = n40Var;
                n40Var.setTitleColor(-1);
                d.J.setSubtitleColor(-1);
                d.J.setBackgroundColor(2130706432);
                d.J.setOccupyStatusBar(true);
                d.J.K(1090519039, false);
                d.J.L(-1, false);
                d.J.setBackButtonImage(R.drawable.ic_ab_back);
                d.J.setTitleRightMargin(an.M(70.0f));
                d.e.addView(d.J, hyg.c(-2.0f, -1));
                byte b4 = 12;
                d.J.setActionBarMenuOnItemClick(new t39(d, b4));
                ls5 ls5Var = new ls5(parentActivity, 1);
                d.r = ls5Var;
                ls5Var.p(1.0f, -26.0f);
                d.r.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                d.e.addView(d.r, hyg.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                bfa bfaVar = new bfa(d, parentActivity);
                d.n = bfaVar;
                d.e.addView(bfaVar, hyg.d(q28.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                qr8 qr8Var = new qr8(d, b4);
                d.W = new cfa(d, parentActivity);
                View view2 = new View(parentActivity);
                d.V = view2;
                view2.setBackgroundColor(2130706432);
                d.W.addView(d.V, hyg.e(-1, -1, q28.D1));
                j4b j4bVar = new j4b(d.e.getContext());
                d.U = j4bVar;
                j4bVar.setTextColor(-1);
                d.U.setGravity(53);
                d.U.setTextSize(14);
                d.U.setImportantForAccessibility(2);
                d.W.addView(d.U, hyg.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                v69 v69Var = new v69((byte) 4, parentActivity, d);
                d.T = v69Var;
                kke kkeVar = new kke(v69Var);
                d.S = kkeVar;
                kkeVar.z = an.M(2.0f);
                kke kkeVar2 = d.S;
                kkeVar2.k = 872415231;
                kkeVar2.l = 872415231;
                kkeVar2.m = -1;
                kkeVar2.n = -1;
                kkeVar2.A = 1509949439;
                kkeVar2.j = qr8Var;
                d.W.addView(d.T);
                d.e.addView(d.W, hyg.e(-1, 48, 80));
                cr8 cr8Var = new cr8(null, new ta3(), (byte) 1);
                d.a0 = cr8Var;
                cr8Var.j0 = true;
                cr8Var.h0 = false;
                qs8 qs8Var = new qs8(d.e.getContext());
                d.b0 = qs8Var;
                qs8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: xea
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new ps8(parentActivity, secretMediaViewer.c0, secretMediaViewer.a0, new js0(secretMediaViewer, (byte) 3), new wea());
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
                imageView.setBackground(fqd.I(an.M(64.0f), 1711276032));
                hv8 hv8Var = new hv8(28);
                d.Y = hv8Var;
                hv8Var.setCallback(d.X);
                d.X.setImageDrawable(d.Y);
                d.X.setScaleType(ImageView.ScaleType.CENTER);
                d.X.setScaleX(0.6f);
                d.X.setScaleY(0.6f);
                d.X.setAlpha(0.0f);
                d.X.setPivotX(an.M(32.0f));
                d.X.setPivotY(an.M(32.0f));
                d.e.addView(d.X, hyg.e(64, 64, 17));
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
                sod m = d.a0.m(d.d.getContext());
                an.F2(m);
                d.e.addView(m);
                d.a0.Q(d.e);
                d.a0.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.pb, Pb, Ob);
            return;
        }
        if (hh7.R2(messageObject.I0()) && hh7.m1(messageObject.I0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(hh7.m1(messageObject.I0()));
            qx1 qx1Var2 = this.a;
            h54 h54Var = new h54(qx1Var2, qx1Var2.getParentActivity(), this.a.Na, arrayList3);
            boolean g8 = this.a.g8();
            h54Var.j0 = g8;
            h54Var.h = g8;
            this.a.showDialog(h54Var);
            return;
        }
        if (hh7.n1(messageObject.k) != null) {
            cnb cnbVar = new cnb(this.a.getParentActivity(), this.a, hh7.n1(messageObject.k), null, (this.a.h1.getVisibility() == 0 || !((chat = this.a.e) == null || xg2.t(chat))) ? null : this.a.e0, this.a.Na);
            boolean g82 = this.a.g8();
            cnbVar.j0 = g82;
            cnbVar.h = g82;
            this.a.showDialog(cnbVar);
            return;
        }
        if (hh7.X4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.m5()) || hh7.F3(messageObject.k))) {
            if (messageObject.C4()) {
                if (hh7.F3(messageObject.k) || hh7.d4(messageObject.k)) {
                    byte b5 = 1;
                    this.a.ja(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        e31 e31Var2 = this.a.Kc;
                        if (e31Var2 != null) {
                            e31Var2.a(true);
                        }
                        this.a.Kc = vf2Var.getMessageObject() != null ? new tw1(this, vf2Var, b5) : null;
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        qx1 qx1Var3 = this.a;
                        f31.t(parentActivity2, parse, true, false, false, qx1Var3.Kc, null, false, qx1Var3.getMessagesController().r4.Q2.f, false, false);
                        return;
                    }
                    return;
                }
                if (hh7.X4(messageObject.k)) {
                    this.a.ja(messageObject, true, false);
                }
            }
            if (messageObject.P0() > 0.0d && messageObject.o2() > 0 && !messageObject.r3) {
                messageObject.c0 = (float) (messageObject.o2() / messageObject.P0());
            }
            if (!this.a.Ha(vf2Var, messageObject) || (q22Var = this.a.g4) == null) {
                return;
            }
            q22Var.a(messageObject, "open_media", mi4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Pb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    gk4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = gk4.P(message3, false, true);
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
                lk4.g(e, true);
                this.a.L4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (an.L1(this.a)) {
                boolean O3 = messageObject.O3();
                qx1 qx1Var4 = this.a;
                if (!O3) {
                    vp6 vp6Var = new vp6(qx1Var4.h == null ? 3 : 0);
                    vp6Var.P0 = this.a;
                    vp6Var.O0(messageObject);
                    this.a.presentFragment(vp6Var);
                    return;
                }
                TLRPC.Chat chat2 = qx1Var4.e;
                if (chat2 != null && !xg2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                vp6 vp6Var2 = new vp6(i4);
                vp6Var2.P0 = this.a;
                vp6Var2.O0(messageObject);
                this.a.presentFragment(vp6Var2);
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
                gk4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                z3 = true;
                File P = gk4.P(message4, false, true);
                if (P.exists()) {
                    file = P;
                }
            } else {
                z3 = true;
            }
            eqd r = fqd.r(file, messageObject.M0(), null, z3);
            qx1 qx1Var5 = this.a;
            if (r != null) {
                qx1Var5.presentFragment(new atd(r));
                return;
            }
            qx1Var5.S4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer s0 = PhotoViewer.s0();
            qx1 qx1Var6 = this.a;
            s0.U1(null, qx1Var6, qx1Var6.Na);
            PhotoViewer s02 = PhotoViewer.s0();
            qx1 qx1Var7 = this.a;
            if (messageObject.D != 0) {
                j = qx1Var7.q6;
                j2 = qx1Var7.i7;
                j3 = qx1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            hh7Var = messageObject;
            s02.m1(hh7Var, qx1Var7, j, j2, j3, this.a.pb);
            z2 = true;
        } else {
            hh7Var = messageObject;
            z2 = false;
        }
        Pattern pattern = gy6.a;
        String U0 = hh7Var.U0();
        if (!"md".equalsIgnoreCase(U0) && !"mkd".equalsIgnoreCase(U0) && !"mdwn".equalsIgnoreCase(U0) && !"mkdn".equalsIgnoreCase(U0) && !"mdown".equalsIgnoreCase(U0) && !"markdown".equalsIgnoreCase(U0)) {
            String x1 = hh7Var.x1();
            if (x1 != null) {
                String lowerCase = x1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!gy6.g(hh7Var)) {
                hh7Var2 = hh7Var;
                if (z2) {
                    try {
                        an.v2(hh7Var2, this.a.getParentActivity(), this.a.Na, false);
                        return;
                    } catch (Exception e2) {
                        lk4.g(e2, true);
                        this.a.L4(hh7Var2);
                        return;
                    }
                }
                return;
            }
        }
        hh7Var2 = hh7Var;
        qx1 qx1Var8 = this.a;
        if (qx1Var8.getParentActivity() != null) {
            df dfVar = new df(3, qx1Var8.Na, qx1Var8.getParentActivity());
            dfVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            dfVar.setOnCancelListener(new vq1(zArr, (byte) 0));
            dfVar.r(150L);
            new Thread(new wq1(qx1Var8, hh7Var2, dfVar, zArr, (byte) 0)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // of2
    public final void p0() {
        vf2 vf2Var;
        hh7 messageObject;
        fo l;
        qx1 qx1Var = this.a;
        if (qx1Var.E3 || pwa.u0 || qx1Var.E0 == null || qx1Var.getParentActivity() == null || qx1Var.fragmentView == null) {
            return;
        }
        ls5 ls5Var = qx1Var.M2;
        if (ls5Var == null) {
            int indexOfChild = qx1Var.q1.indexOfChild(qx1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            ls5 D4 = qx1Var.D4(250.0f, 3, indexOfChild + 1, false);
            qx1Var.M2 = D4;
            D4.d = 10000L;
            D4.n(qx1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            qx1Var.M2.v(oo6.M0(2131753716, null));
        } else if (ls5Var.c0) {
            return;
        }
        int childCount = qx1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = qx1Var.E0.getChildAt(i);
            if ((childAt instanceof vf2) && (messageObject = (vf2Var = (vf2) childAt).getMessageObject()) != null && hh7.X4(messageObject.k) && (l = vf2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !qx1Var.M2.c0) {
                ImageReceiver photoImage = vf2Var.getPhotoImage();
                float F7 = qx1Var.F7(vf2Var, photoImage.P0);
                float f = photoImage.R0;
                View view = (View) vf2Var.getParent();
                float F72 = qx1Var.F7(vf2Var, -vf2Var.getTop());
                if (F7 <= an.M(80.0f)) {
                    continue;
                } else if ((F7 + f) - F72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    qx1Var.pc = vf2Var;
                    ls5 ls5Var2 = qx1Var.M2;
                    ls5Var2.u0 = new aq1(qx1Var, (byte) 11);
                    ls5Var2.z(qx1Var.E7(vf2Var, vf2Var.getNoSoundIconCenterX()), F7, true);
                    pwa.E(true);
                    return;
                }
            }
        }
    }

    @Override // of2
    public final void q(vf2 vf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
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
        bqd bqdVar;
        bqd bqdVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        hh7 messageObject = vf2Var.getMessageObject();
        TLRPC.MessageMedia q1 = hh7.q1(messageObject);
        if (messageMedia == null || messageObject == null || !(q1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            u1(vf2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        qx1 qx1Var = this.a;
        if (geoPoint != null) {
            if (an.L1(qx1Var)) {
                xw1 xw1Var = new xw1(3);
                bqdVar2 = ((e) qx1Var).resourceProvider;
                xw1Var.setResourceProvider(bqdVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = qx1Var.getMessagesController().C1(qx1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                xw1Var.Y0 = false;
                xw1Var.O0(new hh7(aee.w0, tL_message, false, false));
                qx1Var.presentFragment(xw1Var);
                return;
            }
            return;
        }
        if (hh7.X2(messageMedia.document)) {
            g13.e().m(qx1Var.getParentActivity());
            g13.e().l(new yw1(this, tL_messageMediaPoll, pollAnswer, vf2Var));
            g13 e = g13.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = hh7.R2(document4) ? 2 : 0;
            hh7 messageObject2 = vf2Var.getMessageObject();
            bqdVar = ((e) qx1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, bqdVar, q28.d3);
            return;
        }
        if (hh7.V3(messageMedia.document)) {
            hh7 hh7Var = MediaController.x().y0;
            if (MediaController.x().H(messageObject) && hh7Var != null) {
                if (hh7Var.m0 == (i == -3)) {
                    if (MediaController.x().G()) {
                        MediaController.x().Q(hh7Var);
                        return;
                    } else {
                        MediaController.x().P(hh7Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message V5 = qx1.V5(message);
            V5.media = messageMedia;
            V5.attachPath = ex8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) qx1Var).currentAccount;
            hh7 hh7Var2 = new hh7(i8, V5, false, true);
            hh7Var2.m0 = i == -3;
            arrayList.add(hh7Var2);
            if (MediaController.x().H(messageObject)) {
                MediaController.x().l(false, true, false, false);
            }
            MediaController.x().m0(arrayList, hh7Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !hh7.W4(document5)) {
            i6 = ((e) qx1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            kl4 kl4Var = new kl4(i6, messageObject, document6, ex8.c(i, messageObject.k));
            if (kl4Var.g) {
                gk4.I(i6).g(document6);
                kl4Var.a();
                vf2Var.W();
                return;
            }
            if (!kl4Var.f) {
                gk4.I(i6).a0(document6, messageObject, 2, 0);
                kl4Var.a();
                vf2Var.W();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message V52 = qx1.V5(message2);
            V52.media = messageMedia;
            V52.attachPath = ex8.c(i, message2);
            i7 = ((e) qx1Var).currentAccount;
            zw1 zw1Var = new zw1(i7, V52, false, true);
            if (!hh7.y(messageMedia.document)) {
                try {
                    an.v2(zw1Var, qx1Var.getParentActivity(), qx1Var.Na, false);
                    return;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    qx1Var.L4(zw1Var);
                    return;
                }
            }
            PhotoViewer.s0().U1(null, qx1Var, qx1Var.Na);
            PhotoViewer s0 = PhotoViewer.s0();
            if (zw1Var.D != 0) {
                j = qx1Var.q6;
                j2 = qx1Var.i7;
                j3 = qx1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            s0.m1(zw1Var, qx1Var, j, j2, j3, qx1Var.pb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || hh7.W4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message V53 = qx1.V5(message3);
            V53.media = messageMedia3;
            V53.attachPath = ex8.c(-2, message3);
            i5 = ((e) qx1Var).currentAccount;
            arrayList3.add(new qw1(i5, V53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || hh7.W4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message V54 = qx1.V5(message3);
            V54.media = messageMedia2;
            V54.attachPath = ex8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            V54.message = pollResults2.solution;
            V54.entities = pollResults2.solution_entities;
            i4 = ((e) qx1Var).currentAccount;
            arrayList3.add(new rw1(i4, V54, false, true));
            arrayList2.add(-3);
        }
        svd.b(tL_messageMediaPoll.poll, qx1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || hh7.W4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message V55 = qx1.V5(message3);
                V55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                V55.message = tL_textWithEntities2.text;
                V55.entities = tL_textWithEntities2.entities;
                V55.attachPath = ex8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) qx1Var).currentAccount;
                arrayList3.add(new sw1(i3, V55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.s0().U1(null, qx1Var, qx1Var.Na);
        PhotoViewer.s0().o1(arrayList3, i10, qx1Var.a(), 0L, 0L, qx1Var.qb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0690, code lost:
    
        if (r8.paid_reactions_available == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0696, code lost:
    
        if (r6.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x06d0, code lost:
    
        if (r5.f != null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x06d8, code lost:
    
        if (xg2.p0(r5.e) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x06de, code lost:
    
        if (r6.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09ad A[LOOP:3: B:262:0x09ab->B:263:0x09ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a19  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a33  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0abe  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0950  */
    @Override // of2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q0(vf2 vf2Var, TLRPC.PollAnswer pollAnswer) {
        fy8 fy8Var;
        TLRPC.PollAnswer pollAnswer2;
        fy8 fy8Var2;
        qx1 qx1Var;
        cy8 cy8Var;
        hh7 hh7Var;
        ViewGroup viewGroup;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        hh7 hh7Var2;
        qx1 qx1Var2;
        w66 w66Var;
        fy8 fy8Var3;
        ArrayList arrayList2;
        int size;
        int i;
        ViewGroup viewGroup2;
        fy8 fy8Var4;
        boolean z3;
        TLRPC.User user;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        boolean z4;
        byte[] bArr;
        cy8 cy8Var2;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z5;
        fy8 fy8Var5;
        ArrayList arrayList3;
        byte[] bArr2;
        TLRPC.PollAnswer pollAnswer3;
        String str;
        boolean z6;
        ArrayList<TLRPC.PollAnswerVoters> arrayList4;
        cy8 cy8Var3;
        qx1 qx1Var3 = this.a;
        if (qx1Var3.getParentActivity() != null && qx1Var3.getParentActivity() != null) {
            ls5 ls5Var = qx1Var3.Q1;
            if (ls5Var != null && ls5Var.c0) {
                ls5Var.f(true);
            }
            nv1 nv1Var = qx1Var3.U1;
            if (nv1Var != null && nv1Var.c0) {
                nv1Var.f(true);
            }
            hh7 primaryMessageObject = vf2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia q1 = hh7.q1(primaryMessageObject);
            if (primaryMessageObject != null && (q1 instanceof TLRPC.TL_messageMediaPoll)) {
                qx1Var3.A5 = primaryMessageObject;
                qx1Var3.B5 = null;
                fy8 fy8Var6 = new fy8(qx1Var3.getParentActivity(), qx1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                fy8Var6.P = vf2Var;
                fy8Var6.T = bArr3;
                hh7 messageObject = vf2Var.getMessageObject();
                fy8Var6.L = messageObject;
                fy8Var6.M = messageObject != null && messageObject.a4();
                vf2 vf2Var2 = fy8Var6.P;
                cy8 cy8Var4 = fy8Var6.d;
                if (vf2Var2 != null) {
                    fy8Var6.Q = qx1Var3.Y9 - an.M(4.0f);
                    fy8Var6.R = vf2Var.h;
                    if (vf2Var.getParent() instanceof View) {
                        View view = (View) vf2Var.getParent();
                        fy8Var6.Q = view.getY() + fy8Var6.Q;
                        fy8Var6.R = view.getY() + fy8Var6.R;
                    }
                    int width = fy8Var6.P.getWidth();
                    int height = fy8Var6.P.getHeight();
                    fy8Var6.P.getHeight();
                    dy8 dy8Var = new dy8(fy8Var6, fy8Var6.getContext(), aee.w0, fy8Var6.P.getResourcesProvider(), bArr3, width, height);
                    fy8Var = fy8Var6;
                    fy8Var.N = dy8Var;
                    fy8Var.P.s0(dy8Var);
                    fy8Var.N.t0(fy8Var.P);
                    fy8Var.N.setDelegate(new m9h((byte) 24));
                    dy8 dy8Var2 = fy8Var.N;
                    hh7 hh7Var3 = fy8Var.L;
                    ch7 currentMessagesGroup = fy8Var.P.getCurrentMessagesGroup();
                    vf2 vf2Var3 = fy8Var.P;
                    dy8Var2.N3(hh7Var3, currentMessagesGroup, vf2Var3.I, vf2Var3.H, vf2Var3.J, false);
                    dy8 dy8Var3 = fy8Var.N;
                    dy8Var3.k6 = bArr3;
                    cy8Var4.addView(dy8Var3, new FrameLayout.LayoutParams(fy8Var.P.getWidth(), height, 51));
                    ey8 ey8Var = new ey8(fy8Var.getContext(), aee.w0, fy8Var.P.getResourcesProvider(), width, height, (byte) 0);
                    fy8Var.O = ey8Var;
                    fy8Var.P.u0(ey8Var);
                    fy8Var.P.s0(fy8Var.O);
                    fy8Var.O.t0(fy8Var.P);
                    fy8Var.O.setDelegate(new jgg());
                    ey8 ey8Var2 = fy8Var.O;
                    hh7 hh7Var4 = fy8Var.L;
                    ch7 currentMessagesGroup2 = fy8Var.P.getCurrentMessagesGroup();
                    vf2 vf2Var4 = fy8Var.P;
                    ey8Var2.N3(hh7Var4, currentMessagesGroup2, vf2Var4.I, vf2Var4.H, vf2Var4.J, false);
                    cy8Var4.addView(fy8Var.O, new FrameLayout.LayoutParams(fy8Var.P.getWidth(), height, 51));
                } else {
                    fy8Var = fy8Var6;
                }
                yt1 yt1Var = fy8Var.f;
                yt1Var.bringToFront();
                cy8 cy8Var5 = fy8Var.e;
                cy8Var5.bringToFront();
                fy8Var.n.bringToFront();
                yt1Var.v(false);
                Activity activity = fy8Var.a;
                View view2 = new View(activity);
                bqd bqdVar = fy8Var.b;
                w66 J = w66.J(cy8Var4, bqdVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) hh7.q1(fy8Var.L);
                fy8Var.Z = hh7.i5(tL_messageMediaPoll);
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
                go0 go0Var = fy8Var.K;
                if (pollAnswer2 != null) {
                    TLRPC.Poll poll = tL_messageMediaPoll.poll;
                    boolean z7 = (poll.closed || poll.revoting_disabled) ? false : true;
                    boolean z8 = poll.multiple_choice;
                    ArrayList arrayList5 = new ArrayList();
                    TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                    if (pollResults == null || (arrayList4 = pollResults.results) == null) {
                        z4 = z8;
                        bArr = bArr3;
                        cy8Var2 = cy8Var4;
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
                                cy8Var3 = cy8Var4;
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
                                cy8Var3 = cy8Var4;
                            }
                            arrayList4 = arrayList6;
                            i3 = i4;
                            bArr3 = bArr4;
                            cy8Var4 = cy8Var3;
                        }
                        bArr = bArr3;
                        cy8Var2 = cy8Var4;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !hh7.A(tL_messageMediaPoll)) {
                        fy8Var5 = fy8Var;
                        arrayList3 = arrayList5;
                        hh7Var = primaryMessageObject;
                        bArr2 = bArr;
                        cy8Var = cy8Var2;
                    } else {
                        fm9 fm9Var = new fm9(qx1Var3.getCurrentAccount(), bqdVar, activity);
                        w66 M = J.M();
                        M.W(fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar)));
                        wn0 k = d0g.k(bqdVar);
                        View view3 = M.I;
                        arrayList3 = arrayList5;
                        byte b = 0;
                        if (view3 != null) {
                            eo0 c = go0Var.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, oo6.M0(2131753710, null), new rq1(J, b), false);
                        M.k();
                        fy8Var5 = fy8Var;
                        hh7Var = primaryMessageObject;
                        byte[] bArr5 = bArr;
                        cy8Var = cy8Var2;
                        View a = fm9Var.a(qx1Var3, hh7.E0(fy8Var.L.k), fy8Var.L.i1(), bArr5, pollAnswerVoters.voters, new de5((Object) fy8Var, (Object) qx1Var3, (byte) 24));
                        qx1Var3 = qx1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        fm9Var.setMinimumHeight(an.M(48.0f));
                        fm9Var.setText(oo6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        fm9Var.a.d(pollAnswerVoters.recent_voters, false);
                        fm9Var.setLayoutParams(hyg.o(-1, 48));
                        int i8 = fqd.C5;
                        f3a W = fqd.W(fqd.v0(null, i8, false), 12, 0);
                        drd M2 = hrd.M(i8);
                        fm9Var.setBackground(W);
                        hrd.j(fm9Var, W, null, M2, null);
                        fm9Var.setOnClickListener(new h46(J, M, (byte) 27));
                        J.q(fm9Var);
                        J.k();
                    }
                    if (!z7) {
                        qx1Var = qx1Var3;
                        pollAnswer3 = pollAnswer2;
                        fy8Var2 = fy8Var5;
                    } else if (z5) {
                        CharSequence M0 = oo6.M0(2131743273, null);
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        fy8Var2 = fy8Var5;
                        Runnable zx8Var = new zx8(fy8Var2, z4, qx1Var3, arrayList3, pollAnswer6);
                        qx1Var = qx1Var3;
                        pollAnswer3 = pollAnswer6;
                        J.b(R.drawable.msg_unvote, M0, zx8Var, false);
                    } else {
                        qx1Var = qx1Var3;
                        pollAnswer3 = pollAnswer2;
                        fy8Var2 = fy8Var5;
                        if (jy8.a(fy8Var2.L) == 0) {
                            J.b(R.drawable.msg_select, oo6.M0(2131746720, null), new zx8(fy8Var2, z4, pollAnswer3, qx1Var, arrayList3), false);
                        }
                    }
                    byte b2 = 19;
                    if (qx1Var.U4()) {
                        J.b(R.drawable.menu_reply, oo6.M0(2131746734, null), new h98(fy8Var2, qx1Var, pollAnswer3, b2), false);
                    }
                    if (hh7.E0(fy8Var2.L.k) >= 0 || pollAnswer3.option == null) {
                        viewGroup = cy8Var5;
                        str = null;
                        z6 = false;
                    } else {
                        wp7 w1 = wp7.w1(fy8Var2.L.K1);
                        viewGroup = cy8Var5;
                        String q = cm3.q(w1.f2(hh7.E0(fy8Var2.L.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-hh7.E0(fy8Var2.L.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(fy8Var2.L.i1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        str = null;
                        z6 = false;
                        J.b(R.drawable.msg_link, oo6.M0(2131751685, null), new qk8(fy8Var2, sb.toString(), (byte) 17), false);
                    }
                    J.b(R.drawable.msg_copy, oo6.M0(2131751690, str), new qk8(fy8Var2, pollAnswer3, (byte) 18), z6);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = cm3.n(peer);
                        long e = aee.h(fy8Var2.L.K1).e();
                        fy8 fy8Var7 = fy8Var2;
                        long currentTime = ConnectionsManager.getInstance(fy8Var2.L.K1).getCurrentTime();
                        TLRPC.PollAnswer pollAnswer7 = pollAnswer3;
                        long g = wp7.w1(fy8Var7.L.K1).r4.b0.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!hh7.x3(fy8Var7.L.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, oo6.M0(2131751521, null), new qk8(fy8Var7, bArr2, (byte) 19), true);
                            }
                        }
                        J.k();
                        TLObject f2 = wp7.w1(fy8Var7.L.K1).f2(n);
                        SpannableStringBuilder W2 = an.W2(oo6.V(null, null, 2131746745, cm3.t(f2), oo6.x(pollAnswer7.date, true)));
                        fy8Var2 = fy8Var7;
                        xo6 xo6Var = new xo6((Object) fy8Var2, n, (Object) qx1Var, (byte) 25);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = fqd.c6;
                        bqd bqdVar2 = J.d;
                        f3a W3 = fqd.W(fqd.u0(i9, bqdVar2), 0, 12);
                        drd M3 = hrd.M(i9);
                        frameLayout.setBackground(W3);
                        hrd.j(frameLayout, W3, null, M3, bqdVar2);
                        vg0 vg0Var = new vg0(context);
                        vg0Var.setRoundRadius(an.M(17.0f));
                        je0 je0Var = new je0((bqd) null);
                        je0Var.k(f2);
                        vg0Var.g(f2, je0Var);
                        frameLayout.addView(vg0Var, hyg.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        hrd.X(textView, fqd.d5, bqdVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(W2);
                        textView.setMaxWidth(an.M(150.0f));
                        textView.setLineSpacing(an.M(3.0f), 1.0f);
                        frameLayout.addView(textView, hyg.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new h46(J, xo6Var, (byte) 2));
                        J.r(frameLayout, hyg.o(-1, -2));
                    }
                } else {
                    fy8Var2 = fy8Var;
                    qx1Var = qx1Var3;
                    cy8Var = cy8Var4;
                    hh7Var = primaryMessageObject;
                    viewGroup = cy8Var5;
                }
                J.W(fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar)));
                J.T(go0Var, d0g.k(bqdVar), false);
                J.b0();
                ViewGroup viewGroup3 = J.H;
                fy8Var2.V = viewGroup3;
                viewGroup3.setPivotX(0.0f);
                fy8Var2.V.setPivotY(0.0f);
                viewGroup.addView(fy8Var2.V, hyg.e(-2, -2, 51));
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                qx1Var.Q6(hh7Var, arrayList9, arrayList10, arrayList11);
                bo1 bo1Var = new bo1(qx1Var, (byte) 11);
                hh7 hh7Var5 = fy8Var2.L;
                ArrayList arrayList12 = qx1Var.getMediaDataController().n;
                boolean z9 = (qx1Var.B() || qx1Var.f8() || qx1Var.f != null || !hh7Var5.F2() || (xg2.T(qx1Var.e) && !qx1Var.e.megagroup) || xg2.p0(qx1Var.e) || arrayList12.isEmpty() || !hh7Var5.k.reactions.can_see_list || hh7Var5.w4()) ? false : true;
                if (hh7Var5.w3()) {
                    arrayList = arrayList10;
                    TLRPC.ChatFull P0 = qx1Var.getMessagesController().P0(-hh7Var5.d1());
                    if (P0 != null) {
                        if (!qx1Var.B()) {
                            if (qx1Var.k4 != 5) {
                                if (!qx1Var.f8()) {
                                    if (hh7Var5.o4()) {
                                        if (P0.available_reactions instanceof z0c) {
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
                    if (!hh7Var5.w4() && qx1Var.k4 != 5 && !qx1Var.B() && !qx1Var.f8() && hh7Var5.o4()) {
                        if ((r8 = qx1Var.y8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z10 = z;
                boolean z11 = (z9 || qx1Var.f8() || qx1Var.e == null || !hh7Var5.a4() || !hh7Var5.B4() || hh7Var5.k3() || hh7Var5.z4() || hh7Var5.y4() || hh7Var5.k.media_unread || hh7Var5.R4() || ConnectionsManager.getInstance(qx1Var.getCurrentAccount()).getCurrentTime() - hh7Var5.k.date >= qx1Var.getMessagesController().r4.e1.f() || (!xg2.n0(qx1Var.e) && xg2.T(qx1Var.e)) || (chatFull = qx1Var.y8) == null || chatFull.participants_count > qx1Var.getMessagesController().r4.d1.f() || (hh7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || qx1Var.k4 == 3 || !hh7Var5.z() || xg2.p0(qx1Var.e)) ? false : true;
                if (qx1Var.e != null && !hh7Var5.Z3() && xg2.p0(qx1Var.e) && xg2.A(qx1Var.getCurrentAccount(), qx1Var.e, 24)) {
                    long j = qx1Var.e.linked_monoforum_id;
                    hh7Var5.d1();
                }
                if (!z9 && qx1Var.e == null && qx1Var.h == null && (user = qx1Var.f) != null && !nee.D(user) && !nee.B(qx1Var.f) && !nee.u(qx1Var.f)) {
                    TLRPC.User user2 = qx1Var.f;
                    if (!user2.bot && !nee.C(user2.id) && (((userFull = qx1Var.z8) == null || !userFull.read_dates_private) && !qx1Var.f8() && hh7Var5.a4() && hh7Var5.B4() && !hh7Var5.k3() && !hh7Var5.z4() && !hh7Var5.y4() && !hh7Var5.k.media_unread && !hh7Var5.R4() && qx1Var.getConnectionsManager().getCurrentTime() - hh7Var5.k.date < qx1Var.getMessagesController().r4.f1.f() && !(hh7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                        z2 = true;
                        TLRPC.User user3 = qx1Var.f;
                        boolean z12 = ((user3 == null && (nee.B(user3) || nee.u(qx1Var.f))) || qx1Var.f8() || !hh7Var5.j3() || (hh7Var5.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                        w66 J2 = w66.J(cy8Var, qx1Var.getResourceProvider(), null, !z9 || z11);
                        if (z11) {
                            hh7Var2 = hh7Var5;
                            qx1Var2 = qx1Var;
                            w66Var = J2;
                            fy8Var3 = fy8Var2;
                            arrayList2 = arrayList11;
                            if (z2) {
                                w66Var.r(new li7(fy8Var3.getContext(), 0, hh7Var2, new xx8(fy8Var3, (byte) 1), fy8Var3.b), hyg.o(-1, 36));
                                w66Var.k();
                            } else if (z12) {
                                w66Var.r(new li7(fy8Var3.getContext(), 1, hh7Var2, new xx8(fy8Var3, (byte) 2), fy8Var3.b), hyg.o(-1, 36));
                                w66Var.k();
                            }
                        } else {
                            ri7 ri7Var = new ri7(fy8Var2.getContext(), qx1Var.getCurrentAccount(), hh7Var5, qx1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(fy8Var2.getContext());
                            frameLayout2.addView(ri7Var, hyg.c(36.0f, -1));
                            w66 M4 = J2.M();
                            c8 c8Var = new c8(0, fy8Var2.b, fy8Var2.getContext(), true, false);
                            c8Var.setItemHeight(44);
                            c8Var.k(oo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                            fy8 fy8Var8 = fy8Var2;
                            c8Var.getTextView().setPadding(oo6.a0 ? 0 : an.M(40.0f), 0, oo6.a0 ? an.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(fy8Var8.getContext());
                            LinearLayout linearLayout = new LinearLayout(fy8Var8.getContext());
                            hrd.h(fqd.A8, bqdVar, linearLayout);
                            linearLayout.setOrientation(1);
                            hh7Var2 = hh7Var5;
                            qx1Var2 = qx1Var;
                            pn9 a2 = ri7Var.a();
                            frameLayout3.addView(c8Var);
                            linearLayout.addView(frameLayout3);
                            linearLayout.addView(new l8(fy8Var8.getContext(), bqdVar), hyg.o(-1, 8));
                            frameLayout3.setOnClickListener(new ay8(J2, (byte) 0));
                            by8 by8Var = new by8(fy8Var8, ri7Var, qx1Var2, a2, linearLayout, J2, M4);
                            w66Var = J2;
                            fy8Var3 = fy8Var8;
                            ri7Var.setOnClickListener(by8Var);
                            linearLayout.addView(a2, hyg.o(-1, -2));
                            M4.q(linearLayout);
                            w66Var.q(frameLayout2);
                            w66Var.k();
                            bo1Var = bo1Var;
                            arrayList2 = arrayList11;
                        }
                        size = arrayList9.size();
                        i = 0;
                        while (i < size) {
                            w66Var.b(((Integer) arrayList9.get(i)).intValue(), (CharSequence) arrayList.get(i), new nf5(fy8Var3, bo1Var, ((Integer) arrayList2.get(i)).intValue(), (byte) 28), false);
                            i++;
                            arrayList9 = arrayList9;
                            arrayList2 = arrayList2;
                        }
                        w66Var.W(fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar)));
                        w66Var.T(go0Var, d0g.k(bqdVar), false);
                        w66Var.b0();
                        ViewGroup viewGroup4 = w66Var.H;
                        fy8Var3.X = viewGroup4;
                        viewGroup4.setPivotX(0.0f);
                        fy8Var3.X.setPivotY(0.0f);
                        viewGroup.addView(fy8Var3.X, hyg.e(-2, -2, 51));
                        viewGroup2 = fy8Var3.X;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setOnSizeChangedListener(new yb8(fy8Var3, (byte) 15));
                            fy8Var3.X.setOnTouchListener(new c7(fy8Var3, (byte) 13));
                        }
                        if (z10) {
                            fy8Var4 = fy8Var3;
                            z3 = true;
                        } else {
                            qx1 qx1Var4 = qx1Var2;
                            wk9 wk9Var = new wk9((qx1Var2.getUserConfig().e() > qx1Var2.a() ? 1 : (qx1Var2.getUserConfig().e() == qx1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, qx1Var2.getCurrentAccount(), fy8Var3.b, fy8Var3.getContext(), qx1Var4);
                            wk9Var.a = true;
                            wk9Var.setPadding(an.M(4.0f) + (oo6.a0 ? 0 : 24), an.M(4.0f), an.M(4.0f) + (oo6.a0 ? 24 : 0), an.M(22.0f));
                            fy8Var4 = fy8Var3;
                            hh7 hh7Var6 = hh7Var2;
                            wk9Var.setDelegate(new jqa(fy8Var4, qx1Var4, hh7Var6, wk9Var, (byte) 14));
                            fy8Var4.U = wk9Var;
                            viewGroup.addView(wk9Var, hyg.e(-2, (int) ((wk9Var.getTopOffset() / an.p) + 52.0f + 22.0f), 51));
                            z3 = true;
                            wk9Var.m(hh7Var6, qx1Var4.y8, true);
                            fy8Var4.U.setTransitionProgress(1.0f);
                        }
                        fy8Var4.e();
                        fy8Var4.i0 = new iw1(this, (byte) 0);
                        fy8Var4.show();
                        return z3;
                    }
                }
                z2 = false;
                TLRPC.User user32 = qx1Var.f;
                if (user32 == null) {
                }
                w66 J22 = w66.J(cy8Var, qx1Var.getResourceProvider(), null, !z9 || z11);
                if (z11) {
                }
                size = arrayList9.size();
                i = 0;
                while (i < size) {
                }
                w66Var.W(fqd.q1(0.06f, fqd.u0(fqd.y8, bqdVar)));
                w66Var.T(go0Var, d0g.k(bqdVar), false);
                w66Var.b0();
                ViewGroup viewGroup42 = w66Var.H;
                fy8Var3.X = viewGroup42;
                viewGroup42.setPivotX(0.0f);
                fy8Var3.X.setPivotY(0.0f);
                viewGroup.addView(fy8Var3.X, hyg.e(-2, -2, 51));
                viewGroup2 = fy8Var3.X;
                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z10) {
                }
                fy8Var4.e();
                fy8Var4.i0 = new iw1(this, (byte) 0);
                fy8Var4.show();
                return z3;
            }
        }
        return false;
    }

    @Override // of2
    public final void q1(vf2 vf2Var, int i) {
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
        hh7 messageObject = vf2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            e31 e31Var = this.a.Kc;
            if (e31Var != null) {
                e31Var.a(true);
            }
            this.a.Kc = vf2Var.getMessageObject() != null ? new tw1(this, vf2Var, (byte) 2) : null;
            qx1 qx1Var = this.a;
            final e31 e31Var2 = qx1Var.Kc;
            final Activity parentActivity = qx1Var.getParentActivity();
            final bqd resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            e31Var2.d();
            e31Var2.b = new pp0(atomicBoolean, (byte) 0);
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
            TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(-messageObject.d1()));
            final boolean z = O0 != null && xg2.V(O0);
            final long j = messageObject.k.date * 1000;
            jq0.e(messageObject, new ege(atomicBoolean, e31Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: qp0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ e31 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ bqd g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // ege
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
                    bqd bqdVar = this.g;
                    if (z2) {
                        tp0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, bqdVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        tp0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, bqdVar);
                    }
                }
            }, new jp0(atomicBoolean, e31Var2, r7 ? (byte) 1 : (byte) 0));
            return;
        }
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = z31.a;
            org.telegram.messenger.a.q();
            f31.u(this.a.getParentActivity(), z31.g);
            return;
        }
        if (i == 84) {
            this.a.Va(vf2Var);
            return;
        }
        if (i == 80) {
            qx1 qx1Var2 = this.a;
            po poVar = sy8.K1;
            if (qx1Var2.getParentActivity() != null) {
                qx1Var2.showDialog(new sy8(qx1Var2.getContext(), qx1Var2.getCurrentAccount(), messageObject, qx1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            q22 q22Var = this.a.g4;
            if (q22Var != null) {
                String str = webPage.url;
                vi4 vi4Var = q22Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(vi4Var.a) || uptimeMillis - vi4Var.b >= 1000) {
                    vi4Var.a = str;
                    vi4Var.b = uptimeMillis;
                    q22Var.a(messageObject, "open_iv", null, null, false);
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
                user2 = wp7.w1(i5).b2(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            qx1 qx1Var3 = this.a;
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
                qx1Var3.presentFragment(new ProfileActivity(bundle, null));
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
                qx1Var3.showDialog(new in8(qx1Var3, null, user2, null, file, wm8.i(str2, false), str4, str5, qx1Var3.Na));
                return;
            } catch (Exception e) {
                lk4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new qx1(cz6.j(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = wp7.w1(i4).b2(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    f = messageObject.a2.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = hh7.r1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? wm8.g().f(str6) : oo6.M0(2131747397, null);
                } else {
                    f = uwb.k(new StringBuilder("+"), user.phone, wm8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new sy2(bundle2));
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
            e31 e31Var3 = this.a.Kc;
            if (e31Var3 != null) {
                e31Var3.a(true);
            }
            this.a.Kc = vf2Var.getMessageObject() != null ? new tw1(this, vf2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (c57.e0(i2).r0(group) == null) {
                    this.a.Kc.d();
                    z6d z6dVar = new z6d();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    z6dVar.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.Kc.b = new bf((Object) this, ConnectionsManager.getInstance(i3).sendRequest(z6dVar, new ob1(b, this, r7)), (byte) 22);
                    return;
                }
            }
            f31.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.Kc, null, false, true, false, false);
            return;
        }
        if (messageObject.C4()) {
            this.a.ja(messageObject, false, false);
            if (messageObject.T0 != null) {
                e31 e31Var4 = this.a.Kc;
                if (e31Var4 != null) {
                    e31Var4.a(true);
                }
                this.a.Kc = vf2Var.getMessageObject() != null ? new tw1(this, vf2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                qx1 qx1Var4 = this.a;
                f31.t(parentActivity2, parse, true, false, false, qx1Var4.Kc, null, false, qx1Var4.getMessagesController().r4.Q2.f, false, false);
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
                        storyItem.dialogId = cm3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.i1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, vob.a(this.a.E0));
                        return;
                    }
                }
            }
            if (this.a.Ea(webPage3.url, vf2Var, null, messageObject.i1(), 2)) {
                return;
            }
            e31 e31Var5 = this.a.Kc;
            if (e31Var5 != null) {
                e31Var5.a(true);
            }
            this.a.Kc = vf2Var.getMessageObject() != null ? new tw1(this, vf2Var, b3) : null;
            f31.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Kc, null, false, true, false, false);
        }
    }

    @Override // of2
    public final void r() {
        this.a.Tc();
    }

    @Override // of2
    public final void r1(vf2 vf2Var, boolean z, boolean z2) {
        e(vf2Var, z, false, z2);
    }

    @Override // of2
    public final void s0(vf2 vf2Var, long j) {
        Bundle j2 = cz6.j(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(j2, eVar, vf2Var.getMessageObject(), null)) {
            eVar.presentFragment(new qx1(j2));
        }
    }

    @Override // of2
    public final boolean t0(vf2 vf2Var) {
        int i;
        hh7 messageObject;
        TLRPC.Message message;
        if (vf2Var == null) {
            return false;
        }
        qx1 qx1Var = this.a;
        if (qx1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) qx1Var).currentAccount;
        if (!wp7.w1(i).K4() || (messageObject = vf2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.M2 || message.translatedRichMessage == null) {
            return messageObject.u(qx1Var.e);
        }
        return false;
    }

    @Override // of2
    public final void t1(hh7 hh7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            qx1 qx1Var = this.a;
            h24.E0(qx1Var, hh7Var, qx1Var.pb, str2, str3, str4, str, i, i2, -1, qx1Var.g8());
        } catch (Throwable th) {
            lk4.g(th, true);
        }
    }

    @Override // of2
    public final String u(long j) {
        TLRPC.Peer peer;
        String D0;
        qx1 qx1Var = this.a;
        if (!nee.w(qx1Var.f)) {
            TLRPC.Chat chat = qx1Var.e;
            if (chat != null && !xg2.V(chat) && (D0 = qx1Var.getMessagesController().D0(qx1Var.e.id, j)) != null) {
                return D0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = qx1Var.v4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return oo6.M0(2131743471, null);
            }
        }
        return null;
    }

    @Override // of2
    public final int u0() {
        qx1 qx1Var = this.a;
        ot1 ot1Var = qx1Var.E0;
        if (ot1Var == null) {
            return 0;
        }
        return (ot1Var.getMeasuredHeight() - qx1Var.E0.getPaddingBottom()) - ((int) qx1Var.Y9);
    }

    @Override // of2
    public final void u1(vf2 vf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !f31.j(str, false, false)) ? z : true;
        qx1 qx1Var = this.a;
        q22 q22Var = qx1Var.g4;
        if (q22Var != null) {
            q22Var.b(vf2Var.getMessageObject(), str);
        }
        e31 e31Var = qx1Var.Kc;
        if (e31Var != null) {
            e31Var.a(true);
        }
        qx1Var.Kc = vf2Var.getMessageObject() == null ? null : new ww1(this, vf2Var);
        if (z2 || f31.g(parse, false, null)) {
            f31.t(qx1Var.getParentActivity(), parse, true, true, false, qx1Var.Kc, null, false, true, false, false);
        } else {
            dl.o0(qx1Var, str, true, true, true, !z2, qx1Var.Kc, webPage, qx1Var.Na);
        }
    }

    @Override // of2
    public final void v1(vf2 vf2Var) {
        hh7 messageObject = vf2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // of2
    public final void w(vf2 vf2Var, float f, float f2) {
        qx1 qx1Var = this.a;
        qx1Var.f6(vf2Var, false, false, f, f2, true, false, false);
        qx1Var.E0.getClass();
        qx1Var.Vc(RecyclerView.U(vf2Var));
    }

    @Override // of2
    public final boolean w1() {
        qx1 qx1Var = this.a;
        return qx1Var.q1.getKeyboardHeight() + qx1Var.Xa >= an.M(20.0f);
    }

    @Override // of2
    public final boolean x0(long j) {
        TLRPC.ChatFull P0;
        qx1 qx1Var = this.a;
        TLRPC.Chat chat = qx1Var.e;
        if (chat == null || xg2.V(chat)) {
            return false;
        }
        wp7 messagesController = qx1Var.getMessagesController();
        long j2 = qx1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && O0 != null && O0.creator) {
            return true;
        }
        dv6 dv6Var = (dv6) messagesController.v1.f(j2);
        if (dv6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) dv6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // of2
    public final void x1(vf2 vf2Var, ct0 ct0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        hh7 messageObject = vf2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = ct0Var.a;
        byte b2 = 4;
        qx1 qx1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    qx1Var.f6(vf2Var, true, false, vf2Var.getLastTouchX(), vf2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        qx1Var.k2.k(messageObject.f2(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) qx1Var).currentAccount;
                boolean A = xg2.A(i, qx1Var.e, 24);
                if (A) {
                    i2 = ((e) qx1Var).currentAccount;
                    xg2.A(i2, qx1Var.e, 5);
                }
                fi fiVar = new fi((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                qx1Var.z5(fiVar, hl.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = cm3.n(message.from_id);
        byte b3 = 0;
        ow1 ow1Var = new ow1(this, message, b3);
        Pattern pattern = dl.a;
        Activity parentActivity = qx1Var.getParentActivity();
        jf jfVar = new jf(0, null, parentActivity);
        String M0 = oo6.M0(2131743836, null);
        df dfVar = jfVar.a;
        dfVar.V = M0;
        dfVar.X = an.X2(oo6.a0(null, null, 2131743835, wp7.w1(aee.w0).E1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        hrd.X(editText, fqd.A6, null);
        editText.setHint(oo6.M0(2131743834, null));
        hrd.D(editText, fqd.B6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(fqd.R(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new uk(parentActivity)});
        editText.setPadding(oo6.a0 ? an.M(24.0f) : 0, an.M(8.0f), oo6.a0 ? 0 : an.M(24.0f), an.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        jfVar.n(frameLayout);
        jfVar.j(oo6.M0(2131751527, null), new n(ow1Var, editText, b2));
        jfVar.g(oo6.M0(2131752532, null), null);
        dfVar.R = new rg(editText, b3);
        frameLayout.addView(editText, hyg.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        an.i3(new b1(editText, (byte) 15), 100L);
        qx1Var.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            hrd.X(textView, fqd.k7, null);
        }
    }

    @Override // of2
    public final void z1() {
        bqd bqdVar;
        qx1 qx1Var = this.a;
        if (qx1Var.q1 == null || qx1Var.getParentActivity() == null) {
            return;
        }
        Context context = qx1Var.q1.getContext();
        bqdVar = ((e) qx1Var).resourceProvider;
        xp5.V0(context, qx1Var, bqdVar, null);
    }
}
