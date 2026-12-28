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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kv1 implements hd2 {
    public final /* synthetic */ yv1 a;

    public kv1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override // hd2
    public final void A(od2 od2Var) {
        xa7 messageObject;
        if (od2Var == null || (messageObject = od2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int j1 = messageObject.j1();
        yv1 yv1Var = this.a;
        if (yv1Var.Gc == j1 && yv1Var.Hc == 7) {
            return;
        }
        p5c n1 = yv1Var.getMessagesController().n1(xa7.E0(messageObject.k));
        uzd uzdVar = new uzd();
        uzdVar.peer = n1;
        uzdVar.id = j1;
        d21 d21Var = yv1Var.Kc;
        if (d21Var != null) {
            d21Var.a(true);
            yv1Var.Kc = null;
        }
        int[] iArr = new int[1];
        lr1 lr1Var = new lr1(yv1Var, j1, od2Var, (byte) 2);
        lr1Var.b = new nj1(yv1Var, iArr, (byte) 15);
        yv1Var.Kc = lr1Var;
        lr1Var.d();
        iArr[0] = yv1Var.getConnectionsManager().sendRequestTyped(uzdVar, new lc((byte) 0), new zn1(yv1Var, lr1Var, iArr, od2Var, messageObject, (byte) 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hd2
    public final boolean A1(od2 od2Var, tub tubVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        zd0 zd0Var;
        int i6;
        int i7;
        vs1 vs1Var;
        us1 us1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(pe2.K(tubVar, false));
        yv1 yv1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || yv1Var.e == null || ((vs1Var = yv1Var.h1) != null && vs1Var.getVisibility() == 0) || ((us1Var = yv1Var.X) != null && us1Var.getVisibility() == 0)) ? 0 : 1;
        tub tubVar2 = yv1Var.e;
        int i9 = (tubVar2 == null || !(yv1Var.w4 == 0 || yv1Var.B4) || (pe2.T(tubVar2) && !yv1Var.e.megagroup)) ? 0 : 1;
        tub tubVar3 = yv1Var.e;
        int i10 = (tubVar3 == null || tubVar3.id != tubVar.id || yv1Var.u8()) ? 1 : 0;
        ee0[] ee0VarArr = new ee0[i10 + 1 + i8 + i9];
        ee0VarArr[0] = ee0.d;
        if (i10 != 0) {
            ee0VarArr[1] = tubVar.broadcast ? ee0.e : ee0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            ee0VarArr[i] = ee0.n;
            i++;
        }
        if (i9 != 0) {
            ee0VarArr[i] = ee0.r;
        }
        vub P0 = yv1Var.getMessagesController().P0(tubVar.id);
        if (P0 != null) {
            zd0Var = zd0.a(tubVar, P0, ee0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) yv1Var).classGuid;
            yt5 m = yt5.m(b6f.w0, 0, tubVar);
            yt5 m2 = yt5.m(b6f.w0, 1, tubVar);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = tubVar.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            zd0Var = new zd0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, tubVar, ee0VarArr, new yd0(tubVar, i2, yv7.V, (byte) 0));
        }
        if (sm4.k(zd0Var)) {
            sm4.t().P((ViewGroup) yv1Var.fragmentView, yv1Var.Na, zd0Var, new ag((Object) this, (Object) tubVar, (Object) od2Var, (byte) 16));
            return true;
        }
        g16 K = g16.K(yv1Var, od2Var);
        K.b(R.drawable.msg_openprofile, ki6.M0(2131747351, str), new yu1(this, tubVar, b), false);
        if (tubVar.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747376;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747364;
        }
        K.l(i6, ki6.M0(i7, str), new up1(this, od2Var, tubVar, (byte) 5), i3);
        K.l(R.drawable.msg_mention, ki6.M0(2131748248, str), new yu1(this, tubVar, (byte) 2), i4);
        K.l(R.drawable.msg_search, ki6.M0(2131753712, str), new yu1(this, tubVar, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -nm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // hd2
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            yv1 yv1Var = this.a;
            gz3.E0(yv1Var, xa7Var, yv1Var.pb, str2, str3, str4, str, i, i2, -1, yv1Var.g8());
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override // hd2
    public final boolean C0(long j) {
        vub P0;
        yv1 yv1Var = this.a;
        tub tubVar = yv1Var.e;
        if (tubVar == null || pe2.V(tubVar)) {
            return false;
        }
        gj7 messagesController = yv1Var.getMessagesController();
        long j2 = yv1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        tub O0 = messagesController.O0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && O0 != null && O0.creator) {
            return true;
        }
        xo6 xo6Var = (xo6) messagesController.v1.f(j2);
        if (xo6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) xo6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // hd2
    public final void D1(od2 od2Var) {
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // hd2
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
        if (od2Var == null || document == null) {
            return;
        }
        yv1 yv1Var = this.a;
        if (yv1Var.getParentLayout() == null || !Z1(od2Var)) {
            return;
        }
        boolean W3 = xa7.W3(document);
        od2Var.setScrimBlockBounds(rectF);
        g16 K = g16.K(yv1Var, od2Var);
        K.b(R.drawable.msg_download, ki6.M0(W3 ? 2131745473 : 2131745493, null), new up1(this, od2Var, document, (byte) 3), false);
        K.p = new vu1(od2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // hd2
    public final boolean E1() {
        yv1 yv1Var = this.a;
        return yv1Var.q1.getKeyboardHeight() + yv1Var.Xa >= nm.M(20.0f);
    }

    @Override // hd2
    public final void F(od2 od2Var) {
        xa7 messageObject = od2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.v6(true);
        yv1 yv1Var = this.a;
        yv1Var.getMessagesStorage().d2(xa7.E0(messageObject.k), messageObject.k);
        yv1Var.getMessagesController().o4.h(messageObject, true, false);
        e(od2Var, true, false, true);
    }

    @Override // hd2
    public final void G0(od2 od2Var, boolean z) {
        e(od2Var, z, true, false);
    }

    @Override // hd2
    public final void G1(od2 od2Var, es0 es0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = es0Var.a;
        byte b2 = 1;
        yv1 yv1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    yv1Var.f6(od2Var, true, false, od2Var.getLastTouchX(), od2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        yv1Var.k2.k(messageObject.g2(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) yv1Var).currentAccount;
                boolean A = pe2.A(i, yv1Var.e, 24);
                if (A) {
                    i2 = ((e) yv1Var).currentAccount;
                    pe2.A(i2, yv1Var.e, 5);
                }
                di diVar = new di((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                gsc gscVar = message.suggested_post;
                yv1Var.z5(diVar, uk.m(gscVar != null ? gscVar.price : null), !A);
                return;
            }
            return;
        }
        long n = fj3.n(message.from_id);
        byte b3 = 0;
        av1 av1Var = new av1(this, message, b3);
        Pattern pattern = qk.a;
        Activity parentActivity = yv1Var.getParentActivity();
        ef efVar = new ef(0, null, parentActivity);
        String M0 = ki6.M0(2131743836, null);
        ze zeVar = efVar.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(ki6.a0(null, null, 2131743835, gj7.w1(b6f.w0).E1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        cke.X(editText, aje.A6, null);
        editText.setHint(ki6.M0(2131743834, null));
        cke.D(editText, aje.B6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(aje.R(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new jk(parentActivity)});
        editText.setPadding(ki6.a0 ? nm.M(24.0f) : 0, nm.M(8.0f), ki6.a0 ? 0 : nm.M(24.0f), nm.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        efVar.n(frameLayout);
        efVar.j(ki6.M0(2131751527, null), new n(av1Var, editText, b2));
        efVar.g(ki6.M0(2131752532, null), null);
        zeVar.R = new mg(editText, b3);
        frameLayout.addView(editText, nqh.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        nm.i3(new b1(editText, (byte) 15), 100L);
        yv1Var.showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (fj3.n(r5) != r8.q6) goto L77;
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
    @Override // hd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(od2 od2Var, int i, float f, float f2, boolean z) {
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
        tub O0;
        TLRPC.Message message2;
        TLRPC.MessageReplyHeader messageReplyHeader3;
        TLRPC.MessageReplyHeader messageReplyHeader4;
        tub O02;
        TLRPC.MessageReplyHeader messageReplyHeader5;
        xa7 xa7Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean c = c();
        yv1 yv1Var = this.a;
        if (!c && !z) {
            aVar = ((e) yv1Var).actionBar;
            if ((aVar.D() || yv1Var.m8()) && !yv1Var.D9.y(od2Var.getMessageObject())) {
                yv1Var.cb(od2Var, f, f2, !od2Var.O2(f));
                return;
            }
            return;
        }
        if (n6f.B(yv1Var.f)) {
            f1(od2Var);
            return;
        }
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.r4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    du2.v(null, 2131744056, u41.b0(yv1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = fj3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.j1();
                storyItem.messageType = 3;
                teb.b(storyItem, yv1Var.f);
                yv1Var.getOrCreateStoryViewer().J(yv1Var.getParentActivity(), storyItem, leb.a(yv1Var.E0));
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
                long j2 = yv1Var.q6;
                message = messageObject.k;
                if (message == null && (messageReplyHeader6 = message.reply_to) != null) {
                    cic cicVar = messageReplyHeader6.reply_to_peer_id;
                    if (cicVar == null) {
                        str3 = str2;
                        hfc hfcVar = messageReplyHeader6.reply_from;
                        if (hfcVar != null) {
                            cic cicVar2 = hfcVar.from_id;
                            if (cicVar2 != null) {
                                if (!(cicVar2 instanceof tic)) {
                                    j2 = fj3.n(cicVar2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                cic cicVar3 = hfcVar.saved_from_peer;
                                if (cicVar3 != null) {
                                    j2 = fj3.n(cicVar3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(cicVar instanceof tic)) {
                            long n = fj3.n(cicVar);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            O0 = j >= 0 ? yv1Var.getMessagesController().O0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == yv1Var.q6 || O0 == null || pe2.t0(O0) || (!O0.left && !O0.kicked)) {
                                    if (((j == yv1Var.q6 && (!pe2.c0(yv1Var.e) || !z3)) || j == Long.MAX_VALUE) && (yv1Var.k4 != 3 || ((xa7Var = messageObject.C) != null && xa7Var.X1() == yv1Var.b()))) {
                                        int i2 = yv1Var.k4;
                                        if (i2 == 2 || i2 == 1) {
                                            yv1Var.w9.v(i);
                                            yv1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            yv1Var.q8 = bArr;
                                        } else if (num != null) {
                                            yv1Var.p8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                yv1Var.m8 = true;
                                                yv1Var.o8 = messageReplyHeader5.quote_text;
                                                yv1Var.r8 = r9;
                                                yv1Var.l8 = true;
                                            }
                                        }
                                        qd7 qd7Var = new qd7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!yv1Var.H0.R) {
                                            qd7Var.run();
                                            return;
                                        }
                                        yv1Var.K3 = false;
                                        yv1Var.Xb(false, true, false);
                                        yv1Var.Gd(yv1Var.getMediaDataController().f0(), yv1Var.getMediaDataController().i1, yv1Var.getMediaDataController().l0());
                                        nm.i3(qd7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.N1 != null) {
                                        d21 d21Var = yv1Var.Kc;
                                        if (d21Var != null) {
                                            d21Var.a(false);
                                            yv1Var.Kc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        final ev evVar = new ev(this, messageObject, od2Var);
                                        yv1Var.Kc = evVar;
                                        int j1 = messageObject.j1();
                                        ArrayList arrayList = launchActivity.h0;
                                        if (j < 0 && (O02 = gj7.w1(launchActivity.S).O0(Long.valueOf(-j))) != null && pe2.c0(O02)) {
                                            evVar.d();
                                            final byte b = 0;
                                            launchActivity.m0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: q76
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b2 = b;
                                                    ev evVar2 = evVar;
                                                    switch (b2) {
                                                        case 0:
                                                            String str5 = LaunchActivity.I1;
                                                            evVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.I1;
                                                            evVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, j1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        evVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            tub O03 = gj7.w1(launchActivity.S).O0(Long.valueOf(j3));
                                            if (O03 != null && O03.forum) {
                                                final byte b2 = 1;
                                                launchActivity.m0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: q76
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b22 = b2;
                                                        ev evVar2 = evVar;
                                                        switch (b22) {
                                                            case 0:
                                                                String str52 = LaunchActivity.I1;
                                                                evVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.I1;
                                                                evVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, j1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) h50.g(1, arrayList) : null;
                                        if (eVar == null || gj7.w1(launchActivity.S).C(bundle, eVar, null, null)) {
                                            nm.h3(new k76(launchActivity, bundle, bArr3, i, num2, str5, i3, j, evVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.e6()) {
                                TLRPC.Message message6 = messageObject.k;
                                u41.b0(yv1Var).Q(R.raw.error, 36, ki6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? pe2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !pe2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                yv1Var.rd(messageObject, true);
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
                    u41.b0(yv1Var).Q(R.raw.error, 36, ki6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? pe2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !pe2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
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
                u41.b0(yv1Var).Q(R.raw.error, 36, ki6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? pe2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !pe2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = yv1Var.q6;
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
            u41.b0(yv1Var).Q(R.raw.error, 36, ki6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? pe2.T(O0) ? 2131745996 : 2131745997 : 2131745995 : (O0 == null && O0.megagroup) ? 2131745818 : !pe2.T(O0) ? 2131745819 : 2131745820, null)).k(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // hd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(od2 od2Var) {
        xa7 messageObject;
        vfc vfcVar;
        int i;
        long j;
        ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (xa7) arrayList.get(0);
                xa7 xa7Var = messageObject;
                vfcVar = xa7Var.k.replies;
                if (vfcVar == null) {
                    i = vfcVar.read_max_id;
                    j = vfcVar.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                yv1 yv1Var = this.a;
                yv1Var.Aa(yv1Var.e.id, xa7Var, xa7Var.j1(), j2, i2, 0, null);
            }
        }
        messageObject = od2Var.getMessageObject();
        xa7 xa7Var2 = messageObject;
        vfcVar = xa7Var2.k.replies;
        if (vfcVar == null) {
        }
        int i22 = i;
        long j22 = j;
        yv1 yv1Var2 = this.a;
        yv1Var2.Aa(yv1Var2.e.id, xa7Var2, xa7Var2.j1(), j22, i22, 0, null);
    }

    @Override // hd2
    public final void I1() {
        wie wieVar;
        yv1 yv1Var = this.a;
        if (yv1Var.q1 == null || yv1Var.getParentActivity() == null) {
            return;
        }
        Context context = yv1Var.q1.getContext();
        wieVar = ((e) yv1Var).resourceProvider;
        lk5.V0(context, yv1Var, wieVar, null);
    }

    @Override // hd2
    public final boolean J() {
        SparseArray[] sparseArrayArr = this.a.t6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // hd2
    public final boolean J1(nn nnVar) {
        x7c n1;
        int i;
        yv1 yv1Var = this.a;
        if (!yv1Var.getMessagesController().T3() && nnVar != null && !nnVar.standard) {
            long documentId = nnVar.getDocumentId();
            TLRPC.Document document = nnVar.document;
            if (document == null) {
                i = ((e) yv1Var).currentAccount;
                document = cn.e(i, documentId);
            }
            if (document != null && (n1 = xa7.n1(document)) != null) {
                sy6.e0(b6f.w0).o0(n1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(n1);
                e24 e24Var = new e24(yv1Var, yv1Var.getParentActivity(), yv1Var.Na, arrayList);
                w14 w14Var = e24Var.o1;
                w14Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(w14Var);
                w14Var.r = imageReceiver;
                if (w14Var.d) {
                    imageReceiver.H();
                }
                w14Var.s = true;
                w14Var.w.f(true, 1.0f);
                w14Var.r.X(yt5.b(document), "140_140", yt5.c(og4.y(document.thumbs, 90, false, null, false), document), "140_140", at3.d(document.thumbs, aje.g6, 0.2f, true), 0L, null, null, 0);
                w14Var.r.k0(7);
                ImageReceiver imageReceiver2 = w14Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = w14Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.n0(w14Var);
                boolean g8 = yv1Var.g8();
                e24Var.j0 = g8;
                e24Var.h = g8;
                yv1Var.showDialog(e24Var);
                return true;
            }
        }
        return false;
    }

    @Override // hd2
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
        w02 w02Var;
        yv1 yv1Var = this.a;
        if (!z && (w02Var = yv1Var.g4) != null) {
            w02Var.b(od2Var.getMessageObject(), characterStyle instanceof k3f ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof gt4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        yv1Var.t6(characterStyle, z, od2Var.getMessageObject(), od2Var);
    }

    @Override // hd2
    public final boolean L() {
        yv1 yv1Var = this.a;
        return n6f.B(yv1Var.f) || n6f.D(yv1Var.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // hd2
    public final boolean L1(od2 od2Var, final qzc qzcVar) {
        char c;
        int i;
        zd0 b;
        int i2;
        vs1 vs1Var;
        us1 us1Var;
        final byte b2 = 0;
        if (!f()) {
            return false;
        }
        yv1 yv1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (yv1Var.e == null || ((vs1Var = yv1Var.h1) != null && vs1Var.getVisibility() == 0) || ((us1Var = yv1Var.X) != null && us1Var.getVisibility() == 0)) ? 0 : 1;
        tub tubVar = yv1Var.e;
        ?? r4 = (tubVar == null || !(yv1Var.w4 == 0 || yv1Var.B4) || (pe2.T(tubVar) && !yv1Var.e.megagroup)) ? 0 : 1;
        ee0[] ee0VarArr = new ee0[r2 + 2 + r4];
        ee0VarArr[0] = ee0.d;
        ee0VarArr[1] = ee0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            ee0VarArr[2] = ee0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            ee0VarArr[c] = ee0.r;
        }
        rzc c2 = yv1Var.getMessagesController().c2(qzcVar.id);
        if (c2 != null) {
            b = zd0.c(qzcVar, c2, ee0VarArr);
            if (!sm4.k(b)) {
                i2 = ((e) yv1Var).classGuid;
                b = zd0.b(qzcVar, i2, ee0VarArr);
            }
        } else {
            i = ((e) yv1Var).classGuid;
            b = zd0.b(qzcVar, i, ee0VarArr);
        }
        if (sm4.k(b)) {
            sm4.t().P((ViewGroup) yv1Var.fragmentView, yv1Var.Na, b, new ag((Object) this, (Object) od2Var, (Object) qzcVar, (byte) 15));
            return true;
        }
        g16 K = g16.K(yv1Var, od2Var);
        K.b(R.drawable.msg_openprofile, ki6.M0(2131747351, null), new Runnable(this) { // from class: wu1
            public final /* synthetic */ kv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                qzc qzcVar2 = qzcVar;
                kv1 kv1Var = this.b;
                switch (b5) {
                    case 0:
                        kv1Var.k(qzcVar2, false);
                        break;
                    case 1:
                        kv1Var.b(qzcVar2);
                        break;
                    default:
                        kv1Var.a.Na(qzcVar2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, ki6.M0(2131745157, null), new up1(this, od2Var, qzcVar, (byte) 4), false);
        K.l(R.drawable.msg_mention, ki6.M0(2131748248, null), new Runnable(this) { // from class: wu1
            public final /* synthetic */ kv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                qzc qzcVar2 = qzcVar;
                kv1 kv1Var = this.b;
                switch (b5) {
                    case 0:
                        kv1Var.k(qzcVar2, false);
                        break;
                    case 1:
                        kv1Var.b(qzcVar2);
                        break;
                    default:
                        kv1Var.a.Na(qzcVar2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, ki6.M0(2131753712, null), new Runnable(this) { // from class: wu1
            public final /* synthetic */ kv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                qzc qzcVar2 = qzcVar;
                kv1 kv1Var = this.b;
                switch (b5) {
                    case 0:
                        kv1Var.k(qzcVar2, false);
                        break;
                    case 1:
                        kv1Var.b(qzcVar2);
                        break;
                    default:
                        kv1Var.a.Na(qzcVar2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -nm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // hd2
    public final int N() {
        return this.a.k4;
    }

    @Override // hd2
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
        jr5 jr5Var;
        int i;
        int i2;
        jr5 jr5Var2;
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        jr5Var = ((e) yv1Var).parentLayout;
        if (jr5Var != null) {
            jr5Var2 = ((e) yv1Var).parentLayout;
            if (((ActionBarLayout) jr5Var2).w()) {
                return;
            }
        }
        Bundle bundle = new Bundle();
        boolean z2 = tLObject instanceof tub;
        if (z2) {
            bundle.putLong("chat_id", ((tub) tLObject).id);
        } else if (!(tLObject instanceof qzc)) {
            return;
        } else {
            bundle.putLong("user_id", ((qzc) tLObject).id);
        }
        if (!z || !z2) {
            if (pe2.V(z2 ? (tub) tLObject : null)) {
                tub tubVar = (tub) tLObject;
                i = ((e) yv1Var).currentAccount;
                long j = -tubVar.id;
                long j2 = tubVar.min ? 0L : tubVar.access_hash;
                i2 = ((e) yv1Var).currentAccount;
                xe4 xe4Var = new xe4(j, j2, 0, "open_channel", null, "channel_rec", null, ue4.g(i2), Utilities.b.nextLong());
                String i3 = ue4.i(i);
                if (i3 != null) {
                    ue4.e.postRunnable(new oe4(i3, xe4Var, (byte) 0));
                }
            }
            yv1Var.presentFragment(new yv1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, yv1Var.getResourceProvider(), yv1Var.getParentActivity());
        cke.h(aje.A8, yv1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        a8 a8Var = new a8(yv1Var.getParentActivity(), false, false);
        a8Var.k(ki6.M0(2131747376, null), R.drawable.msg_channel, null);
        a8Var.setMinimumWidth(yv7.p2);
        a8Var.setOnClickListener(new o81(this, (byte) 11));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(yv1Var.getParentActivity(), false, false);
        a8Var2.k(ki6.M0(2131746226, null), R.drawable.msg_addbot, null);
        a8Var2.setMinimumWidth(yv7.p2);
        a8Var2.setOnClickListener(new b0(this, (tub) tLObject, od2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        yv1 yv1Var2 = new yv1(bundle);
        yv1Var2.sa = true;
        yv1Var.presentFragmentAsPreviewWithMenu(yv1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        yv1Var.w5();
    }

    @Override // hd2
    public final void O(od2 od2Var) {
        xa7 primaryMessageObject = od2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.sd(primaryMessageObject, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [kv1] */
    @Override // hd2
    public final void O1(od2 od2Var) {
        tub tubVar;
        TLRPC.ChatParticipant chatParticipant;
        vub P0;
        qzc currentUser = od2Var.getCurrentUser();
        yv1 yv1Var = this.a;
        if (!nm.G1(yv1Var.getParentActivity()) || (tubVar = yv1Var.e) == null || currentUser == null || pe2.V(tubVar)) {
            return;
        }
        gj7 messagesController = yv1Var.getMessagesController();
        long j = yv1Var.e.id;
        long j2 = currentUser.id;
        xo6 xo6Var = (xo6) messagesController.v1.f(j);
        if (xo6Var == null && (P0 = messagesController.P0(j)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) xo6Var.f(j2);
        d(od2Var, chatParticipant);
    }

    @Override // hd2
    public final int P(od2 od2Var) {
        jp8 jp8Var;
        yv1 yv1Var = this.a;
        if (!yv1Var.Nd.f || (jp8Var = yv1Var.Wd) == null || jp8Var.n != od2Var || jp8Var.a.getWidth() <= 0) {
            return 0;
        }
        return yv1Var.Wd.a.getHeight();
    }

    @Override // hd2
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        yv1 yv1Var = this.a;
        if (yv1Var.l8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (yv1Var.getParentActivity() != null) {
            if (yv1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                rs1 rs1Var = yv1Var.e0;
                xa7 messageObject = od2Var.getMessageObject();
                xa7 messageObject2 = od2Var.getMessageObject();
                kr1 kr1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                d21 d21Var = yv1Var.Kc;
                if (d21Var != null) {
                    d21Var.a(true);
                    yv1Var.Kc = null;
                }
                if (str == null || od2Var.getMessageObject() == null) {
                    yv1Var.Kc = null;
                } else {
                    kr1Var = new kr1(yv1Var, od2Var.getMessageObject().j1(), str, od2Var, (byte) 1);
                    yv1Var.Kc = kr1Var;
                }
                rs1Var.w0(keyboardButtonProto, messageObject, messageObject2, kr1Var);
            }
        }
    }

    @Override // hd2
    public final void P1(od2 od2Var) {
        xa7 messageObject = od2Var.getMessageObject();
        yv1 yv1Var = this.a;
        yv1Var.A5 = messageObject;
        yv1Var.L7();
    }

    @Override // hd2
    public final void Q(od2 od2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() != null) {
            if (yv1Var.Ga == null) {
                x99 x99Var = new x99(yv1Var.getParentActivity());
                yv1Var.Ga = x99Var;
                yv1Var.q1.addView(x99Var, nqh.e(-1, -1, 48));
            }
            x99 x99Var2 = yv1Var.Ga;
            HashMap hashMap = x99Var2.a;
            ArrayList arrayList = x99Var2.c;
            arrayList.clear();
            int i = x99Var2.d;
            b6f h = b6f.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = sy6.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    tsc tscVar = (tsc) obj;
                    long j2 = tscVar.peer.user_id;
                    if (j2 != 0 && gj7.w1(i).b2(Long.valueOf(tscVar.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = gj7.w1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                yxb yxbVar = (yxb) arrayList4.get(i3);
                if (yxbVar instanceof iyb) {
                    long j3 = yxbVar.id;
                    if (j3 != j && !fj3.B(j3)) {
                        if (fj3.D(yxbVar.id)) {
                            qzc b2 = gj7.w1(i).b2(Long.valueOf(yxbVar.id));
                            if (b2 != null && !n6f.v(b2) && !n6f.z(b2) && !n6f.C(b2.id)) {
                                int i4 = yxbVar.folder_id;
                                long j4 = yxbVar.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            tub O0 = gj7.w1(i).O0(Long.valueOf(-yxbVar.id));
                            if (O0 != null && !O0.forum && !pe2.r0(O0) && ((!O0.gigagroup || pe2.N(O0)) && (!pe2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                                int i5 = yxbVar.folder_id;
                                long j5 = yxbVar.id;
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
            String b = x99.b(od2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && fj3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                w99 w99Var = new w99(x99Var2, od2Var, arrayList5, new e89(x99Var2, b, (byte) 8));
                w99Var.setBounds(0, 0, x99Var2.getMeasuredWidth(), x99Var2.getMeasuredHeight());
                w99Var.setCallback(x99Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, w99Var);
            }
        }
    }

    @Override // hd2
    public final om8 Q1() {
        return this.a.fb;
    }

    @Override // hd2
    public final hw1 R() {
        return this.a.ad;
    }

    @Override // hd2
    public final void R1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new cm2(str2, str, false), 0, spannableString.length(), 33);
        nm.g(spannableString);
        u41.b0(this.a).i(ki6.M0(2131751945, null)).j();
    }

    @Override // hd2
    public final void S0(od2 od2Var) {
        int i;
        int i2;
        fs1 fs1Var;
        xa7 primaryMessageObject = od2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.k3 = !primaryMessageObject.k3;
            primaryMessageObject.M1 = true;
            yv1 yv1Var = this.a;
            cs1 cs1Var = yv1Var.E0;
            if (cs1Var != null && (fs1Var = yv1Var.G0) != null && fs1Var.y < 0) {
                for (int childCount = cs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = yv1Var.E0.getChildAt(childCount);
                    yv1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && hwg.d(childAt)) {
                        i2 = yv1Var.r7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            yv1Var.sd(primaryMessageObject, false);
            ym5 ym5Var = yv1Var.T1;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            if (i < 0 || od2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            yv1Var.G0.g1(i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // hd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean S1(long j) {
        vub P0;
        yv1 yv1Var = this.a;
        tub tubVar = yv1Var.e;
        if (tubVar != null && !pe2.V(tubVar)) {
            gj7 messagesController = yv1Var.getMessagesController();
            long j2 = yv1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            xo6 xo6Var = (xo6) messagesController.v1.f(j2);
            if (xo6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
                for (int i = 0; i < P0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) xo6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // hd2
    public final void T(xa7 xa7Var) {
        this.a.s.put(xa7Var, Boolean.TRUE);
    }

    @Override // hd2
    public final void T0(od2 od2Var, float f, float f2) {
        this.a.f6(od2Var, true, false, f, f2, false, false, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x04fb, code lost:
    
        if (r12.paid_reactions_available == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0501, code lost:
    
        if (r9.isEmpty() != false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x053c, code lost:
    
        if (r6.f != null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0544, code lost:
    
        if (pe2.p0(r6.e) == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x054a, code lost:
    
        if (r9.isEmpty() != false) goto L161;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06e9  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0837 A[LOOP:2: B:227:0x0835->B:228:0x0837, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04cb  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r13v81 */
    @Override // hd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U0(od2 od2Var, nsc nscVar) {
        nsc nscVar2;
        final int i;
        lsc lscVar;
        moe moeVar;
        moe moeVar2;
        boolean z;
        String str;
        nsc nscVar3;
        final ?? r13;
        yv1 yv1Var;
        moe moeVar3;
        kn0 kn0Var;
        xa7 xa7Var;
        boolean z2;
        boolean z3;
        boolean z4;
        kn0 kn0Var2;
        wie wieVar;
        boolean z5;
        boolean z6;
        boolean z7;
        xa7 xa7Var2;
        yv1 yv1Var2;
        moe moeVar4;
        boolean z8;
        kn0 kn0Var3;
        ArrayList arrayList;
        rm1 rm1Var;
        ooe ooeVar;
        int size;
        int i2;
        ViewGroup viewGroup;
        ooe ooeVar2;
        boolean z9;
        qzc qzcVar;
        qzc qzcVar2;
        rzc rzcVar;
        vub vubVar;
        String str2;
        boolean z10;
        StringBuilder sb;
        final byte b;
        String str3;
        Calendar calendar;
        int i3;
        int i4;
        final yv1 yv1Var3 = this.a;
        if (yv1Var3.getParentActivity() != null && yv1Var3.getParentActivity() != null) {
            ym5 ym5Var = yv1Var3.Q1;
            if (ym5Var != null && ym5Var.c0) {
                ym5Var.f(true);
            }
            zt1 zt1Var = yv1Var3.U1;
            if (zt1Var != null && zt1Var.c0) {
                zt1Var.f(true);
            }
            xa7 primaryMessageObject = od2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia r1 = xa7.r1(primaryMessageObject);
            if (primaryMessageObject != null && (r1 instanceof TLRPC.TL_messageMediaToDo)) {
                yv1Var3.A5 = primaryMessageObject;
                yv1Var3.B5 = null;
                final ooe ooeVar3 = new ooe(yv1Var3.getParentActivity(), yv1Var3.getResourceProvider());
                final int i5 = nscVar.id;
                ooeVar3.O = od2Var;
                ooeVar3.S = i5;
                xa7 messageObject = od2Var.getMessageObject();
                ooeVar3.K = messageObject;
                ooeVar3.L = messageObject != null && messageObject.b4();
                od2 od2Var2 = ooeVar3.O;
                moe moeVar5 = ooeVar3.c;
                if (od2Var2 != null) {
                    ooeVar3.P = yv1Var3.Y9 - nm.M(4.0f);
                    ooeVar3.Q = od2Var.h;
                    if (od2Var.getParent() instanceof View) {
                        View view = (View) od2Var.getParent();
                        ooeVar3.P = view.getY() + ooeVar3.P;
                        ooeVar3.Q = view.getY() + ooeVar3.Q;
                    }
                    int width = ooeVar3.O.getWidth();
                    int height = ooeVar3.O.getHeight();
                    ooeVar3.O.getHeight();
                    noe noeVar = new noe(ooeVar3, ooeVar3.getContext(), b6f.w0, ooeVar3.O.getResourcesProvider(), i5, width, height);
                    ooeVar3.M = noeVar;
                    ooeVar3.O.t0(noeVar);
                    ooeVar3.M.u0(ooeVar3.O);
                    ooeVar3.M.setDelegate(new ph8((Object) ooeVar3, (byte) 27));
                    noe noeVar2 = ooeVar3.M;
                    xa7 xa7Var3 = ooeVar3.K;
                    ra7 currentMessagesGroup = ooeVar3.O.getCurrentMessagesGroup();
                    od2 od2Var3 = ooeVar3.O;
                    noeVar2.N3(xa7Var3, currentMessagesGroup, od2Var3.I, od2Var3.H, od2Var3.J, false);
                    moeVar5.addView(ooeVar3.M, new FrameLayout.LayoutParams(ooeVar3.O.getWidth(), height, 51));
                    uq8 uq8Var = new uq8(ooeVar3.getContext(), b6f.w0, ooeVar3.O.getResourcesProvider(), width, height, (byte) 1);
                    ooeVar3.N = uq8Var;
                    ooeVar3.O.v0(uq8Var);
                    ooeVar3.O.t0(ooeVar3.N);
                    ooeVar3.N.u0(ooeVar3.O);
                    ooeVar3.N.setDelegate(new kl2((byte) 29));
                    uq8 uq8Var2 = ooeVar3.N;
                    xa7 xa7Var4 = ooeVar3.K;
                    ra7 currentMessagesGroup2 = ooeVar3.O.getCurrentMessagesGroup();
                    od2 od2Var4 = ooeVar3.O;
                    uq8Var2.N3(xa7Var4, currentMessagesGroup2, od2Var4.I, od2Var4.H, od2Var4.J, false);
                    moeVar5.addView(ooeVar3.N, new FrameLayout.LayoutParams(ooeVar3.O.getWidth(), height, 51));
                }
                ms1 ms1Var = ooeVar3.e;
                ms1Var.bringToFront();
                moe moeVar6 = ooeVar3.d;
                moeVar6.bringToFront();
                ooeVar3.h.bringToFront();
                ms1Var.w(false);
                wie wieVar2 = ooeVar3.a;
                g16 I = g16.I(moeVar5, wieVar2, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) xa7.r1(ooeVar3.K);
                int i6 = 0;
                while (true) {
                    if (i6 >= tL_messageMediaToDo.todo.list.size()) {
                        nscVar2 = null;
                        i = -1;
                        break;
                    }
                    if (tL_messageMediaToDo.todo.list.get(i6).id == i5) {
                        nscVar2 = tL_messageMediaToDo.todo.list.get(i6);
                        i = i6;
                        break;
                    }
                    i6++;
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= tL_messageMediaToDo.completions.size()) {
                        lscVar = null;
                        break;
                    }
                    if (tL_messageMediaToDo.completions.get(i7).id == i5) {
                        lscVar = tL_messageMediaToDo.completions.get(i7);
                        break;
                    }
                    i7++;
                }
                if (!ooeVar3.K.q()) {
                    moeVar = moeVar5;
                    moeVar2 = moeVar6;
                    z = false;
                    str = null;
                } else if (lscVar != null) {
                    moeVar2 = moeVar6;
                    long j = lscVar.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        i3 = calendar.get(6);
                        i4 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        moeVar = moeVar5;
                    } catch (Exception e) {
                        e = e;
                        moeVar = moeVar5;
                    }
                    try {
                        int i8 = calendar.get(6);
                        int i9 = calendar.get(1);
                        str3 = (i8 == i3 && i4 == i9) ? ki6.a0(null, null, 2131743528, ki6.D0().o0().format(new Date(j))) : (i8 + 1 == i3 && i4 == i9) ? ki6.a0(null, null, 2131743527, ki6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? ki6.a0(null, null, 2131743529, ki6.D0().p0().format(new Date(j)), ki6.D0().o0().format(new Date(j))) : ki6.a0(null, null, 2131743529, ki6.D0().B0().format(new Date(j)), ki6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        tg4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, ki6.M0(2131743499, null), new Runnable() { // from class: koe
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i10 = i5;
                                yv1 yv1Var4 = yv1Var3;
                                ooe ooeVar4 = ooeVar3;
                                switch (b2) {
                                    case 0:
                                        iq8 iq8Var = new iq8(yv1Var4);
                                        iq8Var.A0(xa7.r1(ooeVar4.K), false, i10);
                                        iq8Var.i0 = new dx9(ooeVar4, yv1Var4, (byte) 18);
                                        yv1Var4.presentFragment(iq8Var);
                                        ooeVar4.b(false);
                                        break;
                                    case 1:
                                        if (yv1Var4.f8()) {
                                            Toast.makeText(ooeVar4.getContext(), ki6.M0(2131748132, null), 1).show();
                                        } else {
                                            noe noeVar3 = ooeVar4.M;
                                            noeVar3.g4(noeVar3.j2(i10), false);
                                        }
                                        ooeVar4.b(true);
                                        break;
                                    default:
                                        if (yv1Var4.f8()) {
                                            Toast.makeText(ooeVar4.getContext(), ki6.M0(2131748132, null), 1).show();
                                        } else {
                                            noe noeVar4 = ooeVar4.M;
                                            noeVar4.g4(noeVar4.j2(i10), false);
                                        }
                                        ooeVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        nscVar3 = nscVar2;
                        if (nscVar3 == null) {
                        }
                        if (ooeVar3.K.u(yv1Var3.e)) {
                        }
                        yv1Var = yv1Var3;
                        moeVar3 = moeVar;
                        I.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar2)));
                        nn0 k = ksg.k(wieVar2);
                        kn0Var = ooeVar3.J;
                        I.T(kn0Var, k, r13);
                        I.b0();
                        ViewGroup viewGroup2 = I.H;
                        ooeVar3.U = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        ooeVar3.U.setPivotY(0.0f);
                        moe moeVar7 = moeVar2;
                        moeVar7.addView(ooeVar3.U, nqh.e(-2, -2, 51));
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        yv1Var.Q6(primaryMessageObject, arrayList2, arrayList3, arrayList4);
                        rm1 rm1Var2 = new rm1(yv1Var, (byte) 11);
                        xa7Var = ooeVar3.K;
                        ArrayList arrayList5 = yv1Var.getMediaDataController().n;
                        if (yv1Var.C()) {
                        }
                        if (xa7Var.x3()) {
                        }
                        boolean z11 = z3;
                        if (!z2) {
                        }
                        if (yv1Var.e == null) {
                        }
                        kn0Var2 = kn0Var;
                        wieVar = wieVar2;
                        if (!z2) {
                        }
                        z5 = false;
                        qzc qzcVar3 = yv1Var.f;
                        if (qzcVar3 == null) {
                        }
                        wie resourceProvider = yv1Var.getResourceProvider();
                        if (z2) {
                        }
                        z6 = z5;
                        z7 = true;
                        g16 J = g16.J(moeVar3, resourceProvider, null, z7);
                        if (z4) {
                        }
                        size = arrayList2.size();
                        while (i2 < size) {
                        }
                        J.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar)));
                        J.T(kn0Var3, ksg.k(wieVar), false);
                        J.b0();
                        ViewGroup viewGroup3 = J.H;
                        ooeVar.W = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        ooeVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup4 = moeVar4;
                        viewGroup4.addView(ooeVar.W, nqh.e(-2, -2, 51));
                        viewGroup = ooeVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z8) {
                        }
                        ooeVar2.e();
                        ooeVar2.g0 = new uu1(this, (byte) 6);
                        ooeVar2.show();
                        return z9;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, ki6.M0(2131743499, null), new Runnable() { // from class: koe
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            int i10 = i5;
                            yv1 yv1Var4 = yv1Var3;
                            ooe ooeVar4 = ooeVar3;
                            switch (b2) {
                                case 0:
                                    iq8 iq8Var = new iq8(yv1Var4);
                                    iq8Var.A0(xa7.r1(ooeVar4.K), false, i10);
                                    iq8Var.i0 = new dx9(ooeVar4, yv1Var4, (byte) 18);
                                    yv1Var4.presentFragment(iq8Var);
                                    ooeVar4.b(false);
                                    break;
                                case 1:
                                    if (yv1Var4.f8()) {
                                        Toast.makeText(ooeVar4.getContext(), ki6.M0(2131748132, null), 1).show();
                                    } else {
                                        noe noeVar3 = ooeVar4.M;
                                        noeVar3.g4(noeVar3.j2(i10), false);
                                    }
                                    ooeVar4.b(true);
                                    break;
                                default:
                                    if (yv1Var4.f8()) {
                                        Toast.makeText(ooeVar4.getContext(), ki6.M0(2131748132, null), 1).show();
                                    } else {
                                        noe noeVar4 = ooeVar4.M;
                                        noeVar4.g4(noeVar4.j2(i10), false);
                                    }
                                    ooeVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    moeVar = moeVar5;
                    moeVar2 = moeVar6;
                    z = false;
                    str = null;
                    final byte b2 = 2;
                    I.b(R.drawable.msg_select, ki6.M0(2131743536, null), new Runnable() { // from class: koe
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            int i10 = i5;
                            yv1 yv1Var4 = yv1Var3;
                            ooe ooeVar4 = ooeVar3;
                            switch (b22) {
                                case 0:
                                    iq8 iq8Var = new iq8(yv1Var4);
                                    iq8Var.A0(xa7.r1(ooeVar4.K), false, i10);
                                    iq8Var.i0 = new dx9(ooeVar4, yv1Var4, (byte) 18);
                                    yv1Var4.presentFragment(iq8Var);
                                    ooeVar4.b(false);
                                    break;
                                case 1:
                                    if (yv1Var4.f8()) {
                                        Toast.makeText(ooeVar4.getContext(), ki6.M0(2131748132, null), 1).show();
                                    } else {
                                        noe noeVar3 = ooeVar4.M;
                                        noeVar3.g4(noeVar3.j2(i10), false);
                                    }
                                    ooeVar4.b(true);
                                    break;
                                default:
                                    if (yv1Var4.f8()) {
                                        Toast.makeText(ooeVar4.getContext(), ki6.M0(2131748132, null), 1).show();
                                    } else {
                                        noe noeVar4 = ooeVar4.M;
                                        noeVar4.g4(noeVar4.j2(i10), false);
                                    }
                                    ooeVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                nscVar3 = nscVar2;
                if (nscVar3 == null) {
                    I.b(R.drawable.menu_reply, ki6.M0(2131743520, str), new pdb(ooeVar3, yv1Var3, nscVar3, (byte) 15), z);
                    if (xa7.E0(ooeVar3.K.k) < 0) {
                        gj7 w1 = gj7.w1(ooeVar3.K.K1);
                        String q = fj3.q(w1.f2(xa7.E0(ooeVar3.K.k)));
                        StringBuilder sb2 = new StringBuilder("https://");
                        sb2.append(w1.S2);
                        sb2.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-xa7.E0(ooeVar3.K.k));
                            sb = sb2;
                        } else {
                            sb = sb2;
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(ooeVar3.K.j1());
                        sb.append("?task=");
                        sb.append(nscVar3.id);
                        String sb3 = sb.toString();
                        str2 = null;
                        z10 = false;
                        I.b(R.drawable.msg_link, ki6.M0(2131751685, null), new joe((Object) ooeVar3, (Object) sb3, (byte) (false ? 1 : 0)), false);
                    } else {
                        str2 = null;
                        z10 = false;
                    }
                    I.b(R.drawable.msg_copy, ki6.M0(2131751690, str2), new joe((Object) ooeVar3, (Object) nscVar3, (byte) 1), z10);
                    r13 = z10;
                } else {
                    r13 = z;
                }
                if (ooeVar3.K.u(yv1Var3.e)) {
                    I.b(R.drawable.msg_edit, ki6.M0(2131743523, null), new Runnable() { // from class: koe
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = r13;
                            int i10 = i;
                            yv1 yv1Var4 = yv1Var3;
                            ooe ooeVar4 = ooeVar3;
                            switch (b22) {
                                case 0:
                                    iq8 iq8Var = new iq8(yv1Var4);
                                    iq8Var.A0(xa7.r1(ooeVar4.K), false, i10);
                                    iq8Var.i0 = new dx9(ooeVar4, yv1Var4, (byte) 18);
                                    yv1Var4.presentFragment(iq8Var);
                                    ooeVar4.b(false);
                                    break;
                                case 1:
                                    if (yv1Var4.f8()) {
                                        Toast.makeText(ooeVar4.getContext(), ki6.M0(2131748132, null), 1).show();
                                    } else {
                                        noe noeVar3 = ooeVar4.M;
                                        noeVar3.g4(noeVar3.j2(i10), false);
                                    }
                                    ooeVar4.b(true);
                                    break;
                                default:
                                    if (yv1Var4.f8()) {
                                        Toast.makeText(ooeVar4.getContext(), ki6.M0(2131748132, null), 1).show();
                                    } else {
                                        noe noeVar4 = ooeVar4.M;
                                        noeVar4.g4(noeVar4.j2(i10), false);
                                    }
                                    ooeVar4.b(true);
                                    break;
                            }
                        }
                    }, r13);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        yv1Var = yv1Var3;
                        moeVar3 = moeVar;
                        I.b(R.drawable.msg_delete, ki6.M0(2131743524, null), new yma((Object) ooeVar3, (Object) tL_messageMediaToDo, i5, (Object) yv1Var, (byte) 15), r13);
                        I.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar2)));
                        nn0 k2 = ksg.k(wieVar2);
                        kn0Var = ooeVar3.J;
                        I.T(kn0Var, k2, r13);
                        I.b0();
                        ViewGroup viewGroup22 = I.H;
                        ooeVar3.U = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        ooeVar3.U.setPivotY(0.0f);
                        moe moeVar72 = moeVar2;
                        moeVar72.addView(ooeVar3.U, nqh.e(-2, -2, 51));
                        ArrayList arrayList22 = new ArrayList();
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        yv1Var.Q6(primaryMessageObject, arrayList22, arrayList32, arrayList42);
                        rm1 rm1Var22 = new rm1(yv1Var, (byte) 11);
                        xa7Var = ooeVar3.K;
                        ArrayList arrayList52 = yv1Var.getMediaDataController().n;
                        boolean z12 = yv1Var.C() && !yv1Var.f8() && yv1Var.f == null && xa7Var.G2() && !((pe2.T(yv1Var.e) && !yv1Var.e.megagroup) || pe2.p0(yv1Var.e) || arrayList52.isEmpty() || !xa7Var.k.reactions.can_see_list || xa7Var.x4());
                        if (xa7Var.x3()) {
                            z2 = z12;
                            vub P0 = yv1Var.getMessagesController().P0(-xa7Var.d1());
                            if (P0 != null) {
                                if (!yv1Var.C()) {
                                    if (yv1Var.k4 != 5) {
                                        if (!yv1Var.f8()) {
                                            if (xa7Var.p4()) {
                                                if (P0.available_reactions instanceof swb) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        } else {
                            z2 = z12;
                            if (!xa7Var.x4() && yv1Var.k4 != 5 && !yv1Var.C() && !yv1Var.f8() && xa7Var.p4()) {
                                if ((r12 = yv1Var.y8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z112 = z3;
                        z4 = (!z2 || yv1Var.f8() || yv1Var.e == null || !xa7Var.b4() || !xa7Var.C4() || xa7Var.l3() || xa7Var.A4() || xa7Var.z4() || xa7Var.k.media_unread || xa7Var.S4() || ConnectionsManager.getInstance(yv1Var.getCurrentAccount()).getCurrentTime() - xa7Var.k.date >= yv1Var.getMessagesController().r4.e1.f() || (!pe2.n0(yv1Var.e) && pe2.T(yv1Var.e)) || (vubVar = yv1Var.y8) == null || vubVar.participants_count > yv1Var.getMessagesController().r4.d1.f() || (xa7Var.k.action instanceof ccc) || yv1Var.k4 == 3 || !xa7Var.z() || pe2.p0(yv1Var.e)) ? false : true;
                        if (yv1Var.e == null && !xa7Var.a4() && pe2.p0(yv1Var.e)) {
                            kn0Var2 = kn0Var;
                            if (pe2.A(yv1Var.getCurrentAccount(), yv1Var.e, 24)) {
                                wieVar = wieVar2;
                                long j2 = yv1Var.e.linked_monoforum_id;
                                xa7Var.d1();
                                if (!z2 && yv1Var.e == null && yv1Var.h == null && (qzcVar = yv1Var.f) != null && !n6f.D(qzcVar) && !n6f.B(yv1Var.f) && !n6f.u(yv1Var.f)) {
                                    qzcVar2 = yv1Var.f;
                                    if (!qzcVar2.bot && !n6f.C(qzcVar2.id) && (((rzcVar = yv1Var.z8) == null || !rzcVar.read_dates_private) && !yv1Var.f8() && xa7Var.b4() && xa7Var.C4() && !xa7Var.l3() && !xa7Var.A4() && !xa7Var.z4() && !xa7Var.k.media_unread && !xa7Var.S4() && yv1Var.getConnectionsManager().getCurrentTime() - xa7Var.k.date < yv1Var.getMessagesController().r4.f1.f() && !(xa7Var.k.action instanceof ccc))) {
                                        z5 = true;
                                        qzc qzcVar32 = yv1Var.f;
                                        boolean z13 = ((qzcVar32 == null && (n6f.B(qzcVar32) || n6f.u(yv1Var.f))) || yv1Var.f8() || !xa7Var.k3() || (xa7Var.k.action instanceof ccc)) ? false : true;
                                        wie resourceProvider2 = yv1Var.getResourceProvider();
                                        if (!z2 || z4) {
                                            z6 = z5;
                                            z7 = true;
                                        } else {
                                            z6 = z5;
                                            z7 = false;
                                        }
                                        g16 J2 = g16.J(moeVar3, resourceProvider2, null, z7);
                                        if (z4) {
                                            xa7Var2 = xa7Var;
                                            yv1Var2 = yv1Var;
                                            moeVar4 = moeVar72;
                                            z8 = z112;
                                            kn0Var3 = kn0Var2;
                                            arrayList = arrayList32;
                                            rm1Var = rm1Var22;
                                            ooeVar = ooeVar3;
                                            if (z6) {
                                                J2.r(new yb7(ooeVar.getContext(), 0, xa7Var2, new ioe(ooeVar, (byte) 0), ooeVar.a), nqh.o(-1, 36));
                                                J2.k();
                                            } else if (z13) {
                                                J2.r(new yb7(ooeVar.getContext(), 1, xa7Var2, new ioe(ooeVar, (byte) 2), ooeVar.a), nqh.o(-1, 36));
                                                J2.k();
                                            }
                                        } else {
                                            ec7 ec7Var = new ec7(ooeVar3.getContext(), yv1Var.getCurrentAccount(), xa7Var, yv1Var.e);
                                            FrameLayout frameLayout = new FrameLayout(ooeVar3.getContext());
                                            frameLayout.addView(ec7Var, nqh.c(36.0f, -1));
                                            g16 M = J2.M();
                                            a8 a8Var = new a8(0, ooeVar3.a, ooeVar3.getContext(), true, false);
                                            a8Var.setItemHeight(44);
                                            a8Var.k(ki6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                                            a8Var.getTextView().setPadding(ki6.a0 ? 0 : nm.M(40.0f), 0, ki6.a0 ? nm.M(40.0f) : 0, 0);
                                            FrameLayout frameLayout2 = new FrameLayout(ooeVar3.getContext());
                                            LinearLayout linearLayout = new LinearLayout(ooeVar3.getContext());
                                            cke.h(aje.A8, wieVar, linearLayout);
                                            linearLayout.setOrientation(1);
                                            yv1 yv1Var4 = yv1Var;
                                            kf9 a = ec7Var.a();
                                            frameLayout2.addView(a8Var);
                                            linearLayout.addView(frameLayout2);
                                            linearLayout.addView(new j8(ooeVar3.getContext(), wieVar), nqh.o(-1, 8));
                                            frameLayout2.setOnClickListener(new qq8(J2, (byte) 1));
                                            z8 = z112;
                                            yv1Var2 = yv1Var4;
                                            kn0Var3 = kn0Var2;
                                            arrayList = arrayList32;
                                            moeVar4 = moeVar72;
                                            rm1Var = rm1Var22;
                                            xa7Var2 = xa7Var;
                                            rq8 rq8Var = new rq8(ooeVar3, ec7Var, yv1Var2, a, linearLayout, J2, M, (byte) 1);
                                            J2 = J2;
                                            ooeVar = ooeVar3;
                                            ec7Var.setOnClickListener(rq8Var);
                                            linearLayout.addView(a, nqh.o(-1, -2));
                                            M.q(linearLayout);
                                            J2.q(frameLayout);
                                            J2.k();
                                        }
                                        size = arrayList22.size();
                                        for (i2 = 0; i2 < size; i2++) {
                                            J2.b(((Integer) arrayList22.get(i2)).intValue(), (CharSequence) arrayList.get(i2), new ame((Object) ooeVar, (Object) rm1Var, ((Integer) arrayList42.get(i2)).intValue(), (byte) 2), false);
                                        }
                                        J2.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar)));
                                        J2.T(kn0Var3, ksg.k(wieVar), false);
                                        J2.b0();
                                        ViewGroup viewGroup32 = J2.H;
                                        ooeVar.W = viewGroup32;
                                        viewGroup32.setPivotX(0.0f);
                                        ooeVar.W.setPivotY(0.0f);
                                        ViewGroup viewGroup42 = moeVar4;
                                        viewGroup42.addView(ooeVar.W, nqh.e(-2, -2, 51));
                                        viewGroup = ooeVar.W;
                                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new uce((Object) ooeVar, (byte) 7));
                                            ooeVar.W.setOnTouchListener(new b7(ooeVar, (byte) 16));
                                        }
                                        if (z8) {
                                            ooeVar2 = ooeVar;
                                            z9 = true;
                                        } else {
                                            yv1 yv1Var5 = yv1Var2;
                                            vc9 vc9Var = new vc9((yv1Var2.getUserConfig().e() > yv1Var2.a() ? 1 : (yv1Var2.getUserConfig().e() == yv1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, yv1Var2.getCurrentAccount(), ooeVar.a, ooeVar.getContext(), yv1Var5);
                                            vc9Var.a = true;
                                            vc9Var.setPadding(nm.M(4.0f) + (ki6.a0 ? 0 : 24), nm.M(4.0f), nm.M(4.0f) + (ki6.a0 ? 24 : 0), nm.M(22.0f));
                                            ooeVar2 = ooeVar;
                                            xa7 xa7Var5 = xa7Var2;
                                            vc9Var.setDelegate(new fha(ooeVar2, yv1Var5, xa7Var5, vc9Var, false, (byte) 19));
                                            ooeVar2.T = vc9Var;
                                            viewGroup42.addView(vc9Var, nqh.e(-2, (int) ((vc9Var.getTopOffset() / nm.p) + 52.0f + 22.0f), 51));
                                            z9 = true;
                                            vc9Var.m(xa7Var5, yv1Var5.y8, true);
                                            ooeVar2.T.setTransitionProgress(1.0f);
                                        }
                                        ooeVar2.e();
                                        ooeVar2.g0 = new uu1(this, (byte) 6);
                                        ooeVar2.show();
                                        return z9;
                                    }
                                }
                                z5 = false;
                                qzc qzcVar322 = yv1Var.f;
                                if (qzcVar322 == null) {
                                }
                                wie resourceProvider22 = yv1Var.getResourceProvider();
                                if (z2) {
                                }
                                z6 = z5;
                                z7 = true;
                                g16 J22 = g16.J(moeVar3, resourceProvider22, null, z7);
                                if (z4) {
                                }
                                size = arrayList22.size();
                                while (i2 < size) {
                                }
                                J22.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar)));
                                J22.T(kn0Var3, ksg.k(wieVar), false);
                                J22.b0();
                                ViewGroup viewGroup322 = J22.H;
                                ooeVar.W = viewGroup322;
                                viewGroup322.setPivotX(0.0f);
                                ooeVar.W.setPivotY(0.0f);
                                ViewGroup viewGroup422 = moeVar4;
                                viewGroup422.addView(ooeVar.W, nqh.e(-2, -2, 51));
                                viewGroup = ooeVar.W;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z8) {
                                }
                                ooeVar2.e();
                                ooeVar2.g0 = new uu1(this, (byte) 6);
                                ooeVar2.show();
                                return z9;
                            }
                        } else {
                            kn0Var2 = kn0Var;
                        }
                        wieVar = wieVar2;
                        if (!z2) {
                            qzcVar2 = yv1Var.f;
                            if (!qzcVar2.bot) {
                                z5 = true;
                                qzc qzcVar3222 = yv1Var.f;
                                if (qzcVar3222 == null) {
                                }
                                wie resourceProvider222 = yv1Var.getResourceProvider();
                                if (z2) {
                                }
                                z6 = z5;
                                z7 = true;
                                g16 J222 = g16.J(moeVar3, resourceProvider222, null, z7);
                                if (z4) {
                                }
                                size = arrayList22.size();
                                while (i2 < size) {
                                }
                                J222.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar)));
                                J222.T(kn0Var3, ksg.k(wieVar), false);
                                J222.b0();
                                ViewGroup viewGroup3222 = J222.H;
                                ooeVar.W = viewGroup3222;
                                viewGroup3222.setPivotX(0.0f);
                                ooeVar.W.setPivotY(0.0f);
                                ViewGroup viewGroup4222 = moeVar4;
                                viewGroup4222.addView(ooeVar.W, nqh.e(-2, -2, 51));
                                viewGroup = ooeVar.W;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z8) {
                                }
                                ooeVar2.e();
                                ooeVar2.g0 = new uu1(this, (byte) 6);
                                ooeVar2.show();
                                return z9;
                            }
                        }
                        z5 = false;
                        qzc qzcVar32222 = yv1Var.f;
                        if (qzcVar32222 == null) {
                        }
                        wie resourceProvider2222 = yv1Var.getResourceProvider();
                        if (z2) {
                        }
                        z6 = z5;
                        z7 = true;
                        g16 J2222 = g16.J(moeVar3, resourceProvider2222, null, z7);
                        if (z4) {
                        }
                        size = arrayList22.size();
                        while (i2 < size) {
                        }
                        J2222.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar)));
                        J2222.T(kn0Var3, ksg.k(wieVar), false);
                        J2222.b0();
                        ViewGroup viewGroup32222 = J2222.H;
                        ooeVar.W = viewGroup32222;
                        viewGroup32222.setPivotX(0.0f);
                        ooeVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup42222 = moeVar4;
                        viewGroup42222.addView(ooeVar.W, nqh.e(-2, -2, 51));
                        viewGroup = ooeVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z8) {
                        }
                        ooeVar2.e();
                        ooeVar2.g0 = new uu1(this, (byte) 6);
                        ooeVar2.show();
                        return z9;
                    }
                }
                yv1Var = yv1Var3;
                moeVar3 = moeVar;
                I.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar2)));
                nn0 k22 = ksg.k(wieVar2);
                kn0Var = ooeVar3.J;
                I.T(kn0Var, k22, r13);
                I.b0();
                ViewGroup viewGroup222 = I.H;
                ooeVar3.U = viewGroup222;
                viewGroup222.setPivotX(0.0f);
                ooeVar3.U.setPivotY(0.0f);
                moe moeVar722 = moeVar2;
                moeVar722.addView(ooeVar3.U, nqh.e(-2, -2, 51));
                ArrayList arrayList222 = new ArrayList();
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                yv1Var.Q6(primaryMessageObject, arrayList222, arrayList322, arrayList422);
                rm1 rm1Var222 = new rm1(yv1Var, (byte) 11);
                xa7Var = ooeVar3.K;
                ArrayList arrayList522 = yv1Var.getMediaDataController().n;
                if (yv1Var.C()) {
                }
                if (xa7Var.x3()) {
                }
                boolean z1122 = z3;
                if (!z2) {
                }
                if (yv1Var.e == null) {
                }
                kn0Var2 = kn0Var;
                wieVar = wieVar2;
                if (!z2) {
                }
                z5 = false;
                qzc qzcVar322222 = yv1Var.f;
                if (qzcVar322222 == null) {
                }
                wie resourceProvider22222 = yv1Var.getResourceProvider();
                if (z2) {
                }
                z6 = z5;
                z7 = true;
                g16 J22222 = g16.J(moeVar3, resourceProvider22222, null, z7);
                if (z4) {
                }
                size = arrayList222.size();
                while (i2 < size) {
                }
                J22222.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar)));
                J22222.T(kn0Var3, ksg.k(wieVar), false);
                J22222.b0();
                ViewGroup viewGroup322222 = J22222.H;
                ooeVar.W = viewGroup322222;
                viewGroup322222.setPivotX(0.0f);
                ooeVar.W.setPivotY(0.0f);
                ViewGroup viewGroup422222 = moeVar4;
                viewGroup422222.addView(ooeVar.W, nqh.e(-2, -2, 51));
                viewGroup = ooeVar.W;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z8) {
                }
                ooeVar2.e();
                ooeVar2.g0 = new uu1(this, (byte) 6);
                ooeVar2.show();
                return z9;
            }
        }
        return false;
    }

    @Override // hd2
    public final void U1(od2 od2Var, dc8 dc8Var) {
        TLRPC.Message message;
        if (od2Var == null) {
            dc8Var.run();
            return;
        }
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject == null || ((messageObject.A4() && !messageObject.l3()) || (message = messageObject.k) == null || message.rich_message == null)) {
            dc8Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // hd2
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
        int i;
        int i2;
        yt5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        yv1 yv1Var = this.a;
        if (!isEmpty) {
            e21.u(yv1Var.getParentActivity(), "https://" + yv1Var.getMessagesController().S2 + "/nft/" + str);
            return;
        }
        i = ((e) yv1Var).currentAccount;
        xt8 xt8Var = new xt8(yv1Var, i, qzcVar, null, null, yv1Var.Na);
        od2Var.getLocationOnScreen(new int[2]);
        xt8Var.p2 = od2Var.getNameStatusX();
        xt8Var.q2 = od2Var.getNameStatusY();
        xt8Var.t2 = od2Var.getScaleX();
        xt8Var.r2 = od2Var.getLeft();
        xt8Var.s2 = od2Var.getTop();
        xt8Var.u2 = od2Var;
        int f = n6f.f(qzcVar);
        if (f < 7) {
            xt8Var.o2 = Integer.valueOf(yv1Var.getThemedColor(aje.l8[f]));
        } else {
            i2 = ((e) yv1Var).currentAccount;
            l01 l01Var = gj7.w1(i2).K3;
            xi7 g = l01Var != null ? l01Var.g(f) : null;
            xt8Var.o2 = g != null ? Integer.valueOf(g.f()) : null;
        }
        an anVar = od2Var.Pa;
        if (anVar != null && (anVar.f[0] instanceof cn)) {
            xt8Var.t2 *= 0.95f;
            if (document != null) {
                cg0 cg0Var = new cg0(yv1Var.getParentActivity());
                lob d = at3.d(document.thumbs, aje.g6, 0.2f, false);
                TLRPC.PhotoSize y = og4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = yt5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d != null && xa7.V2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = yt5.b(document);
                    str2 = "160_160";
                }
                yt5 yt5Var = b;
                String str3 = str2;
                cg0Var.setLayerNum(7);
                cg0Var.setRoundRadius(nm.M(4.0f));
                cg0Var.k(yt5Var, str3, yt5.c(y, document), "140_140", d, document);
                if (xa7.O4(document)) {
                    Integer num = xt8Var.o2;
                    cg0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : yv1Var.getThemedColor(aje.p6), PorterDuff.Mode.SRC_IN));
                    xt8Var.w2 = xa7.n1(document);
                } else {
                    xt8Var.w2 = xa7.n1(document);
                }
                xt8Var.v2 = cg0Var;
                xt8Var.y2 = true;
            }
        }
        yv1Var.showDialog(xt8Var);
    }

    @Override // hd2
    public final void V1(od2 od2Var) {
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.n6();
        messageObject.M1 = true;
        od2Var.N1();
        od2Var.requestLayout();
        this.a.H0.M(messageObject, false, false);
    }

    @Override // hd2
    public final String W0(od2 od2Var) {
        yv1 yv1Var;
        int i;
        if (od2Var.getMessageObject() == null || (i = (yv1Var = this.a).Gc) == 0 || i != od2Var.getMessageObject().j1() || yv1Var.Hc != 3) {
            return null;
        }
        return yv1Var.Jc;
    }

    @Override // hd2
    public final void W1(od2 od2Var, qzc qzcVar, float f, float f2) {
        a aVar;
        yv1 yv1Var = this.a;
        aVar = ((e) yv1Var).actionBar;
        boolean z = true;
        if (aVar.D() || yv1Var.m8()) {
            yv1Var.cb(od2Var, f, f2, true);
            return;
        }
        if (od2Var != null && od2Var.getMessageObject() != null && od2Var.getMessageObject().D4()) {
            x1(od2Var, 10);
            return;
        }
        if (!pe2.c0(yv1Var.e) && !yv1Var.u8()) {
            z = false;
        }
        k(qzcVar, z);
    }

    @Override // hd2
    public final void X(int i) {
        int i2;
        SpannableStringBuilder X2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        yv1 yv1Var = this.a;
        try {
            if (i == 0) {
                yv1Var.A5();
                nt1 nt1Var = yv1Var.S3;
                if (nt1Var != null) {
                    nt1Var.l(0L, 84, null, new uu1(this, b3));
                    yv1Var.S3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = ki6.x(yv1Var.getMessagesController().N3, true);
                if (yv1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) yv1Var).currentAccount;
                    X2 = nm.X2(ki6.G(xxe.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) yv1Var).currentAccount;
                    X2 = nm.X2(ki6.G(xxe.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                u41.b0(yv1Var).G(R.raw.transcribe, 6, X2).k(true);
                yv1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = ki6.x(yv1Var.getMessagesController().N3, true);
                u41 b0 = u41.b0(yv1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) nm.X2(ki6.G(yv1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? nm.S2(ki6.M0(2131743417, null), -1, 0, new uu1(this, b2), null) : yv1Var.getMessagesController().N3 <= 0 ? "" : nm.S2(ki6.a0(null, null, 2131743416, x2), -1, 0, new uu1(this, b), null));
                b0.getClass();
                u31 u31Var = new u31(b0.X(), b0.c);
                u31Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                u31Var.b.setText(append);
                u31Var.b.setSingleLine(false);
                u31Var.b.setMaxLines(6);
                b0.b(u31Var, 7000).k(true);
                oy0.H.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // hd2
    public final boolean X1(xa7 xa7Var) {
        return !this.a.s.containsKey(xa7Var);
    }

    @Override // hd2
    public final boolean Y() {
        return this.a.k4 == 0;
    }

    @Override // hd2
    public final void Y0(od2 od2Var) {
        if (od2Var.getMessageObject().L3()) {
            b1();
            return;
        }
        yv1 yv1Var = this.a;
        if (yv1Var.E3 || yv1Var.E0 == null || yv1Var.getParentActivity() == null || yv1Var.fragmentView == null) {
            return;
        }
        if (yv1Var.N2 == null) {
            int indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            ym5 D4 = yv1Var.D4(250.0f, 3, indexOfChild + 1, false);
            yv1Var.N2 = D4;
            D4.v(ki6.M0(2131748971, null));
        }
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject != null) {
            qzc currentUser = od2Var.getCurrentUser();
            float compactForwardHintTop = od2Var.getCompactForwardHintTop();
            if (Float.isNaN(compactForwardHintTop)) {
                if (currentUser == null || currentUser.id != 0) {
                    compactForwardHintTop = nm.M(22.0f);
                    if (!messageObject.b4() && od2Var.E9 && od2Var.p9 != null) {
                        compactForwardHintTop += nm.M(20.0f);
                    }
                } else {
                    compactForwardHintTop = (od2Var.getMeasuredHeight() - Math.max(0, od2Var.getBottom() - ((View) od2Var.getParent()).getMeasuredHeight())) - nm.M(50.0f);
                }
            }
            if (yv1Var.F7(od2Var, compactForwardHintTop) > nm.M(80.0f)) {
                yv1Var.N2.z(yv1Var.E7(od2Var, od2Var.getForwardNameCenterX()), yv1Var.F7(od2Var, compactForwardHintTop) - nm.M(4.0f), true);
            }
        }
    }

    @Override // hd2
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        yv1 yv1Var = this.a;
        yv1Var.getSendMessagesHelper().m0(true, od2Var.getMessageObject(), keyboardInlineButton, null, null, yv1Var);
    }

    @Override // hd2
    public final CharacterStyle Z(od2 od2Var) {
        yv1 yv1Var;
        int i;
        if (od2Var.getMessageObject() == null || (i = (yv1Var = this.a).Gc) == 0 || i != od2Var.getMessageObject().j1() || yv1Var.Hc != 1) {
            return null;
        }
        return yv1Var.Ic;
    }

    @Override // hd2
    public final boolean Z1(od2 od2Var) {
        xa7 messageObject = od2Var == null ? null : od2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        yv1 yv1Var = this.a;
        return (yv1Var.k4 == 1 || yv1Var.i8() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    public final void a(tub tubVar) {
        SpannableStringBuilder spannableStringBuilder;
        yv1 yv1Var = this.a;
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null) {
            CharSequence fieldText = rs1Var.getFieldText();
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
            String K = pe2.K(tubVar, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                yv1Var.e0.setFieldText(spannableStringBuilder);
                nm.i3(new uu1(this, (byte) 8), 200L);
            }
        }
    }

    @Override // hd2
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        xa7 messageObject;
        TLRPC.Message message;
        ylc ylcVar;
        if (od2Var != null && pageBlock != null) {
            yv1 yv1Var = this.a;
            if (yv1Var.getParentActivity() != null && (messageObject = od2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (ylcVar = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    bs9 bs9Var = (bs9) arrayList2.get(i);
                    if (bs9Var instanceof os9) {
                        arrayList.add(((os9) bs9Var).w0);
                    } else if (bs9Var instanceof at9) {
                        arrayList.add(((at9) bs9Var).w0);
                    } else if (bs9Var instanceof gs9) {
                        ArrayList arrayList3 = ((gs9) bs9Var).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((vr9) obj).b);
                        }
                    } else if (bs9Var instanceof ss9) {
                        ArrayList arrayList4 = ((ss9) bs9Var).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((vr9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.U1(null, yv1Var, null);
                    return s0.n1(null, null, null, null, null, null, null, indexOf, new su1(yv1Var, arrayList), null, 0L, 0L, 0L, true, new ru1(ylcVar, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    public final void b(qzc qzcVar) {
        SpannableStringBuilder spannableStringBuilder;
        yv1 yv1Var = this.a;
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null) {
            CharSequence fieldText = rs1Var.getFieldText();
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
            String p = n6f.p(qzcVar);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(rh4.q(n6f.k(qzcVar, false), " "));
                spannableString.setSpan(new k3f(String.valueOf(qzcVar.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            yv1Var.e0.setFieldText(spannableStringBuilder);
            nm.i3(new uu1(this, (byte) 7), 200L);
        }
    }

    @Override // hd2
    public final boolean b0() {
        boolean z;
        yv1 yv1Var = this.a;
        if (yv1Var.m8()) {
            return false;
        }
        z = ((e) yv1Var).inPreviewMode;
        return !z;
    }

    @Override // hd2
    public final void b1() {
        yv1 yv1Var = this.a;
        yv1Var.o6();
        UndoView undoView = yv1Var.R3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, yv1Var.q6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // hd2
    public final void b2(od2 od2Var, float f, float f2) {
        xa7 messageObject = od2Var.getMessageObject();
        int i = messageObject.D;
        yv1 yv1Var = this.a;
        if (i != 16) {
            yv1Var.f6(od2Var, true, false, f, f2, messageObject.V3(), false, false);
            return;
        }
        ibc ibcVar = messageObject.k.action;
        int i2 = 0;
        if (!(ibcVar instanceof gcc)) {
            qzc qzcVar = yv1Var.f;
            if (qzcVar != null) {
                boolean W4 = messageObject.W4();
                rzc rzcVar = yv1Var.z8;
                if (rzcVar != null && rzcVar.video_calls_available) {
                    i2 = 1;
                }
                yhf.m(qzcVar, W4, i2, yv1Var.getParentActivity(), yv1Var.getMessagesController().c2(yv1Var.f.id), yv1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(yv1Var.a()));
        ArrayList<cic> arrayList = ((gcc) ibcVar).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            cic cicVar = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(fj3.n(cicVar)));
        }
        j4c j4cVar = new j4c();
        j4cVar.msg_id = messageObject.j1();
        ze zeVar = new ze(3, null, yv1Var.getParentActivity());
        y7e y7eVar = new y7e();
        y7eVar.call = j4cVar;
        y7eVar.limit = yv1Var.getMessagesController().r4.M3.f();
        zeVar.setOnCancelListener(new xu0(this, yv1Var.getConnectionsManager().sendRequest(y7eVar, new hp0((Object) this, (Object) zeVar, (Object) hashSet, (Object) j4cVar, (Object) messageObject, (byte) 5)), (byte) 2));
        zeVar.r(600L);
    }

    @Override // hd2
    public final boolean c() {
        a aVar;
        a aVar2;
        boolean z;
        yv1 yv1Var = this.a;
        aVar = ((e) yv1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) yv1Var).actionBar;
        if (aVar2.D() || yv1Var.m8()) {
            return false;
        }
        z = ((e) yv1Var).inPreviewMode;
        return !z;
    }

    @Override // hd2
    public final void c0(od2 od2Var, tub tubVar, int i, float f, float f2, boolean z) {
        a aVar;
        xa7 messageObject;
        if (tubVar == null) {
            return;
        }
        yv1 yv1Var = this.a;
        aVar = ((e) yv1Var).actionBar;
        if (aVar.D() || yv1Var.m8()) {
            yv1Var.cb(od2Var, f, f2, true);
            return;
        }
        if (z || !tubVar.signature_profiles || (messageObject = od2Var.getMessageObject()) == null || xa7.E0(messageObject.k) == 1271266957) {
            g(od2Var, tubVar, i, z);
        } else {
            yv1Var.Pa(fj3.n(messageObject.k.from_id));
        }
    }

    @Override // hd2
    public final void c1(od2 od2Var) {
        yv1 yv1Var = this.a;
        if (!yv1Var.getMessagesController().n5()) {
            ze zeVar = new ze(3, null, yv1Var.getParentActivity());
            zeVar.r(200L);
            yv1Var.getMessagesController().T0(new sh7(this, zeVar, od2Var, (byte) 12));
        } else {
            if (od2Var.getMessageObject() != null) {
                od2Var.getMessageObject().u2 = Boolean.FALSE;
            }
            od2Var.b4();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(od2 od2Var, TLObject tLObject) {
        tub tubVar;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        wie wieVar;
        qzc currentUser = od2Var.getCurrentUser();
        yv1 yv1Var = this.a;
        yv1Var.getUserConfig().f();
        if (!nm.G1(yv1Var.getParentActivity()) || (tubVar = yv1Var.e) == null || currentUser == null || pe2.V(tubVar)) {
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
                z = channelParticipant.promoted_by == yv1Var.getUserConfig().e();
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
                    z2 = channelParticipant2.promoted_by == yv1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = yv1Var.getParentActivity();
                i = ((e) yv1Var).currentAccount;
                long j = -yv1Var.e.id;
                wieVar = ((e) yv1Var).resourceProvider;
                tee.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, wieVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (pe2.T(yv1Var.e)) {
                    yqd yqdVar = new yqd();
                    yv1Var.getMessagesController();
                    yqdVar.channel = gj7.k1(yv1Var.e);
                    yqdVar.participant = yv1Var.getMessagesController().n1(currentUser.id);
                    yv1Var.getConnectionsManager().sendRequestTyped(yqdVar, new lc(b), new jg2((Object) this, (Object) od2Var, (byte) 8));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == yv1Var.getUserConfig().e();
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
        Activity parentActivity2 = yv1Var.getParentActivity();
        i = ((e) yv1Var).currentAccount;
        long j2 = -yv1Var.e.id;
        wieVar = ((e) yv1Var).resourceProvider;
        tee.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, wieVar);
    }

    @Override // hd2
    public final void d0(xa7 xa7Var) {
        if (xa7.Y4(xa7Var.k)) {
            this.a.Pb(xa7Var, true);
        }
    }

    @Override // hd2
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.v6(od2Var, reactionCount, z, f, f2);
    }

    @Override // hd2
    public final void d2() {
        this.a.Y7();
    }

    public final void e(od2 od2Var, boolean z, boolean z2, boolean z3) {
        xa7 primaryMessageObject;
        int i;
        int i2;
        fs1 fs1Var;
        if (od2Var == null || (primaryMessageObject = od2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        yv1 yv1Var = this.a;
        cs1 cs1Var = yv1Var.E0;
        if (cs1Var != null && (fs1Var = yv1Var.G0) != null && fs1Var.y < 0) {
            for (int childCount = cs1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = yv1Var.E0.getChildAt(childCount);
                yv1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && hwg.d(childAt)) {
                    i2 = yv1Var.r7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && od2Var.getCurrentMessagesGroup() == null) {
            fs1 fs1Var2 = yv1Var.G0;
            if (z3) {
                yv1Var.E0.getClass();
                fs1Var2.h1(RecyclerView.U(od2Var), od2Var.getTop() - ((int) yv1Var.Y9), false);
            } else {
                fs1Var2.g1(i, i2);
            }
        }
        yv1Var.g1 = z2;
        yv1Var.sd(primaryMessageObject, false);
        yv1Var.g1 = false;
    }

    @Override // hd2
    public final void e0(String str) {
        yv1 yv1Var = this.a;
        vs1 vs1Var = yv1Var.h1;
        if (vs1Var == null || vs1Var.getVisibility() != 0) {
            us1 us1Var = yv1Var.X;
            if ((us1Var == null || us1Var.getVisibility() != 0) && yv1Var.e0 != null && str != null && str.length() > 0) {
                yv1Var.e0.setFieldText("@" + str + " ");
                yv1Var.e0.u1();
            }
        }
    }

    @Override // hd2
    public final void e1(od2 od2Var) {
        int i;
        ng2 ng2Var;
        ra7 ra7Var;
        int i2;
        yv1 yv1Var = this.a;
        x99 x99Var = yv1Var.Ga;
        if (x99Var != null) {
            HashMap hashMap = x99Var.a;
            w99 w99Var = (w99) hashMap.get(x99.b(od2Var));
            n41 n41Var = null;
            xa7 xa7Var = w99Var != null ? w99Var.I : null;
            w99 w99Var2 = (w99) yv1Var.Ga.a.get(x99.b(od2Var));
            long j = (w99Var2 == null || (i2 = w99Var2.V) == -1) ? 0L : w99Var2.x[i2].d;
            if (xa7Var != null && j != 0) {
                Activity parentActivity = yv1Var.getParentActivity();
                i = ((e) yv1Var).currentAccount;
                if (!qk.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (xa7Var.h1() == 0 || (ra7Var = (ra7) yv1Var.U6.f(xa7Var.h1())) == null) ? null : ra7Var.d;
                    if (arrayList == null) {
                        arrayList = ss6.t(xa7Var);
                    }
                    boolean z = j == b6f.h(b6f.w0).n;
                    long j2 = j;
                    ng2 ng2Var2 = new ng2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        ng2Var2.run();
                        ng2Var = null;
                    } else {
                        ng2Var = ng2Var2;
                    }
                    n41Var = u41.v(yv1Var.getParentActivity(), yv1Var, null, 1, j2, 1, yv1Var.getThemedColor(aje.oj), yv1Var.getThemedColor(aje.qj), 5000, false, ng2Var);
                    n41Var.k = true;
                    n41Var.k(n41Var.e instanceof y31);
                }
            }
            w99 w99Var3 = (w99) hashMap.get(x99.b(od2Var));
            if (w99Var3 != null) {
                if (n41Var == null) {
                    w99Var3.V = -1;
                    w99Var3.d();
                    return;
                }
                s31 s31Var = n41Var.e;
                if (!(s31Var instanceof u31)) {
                    w99Var3.d();
                    return;
                }
                u31 u31Var = (u31) s31Var;
                w99Var3.a0 = u31Var;
                u31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = w99Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(w99Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // hd2
    public final void e2(od2 od2Var) {
        yv1 yv1Var = this.a;
        yv1Var.gb.k(od2Var, yv1Var, true);
        yv1Var.E0.P0(false);
    }

    public final boolean f() {
        yv1 yv1Var = this.a;
        if (n6f.D(yv1Var.f)) {
            return true;
        }
        tub tubVar = yv1Var.e;
        if (tubVar != null) {
            return !pe2.T(tubVar) || yv1Var.e.megagroup;
        }
        return false;
    }

    @Override // hd2
    public final void f0(od2 od2Var, int i) {
        boolean z = od2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        yv1 yv1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) od2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (yv1Var.q6 != j) {
                yv1Var.presentFragment(yv1.ra(j));
            } else {
                yv1Var.t1.e(false, false);
            }
        }
        if (od2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            yv1Var.presentFragment(ProfileActivity.m3(((TLRPC.TL_messageMediaGiveawayResults) od2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (pe2.t0(r1) != false) goto L82;
     */
    @Override // hd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1(od2 od2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        hfc hfcVar;
        int i2;
        TLRPC.Message message2;
        int i3;
        cic cicVar;
        ra7 ra7Var;
        int i4;
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() == null) {
            return;
        }
        nwe nweVar = yv1Var.k2;
        boolean z = true;
        if (nweVar != null && yv1Var.w4 == 0 && (od2Var.r6 || od2Var.s6)) {
            nweVar.k(od2Var.getMessageObject().g2(), true);
            return;
        }
        if (yv1Var.getMessagesController().B2()) {
            i4 = ((e) yv1Var).currentAccount;
            jog.b(i4);
            return;
        }
        rs1 rs1Var = yv1Var.e0;
        if (rs1Var != null) {
            rs1Var.W();
        }
        xa7 messageObject = od2Var.getMessageObject();
        int i5 = yv1Var.k4;
        if (i5 == 2) {
            yv1Var.w9.v(messageObject.j1());
            yv1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && yv1Var.h4 == 2) || !((!n6f.B(yv1Var.f) && !n6f.D(yv1Var.f)) || (hfcVar = messageObject.k.fwd_from) == null || hfcVar.saved_from_peer == null))) {
            if (n6f.B(yv1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                yv1Var.Aa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (yv1Var.k4 == 7 && yv1Var.h4 == 2) {
                yv1Var.Fa(messageObject);
                return;
            } else {
                yv1Var.Ga(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.h1() == 0 || (ra7Var = (ra7) yv1Var.U6.f(messageObject.h1())) == null) ? null : ra7Var.d;
        if (arrayList == null) {
            arrayList = ss6.t(messageObject);
        }
        if (yv1Var.getMessagesController().r5()) {
            int i6 = messageObject.K1;
            if (!messageObject.D4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long E0 = xa7.E0(message2);
                tub O0 = gj7.w1(i6).O0(Long.valueOf(-E0));
                if (O0 == null || !O0.noforwards) {
                    if (E0 >= 0 || !pe2.V(O0)) {
                        hfc hfcVar2 = messageObject.k.fwd_from;
                        if (hfcVar2 != null && (cicVar = hfcVar2.from_id) != null && (hfcVar2.flags & 4) != 0) {
                            long n = fj3.n(cicVar);
                            tub O02 = gj7.w1(i6).O0(Long.valueOf(-n));
                            if (n < 0) {
                                if (O02 != null) {
                                }
                                if (pe2.V(O02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    yv1Var.showDialog(new gv1(this, yv1Var.getParentActivity(), yv1Var, arrayList, pe2.T(yv1Var.e), z2, yv1Var.Na, z2, messageObject));
                    Activity parentActivity = yv1Var.getParentActivity();
                    i2 = ((e) yv1Var).classGuid;
                    nm.l3(parentActivity, i2);
                    yv1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        yv1Var.showDialog(new gv1(this, yv1Var.getParentActivity(), yv1Var, arrayList, pe2.T(yv1Var.e), z22, yv1Var.Na, z22, messageObject));
        Activity parentActivity2 = yv1Var.getParentActivity();
        i2 = ((e) yv1Var).classGuid;
        nm.l3(parentActivity2, i2);
        yv1Var.fragmentView.requestLayout();
    }

    @Override // hd2
    public final void f2(od2 od2Var, boolean z, boolean z2) {
        e(od2Var, z, true, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(od2 od2Var, tub tubVar, int i, boolean z) {
        int i2;
        lr1 lr1Var;
        lr1 lr1Var2;
        xe4 xe4Var;
        yv1 yv1Var = this.a;
        tub tubVar2 = yv1Var.e;
        if (tubVar2 != null) {
            long j = tubVar.id;
            long j2 = tubVar2.id;
            if (j == j2) {
                xr1 xr1Var = yv1Var.t1;
                if (xr1Var != null && i == 0) {
                    xr1Var.e(false, false);
                    return;
                } else {
                    if (od2Var.getMessageObject() != null) {
                        yv1Var.l(i, od2Var.getMessageObject().j1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !yv1Var.u8()) {
                return;
            }
        } else {
            i2 = i;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", tubVar.id);
        if (i2 != 0) {
            bundle.putInt("message_id", i2);
        }
        w02 w02Var = yv1Var.g4;
        if (w02Var != null) {
            xa7 messageObject = od2Var.getMessageObject();
            hfc hfcVar = (messageObject == null || messageObject.j1() <= 0) ? null : messageObject.k.fwd_from;
            if (hfcVar != null) {
                cic cicVar = hfcVar.from_id;
                if ((cicVar instanceof pic) && cicVar.channel_id == tubVar.id) {
                    int currentAccount = w02Var.r.getCurrentAccount();
                    String str = w02Var.y;
                    long E0 = xa7.E0(messageObject.k);
                    int j1 = messageObject.j1();
                    long j3 = tubVar.id;
                    int i3 = hfcVar.channel_post;
                    int g = ue4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        xe4Var = null;
                    } else {
                        xe4Var = new xe4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        xe4Var.k = E0;
                        xe4Var.l = j1;
                    }
                    if (xe4Var != null) {
                        dy3 dy3Var = ue4.h;
                        xe xeVar = new xe(currentAccount, (Object) xe4Var, (byte) 25);
                        dy3Var.b = bundle;
                        dy3Var.c = xeVar;
                    }
                }
            }
        }
        if (z) {
            d21 d21Var = yv1Var.Kc;
            if (d21Var != null) {
                d21Var.a(true);
                yv1Var.Kc = null;
            }
            if (od2Var != null && od2Var.getMessageObject() != null) {
                lr1Var2 = new lr1(yv1Var, od2Var.getMessageObject().j1(), od2Var, (byte) 0);
                yv1Var.Kc = lr1Var2;
                if (yv1Var.getMessagesController().C(bundle, yv1Var, od2Var.getMessageObject(), lr1Var2)) {
                    return;
                }
                yv1 yv1Var2 = new yv1(bundle);
                if (lr1Var2 == null || i2 == 0) {
                    yv1Var.presentFragment(yv1Var2);
                    return;
                }
                lr1 lr1Var3 = lr1Var2;
                nm.i3(new qd7((Object) this, (Object) lr1Var3, (Object) tubVar, i2, (Object) yv1Var2, (byte) 9), 5000L);
                lr1Var3.d();
                return;
            }
            lr1Var = null;
            yv1Var.Kc = null;
        } else {
            lr1Var = null;
        }
        lr1Var2 = lr1Var;
        if (yv1Var.getMessagesController().C(bundle, yv1Var, od2Var.getMessageObject(), lr1Var2)) {
        }
    }

    @Override // hd2
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
        xa7 messageObject = od2Var.getMessageObject();
        if (messageObject != null) {
            int a = zq8.a(messageObject);
            boolean a2 = esg.a(a, 7);
            yv1 yv1Var = this.a;
            if (a2) {
                u41.b0(yv1Var).Q(R.raw.e_hand_2, 36, zq8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                yv1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                od2Var.Z(true);
                return;
            }
            if (yv1Var.getParentActivity() != null) {
                if (yv1Var.G2 == null) {
                    int indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    ym5 D4 = yv1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    yv1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<md2> pollButtons = od2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        md2 md2Var = pollButtons.get(i4);
                        float y = ((od2Var.getY() + md2Var.b) - nm.M(4.0f)) - yv1Var.Y9;
                        yv1Var.J2 = nm.M(13.3f) + md2Var.a;
                        int h = mq1.h(6.0f, md2Var.b, i3);
                        yv1Var.K2 = h;
                        if (y > 0.0f) {
                            i2 = yv1Var.J2;
                            i3 = h;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        yv1Var.E0.C0(0, (int) f, null);
                        yv1Var.I2 = od2Var;
                        return;
                    }
                }
                yv1Var.Fc(od2Var, i, i2, i3);
            }
        }
    }

    @Override // hd2
    public final boolean g2(int i) {
        boolean z;
        jr5 jr5Var;
        jr5 jr5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        yv1 yv1Var = this.a;
        z = ((e) yv1Var).inPreviewMode;
        if (!z || !yv1Var.sa) {
            return !c();
        }
        jr5Var = ((e) yv1Var).parentLayout;
        if (jr5Var != null) {
            jr5Var2 = ((e) yv1Var).parentLayout;
            ((ActionBarLayout) jr5Var2).p();
        }
        return true;
    }

    public final void h(od2 od2Var, qzc qzcVar) {
        if (qzcVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", qzcVar.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, od2Var.getMessageObject(), null)) {
                eVar.presentFragment(new yv1(bundle));
            }
        }
    }

    @Override // hd2
    public final void h0(od2 od2Var) {
        xa7 messageObject = od2Var.getMessageObject();
        hfc hfcVar = messageObject.k.fwd_from;
        if (hfcVar == null || TextUtils.isEmpty(hfcVar.psa_type)) {
            return;
        }
        String N0 = ki6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = ki6.M0(2131746158, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        xa7.d(spannableStringBuilder, false);
        ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
        yv1 yv1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((oa7) arrayList.get(i)).l & 1) != 0) {
                    xa7 xa7Var = (xa7) currentMessagesGroup.d.get(i);
                    if (xa7Var != messageObject) {
                        int childCount = yv1Var.E0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = yv1Var.E0.getChildAt(i2);
                            if (childAt instanceof od2) {
                                od2 od2Var2 = (od2) childAt;
                                if (xa7Var.U(od2Var2.getMessageObject())) {
                                    od2Var = od2Var2;
                                }
                            }
                        }
                        messageObject = xa7Var;
                    }
                } else {
                    i++;
                }
            }
        }
        yv1Var.Ac(messageObject, spannableStringBuilder, 1);
        od2Var.a4(1, false, true);
    }

    @Override // hd2
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        m6a m6aVar;
        ym5 ym5Var;
        w02 w02Var;
        boolean z;
        long j2;
        w02 w02Var2;
        if (xa7Var.f5() || xa7Var.s4()) {
            n6a n6aVar = this.a.Ia;
            if (n6aVar == null || n6aVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!xa7Var.b4()) {
                            u41.b0(this.a).w(R.drawable.tooltip_sound, ki6.M0(2131742959, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ia = new n6a(this.a.getParentActivity());
                n6a n6aVar2 = this.a.Ia;
                qn1 Pb = !xa7Var.b4() ? this.a.Pb(xa7Var, true) : null;
                ng2 Ob = !xa7Var.b4() ? this.a.Ob(xa7Var) : null;
                Activity activity = n6aVar2.a;
                l6a l6aVar = n6aVar2.c;
                n6aVar2.c0 = Pb;
                n6aVar2.d0 = Ob;
                m6a m6aVar2 = n6aVar2.R;
                if (m6aVar2 != null) {
                    l6aVar.removeView(m6aVar2);
                    n6aVar2.R = null;
                }
                n6aVar2.S = od2Var;
                xa7 messageObject = od2Var.getMessageObject();
                n6aVar2.Q = messageObject;
                n6aVar2.W = messageObject != null && messageObject.t4();
                od2 od2Var2 = n6aVar2.S;
                n6aVar2.P = od2Var2 != null ? od2Var2.getResourcesProvider() : null;
                if (n6aVar2.S != null) {
                    n6aVar2.Y = 0.0f;
                    n6aVar2.Z = od2Var.h;
                    if (od2Var.getParent() instanceof View) {
                        View view = (View) od2Var.getParent();
                        n6aVar2.Y = view.getY() + n6aVar2.Y;
                        n6aVar2.Z = view.getY() + n6aVar2.Z;
                    }
                    int width = n6aVar2.S.getWidth();
                    int height = n6aVar2.S.getHeight();
                    if (n6aVar2.W) {
                        height = Math.min(nm.M(360.0f), Math.min(width, nm.q.y));
                    }
                    n6aVar2.O = height - n6aVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / nm.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = l6aVar;
                    m6a m6aVar3 = new m6a(n6aVar2, n6aVar2.getContext(), b6f.w0, n6aVar2.S.getResourcesProvider(), width, i2);
                    n6aVar2.R = m6aVar3;
                    n6aVar2.S.v0(m6aVar3);
                    n6aVar2.R.u0(n6aVar2.S);
                    n6aVar2.R.setDelegate(new kl2((byte) 27));
                    m6a m6aVar4 = n6aVar2.R;
                    xa7 xa7Var2 = n6aVar2.Q;
                    ra7 currentMessagesGroup = n6aVar2.S.getCurrentMessagesGroup();
                    od2 od2Var3 = n6aVar2.S;
                    m6aVar4.N3(xa7Var2, currentMessagesGroup, od2Var3.I, od2Var3.H, false, false);
                    if (!n6aVar2.W) {
                        r60 r60Var = new r60();
                        n6aVar2.a0 = r60Var;
                        m6a m6aVar5 = n6aVar2.R;
                        r60Var.i = m6aVar5;
                        m6aVar5.gd = r60Var;
                        if (m6aVar5.getSeekBarWaveform() != null) {
                            d7a seekBarWaveform = n6aVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = n6aVar2.s;
                            od2 od2Var4 = seekBarWaveform.n;
                            if (od2Var4 != null) {
                                od2Var4.invalidate();
                            }
                        }
                    }
                    n6aVar2.L = false;
                    viewGroup.addView(n6aVar2.R, new FrameLayout.LayoutParams(n6aVar2.S.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = l6aVar;
                    i = 360;
                }
                TextureView textureView = n6aVar2.T;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    n6aVar2.T = null;
                }
                if (n6aVar2.W) {
                    n6aVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    n6aVar2.T = textureView2;
                    viewGroup.addView(textureView2, 0, nqh.c(i, i));
                }
                ccf ccfVar = MediaController.x().m0;
                if (ccfVar != null) {
                    ccfVar.f0();
                }
                ccf ccfVar2 = n6aVar2.x;
                if (ccfVar2 != null) {
                    ccfVar2.f0();
                    n6aVar2.x.l0();
                    n6aVar2.x = null;
                }
                od2 od2Var5 = n6aVar2.S;
                if (od2Var5 != null && od2Var5.getMessageObject() != null) {
                    og4.I(n6aVar2.S.getMessageObject().K1);
                    File L = og4.L(n6aVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        og4.I(n6aVar2.S.getMessageObject().K1);
                        L = og4.P(n6aVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && n6aVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(n6aVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        n6aVar2.x = new ccf();
                        vv9 h = n6aVar2.W ? vv9.h(n6aVar2.S.getMessageObject(), L) : null;
                        n6aVar2.X = h;
                        if (h != null) {
                            n6aVar2.x.A0(Collections.singletonList(h));
                        }
                        ccf ccfVar3 = n6aVar2.x;
                        ccfVar3.N = new p77((Object) n6aVar2, (byte) 23);
                        if (n6aVar2.a0 != null) {
                            ccfVar3.O = new f98((Object) n6aVar2, (byte) 21);
                        }
                        if (n6aVar2.W) {
                            ccfVar3.z0(n6aVar2.T);
                        }
                        n6aVar2.x.i0(Uri.fromFile(L), "other");
                        n6aVar2.x.g0();
                        rw3 rw3Var = n6aVar2.I;
                        if (rw3Var != null) {
                            rw3Var.s = n6aVar2.x;
                            rw3Var.a();
                        }
                    }
                    yv1 yv1Var = this.a;
                    yv1Var.showDialog(yv1Var.Ia);
                    return false;
                }
                ym5 ym5Var2 = n6aVar2.y;
                if (ym5Var2 != null) {
                    viewGroup.removeView(ym5Var2);
                    n6aVar2.y = null;
                }
                xa7 xa7Var3 = n6aVar2.Q;
                boolean z2 = xa7Var3 != null && xa7Var3.b4();
                xa7 xa7Var4 = n6aVar2.Q;
                if (xa7Var4 != null && xa7.E0(xa7Var4.k) != b6f.h(n6aVar2.Q.K1).e()) {
                    ym5 ym5Var3 = new ym5(activity, 3);
                    n6aVar2.y = ym5Var3;
                    ym5Var3.r(true);
                    if (z2) {
                        long E0 = xa7.E0(n6aVar2.Q.k);
                        xa7 xa7Var5 = n6aVar2.Q;
                        String str = "";
                        if (E0 > j) {
                            qzc b2 = gj7.w1(xa7Var5.K1).b2(Long.valueOf(E0));
                            if (b2 != null) {
                                str = n6f.k(b2, true);
                            }
                        } else {
                            tub O0 = gj7.w1(xa7Var5.K1).O0(Long.valueOf(-E0));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        n6aVar2.y.v(nm.X2(ki6.a0(null, null, n6aVar2.W ? 2131743039 : 2131742960, str)));
                    } else {
                        n6aVar2.y.v(nm.X2(ki6.M0(n6aVar2.W ? 2131743040 : 2131742961, null)));
                    }
                    n6aVar2.y.s(12.0f);
                    n6aVar2.y.setPadding(nm.M((z2 || n6aVar2.S.I) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = n6aVar2.W;
                    ym5 ym5Var4 = n6aVar2.y;
                    if (z3) {
                        ym5Var4.q(0.5f, 0.0f);
                        ym5Var = n6aVar2.y;
                        ym5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        ym5Var4.q(0.0f, nm.M(34.0f));
                        ym5Var = n6aVar2.y;
                        ym5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    ym5Var.x(14.0f);
                    ym5 ym5Var5 = n6aVar2.y;
                    ym5Var5.h = ym5.a(ym5Var5.getText(), n6aVar2.y.getTextPaint());
                    boolean z4 = n6aVar2.W;
                    ym5 ym5Var6 = n6aVar2.y;
                    od2 od2Var6 = n6aVar2.S;
                    if (z4) {
                        viewGroup.addView(ym5Var6, nqh.d((int) ((od2Var6.getWidth() / nm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((n6aVar2.S.getHeight() + n6aVar2.O) / nm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(ym5Var6, nqh.d((int) ((od2Var6.getWidth() / nm.p) * 0.6f), 150.0f, 17, ((((n6aVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + n6aVar2.S.getBoundsLeft()) / nm.p) + 1.0f, ((-75.0f) - ((n6aVar2.S.getHeight() / nm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    n6aVar2.y.y();
                }
                TextView textView = n6aVar2.H;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    n6aVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                n6aVar2.H = textView2;
                textView2.setTextColor(-1);
                n6aVar2.H.setTypeface(nm.o());
                boolean o = aje.I.o();
                TextView textView3 = n6aVar2.H;
                if (o) {
                    textView3.setBackground(aje.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(aje.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                n6aVar2.H.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(6.0f));
                cxh.a(n6aVar2.H);
                n6aVar2.H.setText(ki6.M0(z2 ? 2131742965 : 2131742962, null));
                n6aVar2.H.setOnClickListener(new i6a(n6aVar2, (byte) 1));
                viewGroup.addView(n6aVar2.H, nqh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (m6aVar = n6aVar2.R) != null && m6aVar.getMessageObject() != null && n6aVar2.R.getMessageObject().k != null) {
                    n6aVar2.R.getMessageObject().k.media_unread = false;
                    n6aVar2.R.invalidate();
                }
                yv1 yv1Var2 = this.a;
                yv1Var2.showDialog(yv1Var2.Ia);
                return false;
            }
        } else {
            if (xa7.e5(xa7Var.k) || xa7Var.t4()) {
                if (od2Var.R2()) {
                    float voiceHeaderTop = od2Var.getVoiceHeaderTop() + od2Var.getY();
                    yv1 yv1Var3 = this.a;
                    if (voiceHeaderTop >= yv1Var3.Y9) {
                        yv1Var3.ga = xa7Var.j1();
                        this.a.ha = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(xa7Var);
                if (!Q) {
                    this.a.ga = 0;
                }
                MediaController.x().q0(Q ? this.a.p6(xa7Var, false) : null, false);
                if (Q && (w02Var = this.a.g4) != null) {
                    w02Var.a(xa7Var, "open_media", ue4.f(xa7Var), null, true);
                }
                return Q;
            }
            if (xa7Var.V3()) {
                MediaController x = MediaController.x();
                ArrayList G = this.a.H0.G();
                yv1 yv1Var4 = this.a;
                long j3 = yv1Var4.i7;
                boolean z5 = !yv1Var4.H0.R;
                if (yv1Var4.B4) {
                    long b = yv1Var4.b();
                    z = z5;
                    j2 = b;
                } else {
                    z = z5;
                    j2 = 0;
                }
                boolean m0 = x.m0(G, xa7Var, j3, z, null, j2);
                if (m0 && (w02Var2 = this.a.g4) != null) {
                    w02Var2.a(xa7Var, "open_media", ue4.f(xa7Var), null, true);
                }
                return m0;
            }
        }
        return false;
    }

    public final void i(tub tubVar) {
        if (tubVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", tubVar.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // hd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i0(od2 od2Var, boolean z) {
        xa7 messageObject;
        ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (xa7) arrayList.get(0);
                if (messageObject != null) {
                    yv1 yv1Var = this.a;
                    boolean z2 = !yv1Var.zd && messageObject.j1() == yv1Var.yd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - yv1Var.Ad > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = od2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // hd2
    public final void i2() {
        yv1 yv1Var = this.a;
        if (!yv1Var.getUserConfig().p()) {
            u41.b0(yv1Var).Q(R.raw.star_premium_2, 36, nm.S2(ki6.H(',', "UnlockSimilarChannelsPremium", yv1Var.getMessagesController().r4.h2.f()), -1, 0, new uu1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", yv1Var.q6);
        bundle.putInt("start_from", 10);
        yv1Var.presentFragment(new zs6(bundle, yv1Var.t1.getSharedMediaPreloader()));
    }

    @Override // hd2
    public final boolean j() {
        return false;
    }

    @Override // hd2
    public final void j1(od2 od2Var, float f, float f2) {
        w99 w99Var;
        x99 x99Var = this.a.Ga;
        if (x99Var == null || (w99Var = (w99) x99Var.a.get(x99.b(od2Var))) == null) {
            return;
        }
        t99[] t99VarArr = w99Var.x;
        RectF rectF = w99Var.r;
        if (w99Var.Q) {
            float f3 = (f - rectF.left) + w99Var.Y;
            float f4 = (f2 - rectF.top) + w99Var.Z;
            int b = (((float) (-nm.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : trh.b((int) Math.floor((f3 - (nm.M(9.0f) - (nm.M(11.0f) / 2.0f))) / nm.M(53.0f)), 0, t99VarArr.length - 1);
            if (w99Var.V != b) {
                w99Var.a.performHapticFeedback(3, 1);
                w99Var.V = b;
                int i = 0;
                while (i < t99VarArr.length) {
                    t99 t99Var = t99VarArr[i];
                    boolean z = b == i;
                    if (t99Var.p != z) {
                        ValueAnimator valueAnimator = t99Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        t99Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(t99Var.o, z ? 1.0f : 0.0f);
                        t99Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        t99Var.n.addUpdateListener(t99Var);
                        t99Var.n.setInterpolator(v99.a);
                        t99Var.n.start();
                    }
                    t99 t99Var2 = t99VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (t99Var2.m != z2) {
                        ValueAnimator valueAnimator2 = t99Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        t99Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(t99Var2.l, z2 ? 1.0f : 0.0f);
                        t99Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        t99Var2.k.addUpdateListener(t99Var2);
                        t99Var2.k.setInterpolator(v99.a);
                        t99Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    public final void k(qzc qzcVar, boolean z) {
        int i;
        int i2;
        int i3;
        if (qzcVar != null) {
            long j = qzcVar.id;
            if (j != 489000) {
                TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
                int i4 = 0;
                if (userProfilePhoto == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                    z = false;
                }
                yv1 yv1Var = this.a;
                qzc qzcVar2 = yv1Var.f;
                if (qzcVar2 != null && qzcVar2.id == j && yv1Var.k4 == 0 && yv1Var.t1 != null) {
                    i3 = ((e) yv1Var).currentAccount;
                    if (kt0.n0(i3, qzcVar.id) != null) {
                        yv1Var.t1.e(false, false);
                        return;
                    }
                } else if (qzcVar.bot) {
                    i = ((e) yv1Var).currentAccount;
                    kt0 n0 = kt0.n0(i, qzcVar.id);
                    if (n0 != null) {
                        yv1Var.presentFragment(n0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", qzcVar.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                qzc qzcVar3 = yv1Var.f;
                if (qzcVar3 != null && qzcVar3.id == qzcVar.id) {
                    i4 = 1;
                }
                profileActivity.V3(i4);
                Activity parentActivity = yv1Var.getParentActivity();
                i2 = ((e) yv1Var).classGuid;
                nm.l3(parentActivity, i2);
                yv1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // hd2
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        yv1 yv1Var = this.a;
        if (yv1Var.l8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) njd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (yv1Var.getParentActivity() != null) {
            if (yv1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || njd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        yv1Var.za(null, tL_inlineButtonTypeUrl.url, true, od2Var, od2Var.getMessageObject());
                        try {
                            od2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                dz0 dz0Var = new dz0(1, (wie) yv1Var.Na, (Context) yv1Var.getParentActivity(), false);
                dz0Var.D();
                dz0Var.R = str;
                dz0Var.S = false;
                dz0Var.T = true;
                CharSequence[] charSequenceArr = {ki6.M0(2131751690, null)};
                zi ziVar = new zi((Object) yv1Var, (Object) str, (byte) 3);
                dz0Var.O = charSequenceArr;
                dz0Var.N = ziVar;
                yv1Var.showDialog(dz0Var);
            }
        }
    }

    @Override // hd2
    public final void k1(od2 od2Var) {
        jp8 jp8Var = this.a.Wd;
        if (jp8Var == null || jp8Var.n != od2Var) {
            return;
        }
        jp8Var.x.getClass();
    }

    @Override // hd2
    public final dhe k2() {
        return this.a.D9;
    }

    @Override // hd2
    public final void l2(od2 od2Var) {
        this.a.Wa(od2Var);
    }

    @Override // hd2
    public final void m0(od2 od2Var, int i, int i2) {
        xa7 messageObject;
        g0c V0;
        String str;
        yv1 yv1Var = this.a;
        ym5 ym5Var = yv1Var.T1;
        if (ym5Var != null) {
            ym5Var.f(true);
        }
        if (yv1Var.getParentActivity() == null || (messageObject = od2Var.getMessageObject()) == null || (V0 = messageObject.V0()) == null || V0.country == null) {
            return;
        }
        try {
            str = new Locale("", V0.country).getDisplayCountry(ki6.D0().y);
        } catch (Exception e) {
            tg4.g(e, true);
            str = V0.country;
        }
        ym5 ym5Var2 = new ym5(yv1Var.getParentActivity(), 3);
        ym5Var2.r(true);
        ym5Var2.O = Layout.Alignment.ALIGN_NORMAL;
        ym5Var2.d = -1L;
        ym5Var2.a0 = true;
        ym5Var2.e = true;
        ym5Var2.s(12.0f);
        yv1Var.T1 = ym5Var2;
        ym5Var2.u0 = new nj1(this, ym5Var2, (byte) 23);
        ym5Var2.v(nm.X2(ki6.a0(null, null, 2131750771, str)));
        yv1Var.T1.l(yv1Var.P, null);
        yv1Var.q1.addView(yv1Var.T1, nqh.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        yv1Var.q1.post(new ir1((Object) this, (Object) od2Var, i2, i, (byte) 2));
    }

    @Override // hd2
    public final boolean m1(od2 od2Var, final nsc nscVar, final boolean z) {
        int i;
        int i2;
        boolean y3 = xa7.y3(od2Var.getMessageObject().k);
        yv1 yv1Var = this.a;
        if (y3) {
            TLRPC.Message message = od2Var.getMessageObject().k;
            long n = fj3.n(message != null ? message.from_id : null);
            u41 b0 = u41.b0(yv1Var);
            i2 = ((e) yv1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, nm.X2(ki6.a0(null, null, 2131743534, fj3.k(i2, n)))).k(true);
            return false;
        }
        if (!od2Var.getMessageObject().q()) {
            TLRPC.Message message2 = od2Var.getMessageObject().k;
            long n2 = fj3.n(message2 != null ? message2.from_id : null);
            u41 b02 = u41.b0(yv1Var);
            i = ((e) yv1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, nm.X2(ki6.a0(null, null, 2131743535, fj3.k(i, n2)))).k(true);
            return false;
        }
        if (!yv1Var.getUserConfig().p()) {
            u41.b0(yv1Var).Q(R.raw.star_premium_2, 36, nm.S2(ki6.M0(2131743511, null), -1, 2, new uu1(this, (byte) 5), null)).k(true);
            return false;
        }
        final long M = pe2.M(yv1Var.e, yv1Var.y8, true);
        final vfa sendMessagesHelper = yv1Var.getSendMessagesHelper();
        final xa7 messageObject = od2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(xa7.E0(messageObject.k)), Integer.valueOf(messageObject.j1()), Integer.valueOf(nscVar.id));
        sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
        z3e z3eVar = new z3e();
        z3eVar.completed = new ArrayList<>();
        z3eVar.incompleted = new ArrayList<>();
        z3eVar.msg_id = messageObject.j1();
        z3eVar.peer = sendMessagesHelper.getMessagesController().n1(xa7.E0(messageObject.k));
        if (z) {
            z3eVar.completed.add(Integer.valueOf(nscVar.id));
        } else {
            z3eVar.incompleted.add(Integer.valueOf(nscVar.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(z3eVar, new RequestDelegate() { // from class: ida
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                vfa vfaVar = vfa.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final xl7 messagesStorage = vfaVar.getMessagesStorage();
                    xa7 xa7Var = messageObject;
                    final long E0 = xa7.E0(xa7Var.k);
                    final int j1 = xa7Var.j1();
                    final int i3 = nscVar.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    is3 is3Var = messagesStorage.a;
                    final long j = M;
                    is3Var.b(new Runnable() { // from class: al7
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
                            xl7 xl7Var = xl7.this;
                            long j2 = E0;
                            int i4 = j1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = xl7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            xa7.o6(xl7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = xl7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                xa7.F5(TLdeserialize);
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
                                                    tg4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (xl7Var.v0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (xl7Var.v0(5, j2)) {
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
                                if (xl7Var.v0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = xl7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            tg4.g(e, true);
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
                                            xa7.o6(xl7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = xl7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        tg4.g(e, true);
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
                    vfaVar.getMessagesController().f4((ezc) tLObject, false);
                }
                nm.h3(new fa4(vfaVar, hash, z2, (byte) 4));
            }
        });
        return true;
    }

    @Override // hd2
    public final void n() {
        org.telegram.messenger.a.t();
        boolean z = y21.a;
        org.telegram.messenger.a.q();
        e21.u(this.a.getParentActivity(), y21.g);
    }

    @Override // hd2
    public final boolean n1() {
        yv1 yv1Var = this.a;
        return yv1Var.q1.getMeasuredWidth() > yv1Var.q1.getMeasuredHeight();
    }

    @Override // hd2
    public final boolean o1(xa7 xa7Var) {
        ku1 ku1Var;
        yv1 yv1Var = this.a;
        if (yv1Var.Pb != 0 && xa7Var.j1() == yv1Var.Pb && xa7.E0(xa7Var.k) == yv1Var.q6 && yv1Var.k4 == 0) {
            return true;
        }
        return (xa7.E0(xa7Var.k) == 1271266957 || ((ku1Var = yv1Var.H0) != null && ku1Var.R)) && yv1Var.k4 != 7;
    }

    @Override // hd2
    public final void p(od2 od2Var) {
        yv1 yv1Var = this.a;
        yv1Var.getNotificationCenter().k(yv7.t3, Long.valueOf(yv1Var.q6), od2Var);
    }

    @Override // hd2
    public final boolean p1(od2 od2Var, int i) {
        yv1 yv1Var = this.a;
        return yv1Var.Gc != 0 && od2Var.getMessageObject() != null && yv1Var.Gc == od2Var.getMessageObject().j1() && yv1Var.Hc == i;
    }

    @Override // hd2
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Document document;
        int i3;
        rjc rjcVar;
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
        wie wieVar;
        wie wieVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        xa7 messageObject = od2Var.getMessageObject();
        TLRPC.MessageMedia r1 = xa7.r1(messageObject);
        if (messageMedia == null || messageObject == null || !(r1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
        j2d j2dVar = messageMedia.webpage;
        if (j2dVar != null) {
            z1(od2Var, j2dVar, j2dVar.url, messageMedia.safe);
            return;
        }
        t0c t0cVar = messageMedia.geo;
        yv1 yv1Var = this.a;
        if (t0cVar != null) {
            if (nm.L1(yv1Var)) {
                hv1 hv1Var = new hv1(3);
                wieVar2 = ((e) yv1Var).resourceProvider;
                hv1Var.setResourceProvider(wieVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = yv1Var.getMessagesController().C1(yv1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                hv1Var.Y0 = false;
                hv1Var.O0(new xa7(b6f.w0, tL_message, false, false));
                yv1Var.presentFragment(hv1Var);
                return;
            }
            return;
        }
        if (xa7.Y2(messageMedia.document)) {
            my2.e().m(yv1Var.getParentActivity());
            my2.e().l(new iv1(this, tL_messageMediaPoll, pollAnswer, od2Var));
            my2 e = my2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = xa7.S2(document4) ? 2 : 0;
            xa7 messageObject2 = od2Var.getMessageObject();
            wieVar = ((e) yv1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, wieVar, yv7.d3);
            return;
        }
        if (xa7.W3(messageMedia.document)) {
            xa7 xa7Var = MediaController.x().y0;
            if (MediaController.x().H(messageObject) && xa7Var != null) {
                if (xa7Var.m0 == (i == -3)) {
                    if (MediaController.x().G()) {
                        MediaController.x().Q(xa7Var);
                        return;
                    } else {
                        MediaController.x().P(xa7Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message V5 = yv1.V5(message);
            V5.media = messageMedia;
            V5.attachPath = up8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) yv1Var).currentAccount;
            xa7 xa7Var2 = new xa7(i8, V5, false, true);
            xa7Var2.m0 = i == -3;
            arrayList.add(xa7Var2);
            if (MediaController.x().H(messageObject)) {
                MediaController.x().l(false, true, false, false);
            }
            MediaController.x().m0(arrayList, xa7Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !xa7.X4(document5)) {
            i6 = ((e) yv1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            sh4 sh4Var = new sh4(i6, messageObject, document6, up8.c(i, messageObject.k));
            if (sh4Var.g) {
                og4.I(i6).g(document6);
                sh4Var.a();
                od2Var.Y();
                return;
            }
            if (!sh4Var.f) {
                og4.I(i6).a0(document6, messageObject, 2, 0);
                sh4Var.a();
                od2Var.Y();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message V52 = yv1.V5(message2);
            V52.media = messageMedia;
            V52.attachPath = up8.c(i, message2);
            i7 = ((e) yv1Var).currentAccount;
            jv1 jv1Var = new jv1(i7, V52, false, true);
            if (!xa7.y(messageMedia.document)) {
                try {
                    nm.v2(jv1Var, yv1Var.getParentActivity(), yv1Var.Na, false);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    yv1Var.L4(jv1Var);
                    return;
                }
            }
            PhotoViewer.s0().U1(null, yv1Var, yv1Var.Na);
            PhotoViewer s0 = PhotoViewer.s0();
            if (jv1Var.D != 0) {
                j = yv1Var.q6;
                j2 = yv1Var.i7;
                j3 = yv1Var.b();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            s0.m1(jv1Var, yv1Var, j, j2, j3, yv1Var.pb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || xa7.X4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message V53 = yv1.V5(message3);
            V53.media = messageMedia3;
            V53.attachPath = up8.c(-2, message3);
            i5 = ((e) yv1Var).currentAccount;
            arrayList3.add(new cv1(i5, V53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (rjcVar = tL_messageMediaPoll.results) != null && (messageMedia2 = rjcVar.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || xa7.X4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message V54 = yv1.V5(message3);
            V54.media = messageMedia2;
            V54.attachPath = up8.c(-3, message3);
            rjc rjcVar2 = tL_messageMediaPoll.results;
            V54.message = rjcVar2.solution;
            V54.entities = rjcVar2.solution_entities;
            i4 = ((e) yv1Var).currentAccount;
            arrayList3.add(new dv1(i4, V54, false, true));
            arrayList2.add(-3);
        }
        goe.b(tL_messageMediaPoll.poll, yv1Var.getUserConfig().e());
        ojc ojcVar = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = ojcVar.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = ojcVar.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || xa7.X4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message V55 = yv1.V5(message3);
                V55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                V55.message = tL_textWithEntities2.text;
                V55.entities = tL_textWithEntities2.entities;
                V55.attachPath = up8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) yv1Var).currentAccount;
                arrayList3.add(new ev1(i3, V55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.s0().U1(null, yv1Var, yv1Var.Na);
        PhotoViewer.s0().o1(arrayList3, i10, yv1Var.a(), 0L, 0L, yv1Var.qb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x0669, code lost:
    
        if (r0.exists() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x072f, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0775 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    @Override // hd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(od2 od2Var, float f, float f2, boolean z) {
        w02 w02Var;
        int i;
        xa7 xa7Var;
        boolean z2;
        xa7 xa7Var2;
        long j;
        long j2;
        long j3;
        File file;
        boolean z3;
        tub tubVar;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        j2d j2dVar;
        int i2;
        xa7 messageObject = od2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        byte b = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = fj3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.j1();
            storyItem.messageType = 2;
            teb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, leb.a(this.a.E0));
            return;
        }
        if (xa7.Y4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (au3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.z4()) {
            this.a.f6(od2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.A4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (j2dVar = messageMedia.webpage) != null && !TextUtils.isEmpty(j2dVar.url)) {
            String str = messageObject.k.media.webpage.url;
            nm.L0(str, false);
            if (this.a.Ea(str, od2Var, null, messageObject.j1(), 2)) {
                return;
            }
            d21 d21Var = this.a.Kc;
            if (d21Var != null) {
                d21Var.a(true);
            }
            this.a.Kc = od2Var.getMessageObject() != null ? new fv1(this, od2Var, b2) : null;
            e21.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.Kc, null, false, true, false, false);
            return;
        }
        byte b3 = 5;
        if (messageObject.g3()) {
            xu1 xu1Var = new xu1(this, messageObject, b2);
            TLRPC.MessageMedia s1 = xa7.s1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(s1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(s1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                xu1Var.run();
                return;
            }
            gj7 messagesController = this.a.getMessagesController();
            sh7 sh7Var = new sh7(this, messageObject, xu1Var, (byte) 13);
            jbd jbdVar = messagesController.u5;
            if (jbdVar != null) {
                sh7Var.a(Boolean.valueOf(jbdVar instanceof kbd));
                return;
            }
            ArrayList arrayList = messagesController.t5;
            if (arrayList != null) {
                arrayList.add(sh7Var);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.t5 = arrayList2;
            arrayList2.add(sh7Var);
            messagesController.getConnectionsManager().sendRequestTyped(new wxd(b), new lc(b2), new le7(messagesController, b3));
            return;
        }
        if ((messageObject.R2() && (!messageObject.Q2() || (this.a.gb.e.containsKey(rz3.p(xa7.V(messageObject.I0()))) && this.a.f != null))) || messageObject.i4()) {
            this.a.tb(od2Var);
            yv1 yv1Var = this.a;
            yv1Var.gb.k(od2Var, yv1Var, true);
            this.a.E0.P0(false);
            return;
        }
        if (messageObject.B5()) {
            qn1 Pb = this.a.Pb(messageObject, false);
            ng2 Ob = this.a.Ob(messageObject);
            od2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i4 = b6f.w0;
            d.a = i4;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i4;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.i1 = new h3a(parentActivity, null);
                sx5 sx5Var = new sx5((byte) 22, parentActivity, d);
                d.d = sx5Var;
                sx5Var.setBackgroundDrawable(d.n0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new u6a(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, nqh.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new ux0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.N0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                y30 y30Var = new y30((byte) 7, parentActivity, d);
                d.J = y30Var;
                y30Var.setTitleColor(-1);
                d.J.setSubtitleColor(-1);
                d.J.setBackgroundColor(2130706432);
                d.J.setOccupyStatusBar(true);
                d.J.L(1090519039, false);
                d.J.M(-1, false);
                d.J.setBackButtonImage(R.drawable.ic_ab_back);
                d.J.setTitleRightMargin(nm.M(70.0f));
                d.e.addView(d.J, nqh.c(-2.0f, -1));
                d.J.setActionBarMenuOnItemClick(new uv8(d, (byte) 15));
                ym5 ym5Var = new ym5(parentActivity, 1);
                d.r = ym5Var;
                ym5Var.p(1.0f, -26.0f);
                d.r.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                d.e.addView(d.r, nqh.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                f6a f6aVar = new f6a(d, parentActivity);
                d.n = f6aVar;
                d.e.addView(f6aVar, nqh.d(yv7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                ph8 ph8Var = new ph8((Object) d, (byte) 14);
                d.W = new g6a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.V = view2;
                view2.setBackgroundColor(2130706432);
                d.W.addView(d.V, nqh.e(-1, -1, yv7.D1));
                hua huaVar = new hua(d.e.getContext());
                d.U = huaVar;
                huaVar.setTextColor(-1);
                d.U.setGravity(53);
                d.U.setTextSize(14);
                d.U.setImportantForAccessibility(2);
                d.W.addView(d.U, nqh.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                cu8 cu8Var = new cu8((byte) 5, parentActivity, d);
                d.T = cu8Var;
                lcf lcfVar = new lcf(cu8Var);
                d.S = lcfVar;
                lcfVar.z = nm.M(2.0f);
                lcf lcfVar2 = d.S;
                lcfVar2.k = 872415231;
                lcfVar2.l = 872415231;
                lcfVar2.m = -1;
                lcfVar2.n = -1;
                lcfVar2.A = 1509949439;
                lcfVar2.j = ph8Var;
                d.W.addView(d.T);
                d.e.addView(d.W, nqh.e(-1, 48, 80));
                tj8 tj8Var = new tj8(null, new x73(), (byte) 1);
                d.a0 = tj8Var;
                tj8Var.j0 = true;
                tj8Var.h0 = false;
                gl8 gl8Var = new gl8(d.e.getContext());
                d.b0 = gl8Var;
                gl8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: b6a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new fl8(parentActivity, secretMediaViewer.c0, secretMediaViewer.a0, new lr0(secretMediaViewer, (byte) 3), new a6a());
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
                imageView.setBackground(aje.I(nm.M(64.0f), 1711276032));
                xn8 xn8Var = new xn8(28);
                d.Y = xn8Var;
                xn8Var.setCallback(d.X);
                d.X.setImageDrawable(d.Y);
                d.X.setScaleType(ImageView.ScaleType.CENTER);
                d.X.setScaleX(0.6f);
                d.X.setScaleY(0.6f);
                d.X.setAlpha(0.0f);
                d.X.setPivotX(nm.M(32.0f));
                d.X.setPivotY(nm.M(32.0f));
                d.e.addView(d.X, nqh.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                nm.j2();
                imageReceiver.n0(d.e);
                imageReceiver.Y0 = true;
                nhe m = d.a0.m(d.d.getContext());
                nm.F2(m);
                d.e.addView(m);
                d.a0.Q(d.e);
                d.a0.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.pb, Pb, Ob);
            return;
        }
        if (xa7.S2(messageObject.I0()) && xa7.n1(messageObject.I0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(xa7.n1(messageObject.I0()));
            yv1 yv1Var2 = this.a;
            e24 e24Var = new e24(yv1Var2, yv1Var2.getParentActivity(), this.a.Na, arrayList3);
            boolean g8 = this.a.g8();
            e24Var.j0 = g8;
            e24Var.h = g8;
            this.a.showDialog(e24Var);
            return;
        }
        if (xa7.o1(messageObject.k) != null) {
            tcb tcbVar = new tcb(this.a.getParentActivity(), this.a, xa7.o1(messageObject.k), null, (this.a.h1.getVisibility() == 0 || !((tubVar = this.a.e) == null || pe2.t(tubVar))) ? null : this.a.e0, this.a.Na);
            boolean g82 = this.a.g8();
            tcbVar.j0 = g82;
            tcbVar.h = g82;
            this.a.showDialog(tcbVar);
            return;
        }
        if (xa7.Y4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.n5()) || xa7.G3(messageObject.k))) {
            if (messageObject.D4()) {
                if (xa7.G3(messageObject.k) || xa7.e4(messageObject.k)) {
                    byte b4 = 1;
                    this.a.ja(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        d21 d21Var2 = this.a.Kc;
                        if (d21Var2 != null) {
                            d21Var2.a(true);
                        }
                        this.a.Kc = od2Var.getMessageObject() == null ? null : new fv1(this, od2Var, b4);
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        yv1 yv1Var3 = this.a;
                        e21.t(parentActivity2, parse, true, false, false, yv1Var3.Kc, null, false, yv1Var3.getMessagesController().r4.Q2.f, false, false);
                        return;
                    }
                    return;
                }
                if (xa7.Y4(messageObject.k)) {
                    this.a.ja(messageObject, true, false);
                }
            }
            if (messageObject.P0() > 0.0d && messageObject.p2() > 0 && !messageObject.r3) {
                messageObject.c0 = (float) (messageObject.p2() / messageObject.P0());
            }
            if (!this.a.Ha(od2Var, messageObject) || (w02Var = this.a.g4) == null) {
                return;
            }
            w02Var.a(messageObject, "open_media", ue4.f(messageObject), null, false);
            return;
        }
        int i5 = messageObject.D;
        if (i5 == 3) {
            this.a.Pb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    og4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = og4.P(message3, false, true);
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
                tg4.g(e, true);
                this.a.L4(messageObject);
                return;
            }
        }
        if (i5 == 4) {
            if (nm.L1(this.a)) {
                boolean P3 = messageObject.P3();
                yv1 yv1Var4 = this.a;
                if (!P3) {
                    qj6 qj6Var = new qj6(yv1Var4.h == null ? 3 : 0);
                    qj6Var.P0 = this.a;
                    qj6Var.O0(messageObject);
                    this.a.presentFragment(qj6Var);
                    return;
                }
                tub tubVar2 = yv1Var4.e;
                if (tubVar2 != null && !pe2.n(tubVar2) && !this.a.e.megagroup) {
                    b = 6;
                }
                qj6 qj6Var2 = new qj6(b);
                qj6Var2.P0 = this.a;
                qj6Var2.O0(messageObject);
                this.a.presentFragment(qj6Var2);
                return;
            }
            return;
        }
        if (i5 != 9 && i5 != 0) {
            return;
        }
        if (messageObject.M0().toLowerCase().endsWith("attheme")) {
            String str3 = messageObject.k.attachPath;
            if (str3 != null && str3.length() != 0) {
                file = new File(messageObject.k.attachPath);
            }
            file = null;
            if (file == null) {
                og4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                z3 = true;
                File P = og4.P(message4, false, true);
                if (P.exists()) {
                    file = P;
                }
            } else {
                z3 = true;
            }
            zie r = aje.r(file, messageObject.M0(), null, z3);
            yv1 yv1Var5 = this.a;
            if (r != null) {
                yv1Var5.presentFragment(new ple(r));
                return;
            }
            yv1Var5.S4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer s0 = PhotoViewer.s0();
            yv1 yv1Var6 = this.a;
            s0.U1(null, yv1Var6, yv1Var6.Na);
            PhotoViewer s02 = PhotoViewer.s0();
            yv1 yv1Var7 = this.a;
            if (messageObject.D != 0) {
                j = yv1Var7.q6;
                j2 = yv1Var7.i7;
                j3 = yv1Var7.b();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            xa7Var = messageObject;
            s02.m1(xa7Var, yv1Var7, j, j2, j3, this.a.pb);
            z2 = true;
        } else {
            xa7Var = messageObject;
            z2 = false;
        }
        Pattern pattern = wr6.a;
        String U0 = xa7Var.U0();
        if (!"md".equalsIgnoreCase(U0) && !"mkd".equalsIgnoreCase(U0) && !"mdwn".equalsIgnoreCase(U0) && !"mkdn".equalsIgnoreCase(U0) && !"mdown".equalsIgnoreCase(U0) && !"markdown".equalsIgnoreCase(U0)) {
            String y1 = xa7Var.y1();
            if (y1 != null) {
                String lowerCase = y1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!wr6.g(xa7Var)) {
                xa7Var2 = xa7Var;
                if (z2) {
                    try {
                        nm.v2(xa7Var2, this.a.getParentActivity(), this.a.Na, false);
                        return;
                    } catch (Exception e2) {
                        tg4.g(e2, true);
                        this.a.L4(xa7Var2);
                        return;
                    }
                }
                return;
            }
        }
        xa7Var2 = xa7Var;
        yv1 yv1Var8 = this.a;
        if (yv1Var8.getParentActivity() != null) {
            ze zeVar = new ze(3, yv1Var8.Na, yv1Var8.getParentActivity());
            zeVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            zeVar.setOnCancelListener(new lp1(zArr, (byte) 0));
            zeVar.r(150L);
            new Thread(new mp1(yv1Var8, xa7Var2, zeVar, zArr, (byte) 0)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // hd2
    public final void s1(od2 od2Var, boolean z) {
        e(od2Var, z, false, false);
    }

    @Override // hd2
    public final void t() {
        this.a.Tc();
    }

    @Override // hd2
    public final void t0() {
        od2 od2Var;
        xa7 messageObject;
        rn l;
        yv1 yv1Var = this.a;
        if (yv1Var.E3 || fna.u0 || yv1Var.E0 == null || yv1Var.getParentActivity() == null || yv1Var.fragmentView == null) {
            return;
        }
        ym5 ym5Var = yv1Var.M2;
        if (ym5Var == null) {
            int indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            ym5 D4 = yv1Var.D4(250.0f, 3, indexOfChild + 1, false);
            yv1Var.M2 = D4;
            D4.d = 10000L;
            D4.n(yv1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            yv1Var.M2.v(ki6.M0(2131753716, null));
        } else if (ym5Var.c0) {
            return;
        }
        int childCount = yv1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = yv1Var.E0.getChildAt(i);
            if ((childAt instanceof od2) && (messageObject = (od2Var = (od2) childAt).getMessageObject()) != null && xa7.Y4(messageObject.k) && (l = od2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !yv1Var.M2.c0) {
                ImageReceiver photoImage = od2Var.getPhotoImage();
                float F7 = yv1Var.F7(od2Var, photoImage.P0);
                float f = photoImage.R0;
                View view = (View) od2Var.getParent();
                float F72 = yv1Var.F7(od2Var, -od2Var.getTop());
                if (F7 <= nm.M(80.0f)) {
                    continue;
                } else if ((F7 + f) - F72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    yv1Var.pc = od2Var;
                    ym5 ym5Var2 = yv1Var.M2;
                    ym5Var2.u0 = new qo1(yv1Var, (byte) 11);
                    ym5Var2.z(yv1Var.E7(od2Var, od2Var.getNoSoundIconCenterX()), F7, true);
                    fna.E(true);
                    return;
                }
            }
        }
    }

    @Override // hd2
    public final void t1(ta7 ta7Var) {
        StaticLayout staticLayout = ta7Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = ta7Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new cm2(ta7Var.O, charSequence, false), 0, spannableString.length(), 33);
        nm.g(spannableString);
        u41.b0(this.a).i(ki6.M0(2131751945, null)).j();
    }

    @Override // hd2
    public final void u(od2 od2Var, efc efcVar) {
        lr1 lr1Var;
        int i;
        sk7 sk7Var;
        xa7 messageObject = od2Var.getMessageObject();
        byte b = 1;
        if (!(efcVar instanceof gfc)) {
            TLRPC.Message message = messageObject.k;
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                ArrayList arrayList = new ArrayList();
                int i2 = -1;
                for (int i3 = 0; i3 < tL_messageMediaPaidMedia.extended_media.size(); i3++) {
                    efc efcVar2 = tL_messageMediaPaidMedia.extended_media.get(i3);
                    if (efcVar2 instanceof ffc) {
                        ffc ffcVar = (ffc) efcVar2;
                        if (ffcVar == efcVar) {
                            i2 = arrayList.size();
                        }
                        TLRPC.TL_message V5 = yv1.V5(message);
                        if (!TextUtils.isEmpty(ffcVar.attachPath)) {
                            V5.attachPath = ffcVar.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            V5.attachPath = message.attachPath;
                        }
                        V5.media = ffcVar.media;
                        V5.noforwards = true;
                        arrayList.add(new xa7(messageObject.K1, V5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer s0 = PhotoViewer.s0();
                yv1 yv1Var = this.a;
                s0.U1(null, yv1Var, yv1Var.Na);
                PhotoViewer.s0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.qb);
                return;
            }
            return;
        }
        yv1 yv1Var2 = this.a;
        d21 d21Var = yv1Var2.Kc;
        if (d21Var != null) {
            d21Var.a(true);
            yv1Var2.Kc = null;
        }
        if (od2Var.getMessageObject() == null) {
            yv1Var2.Kc = null;
            lr1Var = null;
        } else {
            lr1Var = new lr1(yv1Var2, od2Var.getMessageObject().j1(), od2Var, b);
            yv1Var2.Kc = lr1Var;
        }
        i = ((e) this.a).currentAccount;
        o5b v = o5b.v(i, false);
        Objects.requireNonNull(lr1Var);
        ep1 ep1Var = new ep1(lr1Var, (byte) 11);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        wie F = o5b.F();
        if (messageObject == null || context == null) {
            sk7Var = null;
        } else {
            long E0 = xa7.E0(messageObject.k);
            int j1 = messageObject.j1();
            n4c n4cVar = new n4c();
            n4cVar.peer = gj7.w1(v.a).n1(E0);
            n4cVar.msg_id = j1;
            q5e q5eVar = new q5e();
            JSONObject u = ny0.u(F, false);
            if (u != null) {
                vxb vxbVar = new vxb();
                q5eVar.theme_params = vxbVar;
                vxbVar.data = u.toString();
            }
            q5eVar.invoice = n4cVar;
            sk7Var = new sk7(v, ConnectionsManager.getInstance(v.a).sendRequest(q5eVar, new rv0((Object) v, (Object) messageObject, (Object) n4cVar, (Object) ep1Var, (byte) 23)), (byte) 24);
        }
        if (sk7Var != null) {
            lr1Var.b = sk7Var;
            lr1Var.d();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x068e, code lost:
    
        if (r9.paid_reactions_available == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0694, code lost:
    
        if (r7.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x06cc, code lost:
    
        if (r5.f != null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x06d4, code lost:
    
        if (pe2.p0(r5.e) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x06da, code lost:
    
        if (r7.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09b3 A[LOOP:3: B:262:0x09b1->B:263:0x09b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a23  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a3d  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0ac9  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0952  */
    @Override // hd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        vq8 vq8Var;
        TLRPC.PollAnswer pollAnswer2;
        vq8 vq8Var2;
        yv1 yv1Var;
        sq8 sq8Var;
        xa7 xa7Var;
        kn0 kn0Var;
        boolean z;
        boolean z2;
        vq8 vq8Var3;
        g16 g16Var;
        rm1 rm1Var;
        yv1 yv1Var2;
        xa7 xa7Var2;
        ArrayList arrayList;
        ArrayList arrayList2;
        int size;
        int i;
        ViewGroup viewGroup;
        vq8 vq8Var4;
        boolean z3;
        qzc qzcVar;
        rzc rzcVar;
        vub vubVar;
        boolean z4;
        byte[] bArr;
        sq8 sq8Var2;
        pjc pjcVar;
        boolean z5;
        vq8 vq8Var5;
        ArrayList arrayList3;
        byte[] bArr2;
        TLRPC.PollAnswer pollAnswer3;
        String str;
        boolean z6;
        ArrayList<pjc> arrayList4;
        sq8 sq8Var3;
        yv1 yv1Var3 = this.a;
        if (yv1Var3.getParentActivity() != null && yv1Var3.getParentActivity() != null) {
            ym5 ym5Var = yv1Var3.Q1;
            if (ym5Var != null && ym5Var.c0) {
                ym5Var.f(true);
            }
            zt1 zt1Var = yv1Var3.U1;
            if (zt1Var != null && zt1Var.c0) {
                zt1Var.f(true);
            }
            xa7 primaryMessageObject = od2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia r1 = xa7.r1(primaryMessageObject);
            if (primaryMessageObject != null && (r1 instanceof TLRPC.TL_messageMediaPoll)) {
                yv1Var3.A5 = primaryMessageObject;
                yv1Var3.B5 = null;
                vq8 vq8Var6 = new vq8(yv1Var3.getParentActivity(), yv1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                vq8Var6.P = od2Var;
                vq8Var6.T = bArr3;
                xa7 messageObject = od2Var.getMessageObject();
                vq8Var6.L = messageObject;
                vq8Var6.M = messageObject != null && messageObject.b4();
                od2 od2Var2 = vq8Var6.P;
                byte b = 24;
                sq8 sq8Var4 = vq8Var6.d;
                if (od2Var2 != null) {
                    vq8Var6.Q = yv1Var3.Y9 - nm.M(4.0f);
                    vq8Var6.R = od2Var.h;
                    if (od2Var.getParent() instanceof View) {
                        View view = (View) od2Var.getParent();
                        vq8Var6.Q = view.getY() + vq8Var6.Q;
                        vq8Var6.R = view.getY() + vq8Var6.R;
                    }
                    int width = vq8Var6.P.getWidth();
                    int height = vq8Var6.P.getHeight();
                    vq8Var6.P.getHeight();
                    tq8 tq8Var = new tq8(vq8Var6, vq8Var6.getContext(), b6f.w0, vq8Var6.P.getResourcesProvider(), bArr3, width, height);
                    vq8Var = vq8Var6;
                    vq8Var.N = tq8Var;
                    vq8Var.P.t0(tq8Var);
                    vq8Var.N.u0(vq8Var.P);
                    vq8Var.N.setDelegate(new egi(b));
                    tq8 tq8Var2 = vq8Var.N;
                    xa7 xa7Var3 = vq8Var.L;
                    ra7 currentMessagesGroup = vq8Var.P.getCurrentMessagesGroup();
                    od2 od2Var3 = vq8Var.P;
                    tq8Var2.N3(xa7Var3, currentMessagesGroup, od2Var3.I, od2Var3.H, od2Var3.J, false);
                    tq8 tq8Var3 = vq8Var.N;
                    tq8Var3.k6 = bArr3;
                    sq8Var4.addView(tq8Var3, new FrameLayout.LayoutParams(vq8Var.P.getWidth(), height, 51));
                    uq8 uq8Var = new uq8(vq8Var.getContext(), b6f.w0, vq8Var.P.getResourcesProvider(), width, height, (byte) 0);
                    vq8Var.O = uq8Var;
                    vq8Var.P.v0(uq8Var);
                    vq8Var.P.t0(vq8Var.O);
                    vq8Var.O.u0(vq8Var.P);
                    vq8Var.O.setDelegate(new q7i(b));
                    uq8 uq8Var2 = vq8Var.O;
                    xa7 xa7Var4 = vq8Var.L;
                    ra7 currentMessagesGroup2 = vq8Var.P.getCurrentMessagesGroup();
                    od2 od2Var4 = vq8Var.P;
                    uq8Var2.N3(xa7Var4, currentMessagesGroup2, od2Var4.I, od2Var4.H, od2Var4.J, false);
                    sq8Var4.addView(vq8Var.O, new FrameLayout.LayoutParams(vq8Var.P.getWidth(), height, 51));
                } else {
                    vq8Var = vq8Var6;
                }
                ms1 ms1Var = vq8Var.f;
                ms1Var.bringToFront();
                sq8 sq8Var5 = vq8Var.e;
                sq8Var5.bringToFront();
                vq8Var.n.bringToFront();
                ms1Var.w(false);
                Activity activity = vq8Var.a;
                View view2 = new View(activity);
                wie wieVar = vq8Var.b;
                g16 J = g16.J(sq8Var4, wieVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) xa7.r1(vq8Var.L);
                vq8Var.Z = xa7.j5(tL_messageMediaPoll);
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
                kn0 kn0Var2 = vq8Var.K;
                if (pollAnswer2 != null) {
                    ojc ojcVar = tL_messageMediaPoll.poll;
                    boolean z7 = (ojcVar.closed || ojcVar.revoting_disabled) ? false : true;
                    boolean z8 = ojcVar.multiple_choice;
                    ArrayList arrayList5 = new ArrayList();
                    rjc rjcVar = tL_messageMediaPoll.results;
                    if (rjcVar == null || (arrayList4 = rjcVar.results) == null) {
                        z4 = z8;
                        bArr = bArr3;
                        sq8Var2 = sq8Var4;
                        pjcVar = null;
                        z5 = false;
                    } else {
                        int size2 = arrayList4.size();
                        z4 = z8;
                        int i3 = 0;
                        z5 = false;
                        pjc pjcVar2 = null;
                        while (i3 < size2) {
                            pjc pjcVar3 = arrayList4.get(i3);
                            int i4 = i3 + 1;
                            pjc pjcVar4 = pjcVar3;
                            ArrayList<pjc> arrayList6 = arrayList4;
                            boolean equals = Arrays.equals(pjcVar4.option, bArr3);
                            if (equals) {
                                pjcVar2 = pjcVar4;
                            }
                            byte[] bArr4 = bArr3;
                            if (pjcVar4.chosen) {
                                if (equals) {
                                    z5 = true;
                                }
                                ArrayList<TLRPC.PollAnswer> arrayList7 = tL_messageMediaPoll.poll.answers;
                                int size3 = arrayList7.size();
                                sq8Var3 = sq8Var4;
                                int i5 = 0;
                                while (i5 < size3) {
                                    TLRPC.PollAnswer pollAnswer4 = arrayList7.get(i5);
                                    int i6 = i5 + 1;
                                    ArrayList<TLRPC.PollAnswer> arrayList8 = arrayList7;
                                    TLRPC.PollAnswer pollAnswer5 = pollAnswer4;
                                    int i7 = size3;
                                    if (Arrays.equals(pollAnswer5.option, pjcVar4.option)) {
                                        arrayList5.add(pollAnswer5);
                                    }
                                    size3 = i7;
                                    arrayList7 = arrayList8;
                                    i5 = i6;
                                }
                            } else {
                                sq8Var3 = sq8Var4;
                            }
                            arrayList4 = arrayList6;
                            i3 = i4;
                            bArr3 = bArr4;
                            sq8Var4 = sq8Var3;
                        }
                        bArr = bArr3;
                        sq8Var2 = sq8Var4;
                        pjcVar = pjcVar2;
                    }
                    if (pjcVar == null || pjcVar.voters <= 0 || !xa7.A(tL_messageMediaPoll)) {
                        vq8Var5 = vq8Var;
                        arrayList3 = arrayList5;
                        xa7Var = primaryMessageObject;
                        bArr2 = bArr;
                        sq8Var = sq8Var2;
                    } else {
                        ae9 ae9Var = new ae9(yv1Var3.getCurrentAccount(), wieVar, activity);
                        g16 M = J.M();
                        M.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar)));
                        an0 k = ksg.k(wieVar);
                        View view3 = M.I;
                        arrayList3 = arrayList5;
                        byte b2 = 0;
                        if (view3 != null) {
                            in0 c = kn0Var2.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, ki6.M0(2131753710, null), new dp1(J, b2), false);
                        M.k();
                        vq8Var5 = vq8Var;
                        xa7Var = primaryMessageObject;
                        byte[] bArr5 = bArr;
                        sq8Var = sq8Var2;
                        View a = ae9Var.a(yv1Var3, xa7.E0(vq8Var.L.k), vq8Var.L.j1(), bArr5, pjcVar.voters, new aa5((Object) vq8Var, (Object) yv1Var3, (byte) 24));
                        yv1Var3 = yv1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        ae9Var.setMinimumHeight(nm.M(48.0f));
                        ae9Var.setText(ki6.G(pjcVar.voters, "PollVotesCount", new Object[0]));
                        ae9Var.a.d(pjcVar.recent_voters, false);
                        ae9Var.setLayoutParams(nqh.o(-1, 48));
                        int i8 = aje.C5;
                        wu9 W = aje.W(aje.v0(null, i8, false), 12, 0);
                        yje M2 = cke.M(i8);
                        ae9Var.setBackground(W);
                        cke.j(ae9Var, W, null, M2, null);
                        ae9Var.setOnClickListener(new vy5(J, M, (byte) 27));
                        J.q(ae9Var);
                        J.k();
                    }
                    if (!z7) {
                        yv1Var = yv1Var3;
                        pollAnswer3 = pollAnswer2;
                        vq8Var2 = vq8Var5;
                    } else if (z5) {
                        CharSequence M0 = ki6.M0(2131743273, null);
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        vq8Var2 = vq8Var5;
                        Runnable pq8Var = new pq8(vq8Var2, z4, yv1Var3, arrayList3, pollAnswer6);
                        yv1Var = yv1Var3;
                        pollAnswer3 = pollAnswer6;
                        J.b(R.drawable.msg_unvote, M0, pq8Var, false);
                    } else {
                        yv1Var = yv1Var3;
                        pollAnswer3 = pollAnswer2;
                        vq8Var2 = vq8Var5;
                        if (zq8.a(vq8Var2.L) == 0) {
                            J.b(R.drawable.msg_select, ki6.M0(2131746720, null), new pq8(vq8Var2, z4, pollAnswer3, yv1Var, arrayList3), false);
                        }
                    }
                    byte b3 = 19;
                    if (yv1Var.U4()) {
                        J.b(R.drawable.menu_reply, ki6.M0(2131746734, null), new o28(vq8Var2, yv1Var, pollAnswer3, b3), false);
                    }
                    if (xa7.E0(vq8Var2.L.k) >= 0 || pollAnswer3.option == null) {
                        kn0Var = kn0Var2;
                        str = null;
                        z6 = false;
                    } else {
                        gj7 w1 = gj7.w1(vq8Var2.L.K1);
                        kn0Var = kn0Var2;
                        String q = fj3.q(w1.f2(xa7.E0(vq8Var2.L.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-xa7.E0(vq8Var2.L.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(vq8Var2.L.j1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        str = null;
                        z6 = false;
                        J.b(R.drawable.msg_link, ki6.M0(2131751685, null), new nd8(vq8Var2, sb.toString(), (byte) 17), false);
                    }
                    J.b(R.drawable.msg_copy, ki6.M0(2131751690, str), new nd8(vq8Var2, pollAnswer3, (byte) 18), z6);
                    cic cicVar = pollAnswer3.added_by;
                    if (cicVar != null) {
                        long n = fj3.n(cicVar);
                        long e = b6f.h(vq8Var2.L.K1).e();
                        vq8 vq8Var7 = vq8Var2;
                        long currentTime = ConnectionsManager.getInstance(vq8Var2.L.K1).getCurrentTime();
                        TLRPC.PollAnswer pollAnswer7 = pollAnswer3;
                        long g = gj7.w1(vq8Var7.L.K1).r4.b0.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!xa7.y3(vq8Var7.L.k)) {
                            ojc ojcVar2 = tL_messageMediaPoll.poll;
                            if (!ojcVar2.closed && (ojcVar2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, ki6.M0(2131751521, null), new nd8(vq8Var7, bArr2, (byte) 19), true);
                            }
                        }
                        J.k();
                        TLObject f2 = gj7.w1(vq8Var7.L.K1).f2(n);
                        SpannableStringBuilder W2 = nm.W2(ki6.V(null, null, 2131746745, fj3.t(f2), ki6.x(pollAnswer7.date, true)));
                        vq8Var2 = vq8Var7;
                        ti6 ti6Var = new ti6((Object) vq8Var2, n, (Object) yv1Var, (byte) 25);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = aje.c6;
                        wie wieVar2 = J.d;
                        wu9 W3 = aje.W(aje.u0(i9, wieVar2), 0, 12);
                        yje M3 = cke.M(i9);
                        frameLayout.setBackground(W3);
                        cke.j(frameLayout, W3, null, M3, wieVar2);
                        cg0 cg0Var = new cg0(context);
                        cg0Var.setRoundRadius(nm.M(17.0f));
                        sd0 sd0Var = new sd0((wie) null);
                        sd0Var.n(f2);
                        cg0Var.g(f2, sd0Var);
                        frameLayout.addView(cg0Var, nqh.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        cke.X(textView, aje.d5, wieVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(W2);
                        textView.setMaxWidth(nm.M(150.0f));
                        textView.setLineSpacing(nm.M(3.0f), 1.0f);
                        frameLayout.addView(textView, nqh.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new vy5(J, ti6Var, (byte) 2));
                        J.r(frameLayout, nqh.o(-1, -2));
                    }
                } else {
                    vq8Var2 = vq8Var;
                    yv1Var = yv1Var3;
                    sq8Var = sq8Var4;
                    xa7Var = primaryMessageObject;
                    kn0Var = kn0Var2;
                }
                J.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar)));
                J.T(kn0Var, ksg.k(wieVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.H;
                vq8Var2.V = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                vq8Var2.V.setPivotY(0.0f);
                sq8Var5.addView(vq8Var2.V, nqh.e(-2, -2, 51));
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                yv1Var.Q6(xa7Var, arrayList9, arrayList10, arrayList11);
                rm1 rm1Var2 = new rm1(yv1Var, (byte) 11);
                xa7 xa7Var5 = vq8Var2.L;
                ArrayList arrayList12 = yv1Var.getMediaDataController().n;
                boolean z9 = (yv1Var.C() || yv1Var.f8() || yv1Var.f != null || !xa7Var5.G2() || (pe2.T(yv1Var.e) && !yv1Var.e.megagroup) || pe2.p0(yv1Var.e) || arrayList12.isEmpty() || !xa7Var5.k.reactions.can_see_list || xa7Var5.x4()) ? false : true;
                if (xa7Var5.x3()) {
                    vub P0 = yv1Var.getMessagesController().P0(-xa7Var5.d1());
                    if (P0 != null) {
                        if (!yv1Var.C()) {
                            if (yv1Var.k4 != 5) {
                                if (!yv1Var.f8()) {
                                    if (xa7Var5.p4()) {
                                        if (P0.available_reactions instanceof swb) {
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    if (!xa7Var5.x4() && yv1Var.k4 != 5 && !yv1Var.C() && !yv1Var.f8() && xa7Var5.p4()) {
                        if ((r9 = yv1Var.y8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z10 = z;
                boolean z11 = (z9 || yv1Var.f8() || yv1Var.e == null || !xa7Var5.b4() || !xa7Var5.C4() || xa7Var5.l3() || xa7Var5.A4() || xa7Var5.z4() || xa7Var5.k.media_unread || xa7Var5.S4() || ConnectionsManager.getInstance(yv1Var.getCurrentAccount()).getCurrentTime() - xa7Var5.k.date >= yv1Var.getMessagesController().r4.e1.f() || (!pe2.n0(yv1Var.e) && pe2.T(yv1Var.e)) || (vubVar = yv1Var.y8) == null || vubVar.participants_count > yv1Var.getMessagesController().r4.d1.f() || (xa7Var5.k.action instanceof ccc) || yv1Var.k4 == 3 || !xa7Var5.z() || pe2.p0(yv1Var.e)) ? false : true;
                if (yv1Var.e != null && !xa7Var5.a4() && pe2.p0(yv1Var.e) && pe2.A(yv1Var.getCurrentAccount(), yv1Var.e, 24)) {
                    long j = yv1Var.e.linked_monoforum_id;
                    xa7Var5.d1();
                }
                if (!z9 && yv1Var.e == null && yv1Var.h == null && (qzcVar = yv1Var.f) != null && !n6f.D(qzcVar) && !n6f.B(yv1Var.f) && !n6f.u(yv1Var.f)) {
                    qzc qzcVar2 = yv1Var.f;
                    if (!qzcVar2.bot && !n6f.C(qzcVar2.id) && (((rzcVar = yv1Var.z8) == null || !rzcVar.read_dates_private) && !yv1Var.f8() && xa7Var5.b4() && xa7Var5.C4() && !xa7Var5.l3() && !xa7Var5.A4() && !xa7Var5.z4() && !xa7Var5.k.media_unread && !xa7Var5.S4() && yv1Var.getConnectionsManager().getCurrentTime() - xa7Var5.k.date < yv1Var.getMessagesController().r4.f1.f() && !(xa7Var5.k.action instanceof ccc))) {
                        z2 = true;
                        qzc qzcVar3 = yv1Var.f;
                        boolean z12 = ((qzcVar3 == null && (n6f.B(qzcVar3) || n6f.u(yv1Var.f))) || yv1Var.f8() || !xa7Var5.k3() || (xa7Var5.k.action instanceof ccc)) ? false : true;
                        g16 J2 = g16.J(sq8Var, yv1Var.getResourceProvider(), null, !z9 || z11);
                        if (z11) {
                            vq8Var3 = vq8Var2;
                            g16Var = J2;
                            rm1Var = rm1Var2;
                            yv1Var2 = yv1Var;
                            xa7Var2 = xa7Var5;
                            arrayList = arrayList10;
                            arrayList2 = arrayList11;
                            if (z2) {
                                g16Var.r(new yb7(vq8Var3.getContext(), 0, xa7Var2, new nq8(vq8Var3, (byte) 1), vq8Var3.b), nqh.o(-1, 36));
                                g16Var.k();
                            } else if (z12) {
                                g16Var.r(new yb7(vq8Var3.getContext(), 1, xa7Var2, new nq8(vq8Var3, (byte) 2), vq8Var3.b), nqh.o(-1, 36));
                                g16Var.k();
                            }
                        } else {
                            ec7 ec7Var = new ec7(vq8Var2.getContext(), yv1Var.getCurrentAccount(), xa7Var5, yv1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(vq8Var2.getContext());
                            frameLayout2.addView(ec7Var, nqh.c(36.0f, -1));
                            g16 M4 = J2.M();
                            a8 a8Var = new a8(0, vq8Var2.b, vq8Var2.getContext(), true, false);
                            a8Var.setItemHeight(44);
                            a8Var.k(ki6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                            vq8 vq8Var8 = vq8Var2;
                            a8Var.getTextView().setPadding(ki6.a0 ? 0 : nm.M(40.0f), 0, ki6.a0 ? nm.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(vq8Var8.getContext());
                            xa7Var2 = xa7Var5;
                            LinearLayout linearLayout = new LinearLayout(vq8Var8.getContext());
                            cke.h(aje.A8, wieVar, linearLayout);
                            linearLayout.setOrientation(1);
                            yv1 yv1Var4 = yv1Var;
                            kf9 a2 = ec7Var.a();
                            frameLayout3.addView(a8Var);
                            linearLayout.addView(frameLayout3);
                            linearLayout.addView(new j8(vq8Var8.getContext(), wieVar), nqh.o(-1, 8));
                            frameLayout3.setOnClickListener(new qq8(J2, (byte) 0));
                            rm1Var = rm1Var2;
                            arrayList = arrayList10;
                            arrayList2 = arrayList11;
                            yv1Var2 = yv1Var4;
                            rq8 rq8Var = new rq8(vq8Var8, ec7Var, yv1Var2, a2, linearLayout, J2, M4, (byte) 0);
                            g16Var = J2;
                            vq8Var3 = vq8Var8;
                            ec7Var.setOnClickListener(rq8Var);
                            linearLayout.addView(a2, nqh.o(-1, -2));
                            M4.q(linearLayout);
                            g16Var.q(frameLayout2);
                            g16Var.k();
                        }
                        i = 0;
                        for (size = arrayList9.size(); i < size; size = size) {
                            g16Var.b(((Integer) arrayList9.get(i)).intValue(), (CharSequence) arrayList.get(i), new lb5((Object) vq8Var3, (Object) rm1Var, ((Integer) arrayList2.get(i)).intValue(), (byte) 28), false);
                            i++;
                            arrayList9 = arrayList9;
                        }
                        g16Var.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar)));
                        g16Var.T(kn0Var, ksg.k(wieVar), false);
                        g16Var.b0();
                        ViewGroup viewGroup3 = g16Var.H;
                        vq8Var3.X = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        vq8Var3.X.setPivotY(0.0f);
                        sq8Var5.addView(vq8Var3.X, nqh.e(-2, -2, 51));
                        viewGroup = vq8Var3.X;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new e58(vq8Var3, (byte) 15));
                            vq8Var3.X.setOnTouchListener(new b7(vq8Var3, (byte) 13));
                        }
                        if (z10) {
                            vq8Var4 = vq8Var3;
                            z3 = true;
                        } else {
                            yv1 yv1Var5 = yv1Var2;
                            vc9 vc9Var = new vc9((yv1Var2.getUserConfig().e() > yv1Var2.a() ? 1 : (yv1Var2.getUserConfig().e() == yv1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, yv1Var2.getCurrentAccount(), vq8Var3.b, vq8Var3.getContext(), yv1Var5);
                            vc9Var.a = true;
                            vc9Var.setPadding(nm.M(4.0f) + (ki6.a0 ? 0 : 24), nm.M(4.0f), nm.M(4.0f) + (ki6.a0 ? 24 : 0), nm.M(22.0f));
                            vq8Var4 = vq8Var3;
                            xa7 xa7Var6 = xa7Var2;
                            vc9Var.setDelegate(new ewf(vq8Var4, yv1Var5, xa7Var6, vc9Var, (byte) 14));
                            vq8Var4.U = vc9Var;
                            sq8Var5.addView(vc9Var, nqh.e(-2, (int) ((vc9Var.getTopOffset() / nm.p) + 52.0f + 22.0f), 51));
                            vub vubVar2 = yv1Var5.y8;
                            z3 = true;
                            vc9Var.m(xa7Var6, vubVar2, true);
                            vq8Var4.U.setTransitionProgress(1.0f);
                        }
                        vq8Var4.e();
                        vq8Var4.i0 = new uu1(this, (byte) 0);
                        vq8Var4.show();
                        return z3;
                    }
                }
                z2 = false;
                qzc qzcVar32 = yv1Var.f;
                if (qzcVar32 == null) {
                }
                g16 J22 = g16.J(sq8Var, yv1Var.getResourceProvider(), null, !z9 || z11);
                if (z11) {
                }
                i = 0;
                while (i < size) {
                }
                g16Var.W(aje.q1(0.06f, aje.u0(aje.y8, wieVar)));
                g16Var.T(kn0Var, ksg.k(wieVar), false);
                g16Var.b0();
                ViewGroup viewGroup32 = g16Var.H;
                vq8Var3.X = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                vq8Var3.X.setPivotY(0.0f);
                sq8Var5.addView(vq8Var3.X, nqh.e(-2, -2, 51));
                viewGroup = vq8Var3.X;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z10) {
                }
                vq8Var4.e();
                vq8Var4.i0 = new uu1(this, (byte) 0);
                vq8Var4.show();
                return z3;
            }
        }
        return false;
    }

    @Override // hd2
    public final String w(long j) {
        cic cicVar;
        String D0;
        yv1 yv1Var = this.a;
        if (!n6f.w(yv1Var.f)) {
            tub tubVar = yv1Var.e;
            if (tubVar != null && !pe2.V(tubVar) && (D0 = yv1Var.getMessagesController().D0(yv1Var.e.id, j)) != null) {
                return D0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = yv1Var.v4;
            if (tL_forumTopic != null && (cicVar = tL_forumTopic.from_id) != null && (cicVar.user_id == j || cicVar.channel_id == j || cicVar.chat_id == j)) {
                return ki6.M0(2131743471, null);
            }
        }
        return null;
    }

    @Override // hd2
    public final void w0(od2 od2Var, long j) {
        Bundle k = ss6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, od2Var.getMessageObject(), null)) {
            eVar.presentFragment(new yv1(k));
        }
    }

    @Override // hd2
    public final boolean x0(od2 od2Var) {
        int i;
        xa7 messageObject;
        TLRPC.Message message;
        if (od2Var == null) {
            return false;
        }
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) yv1Var).currentAccount;
        if (!gj7.w1(i).K4() || (messageObject = od2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.M2 || message.translatedRichMessage == null) {
            return messageObject.u(yv1Var.e);
        }
        return false;
    }

    @Override // hd2
    public final void x1(od2 od2Var, int i) {
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        qzc qzcVar;
        String f;
        int i4;
        qzc qzcVar2;
        int i5;
        j2d j2dVar;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        xa7 messageObject = od2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            d21 d21Var = this.a.Kc;
            if (d21Var != null) {
                d21Var.a(true);
            }
            this.a.Kc = od2Var.getMessageObject() != null ? new fv1(this, od2Var, (byte) 2) : null;
            yv1 yv1Var = this.a;
            final d21 d21Var2 = yv1Var.Kc;
            final Activity parentActivity = yv1Var.getParentActivity();
            final wie resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            d21Var2.d();
            d21Var2.b = new to0(atomicBoolean, (byte) 0);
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
            final String b2 = xo0.b(messageObject);
            tub O0 = gj7.w1(b6f.w0).O0(Long.valueOf(-messageObject.d1()));
            final boolean z = O0 != null && pe2.V(O0);
            final long j = messageObject.k.date * 1000;
            mp0.e(messageObject, new d8f(atomicBoolean, d21Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: uo0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ d21 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ wie g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // d8f
                public final void a(Object obj) {
                    ved vedVar = (ved) obj;
                    if (this.a.get()) {
                        return;
                    }
                    this.b.b();
                    boolean z2 = vedVar instanceof wed;
                    boolean z3 = this.c;
                    String str = this.d;
                    TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway3 = this.e;
                    Activity activity = this.f;
                    wie wieVar = this.g;
                    if (z2) {
                        xo0.d(z3, str, (wed) vedVar, tL_messageMediaGiveaway3, activity, wieVar);
                    } else if (vedVar instanceof xed) {
                        xo0.e(z3, str, (xed) vedVar, tL_messageMediaGiveaway3, activity, wieVar);
                    }
                }
            }, new no0(atomicBoolean, d21Var2, r7 ? (byte) 1 : (byte) 0));
            return;
        }
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = y21.a;
            org.telegram.messenger.a.q();
            e21.u(this.a.getParentActivity(), y21.g);
            return;
        }
        if (i == 84) {
            this.a.Va(od2Var);
            return;
        }
        if (i == 80) {
            yv1 yv1Var2 = this.a;
            bo boVar = ir8.K1;
            if (yv1Var2.getParentActivity() != null) {
                yv1Var2.showDialog(new ir8(yv1Var2.getContext(), yv1Var2.getCurrentAccount(), messageObject, yv1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (j2dVar = messageMedia4.webpage) == null || j2dVar.cached_page == null) {
                return;
            }
            w02 w02Var = this.a.g4;
            if (w02Var != null) {
                String str = j2dVar.url;
                df4 df4Var = w02Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(df4Var.a) || uptimeMillis - df4Var.b >= 1000) {
                    df4Var.a = str;
                    df4Var.b = uptimeMillis;
                    w02Var.a(messageObject, "open_iv", null, null, false);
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
                qzcVar2 = gj7.w1(i5).b2(Long.valueOf(j2));
            } else {
                qzcVar2 = null;
            }
            yv1 yv1Var3 = this.a;
            TLRPC.MessageMedia messageMedia5 = messageObject.k.media;
            String str2 = messageMedia5.phone_number;
            String str3 = messageMedia5.vcard;
            String str4 = messageMedia5.first_name;
            String str5 = messageMedia5.last_name;
            if (qzcVar2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", qzcVar2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                yv1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File j1 = nm.j1();
                    j1.mkdirs();
                    file = new File(j1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                yv1Var3.showDialog(new zf8(yv1Var3, null, qzcVar2, null, file, sf8.i(str2, false), str4, str5, yv1Var3.Na));
                return;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new yv1(ss6.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                qzcVar = gj7.w1(i4).b2(Long.valueOf(j3));
            } else {
                qzcVar = null;
            }
            if (qzcVar != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    f = messageObject.a2.toString();
                } else if (TextUtils.isEmpty(qzcVar.phone)) {
                    String str6 = xa7.s1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? sf8.g().f(str6) : ki6.M0(2131747397, null);
                } else {
                    f = emb.l(new StringBuilder("+"), qzcVar.phone, sf8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", qzcVar.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new bw2(bundle2));
                return;
            }
            return;
        }
        if (i == 23 || i == 24) {
            r7 = i == 24;
            TLRPC.Message message2 = messageObject.k;
            j2d j2dVar2 = (message2 == null || (messageMedia = message2.media) == null) ? null : messageMedia.webpage;
            if (j2dVar2 == null || j2dVar2.url == null) {
                return;
            }
            Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(j2dVar2.url);
            d21 d21Var3 = this.a.Kc;
            if (d21Var3 != null) {
                d21Var3.a(true);
            }
            this.a.Kc = od2Var.getMessageObject() != null ? new fv1(this, od2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (sy6.e0(i2).r0(group) == null) {
                    this.a.Kc.d();
                    h0e h0eVar = new h0e();
                    h8c h8cVar = new h8c();
                    h8cVar.short_name = group;
                    h0eVar.stickerset = h8cVar;
                    i3 = ((e) this.a).currentAccount;
                    this.a.Kc.b = new xe((Object) this, ConnectionsManager.getInstance(i3).sendRequest(h0eVar, new ka1(this, r7, b)), (byte) 22);
                    return;
                }
            }
            e21.t(this.a.getParentActivity(), Uri.parse(j2dVar2.url), true, true, false, this.a.Kc, null, false, true, false, false);
            return;
        }
        if (messageObject.D4()) {
            this.a.ja(messageObject, false, false);
            if (messageObject.T0 != null) {
                d21 d21Var4 = this.a.Kc;
                if (d21Var4 != null) {
                    d21Var4.a(true);
                }
                this.a.Kc = od2Var.getMessageObject() != null ? new fv1(this, od2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                yv1 yv1Var4 = this.a;
                e21.t(parentActivity2, parse, true, false, false, yv1Var4.Kc, null, false, yv1Var4.getMessagesController().r4.Q2.f, false, false);
                return;
            }
            return;
        }
        j2d e2 = messageObject.e2();
        if (e2 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
            e2 = messageMedia2.webpage;
        }
        j2d j2dVar3 = e2;
        if (j2dVar3 != null) {
            if (j2dVar3.attributes != null) {
                for (int i6 = 0; i6 < j2dVar3.attributes.size(); i6++) {
                    if ((j2dVar3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) j2dVar3.attributes.get(i6)).storyItem) != null) {
                        storyItem.dialogId = fj3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.j1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, leb.a(this.a.E0));
                        return;
                    }
                }
            }
            if (this.a.Ea(j2dVar3.url, od2Var, null, messageObject.j1(), 2)) {
                return;
            }
            d21 d21Var5 = this.a.Kc;
            if (d21Var5 != null) {
                d21Var5.a(true);
            }
            this.a.Kc = od2Var.getMessageObject() != null ? new fv1(this, od2Var, b3) : null;
            e21.t(this.a.getParentActivity(), Uri.parse(j2dVar3.url), true, true, false, this.a.Kc, null, false, true, false, false);
        }
    }

    @Override // hd2
    public final int y0() {
        yv1 yv1Var = this.a;
        cs1 cs1Var = yv1Var.E0;
        if (cs1Var == null) {
            return 0;
        }
        return (cs1Var.getMeasuredHeight() - yv1Var.E0.getPaddingBottom()) - ((int) yv1Var.Y9);
    }

    @Override // hd2
    public final void y1(od2 od2Var, boolean z, boolean z2) {
        e(od2Var, z, false, z2);
    }

    @Override // hd2
    public final void z(od2 od2Var, float f, float f2) {
        yv1 yv1Var = this.a;
        yv1Var.f6(od2Var, false, false, f, f2, true, false, false);
        yv1Var.E0.getClass();
        yv1Var.Vc(RecyclerView.U(od2Var));
    }

    @Override // hd2
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !e21.j(str, false, false)) ? z : true;
        yv1 yv1Var = this.a;
        w02 w02Var = yv1Var.g4;
        if (w02Var != null) {
            w02Var.b(od2Var.getMessageObject(), str);
        }
        d21 d21Var = yv1Var.Kc;
        if (d21Var != null) {
            d21Var.a(true);
        }
        yv1Var.Kc = od2Var.getMessageObject() == null ? null : new fv1(this, od2Var, (byte) 6);
        if (z2 || e21.g(parse, false, null)) {
            e21.t(yv1Var.getParentActivity(), parse, true, true, false, yv1Var.Kc, null, false, true, false, false);
        } else {
            qk.o0(yv1Var, str, true, true, true, !z2, yv1Var.Kc, j2dVar, yv1Var.Na);
        }
    }
}
