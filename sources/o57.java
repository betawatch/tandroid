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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class o57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o57(TLObject tLObject, pq7 pq7Var, ela elaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = pq7Var;
        this.b = elaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0305 A[Catch: Exception -> 0x035b, TryCatch #4 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #5, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0321 A[Catch: Exception -> 0x035b, TryCatch #4 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #5, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0325 A[Catch: Exception -> 0x035b, TryCatch #4 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #5, #7, #9 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [et7, li0] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        TLRPC.Message message;
        ViewGroup viewGroup;
        l67 l67Var;
        n67 n67Var;
        int i2;
        TLRPC.User a2;
        byte b = 2;
        r4 = null;
        hk0 hk0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                x57 x57Var = (x57) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = x57Var.F0;
                if (tL_error == null) {
                    x57Var.G0 = false;
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_stickers) tLObject).stickers);
                    j38.f(x57Var.currentAccount).k(j38.u5, new Object[0]);
                    return;
                }
                return;
            case 1:
                el.c0(((pq7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLMethod_channels_inviteToChannel) this.d, Boolean.TRUE);
                return;
            case 2:
                el.f(((pq7) this.c).currentAccount, (TLRPC.Chat) this.b, (TLRPC.TL_messages_invitedUsers) this.d);
                return;
            case 3:
                ?? r1 = (et7) this.c;
                ?? r2 = (ArrayList) this.b;
                gl7 gl7Var = (gl7) this.d;
                int size = r2.size();
                while (r6 < size) {
                    Object obj = r2.get(r6);
                    r6++;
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
                                long n = km3.n(ephemeralMessage.peer_id);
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
                                        int g2 = (int) fi7.g2(r1.currentAccount, c0, r1.Z(n));
                                        ephemeralMessage.top_msg_id = g2;
                                        if (g2 != 0) {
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
                gl7Var.run();
                return;
            case 4:
                el.c0(((eqa) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLMethod_messages_forwardMessages) this.d, new Object[0]);
                return;
            case 5:
                hqc hqcVar = (hqc) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    fi7 fi7Var = (fi7) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (fi7Var != null && (message = fi7Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (fi7Var.u6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    j38.f(hqcVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                a1 a1Var = (a1) this.c;
                el.I((Context) this.b, a1Var.f2, new n4a(a1Var, b), (h8c) this.d);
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
                actionBarLayout.l(eVar);
                eVar.setRemovingFromStack(false);
                eVar.onTransitionAnimationEnd(false, true);
                eVar2.onTransitionAnimationEnd(true, true);
                eVar2.onBecomeFullyVisible();
                return;
            case 8:
                boolean[] zArr = (boolean[]) this.c;
                b81[] b81VarArr = (b81[]) this.b;
                bf9 bf9Var = (bf9) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                b81VarArr[0].setText(xo6.M0(2131746167, null).concat("..."));
                b81VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(hwc.w0).checkProxy(bf9Var, new n(zArr, b81VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    b81VarArr[0].setText(xo6.M0(2131743359, null));
                    n9c.X(b81VarArr[0], l8c.j7, null);
                    return;
                }
            case 9:
                iu iuVar = (iu) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    iuVar.j0((TLRPC.TL_messages_archivedStickers) tLObject2);
                    return;
                }
                return;
            case 10:
                a50 a50Var = (a50) this.c;
                ef efVar = (ef) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                efVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tLMethod_account_saveMusic.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    kq7 kq7Var = a50Var.o2;
                    if (kq7Var != null) {
                        kq7Var.c.add(0, kq7Var.d(document));
                        kq7Var.e();
                    }
                    a50Var.p2.clear();
                    a50Var.p2.addAll(a50Var.o2.c);
                    a50Var.s1.f();
                    ConnectionsManager.getInstance(a50Var.a).sendRequest(tLMethod_account_saveMusic, null);
                    return;
                }
                return;
            case 11:
                a60 a60Var = (a60) this.c;
                x50 x50Var = (x50) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = x50Var.b;
                if (a60Var.G == 4) {
                    a60Var.B = bArr;
                    try {
                        a60Var.r();
                        if (a60Var.e) {
                            kd4 kd4Var = new kd4(a60Var.a);
                            int i6 = m2d.s0;
                            kd4Var.b();
                            ae4 a = kd4Var.a();
                            a60Var.A = a;
                            a.y(a60Var.F);
                            ae4 ae4Var = a60Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            g67 g67Var = new g67();
                            j67 j67Var = new j67();
                            List list = Collections.EMPTY_LIST;
                            bw4 bw4Var = b16.b;
                            zq9 zq9Var = zq9.e;
                            l67 l67Var2 = new l67();
                            o67 o67Var = o67.d;
                            if (j67Var.b != null && j67Var.a == null) {
                                z = false;
                            }
                            alf.q(z);
                            if (fromFile != null) {
                                l67Var = l67Var2;
                                n67Var = new n67(fromFile, null, j67Var.a != null ? new k67(j67Var) : null, null, list, null, zq9Var, -9223372036854775807L);
                            } else {
                                l67Var = l67Var2;
                                n67Var = null;
                            }
                            ae4Var.q0(new s67("", new i67(g67Var), n67Var, new m67(l67Var), a77.M, o67Var));
                            a60Var.A.d();
                        }
                        a60Var.u(5);
                        bm2 bm2Var = a60Var.f;
                        long k = a60Var.k();
                        byte[] bArr2 = a60Var.B;
                        bm2Var.Y(k, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        a60Var.h(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                ab7 ab7Var = (ab7) this.c;
                ix4 ix4Var = (ix4) this.b;
                ff3 ff3Var = (ff3) this.d;
                h60 h60Var = (h60) ab7Var.c;
                String str = ayc.a;
                nf3 nf3Var = ((ud4) h60Var).a.s;
                pl U = nf3Var.U();
                nf3Var.V(U, 1009, new jf3(U, ix4Var, ff3Var, (byte) 27));
                return;
            case 13:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.b;
                kl6 kl6Var = (kl6) this.d;
                byte b2 = 8;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new h00(kl6Var, b2));
                    }
                    synchronized (e70.s) {
                        int i7 = e70.u - 1;
                        e70.u = i7;
                        if (i7 == 0) {
                            ScheduledExecutorService scheduledExecutorService = e70.t;
                            scheduledExecutorService.getClass();
                            scheduledExecutorService.shutdown();
                            e70.t = null;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new h00(kl6Var, b2));
                    }
                    synchronized (e70.s) {
                        int i8 = e70.u - 1;
                        e70.u = i8;
                        if (i8 == 0) {
                            ScheduledExecutorService scheduledExecutorService2 = e70.t;
                            scheduledExecutorService2.getClass();
                            scheduledExecutorService2.shutdown();
                            e70.t = null;
                        }
                        throw th2;
                    }
                }
            case 14:
                xf0 xf0Var = (xf0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    xf0Var.a.b(false);
                    d61.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    xf0Var.finishFragment();
                    return;
                } else {
                    xf0Var.a.b(false);
                    xyb.v(null, 2131743325, d61.b0(xf0Var), null);
                    return;
                }
            case 15:
                kk0 kk0Var = (kk0) this.c;
                String str2 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                kk0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("version");
                    int i9 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i10 = kk0Var.b;
                    String str3 = kk0Var.a;
                    if ((str3 == null || (yxa.S(string, str3) && i9 > kk0Var.b)) && yxa.S(string, kk0.c()) && i9 > kk0.d()) {
                        if (!TextUtils.isEmpty(kk0Var.d)) {
                            try {
                                new File(kk0Var.d).delete();
                            } catch (Exception e) {
                                tk4.g(e, true);
                            }
                        }
                        kk0Var.d = null;
                        kk0Var.a = string;
                        kk0Var.b = i9;
                        kk0Var.f = string2;
                        kk0Var.c = optString;
                        kk0Var.e = System.currentTimeMillis();
                        kk0Var.f();
                        if (kk0Var.b != i10) {
                            j38.e().k(j38.Z4, new Object[0]);
                        }
                        cn.r(kk0Var.i);
                        ik0 ik0Var = kk0Var.i;
                        boolean z4 = g41.a;
                        cn.h3(ik0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (kk0Var.b == i10 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.O1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str4 = kk0Var.a;
                        if (str4 != null && (i2 = kk0Var.b) != 0) {
                            hk0Var = new hk0(str4, i2, kk0Var.c);
                        }
                        if (context == null || hk0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new tvc(context, hk0Var).show();
                            return;
                        } catch (Exception e2) {
                            tk4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = kk0Var.a;
                    if (str5 == null || kk0Var.b == 0 || !yxa.S(str5, string) || kk0Var.b != i9) {
                        if (!TextUtils.isEmpty(kk0Var.d)) {
                            try {
                                new File(kk0Var.d).delete();
                            } catch (Exception e3) {
                                tk4.g(e3, true);
                            }
                        }
                        kk0Var.d = null;
                        if (!yxa.S(kk0.c(), string) || kk0.d() >= i9) {
                            kk0Var.a = null;
                            kk0Var.b = 0;
                            kk0Var.f = null;
                            kk0Var.c = null;
                        } else {
                            kk0Var.a = string;
                            kk0Var.b = i9;
                            kk0Var.f = string2;
                            kk0Var.c = optString;
                        }
                    } else {
                        kk0Var.f = string2;
                        kk0Var.c = optString;
                    }
                    kk0Var.e = System.currentTimeMillis();
                    kk0Var.f();
                    if (kk0Var.b != i10) {
                    }
                    cn.r(kk0Var.i);
                    ik0 ik0Var2 = kk0Var.i;
                    boolean z42 = g41.a;
                    cn.h3(ik0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    tk4.e("Failed to check for beta update at https://telegram.org/dl/android/apk-public-beta.json received: " + str2, e4);
                    return;
                }
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                gm7 gm7Var = (gm7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    gm7Var.run();
                    return;
                }
                return;
            case 17:
                k5 k5Var = (k5) this.c;
                TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction = (TLMethod_payments_assignPlayMarketTransaction) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                ev6 ev6Var = (ev6) LaunchActivity.N();
                if (ev6Var == null) {
                    ev6Var = new ev6(k5Var.a);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(ev6Var);
                    }
                }
                ev6Var.W1(((TLRPC.TL_inputStorePaymentAuthCode) tLMethod_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 18:
                km0 km0Var = (km0) this.c;
                jm0 jm0Var = (jm0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                TL_account.contactBirthdays contactbirthdays = new TL_account.contactBirthdays();
                contactbirthdays.contacts = jm0Var.a;
                contactbirthdays.users = arrayList5;
                km0Var.c = im0.b(contactbirthdays);
                return;
            case 19:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                kyc kycVar = (kyc) this.c;
                kyc kycVar2 = (kyc) this.d;
                if (tL_error4 != null) {
                    kycVar.a(tL_error4);
                    return;
                } else {
                    kycVar2.a(null);
                    return;
                }
            case 20:
                ((ela) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 21:
                TLObject tLObject5 = (TLObject) this.d;
                pq7 pq7Var = (pq7) this.c;
                ela elaVar = (ela) this.b;
                if (tLObject5 instanceof TLRPC.TL_channels_channelParticipants) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject5;
                    pq7Var.o4(tL_channels_channelParticipants.users, false);
                    pq7Var.h4(tL_channels_channelParticipants.chats, false);
                    long e5 = hwc.h(hwc.w0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i11 = 0; i11 < tL_channels_channelParticipants.participants.size(); i11++) {
                        TLRPC.Peer peer = tL_channels_channelParticipants.participants.get(i11).peer;
                        if (peer != null && fi7.F1(peer) != e5 && (a2 = pq7Var.a2(Long.valueOf(peer.user_id))) != null && !uwc.z(a2) && !a2.bot) {
                            arrayList6.add(pq7Var.p1(peer));
                        }
                    }
                    elaVar.a(arrayList6);
                    return;
                }
                return;
            case 22:
                ((hj2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 23:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                kyc kycVar3 = (kyc) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                    TLRPC.User user = (TLRPC.User) arrayList7.get(i12);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(user.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    sr0 sr0Var = new sr0();
                    sr0Var.a = user;
                    sr0Var.b = z5;
                    arrayList8.add(sr0Var);
                }
                kycVar3.a(arrayList8);
                return;
            case 24:
                nu0 nu0Var = (nu0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                fr frVar = (fr) this.d;
                if (nu0Var.y == animatorSet) {
                    nu0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) frVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    nu0Var.d.setLayerType(2, null);
                    nu0Var.u0(nu0Var.x);
                    nu0Var.c.postOnAnimation(new ju0(nu0Var, animatorSet, r6));
                    return;
                }
                return;
            case 25:
                wv0 wv0Var = (wv0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    m31.u(context2, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject6).url);
                }
                cn.h3(new jv0(wv0Var, (byte) 6), 1000L);
                return;
            case 26:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                mw0 mw0Var = (mw0) this.b;
                zArr2[0] = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    mw0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 27:
                File file2 = (File) this.c;
                int[] iArr = (int[]) this.b;
                lo7 lo7Var = (lo7) this.d;
                AnimatedFileNative.d(file2.getAbsolutePath(), iArr, 0L);
                cn.g3(lo7Var);
                return;
            case 28:
                my0 my0Var = (my0) this.c;
                oy2 oy2Var = (oy2) this.b;
                String[] strArr = (String[]) this.d;
                my0Var.getClass();
                int length = strArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 < length) {
                        if (my0Var.getContext().checkSelfPermission(strArr[i13]) != 0) {
                            z = false;
                        } else {
                            i13++;
                        }
                    }
                }
                oy2Var.accept(Boolean.valueOf(z));
                return;
            default:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.c;
                String str6 = (String) this.b;
                String str7 = (String) this.d;
                try {
                    my0 my0Var2 = botWebViewContainer$BotWebViewProxy.a;
                    if (my0Var2 != null) {
                        boolean z6 = my0.U0;
                        my0Var2.C(botWebViewContainer$BotWebViewProxy, my0Var2.d(), str6, str7);
                        return;
                    }
                    return;
                } catch (Exception e6) {
                    tk4.g(e6, true);
                    return;
                }
        }
    }

    public /* synthetic */ o57(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ o57(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ o57(TLRPC.TL_error tL_error, kyc kycVar, kyc kycVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = kycVar;
        this.d = kycVar2;
    }
}
