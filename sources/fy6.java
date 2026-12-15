// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class fy6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fy6(TLObject tLObject, ij7 ij7Var, mba mbaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = ij7Var;
        this.b = mbaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0305 A[Catch: Exception -> 0x035b, TryCatch #2 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #4, #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0321 A[Catch: Exception -> 0x035b, TryCatch #2 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #4, #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0325 A[Catch: Exception -> 0x035b, TryCatch #2 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #4, #6, #9 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [wl7, zg0] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        TLRPC.Message message;
        ViewGroup viewGroup;
        int i2;
        TLRPC.User X1;
        byte b = 6;
        byte b2 = 2;
        r5 = null;
        vi0 vi0Var = null;
        boolean z = true;
        ?? r7 = 0;
        switch (this.a) {
            case 0:
                my6 my6Var = (my6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = my6Var.C0;
                if (tL_error == null) {
                    my6Var.D0 = false;
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_stickers) tLObject).stickers);
                    ov7.f(my6Var.currentAccount).k(ov7.q5, new Object[0]);
                    return;
                }
                return;
            case 1:
                dk.c0(((ij7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_channels_inviteToChannel) this.d, Boolean.TRUE);
                return;
            case 2:
                dk.f(((ij7) this.c).currentAccount, (TLRPC.Chat) this.b, (TLRPC.TL_messages_invitedUsers) this.d);
                return;
            case 3:
                ?? r1 = (wl7) this.c;
                ?? r2 = (ArrayList) this.b;
                yd7 yd7Var = (yd7) this.d;
                int size = r2.size();
                while (r7 < size) {
                    Object obj = r2.get(r7);
                    r7++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj;
                    if (ephemeralMessage.top_msg_id == 0) {
                        TLRPC.MessageReplyHeader messageReplyHeader = ephemeralMessage.reply_to;
                        if (messageReplyHeader instanceof TLRPC.TL_messageReplyHeader) {
                            int i3 = messageReplyHeader.reply_to_top_id;
                            if (i3 != 0) {
                                messageReplyHeader.forum_topic = true;
                                ephemeralMessage.top_msg_id = i3;
                                ephemeralMessage.flags |= 2;
                            } else if (messageReplyHeader.reply_to_msg_id != 0) {
                                long n = ri3.n(ephemeralMessage.peer_id);
                                TLRPC.MessageReplyHeader messageReplyHeader2 = ephemeralMessage.reply_to;
                                boolean z2 = messageReplyHeader2.reply_to_ephemeral;
                                int i4 = messageReplyHeader2.reply_to_msg_id;
                                if (z2) {
                                    TL_ephemeral.EphemeralMessage W = r1.W(i4, n);
                                    if (W != null && (i = W.top_msg_id) != 0) {
                                        ephemeralMessage.reply_to.forum_topic = true;
                                        ephemeralMessage.top_msg_id = i;
                                        ephemeralMessage.flags |= 2;
                                    }
                                } else {
                                    TLRPC.Message c0 = r1.c0(n, i4);
                                    if (c0 != null) {
                                        int a2 = (int) xa7.a2(r1.currentAccount, c0, r1.Z(n));
                                        ephemeralMessage.top_msg_id = a2;
                                        if (a2 != 0) {
                                            ephemeralMessage.reply_to.forum_topic = true;
                                            ephemeralMessage.flags |= 2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                r1.j1(r2, true);
                yd7Var.run();
                return;
            case 4:
                dk.c0(((nga) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_messages_forwardMessages) this.d, new Object[0]);
                return;
            case 5:
                afc afcVar = (afc) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    xa7 xa7Var = (xa7) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (xa7Var != null && (message = xa7Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (xa7Var.k6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    ov7.f(afcVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                b1 b1Var = (b1) this.c;
                dk.I((Context) this.b, b1Var.c2, new vv9(b1Var, b2), (rxb) this.d);
                return;
            case 7:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                e eVar = (e) this.b;
                e eVar2 = (e) this.d;
                Drawable drawable = ActionBarLayout.w1;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarLayout.K;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (viewGroup = (ViewGroup) actionBarPopupWindow$ActionBarPopupWindowLayout.getParent()) != null) {
                    viewGroup.removeView(actionBarLayout.K);
                }
                if (actionBarLayout.h || actionBarLayout.b0) {
                    actionBarLayout.w.setScaleX(1.0f);
                    actionBarLayout.w.setScaleY(1.0f);
                    actionBarLayout.h = false;
                    actionBarLayout.K = null;
                    actionBarLayout.b0 = false;
                } else {
                    actionBarLayout.w.setTranslationX(0.0f);
                }
                actionBarLayout.k(eVar);
                eVar.setRemovingFromStack(false);
                eVar.onTransitionAnimationEnd(false, true);
                eVar2.onTransitionAnimationEnd(true, true);
                eVar2.onBecomeFullyVisible();
                return;
            case 8:
                boolean[] zArr = (boolean[]) this.c;
                k61[] k61VarArr = (k61[]) this.b;
                l69 l69Var = (l69) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                k61VarArr[0].setText(fi6.M0(2131746248, null).concat("..."));
                k61VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(wkc.t0).checkProxy(l69Var, new o(zArr, k61VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    k61VarArr[0].setText(fi6.M0(2131743471, null));
                    xyb.X(k61VarArr[0], vxb.j7, null);
                    return;
                }
            case 9:
                gt gtVar = (gt) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    gtVar.d0((TLRPC.TL_messages_archivedStickers) tLObject2);
                    return;
                }
                return;
            case 10:
                p30 p30Var = (p30) this.c;
                de deVar = (de) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                deVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_account_saveMusic.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    dj7 dj7Var = p30Var.l2;
                    if (dj7Var != null) {
                        dj7Var.c.add(0, dj7Var.d(document));
                        dj7Var.e();
                    }
                    p30Var.m2.clear();
                    p30Var.m2.addAll(p30Var.l2.c);
                    p30Var.p1.f();
                    ConnectionsManager.getInstance(p30Var.a).sendRequest(tL_account_saveMusic, null);
                    return;
                }
                return;
            case 11:
                q40 q40Var = (q40) this.c;
                n40 n40Var = (n40) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = n40Var.b;
                if (q40Var.G == 4) {
                    q40Var.B = bArr;
                    try {
                        q40Var.r();
                        if (q40Var.e) {
                            b94 b94Var = new b94(q40Var.a);
                            int i6 = mpc.m0;
                            a7f.p(!b94Var.A);
                            b94Var.C = false;
                            o94 a = b94Var.a();
                            q40Var.A = a;
                            a.y(q40Var.F);
                            o94 o94Var = q40Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            vy6 vy6Var = new vy6();
                            yy6 yy6Var = new yy6();
                            List list = Collections.EMPTY_LIST;
                            uu5 uu5Var = wu5.b;
                            fi9 fi9Var = fi9.e;
                            az6 az6Var = new az6();
                            dz6 dz6Var = dz6.d;
                            if (yy6Var.b != null && yy6Var.a == null) {
                                z = false;
                            }
                            a7f.p(z);
                            o94Var.q0(new hz6("", new xy6(vy6Var), fromFile != null ? new cz6(fromFile, null, yy6Var.a != null ? new zy6(yy6Var) : null, null, list, null, fi9Var, -9223372036854775807L) : null, new bz6(az6Var), pz6.M, dz6Var));
                            q40Var.A.a();
                        }
                        q40Var.u(5);
                        r37 r37Var = q40Var.f;
                        long k = q40Var.k();
                        byte[] bArr2 = q40Var.B;
                        r37Var.L(k, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        q40Var.h(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                vj2 vj2Var = (vj2) this.c;
                fs4 fs4Var = (fs4) this.b;
                rc3 rc3Var = (rc3) this.d;
                x40 x40Var = (x40) vj2Var.c;
                String str = gmc.a;
                zc3 zc3Var = ((j94) x40Var).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1009, new vc3(U, fs4Var, rc3Var, (byte) 23));
                return;
            case 13:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.b;
                se6 se6Var = (se6) this.d;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new uz(se6Var, b));
                    }
                    synchronized (t50.s) {
                        int i7 = t50.u - 1;
                        t50.u = i7;
                        if (i7 == 0) {
                            ScheduledExecutorService scheduledExecutorService = t50.t;
                            scheduledExecutorService.getClass();
                            scheduledExecutorService.shutdown();
                            t50.t = null;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new uz(se6Var, b));
                    }
                    synchronized (t50.s) {
                        int i8 = t50.u - 1;
                        t50.u = i8;
                        if (i8 == 0) {
                            ScheduledExecutorService scheduledExecutorService2 = t50.t;
                            scheduledExecutorService2.getClass();
                            scheduledExecutorService2.shutdown();
                            t50.t = null;
                        }
                        throw th2;
                    }
                }
            case 14:
                me0 me0Var = (me0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    me0Var.a.b(false);
                    m41.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    me0Var.finishFragment();
                    return;
                } else {
                    me0Var.a.b(false);
                    c4c.x(null, 2131743437, m41.b0(me0Var), null);
                    return;
                }
            case 15:
                yi0 yi0Var = (yi0) this.c;
                String str2 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                yi0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("version");
                    int i9 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i10 = yi0Var.b;
                    String str3 = yi0Var.a;
                    if ((str3 == null || (doa.Q(string, str3) && i9 > yi0Var.b)) && doa.Q(string, yi0.c()) && i9 > yi0.d()) {
                        if (!TextUtils.isEmpty(yi0Var.d)) {
                            try {
                                new File(yi0Var.d).delete();
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                        }
                        yi0Var.d = null;
                        yi0Var.a = string;
                        yi0Var.b = i9;
                        yi0Var.f = string2;
                        yi0Var.c = optString;
                        yi0Var.e = System.currentTimeMillis();
                        yi0Var.f();
                        if (yi0Var.b != i10) {
                            ov7.e().k(ov7.V4, new Object[0]);
                        }
                        bm.r(yi0Var.i);
                        wi0 wi0Var = yi0Var.i;
                        boolean z4 = o21.a;
                        bm.g3(wi0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (yi0Var.b == i10 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.I1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str4 = yi0Var.a;
                        if (str4 != null && (i2 = yi0Var.b) != 0) {
                            vi0Var = new vi0(str4, i2, yi0Var.c);
                        }
                        if (context == null || vi0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new ikc(context, vi0Var).show();
                            return;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = yi0Var.a;
                    if (str5 == null || yi0Var.b == 0 || !doa.Q(str5, string) || yi0Var.b != i9) {
                        if (!TextUtils.isEmpty(yi0Var.d)) {
                            try {
                                new File(yi0Var.d).delete();
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                        }
                        yi0Var.d = null;
                        if (!doa.Q(yi0.c(), string) || yi0.d() >= i9) {
                            yi0Var.a = null;
                            yi0Var.b = 0;
                            yi0Var.f = null;
                            yi0Var.c = null;
                        } else {
                            yi0Var.a = string;
                            yi0Var.b = i9;
                            yi0Var.f = string2;
                            yi0Var.c = optString;
                        }
                    } else {
                        yi0Var.f = string2;
                        yi0Var.c = optString;
                    }
                    yi0Var.e = System.currentTimeMillis();
                    yi0Var.f();
                    if (yi0Var.b != i10) {
                    }
                    bm.r(yi0Var.i);
                    wi0 wi0Var2 = yi0Var.i;
                    boolean z42 = o21.a;
                    bm.g3(wi0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    zf4.e("Failed to check for beta update at null received: " + str2, e4);
                    return;
                }
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                wf7 wf7Var = (wf7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    wf7Var.run();
                    return;
                }
                return;
            case 17:
                k5 k5Var = (k5) this.c;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                io6 io6Var = (io6) LaunchActivity.M();
                if (io6Var == null) {
                    io6Var = new io6(k5Var.a);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(io6Var);
                    }
                }
                io6Var.H1(((TLRPC.TL_inputStorePaymentAuthCode) tL_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 18:
                zk0 zk0Var = (zk0) this.c;
                yk0 yk0Var = (yk0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                TL_account.contactBirthdays contactbirthdays = new TL_account.contactBirthdays();
                contactbirthdays.contacts = yk0Var.a;
                contactbirthdays.users = arrayList5;
                zk0Var.c = xk0.b(contactbirthdays);
                return;
            case 19:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                qmc qmcVar = (qmc) this.c;
                qmc qmcVar2 = (qmc) this.d;
                if (tL_error4 != null) {
                    qmcVar.a(tL_error4);
                    return;
                } else {
                    qmcVar2.a(null);
                    return;
                }
            case 20:
                ((mba) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 21:
                TLObject tLObject5 = (TLObject) this.d;
                ij7 ij7Var = (ij7) this.c;
                mba mbaVar = (mba) this.b;
                if (tLObject5 instanceof TLRPC.TL_channels_channelParticipants) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject5;
                    ij7Var.k4(tL_channels_channelParticipants.users, false);
                    ij7Var.d4(tL_channels_channelParticipants.chats, false);
                    long e5 = wkc.h(wkc.t0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i11 = 0; i11 < tL_channels_channelParticipants.participants.size(); i11++) {
                        TLRPC.Peer peer = tL_channels_channelParticipants.participants.get(i11).peer;
                        if (peer != null && xa7.C1(peer) != e5 && (X1 = ij7Var.X1(Long.valueOf(peer.user_id))) != null && !klc.z(X1) && !X1.bot) {
                            arrayList6.add(ij7Var.m1(peer));
                        }
                    }
                    mbaVar.a(arrayList6);
                    return;
                }
                return;
            case 22:
                ((ah2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 23:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                qmc qmcVar3 = (qmc) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                    TLRPC.User user = (TLRPC.User) arrayList7.get(i12);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(user.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    cq0 cq0Var = new cq0();
                    cq0Var.a = user;
                    cq0Var.b = z5;
                    arrayList8.add(cq0Var);
                }
                qmcVar3.a(arrayList8);
                return;
            case 24:
                zs0 zs0Var = (zs0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                eq eqVar = (eq) this.d;
                if (zs0Var.y == animatorSet) {
                    zs0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) eqVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    zs0Var.d.setLayerType(2, null);
                    zs0Var.o0(zs0Var.x);
                    zs0Var.c.postOnAnimation(new vs0(zs0Var, animatorSet, r7));
                    return;
                }
                return;
            case 25:
                ju0 ju0Var = (ju0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    v11.u(context2, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject6).url);
                }
                bm.g3(new vt0(ju0Var, b), 1000L);
                return;
            case 26:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                zu0 zu0Var = (zu0) this.b;
                zArr2[0] = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    zu0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 27:
                File file2 = (File) this.c;
                int[] iArr = (int[]) this.b;
                bh7 bh7Var = (bh7) this.d;
                AnimatedFileNative.d(file2.getAbsolutePath(), iArr, 0L);
                bm.f3(bh7Var);
                return;
            case 28:
                zw0 zw0Var = (zw0) this.c;
                fw2 fw2Var = (fw2) this.b;
                String[] strArr = (String[]) this.d;
                zw0Var.getClass();
                int length = strArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 < length) {
                        if (zw0Var.getContext().checkSelfPermission(strArr[i13]) != 0) {
                            z = false;
                        } else {
                            i13++;
                        }
                    }
                }
                fw2Var.accept(Boolean.valueOf(z));
                return;
            default:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.c;
                String str6 = (String) this.b;
                String str7 = (String) this.d;
                try {
                    zw0 zw0Var2 = botWebViewContainer$BotWebViewProxy.a;
                    if (zw0Var2 != null) {
                        boolean z6 = zw0.R0;
                        zw0Var2.C(botWebViewContainer$BotWebViewProxy, zw0Var2.d(), str6, str7);
                        return;
                    }
                    return;
                } catch (Exception e6) {
                    zf4.g(e6, true);
                    return;
                }
        }
    }

    public /* synthetic */ fy6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ fy6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ fy6(TLRPC.TL_error tL_error, qmc qmcVar, qmc qmcVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = qmcVar;
        this.d = qmcVar2;
    }
}
