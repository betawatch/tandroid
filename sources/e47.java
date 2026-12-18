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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e47(TLObject tLObject, ep7 ep7Var, lja ljaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = ep7Var;
        this.b = ljaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0305 A[Catch: Exception -> 0x035b, TryCatch #2 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #3, #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0321 A[Catch: Exception -> 0x035b, TryCatch #2 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #3, #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0325 A[Catch: Exception -> 0x035b, TryCatch #2 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #3, #6, #9 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [kh0, sr7] */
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
        hj0 hj0Var = null;
        boolean z = true;
        ?? r7 = 0;
        switch (this.a) {
            case 0:
                l47 l47Var = (l47) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = l47Var.F0;
                if (tL_error == null) {
                    l47Var.G0 = false;
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_stickers) tLObject).stickers);
                    v18.f(l47Var.currentAccount).k(v18.q5, new Object[0]);
                    return;
                }
                return;
            case 1:
                ek.c0(((ep7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_channels_inviteToChannel) this.d, Boolean.TRUE);
                return;
            case 2:
                ek.f(((ep7) this.c).currentAccount, (TLRPC.Chat) this.b, (TLRPC.TL_messages_invitedUsers) this.d);
                return;
            case 3:
                ?? r1 = (sr7) this.c;
                ?? r2 = (ArrayList) this.b;
                uj7 uj7Var = (uj7) this.d;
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
                                long n = gl3.n(ephemeralMessage.peer_id);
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
                                        int c2 = (int) ug7.c2(r1.currentAccount, c0, r1.Z(n));
                                        ephemeralMessage.top_msg_id = c2;
                                        if (c2 != 0) {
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
                uj7Var.run();
                return;
            case 4:
                ek.c0(((noa) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_messages_forwardMessages) this.d, new Object[0]);
                return;
            case 5:
                boc bocVar = (boc) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    ug7 ug7Var = (ug7) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (ug7Var != null && (message = ug7Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (ug7Var.n6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    v18.f(bocVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                a1 a1Var = (a1) this.c;
                ek.I((Context) this.b, a1Var.f2, new y2a(a1Var, b2), (f6c) this.d);
                return;
            case 7:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                e eVar = (e) this.b;
                e eVar2 = (e) this.d;
                Drawable drawable = ActionBarLayout.z1;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarLayout.N;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (viewGroup = (ViewGroup) actionBarPopupWindow$ActionBarPopupWindowLayout.getParent()) != null) {
                    viewGroup.removeView(actionBarLayout.N);
                }
                if (actionBarLayout.h || actionBarLayout.e0) {
                    actionBarLayout.w.setScaleX(1.0f);
                    actionBarLayout.w.setScaleY(1.0f);
                    actionBarLayout.h = false;
                    actionBarLayout.N = null;
                    actionBarLayout.e0 = false;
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
                b71[] b71VarArr = (b71[]) this.b;
                jd9 jd9Var = (jd9) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                b71VarArr[0].setText(on6.M0(2131746212, null).concat("..."));
                b71VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(ztc.w0).checkProxy(jd9Var, new n(zArr, b71VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    b71VarArr[0].setText(on6.M0(2131743435, null));
                    m7c.X(b71VarArr[0], j6c.j7, null);
                    return;
                }
            case 9:
                ht htVar = (ht) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    htVar.j0((TLRPC.TL_messages_archivedStickers) tLObject2);
                    return;
                }
                return;
            case 10:
                z30 z30Var = (z30) this.c;
                ee eeVar = (ee) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                eeVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_account_saveMusic.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    zo7 zo7Var = z30Var.o2;
                    if (zo7Var != null) {
                        zo7Var.c.add(0, zo7Var.d(document));
                        zo7Var.e();
                    }
                    z30Var.p2.clear();
                    z30Var.p2.addAll(z30Var.o2.c);
                    z30Var.s1.f();
                    ConnectionsManager.getInstance(z30Var.a).sendRequest(tL_account_saveMusic, null);
                    return;
                }
                return;
            case 11:
                a50 a50Var = (a50) this.c;
                x40 x40Var = (x40) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = x40Var.b;
                if (a50Var.G == 4) {
                    a50Var.B = bArr;
                    try {
                        a50Var.r();
                        if (a50Var.e) {
                            ec4 ec4Var = new ec4(a50Var.a);
                            int i6 = b0d.r0;
                            ec4Var.b();
                            vc4 a = ec4Var.a();
                            a50Var.A = a;
                            a.y(a50Var.F);
                            vc4 vc4Var = a50Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            u47 u47Var = new u47();
                            x47 x47Var = new x47();
                            List list = Collections.EMPTY_LIST;
                            xu4 xu4Var = uz5.b;
                            hp9 hp9Var = hp9.e;
                            z47 z47Var = new z47();
                            c57 c57Var = c57.d;
                            if (x47Var.b != null && x47Var.a == null) {
                                z = false;
                            }
                            nif.q(z);
                            vc4Var.q0(new g57("", new w47(u47Var), fromFile != null ? new b57(fromFile, null, x47Var.a != null ? new y47(x47Var) : null, null, list, null, hp9Var, -9223372036854775807L) : null, new a57(z47Var), o57.M, c57Var));
                            a50Var.A.d();
                        }
                        a50Var.u(5);
                        o97 o97Var = a50Var.f;
                        long k = a50Var.k();
                        byte[] bArr2 = a50Var.B;
                        o97Var.O(k, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        a50Var.h(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                yk2 yk2Var = (yk2) this.c;
                ew4 ew4Var = (ew4) this.b;
                be3 be3Var = (be3) this.d;
                h50 h50Var = (h50) yk2Var.c;
                String str = ovc.a;
                je3 je3Var = ((pc4) h50Var).a.s;
                pk U = je3Var.U();
                je3Var.V(U, 1009, new fe3(U, ew4Var, be3Var, (byte) 27));
                return;
            case 13:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.b;
                bk6 bk6Var = (bk6) this.d;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new a00(bk6Var, b));
                    }
                    synchronized (e60.s) {
                        int i7 = e60.u - 1;
                        e60.u = i7;
                        if (i7 == 0) {
                            ScheduledExecutorService scheduledExecutorService = e60.t;
                            scheduledExecutorService.getClass();
                            scheduledExecutorService.shutdown();
                            e60.t = null;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new a00(bk6Var, b));
                    }
                    synchronized (e60.s) {
                        int i8 = e60.u - 1;
                        e60.u = i8;
                        if (i8 == 0) {
                            ScheduledExecutorService scheduledExecutorService2 = e60.t;
                            scheduledExecutorService2.getClass();
                            scheduledExecutorService2.shutdown();
                            e60.t = null;
                        }
                        throw th2;
                    }
                }
            case 14:
                xe0 xe0Var = (xe0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    xe0Var.a.b(false);
                    d51.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    xe0Var.finishFragment();
                    return;
                } else {
                    xe0Var.a.b(false);
                    cyb.v(null, 2131743401, d51.b0(xe0Var), null);
                    return;
                }
            case 15:
                kj0 kj0Var = (kj0) this.c;
                String str2 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                kj0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("version");
                    int i9 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i10 = kj0Var.b;
                    String str3 = kj0Var.a;
                    if ((str3 == null || (hwa.Q(string, str3) && i9 > kj0Var.b)) && hwa.Q(string, kj0.c()) && i9 > kj0.d()) {
                        if (!TextUtils.isEmpty(kj0Var.d)) {
                            try {
                                new File(kj0Var.d).delete();
                            } catch (Exception e) {
                                pj4.g(e, true);
                            }
                        }
                        kj0Var.d = null;
                        kj0Var.a = string;
                        kj0Var.b = i9;
                        kj0Var.f = string2;
                        kj0Var.c = optString;
                        kj0Var.e = System.currentTimeMillis();
                        kj0Var.f();
                        if (kj0Var.b != i10) {
                            v18.e().k(v18.V4, new Object[0]);
                        }
                        cm.r(kj0Var.i);
                        ij0 ij0Var = kj0Var.i;
                        boolean z4 = g31.a;
                        cm.g3(ij0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (kj0Var.b == i10 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.L1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str4 = kj0Var.a;
                        if (str4 != null && (i2 = kj0Var.b) != 0) {
                            hj0Var = new hj0(str4, i2, kj0Var.c);
                        }
                        if (context == null || hj0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new ltc(context, hj0Var).show();
                            return;
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = kj0Var.a;
                    if (str5 == null || kj0Var.b == 0 || !hwa.Q(str5, string) || kj0Var.b != i9) {
                        if (!TextUtils.isEmpty(kj0Var.d)) {
                            try {
                                new File(kj0Var.d).delete();
                            } catch (Exception e3) {
                                pj4.g(e3, true);
                            }
                        }
                        kj0Var.d = null;
                        if (!hwa.Q(kj0.c(), string) || kj0.d() >= i9) {
                            kj0Var.a = null;
                            kj0Var.b = 0;
                            kj0Var.f = null;
                            kj0Var.c = null;
                        } else {
                            kj0Var.a = string;
                            kj0Var.b = i9;
                            kj0Var.f = string2;
                            kj0Var.c = optString;
                        }
                    } else {
                        kj0Var.f = string2;
                        kj0Var.c = optString;
                    }
                    kj0Var.e = System.currentTimeMillis();
                    kj0Var.f();
                    if (kj0Var.b != i10) {
                    }
                    cm.r(kj0Var.i);
                    ij0 ij0Var2 = kj0Var.i;
                    boolean z42 = g31.a;
                    cm.g3(ij0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    pj4.e("Failed to check for beta update at null received: " + str2, e4);
                    return;
                }
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                rl7 rl7Var = (rl7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    rl7Var.run();
                    return;
                }
                return;
            case 17:
                k5 k5Var = (k5) this.c;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                ut6 ut6Var = (ut6) LaunchActivity.M();
                if (ut6Var == null) {
                    ut6Var = new ut6(k5Var.a);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(ut6Var);
                    }
                }
                ut6Var.O1(((TLRPC.TL_inputStorePaymentAuthCode) tL_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 18:
                kl0 kl0Var = (kl0) this.c;
                jl0 jl0Var = (jl0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                TL_account.contactBirthdays contactbirthdays = new TL_account.contactBirthdays();
                contactbirthdays.contacts = jl0Var.a;
                contactbirthdays.users = arrayList5;
                kl0Var.c = il0.b(contactbirthdays);
                return;
            case 19:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                yvc yvcVar = (yvc) this.c;
                yvc yvcVar2 = (yvc) this.d;
                if (tL_error4 != null) {
                    yvcVar.a(tL_error4);
                    return;
                } else {
                    yvcVar2.a(null);
                    return;
                }
            case 20:
                ((lja) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 21:
                TLObject tLObject5 = (TLObject) this.d;
                ep7 ep7Var = (ep7) this.c;
                lja ljaVar = (lja) this.b;
                if (tLObject5 instanceof TLRPC.TL_channels_channelParticipants) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject5;
                    ep7Var.k4(tL_channels_channelParticipants.users, false);
                    ep7Var.d4(tL_channels_channelParticipants.chats, false);
                    long e5 = ztc.h(ztc.w0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i11 = 0; i11 < tL_channels_channelParticipants.participants.size(); i11++) {
                        TLRPC.Peer peer = tL_channels_channelParticipants.participants.get(i11).peer;
                        if (peer != null && ug7.C1(peer) != e5 && (X1 = ep7Var.X1(Long.valueOf(peer.user_id))) != null && !muc.z(X1) && !X1.bot) {
                            arrayList6.add(ep7Var.m1(peer));
                        }
                    }
                    ljaVar.a(arrayList6);
                    return;
                }
                return;
            case 22:
                ((di2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 23:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                yvc yvcVar3 = (yvc) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                    TLRPC.User user = (TLRPC.User) arrayList7.get(i12);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(user.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    sq0 sq0Var = new sq0();
                    sq0Var.a = user;
                    sq0Var.b = z5;
                    arrayList8.add(sq0Var);
                }
                yvcVar3.a(arrayList8);
                return;
            case 24:
                nt0 nt0Var = (nt0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                fq fqVar = (fq) this.d;
                if (nt0Var.y == animatorSet) {
                    nt0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) fqVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    nt0Var.d.setLayerType(2, null);
                    nt0Var.u0(nt0Var.x);
                    nt0Var.c.postOnAnimation(new jt0(nt0Var, animatorSet, r7));
                    return;
                }
                return;
            case 25:
                xu0 xu0Var = (xu0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    l21.u(context2, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject6).url);
                }
                cm.g3(new ju0(xu0Var, b), 1000L);
                return;
            case 26:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                nv0 nv0Var = (nv0) this.b;
                zArr2[0] = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    nv0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 27:
                File file2 = (File) this.c;
                int[] iArr = (int[]) this.b;
                wm7 wm7Var = (wm7) this.d;
                AnimatedFileNative.d(file2.getAbsolutePath(), iArr, 0L);
                cm.f3(wm7Var);
                return;
            case 28:
                nx0 nx0Var = (nx0) this.c;
                lx2 lx2Var = (lx2) this.b;
                String[] strArr = (String[]) this.d;
                nx0Var.getClass();
                int length = strArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 < length) {
                        if (nx0Var.getContext().checkSelfPermission(strArr[i13]) != 0) {
                            z = false;
                        } else {
                            i13++;
                        }
                    }
                }
                lx2Var.accept(Boolean.valueOf(z));
                return;
            default:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.c;
                String str6 = (String) this.b;
                String str7 = (String) this.d;
                try {
                    nx0 nx0Var2 = botWebViewContainer$BotWebViewProxy.a;
                    if (nx0Var2 != null) {
                        boolean z6 = nx0.U0;
                        nx0Var2.C(botWebViewContainer$BotWebViewProxy, nx0Var2.d(), str6, str7);
                        return;
                    }
                    return;
                } catch (Exception e6) {
                    pj4.g(e6, true);
                    return;
                }
        }
    }

    public /* synthetic */ e47(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ e47(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ e47(TLRPC.TL_error tL_error, yvc yvcVar, yvc yvcVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = yvcVar;
        this.d = yvcVar2;
    }
}
