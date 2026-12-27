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
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class h57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h57(TLObject tLObject, kq7 kq7Var, wka wkaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = kq7Var;
        this.b = wkaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0305 A[Catch: Exception -> 0x035b, TryCatch #4 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #5, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0321 A[Catch: Exception -> 0x035b, TryCatch #4 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #5, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0325 A[Catch: Exception -> 0x035b, TryCatch #4 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #5, #7, #9 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [at7, ii0] */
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
        e67 e67Var;
        g67 g67Var;
        int i2;
        TLRPC.User b2;
        byte b = 2;
        r4 = null;
        ek0 ek0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                q57 q57Var = (q57) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = q57Var.F0;
                if (tL_error == null) {
                    q57Var.G0 = false;
                    arrayList.clear();
                    arrayList.addAll(((qnc) tLObject).stickers);
                    e38.f(q57Var.currentAccount).k(e38.u5, new Object[0]);
                    return;
                }
                return;
            case 1:
                dl.c0(((kq7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (yyc) this.d, Boolean.TRUE);
                return;
            case 2:
                dl.f(((kq7) this.c).currentAccount, (TLRPC.Chat) this.b, (kmc) this.d);
                return;
            case 3:
                ?? r1 = (at7) this.c;
                ?? r2 = (ArrayList) this.b;
                uk7 uk7Var = (uk7) this.d;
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
                                long n = dm3.n(ephemeralMessage.peer_id);
                                TLRPC.MessageReplyHeader messageReplyHeader2 = ephemeralMessage.reply_to;
                                boolean z2 = messageReplyHeader2.reply_to_ephemeral;
                                int i4 = messageReplyHeader2.reply_to_msg_id;
                                if (z2) {
                                    TL_ephemeral.EphemeralMessage X = r1.X(i4, n);
                                    if (X != null && (i = X.top_msg_id) != 0) {
                                        ephemeralMessage.reply_to.forum_topic = true;
                                        ephemeralMessage.top_msg_id = i;
                                        ephemeralMessage.flags |= 2;
                                    }
                                } else {
                                    TLRPC.Message d0 = r1.d0(n, i4);
                                    if (d0 != null) {
                                        int g2 = (int) vh7.g2(r1.currentAccount, d0, r1.a0(n));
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
                r1.l1(r2, true);
                uk7Var.run();
                return;
            case 4:
                dl.c0(((wpa) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (e5d) this.d, new Object[0]);
                return;
            case 5:
                l9e l9eVar = (l9e) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    vh7 vh7Var = (vh7) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (vh7Var != null && (message = vh7Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (vh7Var.u6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    e38.f(l9eVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                a1 a1Var = (a1) this.c;
                dl.I((Context) this.b, a1Var.f2, new g4a(a1Var, b), (krd) this.d);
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
                v71[] v71VarArr = (v71[]) this.b;
                ye9 ye9Var = (ye9) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                v71VarArr[0].setText(qo6.M0(2131746170, null).concat("..."));
                v71VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(mfe.w0).checkProxy(ye9Var, new n(zArr, v71VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    v71VarArr[0].setText(qo6.M0(2131743362, null));
                    qsd.X(v71VarArr[0], ord.j7, null);
                    return;
                }
            case 9:
                gu guVar = (gu) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    guVar.k0((vkc) tLObject2);
                    return;
                }
                return;
            case 10:
                y40 y40Var = (y40) this.c;
                df dfVar = (df) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                dfVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    wtc wtcVar = new wtc();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    wtcVar.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    fq7 fq7Var = y40Var.o2;
                    if (fq7Var != null) {
                        fq7Var.c.add(0, fq7Var.d(document));
                        fq7Var.e();
                    }
                    y40Var.p2.clear();
                    y40Var.p2.addAll(y40Var.o2.c);
                    y40Var.s1.f();
                    ConnectionsManager.getInstance(y40Var.a).sendRequest(wtcVar, null);
                    return;
                }
                return;
            case 11:
                y50 y50Var = (y50) this.c;
                v50 v50Var = (v50) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = v50Var.b;
                if (y50Var.G == 4) {
                    y50Var.B = bArr;
                    try {
                        y50Var.r();
                        if (y50Var.e) {
                            dd4 dd4Var = new dd4(y50Var.a);
                            int i6 = rle.s0;
                            dd4Var.b();
                            td4 a = dd4Var.a();
                            y50Var.A = a;
                            a.y(y50Var.F);
                            td4 td4Var = y50Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            z57 z57Var = new z57();
                            c67 c67Var = new c67();
                            List list = Collections.EMPTY_LIST;
                            vv4 vv4Var = t06.b;
                            tq9 tq9Var = tq9.e;
                            e67 e67Var2 = new e67();
                            h67 h67Var = h67.d;
                            if (c67Var.b != null && c67Var.a == null) {
                                z = false;
                            }
                            i4h.q(z);
                            if (fromFile != null) {
                                e67Var = e67Var2;
                                g67Var = new g67(fromFile, null, c67Var.a != null ? new d67(c67Var) : null, null, list, null, tq9Var, -9223372036854775807L);
                            } else {
                                e67Var = e67Var2;
                                g67Var = null;
                            }
                            td4Var.q0(new l67("", new b67(z57Var), g67Var, new f67(e67Var), t67.M, h67Var));
                            y50Var.A.d();
                        }
                        y50Var.u(5);
                        sl2 sl2Var = y50Var.f;
                        long k = y50Var.k();
                        byte[] bArr2 = y50Var.B;
                        sl2Var.Z(k, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        y50Var.h(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                sa7 sa7Var = (sa7) this.c;
                cx4 cx4Var = (cx4) this.b;
                xe3 xe3Var = (xe3) this.d;
                f60 f60Var = (f60) sa7Var.c;
                String str = ghe.a;
                ff3 ff3Var = ((nd4) f60Var).a.s;
                nl U = ff3Var.U();
                ff3Var.V(U, 1009, new bf3(U, cx4Var, xe3Var, (byte) 27));
                return;
            case 13:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.b;
                el6 el6Var = (el6) this.d;
                byte b3 = 8;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new f00(el6Var, b3));
                    }
                    synchronized (c70.s) {
                        int i7 = c70.u - 1;
                        c70.u = i7;
                        if (i7 == 0) {
                            ScheduledExecutorService scheduledExecutorService = c70.t;
                            scheduledExecutorService.getClass();
                            scheduledExecutorService.shutdown();
                            c70.t = null;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new f00(el6Var, b3));
                    }
                    synchronized (c70.s) {
                        int i8 = c70.u - 1;
                        c70.u = i8;
                        if (i8 == 0) {
                            ScheduledExecutorService scheduledExecutorService2 = c70.t;
                            scheduledExecutorService2.getClass();
                            scheduledExecutorService2.shutdown();
                            c70.t = null;
                        }
                        throw th2;
                    }
                }
            case 14:
                vf0 vf0Var = (vf0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    vf0Var.a.b(false);
                    x51.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    vf0Var.finishFragment();
                    return;
                } else {
                    vf0Var.a.b(false);
                    ayb.v(null, 2131743328, x51.b0(vf0Var), null);
                    return;
                }
            case 15:
                hk0 hk0Var = (hk0) this.c;
                String str2 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                hk0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("version");
                    int i9 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i10 = hk0Var.b;
                    String str3 = hk0Var.a;
                    if ((str3 == null || (pxa.S(string, str3) && i9 > hk0Var.b)) && pxa.S(string, hk0.c()) && i9 > hk0.d()) {
                        if (!TextUtils.isEmpty(hk0Var.d)) {
                            try {
                                new File(hk0Var.d).delete();
                            } catch (Exception e) {
                                mk4.g(e, true);
                            }
                        }
                        hk0Var.d = null;
                        hk0Var.a = string;
                        hk0Var.b = i9;
                        hk0Var.f = string2;
                        hk0Var.c = optString;
                        hk0Var.e = System.currentTimeMillis();
                        hk0Var.f();
                        if (hk0Var.b != i10) {
                            e38.e().k(e38.Z4, new Object[0]);
                        }
                        an.r(hk0Var.i);
                        fk0 fk0Var = hk0Var.i;
                        boolean z4 = a41.a;
                        an.i3(fk0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (hk0Var.b == i10 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.N1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str4 = hk0Var.a;
                        if (str4 != null && (i2 = hk0Var.b) != 0) {
                            ek0Var = new ek0(str4, i2, hk0Var.c);
                        }
                        if (context == null || ek0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new yee(context, ek0Var).show();
                            return;
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = hk0Var.a;
                    if (str5 == null || hk0Var.b == 0 || !pxa.S(str5, string) || hk0Var.b != i9) {
                        if (!TextUtils.isEmpty(hk0Var.d)) {
                            try {
                                new File(hk0Var.d).delete();
                            } catch (Exception e3) {
                                mk4.g(e3, true);
                            }
                        }
                        hk0Var.d = null;
                        if (!pxa.S(hk0.c(), string) || hk0.d() >= i9) {
                            hk0Var.a = null;
                            hk0Var.b = 0;
                            hk0Var.f = null;
                            hk0Var.c = null;
                        } else {
                            hk0Var.a = string;
                            hk0Var.b = i9;
                            hk0Var.f = string2;
                            hk0Var.c = optString;
                        }
                    } else {
                        hk0Var.f = string2;
                        hk0Var.c = optString;
                    }
                    hk0Var.e = System.currentTimeMillis();
                    hk0Var.f();
                    if (hk0Var.b != i10) {
                    }
                    an.r(hk0Var.i);
                    fk0 fk0Var2 = hk0Var.i;
                    boolean z42 = a41.a;
                    an.i3(fk0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    mk4.e("Failed to check for beta update at null received: " + str2, e4);
                    return;
                }
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                ul7 ul7Var = (ul7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    ul7Var.run();
                    return;
                }
                return;
            case 17:
                k5 k5Var = (k5) this.c;
                rcd rcdVar = (rcd) this.b;
                wec wecVar = (wec) this.d;
                xu6 xu6Var = (xu6) LaunchActivity.N();
                if (xu6Var == null) {
                    xu6Var = new xu6(k5Var.a);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(xu6Var);
                    }
                }
                xu6Var.W1(((TLRPC.TL_inputStorePaymentAuthCode) rcdVar.purpose).phone_number, wecVar.sent_code);
                return;
            case 18:
                hm0 hm0Var = (hm0) this.c;
                gm0 gm0Var = (gm0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                djc djcVar = new djc();
                djcVar.contacts = gm0Var.a;
                djcVar.users = arrayList5;
                hm0Var.c = fm0.b(djcVar);
                return;
            case 19:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                qhe qheVar = (qhe) this.c;
                qhe qheVar2 = (qhe) this.d;
                if (tL_error4 != null) {
                    qheVar.a(tL_error4);
                    return;
                } else {
                    qheVar2.a(null);
                    return;
                }
            case 20:
                ((wka) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 21:
                TLObject tLObject5 = (TLObject) this.d;
                kq7 kq7Var = (kq7) this.c;
                wka wkaVar = (wka) this.b;
                if (tLObject5 instanceof pic) {
                    pic picVar = (pic) tLObject5;
                    kq7Var.q4(picVar.users, false);
                    kq7Var.j4(picVar.chats, false);
                    long e5 = mfe.h(mfe.w0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i11 = 0; i11 < picVar.participants.size(); i11++) {
                        TLRPC.Peer peer = picVar.participants.get(i11).peer;
                        if (peer != null && vh7.F1(peer) != e5 && (b2 = kq7Var.b2(Long.valueOf(peer.user_id))) != null && !zfe.z(b2) && !b2.bot) {
                            arrayList6.add(kq7Var.q1(peer));
                        }
                    }
                    wkaVar.a(arrayList6);
                    return;
                }
                return;
            case 22:
                ((yi2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 23:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                qhe qheVar3 = (qhe) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                    TLRPC.User user = (TLRPC.User) arrayList7.get(i12);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(user.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    nr0 nr0Var = new nr0();
                    nr0Var.a = user;
                    nr0Var.b = z5;
                    arrayList8.add(nr0Var);
                }
                qheVar3.a(arrayList8);
                return;
            case 24:
                iu0 iu0Var = (iu0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                dr drVar = (dr) this.d;
                if (iu0Var.y == animatorSet) {
                    iu0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) drVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    iu0Var.d.setLayerType(2, null);
                    iu0Var.v0(iu0Var.x);
                    iu0Var.c.postOnAnimation(new eu0(iu0Var, animatorSet, r6));
                    return;
                }
                return;
            case 25:
                rv0 rv0Var = (rv0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof bpc) {
                    g31.u(context2, ((bpc) tLObject6).url);
                }
                an.i3(new ev0(rv0Var, (byte) 6), 1000L);
                return;
            case 26:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                hw0 hw0Var = (hw0) this.b;
                zArr2[0] = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    hw0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 27:
                File file2 = (File) this.c;
                int[] iArr = (int[]) this.b;
                bo7 bo7Var = (bo7) this.d;
                AnimatedFileNative.d(file2.getAbsolutePath(), iArr, 0L);
                an.h3(bo7Var);
                return;
            case 28:
                hy0 hy0Var = (hy0) this.c;
                gy2 gy2Var = (gy2) this.b;
                String[] strArr = (String[]) this.d;
                hy0Var.getClass();
                int length = strArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 < length) {
                        if (hy0Var.getContext().checkSelfPermission(strArr[i13]) != 0) {
                            z = false;
                        } else {
                            i13++;
                        }
                    }
                }
                gy2Var.accept(Boolean.valueOf(z));
                return;
            default:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.c;
                String str6 = (String) this.b;
                String str7 = (String) this.d;
                try {
                    hy0 hy0Var2 = botWebViewContainer$BotWebViewProxy.a;
                    if (hy0Var2 != null) {
                        boolean z6 = hy0.U0;
                        hy0Var2.C(botWebViewContainer$BotWebViewProxy, hy0Var2.d(), str6, str7);
                        return;
                    }
                    return;
                } catch (Exception e6) {
                    mk4.g(e6, true);
                    return;
                }
        }
    }

    public /* synthetic */ h57(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ h57(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ h57(TLRPC.TL_error tL_error, qhe qheVar, qhe qheVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = qheVar;
        this.d = qheVar2;
    }
}
