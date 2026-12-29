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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kv1 implements id2 {
    public final /* synthetic */ yv1 a;

    public kv1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override // id2
    public final void A(pd2 pd2Var) {
        dc7 messageObject;
        if (pd2Var == null || (messageObject = pd2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int j1 = messageObject.j1();
        yv1 yv1Var = this.a;
        if (yv1Var.Gc == j1 && yv1Var.Hc == 7) {
            return;
        }
        g8c n1 = yv1Var.getMessagesController().n1(dc7.E0(messageObject.k));
        r2e r2eVar = new r2e();
        r2eVar.peer = n1;
        r2eVar.id = j1;
        e21 e21Var = yv1Var.Kc;
        if (e21Var != null) {
            e21Var.a(true);
            yv1Var.Kc = null;
        }
        int[] iArr = new int[1];
        nr1 nr1Var = new nr1(yv1Var, j1, pd2Var, (byte) 2);
        nr1Var.b = new oj1(yv1Var, iArr, (byte) 14);
        yv1Var.Kc = nr1Var;
        nr1Var.d();
        iArr[0] = yv1Var.getConnectionsManager().sendRequestTyped(r2eVar, new lc((byte) 0), new ao1(yv1Var, nr1Var, iArr, pd2Var, messageObject, (byte) 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // id2
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        zd0 zd0Var;
        int i6;
        int i7;
        xs1 xs1Var;
        ws1 ws1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(qe2.K(bxbVar, false));
        yv1 yv1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || yv1Var.e == null || ((xs1Var = yv1Var.h1) != null && xs1Var.getVisibility() == 0) || ((ws1Var = yv1Var.X) != null && ws1Var.getVisibility() == 0)) ? 0 : 1;
        bxb bxbVar2 = yv1Var.e;
        int i9 = (bxbVar2 == null || !(yv1Var.w4 == 0 || yv1Var.B4) || (qe2.T(bxbVar2) && !yv1Var.e.megagroup)) ? 0 : 1;
        bxb bxbVar3 = yv1Var.e;
        int i10 = (bxbVar3 == null || bxbVar3.id != bxbVar.id || yv1Var.u8()) ? 1 : 0;
        ee0[] ee0VarArr = new ee0[i10 + 1 + i8 + i9];
        ee0VarArr[0] = ee0.d;
        if (i10 != 0) {
            ee0VarArr[1] = bxbVar.broadcast ? ee0.e : ee0.f;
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
        dxb P0 = yv1Var.getMessagesController().P0(bxbVar.id);
        if (P0 != null) {
            zd0Var = zd0.a(bxbVar, P0, ee0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) yv1Var).classGuid;
            au5 m = au5.m(t9f.w0, 0, bxbVar);
            au5 m2 = au5.m(t9f.w0, 1, bxbVar);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = bxbVar.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            zd0Var = new zd0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, bxbVar, ee0VarArr, new yd0(bxbVar, i2, ex7.V, (byte) 0));
        }
        if (tm4.k(zd0Var)) {
            tm4.t().P((ViewGroup) yv1Var.fragmentView, yv1Var.Na, zd0Var, new ag((Object) this, (Object) bxbVar, (Object) pd2Var, (byte) 16));
            return true;
        }
        h16 K = h16.K(yv1Var, pd2Var);
        K.b(R.drawable.msg_openprofile, fj6.M0(2131747318, str), new zu1(this, bxbVar, b), false);
        if (bxbVar.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747343;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747331;
        }
        K.l(i6, fj6.M0(i7, str), new ip1((Object) this, (Object) pd2Var, (Object) bxbVar, (byte) 6), i3);
        K.l(R.drawable.msg_mention, fj6.M0(2131748215, str), new zu1(this, bxbVar, (byte) 2), i4);
        K.l(R.drawable.msg_search, fj6.M0(2131753712, str), new zu1(this, bxbVar, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -nm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // id2
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            yv1 yv1Var = this.a;
            hz3.E0(yv1Var, dc7Var, yv1Var.pb, str2, str3, str4, str, i, i2, -1, yv1Var.g8());
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    @Override // id2
    public final boolean C0(long j) {
        dxb P0;
        yv1 yv1Var = this.a;
        bxb bxbVar = yv1Var.e;
        if (bxbVar == null || qe2.V(bxbVar)) {
            return false;
        }
        mk7 messagesController = yv1Var.getMessagesController();
        long j2 = yv1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        bxb O0 = messagesController.O0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && O0 != null && O0.creator) {
            return true;
        }
        sp6 sp6Var = (sp6) messagesController.v1.f(j2);
        if (sp6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) sp6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // id2
    public final void D1(pd2 pd2Var) {
        dc7 messageObject = pd2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // id2
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
        if (pd2Var == null || document == null) {
            return;
        }
        yv1 yv1Var = this.a;
        if (yv1Var.getParentLayout() == null || !Z1(pd2Var)) {
            return;
        }
        boolean X3 = dc7.X3(document);
        pd2Var.setScrimBlockBounds(rectF);
        h16 K = h16.K(yv1Var, pd2Var);
        K.b(R.drawable.msg_download, fj6.M0(X3 ? 2131745440 : 2131745460, null), new ip1((Object) this, (Object) pd2Var, (Object) document, (byte) 4), false);
        K.p = new wu1(pd2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // id2
    public final boolean E1() {
        yv1 yv1Var = this.a;
        return yv1Var.q1.getKeyboardHeight() + yv1Var.Xa >= nm.M(20.0f);
    }

    @Override // id2
    public final void F(pd2 pd2Var) {
        dc7 messageObject = pd2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.w6(true);
        yv1 yv1Var = this.a;
        yv1Var.getMessagesStorage().e2(dc7.E0(messageObject.k), messageObject.k);
        yv1Var.getMessagesController().o4.j(messageObject, true, false);
        e(pd2Var, true, false, true);
    }

    @Override // id2
    public final void G0(pd2 pd2Var, boolean z) {
        e(pd2Var, z, true, false);
    }

    @Override // id2
    public final void G1(pd2 pd2Var, es0 es0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        dc7 messageObject = pd2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = es0Var.a;
        byte b2 = 1;
        yv1 yv1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    yv1Var.f6(pd2Var, true, false, pd2Var.getLastTouchX(), pd2Var.getLastTouchY(), true, false, true);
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
                boolean A = qe2.A(i, yv1Var.e, 24);
                if (A) {
                    i2 = ((e) yv1Var).currentAccount;
                    qe2.A(i2, yv1Var.e, 5);
                }
                di diVar = new di((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                zuc zucVar = message.suggested_post;
                yv1Var.z5(diVar, uk.m(zucVar != null ? zucVar.price : null), !A);
                return;
            }
            return;
        }
        long n = gj3.n(message.from_id);
        x0 x0Var = new x0(this, message, (byte) 29);
        Pattern pattern = qk.a;
        Activity parentActivity = yv1Var.getParentActivity();
        byte b3 = 0;
        ef efVar = new ef(0, null, parentActivity);
        String M0 = fj6.M0(2131743802, null);
        ze zeVar = efVar.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(fj6.a0(null, null, 2131743801, mk7.w1(t9f.w0).E1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        ane.X(editText, yle.A6, null);
        editText.setHint(fj6.M0(2131743800, null));
        ane.D(editText, yle.B6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(yle.R(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new jk(parentActivity)});
        editText.setPadding(fj6.a0 ? nm.M(24.0f) : 0, nm.M(8.0f), fj6.a0 ? 0 : nm.M(24.0f), nm.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        efVar.n(frameLayout);
        efVar.j(fj6.M0(2131751527, null), new n(x0Var, editText, b2));
        efVar.g(fj6.M0(2131752532, null), null);
        zeVar.R = new mg(editText, b3);
        frameLayout.addView(editText, euh.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        nm.i3(new b1(editText, (byte) 15), 100L);
        yv1Var.showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (gj3.n(r5) != r8.q6) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
    @Override // id2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(pd2 pd2Var, int i, float f, float f2, boolean z) {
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
        bxb O0;
        TLRPC.Message message2;
        TLRPC.MessageReplyHeader messageReplyHeader3;
        TLRPC.MessageReplyHeader messageReplyHeader4;
        bxb O02;
        TLRPC.MessageReplyHeader messageReplyHeader5;
        dc7 dc7Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        a aVar;
        boolean c = c();
        yv1 yv1Var = this.a;
        if (!c && !z) {
            aVar = ((e) yv1Var).actionBar;
            if ((aVar.D() || yv1Var.m8()) && !yv1Var.D9.y(pd2Var.getMessageObject())) {
                yv1Var.cb(pd2Var, f, f2, !pd2Var.Q2(f));
                return;
            }
            return;
        }
        if (faf.B(yv1Var.f)) {
            f1(pd2Var);
            return;
        }
        dc7 messageObject = pd2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.s4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    eu2.v(null, 2131744022, v41.b0(yv1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = gj3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.j1();
                storyItem.messageType = 3;
                mgb.b(storyItem, yv1Var.f);
                yv1Var.getOrCreateStoryViewer().J(yv1Var.getParentActivity(), storyItem, fgb.a(yv1Var.E0));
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
                    ukc ukcVar = messageReplyHeader6.reply_to_peer_id;
                    if (ukcVar == null) {
                        str3 = str2;
                        zhc zhcVar = messageReplyHeader6.reply_from;
                        if (zhcVar != null) {
                            ukc ukcVar2 = zhcVar.from_id;
                            if (ukcVar2 != null) {
                                if (!(ukcVar2 instanceof llc)) {
                                    j2 = gj3.n(ukcVar2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                ukc ukcVar3 = zhcVar.saved_from_peer;
                                if (ukcVar3 != null) {
                                    j2 = gj3.n(ukcVar3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(ukcVar instanceof llc)) {
                            long n = gj3.n(ukcVar);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            O0 = j >= 0 ? yv1Var.getMessagesController().O0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == yv1Var.q6 || O0 == null || qe2.t0(O0) || (!O0.left && !O0.kicked)) {
                                    if (((j == yv1Var.q6 && (!qe2.c0(yv1Var.e) || !z3)) || j == Long.MAX_VALUE) && (yv1Var.k4 != 3 || ((dc7Var = messageObject.C) != null && dc7Var.X1() == yv1Var.b()))) {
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
                                        xe7 xe7Var = new xe7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!yv1Var.H0.R) {
                                            xe7Var.run();
                                            return;
                                        }
                                        yv1Var.K3 = false;
                                        yv1Var.Xb(false, true, false);
                                        yv1Var.Id(yv1Var.getMediaDataController().f0(), yv1Var.getMediaDataController().i1, yv1Var.getMediaDataController().l0());
                                        nm.i3(xe7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.N1 != null) {
                                        e21 e21Var = yv1Var.Kc;
                                        if (e21Var != null) {
                                            e21Var.a(false);
                                            yv1Var.Kc = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.N1;
                                        final ev evVar = new ev(this, messageObject, pd2Var, (byte) 1);
                                        yv1Var.Kc = evVar;
                                        int j1 = messageObject.j1();
                                        ArrayList arrayList = launchActivity.h0;
                                        if (j < 0 && (O02 = mk7.w1(launchActivity.S).O0(Long.valueOf(-j))) != null && qe2.c0(O02)) {
                                            evVar.d();
                                            final byte b = 0;
                                            launchActivity.m0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: t76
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
                                            bxb O03 = mk7.w1(launchActivity.S).O0(Long.valueOf(j3));
                                            if (O03 != null && O03.forum) {
                                                final byte b2 = 1;
                                                launchActivity.m0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: t76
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
                                        if (eVar == null || mk7.w1(launchActivity.S).C(bundle, eVar, null, null)) {
                                            nm.h3(new n76(launchActivity, bundle, bArr3, i, num2, str5, i3, j, evVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.f6()) {
                                TLRPC.Message message6 = messageObject.k;
                                v41.b0(yv1Var).Q(R.raw.error, 36, fj6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? qe2.T(O0) ? 2131745963 : 2131745964 : 2131745962 : (O0 == null && O0.megagroup) ? 2131745785 : !qe2.T(O0) ? 2131745786 : 2131745787, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                yv1Var.td(messageObject, true);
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
                    v41.b0(yv1Var).Q(R.raw.error, 36, fj6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? qe2.T(O0) ? 2131745963 : 2131745964 : 2131745962 : (O0 == null && O0.megagroup) ? 2131745785 : !qe2.T(O0) ? 2131745786 : 2131745787, null)).k(true);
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
                v41.b0(yv1Var).Q(R.raw.error, 36, fj6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? qe2.T(O0) ? 2131745963 : 2131745964 : 2131745962 : (O0 == null && O0.megagroup) ? 2131745785 : !qe2.T(O0) ? 2131745786 : 2131745787, null)).k(true);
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
            v41.b0(yv1Var).Q(R.raw.error, 36, fj6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (O0 == null || !O0.megagroup) ? qe2.T(O0) ? 2131745963 : 2131745964 : 2131745962 : (O0 == null && O0.megagroup) ? 2131745785 : !qe2.T(O0) ? 2131745786 : 2131745787, null)).k(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // id2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H0(pd2 pd2Var) {
        dc7 messageObject;
        nic nicVar;
        int i;
        long j;
        xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (dc7) arrayList.get(0);
                dc7 dc7Var = messageObject;
                nicVar = dc7Var.k.replies;
                if (nicVar == null) {
                    i = nicVar.read_max_id;
                    j = nicVar.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                yv1 yv1Var = this.a;
                yv1Var.Aa(yv1Var.e.id, dc7Var, dc7Var.j1(), j2, i2, 0, null);
            }
        }
        messageObject = pd2Var.getMessageObject();
        dc7 dc7Var2 = messageObject;
        nicVar = dc7Var2.k.replies;
        if (nicVar == null) {
        }
        int i22 = i;
        long j22 = j;
        yv1 yv1Var2 = this.a;
        yv1Var2.Aa(yv1Var2.e.id, dc7Var2, dc7Var2.j1(), j22, i22, 0, null);
    }

    @Override // id2
    public final boolean J() {
        SparseArray[] sparseArrayArr = this.a.t6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // id2
    public final void J1() {
        ule uleVar;
        yv1 yv1Var = this.a;
        if (yv1Var.q1 == null || yv1Var.getParentActivity() == null) {
            return;
        }
        Context context = yv1Var.q1.getContext();
        uleVar = ((e) yv1Var).resourceProvider;
        nk5.V0(context, yv1Var, uleVar, null);
    }

    @Override // id2
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
        x02 x02Var;
        yv1 yv1Var = this.a;
        if (!z && (x02Var = yv1Var.g4) != null) {
            x02Var.b(pd2Var.getMessageObject(), characterStyle instanceof c7f ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof ht4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        yv1Var.t6(characterStyle, z, pd2Var.getMessageObject(), pd2Var);
    }

    @Override // id2
    public final boolean K1(nn nnVar) {
        oac n1;
        int i;
        yv1 yv1Var = this.a;
        if (!yv1Var.getMessagesController().R3() && nnVar != null && !nnVar.standard) {
            long documentId = nnVar.getDocumentId();
            TLRPC.Document document = nnVar.document;
            if (document == null) {
                i = ((e) yv1Var).currentAccount;
                document = cn.e(i, documentId);
            }
            if (document != null && (n1 = dc7.n1(document)) != null) {
                zz6.e0(t9f.w0).o0(n1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(n1);
                f24 f24Var = new f24(yv1Var, yv1Var.getParentActivity(), yv1Var.Na, arrayList);
                x14 x14Var = f24Var.o1;
                x14Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(x14Var);
                x14Var.r = imageReceiver;
                if (x14Var.d) {
                    imageReceiver.H();
                }
                x14Var.s = true;
                x14Var.w.f(true, 1.0f);
                x14Var.r.X(au5.b(document), "140_140", au5.c(pg4.y(document.thumbs, 90, false, null, false), document), "140_140", bt3.d(document.thumbs, yle.g6, 0.2f, true), 0L, null, null, 0);
                x14Var.r.k0(7);
                ImageReceiver imageReceiver2 = x14Var.r;
                imageReceiver2.y0 = true;
                imageReceiver2.x0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = x14Var.r;
                imageReceiver3.A0 = true;
                imageReceiver3.n0(x14Var);
                boolean g8 = yv1Var.g8();
                f24Var.j0 = g8;
                f24Var.h = g8;
                yv1Var.showDialog(f24Var);
                return true;
            }
        }
        return false;
    }

    @Override // id2
    public final boolean L() {
        yv1 yv1Var = this.a;
        return faf.B(yv1Var.f) || faf.D(yv1Var.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // id2
    public final boolean M1(pd2 pd2Var, final k2d k2dVar) {
        char c;
        int i;
        zd0 b;
        int i2;
        xs1 xs1Var;
        ws1 ws1Var;
        final byte b2 = 0;
        if (!f()) {
            return false;
        }
        yv1 yv1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (yv1Var.e == null || ((xs1Var = yv1Var.h1) != null && xs1Var.getVisibility() == 0) || ((ws1Var = yv1Var.X) != null && ws1Var.getVisibility() == 0)) ? 0 : 1;
        bxb bxbVar = yv1Var.e;
        ?? r4 = (bxbVar == null || !(yv1Var.w4 == 0 || yv1Var.B4) || (qe2.T(bxbVar) && !yv1Var.e.megagroup)) ? 0 : 1;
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
        l2d c2 = yv1Var.getMessagesController().c2(k2dVar.id);
        if (c2 != null) {
            b = zd0.c(k2dVar, c2, ee0VarArr);
            if (!tm4.k(b)) {
                i2 = ((e) yv1Var).classGuid;
                b = zd0.b(k2dVar, i2, ee0VarArr);
            }
        } else {
            i = ((e) yv1Var).classGuid;
            b = zd0.b(k2dVar, i, ee0VarArr);
        }
        if (tm4.k(b)) {
            tm4.t().P((ViewGroup) yv1Var.fragmentView, yv1Var.Na, b, new ag((Object) this, (Object) pd2Var, (Object) k2dVar, (byte) 15));
            return true;
        }
        h16 K = h16.K(yv1Var, pd2Var);
        K.b(R.drawable.msg_openprofile, fj6.M0(2131747318, null), new Runnable(this) { // from class: xu1
            public final /* synthetic */ kv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                k2d k2dVar2 = k2dVar;
                kv1 kv1Var = this.b;
                switch (b5) {
                    case 0:
                        kv1Var.k(k2dVar2, false);
                        break;
                    case 1:
                        kv1Var.b(k2dVar2);
                        break;
                    default:
                        kv1Var.a.Na(k2dVar2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, fj6.M0(2131745124, null), new ip1((Object) this, (Object) pd2Var, (Object) k2dVar, (byte) 5), false);
        K.l(R.drawable.msg_mention, fj6.M0(2131748215, null), new Runnable(this) { // from class: xu1
            public final /* synthetic */ kv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                k2d k2dVar2 = k2dVar;
                kv1 kv1Var = this.b;
                switch (b5) {
                    case 0:
                        kv1Var.k(k2dVar2, false);
                        break;
                    case 1:
                        kv1Var.b(k2dVar2);
                        break;
                    default:
                        kv1Var.a.Na(k2dVar2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, fj6.M0(2131753712, null), new Runnable(this) { // from class: xu1
            public final /* synthetic */ kv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                k2d k2dVar2 = k2dVar;
                kv1 kv1Var = this.b;
                switch (b5) {
                    case 0:
                        kv1Var.k(k2dVar2, false);
                        break;
                    case 1:
                        kv1Var.b(k2dVar2);
                        break;
                    default:
                        kv1Var.a.Na(k2dVar2);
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

    @Override // id2
    public final int N() {
        return this.a.k4;
    }

    @Override // id2
    public final void O(pd2 pd2Var) {
        dc7 primaryMessageObject = pd2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ud(primaryMessageObject, false);
    }

    @Override // id2
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
        lr5 lr5Var;
        int i;
        int i2;
        lr5 lr5Var2;
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        lr5Var = ((e) yv1Var).parentLayout;
        if (lr5Var != null) {
            lr5Var2 = ((e) yv1Var).parentLayout;
            if (((ActionBarLayout) lr5Var2).w()) {
                return;
            }
        }
        Bundle bundle = new Bundle();
        boolean z2 = tLObject instanceof bxb;
        if (z2) {
            bundle.putLong("chat_id", ((bxb) tLObject).id);
        } else if (!(tLObject instanceof k2d)) {
            return;
        } else {
            bundle.putLong("user_id", ((k2d) tLObject).id);
        }
        if (!z || !z2) {
            if (qe2.V(z2 ? (bxb) tLObject : null)) {
                bxb bxbVar = (bxb) tLObject;
                i = ((e) yv1Var).currentAccount;
                long j = -bxbVar.id;
                long j2 = bxbVar.min ? 0L : bxbVar.access_hash;
                i2 = ((e) yv1Var).currentAccount;
                ye4 ye4Var = new ye4(j, j2, 0, "open_channel", null, "channel_rec", null, ve4.g(i2), Utilities.b.nextLong());
                String i3 = ve4.i(i);
                if (i3 != null) {
                    ve4.e.postRunnable(new pe4(i3, ye4Var, (byte) 0));
                }
            }
            yv1Var.presentFragment(new yv1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, yv1Var.getResourceProvider(), yv1Var.getParentActivity());
        ane.h(yle.A8, yv1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        a8 a8Var = new a8(yv1Var.getParentActivity(), false, false);
        a8Var.k(fj6.M0(2131747343, null), R.drawable.msg_channel, null);
        a8Var.setMinimumWidth(ex7.p2);
        a8Var.setOnClickListener(new p81(this, (byte) 11));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        a8 a8Var2 = new a8(yv1Var.getParentActivity(), false, false);
        a8Var2.k(fj6.M0(2131746193, null), R.drawable.msg_addbot, null);
        a8Var2.setMinimumWidth(ex7.p2);
        a8Var2.setOnClickListener(new b0(this, (bxb) tLObject, pd2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
        yv1 yv1Var2 = new yv1(bundle);
        yv1Var2.sa = true;
        yv1Var.presentFragmentAsPreviewWithMenu(yv1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        yv1Var.w5();
    }

    @Override // id2
    public final int P(pd2 pd2Var) {
        br8 br8Var;
        yv1 yv1Var = this.a;
        if (!yv1Var.Nd.f || (br8Var = yv1Var.Wd) == null || br8Var.n != pd2Var || br8Var.a.getWidth() <= 0) {
            return 0;
        }
        return yv1Var.Wd.a.getHeight();
    }

    @Override // id2
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        yv1 yv1Var = this.a;
        if (yv1Var.l8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (yv1Var.getParentActivity() != null) {
            if (yv1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                ts1 ts1Var = yv1Var.e0;
                dc7 messageObject = pd2Var.getMessageObject();
                dc7 messageObject2 = pd2Var.getMessageObject();
                mr1 mr1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                e21 e21Var = yv1Var.Kc;
                if (e21Var != null) {
                    e21Var.a(true);
                    yv1Var.Kc = null;
                }
                if (str == null || pd2Var.getMessageObject() == null) {
                    yv1Var.Kc = null;
                } else {
                    mr1Var = new mr1(yv1Var, pd2Var.getMessageObject().j1(), str, pd2Var, (byte) 1);
                    yv1Var.Kc = mr1Var;
                }
                ts1Var.w0(keyboardButtonProto, messageObject, messageObject2, mr1Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [kv1] */
    @Override // id2
    public final void P1(pd2 pd2Var) {
        bxb bxbVar;
        TLRPC.ChatParticipant chatParticipant;
        dxb P0;
        k2d currentUser = pd2Var.getCurrentUser();
        yv1 yv1Var = this.a;
        if (!nm.G1(yv1Var.getParentActivity()) || (bxbVar = yv1Var.e) == null || currentUser == null || qe2.V(bxbVar)) {
            return;
        }
        mk7 messagesController = yv1Var.getMessagesController();
        long j = yv1Var.e.id;
        long j2 = currentUser.id;
        sp6 sp6Var = (sp6) messagesController.v1.f(j);
        if (sp6Var == null && (P0 = messagesController.P0(j)) != null && P0.participants != null) {
            for (int i = 0; i < P0.participants.participants.size(); i++) {
                chatParticipant = P0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) sp6Var.f(j2);
        d(pd2Var, chatParticipant);
    }

    @Override // id2
    public final void Q(pd2 pd2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() != null) {
            if (yv1Var.Ga == null) {
                qb9 qb9Var = new qb9(yv1Var.getParentActivity());
                yv1Var.Ga = qb9Var;
                yv1Var.q1.addView(qb9Var, euh.e(-1, -1, 48));
            }
            qb9 qb9Var2 = yv1Var.Ga;
            HashMap hashMap = qb9Var2.a;
            ArrayList arrayList = qb9Var2.c;
            arrayList.clear();
            int i = qb9Var2.d;
            t9f h = t9f.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.Z) {
                ArrayList arrayList2 = zz6.e0(i).m1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    mvc mvcVar = (mvc) obj;
                    long j2 = mvcVar.peer.user_id;
                    if (j2 != 0 && mk7.w1(i).b2(Long.valueOf(mvcVar.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = mk7.w1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                g0c g0cVar = (g0c) arrayList4.get(i3);
                if (g0cVar instanceof q0c) {
                    long j3 = g0cVar.id;
                    if (j3 != j && !gj3.B(j3)) {
                        if (gj3.D(g0cVar.id)) {
                            k2d b2 = mk7.w1(i).b2(Long.valueOf(g0cVar.id));
                            if (b2 != null && !faf.v(b2) && !faf.z(b2) && !faf.C(b2.id)) {
                                int i4 = g0cVar.folder_id;
                                long j4 = g0cVar.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            bxb O0 = mk7.w1(i).O0(Long.valueOf(-g0cVar.id));
                            if (O0 != null && !O0.forum && !qe2.r0(O0) && ((!O0.gigagroup || qe2.N(O0)) && (!qe2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                                int i5 = g0cVar.folder_id;
                                long j5 = g0cVar.id;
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
            String b = qb9.b(pd2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && gj3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                pb9 pb9Var = new pb9(qb9Var2, pd2Var, arrayList5, new n99(qb9Var2, b, (byte) 13));
                pb9Var.setBounds(0, 0, qb9Var2.getMeasuredWidth(), qb9Var2.getMeasuredHeight());
                pb9Var.setCallback(qb9Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, pb9Var);
            }
        }
    }

    @Override // id2
    public final void Q1(pd2 pd2Var) {
        dc7 messageObject = pd2Var.getMessageObject();
        yv1 yv1Var = this.a;
        yv1Var.A5 = messageObject;
        yv1Var.L7();
    }

    @Override // id2
    public final hw1 R() {
        return this.a.ad;
    }

    @Override // id2
    public final go8 R1() {
        return this.a.fb;
    }

    @Override // id2
    public final void S(dc7 dc7Var) {
        this.a.s.put(dc7Var, Boolean.TRUE);
    }

    @Override // id2
    public final void S0(pd2 pd2Var) {
        int i;
        int i2;
        hs1 hs1Var;
        dc7 primaryMessageObject = pd2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.l3 = !primaryMessageObject.l3;
            primaryMessageObject.M1 = true;
            yv1 yv1Var = this.a;
            es1 es1Var = yv1Var.E0;
            if (es1Var != null && (hs1Var = yv1Var.G0) != null && hs1Var.y < 0) {
                for (int childCount = es1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = yv1Var.E0.getChildAt(childCount);
                    yv1Var.E0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && vzg.d(childAt)) {
                        i2 = yv1Var.r7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            yv1Var.ud(primaryMessageObject, false);
            an5 an5Var = yv1Var.T1;
            if (an5Var != null) {
                an5Var.f(true);
            }
            if (i < 0 || pd2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            yv1Var.G0.g1(i, i2);
        }
    }

    @Override // id2
    public final void S1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new dm2(str2, str, false), 0, spannableString.length(), 33);
        nm.g(spannableString);
        v41.b0(this.a).i(fj6.M0(2131751945, null)).j();
    }

    @Override // id2
    public final void T0(pd2 pd2Var, float f, float f2) {
        this.a.f6(pd2Var, true, false, f, f2, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // id2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean T1(long j) {
        dxb P0;
        yv1 yv1Var = this.a;
        bxb bxbVar = yv1Var.e;
        if (bxbVar != null && !qe2.V(bxbVar)) {
            mk7 messagesController = yv1Var.getMessagesController();
            long j2 = yv1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            sp6 sp6Var = (sp6) messagesController.v1.f(j2);
            if (sp6Var == null && (P0 = messagesController.P0(j2)) != null && P0.participants != null) {
                for (int i = 0; i < P0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = P0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) sp6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x04f3, code lost:
    
        if (r12.paid_reactions_available == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x04f9, code lost:
    
        if (r10.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0534, code lost:
    
        if (r6.f != null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x053c, code lost:
    
        if (qe2.p0(r6.e) == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x0542, code lost:
    
        if (r10.isEmpty() != false) goto L159;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x06c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0829 A[LOOP:2: B:228:0x0827->B:229:0x0829, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0935  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04c3  */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v42 */
    @Override // id2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        gvc gvcVar2;
        final int i;
        evc evcVar;
        nre nreVar;
        nre nreVar2;
        boolean z;
        String str;
        gvc gvcVar3;
        yv1 yv1Var;
        nre nreVar3;
        dc7 dc7Var;
        boolean z2;
        ule uleVar;
        boolean z3;
        boolean z4;
        boolean z5;
        h16 h16Var;
        dc7 dc7Var2;
        ArrayList arrayList;
        yv1 yv1Var2;
        nre nreVar4;
        sm1 sm1Var;
        ArrayList arrayList2;
        boolean z6;
        kn0 kn0Var;
        pre preVar;
        ule uleVar2;
        int size;
        int i2;
        ViewGroup viewGroup;
        pre preVar2;
        boolean z7;
        k2d k2dVar;
        k2d k2dVar2;
        l2d l2dVar;
        dxb dxbVar;
        String str2;
        boolean z8;
        final byte b;
        String str3;
        Calendar calendar;
        int i3;
        int i4;
        final yv1 yv1Var3 = this.a;
        if (yv1Var3.getParentActivity() != null && yv1Var3.getParentActivity() != null) {
            an5 an5Var = yv1Var3.Q1;
            if (an5Var != null && an5Var.c0) {
                an5Var.f(true);
            }
            bu1 bu1Var = yv1Var3.U1;
            if (bu1Var != null && bu1Var.c0) {
                bu1Var.f(true);
            }
            dc7 primaryMessageObject = pd2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia r1 = dc7.r1(primaryMessageObject);
            if (primaryMessageObject != null && (r1 instanceof TLRPC.TL_messageMediaToDo)) {
                yv1Var3.A5 = primaryMessageObject;
                yv1Var3.B5 = null;
                final pre preVar3 = new pre(yv1Var3.getParentActivity(), yv1Var3.getResourceProvider());
                final int i5 = gvcVar.id;
                preVar3.O = pd2Var;
                preVar3.S = i5;
                dc7 messageObject = pd2Var.getMessageObject();
                preVar3.K = messageObject;
                preVar3.L = messageObject != null && messageObject.c4();
                pd2 pd2Var2 = preVar3.O;
                nre nreVar5 = preVar3.c;
                if (pd2Var2 != null) {
                    preVar3.P = yv1Var3.Y9 - nm.M(4.0f);
                    preVar3.Q = pd2Var.h;
                    if (pd2Var.getParent() instanceof View) {
                        View view = (View) pd2Var.getParent();
                        preVar3.P = view.getY() + preVar3.P;
                        preVar3.Q = view.getY() + preVar3.Q;
                    }
                    int width = preVar3.O.getWidth();
                    int height = preVar3.O.getHeight();
                    preVar3.O.getHeight();
                    ore oreVar = new ore(preVar3, preVar3.getContext(), t9f.w0, preVar3.O.getResourcesProvider(), i5, width, height);
                    preVar3.M = oreVar;
                    preVar3.O.t0(oreVar);
                    preVar3.M.u0(preVar3.O);
                    preVar3.M.setDelegate(new hj8((Object) preVar3, (byte) 27));
                    ore oreVar2 = preVar3.M;
                    dc7 dc7Var3 = preVar3.K;
                    xb7 currentMessagesGroup = preVar3.O.getCurrentMessagesGroup();
                    pd2 pd2Var3 = preVar3.O;
                    oreVar2.P3(dc7Var3, currentMessagesGroup, pd2Var3.I, pd2Var3.H, pd2Var3.J, false);
                    nreVar5.addView(preVar3.M, new FrameLayout.LayoutParams(preVar3.O.getWidth(), height, 51));
                    ms8 ms8Var = new ms8(preVar3.getContext(), t9f.w0, preVar3.O.getResourcesProvider(), width, height, (byte) 1);
                    preVar3.N = ms8Var;
                    preVar3.O.v0(ms8Var);
                    preVar3.O.t0(preVar3.N);
                    preVar3.N.u0(preVar3.O);
                    preVar3.N.setDelegate(new ll2((byte) 29));
                    ms8 ms8Var2 = preVar3.N;
                    dc7 dc7Var4 = preVar3.K;
                    xb7 currentMessagesGroup2 = preVar3.O.getCurrentMessagesGroup();
                    pd2 pd2Var4 = preVar3.O;
                    ms8Var2.P3(dc7Var4, currentMessagesGroup2, pd2Var4.I, pd2Var4.H, pd2Var4.J, false);
                    nreVar5.addView(preVar3.N, new FrameLayout.LayoutParams(preVar3.O.getWidth(), height, 51));
                }
                os1 os1Var = preVar3.e;
                os1Var.bringToFront();
                nre nreVar6 = preVar3.d;
                nreVar6.bringToFront();
                preVar3.h.bringToFront();
                os1Var.w(false);
                ule uleVar3 = preVar3.a;
                h16 I = h16.I(nreVar5, uleVar3, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) dc7.r1(preVar3.K);
                int i6 = 0;
                while (true) {
                    if (i6 >= tL_messageMediaToDo.todo.list.size()) {
                        gvcVar2 = null;
                        i = -1;
                        break;
                    }
                    if (tL_messageMediaToDo.todo.list.get(i6).id == i5) {
                        gvcVar2 = tL_messageMediaToDo.todo.list.get(i6);
                        i = i6;
                        break;
                    }
                    i6++;
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= tL_messageMediaToDo.completions.size()) {
                        evcVar = null;
                        break;
                    }
                    if (tL_messageMediaToDo.completions.get(i7).id == i5) {
                        evcVar = tL_messageMediaToDo.completions.get(i7);
                        break;
                    }
                    i7++;
                }
                if (!preVar3.K.q()) {
                    nreVar = nreVar5;
                    nreVar2 = nreVar6;
                    z = false;
                    str = null;
                } else if (evcVar != null) {
                    nreVar2 = nreVar6;
                    long j = evcVar.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        i3 = calendar.get(6);
                        i4 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        nreVar = nreVar5;
                    } catch (Exception e) {
                        e = e;
                        nreVar = nreVar5;
                    }
                    try {
                        int i8 = calendar.get(6);
                        int i9 = calendar.get(1);
                        str3 = (i8 == i3 && i4 == i9) ? fj6.a0(null, null, 2131743494, fj6.D0().o0().format(new Date(j))) : (i8 + 1 == i3 && i4 == i9) ? fj6.a0(null, null, 2131743493, fj6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? fj6.a0(null, null, 2131743495, fj6.D0().p0().format(new Date(j)), fj6.D0().o0().format(new Date(j))) : fj6.a0(null, null, 2131743495, fj6.D0().B0().format(new Date(j)), fj6.D0().o0().format(new Date(j)));
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        ug4.g(e, true);
                        str3 = "LOC_ERR";
                        I.p(14, -1, str3);
                        I.k();
                        str = null;
                        z = false;
                        I.b(R.drawable.msg_cancel, fj6.M0(2131743465, null), new Runnable() { // from class: kre
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i10 = i5;
                                yv1 yv1Var4 = yv1Var3;
                                pre preVar4 = preVar3;
                                switch (b2) {
                                    case 0:
                                        as8 as8Var = new as8(yv1Var4);
                                        as8Var.A0(dc7.r1(preVar4.K), false, i10);
                                        as8Var.i0 = new hv9(preVar4, yv1Var4, (byte) 19);
                                        yv1Var4.presentFragment(as8Var);
                                        preVar4.b(false);
                                        break;
                                    case 1:
                                        if (yv1Var4.f8()) {
                                            Toast.makeText(preVar4.getContext(), fj6.M0(2131748099, null), 1).show();
                                        } else {
                                            ore oreVar3 = preVar4.M;
                                            oreVar3.k4(oreVar3.l2(i10), false);
                                        }
                                        preVar4.b(true);
                                        break;
                                    default:
                                        if (yv1Var4.f8()) {
                                            Toast.makeText(preVar4.getContext(), fj6.M0(2131748099, null), 1).show();
                                        } else {
                                            ore oreVar4 = preVar4.M;
                                            oreVar4.k4(oreVar4.l2(i10), false);
                                        }
                                        preVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        gvcVar3 = gvcVar2;
                        final ?? r12 = z;
                        if (gvcVar3 != null) {
                        }
                        if (preVar3.K.u(yv1Var3.e)) {
                        }
                        yv1Var = yv1Var3;
                        nreVar3 = nreVar;
                        I.W(yle.q1(0.06f, yle.u0(yle.y8, uleVar3)));
                        nn0 k = awg.k(uleVar3);
                        kn0 kn0Var2 = preVar3.J;
                        I.T(kn0Var2, k, r12);
                        I.b0();
                        ViewGroup viewGroup2 = I.H;
                        preVar3.U = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        preVar3.U.setPivotY(0.0f);
                        nre nreVar7 = nreVar2;
                        nreVar7.addView(preVar3.U, euh.e(-2, -2, 51));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        yv1Var.Q6(primaryMessageObject, arrayList3, arrayList4, arrayList5);
                        sm1 sm1Var2 = new sm1(yv1Var, (byte) 11);
                        dc7Var = preVar3.K;
                        ArrayList arrayList6 = yv1Var.getMediaDataController().n;
                        if (yv1Var.C()) {
                        }
                        if (dc7Var.y3()) {
                        }
                        boolean z9 = z3;
                        if (!z2) {
                        }
                        if (yv1Var.e != null) {
                        }
                        if (!z2) {
                        }
                        z5 = false;
                        k2d k2dVar3 = yv1Var.f;
                        if (k2dVar3 == null) {
                        }
                        h16 J = h16.J(nreVar3, yv1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList3.size();
                        while (i2 < size) {
                        }
                        h16Var.W(yle.q1(0.06f, yle.u0(yle.y8, uleVar2)));
                        h16Var.T(kn0Var, awg.k(uleVar2), false);
                        h16Var.b0();
                        ViewGroup viewGroup3 = h16Var.H;
                        preVar.W = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        preVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup4 = nreVar4;
                        viewGroup4.addView(preVar.W, euh.e(-2, -2, 51));
                        viewGroup = preVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        preVar2.e();
                        preVar2.g0 = new vu1(this, (byte) 6);
                        preVar2.show();
                        return z7;
                    }
                    I.p(14, -1, str3);
                    I.k();
                    str = null;
                    z = false;
                    I.b(R.drawable.msg_cancel, fj6.M0(2131743465, null), new Runnable() { // from class: kre
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            int i10 = i5;
                            yv1 yv1Var4 = yv1Var3;
                            pre preVar4 = preVar3;
                            switch (b2) {
                                case 0:
                                    as8 as8Var = new as8(yv1Var4);
                                    as8Var.A0(dc7.r1(preVar4.K), false, i10);
                                    as8Var.i0 = new hv9(preVar4, yv1Var4, (byte) 19);
                                    yv1Var4.presentFragment(as8Var);
                                    preVar4.b(false);
                                    break;
                                case 1:
                                    if (yv1Var4.f8()) {
                                        Toast.makeText(preVar4.getContext(), fj6.M0(2131748099, null), 1).show();
                                    } else {
                                        ore oreVar3 = preVar4.M;
                                        oreVar3.k4(oreVar3.l2(i10), false);
                                    }
                                    preVar4.b(true);
                                    break;
                                default:
                                    if (yv1Var4.f8()) {
                                        Toast.makeText(preVar4.getContext(), fj6.M0(2131748099, null), 1).show();
                                    } else {
                                        ore oreVar4 = preVar4.M;
                                        oreVar4.k4(oreVar4.l2(i10), false);
                                    }
                                    preVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    nreVar = nreVar5;
                    nreVar2 = nreVar6;
                    z = false;
                    str = null;
                    final byte b2 = 2;
                    I.b(R.drawable.msg_select, fj6.M0(2131743502, null), new Runnable() { // from class: kre
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            int i10 = i5;
                            yv1 yv1Var4 = yv1Var3;
                            pre preVar4 = preVar3;
                            switch (b22) {
                                case 0:
                                    as8 as8Var = new as8(yv1Var4);
                                    as8Var.A0(dc7.r1(preVar4.K), false, i10);
                                    as8Var.i0 = new hv9(preVar4, yv1Var4, (byte) 19);
                                    yv1Var4.presentFragment(as8Var);
                                    preVar4.b(false);
                                    break;
                                case 1:
                                    if (yv1Var4.f8()) {
                                        Toast.makeText(preVar4.getContext(), fj6.M0(2131748099, null), 1).show();
                                    } else {
                                        ore oreVar3 = preVar4.M;
                                        oreVar3.k4(oreVar3.l2(i10), false);
                                    }
                                    preVar4.b(true);
                                    break;
                                default:
                                    if (yv1Var4.f8()) {
                                        Toast.makeText(preVar4.getContext(), fj6.M0(2131748099, null), 1).show();
                                    } else {
                                        ore oreVar4 = preVar4.M;
                                        oreVar4.k4(oreVar4.l2(i10), false);
                                    }
                                    preVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                gvcVar3 = gvcVar2;
                final ?? r122 = z;
                if (gvcVar3 != null) {
                    I.b(R.drawable.menu_reply, fj6.M0(2131743486, str), new bfb((Object) preVar3, (Object) yv1Var3, (Object) gvcVar3, (byte) 17), z);
                    if (dc7.E0(preVar3.K.k) < 0) {
                        mk7 w1 = mk7.w1(preVar3.K.K1);
                        String q = gj3.q(w1.f2(dc7.E0(preVar3.K.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-dc7.E0(preVar3.K.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(preVar3.K.j1());
                        sb.append("?task=");
                        sb.append(gvcVar3.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z8 = false;
                        I.b(R.drawable.msg_link, fj6.M0(2131751685, null), new lne((Object) preVar3, (Object) sb2, (byte) 5), false);
                    } else {
                        str2 = null;
                        z8 = false;
                    }
                    I.b(R.drawable.msg_copy, fj6.M0(2131751690, str2), new lne((Object) preVar3, (Object) gvcVar3, (byte) 6), z8);
                    r122 = z8;
                }
                if (preVar3.K.u(yv1Var3.e)) {
                    I.b(R.drawable.msg_edit, fj6.M0(2131743489, null), new Runnable() { // from class: kre
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = r122;
                            int i10 = i;
                            yv1 yv1Var4 = yv1Var3;
                            pre preVar4 = preVar3;
                            switch (b22) {
                                case 0:
                                    as8 as8Var = new as8(yv1Var4);
                                    as8Var.A0(dc7.r1(preVar4.K), false, i10);
                                    as8Var.i0 = new hv9(preVar4, yv1Var4, (byte) 19);
                                    yv1Var4.presentFragment(as8Var);
                                    preVar4.b(false);
                                    break;
                                case 1:
                                    if (yv1Var4.f8()) {
                                        Toast.makeText(preVar4.getContext(), fj6.M0(2131748099, null), 1).show();
                                    } else {
                                        ore oreVar3 = preVar4.M;
                                        oreVar3.k4(oreVar3.l2(i10), false);
                                    }
                                    preVar4.b(true);
                                    break;
                                default:
                                    if (yv1Var4.f8()) {
                                        Toast.makeText(preVar4.getContext(), fj6.M0(2131748099, null), 1).show();
                                    } else {
                                        ore oreVar4 = preVar4.M;
                                        oreVar4.k4(oreVar4.l2(i10), false);
                                    }
                                    preVar4.b(true);
                                    break;
                            }
                        }
                    }, r122);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        yv1Var = yv1Var3;
                        nreVar3 = nreVar;
                        I.b(R.drawable.msg_delete, fj6.M0(2131743490, null), new xma((Object) preVar3, (Object) tL_messageMediaToDo, i5, (Object) yv1Var, (byte) 16), r122);
                        I.W(yle.q1(0.06f, yle.u0(yle.y8, uleVar3)));
                        nn0 k2 = awg.k(uleVar3);
                        kn0 kn0Var22 = preVar3.J;
                        I.T(kn0Var22, k2, r122);
                        I.b0();
                        ViewGroup viewGroup22 = I.H;
                        preVar3.U = viewGroup22;
                        viewGroup22.setPivotX(0.0f);
                        preVar3.U.setPivotY(0.0f);
                        nre nreVar72 = nreVar2;
                        nreVar72.addView(preVar3.U, euh.e(-2, -2, 51));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        yv1Var.Q6(primaryMessageObject, arrayList32, arrayList42, arrayList52);
                        sm1 sm1Var22 = new sm1(yv1Var, (byte) 11);
                        dc7Var = preVar3.K;
                        ArrayList arrayList62 = yv1Var.getMediaDataController().n;
                        z2 = yv1Var.C() && !yv1Var.f8() && yv1Var.f == null && dc7Var.H2() && !((qe2.T(yv1Var.e) && !yv1Var.e.megagroup) || qe2.p0(yv1Var.e) || arrayList62.isEmpty() || !dc7Var.k.reactions.can_see_list || dc7Var.y4());
                        if (dc7Var.y3()) {
                            uleVar = uleVar3;
                            dxb P0 = yv1Var.getMessagesController().P0(-dc7Var.d1());
                            if (P0 != null) {
                                if (!yv1Var.C()) {
                                    if (yv1Var.k4 != 5) {
                                        if (!yv1Var.f8()) {
                                            if (dc7Var.q4()) {
                                                if (P0.available_reactions instanceof azb) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        } else {
                            uleVar = uleVar3;
                            if (!dc7Var.y4() && yv1Var.k4 != 5 && !yv1Var.C() && !yv1Var.f8() && dc7Var.q4()) {
                                if ((r12 = yv1Var.y8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        boolean z92 = z3;
                        z4 = (!z2 || yv1Var.f8() || yv1Var.e == null || !dc7Var.c4() || !dc7Var.D4() || dc7Var.m3() || dc7Var.B4() || dc7Var.A4() || dc7Var.k.media_unread || dc7Var.T4() || ConnectionsManager.getInstance(yv1Var.getCurrentAccount()).getCurrentTime() - dc7Var.k.date >= yv1Var.getMessagesController().r4.g1.f() || (!qe2.n0(yv1Var.e) && qe2.T(yv1Var.e)) || (dxbVar = yv1Var.y8) == null || dxbVar.participants_count > yv1Var.getMessagesController().r4.f1.f() || (dc7Var.k.action instanceof uec) || yv1Var.k4 == 3 || !dc7Var.z() || qe2.p0(yv1Var.e)) ? false : true;
                        if (yv1Var.e != null && !dc7Var.b4() && qe2.p0(yv1Var.e) && qe2.A(yv1Var.getCurrentAccount(), yv1Var.e, 24)) {
                            long j2 = yv1Var.e.linked_monoforum_id;
                            dc7Var.d1();
                        }
                        if (!z2 && yv1Var.e == null && yv1Var.h == null && (k2dVar = yv1Var.f) != null && !faf.D(k2dVar) && !faf.B(yv1Var.f) && !faf.u(yv1Var.f)) {
                            k2dVar2 = yv1Var.f;
                            if (!k2dVar2.bot && !faf.C(k2dVar2.id) && (((l2dVar = yv1Var.z8) == null || !l2dVar.read_dates_private) && !yv1Var.f8() && dc7Var.c4() && dc7Var.D4() && !dc7Var.m3() && !dc7Var.B4() && !dc7Var.A4() && !dc7Var.k.media_unread && !dc7Var.T4() && yv1Var.getConnectionsManager().getCurrentTime() - dc7Var.k.date < yv1Var.getMessagesController().r4.h1.f() && !(dc7Var.k.action instanceof uec))) {
                                z5 = true;
                                k2d k2dVar32 = yv1Var.f;
                                boolean z10 = ((k2dVar32 == null && (faf.B(k2dVar32) || faf.u(yv1Var.f))) || yv1Var.f8() || !dc7Var.l3() || (dc7Var.k.action instanceof uec)) ? false : true;
                                h16 J2 = h16.J(nreVar3, yv1Var.getResourceProvider(), null, !z2 || z4);
                                if (z4) {
                                    kd7 kd7Var = new kd7(preVar3.getContext(), yv1Var.getCurrentAccount(), dc7Var, yv1Var.e);
                                    FrameLayout frameLayout = new FrameLayout(preVar3.getContext());
                                    frameLayout.addView(kd7Var, euh.c(36.0f, -1));
                                    h16 M = J2.M();
                                    a8 a8Var = new a8(0, preVar3.a, preVar3.getContext(), true, false);
                                    a8Var.setItemHeight(44);
                                    a8Var.k(fj6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                                    a8Var.getTextView().setPadding(fj6.a0 ? 0 : nm.M(40.0f), 0, fj6.a0 ? nm.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout2 = new FrameLayout(preVar3.getContext());
                                    LinearLayout linearLayout = new LinearLayout(preVar3.getContext());
                                    ule uleVar4 = uleVar;
                                    ane.h(yle.A8, uleVar4, linearLayout);
                                    linearLayout.setOrientation(1);
                                    yv1Var2 = yv1Var;
                                    ch9 a = kd7Var.a();
                                    frameLayout2.addView(a8Var);
                                    linearLayout.addView(frameLayout2);
                                    linearLayout.addView(new j8(preVar3.getContext(), uleVar4), euh.o(-1, 8));
                                    frameLayout2.setOnClickListener(new is8(J2, (byte) 1));
                                    dc7Var2 = dc7Var;
                                    sm1Var = sm1Var22;
                                    z6 = z92;
                                    kn0Var = kn0Var22;
                                    nreVar4 = nreVar72;
                                    arrayList = arrayList42;
                                    js8 js8Var = new js8(preVar3, kd7Var, yv1Var2, a, linearLayout, J2, M, (byte) 1);
                                    h16Var = J2;
                                    preVar = preVar3;
                                    kd7Var.setOnClickListener(js8Var);
                                    linearLayout.addView(a, euh.o(-1, -2));
                                    M.q(linearLayout);
                                    h16Var.q(frameLayout);
                                    h16Var.k();
                                    arrayList2 = arrayList52;
                                    uleVar2 = uleVar4;
                                } else {
                                    h16Var = J2;
                                    dc7Var2 = dc7Var;
                                    arrayList = arrayList42;
                                    yv1Var2 = yv1Var;
                                    nreVar4 = nreVar72;
                                    sm1Var = sm1Var22;
                                    arrayList2 = arrayList52;
                                    z6 = z92;
                                    kn0Var = kn0Var22;
                                    preVar = preVar3;
                                    uleVar2 = uleVar;
                                    if (z5) {
                                        h16Var.r(new ed7(preVar.getContext(), 0, dc7Var2, new jre(preVar, (byte) 0), preVar.a), euh.o(-1, 36));
                                        h16Var.k();
                                    } else if (z10) {
                                        h16Var.r(new ed7(preVar.getContext(), 1, dc7Var2, new jre(preVar, (byte) 2), preVar.a), euh.o(-1, 36));
                                        h16Var.k();
                                    }
                                }
                                size = arrayList32.size();
                                for (i2 = 0; i2 < size; i2++) {
                                    h16Var.b(((Integer) arrayList32.get(i2)).intValue(), (CharSequence) arrayList.get(i2), new mre((Object) preVar, (Object) sm1Var, ((Integer) arrayList2.get(i2)).intValue(), (byte) 0), false);
                                }
                                h16Var.W(yle.q1(0.06f, yle.u0(yle.y8, uleVar2)));
                                h16Var.T(kn0Var, awg.k(uleVar2), false);
                                h16Var.b0();
                                ViewGroup viewGroup32 = h16Var.H;
                                preVar.W = viewGroup32;
                                viewGroup32.setPivotX(0.0f);
                                preVar.W.setPivotY(0.0f);
                                ViewGroup viewGroup42 = nreVar4;
                                viewGroup42.addView(preVar.W, euh.e(-2, -2, 51));
                                viewGroup = preVar.W;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new tlb((Object) preVar, (byte) 10));
                                    preVar.W.setOnTouchListener(new b7(preVar, (byte) 16));
                                }
                                if (z6) {
                                    yv1 yv1Var4 = yv1Var2;
                                    ne9 ne9Var = new ne9((yv1Var2.getUserConfig().e() > yv1Var2.a() ? 1 : (yv1Var2.getUserConfig().e() == yv1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, yv1Var2.getCurrentAccount(), preVar.a, preVar.getContext(), yv1Var4);
                                    ne9Var.a = true;
                                    ne9Var.setPadding(nm.M(4.0f) + (fj6.a0 ? 0 : 24), nm.M(4.0f), nm.M(4.0f) + (fj6.a0 ? 24 : 0), nm.M(22.0f));
                                    preVar2 = preVar;
                                    dc7 dc7Var5 = dc7Var2;
                                    ne9Var.setDelegate(new zia(preVar2, yv1Var4, dc7Var5, ne9Var, false, (byte) 19));
                                    preVar2.T = ne9Var;
                                    viewGroup42.addView(ne9Var, euh.e(-2, (int) ((ne9Var.getTopOffset() / nm.p) + 52.0f + 22.0f), 51));
                                    z7 = true;
                                    ne9Var.m(dc7Var5, yv1Var4.y8, true);
                                    preVar2.T.setTransitionProgress(1.0f);
                                } else {
                                    preVar2 = preVar;
                                    z7 = true;
                                }
                                preVar2.e();
                                preVar2.g0 = new vu1(this, (byte) 6);
                                preVar2.show();
                                return z7;
                            }
                        }
                        z5 = false;
                        k2d k2dVar322 = yv1Var.f;
                        if (k2dVar322 == null) {
                        }
                        h16 J22 = h16.J(nreVar3, yv1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList32.size();
                        while (i2 < size) {
                        }
                        h16Var.W(yle.q1(0.06f, yle.u0(yle.y8, uleVar2)));
                        h16Var.T(kn0Var, awg.k(uleVar2), false);
                        h16Var.b0();
                        ViewGroup viewGroup322 = h16Var.H;
                        preVar.W = viewGroup322;
                        viewGroup322.setPivotX(0.0f);
                        preVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup422 = nreVar4;
                        viewGroup422.addView(preVar.W, euh.e(-2, -2, 51));
                        viewGroup = preVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        preVar2.e();
                        preVar2.g0 = new vu1(this, (byte) 6);
                        preVar2.show();
                        return z7;
                    }
                }
                yv1Var = yv1Var3;
                nreVar3 = nreVar;
                I.W(yle.q1(0.06f, yle.u0(yle.y8, uleVar3)));
                nn0 k22 = awg.k(uleVar3);
                kn0 kn0Var222 = preVar3.J;
                I.T(kn0Var222, k22, r122);
                I.b0();
                ViewGroup viewGroup222 = I.H;
                preVar3.U = viewGroup222;
                viewGroup222.setPivotX(0.0f);
                preVar3.U.setPivotY(0.0f);
                nre nreVar722 = nreVar2;
                nreVar722.addView(preVar3.U, euh.e(-2, -2, 51));
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                yv1Var.Q6(primaryMessageObject, arrayList322, arrayList422, arrayList522);
                sm1 sm1Var222 = new sm1(yv1Var, (byte) 11);
                dc7Var = preVar3.K;
                ArrayList arrayList622 = yv1Var.getMediaDataController().n;
                if (yv1Var.C()) {
                }
                if (dc7Var.y3()) {
                }
                boolean z922 = z3;
                if (!z2) {
                }
                if (yv1Var.e != null) {
                    long j22 = yv1Var.e.linked_monoforum_id;
                    dc7Var.d1();
                }
                if (!z2) {
                    k2dVar2 = yv1Var.f;
                    if (!k2dVar2.bot) {
                        z5 = true;
                        k2d k2dVar3222 = yv1Var.f;
                        if (k2dVar3222 == null) {
                        }
                        h16 J222 = h16.J(nreVar3, yv1Var.getResourceProvider(), null, !z2 || z4);
                        if (z4) {
                        }
                        size = arrayList322.size();
                        while (i2 < size) {
                        }
                        h16Var.W(yle.q1(0.06f, yle.u0(yle.y8, uleVar2)));
                        h16Var.T(kn0Var, awg.k(uleVar2), false);
                        h16Var.b0();
                        ViewGroup viewGroup3222 = h16Var.H;
                        preVar.W = viewGroup3222;
                        viewGroup3222.setPivotX(0.0f);
                        preVar.W.setPivotY(0.0f);
                        ViewGroup viewGroup4222 = nreVar4;
                        viewGroup4222.addView(preVar.W, euh.e(-2, -2, 51));
                        viewGroup = preVar.W;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z6) {
                        }
                        preVar2.e();
                        preVar2.g0 = new vu1(this, (byte) 6);
                        preVar2.show();
                        return z7;
                    }
                }
                z5 = false;
                k2d k2dVar32222 = yv1Var.f;
                if (k2dVar32222 == null) {
                }
                h16 J2222 = h16.J(nreVar3, yv1Var.getResourceProvider(), null, !z2 || z4);
                if (z4) {
                }
                size = arrayList322.size();
                while (i2 < size) {
                }
                h16Var.W(yle.q1(0.06f, yle.u0(yle.y8, uleVar2)));
                h16Var.T(kn0Var, awg.k(uleVar2), false);
                h16Var.b0();
                ViewGroup viewGroup32222 = h16Var.H;
                preVar.W = viewGroup32222;
                viewGroup32222.setPivotX(0.0f);
                preVar.W.setPivotY(0.0f);
                ViewGroup viewGroup42222 = nreVar4;
                viewGroup42222.addView(preVar.W, euh.e(-2, -2, 51));
                viewGroup = preVar.W;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z6) {
                }
                preVar2.e();
                preVar2.g0 = new vu1(this, (byte) 6);
                preVar2.show();
                return z7;
            }
        }
        return false;
    }

    @Override // id2
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
        int i;
        int i2;
        au5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        yv1 yv1Var = this.a;
        if (!isEmpty) {
            f21.u(yv1Var.getParentActivity(), "https://" + yv1Var.getMessagesController().S2 + "/nft/" + str);
            return;
        }
        i = ((e) yv1Var).currentAccount;
        pv8 pv8Var = new pv8(yv1Var, i, k2dVar, null, null, yv1Var.Na);
        pd2Var.getLocationOnScreen(new int[2]);
        pv8Var.p2 = pd2Var.getNameStatusX();
        pv8Var.q2 = pd2Var.getNameStatusY();
        pv8Var.t2 = pd2Var.getScaleX();
        pv8Var.r2 = pd2Var.getLeft();
        pv8Var.s2 = pd2Var.getTop();
        pv8Var.u2 = pd2Var;
        int f = faf.f(k2dVar);
        if (f < 7) {
            pv8Var.o2 = Integer.valueOf(yv1Var.getThemedColor(yle.l8[f]));
        } else {
            i2 = ((e) yv1Var).currentAccount;
            l01 l01Var = mk7.w1(i2).K3;
            ck7 g = l01Var != null ? l01Var.g(f) : null;
            pv8Var.o2 = g != null ? Integer.valueOf(g.f()) : null;
        }
        an anVar = pd2Var.cb;
        if (anVar != null && (anVar.f[0] instanceof cn)) {
            pv8Var.t2 *= 0.95f;
            if (document != null) {
                cg0 cg0Var = new cg0(yv1Var.getParentActivity());
                tqb d = bt3.d(document.thumbs, yle.g6, 0.2f, false);
                TLRPC.PhotoSize y = pg4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = au5.b(document);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d != null && dc7.W2(document, false)) {
                        d.d = 512;
                        d.e = 512;
                    }
                    b = au5.b(document);
                    str2 = "160_160";
                }
                au5 au5Var = b;
                String str3 = str2;
                cg0Var.setLayerNum(7);
                cg0Var.setRoundRadius(nm.M(4.0f));
                cg0Var.k(au5Var, str3, au5.c(y, document), "140_140", d, document);
                if (dc7.P4(document)) {
                    Integer num = pv8Var.o2;
                    cg0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : yv1Var.getThemedColor(yle.p6), PorterDuff.Mode.SRC_IN));
                    pv8Var.w2 = dc7.n1(document);
                } else {
                    pv8Var.w2 = dc7.n1(document);
                }
                pv8Var.v2 = cg0Var;
                pv8Var.y2 = true;
            }
        }
        yv1Var.showDialog(pv8Var);
    }

    @Override // id2
    public final void V1(pd2 pd2Var) {
        dc7 messageObject = pd2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.o6();
        messageObject.M1 = true;
        pd2Var.P1();
        pd2Var.requestLayout();
        this.a.H0.M(messageObject, false, false);
    }

    @Override // id2
    public final void W(int i) {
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
                pt1 pt1Var = yv1Var.S3;
                if (pt1Var != null) {
                    pt1Var.l(0L, 84, null, new vu1(this, b3));
                    yv1Var.S3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = fj6.x(yv1Var.getMessagesController().N3, true);
                if (yv1Var.getMessagesController().N3 > 0) {
                    i3 = ((e) yv1Var).currentAccount;
                    X2 = nm.X2(fj6.G(a1f.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) yv1Var).currentAccount;
                    X2 = nm.X2(fj6.G(a1f.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                v41.b0(yv1Var).G(R.raw.transcribe, 6, X2).k(true);
                yv1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = fj6.x(yv1Var.getMessagesController().N3, true);
                v41 b0 = v41.b0(yv1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) nm.X2(fj6.G(yv1Var.getMessagesController().M3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? nm.S2(fj6.M0(2131743383, null), -1, 0, new vu1(this, b2), null) : yv1Var.getMessagesController().N3 <= 0 ? "" : nm.S2(fj6.a0(null, null, 2131743382, x2), -1, 0, new vu1(this, b), null));
                b0.getClass();
                v31 v31Var = new v31(b0.X(), b0.c);
                v31Var.g(R.raw.transcribe, 36, 36, new String[0]);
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
                v31Var.b.setText(append);
                v31Var.b.setSingleLine(false);
                v31Var.b.setMaxLines(6);
                b0.b(v31Var, 7000).k(true);
                oy0.H.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // id2
    public final String W0(pd2 pd2Var) {
        yv1 yv1Var;
        int i;
        if (pd2Var.getMessageObject() == null || (i = (yv1Var = this.a).Gc) == 0 || i != pd2Var.getMessageObject().j1() || yv1Var.Hc != 3) {
            return null;
        }
        return yv1Var.Jc;
    }

    @Override // id2
    public final void W1(pd2 pd2Var, k2d k2dVar, float f, float f2) {
        a aVar;
        yv1 yv1Var = this.a;
        aVar = ((e) yv1Var).actionBar;
        boolean z = true;
        if (aVar.D() || yv1Var.m8()) {
            yv1Var.cb(pd2Var, f, f2, true);
            return;
        }
        if (pd2Var != null && pd2Var.getMessageObject() != null && pd2Var.getMessageObject().E4()) {
            x1(pd2Var, 10);
            return;
        }
        if (!qe2.c0(yv1Var.e) && !yv1Var.u8()) {
            z = false;
        }
        k(k2dVar, z);
    }

    @Override // id2
    public final boolean X() {
        return this.a.k4 == 0;
    }

    @Override // id2
    public final boolean X1(dc7 dc7Var) {
        return !this.a.s.containsKey(dc7Var);
    }

    @Override // id2
    public final CharacterStyle Y(pd2 pd2Var) {
        yv1 yv1Var;
        int i;
        if (pd2Var.getMessageObject() == null || (i = (yv1Var = this.a).Gc) == 0 || i != pd2Var.getMessageObject().j1() || yv1Var.Hc != 1) {
            return null;
        }
        return yv1Var.Ic;
    }

    @Override // id2
    public final void Y0(pd2 pd2Var) {
        if (pd2Var.getMessageObject().M3()) {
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
            an5 D4 = yv1Var.D4(250.0f, 3, indexOfChild + 1, false);
            yv1Var.N2 = D4;
            D4.v(fj6.M0(2131748971, null));
        }
        dc7 messageObject = pd2Var.getMessageObject();
        if (messageObject != null) {
            k2d currentUser = pd2Var.getCurrentUser();
            float compactForwardHintTop = pd2Var.getCompactForwardHintTop();
            if (Float.isNaN(compactForwardHintTop)) {
                if (currentUser == null || currentUser.id != 0) {
                    compactForwardHintTop = nm.M(22.0f);
                    if (!messageObject.c4() && pd2Var.R9 && pd2Var.C9 != null) {
                        compactForwardHintTop += nm.M(20.0f);
                    }
                } else {
                    compactForwardHintTop = (pd2Var.getMeasuredHeight() - Math.max(0, pd2Var.getBottom() - ((View) pd2Var.getParent()).getMeasuredHeight())) - nm.M(50.0f);
                }
            }
            if (yv1Var.F7(pd2Var, compactForwardHintTop) > nm.M(80.0f)) {
                yv1Var.N2.z(yv1Var.E7(pd2Var, pd2Var.getForwardNameCenterX()), yv1Var.F7(pd2Var, compactForwardHintTop) - nm.M(4.0f), true);
            }
        }
    }

    @Override // id2
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        yv1 yv1Var = this.a;
        yv1Var.getSendMessagesHelper().m0(true, pd2Var.getMessageObject(), keyboardInlineButton, null, null, yv1Var);
    }

    @Override // id2
    public final boolean Z1(pd2 pd2Var) {
        dc7 messageObject = pd2Var == null ? null : pd2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        yv1 yv1Var = this.a;
        return (yv1Var.k4 == 1 || yv1Var.i8() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    public final void a(bxb bxbVar) {
        SpannableStringBuilder spannableStringBuilder;
        yv1 yv1Var = this.a;
        ts1 ts1Var = yv1Var.e0;
        if (ts1Var != null) {
            CharSequence fieldText = ts1Var.getFieldText();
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
            String K = qe2.K(bxbVar, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                yv1Var.e0.setFieldText(spannableStringBuilder);
                nm.i3(new vu1(this, (byte) 8), 200L);
            }
        }
    }

    @Override // id2
    public final boolean a0() {
        boolean z;
        yv1 yv1Var = this.a;
        if (yv1Var.m8()) {
            return false;
        }
        z = ((e) yv1Var).inPreviewMode;
        return !z;
    }

    @Override // id2
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        dc7 messageObject;
        TLRPC.Message message;
        qoc qocVar;
        if (pd2Var != null && pageBlock != null) {
            yv1 yv1Var = this.a;
            if (yv1Var.getParentActivity() != null && (messageObject = pd2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (qocVar = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    tt9 tt9Var = (tt9) arrayList2.get(i);
                    if (tt9Var instanceof gu9) {
                        arrayList.add(((gu9) tt9Var).w0);
                    } else if (tt9Var instanceof su9) {
                        arrayList.add(((su9) tt9Var).w0);
                    } else if (tt9Var instanceof yt9) {
                        ArrayList arrayList3 = ((yt9) tt9Var).d0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((nt9) obj).b);
                        }
                    } else if (tt9Var instanceof ku9) {
                        ArrayList arrayList4 = ((ku9) tt9Var).d0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((nt9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.U1(null, yv1Var, null);
                    return s0.n1(null, null, null, null, null, null, null, indexOf, new tu1(yv1Var, arrayList), null, 0L, 0L, 0L, true, new su1(qocVar, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    public final void b(k2d k2dVar) {
        SpannableStringBuilder spannableStringBuilder;
        yv1 yv1Var = this.a;
        ts1 ts1Var = yv1Var.e0;
        if (ts1Var != null) {
            CharSequence fieldText = ts1Var.getFieldText();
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
            String p = faf.p(k2dVar);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(sh4.q(faf.k(k2dVar, false), " "));
                spannableString.setSpan(new c7f(String.valueOf(k2dVar.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            yv1Var.e0.setFieldText(spannableStringBuilder);
            nm.i3(new vu1(this, (byte) 7), 200L);
        }
    }

    @Override // id2
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f, float f2, boolean z) {
        a aVar;
        dc7 messageObject;
        if (bxbVar == null) {
            return;
        }
        yv1 yv1Var = this.a;
        aVar = ((e) yv1Var).actionBar;
        if (aVar.D() || yv1Var.m8()) {
            yv1Var.cb(pd2Var, f, f2, true);
            return;
        }
        if (z || !bxbVar.signature_profiles || (messageObject = pd2Var.getMessageObject()) == null || dc7.E0(messageObject.k) == 1271266957) {
            g(pd2Var, bxbVar, i, z);
        } else {
            yv1Var.Pa(gj3.n(messageObject.k.from_id));
        }
    }

    @Override // id2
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
    @Override // id2
    public final void b2(pd2 pd2Var, float f, float f2) {
        dc7 messageObject = pd2Var.getMessageObject();
        int i = messageObject.D;
        yv1 yv1Var = this.a;
        if (i != 16) {
            yv1Var.f6(pd2Var, true, false, f, f2, messageObject.W3(), false, false);
            return;
        }
        aec aecVar = messageObject.k.action;
        int i2 = 0;
        if (!(aecVar instanceof yec)) {
            k2d k2dVar = yv1Var.f;
            if (k2dVar != null) {
                boolean X4 = messageObject.X4();
                l2d l2dVar = yv1Var.z8;
                if (l2dVar != null && l2dVar.video_calls_available) {
                    i2 = 1;
                }
                ulf.m(k2dVar, X4, i2, yv1Var.getParentActivity(), yv1Var.getMessagesController().c2(yv1Var.f.id), yv1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(yv1Var.a()));
        ArrayList<ukc> arrayList = ((yec) aecVar).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            ukc ukcVar = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(gj3.n(ukcVar)));
        }
        a7c a7cVar = new a7c();
        a7cVar.msg_id = messageObject.j1();
        ze zeVar = new ze(3, null, yv1Var.getParentActivity());
        vae vaeVar = new vae();
        vaeVar.call = a7cVar;
        vaeVar.limit = yv1Var.getMessagesController().r4.O3.f();
        zeVar.setOnCancelListener(new xu0(this, yv1Var.getConnectionsManager().sendRequest(vaeVar, new hp0((Object) this, (Object) zeVar, (Object) hashSet, (Object) a7cVar, (Object) messageObject, (byte) 5)), (byte) 2));
        zeVar.r(600L);
    }

    @Override // id2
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

    @Override // id2
    public final void c0(dc7 dc7Var) {
        if (dc7.Z4(dc7Var.k)) {
            this.a.Pb(dc7Var, true);
        }
    }

    @Override // id2
    public final void c1(pd2 pd2Var) {
        yv1 yv1Var = this.a;
        if (!yv1Var.getMessagesController().l5()) {
            ze zeVar = new ze(3, null, yv1Var.getParentActivity());
            zeVar.r(200L);
            yv1Var.getMessagesController().T0(new xi7(this, zeVar, pd2Var, (byte) 13));
        } else {
            if (pd2Var.getMessageObject() != null) {
                pd2Var.getMessageObject().u2 = Boolean.FALSE;
            }
            pd2Var.e4();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(pd2 pd2Var, TLObject tLObject) {
        bxb bxbVar;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        ule uleVar;
        k2d currentUser = pd2Var.getCurrentUser();
        yv1 yv1Var = this.a;
        yv1Var.getUserConfig().f();
        if (!nm.G1(yv1Var.getParentActivity()) || (bxbVar = yv1Var.e) == null || currentUser == null || qe2.V(bxbVar)) {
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
                uleVar = ((e) yv1Var).resourceProvider;
                phe.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, uleVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (qe2.T(yv1Var.e)) {
                    ttd ttdVar = new ttd();
                    yv1Var.getMessagesController();
                    ttdVar.channel = mk7.k1(yv1Var.e);
                    ttdVar.participant = yv1Var.getMessagesController().n1(currentUser.id);
                    yv1Var.getConnectionsManager().sendRequestTyped(ttdVar, new lc(b), new kg2((Object) this, (Object) pd2Var, (byte) 8));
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
        uleVar = ((e) yv1Var).resourceProvider;
        phe.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, uleVar);
    }

    @Override // id2
    public final void d0(String str) {
        yv1 yv1Var = this.a;
        xs1 xs1Var = yv1Var.h1;
        if (xs1Var == null || xs1Var.getVisibility() != 0) {
            ws1 ws1Var = yv1Var.X;
            if ((ws1Var == null || ws1Var.getVisibility() != 0) && yv1Var.e0 != null && str != null && str.length() > 0) {
                yv1Var.e0.setFieldText("@" + str + " ");
                yv1Var.e0.u1();
            }
        }
    }

    @Override // id2
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.v6(pd2Var, reactionCount, z, f, f2);
    }

    @Override // id2
    public final void d2() {
        this.a.Y7();
    }

    public final void e(pd2 pd2Var, boolean z, boolean z2, boolean z3) {
        dc7 primaryMessageObject;
        int i;
        int i2;
        hs1 hs1Var;
        if (pd2Var == null || (primaryMessageObject = pd2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        yv1 yv1Var = this.a;
        es1 es1Var = yv1Var.E0;
        if (es1Var != null && (hs1Var = yv1Var.G0) != null && hs1Var.y < 0) {
            for (int childCount = es1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = yv1Var.E0.getChildAt(childCount);
                yv1Var.E0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && vzg.d(childAt)) {
                    i2 = yv1Var.r7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && pd2Var.getCurrentMessagesGroup() == null) {
            hs1 hs1Var2 = yv1Var.G0;
            if (z3) {
                yv1Var.E0.getClass();
                hs1Var2.h1(RecyclerView.U(pd2Var), pd2Var.getTop() - ((int) yv1Var.Y9), false);
            } else {
                hs1Var2.g1(i, i2);
            }
        }
        yv1Var.g1 = z2;
        yv1Var.ud(primaryMessageObject, false);
        yv1Var.g1 = false;
    }

    @Override // id2
    public final void e0(pd2 pd2Var, int i) {
        boolean z = pd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        yv1 yv1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) pd2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (yv1Var.q6 != j) {
                yv1Var.presentFragment(yv1.ra(j));
            } else {
                yv1Var.t1.e(false, false);
            }
        }
        if (pd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            yv1Var.presentFragment(ProfileActivity.m3(((TLRPC.TL_messageMediaGiveawayResults) pd2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // id2
    public final void e1(pd2 pd2Var) {
        int i;
        og2 og2Var;
        xb7 xb7Var;
        int i2;
        yv1 yv1Var = this.a;
        qb9 qb9Var = yv1Var.Ga;
        if (qb9Var != null) {
            HashMap hashMap = qb9Var.a;
            pb9 pb9Var = (pb9) hashMap.get(qb9.b(pd2Var));
            o41 o41Var = null;
            dc7 dc7Var = pb9Var != null ? pb9Var.I : null;
            pb9 pb9Var2 = (pb9) yv1Var.Ga.a.get(qb9.b(pd2Var));
            long j = (pb9Var2 == null || (i2 = pb9Var2.V) == -1) ? 0L : pb9Var2.x[i2].d;
            if (dc7Var != null && j != 0) {
                Activity parentActivity = yv1Var.getParentActivity();
                i = ((e) yv1Var).currentAccount;
                if (!qk.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (dc7Var.h1() == 0 || (xb7Var = (xb7) yv1Var.U6.f(dc7Var.h1())) == null) ? null : xb7Var.d;
                    if (arrayList == null) {
                        arrayList = zt6.t(dc7Var);
                    }
                    boolean z = j == t9f.h(t9f.w0).n;
                    long j2 = j;
                    og2 og2Var2 = new og2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        og2Var2.run();
                        og2Var = null;
                    } else {
                        og2Var = og2Var2;
                    }
                    o41Var = v41.v(yv1Var.getParentActivity(), yv1Var, null, 1, j2, 1, yv1Var.getThemedColor(yle.oj), yv1Var.getThemedColor(yle.qj), 5000, false, og2Var);
                    o41Var.k = true;
                    o41Var.k(o41Var.e instanceof z31);
                }
            }
            pb9 pb9Var3 = (pb9) hashMap.get(qb9.b(pd2Var));
            if (pb9Var3 != null) {
                if (o41Var == null) {
                    pb9Var3.V = -1;
                    pb9Var3.d();
                    return;
                }
                t31 t31Var = o41Var.e;
                if (!(t31Var instanceof v31)) {
                    pb9Var3.d();
                    return;
                }
                v31 v31Var = (v31) t31Var;
                pb9Var3.a0 = v31Var;
                v31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = pb9Var3.a0.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new y(pb9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // id2
    public final void e2(pd2 pd2Var) {
        yv1 yv1Var = this.a;
        yv1Var.gb.k(pd2Var, yv1Var, true);
        yv1Var.E0.P0(false);
    }

    public final boolean f() {
        yv1 yv1Var = this.a;
        if (faf.D(yv1Var.f)) {
            return true;
        }
        bxb bxbVar = yv1Var.e;
        if (bxbVar != null) {
            return !qe2.T(bxbVar) || yv1Var.e.megagroup;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (qe2.t0(r1) != false) goto L82;
     */
    @Override // id2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1(pd2 pd2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        zhc zhcVar;
        int i2;
        TLRPC.Message message2;
        int i3;
        ukc ukcVar;
        xb7 xb7Var;
        int i4;
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() == null) {
            return;
        }
        rze rzeVar = yv1Var.k2;
        boolean z = true;
        if (rzeVar != null && yv1Var.w4 == 0 && (pd2Var.r6 || pd2Var.s6)) {
            rzeVar.k(pd2Var.getMessageObject().g2(), true);
            return;
        }
        if (yv1Var.getMessagesController().B2()) {
            i4 = ((e) yv1Var).currentAccount;
            csg.b(i4);
            return;
        }
        ts1 ts1Var = yv1Var.e0;
        if (ts1Var != null) {
            ts1Var.X();
        }
        dc7 messageObject = pd2Var.getMessageObject();
        int i5 = yv1Var.k4;
        if (i5 == 2) {
            yv1Var.w9.v(messageObject.j1());
            yv1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && yv1Var.h4 == 2) || !((!faf.B(yv1Var.f) && !faf.D(yv1Var.f)) || (zhcVar = messageObject.k.fwd_from) == null || zhcVar.saved_from_peer == null))) {
            if (faf.B(yv1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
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
        ArrayList arrayList = (messageObject.h1() == 0 || (xb7Var = (xb7) yv1Var.U6.f(messageObject.h1())) == null) ? null : xb7Var.d;
        if (arrayList == null) {
            arrayList = zt6.t(messageObject);
        }
        if (yv1Var.getMessagesController().p5()) {
            int i6 = messageObject.K1;
            if (!messageObject.E4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long E0 = dc7.E0(message2);
                bxb O0 = mk7.w1(i6).O0(Long.valueOf(-E0));
                if (O0 == null || !O0.noforwards) {
                    if (E0 >= 0 || !qe2.V(O0)) {
                        zhc zhcVar2 = messageObject.k.fwd_from;
                        if (zhcVar2 != null && (ukcVar = zhcVar2.from_id) != null && (zhcVar2.flags & 4) != 0) {
                            long n = gj3.n(ukcVar);
                            bxb O02 = mk7.w1(i6).O0(Long.valueOf(-n));
                            if (n < 0) {
                                if (O02 != null) {
                                }
                                if (qe2.V(O02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    yv1Var.showDialog(new gv1(this, yv1Var.getParentActivity(), yv1Var, arrayList, qe2.T(yv1Var.e), z2, yv1Var.Na, z2, messageObject));
                    Activity parentActivity = yv1Var.getParentActivity();
                    i2 = ((e) yv1Var).classGuid;
                    nm.l3(parentActivity, i2);
                    yv1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        yv1Var.showDialog(new gv1(this, yv1Var.getParentActivity(), yv1Var, arrayList, qe2.T(yv1Var.e), z22, yv1Var.Na, z22, messageObject));
        Activity parentActivity2 = yv1Var.getParentActivity();
        i2 = ((e) yv1Var).classGuid;
        nm.l3(parentActivity2, i2);
        yv1Var.fragmentView.requestLayout();
    }

    @Override // id2
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
        e(pd2Var, z, true, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(pd2 pd2Var, bxb bxbVar, int i, boolean z) {
        int i2;
        nr1 nr1Var;
        nr1 nr1Var2;
        ye4 ye4Var;
        yv1 yv1Var = this.a;
        bxb bxbVar2 = yv1Var.e;
        if (bxbVar2 != null) {
            long j = bxbVar.id;
            long j2 = bxbVar2.id;
            if (j == j2) {
                zr1 zr1Var = yv1Var.t1;
                if (zr1Var != null && i == 0) {
                    zr1Var.e(false, false);
                    return;
                } else {
                    if (pd2Var.getMessageObject() != null) {
                        yv1Var.l(i, pd2Var.getMessageObject().j1(), true, 0, false, 0);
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
        bundle.putLong("chat_id", bxbVar.id);
        if (i2 != 0) {
            bundle.putInt("message_id", i2);
        }
        x02 x02Var = yv1Var.g4;
        if (x02Var != null) {
            dc7 messageObject = pd2Var.getMessageObject();
            zhc zhcVar = (messageObject == null || messageObject.j1() <= 0) ? null : messageObject.k.fwd_from;
            if (zhcVar != null) {
                ukc ukcVar = zhcVar.from_id;
                if ((ukcVar instanceof hlc) && ukcVar.channel_id == bxbVar.id) {
                    int currentAccount = x02Var.r.getCurrentAccount();
                    String str = x02Var.y;
                    long E0 = dc7.E0(messageObject.k);
                    int j1 = messageObject.j1();
                    long j3 = bxbVar.id;
                    int i3 = zhcVar.channel_post;
                    int g = ve4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        ye4Var = null;
                    } else {
                        ye4Var = new ye4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        ye4Var.k = E0;
                        ye4Var.l = j1;
                    }
                    if (ye4Var != null) {
                        ey3 ey3Var = ve4.h;
                        xe xeVar = new xe(currentAccount, (Object) ye4Var, (byte) 25);
                        ey3Var.b = bundle;
                        ey3Var.c = xeVar;
                    }
                }
            }
        }
        if (z) {
            e21 e21Var = yv1Var.Kc;
            if (e21Var != null) {
                e21Var.a(true);
                yv1Var.Kc = null;
            }
            if (pd2Var != null && pd2Var.getMessageObject() != null) {
                nr1Var2 = new nr1(yv1Var, pd2Var.getMessageObject().j1(), pd2Var, (byte) 0);
                yv1Var.Kc = nr1Var2;
                if (yv1Var.getMessagesController().C(bundle, yv1Var, pd2Var.getMessageObject(), nr1Var2)) {
                    return;
                }
                yv1 yv1Var2 = new yv1(bundle);
                if (nr1Var2 == null || i2 == 0) {
                    yv1Var.presentFragment(yv1Var2);
                    return;
                }
                nr1 nr1Var3 = nr1Var2;
                nm.i3(new xe7((Object) this, (Object) nr1Var3, (Object) bxbVar, i2, (Object) yv1Var2, (byte) 9), 5000L);
                nr1Var3.d();
                return;
            }
            nr1Var = null;
            yv1Var.Kc = null;
        } else {
            nr1Var = null;
        }
        nr1Var2 = nr1Var;
        if (yv1Var.getMessagesController().C(bundle, yv1Var, pd2Var.getMessageObject(), nr1Var2)) {
        }
    }

    @Override // id2
    public final void g0(pd2 pd2Var) {
        dc7 messageObject = pd2Var.getMessageObject();
        zhc zhcVar = messageObject.k.fwd_from;
        if (zhcVar == null || TextUtils.isEmpty(zhcVar.psa_type)) {
            return;
        }
        String N0 = fj6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = fj6.M0(2131746125, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        dc7.d(spannableStringBuilder, false);
        xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
        yv1 yv1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((ub7) arrayList.get(i)).l & 1) != 0) {
                    dc7 dc7Var = (dc7) currentMessagesGroup.d.get(i);
                    if (dc7Var != messageObject) {
                        int childCount = yv1Var.E0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = yv1Var.E0.getChildAt(i2);
                            if (childAt instanceof pd2) {
                                pd2 pd2Var2 = (pd2) childAt;
                                if (dc7Var.U(pd2Var2.getMessageObject())) {
                                    pd2Var = pd2Var2;
                                }
                            }
                        }
                        messageObject = dc7Var;
                    }
                } else {
                    i++;
                }
            }
        }
        yv1Var.Cc(messageObject, spannableStringBuilder, 1);
        pd2Var.d4(1, false, true);
    }

    @Override // id2
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
        dc7 messageObject = pd2Var.getMessageObject();
        if (messageObject != null) {
            int a = rs8.a(messageObject);
            boolean a2 = uvg.a(a, 7);
            yv1 yv1Var = this.a;
            if (a2) {
                v41.b0(yv1Var).Q(R.raw.e_hand_2, 36, rs8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                yv1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                pd2Var.a0(true);
                return;
            }
            if (yv1Var.getParentActivity() != null) {
                if (yv1Var.G2 == null) {
                    int indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y);
                    if (indexOfChild == -1) {
                        return;
                    }
                    an5 D4 = yv1Var.D4(250.0f, 3, indexOfChild + 1, false);
                    yv1Var.G2 = D4;
                    D4.y0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<nd2> pollButtons = pd2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        nd2 nd2Var = pollButtons.get(i4);
                        float y = ((pd2Var.getY() + nd2Var.b) - nm.M(4.0f)) - yv1Var.Y9;
                        yv1Var.J2 = nm.M(13.3f) + nd2Var.a;
                        int h = oq1.h(6.0f, nd2Var.b, i3);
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
                        yv1Var.I2 = pd2Var;
                        return;
                    }
                }
                yv1Var.Hc(pd2Var, i, i2, i3);
            }
        }
    }

    @Override // id2
    public final boolean g2(int i) {
        boolean z;
        lr5 lr5Var;
        lr5 lr5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        yv1 yv1Var = this.a;
        z = ((e) yv1Var).inPreviewMode;
        if (!z || !yv1Var.sa) {
            return !c();
        }
        lr5Var = ((e) yv1Var).parentLayout;
        if (lr5Var != null) {
            lr5Var2 = ((e) yv1Var).parentLayout;
            ((ActionBarLayout) lr5Var2).p();
        }
        return true;
    }

    public final void h(pd2 pd2Var, k2d k2dVar) {
        if (k2dVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", k2dVar.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, pd2Var.getMessageObject(), null)) {
                eVar.presentFragment(new yv1(bundle));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // id2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h0(pd2 pd2Var, boolean z) {
        dc7 messageObject;
        xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (dc7) arrayList.get(0);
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
        messageObject = pd2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // id2
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        h8a h8aVar;
        an5 an5Var;
        x02 x02Var;
        boolean z;
        long j2;
        x02 x02Var2;
        if (dc7Var.g5() || dc7Var.t4()) {
            i8a i8aVar = this.a.Ia;
            if (i8aVar == null || i8aVar.g0) {
                try {
                    AudioManager audioManager = (AudioManager) org.telegram.messenger.a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!dc7Var.c4()) {
                            v41.b0(this.a).w(R.drawable.tooltip_sound, fj6.M0(2131742924, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Ia = new i8a(this.a.getParentActivity());
                i8a i8aVar2 = this.a.Ia;
                rn1 Pb = !dc7Var.c4() ? this.a.Pb(dc7Var, true) : null;
                og2 Ob = !dc7Var.c4() ? this.a.Ob(dc7Var) : null;
                Activity activity = i8aVar2.a;
                g8a g8aVar = i8aVar2.c;
                i8aVar2.c0 = Pb;
                i8aVar2.d0 = Ob;
                h8a h8aVar2 = i8aVar2.R;
                if (h8aVar2 != null) {
                    g8aVar.removeView(h8aVar2);
                    i8aVar2.R = null;
                }
                i8aVar2.S = pd2Var;
                dc7 messageObject = pd2Var.getMessageObject();
                i8aVar2.Q = messageObject;
                i8aVar2.W = messageObject != null && messageObject.u4();
                pd2 pd2Var2 = i8aVar2.S;
                i8aVar2.P = pd2Var2 != null ? pd2Var2.getResourcesProvider() : null;
                if (i8aVar2.S != null) {
                    i8aVar2.Y = 0.0f;
                    i8aVar2.Z = pd2Var.h;
                    if (pd2Var.getParent() instanceof View) {
                        View view = (View) pd2Var.getParent();
                        i8aVar2.Y = view.getY() + i8aVar2.Y;
                        i8aVar2.Z = view.getY() + i8aVar2.Z;
                    }
                    int width = i8aVar2.S.getWidth();
                    int height = i8aVar2.S.getHeight();
                    if (i8aVar2.W) {
                        height = Math.min(nm.M(360.0f), Math.min(width, nm.q.y));
                    }
                    i8aVar2.O = height - i8aVar2.S.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / nm.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = g8aVar;
                    h8a h8aVar3 = new h8a(i8aVar2, i8aVar2.getContext(), t9f.w0, i8aVar2.S.getResourcesProvider(), width, i2);
                    i8aVar2.R = h8aVar3;
                    i8aVar2.S.v0(h8aVar3);
                    i8aVar2.R.u0(i8aVar2.S);
                    i8aVar2.R.setDelegate(new ll2((byte) 27));
                    h8a h8aVar4 = i8aVar2.R;
                    dc7 dc7Var2 = i8aVar2.Q;
                    xb7 currentMessagesGroup = i8aVar2.S.getCurrentMessagesGroup();
                    pd2 pd2Var3 = i8aVar2.S;
                    h8aVar4.P3(dc7Var2, currentMessagesGroup, pd2Var3.I, pd2Var3.H, false, false);
                    if (!i8aVar2.W) {
                        r60 r60Var = new r60();
                        i8aVar2.a0 = r60Var;
                        h8a h8aVar5 = i8aVar2.R;
                        r60Var.i = h8aVar5;
                        h8aVar5.ud = r60Var;
                        if (h8aVar5.getSeekBarWaveform() != null) {
                            z8a seekBarWaveform = i8aVar2.R.getSeekBarWaveform();
                            seekBarWaveform.L = i8aVar2.s;
                            pd2 pd2Var4 = seekBarWaveform.n;
                            if (pd2Var4 != null) {
                                pd2Var4.invalidate();
                            }
                        }
                    }
                    i8aVar2.L = false;
                    viewGroup.addView(i8aVar2.R, new FrameLayout.LayoutParams(i8aVar2.S.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = g8aVar;
                    i = 360;
                }
                TextureView textureView = i8aVar2.T;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    i8aVar2.T = null;
                }
                if (i8aVar2.W) {
                    i8aVar2.U = false;
                    TextureView textureView2 = new TextureView(activity);
                    i8aVar2.T = textureView2;
                    viewGroup.addView(textureView2, 0, euh.c(i, i));
                }
                yff yffVar = MediaController.x().m0;
                if (yffVar != null) {
                    yffVar.f0();
                }
                yff yffVar2 = i8aVar2.x;
                if (yffVar2 != null) {
                    yffVar2.f0();
                    i8aVar2.x.l0();
                    i8aVar2.x = null;
                }
                pd2 pd2Var5 = i8aVar2.S;
                if (pd2Var5 != null && pd2Var5.getMessageObject() != null) {
                    pg4.I(i8aVar2.S.getMessageObject().K1);
                    File L = pg4.L(i8aVar2.S.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        pg4.I(i8aVar2.S.getMessageObject().K1);
                        L = pg4.P(i8aVar2.S.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && i8aVar2.S.getMessageObject().k.attachPath != null) {
                        L = new File(i8aVar2.S.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        i8aVar2.x = new yff();
                        px9 h = i8aVar2.W ? px9.h(i8aVar2.S.getMessageObject(), L) : null;
                        i8aVar2.X = h;
                        if (h != null) {
                            i8aVar2.x.A0(Collections.singletonList(h));
                        }
                        yff yffVar3 = i8aVar2.x;
                        yffVar3.N = new v87((Object) i8aVar2, (byte) 23);
                        if (i8aVar2.a0 != null) {
                            yffVar3.O = new xa8((Object) i8aVar2, (byte) 21);
                        }
                        if (i8aVar2.W) {
                            yffVar3.z0(i8aVar2.T);
                        }
                        i8aVar2.x.i0(Uri.fromFile(L), "other");
                        i8aVar2.x.g0();
                        sw3 sw3Var = i8aVar2.I;
                        if (sw3Var != null) {
                            sw3Var.s = i8aVar2.x;
                            sw3Var.a();
                        }
                    }
                    yv1 yv1Var = this.a;
                    yv1Var.showDialog(yv1Var.Ia);
                    return false;
                }
                an5 an5Var2 = i8aVar2.y;
                if (an5Var2 != null) {
                    viewGroup.removeView(an5Var2);
                    i8aVar2.y = null;
                }
                dc7 dc7Var3 = i8aVar2.Q;
                boolean z2 = dc7Var3 != null && dc7Var3.c4();
                dc7 dc7Var4 = i8aVar2.Q;
                if (dc7Var4 != null && dc7.E0(dc7Var4.k) != t9f.h(i8aVar2.Q.K1).e()) {
                    an5 an5Var3 = new an5(activity, 3);
                    i8aVar2.y = an5Var3;
                    an5Var3.r(true);
                    if (z2) {
                        long E0 = dc7.E0(i8aVar2.Q.k);
                        dc7 dc7Var5 = i8aVar2.Q;
                        String str = "";
                        if (E0 > j) {
                            k2d b2 = mk7.w1(dc7Var5.K1).b2(Long.valueOf(E0));
                            if (b2 != null) {
                                str = faf.k(b2, true);
                            }
                        } else {
                            bxb O0 = mk7.w1(dc7Var5.K1).O0(Long.valueOf(-E0));
                            if (O0 != null) {
                                str = O0.title;
                            }
                        }
                        i8aVar2.y.v(nm.X2(fj6.a0(null, null, i8aVar2.W ? 2131743005 : 2131742925, str)));
                    } else {
                        i8aVar2.y.v(nm.X2(fj6.M0(i8aVar2.W ? 2131743006 : 2131742926, null)));
                    }
                    i8aVar2.y.s(12.0f);
                    i8aVar2.y.setPadding(nm.M((z2 || i8aVar2.S.I) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = i8aVar2.W;
                    an5 an5Var4 = i8aVar2.y;
                    if (z3) {
                        an5Var4.q(0.5f, 0.0f);
                        an5Var = i8aVar2.y;
                        an5Var.O = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        an5Var4.q(0.0f, nm.M(34.0f));
                        an5Var = i8aVar2.y;
                        an5Var.O = Layout.Alignment.ALIGN_NORMAL;
                    }
                    an5Var.x(14.0f);
                    an5 an5Var5 = i8aVar2.y;
                    an5Var5.h = an5.a(an5Var5.getText(), i8aVar2.y.getTextPaint());
                    boolean z4 = i8aVar2.W;
                    an5 an5Var6 = i8aVar2.y;
                    pd2 pd2Var6 = i8aVar2.S;
                    if (z4) {
                        viewGroup.addView(an5Var6, euh.d((int) ((pd2Var6.getWidth() / nm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((i8aVar2.S.getHeight() + i8aVar2.O) / nm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(an5Var6, euh.d((int) ((pd2Var6.getWidth() / nm.p) * 0.6f), 150.0f, 17, ((((i8aVar2.S.getWidth() * (-0.39999998f)) / 2.0f) + i8aVar2.S.getBoundsLeft()) / nm.p) + 1.0f, ((-75.0f) - ((i8aVar2.S.getHeight() / nm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    i8aVar2.y.y();
                }
                TextView textView = i8aVar2.H;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    i8aVar2.H = null;
                }
                TextView textView2 = new TextView(activity);
                i8aVar2.H = textView2;
                textView2.setTextColor(-1);
                i8aVar2.H.setTypeface(nm.o());
                boolean o = yle.I.o();
                TextView textView3 = i8aVar2.H;
                if (o) {
                    textView3.setBackground(yle.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(yle.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                i8aVar2.H.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(6.0f));
                u0i.a(i8aVar2.H);
                i8aVar2.H.setText(fj6.M0(z2 ? 2131742930 : 2131742927, null));
                i8aVar2.H.setOnClickListener(new d8a(i8aVar2, (byte) 1));
                viewGroup.addView(i8aVar2.H, euh.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (h8aVar = i8aVar2.R) != null && h8aVar.getMessageObject() != null && i8aVar2.R.getMessageObject().k != null) {
                    i8aVar2.R.getMessageObject().k.media_unread = false;
                    i8aVar2.R.invalidate();
                }
                yv1 yv1Var2 = this.a;
                yv1Var2.showDialog(yv1Var2.Ia);
                return false;
            }
        } else {
            if (dc7.f5(dc7Var.k) || dc7Var.u4()) {
                if (pd2Var.T2()) {
                    float voiceHeaderTop = pd2Var.getVoiceHeaderTop() + pd2Var.getY();
                    yv1 yv1Var3 = this.a;
                    if (voiceHeaderTop >= yv1Var3.Y9) {
                        yv1Var3.ga = dc7Var.j1();
                        this.a.ha = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.x().Q(dc7Var);
                if (!Q) {
                    this.a.ga = 0;
                }
                MediaController.x().q0(Q ? this.a.p6(dc7Var, false) : null, false);
                if (Q && (x02Var = this.a.g4) != null) {
                    x02Var.a(dc7Var, "open_media", ve4.f(dc7Var), null, true);
                }
                return Q;
            }
            if (dc7Var.W3()) {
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
                boolean m0 = x.m0(G, dc7Var, j3, z, null, j2);
                if (m0 && (x02Var2 = this.a.g4) != null) {
                    x02Var2.a(dc7Var, "open_media", ve4.f(dc7Var), null, true);
                }
                return m0;
            }
        }
        return false;
    }

    public final void i(bxb bxbVar) {
        if (bxbVar != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", bxbVar.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // id2
    public final void i2() {
        yv1 yv1Var = this.a;
        if (!yv1Var.getUserConfig().p()) {
            v41.b0(yv1Var).Q(R.raw.star_premium_2, 36, nm.S2(fj6.H(',', "UnlockSimilarChannelsPremium", yv1Var.getMessagesController().r4.j2.f()), -1, 0, new vu1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", yv1Var.q6);
        bundle.putInt("start_from", 10);
        yv1Var.presentFragment(new gu6(bundle, yv1Var.t1.getSharedMediaPreloader()));
    }

    @Override // id2
    public final boolean j() {
        return false;
    }

    @Override // id2
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        yv1 yv1Var = this.a;
        if (yv1Var.l8()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) hmd.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (yv1Var.getParentActivity() != null) {
            if (yv1Var.h1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || hmd.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        yv1Var.za(null, tL_inlineButtonTypeUrl.url, true, pd2Var, pd2Var.getMessageObject());
                        try {
                            pd2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                dz0 dz0Var = new dz0(1, (ule) yv1Var.Na, (Context) yv1Var.getParentActivity(), false);
                dz0Var.D();
                dz0Var.R = str;
                dz0Var.S = false;
                dz0Var.T = true;
                CharSequence[] charSequenceArr = {fj6.M0(2131751690, null)};
                zi ziVar = new zi((Object) yv1Var, (Object) str, (byte) 3);
                dz0Var.O = charSequenceArr;
                dz0Var.N = ziVar;
                yv1Var.showDialog(dz0Var);
            }
        }
    }

    @Override // id2
    public final void j1(pd2 pd2Var, float f, float f2) {
        pb9 pb9Var;
        qb9 qb9Var = this.a.Ga;
        if (qb9Var == null || (pb9Var = (pb9) qb9Var.a.get(qb9.b(pd2Var))) == null) {
            return;
        }
        mb9[] mb9VarArr = pb9Var.x;
        RectF rectF = pb9Var.r;
        if (pb9Var.Q) {
            float f3 = (f - rectF.left) + pb9Var.Y;
            float f4 = (f2 - rectF.top) + pb9Var.Z;
            int b = (((float) (-nm.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : mvh.b((int) Math.floor((f3 - (nm.M(9.0f) - (nm.M(11.0f) / 2.0f))) / nm.M(53.0f)), 0, mb9VarArr.length - 1);
            if (pb9Var.V != b) {
                pb9Var.a.performHapticFeedback(3, 1);
                pb9Var.V = b;
                int i = 0;
                while (i < mb9VarArr.length) {
                    mb9 mb9Var = mb9VarArr[i];
                    boolean z = b == i;
                    if (mb9Var.p != z) {
                        ValueAnimator valueAnimator = mb9Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        mb9Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(mb9Var.o, z ? 1.0f : 0.0f);
                        mb9Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        mb9Var.n.addUpdateListener(mb9Var);
                        mb9Var.n.setInterpolator(ob9.a);
                        mb9Var.n.start();
                    }
                    mb9 mb9Var2 = mb9VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (mb9Var2.m != z2) {
                        ValueAnimator valueAnimator2 = mb9Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        mb9Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(mb9Var2.l, z2 ? 1.0f : 0.0f);
                        mb9Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        mb9Var2.k.addUpdateListener(mb9Var2);
                        mb9Var2.k.setInterpolator(ob9.a);
                        mb9Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    public final void k(k2d k2dVar, boolean z) {
        int i;
        int i2;
        int i3;
        if (k2dVar != null) {
            long j = k2dVar.id;
            if (j != 489000) {
                TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                int i4 = 0;
                if (userProfilePhoto == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                    z = false;
                }
                yv1 yv1Var = this.a;
                k2d k2dVar2 = yv1Var.f;
                if (k2dVar2 != null && k2dVar2.id == j && yv1Var.k4 == 0 && yv1Var.t1 != null) {
                    i3 = ((e) yv1Var).currentAccount;
                    if (kt0.n0(i3, k2dVar.id) != null) {
                        yv1Var.t1.e(false, false);
                        return;
                    }
                } else if (k2dVar.bot) {
                    i = ((e) yv1Var).currentAccount;
                    kt0 n0 = kt0.n0(i, k2dVar.id);
                    if (n0 != null) {
                        yv1Var.presentFragment(n0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", k2dVar.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                k2d k2dVar3 = yv1Var.f;
                if (k2dVar3 != null && k2dVar3.id == k2dVar.id) {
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

    @Override // id2
    public final void k1(pd2 pd2Var) {
        br8 br8Var = this.a.Wd;
        if (br8Var == null || br8Var.n != pd2Var) {
            return;
        }
        br8Var.x.getClass();
    }

    @Override // id2
    public final zje k2() {
        return this.a.D9;
    }

    @Override // id2
    public final void l0(pd2 pd2Var, int i, int i2) {
        dc7 messageObject;
        x2c V0;
        String str;
        yv1 yv1Var = this.a;
        an5 an5Var = yv1Var.T1;
        if (an5Var != null) {
            an5Var.f(true);
        }
        if (yv1Var.getParentActivity() == null || (messageObject = pd2Var.getMessageObject()) == null || (V0 = messageObject.V0()) == null || V0.country == null) {
            return;
        }
        try {
            str = new Locale("", V0.country).getDisplayCountry(fj6.D0().y);
        } catch (Exception e) {
            ug4.g(e, true);
            str = V0.country;
        }
        an5 an5Var2 = new an5(yv1Var.getParentActivity(), 3);
        an5Var2.r(true);
        an5Var2.O = Layout.Alignment.ALIGN_NORMAL;
        an5Var2.d = -1L;
        an5Var2.a0 = true;
        an5Var2.e = true;
        an5Var2.s(12.0f);
        yv1Var.T1 = an5Var2;
        an5Var2.u0 = new oj1(this, an5Var2, (byte) 23);
        an5Var2.v(nm.X2(fj6.a0(null, null, 2131750771, str)));
        yv1Var.T1.l(yv1Var.P, null);
        yv1Var.q1.addView(yv1Var.T1, euh.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        yv1Var.q1.post(new kr1((Object) this, (Object) pd2Var, i2, i, (byte) 2));
    }

    @Override // id2
    public final void l2(pd2 pd2Var) {
        this.a.Wa(pd2Var);
    }

    @Override // id2
    public final boolean m1(pd2 pd2Var, final gvc gvcVar, final boolean z) {
        int i;
        int i2;
        boolean z3 = dc7.z3(pd2Var.getMessageObject().k);
        yv1 yv1Var = this.a;
        if (z3) {
            TLRPC.Message message = pd2Var.getMessageObject().k;
            long n = gj3.n(message != null ? message.from_id : null);
            v41 b0 = v41.b0(yv1Var);
            i2 = ((e) yv1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, nm.X2(fj6.a0(null, null, 2131743500, gj3.k(i2, n)))).k(true);
            return false;
        }
        if (!pd2Var.getMessageObject().q()) {
            TLRPC.Message message2 = pd2Var.getMessageObject().k;
            long n2 = gj3.n(message2 != null ? message2.from_id : null);
            v41 b02 = v41.b0(yv1Var);
            i = ((e) yv1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, nm.X2(fj6.a0(null, null, 2131743501, gj3.k(i, n2)))).k(true);
            return false;
        }
        if (!yv1Var.getUserConfig().p()) {
            v41.b0(yv1Var).Q(R.raw.star_premium_2, 36, nm.S2(fj6.M0(2131743477, null), -1, 2, new vu1(this, (byte) 5), null)).k(true);
            return false;
        }
        final long M = qe2.M(yv1Var.e, yv1Var.y8, true);
        final oha sendMessagesHelper = yv1Var.getSendMessagesHelper();
        final dc7 messageObject = pd2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(dc7.E0(messageObject.k)), Integer.valueOf(messageObject.j1()), Integer.valueOf(gvcVar.id));
        sendMessagesHelper.L.put(Integer.valueOf(hash), Boolean.valueOf(z));
        w6e w6eVar = new w6e();
        w6eVar.completed = new ArrayList<>();
        w6eVar.incompleted = new ArrayList<>();
        w6eVar.msg_id = messageObject.j1();
        w6eVar.peer = sendMessagesHelper.getMessagesController().n1(dc7.E0(messageObject.k));
        if (z) {
            w6eVar.completed.add(Integer.valueOf(gvcVar.id));
        } else {
            w6eVar.incompleted.add(Integer.valueOf(gvcVar.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(w6eVar, new RequestDelegate() { // from class: cfa
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                oha ohaVar = oha.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final cn7 messagesStorage = ohaVar.getMessagesStorage();
                    dc7 dc7Var = messageObject;
                    final long E0 = dc7.E0(dc7Var.k);
                    final int j1 = dc7Var.j1();
                    final int i3 = gvcVar.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    js3 js3Var = messagesStorage.a;
                    final long j = M;
                    js3Var.b(new Runnable() { // from class: fm7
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
                            cn7 cn7Var = cn7.this;
                            long j2 = E0;
                            int i4 = j1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z4 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = cn7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            dc7.p6(cn7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z4, i6);
                                            sQLitePreparedStatement = cn7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                dc7.G5(TLdeserialize);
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
                                                    ug4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (cn7Var.w0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (cn7Var.w0(5, j2)) {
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
                                if (cn7Var.w0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = cn7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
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
                                            ug4.g(e, true);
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
                                            dc7.p6(cn7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z4, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = cn7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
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
                                                        ug4.g(e, true);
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
                    ohaVar.getMessagesController().d4((y1d) tLObject, false);
                }
                nm.h3(new ga4(ohaVar, hash, z2, (byte) 4));
            }
        });
        return true;
    }

    @Override // id2
    public final void n() {
        org.telegram.messenger.a.t();
        boolean z = z21.a;
        org.telegram.messenger.a.q();
        f21.u(this.a.getParentActivity(), z21.g);
    }

    @Override // id2
    public final boolean n1() {
        yv1 yv1Var = this.a;
        return yv1Var.q1.getMeasuredWidth() > yv1Var.q1.getMeasuredHeight();
    }

    @Override // id2
    public final boolean o1(dc7 dc7Var) {
        lu1 lu1Var;
        yv1 yv1Var = this.a;
        if (yv1Var.Pb != 0 && dc7Var.j1() == yv1Var.Pb && dc7.E0(dc7Var.k) == yv1Var.q6 && yv1Var.k4 == 0) {
            return true;
        }
        return (dc7.E0(dc7Var.k) == 1271266957 || ((lu1Var = yv1Var.H0) != null && lu1Var.R)) && yv1Var.k4 != 7;
    }

    @Override // id2
    public final void p(pd2 pd2Var) {
        yv1 yv1Var = this.a;
        yv1Var.getNotificationCenter().k(ex7.t3, Long.valueOf(yv1Var.q6), pd2Var);
    }

    @Override // id2
    public final boolean p1(pd2 pd2Var, int i) {
        yv1 yv1Var = this.a;
        return yv1Var.Gc != 0 && pd2Var.getMessageObject() != null && yv1Var.Gc == pd2Var.getMessageObject().j1() && yv1Var.Hc == i;
    }

    @Override // id2
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Document document;
        int i3;
        jmc jmcVar;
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
        ule uleVar;
        ule uleVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        dc7 messageObject = pd2Var.getMessageObject();
        TLRPC.MessageMedia r1 = dc7.r1(messageObject);
        if (messageMedia == null || messageObject == null || !(r1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) r1;
        d5d d5dVar = messageMedia.webpage;
        if (d5dVar != null) {
            z1(pd2Var, d5dVar, d5dVar.url, messageMedia.safe);
            return;
        }
        k3c k3cVar = messageMedia.geo;
        yv1 yv1Var = this.a;
        if (k3cVar != null) {
            if (nm.L1(yv1Var)) {
                hv1 hv1Var = new hv1(3);
                uleVar2 = ((e) yv1Var).resourceProvider;
                hv1Var.setResourceProvider(uleVar2);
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
                hv1Var.O0(new dc7(t9f.w0, tL_message, false, false));
                yv1Var.presentFragment(hv1Var);
                return;
            }
            return;
        }
        if (dc7.Z2(messageMedia.document)) {
            oy2.e().m(yv1Var.getParentActivity());
            oy2.e().l(new iv1(this, tL_messageMediaPoll, pollAnswer, pd2Var));
            oy2 e = oy2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = dc7.T2(document4) ? 2 : 0;
            dc7 messageObject2 = pd2Var.getMessageObject();
            uleVar = ((e) yv1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, uleVar, ex7.d3);
            return;
        }
        if (dc7.X3(messageMedia.document)) {
            dc7 dc7Var = MediaController.x().y0;
            if (MediaController.x().H(messageObject) && dc7Var != null) {
                if (dc7Var.m0 == (i == -3)) {
                    if (MediaController.x().G()) {
                        MediaController.x().Q(dc7Var);
                        return;
                    } else {
                        MediaController.x().P(dc7Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message V5 = yv1.V5(message);
            V5.media = messageMedia;
            V5.attachPath = mr8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) yv1Var).currentAccount;
            dc7 dc7Var2 = new dc7(i8, V5, false, true);
            dc7Var2.m0 = i == -3;
            arrayList.add(dc7Var2);
            if (MediaController.x().H(messageObject)) {
                MediaController.x().l(false, true, false, false);
            }
            MediaController.x().m0(arrayList, dc7Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !dc7.Y4(document5)) {
            i6 = ((e) yv1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            th4 th4Var = new th4(i6, messageObject, document6, mr8.c(i, messageObject.k));
            if (th4Var.g) {
                pg4.I(i6).g(document6);
                th4Var.a();
                pd2Var.Z();
                return;
            }
            if (!th4Var.f) {
                pg4.I(i6).a0(document6, messageObject, 2, 0);
                th4Var.a();
                pd2Var.Z();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message V52 = yv1.V5(message2);
            V52.media = messageMedia;
            V52.attachPath = mr8.c(i, message2);
            i7 = ((e) yv1Var).currentAccount;
            jv1 jv1Var = new jv1(i7, V52, false, true);
            if (!dc7.y(messageMedia.document)) {
                try {
                    nm.v2(jv1Var, yv1Var.getParentActivity(), yv1Var.Na, false);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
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
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || dc7.Y4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message V53 = yv1.V5(message3);
            V53.media = messageMedia3;
            V53.attachPath = mr8.c(-2, message3);
            i5 = ((e) yv1Var).currentAccount;
            arrayList3.add(new cv1(i5, V53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (jmcVar = tL_messageMediaPoll.results) != null && (messageMedia2 = jmcVar.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || dc7.Y4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message V54 = yv1.V5(message3);
            V54.media = messageMedia2;
            V54.attachPath = mr8.c(-3, message3);
            jmc jmcVar2 = tL_messageMediaPoll.results;
            V54.message = jmcVar2.solution;
            V54.entities = jmcVar2.solution_entities;
            i4 = ((e) yv1Var).currentAccount;
            arrayList3.add(new dv1(i4, V54, false, true));
            arrayList2.add(-3);
        }
        hre.b(tL_messageMediaPoll.poll, yv1Var.getUserConfig().e());
        gmc gmcVar = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = gmcVar.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = gmcVar.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || dc7.Y4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message V55 = yv1.V5(message3);
                V55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                V55.message = tL_textWithEntities2.text;
                V55.entities = tL_textWithEntities2.entities;
                V55.attachPath = mr8.c(pollAnswer2.unshuffled_index, message3);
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

    /* JADX WARN: Code restructure failed: missing block: B:174:0x066d, code lost:
    
        if (r0.exists() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0733, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L208;
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x077a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:? A[RETURN, SYNTHETIC] */
    @Override // id2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r0(pd2 pd2Var, float f, float f2, boolean z) {
        x02 x02Var;
        int i;
        dc7 dc7Var;
        boolean z2;
        dc7 dc7Var2;
        long j;
        long j2;
        long j3;
        File file;
        boolean z3;
        bxb bxbVar;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        d5d d5dVar;
        int i2;
        dc7 messageObject = pd2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        byte b = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = gj3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.j1();
            storyItem.messageType = 2;
            mgb.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, fgb.a(this.a.E0));
            return;
        }
        if (dc7.Z4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (bu3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.A4()) {
            this.a.f6(pd2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.B4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (d5dVar = messageMedia.webpage) != null && !TextUtils.isEmpty(d5dVar.url)) {
            String str = messageObject.k.media.webpage.url;
            nm.L0(str, false);
            if (this.a.Ea(str, pd2Var, null, messageObject.j1(), 2)) {
                return;
            }
            e21 e21Var = this.a.Kc;
            if (e21Var != null) {
                e21Var.a(true);
            }
            this.a.Kc = pd2Var.getMessageObject() != null ? new fv1(this, pd2Var, b2) : null;
            f21.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.Kc, null, false, true, false, false);
            return;
        }
        byte b3 = 5;
        byte b4 = 14;
        if (messageObject.h3()) {
            yu1 yu1Var = new yu1(this, messageObject, b2);
            TLRPC.MessageMedia s1 = dc7.s1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(s1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(s1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                yu1Var.run();
                return;
            }
            mk7 messagesController = this.a.getMessagesController();
            xi7 xi7Var = new xi7(this, messageObject, yu1Var, b4);
            ded dedVar = messagesController.u5;
            if (dedVar != null) {
                xi7Var.a(Boolean.valueOf(dedVar instanceof eed));
                return;
            }
            ArrayList arrayList = messagesController.t5;
            if (arrayList != null) {
                arrayList.add(xi7Var);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.t5 = arrayList2;
            arrayList2.add(xi7Var);
            messagesController.getConnectionsManager().sendRequestTyped(new r0e(b), new lc(b2), new sf7(messagesController, b3));
            return;
        }
        if ((messageObject.S2() && (!messageObject.R2() || (this.a.gb.e.containsKey(sz3.p(dc7.V(messageObject.I0()))) && this.a.f != null))) || messageObject.j4()) {
            this.a.tb(pd2Var);
            yv1 yv1Var = this.a;
            yv1Var.gb.k(pd2Var, yv1Var, true);
            this.a.E0.P0(false);
            return;
        }
        if (messageObject.C5()) {
            rn1 Pb = this.a.Pb(messageObject, false);
            og2 Ob = this.a.Ob(messageObject);
            pd2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i4 = t9f.w0;
            d.a = i4;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i4;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.i1 = new c5a(parentActivity, null);
                tx5 tx5Var = new tx5((byte) 22, parentActivity, d);
                d.d = tx5Var;
                tx5Var.setBackgroundDrawable(d.n0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new p8a(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, euh.e(-1, -2, 80));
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
                d.e.addView(d.J, euh.c(-2.0f, -1));
                d.J.setActionBarMenuOnItemClick(new sv8(d, (byte) 16));
                an5 an5Var = new an5(parentActivity, 1);
                d.r = an5Var;
                an5Var.p(1.0f, -26.0f);
                d.r.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                d.e.addView(d.r, euh.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                a8a a8aVar = new a8a(d, parentActivity);
                d.n = a8aVar;
                d.e.addView(a8aVar, euh.d(ex7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                hj8 hj8Var = new hj8((Object) d, (byte) 14);
                d.W = new b8a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.V = view2;
                view2.setBackgroundColor(2130706432);
                d.W.addView(d.V, euh.e(-1, -1, ex7.D1));
                bwa bwaVar = new bwa(d.e.getContext());
                d.U = bwaVar;
                bwaVar.setTextColor(-1);
                d.U.setGravity(53);
                d.U.setTextSize(14);
                d.U.setImportantForAccessibility(2);
                d.W.addView(d.U, euh.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                vv8 vv8Var = new vv8((byte) 5, parentActivity, d);
                d.T = vv8Var;
                igf igfVar = new igf(vv8Var);
                d.S = igfVar;
                igfVar.z = nm.M(2.0f);
                igf igfVar2 = d.S;
                igfVar2.k = 872415231;
                igfVar2.l = 872415231;
                igfVar2.m = -1;
                igfVar2.n = -1;
                igfVar2.A = 1509949439;
                igfVar2.j = hj8Var;
                d.W.addView(d.T);
                d.e.addView(d.W, euh.e(-1, 48, 80));
                ll8 ll8Var = new ll8(null, new y73(), (byte) 1);
                d.a0 = ll8Var;
                ll8Var.j0 = true;
                ll8Var.h0 = false;
                ym8 ym8Var = new ym8(d.e.getContext());
                d.b0 = ym8Var;
                ym8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: w7a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new xm8(parentActivity, secretMediaViewer.c0, secretMediaViewer.a0, new lr0(secretMediaViewer, (byte) 3), new v7a());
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
                imageView.setBackground(yle.I(nm.M(64.0f), 1711276032));
                pp8 pp8Var = new pp8(28);
                d.Y = pp8Var;
                pp8Var.setCallback(d.X);
                d.X.setImageDrawable(d.Y);
                d.X.setScaleType(ImageView.ScaleType.CENTER);
                d.X.setScaleX(0.6f);
                d.X.setScaleY(0.6f);
                d.X.setAlpha(0.0f);
                d.X.setPivotX(nm.M(32.0f));
                d.X.setPivotY(nm.M(32.0f));
                d.e.addView(d.X, euh.e(64, 64, 17));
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
                jke m = d.a0.m(d.d.getContext());
                nm.F2(m);
                d.e.addView(m);
                d.a0.Q(d.e);
                d.a0.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.pb, Pb, Ob);
            return;
        }
        if (dc7.T2(messageObject.I0()) && dc7.n1(messageObject.I0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(dc7.n1(messageObject.I0()));
            yv1 yv1Var2 = this.a;
            f24 f24Var = new f24(yv1Var2, yv1Var2.getParentActivity(), this.a.Na, arrayList3);
            boolean g8 = this.a.g8();
            f24Var.j0 = g8;
            f24Var.h = g8;
            this.a.showDialog(f24Var);
            return;
        }
        if (dc7.o1(messageObject.k) != null) {
            meb mebVar = new meb(this.a.getParentActivity(), this.a, dc7.o1(messageObject.k), null, (this.a.h1.getVisibility() == 0 || !((bxbVar = this.a.e) == null || qe2.t(bxbVar))) ? null : this.a.e0, this.a.Na);
            boolean g82 = this.a.g8();
            mebVar.j0 = g82;
            mebVar.h = g82;
            this.a.showDialog(mebVar);
            return;
        }
        if (dc7.Z4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.o5()) || dc7.H3(messageObject.k))) {
            if (messageObject.E4()) {
                if (dc7.H3(messageObject.k) || dc7.f4(messageObject.k)) {
                    byte b5 = 1;
                    this.a.ja(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        e21 e21Var2 = this.a.Kc;
                        if (e21Var2 != null) {
                            e21Var2.a(true);
                        }
                        this.a.Kc = pd2Var.getMessageObject() == null ? null : new fv1(this, pd2Var, b5);
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        yv1 yv1Var3 = this.a;
                        f21.t(parentActivity2, parse, true, false, false, yv1Var3.Kc, null, false, yv1Var3.getMessagesController().r4.S2.f, false, false);
                        return;
                    }
                    return;
                }
                if (dc7.Z4(messageObject.k)) {
                    this.a.ja(messageObject, true, false);
                }
            }
            if (messageObject.P0() > 0.0d && messageObject.q2() > 0 && !messageObject.s3) {
                messageObject.c0 = (float) (messageObject.q2() / messageObject.P0());
            }
            if (!this.a.Ha(pd2Var, messageObject) || (x02Var = this.a.g4) == null) {
                return;
            }
            x02Var.a(messageObject, "open_media", ve4.f(messageObject), null, false);
            return;
        }
        int i5 = messageObject.D;
        if (i5 == 3) {
            this.a.Pb(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    pg4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = pg4.P(message3, false, true);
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
                ug4.g(e, true);
                this.a.L4(messageObject);
                return;
            }
        }
        if (i5 == 4) {
            if (nm.L1(this.a)) {
                boolean Q3 = messageObject.Q3();
                yv1 yv1Var4 = this.a;
                if (!Q3) {
                    lk6 lk6Var = new lk6(yv1Var4.h == null ? 3 : 0);
                    lk6Var.P0 = this.a;
                    lk6Var.O0(messageObject);
                    this.a.presentFragment(lk6Var);
                    return;
                }
                bxb bxbVar2 = yv1Var4.e;
                if (bxbVar2 != null && !qe2.n(bxbVar2) && !this.a.e.megagroup) {
                    b = 6;
                }
                lk6 lk6Var2 = new lk6(b);
                lk6Var2.P0 = this.a;
                lk6Var2.O0(messageObject);
                this.a.presentFragment(lk6Var2);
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
                pg4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                z3 = true;
                File P = pg4.P(message4, false, true);
                if (P.exists()) {
                    file = P;
                }
            } else {
                z3 = true;
            }
            xle r = yle.r(file, messageObject.M0(), null, z3);
            yv1 yv1Var5 = this.a;
            if (r != null) {
                yv1Var5.presentFragment(new ooe(r));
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
            dc7Var = messageObject;
            s02.m1(dc7Var, yv1Var7, j, j2, j3, this.a.pb);
            z2 = true;
        } else {
            dc7Var = messageObject;
            z2 = false;
        }
        Pattern pattern = dt6.a;
        String U0 = dc7Var.U0();
        if (!"md".equalsIgnoreCase(U0) && !"mkd".equalsIgnoreCase(U0) && !"mdwn".equalsIgnoreCase(U0) && !"mkdn".equalsIgnoreCase(U0) && !"mdown".equalsIgnoreCase(U0) && !"markdown".equalsIgnoreCase(U0)) {
            String y1 = dc7Var.y1();
            if (y1 != null) {
                String lowerCase = y1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!dt6.g(dc7Var)) {
                dc7Var2 = dc7Var;
                if (z2) {
                    try {
                        nm.v2(dc7Var2, this.a.getParentActivity(), this.a.Na, false);
                        return;
                    } catch (Exception e2) {
                        ug4.g(e2, true);
                        this.a.L4(dc7Var2);
                        return;
                    }
                }
                return;
            }
        }
        dc7Var2 = dc7Var;
        yv1 yv1Var8 = this.a;
        if (yv1Var8.getParentActivity() != null) {
            ze zeVar = new ze(3, yv1Var8.Na, yv1Var8.getParentActivity());
            zeVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            zeVar.setOnCancelListener(new op1(zArr, (byte) 0));
            zeVar.r(150L);
            new Thread(new jg7(yv1Var8, dc7Var2, zeVar, zArr, (byte) 29)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // id2
    public final void s0() {
        pd2 pd2Var;
        dc7 messageObject;
        rn l;
        yv1 yv1Var = this.a;
        if (yv1Var.E3 || apa.u0 || yv1Var.E0 == null || yv1Var.getParentActivity() == null || yv1Var.fragmentView == null) {
            return;
        }
        an5 an5Var = yv1Var.M2;
        if (an5Var == null) {
            int indexOfChild = yv1Var.q1.indexOfChild(yv1Var.Y);
            if (indexOfChild == -1) {
                return;
            }
            an5 D4 = yv1Var.D4(250.0f, 3, indexOfChild + 1, false);
            yv1Var.M2 = D4;
            D4.d = 10000L;
            D4.n(yv1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            yv1Var.M2.v(fj6.M0(2131753716, null));
        } else if (an5Var.c0) {
            return;
        }
        int childCount = yv1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = yv1Var.E0.getChildAt(i);
            if ((childAt instanceof pd2) && (messageObject = (pd2Var = (pd2) childAt).getMessageObject()) != null && dc7.Z4(messageObject.k) && (l = pd2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !yv1Var.M2.c0) {
                ImageReceiver photoImage = pd2Var.getPhotoImage();
                float F7 = yv1Var.F7(pd2Var, photoImage.P0);
                float f = photoImage.R0;
                View view = (View) pd2Var.getParent();
                float F72 = yv1Var.F7(pd2Var, -pd2Var.getTop());
                if (F7 <= nm.M(80.0f)) {
                    continue;
                } else if ((F7 + f) - F72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    yv1Var.pc = pd2Var;
                    an5 an5Var2 = yv1Var.M2;
                    an5Var2.u0 = new so1(yv1Var, (byte) 11);
                    an5Var2.z(yv1Var.E7(pd2Var, pd2Var.getNoSoundIconCenterX()), F7, true);
                    apa.E(true);
                    return;
                }
            }
        }
    }

    @Override // id2
    public final void s1(pd2 pd2Var, boolean z) {
        e(pd2Var, z, false, false);
    }

    @Override // id2
    public final void t() {
        this.a.Vc();
    }

    @Override // id2
    public final void t1(zb7 zb7Var) {
        StaticLayout staticLayout = zb7Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = zb7Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new dm2(zb7Var.O, charSequence, false), 0, spannableString.length(), 33);
        nm.g(spannableString);
        v41.b0(this.a).i(fj6.M0(2131751945, null)).j();
    }

    @Override // id2
    public final void u(pd2 pd2Var, whc whcVar) {
        nr1 nr1Var;
        int i;
        yl7 yl7Var;
        dc7 messageObject = pd2Var.getMessageObject();
        byte b = 1;
        if (!(whcVar instanceof yhc)) {
            TLRPC.Message message = messageObject.k;
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                ArrayList arrayList = new ArrayList();
                int i2 = -1;
                for (int i3 = 0; i3 < tL_messageMediaPaidMedia.extended_media.size(); i3++) {
                    whc whcVar2 = tL_messageMediaPaidMedia.extended_media.get(i3);
                    if (whcVar2 instanceof xhc) {
                        xhc xhcVar = (xhc) whcVar2;
                        if (xhcVar == whcVar) {
                            i2 = arrayList.size();
                        }
                        TLRPC.TL_message V5 = yv1.V5(message);
                        if (!TextUtils.isEmpty(xhcVar.attachPath)) {
                            V5.attachPath = xhcVar.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            V5.attachPath = message.attachPath;
                        }
                        V5.media = xhcVar.media;
                        V5.noforwards = true;
                        arrayList.add(new dc7(messageObject.K1, V5, false, true));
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
        e21 e21Var = yv1Var2.Kc;
        if (e21Var != null) {
            e21Var.a(true);
            yv1Var2.Kc = null;
        }
        if (pd2Var.getMessageObject() == null) {
            yv1Var2.Kc = null;
            nr1Var = null;
        } else {
            nr1Var = new nr1(yv1Var2, pd2Var.getMessageObject().j1(), pd2Var, b);
            yv1Var2.Kc = nr1Var;
        }
        i = ((e) this.a).currentAccount;
        h7b v = h7b.v(i, false);
        Objects.requireNonNull(nr1Var);
        jp1 jp1Var = new jp1(nr1Var, (byte) 11);
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = org.telegram.messenger.a.b;
        }
        ule F = h7b.F();
        if (messageObject == null || context == null) {
            yl7Var = null;
        } else {
            long E0 = dc7.E0(messageObject.k);
            int j1 = messageObject.j1();
            e7c e7cVar = new e7c();
            e7cVar.peer = mk7.w1(v.a).n1(E0);
            e7cVar.msg_id = j1;
            n8e n8eVar = new n8e();
            JSONObject u = ny0.u(F, false);
            if (u != null) {
                d0c d0cVar = new d0c();
                n8eVar.theme_params = d0cVar;
                d0cVar.data = u.toString();
            }
            n8eVar.invoice = e7cVar;
            yl7Var = new yl7(v, ConnectionsManager.getInstance(v.a).sendRequest(n8eVar, new rv0((Object) v, (Object) messageObject, (Object) e7cVar, (Object) jp1Var, (byte) 23)), (byte) 24);
        }
        if (yl7Var != null) {
            nr1Var.b = yl7Var;
            nr1Var.d();
        }
    }

    @Override // id2
    public final void u0(pd2 pd2Var, f18 f18Var) {
        TLRPC.Message message;
        if (pd2Var == null) {
            f18Var.run();
            return;
        }
        dc7 messageObject = pd2Var.getMessageObject();
        if (messageObject == null || ((messageObject.B4() && !messageObject.m3()) || (message = messageObject.k) == null || message.rich_message == null)) {
            f18Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x068d, code lost:
    
        if (r9.paid_reactions_available == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0693, code lost:
    
        if (r7.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x06cd, code lost:
    
        if (r5.f != null) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x06d5, code lost:
    
        if (qe2.p0(r5.e) == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x06db, code lost:
    
        if (r7.isEmpty() != false) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09b3 A[LOOP:3: B:262:0x09b1->B:263:0x09b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a1f  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a39  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0ac5  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0953  */
    @Override // id2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        ns8 ns8Var;
        TLRPC.PollAnswer pollAnswer2;
        ns8 ns8Var2;
        yv1 yv1Var;
        ks8 ks8Var;
        dc7 dc7Var;
        kn0 kn0Var;
        ks8 ks8Var2;
        boolean z;
        boolean z2;
        ns8 ns8Var3;
        ArrayList arrayList;
        sm1 sm1Var;
        yv1 yv1Var2;
        dc7 dc7Var2;
        ArrayList arrayList2;
        int size;
        int i;
        ViewGroup viewGroup;
        ns8 ns8Var4;
        boolean z3;
        k2d k2dVar;
        l2d l2dVar;
        dxb dxbVar;
        boolean z4;
        byte[] bArr;
        ks8 ks8Var3;
        hmc hmcVar;
        boolean z5;
        ns8 ns8Var5;
        ArrayList arrayList3;
        byte[] bArr2;
        TLRPC.PollAnswer pollAnswer3;
        boolean z6;
        String str;
        ArrayList<hmc> arrayList4;
        ks8 ks8Var4;
        yv1 yv1Var3 = this.a;
        if (yv1Var3.getParentActivity() != null && yv1Var3.getParentActivity() != null) {
            an5 an5Var = yv1Var3.Q1;
            if (an5Var != null && an5Var.c0) {
                an5Var.f(true);
            }
            bu1 bu1Var = yv1Var3.U1;
            if (bu1Var != null && bu1Var.c0) {
                bu1Var.f(true);
            }
            dc7 primaryMessageObject = pd2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia r1 = dc7.r1(primaryMessageObject);
            if (primaryMessageObject != null && (r1 instanceof TLRPC.TL_messageMediaPoll)) {
                yv1Var3.A5 = primaryMessageObject;
                yv1Var3.B5 = null;
                ns8 ns8Var6 = new ns8(yv1Var3.getParentActivity(), yv1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                ns8Var6.P = pd2Var;
                ns8Var6.T = bArr3;
                dc7 messageObject = pd2Var.getMessageObject();
                ns8Var6.L = messageObject;
                ns8Var6.M = messageObject != null && messageObject.c4();
                pd2 pd2Var2 = ns8Var6.P;
                byte b = 24;
                ks8 ks8Var5 = ns8Var6.d;
                if (pd2Var2 != null) {
                    ns8Var6.Q = yv1Var3.Y9 - nm.M(4.0f);
                    ns8Var6.R = pd2Var.h;
                    if (pd2Var.getParent() instanceof View) {
                        View view = (View) pd2Var.getParent();
                        ns8Var6.Q = view.getY() + ns8Var6.Q;
                        ns8Var6.R = view.getY() + ns8Var6.R;
                    }
                    int width = ns8Var6.P.getWidth();
                    int height = ns8Var6.P.getHeight();
                    ns8Var6.P.getHeight();
                    ls8 ls8Var = new ls8(ns8Var6, ns8Var6.getContext(), t9f.w0, ns8Var6.P.getResourcesProvider(), bArr3, width, height);
                    ns8Var = ns8Var6;
                    ns8Var.N = ls8Var;
                    ns8Var.P.t0(ls8Var);
                    ns8Var.N.u0(ns8Var.P);
                    ns8Var.N.setDelegate(new yji(b));
                    ls8 ls8Var2 = ns8Var.N;
                    dc7 dc7Var3 = ns8Var.L;
                    xb7 currentMessagesGroup = ns8Var.P.getCurrentMessagesGroup();
                    pd2 pd2Var3 = ns8Var.P;
                    ls8Var2.P3(dc7Var3, currentMessagesGroup, pd2Var3.I, pd2Var3.H, pd2Var3.J, false);
                    ls8 ls8Var3 = ns8Var.N;
                    ls8Var3.k6 = bArr3;
                    ks8Var5.addView(ls8Var3, new FrameLayout.LayoutParams(ns8Var.P.getWidth(), height, 51));
                    ms8 ms8Var = new ms8(ns8Var.getContext(), t9f.w0, ns8Var.P.getResourcesProvider(), width, height, (byte) 0);
                    ns8Var.O = ms8Var;
                    ns8Var.P.v0(ms8Var);
                    ns8Var.P.t0(ns8Var.O);
                    ns8Var.O.u0(ns8Var.P);
                    ns8Var.O.setDelegate(new jbi(b));
                    ms8 ms8Var2 = ns8Var.O;
                    dc7 dc7Var4 = ns8Var.L;
                    xb7 currentMessagesGroup2 = ns8Var.P.getCurrentMessagesGroup();
                    pd2 pd2Var4 = ns8Var.P;
                    ms8Var2.P3(dc7Var4, currentMessagesGroup2, pd2Var4.I, pd2Var4.H, pd2Var4.J, false);
                    ks8Var5.addView(ns8Var.O, new FrameLayout.LayoutParams(ns8Var.P.getWidth(), height, 51));
                } else {
                    ns8Var = ns8Var6;
                }
                os1 os1Var = ns8Var.f;
                os1Var.bringToFront();
                ks8 ks8Var6 = ns8Var.e;
                ks8Var6.bringToFront();
                ns8Var.n.bringToFront();
                os1Var.w(false);
                Activity activity = ns8Var.a;
                View view2 = new View(activity);
                ule uleVar = ns8Var.b;
                h16 J = h16.J(ks8Var5, uleVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) dc7.r1(ns8Var.L);
                ns8Var.Z = dc7.k5(tL_messageMediaPoll);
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
                kn0 kn0Var2 = ns8Var.K;
                if (pollAnswer2 != null) {
                    gmc gmcVar = tL_messageMediaPoll.poll;
                    boolean z7 = (gmcVar.closed || gmcVar.revoting_disabled) ? false : true;
                    boolean z8 = gmcVar.multiple_choice;
                    ArrayList arrayList5 = new ArrayList();
                    jmc jmcVar = tL_messageMediaPoll.results;
                    if (jmcVar == null || (arrayList4 = jmcVar.results) == null) {
                        z4 = z8;
                        bArr = bArr3;
                        ks8Var3 = ks8Var5;
                        hmcVar = null;
                        z5 = false;
                    } else {
                        int size2 = arrayList4.size();
                        z4 = z8;
                        int i3 = 0;
                        z5 = false;
                        hmc hmcVar2 = null;
                        while (i3 < size2) {
                            hmc hmcVar3 = arrayList4.get(i3);
                            int i4 = i3 + 1;
                            hmc hmcVar4 = hmcVar3;
                            ArrayList<hmc> arrayList6 = arrayList4;
                            boolean equals = Arrays.equals(hmcVar4.option, bArr3);
                            if (equals) {
                                hmcVar2 = hmcVar4;
                            }
                            byte[] bArr4 = bArr3;
                            if (hmcVar4.chosen) {
                                if (equals) {
                                    z5 = true;
                                }
                                ArrayList<TLRPC.PollAnswer> arrayList7 = tL_messageMediaPoll.poll.answers;
                                int size3 = arrayList7.size();
                                ks8Var4 = ks8Var5;
                                int i5 = 0;
                                while (i5 < size3) {
                                    TLRPC.PollAnswer pollAnswer4 = arrayList7.get(i5);
                                    int i6 = i5 + 1;
                                    ArrayList<TLRPC.PollAnswer> arrayList8 = arrayList7;
                                    TLRPC.PollAnswer pollAnswer5 = pollAnswer4;
                                    int i7 = size3;
                                    if (Arrays.equals(pollAnswer5.option, hmcVar4.option)) {
                                        arrayList5.add(pollAnswer5);
                                    }
                                    size3 = i7;
                                    arrayList7 = arrayList8;
                                    i5 = i6;
                                }
                            } else {
                                ks8Var4 = ks8Var5;
                            }
                            arrayList4 = arrayList6;
                            i3 = i4;
                            bArr3 = bArr4;
                            ks8Var5 = ks8Var4;
                        }
                        bArr = bArr3;
                        ks8Var3 = ks8Var5;
                        hmcVar = hmcVar2;
                    }
                    if (hmcVar == null || hmcVar.voters <= 0 || !dc7.A(tL_messageMediaPoll)) {
                        ns8Var5 = ns8Var;
                        arrayList3 = arrayList5;
                        dc7Var = primaryMessageObject;
                        bArr2 = bArr;
                        ks8Var = ks8Var3;
                    } else {
                        sf9 sf9Var = new sf9(yv1Var3.getCurrentAccount(), uleVar, activity);
                        h16 M = J.M();
                        M.W(yle.q1(0.06f, yle.u0(yle.y8, uleVar)));
                        an0 k = awg.k(uleVar);
                        View view3 = M.I;
                        arrayList3 = arrayList5;
                        byte b2 = 0;
                        if (view3 != null) {
                            in0 c = kn0Var2.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, fj6.M0(2131753710, null), new hp1(J, b2), false);
                        M.k();
                        ns8Var5 = ns8Var;
                        dc7Var = primaryMessageObject;
                        byte[] bArr5 = bArr;
                        ks8Var = ks8Var3;
                        View a = sf9Var.a(yv1Var3, dc7.E0(ns8Var.L.k), ns8Var.L.j1(), bArr5, hmcVar.voters, new ca5((Object) ns8Var, (Object) yv1Var3, (byte) 23));
                        yv1Var3 = yv1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        sf9Var.setMinimumHeight(nm.M(48.0f));
                        sf9Var.setText(fj6.G(hmcVar.voters, "PollVotesCount", new Object[0]));
                        sf9Var.a.d(hmcVar.recent_voters, false);
                        sf9Var.setLayoutParams(euh.o(-1, 48));
                        int i8 = yle.C5;
                        qw9 W = yle.W(yle.v0(null, i8, false), 12, 0);
                        wme M2 = ane.M(i8);
                        sf9Var.setBackground(W);
                        ane.j(sf9Var, W, null, M2, null);
                        sf9Var.setOnClickListener(new wy5(J, M, (byte) 27));
                        J.q(sf9Var);
                        J.k();
                    }
                    if (!z7) {
                        yv1Var = yv1Var3;
                        pollAnswer3 = pollAnswer2;
                        ns8Var2 = ns8Var5;
                    } else if (z5) {
                        CharSequence M0 = fj6.M0(2131743239, null);
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        ns8Var2 = ns8Var5;
                        Runnable hs8Var = new hs8(ns8Var2, z4, yv1Var3, arrayList3, pollAnswer6);
                        yv1Var = yv1Var3;
                        pollAnswer3 = pollAnswer6;
                        J.b(R.drawable.msg_unvote, M0, hs8Var, false);
                    } else {
                        yv1Var = yv1Var3;
                        pollAnswer3 = pollAnswer2;
                        ns8Var2 = ns8Var5;
                        if (rs8.a(ns8Var2.L) == 0) {
                            J.b(R.drawable.msg_select, fj6.M0(2131746687, null), new hs8(ns8Var2, z4, pollAnswer3, yv1Var, arrayList3), false);
                        }
                    }
                    byte b3 = 22;
                    if (yv1Var.U4()) {
                        J.b(R.drawable.menu_reply, fj6.M0(2131746701, null), new s28(ns8Var2, yv1Var, pollAnswer3, b3), false);
                    }
                    if (dc7.E0(ns8Var2.L.k) >= 0 || pollAnswer3.option == null) {
                        kn0Var = kn0Var2;
                        z6 = false;
                        str = null;
                    } else {
                        mk7 w1 = mk7.w1(ns8Var2.L.K1);
                        kn0Var = kn0Var2;
                        String q = gj3.q(w1.f2(dc7.E0(ns8Var2.L.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(w1.S2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-dc7.E0(ns8Var2.L.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(ns8Var2.L.j1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        String sb2 = sb.toString();
                        str = null;
                        CharSequence M02 = fj6.M0(2131751685, null);
                        Runnable oc8Var = new oc8(ns8Var2, sb2, b3);
                        z6 = false;
                        J.b(R.drawable.msg_link, M02, oc8Var, false);
                    }
                    J.b(R.drawable.msg_copy, fj6.M0(2131751690, str), new oc8(ns8Var2, pollAnswer3, (byte) 23), z6);
                    ukc ukcVar = pollAnswer3.added_by;
                    if (ukcVar != null) {
                        long n = gj3.n(ukcVar);
                        long e = t9f.h(ns8Var2.L.K1).e();
                        yv1 yv1Var4 = yv1Var;
                        long currentTime = ConnectionsManager.getInstance(ns8Var2.L.K1).getCurrentTime();
                        long g = mk7.w1(ns8Var2.L.K1).r4.c0.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!dc7.z3(ns8Var2.L.k)) {
                            gmc gmcVar2 = tL_messageMediaPoll.poll;
                            if (!gmcVar2.closed && (gmcVar2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, fj6.M0(2131751521, null), new oc8(ns8Var2, bArr2, (byte) 24), true);
                            }
                        }
                        J.k();
                        TLObject f2 = mk7.w1(ns8Var2.L.K1).f2(n);
                        SpannableStringBuilder W2 = nm.W2(fj6.V(null, null, 2131746712, gj3.t(f2), fj6.x(pollAnswer3.date, true)));
                        yv1Var = yv1Var4;
                        oj6 oj6Var = new oj6((Object) ns8Var2, n, (Object) yv1Var, (byte) 25);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i9 = yle.c6;
                        ule uleVar2 = J.d;
                        qw9 W3 = yle.W(yle.u0(i9, uleVar2), 0, 12);
                        wme M3 = ane.M(i9);
                        frameLayout.setBackground(W3);
                        ane.j(frameLayout, W3, null, M3, uleVar2);
                        cg0 cg0Var = new cg0(context);
                        cg0Var.setRoundRadius(nm.M(17.0f));
                        sd0 sd0Var = new sd0((ule) null);
                        sd0Var.n(f2);
                        cg0Var.g(f2, sd0Var);
                        frameLayout.addView(cg0Var, euh.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        ane.X(textView, yle.d5, uleVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(W2);
                        textView.setMaxWidth(nm.M(150.0f));
                        textView.setLineSpacing(nm.M(3.0f), 1.0f);
                        frameLayout.addView(textView, euh.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new wy5(J, oj6Var, (byte) 2));
                        J.r(frameLayout, euh.o(-1, -2));
                    }
                } else {
                    ns8Var2 = ns8Var;
                    yv1Var = yv1Var3;
                    ks8Var = ks8Var5;
                    dc7Var = primaryMessageObject;
                    kn0Var = kn0Var2;
                }
                J.W(yle.q1(0.06f, yle.u0(yle.y8, uleVar)));
                kn0 kn0Var3 = kn0Var;
                J.T(kn0Var3, awg.k(uleVar), false);
                J.b0();
                ViewGroup viewGroup2 = J.H;
                ns8Var2.V = viewGroup2;
                viewGroup2.setPivotX(0.0f);
                ns8Var2.V.setPivotY(0.0f);
                ks8Var6.addView(ns8Var2.V, euh.e(-2, -2, 51));
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                yv1Var.Q6(dc7Var, arrayList9, arrayList10, arrayList11);
                sm1 sm1Var2 = new sm1(yv1Var, (byte) 11);
                dc7 dc7Var5 = ns8Var2.L;
                ArrayList arrayList12 = yv1Var.getMediaDataController().n;
                boolean z9 = (yv1Var.C() || yv1Var.f8() || yv1Var.f != null || !dc7Var5.H2() || (qe2.T(yv1Var.e) && !yv1Var.e.megagroup) || qe2.p0(yv1Var.e) || arrayList12.isEmpty() || !dc7Var5.k.reactions.can_see_list || dc7Var5.y4()) ? false : true;
                if (dc7Var5.y3()) {
                    ks8Var2 = ks8Var6;
                    dxb P0 = yv1Var.getMessagesController().P0(-dc7Var5.d1());
                    if (P0 != null) {
                        if (!yv1Var.C()) {
                            if (yv1Var.k4 != 5) {
                                if (!yv1Var.f8()) {
                                    if (dc7Var5.q4()) {
                                        if (P0.available_reactions instanceof azb) {
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    ks8Var2 = ks8Var6;
                    if (!dc7Var5.y4() && yv1Var.k4 != 5 && !yv1Var.C() && !yv1Var.f8() && dc7Var5.q4()) {
                        if ((r9 = yv1Var.y8) != null) {
                        }
                    }
                    z = false;
                }
                boolean z10 = z;
                boolean z11 = (z9 || yv1Var.f8() || yv1Var.e == null || !dc7Var5.c4() || !dc7Var5.D4() || dc7Var5.m3() || dc7Var5.B4() || dc7Var5.A4() || dc7Var5.k.media_unread || dc7Var5.T4() || ConnectionsManager.getInstance(yv1Var.getCurrentAccount()).getCurrentTime() - dc7Var5.k.date >= yv1Var.getMessagesController().r4.g1.f() || (!qe2.n0(yv1Var.e) && qe2.T(yv1Var.e)) || (dxbVar = yv1Var.y8) == null || dxbVar.participants_count > yv1Var.getMessagesController().r4.f1.f() || (dc7Var5.k.action instanceof uec) || yv1Var.k4 == 3 || !dc7Var5.z() || qe2.p0(yv1Var.e)) ? false : true;
                if (yv1Var.e != null && !dc7Var5.b4() && qe2.p0(yv1Var.e) && qe2.A(yv1Var.getCurrentAccount(), yv1Var.e, 24)) {
                    long j = yv1Var.e.linked_monoforum_id;
                    dc7Var5.d1();
                }
                if (!z9 && yv1Var.e == null && yv1Var.h == null && (k2dVar = yv1Var.f) != null && !faf.D(k2dVar) && !faf.B(yv1Var.f) && !faf.u(yv1Var.f)) {
                    k2d k2dVar2 = yv1Var.f;
                    if (!k2dVar2.bot && !faf.C(k2dVar2.id) && (((l2dVar = yv1Var.z8) == null || !l2dVar.read_dates_private) && !yv1Var.f8() && dc7Var5.c4() && dc7Var5.D4() && !dc7Var5.m3() && !dc7Var5.B4() && !dc7Var5.A4() && !dc7Var5.k.media_unread && !dc7Var5.T4() && yv1Var.getConnectionsManager().getCurrentTime() - dc7Var5.k.date < yv1Var.getMessagesController().r4.h1.f() && !(dc7Var5.k.action instanceof uec))) {
                        z2 = true;
                        k2d k2dVar3 = yv1Var.f;
                        boolean z12 = ((k2dVar3 == null && (faf.B(k2dVar3) || faf.u(yv1Var.f))) || yv1Var.f8() || !dc7Var5.l3() || (dc7Var5.k.action instanceof uec)) ? false : true;
                        h16 J2 = h16.J(ks8Var, yv1Var.getResourceProvider(), null, !z9 || z11);
                        if (z11) {
                            ns8Var3 = ns8Var2;
                            arrayList = arrayList11;
                            sm1Var = sm1Var2;
                            yv1Var2 = yv1Var;
                            dc7Var2 = dc7Var5;
                            arrayList2 = arrayList10;
                            if (z2) {
                                J2.r(new ed7(ns8Var3.getContext(), 0, dc7Var2, new fs8(ns8Var3, (byte) 1), ns8Var3.b), euh.o(-1, 36));
                                J2.k();
                            } else if (z12) {
                                J2.r(new ed7(ns8Var3.getContext(), 1, dc7Var2, new fs8(ns8Var3, (byte) 2), ns8Var3.b), euh.o(-1, 36));
                                J2.k();
                            }
                        } else {
                            kd7 kd7Var = new kd7(ns8Var2.getContext(), yv1Var.getCurrentAccount(), dc7Var5, yv1Var.e);
                            FrameLayout frameLayout2 = new FrameLayout(ns8Var2.getContext());
                            frameLayout2.addView(kd7Var, euh.c(36.0f, -1));
                            h16 M4 = J2.M();
                            a8 a8Var = new a8(0, ns8Var2.b, ns8Var2.getContext(), true, false);
                            a8Var.setItemHeight(44);
                            ns8 ns8Var7 = ns8Var2;
                            a8Var.k(fj6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                            a8Var.getTextView().setPadding(fj6.a0 ? 0 : nm.M(40.0f), 0, fj6.a0 ? nm.M(40.0f) : 0, 0);
                            FrameLayout frameLayout3 = new FrameLayout(ns8Var7.getContext());
                            dc7Var2 = dc7Var5;
                            LinearLayout linearLayout = new LinearLayout(ns8Var7.getContext());
                            ane.h(yle.A8, uleVar, linearLayout);
                            linearLayout.setOrientation(1);
                            yv1 yv1Var5 = yv1Var;
                            ch9 a2 = kd7Var.a();
                            frameLayout3.addView(a8Var);
                            linearLayout.addView(frameLayout3);
                            linearLayout.addView(new j8(ns8Var7.getContext(), uleVar), euh.o(-1, 8));
                            frameLayout3.setOnClickListener(new is8(J2, (byte) 0));
                            arrayList = arrayList11;
                            sm1Var = sm1Var2;
                            arrayList2 = arrayList10;
                            yv1Var2 = yv1Var5;
                            js8 js8Var = new js8(ns8Var7, kd7Var, yv1Var2, a2, linearLayout, J2, M4, (byte) 0);
                            J2 = J2;
                            ns8Var3 = ns8Var7;
                            kd7Var.setOnClickListener(js8Var);
                            linearLayout.addView(a2, euh.o(-1, -2));
                            M4.q(linearLayout);
                            J2.q(frameLayout2);
                            J2.k();
                        }
                        size = arrayList9.size();
                        i = 0;
                        while (i < size) {
                            J2.b(((Integer) arrayList9.get(i)).intValue(), (CharSequence) arrayList2.get(i), new nb5((Object) ns8Var3, (Object) sm1Var, ((Integer) arrayList.get(i)).intValue(), (byte) 28), false);
                            i++;
                            arrayList9 = arrayList9;
                        }
                        J2.W(yle.q1(0.06f, yle.u0(yle.y8, uleVar)));
                        J2.T(kn0Var3, awg.k(uleVar), false);
                        J2.b0();
                        ViewGroup viewGroup3 = J2.H;
                        ns8Var3.X = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        ns8Var3.X.setPivotY(0.0f);
                        ViewGroup viewGroup4 = ks8Var2;
                        viewGroup4.addView(ns8Var3.X, euh.e(-2, -2, 51));
                        viewGroup = ns8Var3.X;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new c18(ns8Var3, (byte) 19));
                            ns8Var3.X.setOnTouchListener(new b7(ns8Var3, (byte) 13));
                        }
                        if (z10) {
                            ns8Var4 = ns8Var3;
                            z3 = true;
                        } else {
                            yv1 yv1Var6 = yv1Var2;
                            ne9 ne9Var = new ne9((yv1Var2.getUserConfig().e() > yv1Var2.a() ? 1 : (yv1Var2.getUserConfig().e() == yv1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, yv1Var2.getCurrentAccount(), ns8Var3.b, ns8Var3.getContext(), yv1Var6);
                            ne9Var.a = true;
                            ne9Var.setPadding(nm.M(4.0f) + (fj6.a0 ? 0 : 24), nm.M(4.0f), nm.M(4.0f) + (fj6.a0 ? 24 : 0), nm.M(22.0f));
                            ns8Var4 = ns8Var3;
                            dc7 dc7Var6 = dc7Var2;
                            ne9Var.setDelegate(new zzf(ns8Var4, yv1Var6, dc7Var6, ne9Var, (byte) 14));
                            ns8Var4.U = ne9Var;
                            viewGroup4.addView(ne9Var, euh.e(-2, (int) ((ne9Var.getTopOffset() / nm.p) + 52.0f + 22.0f), 51));
                            dxb dxbVar2 = yv1Var6.y8;
                            z3 = true;
                            ne9Var.m(dc7Var6, dxbVar2, true);
                            ns8Var4.U.setTransitionProgress(1.0f);
                        }
                        ns8Var4.e();
                        ns8Var4.i0 = new vu1(this, (byte) 0);
                        ns8Var4.show();
                        return z3;
                    }
                }
                z2 = false;
                k2d k2dVar32 = yv1Var.f;
                if (k2dVar32 == null) {
                }
                h16 J22 = h16.J(ks8Var, yv1Var.getResourceProvider(), null, !z9 || z11);
                if (z11) {
                }
                size = arrayList9.size();
                i = 0;
                while (i < size) {
                }
                J22.W(yle.q1(0.06f, yle.u0(yle.y8, uleVar)));
                J22.T(kn0Var3, awg.k(uleVar), false);
                J22.b0();
                ViewGroup viewGroup32 = J22.H;
                ns8Var3.X = viewGroup32;
                viewGroup32.setPivotX(0.0f);
                ns8Var3.X.setPivotY(0.0f);
                ViewGroup viewGroup42 = ks8Var2;
                viewGroup42.addView(ns8Var3.X, euh.e(-2, -2, 51));
                viewGroup = ns8Var3.X;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z10) {
                }
                ns8Var4.e();
                ns8Var4.i0 = new vu1(this, (byte) 0);
                ns8Var4.show();
                return z3;
            }
        }
        return false;
    }

    @Override // id2
    public final String w(long j) {
        ukc ukcVar;
        String D0;
        yv1 yv1Var = this.a;
        if (!faf.w(yv1Var.f)) {
            bxb bxbVar = yv1Var.e;
            if (bxbVar != null && !qe2.V(bxbVar) && (D0 = yv1Var.getMessagesController().D0(yv1Var.e.id, j)) != null) {
                return D0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = yv1Var.v4;
            if (tL_forumTopic != null && (ukcVar = tL_forumTopic.from_id) != null && (ukcVar.user_id == j || ukcVar.channel_id == j || ukcVar.chat_id == j)) {
                return fj6.M0(2131743437, null);
            }
        }
        return null;
    }

    @Override // id2
    public final void w0(pd2 pd2Var, long j) {
        Bundle k = zt6.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, pd2Var.getMessageObject(), null)) {
            eVar.presentFragment(new yv1(k));
        }
    }

    @Override // id2
    public final boolean x0(pd2 pd2Var) {
        int i;
        dc7 messageObject;
        TLRPC.Message message;
        if (pd2Var == null) {
            return false;
        }
        yv1 yv1Var = this.a;
        if (yv1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) yv1Var).currentAccount;
        if (!mk7.w1(i).I4() || (messageObject = pd2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.M2 || message.translatedRichMessage == null) {
            return messageObject.u(yv1Var.e);
        }
        return false;
    }

    @Override // id2
    public final void x1(pd2 pd2Var, int i) {
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        k2d k2dVar;
        String f;
        int i4;
        k2d k2dVar2;
        int i5;
        d5d d5dVar;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        dc7 messageObject = pd2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            e21 e21Var = this.a.Kc;
            if (e21Var != null) {
                e21Var.a(true);
            }
            this.a.Kc = pd2Var.getMessageObject() != null ? new fv1(this, pd2Var, (byte) 2) : null;
            yv1 yv1Var = this.a;
            final e21 e21Var2 = yv1Var.Kc;
            final Activity parentActivity = yv1Var.getParentActivity();
            final ule resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            e21Var2.d();
            e21Var2.b = new to0(atomicBoolean, (byte) 0);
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
            bxb O0 = mk7.w1(t9f.w0).O0(Long.valueOf(-messageObject.d1()));
            final boolean z = O0 != null && qe2.V(O0);
            final long j = messageObject.k.date * 1000;
            mp0.e(messageObject, new ubf(atomicBoolean, e21Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: uo0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ e21 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ ule g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // ubf
                public final void a(Object obj) {
                    phd phdVar = (phd) obj;
                    if (this.a.get()) {
                        return;
                    }
                    this.b.b();
                    boolean z2 = phdVar instanceof qhd;
                    boolean z3 = this.c;
                    String str = this.d;
                    TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway3 = this.e;
                    Activity activity = this.f;
                    ule uleVar = this.g;
                    if (z2) {
                        xo0.d(z3, str, (qhd) phdVar, tL_messageMediaGiveaway3, activity, uleVar);
                    } else if (phdVar instanceof rhd) {
                        xo0.e(z3, str, (rhd) phdVar, tL_messageMediaGiveaway3, activity, uleVar);
                    }
                }
            }, new no0(atomicBoolean, e21Var2, r7 ? (byte) 1 : (byte) 0));
            return;
        }
        if (i == 21) {
            org.telegram.messenger.a.t();
            boolean z2 = z21.a;
            org.telegram.messenger.a.q();
            f21.u(this.a.getParentActivity(), z21.g);
            return;
        }
        if (i == 84) {
            this.a.Va(pd2Var);
            return;
        }
        if (i == 80) {
            yv1 yv1Var2 = this.a;
            bo boVar = at8.K1;
            if (yv1Var2.getParentActivity() != null) {
                yv1Var2.showDialog(new at8(yv1Var2.getContext(), yv1Var2.getCurrentAccount(), messageObject, yv1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (d5dVar = messageMedia4.webpage) == null || d5dVar.cached_page == null) {
                return;
            }
            x02 x02Var = this.a.g4;
            if (x02Var != null) {
                String str = d5dVar.url;
                ef4 ef4Var = x02Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(ef4Var.a) || uptimeMillis - ef4Var.b >= 1000) {
                    ef4Var.a = str;
                    ef4Var.b = uptimeMillis;
                    x02Var.a(messageObject, "open_iv", null, null, false);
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
                k2dVar2 = mk7.w1(i5).b2(Long.valueOf(j2));
            } else {
                k2dVar2 = null;
            }
            yv1 yv1Var3 = this.a;
            TLRPC.MessageMedia messageMedia5 = messageObject.k.media;
            String str2 = messageMedia5.phone_number;
            String str3 = messageMedia5.vcard;
            String str4 = messageMedia5.first_name;
            String str5 = messageMedia5.last_name;
            if (k2dVar2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", k2dVar2.id);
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
                yv1Var3.showDialog(new rh8(yv1Var3, null, k2dVar2, null, file, kh8.i(str2, false), str4, str5, yv1Var3.Na));
                return;
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new yv1(zt6.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                k2dVar = mk7.w1(i4).b2(Long.valueOf(j3));
            } else {
                k2dVar = null;
            }
            if (k2dVar != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    f = messageObject.a2.toString();
                } else if (TextUtils.isEmpty(k2dVar.phone)) {
                    String str6 = dc7.s1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? kh8.g().f(str6) : fj6.M0(2131747364, null);
                } else {
                    f = mob.l(new StringBuilder("+"), k2dVar.phone, kh8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", k2dVar.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new cw2(bundle2));
                return;
            }
            return;
        }
        if (i == 23 || i == 24) {
            r7 = i == 24;
            TLRPC.Message message2 = messageObject.k;
            d5d d5dVar2 = (message2 == null || (messageMedia = message2.media) == null) ? null : messageMedia.webpage;
            if (d5dVar2 == null || d5dVar2.url == null) {
                return;
            }
            Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(d5dVar2.url);
            e21 e21Var3 = this.a.Kc;
            if (e21Var3 != null) {
                e21Var3.a(true);
            }
            this.a.Kc = pd2Var.getMessageObject() != null ? new fv1(this, pd2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (zz6.e0(i2).r0(group) == null) {
                    this.a.Kc.d();
                    e3e e3eVar = new e3e();
                    yac yacVar = new yac();
                    yacVar.short_name = group;
                    e3eVar.stickerset = yacVar;
                    i3 = ((e) this.a).currentAccount;
                    this.a.Kc.b = new xe((Object) this, ConnectionsManager.getInstance(i3).sendRequest(e3eVar, new la1(this, r7, b)), (byte) 22);
                    return;
                }
            }
            f21.t(this.a.getParentActivity(), Uri.parse(d5dVar2.url), true, true, false, this.a.Kc, null, false, true, false, false);
            return;
        }
        if (messageObject.E4()) {
            this.a.ja(messageObject, false, false);
            if (messageObject.T0 != null) {
                e21 e21Var4 = this.a.Kc;
                if (e21Var4 != null) {
                    e21Var4.a(true);
                }
                this.a.Kc = pd2Var.getMessageObject() != null ? new fv1(this, pd2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                yv1 yv1Var4 = this.a;
                f21.t(parentActivity2, parse, true, false, false, yv1Var4.Kc, null, false, yv1Var4.getMessagesController().r4.S2.f, false, false);
                return;
            }
            return;
        }
        d5d e2 = messageObject.e2();
        if (e2 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
            e2 = messageMedia2.webpage;
        }
        d5d d5dVar3 = e2;
        if (d5dVar3 != null) {
            if (d5dVar3.attributes != null) {
                for (int i6 = 0; i6 < d5dVar3.attributes.size(); i6++) {
                    if ((d5dVar3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) d5dVar3.attributes.get(i6)).storyItem) != null) {
                        storyItem.dialogId = gj3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.j1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, fgb.a(this.a.E0));
                        return;
                    }
                }
            }
            if (this.a.Ea(d5dVar3.url, pd2Var, null, messageObject.j1(), 2)) {
                return;
            }
            e21 e21Var5 = this.a.Kc;
            if (e21Var5 != null) {
                e21Var5.a(true);
            }
            this.a.Kc = pd2Var.getMessageObject() != null ? new fv1(this, pd2Var, b3) : null;
            f21.t(this.a.getParentActivity(), Uri.parse(d5dVar3.url), true, true, false, this.a.Kc, null, false, true, false, false);
        }
    }

    @Override // id2
    public final int y0() {
        yv1 yv1Var = this.a;
        es1 es1Var = yv1Var.E0;
        if (es1Var == null) {
            return 0;
        }
        return (es1Var.getMeasuredHeight() - yv1Var.E0.getPaddingBottom()) - ((int) yv1Var.Y9);
    }

    @Override // id2
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
        e(pd2Var, z, false, z2);
    }

    @Override // id2
    public final void z(pd2 pd2Var, float f, float f2) {
        yv1 yv1Var = this.a;
        yv1Var.f6(pd2Var, false, false, f, f2, true, false, false);
        yv1Var.E0.getClass();
        yv1Var.Xc(RecyclerView.U(pd2Var));
    }

    @Override // id2
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !f21.j(str, false, false)) ? z : true;
        yv1 yv1Var = this.a;
        x02 x02Var = yv1Var.g4;
        if (x02Var != null) {
            x02Var.b(pd2Var.getMessageObject(), str);
        }
        e21 e21Var = yv1Var.Kc;
        if (e21Var != null) {
            e21Var.a(true);
        }
        yv1Var.Kc = pd2Var.getMessageObject() == null ? null : new fv1(this, pd2Var, (byte) 6);
        if (z2 || f21.g(parse, false, null)) {
            f21.t(yv1Var.getParentActivity(), parse, true, true, false, yv1Var.Kc, null, false, true, false, false);
        } else {
            qk.o0(yv1Var, str, true, true, true, !z2, yv1Var.Kc, d5dVar, yv1Var.Na);
        }
    }
}
