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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class lw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lw6(TLObject tLObject, kh7 kh7Var, j9a j9aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = kh7Var;
        this.b = j9aVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        nc6 nc6Var = (nc6) this.d;
        byte b = 5;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new f00(nc6Var, b));
            }
            synchronized (i50.s) {
                int i = i50.u - 1;
                i50.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = i50.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    i50.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new f00(nc6Var, b));
            }
            synchronized (i50.s) {
                int i2 = i50.u - 1;
                i50.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = i50.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    i50.t = null;
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02e6 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0302 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0306 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #3, #5, #6 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [ak7, pg0] */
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
        gx6 gx6Var;
        ix6 ix6Var;
        int i2;
        TLRPC.User X1;
        byte b = 2;
        r4 = null;
        ki0 ki0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                sw6 sw6Var = (sw6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = sw6Var.C0;
                if (tL_error == null) {
                    sw6Var.D0 = false;
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_stickers) tLObject).stickers);
                    rt7.f(sw6Var.currentAccount).k(rt7.q5, new Object[0]);
                    return;
                }
                return;
            case 1:
                rj.c0(((kh7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_channels_inviteToChannel) this.d, Boolean.TRUE);
                return;
            case 2:
                rj.f(((kh7) this.c).currentAccount, (TLRPC.Chat) this.b, (TLRPC.TL_messages_invitedUsers) this.d);
                return;
            case 3:
                ?? r1 = (ak7) this.c;
                ?? r2 = (ArrayList) this.b;
                ac7 ac7Var = (ac7) this.d;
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
                                long n = uh3.n(ephemeralMessage.peer_id);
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
                                        int a2 = (int) e97.a2(r1.currentAccount, c0, r1.Z(n));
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
                r1.i1(r2, true);
                ac7Var.run();
                return;
            case 4:
                rj.c0(((kea) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_messages_forwardMessages) this.d, new Object[0]);
                return;
            case 5:
                ncc nccVar = (ncc) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    e97 e97Var = (e97) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (e97Var != null && (message = e97Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (e97Var.h6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    rt7.f(nccVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                b1 b1Var = (b1) this.c;
                rj.I((Context) this.b, b1Var.c2, new qt9(b1Var, b), (hvb) this.d);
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
                x51[] x51VarArr = (x51[]) this.b;
                b49 b49Var = (b49) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                x51VarArr[0].setText(ag6.M0(2131746280, null).concat("..."));
                x51VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(nic.t0).checkProxy(b49Var, new o(zArr, x51VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    x51VarArr[0].setText(ag6.M0(2131743509, null));
                    jwb.X(x51VarArr[0], lvb.p7, null);
                    return;
                }
            case 9:
                us usVar = (us) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    usVar.c0((TLRPC.TL_messages_archivedStickers) tLObject2);
                    return;
                }
                return;
            case 10:
                g30 g30Var = (g30) this.c;
                qd qdVar = (qd) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                qdVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_account_saveMusic.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    fh7 fh7Var = g30Var.l2;
                    if (fh7Var != null) {
                        fh7Var.c.add(0, fh7Var.d(document));
                        fh7Var.e();
                    }
                    g30Var.m2.clear();
                    g30Var.m2.addAll(g30Var.l2.c);
                    g30Var.p1.f();
                    ConnectionsManager.getInstance(g30Var.a).sendRequest(tL_account_saveMusic, null);
                    return;
                }
                return;
            case 11:
                f40 f40Var = (f40) this.c;
                d40 d40Var = (d40) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = d40Var.b;
                if (f40Var.G == 4) {
                    f40Var.B = bArr;
                    try {
                        f40Var.p();
                        if (f40Var.e) {
                            g84 g84Var = new g84(f40Var.a);
                            int i6 = bnc.l0;
                            q4f.p(!g84Var.A);
                            g84Var.C = false;
                            t84 a = g84Var.a();
                            f40Var.A = a;
                            a.y(f40Var.F);
                            t84 t84Var = f40Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            bx6 bx6Var = new bx6();
                            ex6 ex6Var = new ex6();
                            List list = Collections.EMPTY_LIST;
                            ps5 ps5Var = rs5.b;
                            yf9 yf9Var = yf9.e;
                            gx6 gx6Var2 = new gx6();
                            jx6 jx6Var = jx6.d;
                            if (ex6Var.b != null && ex6Var.a == null) {
                                z = false;
                            }
                            q4f.p(z);
                            if (fromFile != null) {
                                gx6Var = gx6Var2;
                                ix6Var = new ix6(fromFile, null, ex6Var.a != null ? new fx6(ex6Var) : null, null, list, null, yf9Var, -9223372036854775807L);
                            } else {
                                gx6Var = gx6Var2;
                                ix6Var = null;
                            }
                            t84Var.q0(new nx6("", new dx6(bx6Var), ix6Var, new hx6(gx6Var), vx6.M, jx6Var));
                            f40Var.A.a();
                        }
                        f40Var.s(5);
                        y17 y17Var = f40Var.f;
                        long j = f40Var.j();
                        byte[] bArr2 = f40Var.B;
                        y17Var.N(j, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        f40Var.g(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                f40 f40Var2 = (f40) this.c;
                d40 d40Var2 = (d40) this.b;
                File file2 = (File) this.d;
                aj2 aj2Var = f40Var2.g;
                long j2 = d40Var2.a;
                synchronized (((s30) aj2Var.c).c) {
                    ((s30) aj2Var.c).d.put(Long.valueOf(j2), file2);
                }
                ((s30) aj2Var.c).a.post(new r30(aj2Var, j2, (cs6) aj2Var.b, file2, (byte) 1));
                return;
            case 13:
                aj2 aj2Var2 = (aj2) this.c;
                mr4 mr4Var = (mr4) this.b;
                vb3 vb3Var = (vb3) this.d;
                m40 m40Var = (m40) aj2Var2.c;
                String str = wjc.a;
                dc3 dc3Var = ((o84) m40Var).a.s;
                ck U = dc3Var.U();
                dc3Var.V(U, 1009, new zb3(U, mr4Var, vb3Var, (byte) 23));
                return;
            case 14:
                a();
                return;
            case 15:
                be0 be0Var = (be0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    be0Var.a.b(false);
                    c41.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    be0Var.finishFragment();
                    return;
                } else {
                    be0Var.a.b(false);
                    wub.y(null, 2131743475, c41.b0(be0Var), null);
                    return;
                }
            case 16:
                ni0 ni0Var = (ni0) this.c;
                String str2 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                ni0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("version");
                    int i7 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i8 = ni0Var.b;
                    String str3 = ni0Var.a;
                    if ((str3 == null || (tla.R(string, str3) && i7 > ni0Var.b)) && tla.R(string, ni0.c()) && i7 > ni0.d()) {
                        if (!TextUtils.isEmpty(ni0Var.d)) {
                            try {
                                new File(ni0Var.d).delete();
                            } catch (Exception e) {
                                ef4.g(e, true);
                            }
                        }
                        ni0Var.d = null;
                        ni0Var.a = string;
                        ni0Var.b = i7;
                        ni0Var.f = string2;
                        ni0Var.c = optString;
                        ni0Var.e = System.currentTimeMillis();
                        ni0Var.f();
                        if (ni0Var.b != i8) {
                            rt7.e().k(rt7.V4, new Object[0]);
                        }
                        pl.r(ni0Var.i);
                        li0 li0Var = ni0Var.i;
                        boolean z4 = e21.a;
                        pl.f3(li0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (ni0Var.b == i8 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.H1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str4 = ni0Var.a;
                        if (str4 != null && (i2 = ni0Var.b) != 0) {
                            ki0Var = new ki0(str4, i2, ni0Var.c);
                        }
                        if (context == null || ki0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new yhc(context, ki0Var).show();
                            return;
                        } catch (Exception e2) {
                            ef4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = ni0Var.a;
                    if (str5 == null || ni0Var.b == 0 || !tla.R(str5, string) || ni0Var.b != i7) {
                        if (!TextUtils.isEmpty(ni0Var.d)) {
                            try {
                                new File(ni0Var.d).delete();
                            } catch (Exception e3) {
                                ef4.g(e3, true);
                            }
                        }
                        ni0Var.d = null;
                        if (!tla.R(ni0.c(), string) || ni0.d() >= i7) {
                            ni0Var.a = null;
                            ni0Var.b = 0;
                            ni0Var.f = null;
                            ni0Var.c = null;
                        } else {
                            ni0Var.a = string;
                            ni0Var.b = i7;
                            ni0Var.f = string2;
                            ni0Var.c = optString;
                        }
                    } else {
                        ni0Var.f = string2;
                        ni0Var.c = optString;
                    }
                    ni0Var.e = System.currentTimeMillis();
                    ni0Var.f();
                    if (ni0Var.b != i8) {
                    }
                    pl.r(ni0Var.i);
                    li0 li0Var2 = ni0Var.i;
                    boolean z42 = e21.a;
                    pl.f3(li0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    ef4.e("Failed to check for beta update at https://telegram.org/dl/android/apk-public-beta.json received: " + str2, e4);
                    return;
                }
                break;
            case 17:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                nd7 nd7Var = (nd7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    nd7Var.run();
                    return;
                }
                return;
            case 18:
                k5 k5Var = (k5) this.c;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                dm6 dm6Var = (dm6) LaunchActivity.M();
                if (dm6Var == null) {
                    dm6Var = new dm6(k5Var.a);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(dm6Var);
                    }
                }
                dm6Var.F1(((TLRPC.TL_inputStorePaymentAuthCode) tL_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 19:
                ok0 ok0Var = (ok0) this.c;
                nk0 nk0Var = (nk0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                TL_account.contactBirthdays contactbirthdays = new TL_account.contactBirthdays();
                contactbirthdays.contacts = nk0Var.a;
                contactbirthdays.users = arrayList5;
                ok0Var.c = mk0.b(contactbirthdays);
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                fkc fkcVar = (fkc) this.c;
                fkc fkcVar2 = (fkc) this.d;
                if (tL_error4 != null) {
                    fkcVar.a(tL_error4);
                    return;
                } else {
                    fkcVar2.a(null);
                    return;
                }
            case 21:
                ((j9a) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 22:
                TLObject tLObject5 = (TLObject) this.d;
                kh7 kh7Var = (kh7) this.c;
                j9a j9aVar = (j9a) this.b;
                if (tLObject5 instanceof TLRPC.TL_channels_channelParticipants) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject5;
                    kh7Var.k4(tL_channels_channelParticipants.users, false);
                    kh7Var.d4(tL_channels_channelParticipants.chats, false);
                    long e5 = nic.h(nic.t0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                        TLRPC.Peer peer = tL_channels_channelParticipants.participants.get(i9).peer;
                        if (peer != null && e97.C1(peer) != e5 && (X1 = kh7Var.X1(Long.valueOf(peer.user_id))) != null && !bjc.z(X1) && !X1.bot) {
                            arrayList6.add(kh7Var.m1(peer));
                        }
                    }
                    j9aVar.a(arrayList6);
                    return;
                }
                return;
            case 23:
                ((jg2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 24:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                fkc fkcVar3 = (fkc) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                    TLRPC.User user = (TLRPC.User) arrayList7.get(i10);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(user.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    rp0 rp0Var = new rp0();
                    rp0Var.a = user;
                    rp0Var.b = z5;
                    arrayList8.add(rp0Var);
                }
                fkcVar3.a(arrayList8);
                return;
            case 25:
                ps0 ps0Var = (ps0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                rp rpVar = (rp) this.d;
                if (ps0Var.y == animatorSet) {
                    ps0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) rpVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    ps0Var.d.setLayerType(2, null);
                    ps0Var.n0(ps0Var.x);
                    ps0Var.c.postOnAnimation(new ls0(ps0Var, animatorSet, r6));
                    return;
                }
                return;
            case 26:
                zt0 zt0Var = (zt0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    l11.u(context2, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject6).url);
                }
                pl.f3(new lt0(zt0Var, (byte) 6), 1000L);
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                pu0 pu0Var = (pu0) this.b;
                zArr2[0] = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    pu0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 28:
                File file3 = (File) this.c;
                int[] iArr = (int[]) this.b;
                gf7 gf7Var = (gf7) this.d;
                AnimatedFileNative.d(file3.getAbsolutePath(), iArr, 0L);
                pl.e3(gf7Var);
                return;
            default:
                pw0 pw0Var = (pw0) this.c;
                lv2 lv2Var = (lv2) this.b;
                String[] strArr = (String[]) this.d;
                pw0Var.getClass();
                int length = strArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        if (pw0Var.getContext().checkSelfPermission(strArr[i11]) != 0) {
                            z = false;
                        } else {
                            i11++;
                        }
                    }
                }
                lv2Var.accept(Boolean.valueOf(z));
                return;
        }
    }

    public /* synthetic */ lw6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ lw6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ lw6(TLRPC.TL_error tL_error, fkc fkcVar, fkc fkcVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = fkcVar;
        this.d = fkcVar2;
    }
}
