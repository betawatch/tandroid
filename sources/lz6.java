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
import org.telegram.tlgen.TLMethod_account_saveMusic;
import org.telegram.tlgen.TLMethod_channels_inviteToChannel;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
import org.telegram.tlgen.TLMethod_payments_assignPlayMarketTransaction;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class lz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lz6(TLObject tLObject, pk7 pk7Var, nda ndaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = pk7Var;
        this.b = ndaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0305 A[Catch: Exception -> 0x035b, TryCatch #2 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #4, #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0321 A[Catch: Exception -> 0x035b, TryCatch #2 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #4, #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0325 A[Catch: Exception -> 0x035b, TryCatch #2 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #4, #6, #9 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [en7, zg0] */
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
        TLRPC.User Z1;
        byte b = 6;
        r5 = null;
        vi0 vi0Var = null;
        boolean z = true;
        ?? r7 = 0;
        switch (this.a) {
            case 0:
                uz6 uz6Var = (uz6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = uz6Var.C0;
                if (tL_error == null) {
                    uz6Var.D0 = false;
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_stickers) tLObject).stickers);
                    xw7.f(uz6Var.currentAccount).k(xw7.t5, new Object[0]);
                    return;
                }
                return;
            case 1:
                dk.c0(((pk7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLMethod_channels_inviteToChannel) this.d, Boolean.TRUE);
                return;
            case 2:
                dk.f(((pk7) this.c).currentAccount, (TLRPC.Chat) this.b, (TLRPC.TL_messages_invitedUsers) this.d);
                return;
            case 3:
                ?? r1 = (en7) this.c;
                ?? r2 = (ArrayList) this.b;
                ff7 ff7Var = (ff7) this.d;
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
                                long n = qi3.n(ephemeralMessage.peer_id);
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
                                        int d2 = (int) fc7.d2(r1.currentAccount, c0, r1.Z(n));
                                        ephemeralMessage.top_msg_id = d2;
                                        if (d2 != 0) {
                                            ephemeralMessage.reply_to.forum_topic = true;
                                            ephemeralMessage.flags |= 2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                r1.k1(r2, true);
                ff7Var.run();
                return;
            case 4:
                dk.c0(((pia) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLMethod_messages_forwardMessages) this.d, new Object[0]);
                return;
            case 5:
                bic bicVar = (bic) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    fc7 fc7Var = (fc7) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (fc7Var != null && (message = fc7Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (fc7Var.s6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    xw7.f(bicVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                b1 b1Var = (b1) this.c;
                dk.I((Context) this.b, b1Var.c2, new vx9((Object) b1Var, (byte) 3), (k0c) this.d);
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
                h61[] h61VarArr = (h61[]) this.b;
                l89 l89Var = (l89) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                h61VarArr[0].setText(wi6.M0(2131746198, null).concat("..."));
                h61VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(znc.t0).checkProxy(l89Var, new o(zArr, h61VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    h61VarArr[0].setText(wi6.M0(2131743390, null));
                    r1c.X(h61VarArr[0], p0c.j7, null);
                    return;
                }
            case 9:
                gt gtVar = (gt) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    gtVar.c0((TLRPC.TL_messages_archivedStickers) tLObject2);
                    return;
                }
                return;
            case 10:
                p30 p30Var = (p30) this.c;
                de deVar = (de) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                deVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tLMethod_account_saveMusic.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    kk7 kk7Var = p30Var.l2;
                    if (kk7Var != null) {
                        kk7Var.c.add(0, kk7Var.d(document));
                        kk7Var.e();
                    }
                    p30Var.m2.clear();
                    p30Var.m2.addAll(p30Var.l2.c);
                    p30Var.p1.f();
                    ConnectionsManager.getInstance(p30Var.a).sendRequest(tLMethod_account_saveMusic, null);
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
                            int i6 = ctc.n0;
                            vaf.p(!b94Var.A);
                            b94Var.C = false;
                            o94 a = b94Var.a();
                            q40Var.A = a;
                            a.y(q40Var.F);
                            o94 o94Var = q40Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            d07 d07Var = new d07();
                            g07 g07Var = new g07();
                            List list = Collections.EMPTY_LIST;
                            jv5 jv5Var = lv5.b;
                            gk9 gk9Var = gk9.e;
                            i07 i07Var = new i07();
                            l07 l07Var = l07.d;
                            if (g07Var.b != null && g07Var.a == null) {
                                z = false;
                            }
                            vaf.p(z);
                            o94Var.q0(new p07("", new f07(d07Var), fromFile != null ? new k07(fromFile, null, g07Var.a != null ? new h07(g07Var) : null, null, list, null, gk9Var, -9223372036854775807L) : null, new j07(i07Var), x07.M, l07Var));
                            q40Var.A.a();
                        }
                        q40Var.u(5);
                        a57 a57Var = q40Var.f;
                        long k = q40Var.k();
                        byte[] bArr2 = q40Var.B;
                        a57Var.K(k, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        q40Var.h(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                vj2 vj2Var = (vj2) this.c;
                is4 is4Var = (is4) this.b;
                mc3 mc3Var = (mc3) this.d;
                x40 x40Var = (x40) vj2Var.c;
                String str = spc.a;
                uc3 uc3Var = ((j94) x40Var).a.s;
                ok U = uc3Var.U();
                uc3Var.V(U, 1009, new qc3(U, is4Var, mc3Var, (byte) 23));
                return;
            case 13:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.b;
                jf6 jf6Var = (jf6) this.d;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new vz(jf6Var, b));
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
                        handler.post(new vz(jf6Var, b));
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
                    j41.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    me0Var.finishFragment();
                    return;
                } else {
                    me0Var.a.b(false);
                    m0c.x(null, 2131743356, j41.b0(me0Var), null);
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
                    if ((str3 == null || (hqa.S(string, str3) && i9 > yi0Var.b)) && hqa.S(string, yi0.c()) && i9 > yi0.d()) {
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
                            xw7.e().k(xw7.Y4, new Object[0]);
                        }
                        bm.r(yi0Var.i);
                        wi0 wi0Var = yi0Var.i;
                        boolean z4 = l21.a;
                        bm.h3(wi0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (yi0Var.b == i10 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.L1;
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
                            new lnc(context, vi0Var).show();
                            return;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = yi0Var.a;
                    if (str5 == null || yi0Var.b == 0 || !hqa.S(str5, string) || yi0Var.b != i9) {
                        if (!TextUtils.isEmpty(yi0Var.d)) {
                            try {
                                new File(yi0Var.d).delete();
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                        }
                        yi0Var.d = null;
                        if (!hqa.S(yi0.c(), string) || yi0.d() >= i9) {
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
                    boolean z42 = l21.a;
                    bm.h3(wi0Var2, 1200000L);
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
                gg7 gg7Var = (gg7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    gg7Var.run();
                    return;
                }
                return;
            case 17:
                k5 k5Var = (k5) this.c;
                TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction = (TLMethod_payments_assignPlayMarketTransaction) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                cp6 cp6Var = (cp6) LaunchActivity.N();
                if (cp6Var == null) {
                    cp6Var = new cp6(k5Var.a);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(cp6Var);
                    }
                }
                cp6Var.P1(((TLRPC.TL_inputStorePaymentAuthCode) tLMethod_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 18:
                yk0 yk0Var = (yk0) this.c;
                xk0 xk0Var = (xk0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                TL_account.contactBirthdays contactbirthdays = new TL_account.contactBirthdays();
                contactbirthdays.contacts = xk0Var.a;
                contactbirthdays.users = arrayList5;
                yk0Var.c = wk0.b(contactbirthdays);
                return;
            case 19:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                cqc cqcVar = (cqc) this.c;
                cqc cqcVar2 = (cqc) this.d;
                if (tL_error4 != null) {
                    cqcVar.a(tL_error4);
                    return;
                } else {
                    cqcVar2.a(null);
                    return;
                }
            case 20:
                ((nda) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 21:
                TLObject tLObject5 = (TLObject) this.d;
                pk7 pk7Var = (pk7) this.c;
                nda ndaVar = (nda) this.b;
                if (tLObject5 instanceof TLRPC.TL_channels_channelParticipants) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject5;
                    pk7Var.m4(tL_channels_channelParticipants.users, false);
                    pk7Var.f4(tL_channels_channelParticipants.chats, false);
                    long e5 = znc.h(znc.t0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i11 = 0; i11 < tL_channels_channelParticipants.participants.size(); i11++) {
                        TLRPC.Peer peer = tL_channels_channelParticipants.participants.get(i11).peer;
                        if (peer != null && fc7.F1(peer) != e5 && (Z1 = pk7Var.Z1(Long.valueOf(peer.user_id))) != null && !moc.z(Z1) && !Z1.bot) {
                            arrayList6.add(pk7Var.o1(peer));
                        }
                    }
                    ndaVar.a(arrayList6);
                    return;
                }
                return;
            case 22:
                ((ah2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 23:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                cqc cqcVar3 = (cqc) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                    TLRPC.User user = (TLRPC.User) arrayList7.get(i12);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(user.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    aq0 aq0Var = new aq0();
                    aq0Var.a = user;
                    aq0Var.b = z5;
                    arrayList8.add(aq0Var);
                }
                cqcVar3.a(arrayList8);
                return;
            case 24:
                vs0 vs0Var = (vs0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                eq eqVar = (eq) this.d;
                if (vs0Var.y == animatorSet) {
                    vs0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) eqVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    vs0Var.d.setLayerType(2, null);
                    vs0Var.n0(vs0Var.x);
                    vs0Var.c.postOnAnimation(new rs0(vs0Var, animatorSet, r7));
                    return;
                }
                return;
            case 25:
                fu0 fu0Var = (fu0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    s11.u(context2, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject6).url);
                }
                bm.h3(new rt0(fu0Var, b), 1000L);
                return;
            case 26:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                vu0 vu0Var = (vu0) this.b;
                zArr2[0] = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    vu0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 27:
                File file2 = (File) this.c;
                int[] iArr = (int[]) this.b;
                li7 li7Var = (li7) this.d;
                AnimatedFileNative.d(file2.getAbsolutePath(), iArr, 0L);
                bm.g3(li7Var);
                return;
            case 28:
                vw0 vw0Var = (vw0) this.c;
                dw2 dw2Var = (dw2) this.b;
                String[] strArr = (String[]) this.d;
                vw0Var.getClass();
                int length = strArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 < length) {
                        if (vw0Var.getContext().checkSelfPermission(strArr[i13]) != 0) {
                            z = false;
                        } else {
                            i13++;
                        }
                    }
                }
                dw2Var.accept(Boolean.valueOf(z));
                return;
            default:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.c;
                String str6 = (String) this.b;
                String str7 = (String) this.d;
                try {
                    vw0 vw0Var2 = botWebViewContainer$BotWebViewProxy.a;
                    if (vw0Var2 != null) {
                        boolean z6 = vw0.R0;
                        vw0Var2.C(botWebViewContainer$BotWebViewProxy, vw0Var2.d(), str6, str7);
                        return;
                    }
                    return;
                } catch (Exception e6) {
                    zf4.g(e6, true);
                    return;
                }
        }
    }

    public /* synthetic */ lz6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ lz6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ lz6(TLRPC.TL_error tL_error, cqc cqcVar, cqc cqcVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = cqcVar;
        this.d = cqcVar2;
    }
}
