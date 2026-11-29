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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class bu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ bu6(TLObject tLObject, ye7 ye7Var, j5a j5aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = ye7Var;
        this.b = j5aVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        ca6 ca6Var = (ca6) this.d;
        byte b = 5;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new f00(ca6Var, b));
            }
            synchronized (k50.s) {
                int i = k50.u - 1;
                k50.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = k50.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    k50.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new f00(ca6Var, b));
            }
            synchronized (k50.s) {
                int i2 = k50.u - 1;
                k50.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = k50.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    k50.t = null;
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02e6 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #2, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0302 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #2, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0306 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #2, #4, #6 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [nh7, rg0] */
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
        wu6 wu6Var;
        yu6 yu6Var;
        int i2;
        TLRPC.User Y1;
        r4 = null;
        mi0 mi0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                iu6 iu6Var = (iu6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = iu6Var.C0;
                if (tL_error == null) {
                    iu6Var.D0 = false;
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_stickers) tLObject).stickers);
                    op7.f(iu6Var.currentAccount).k(op7.o5, new Object[0]);
                    return;
                }
                return;
            case 1:
                jk.c0(((ye7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_channels_inviteToChannel) this.d, Boolean.TRUE);
                return;
            case 2:
                jk.f(((ye7) this.c).currentAccount, (TLRPC.Chat) this.b, (TLRPC.TL_messages_invitedUsers) this.d);
                return;
            case 3:
                ?? r1 = (nh7) this.c;
                ?? r2 = (ArrayList) this.b;
                p97 p97Var = (p97) this.d;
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
                                long n = fh3.n(ephemeralMessage.peer_id);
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
                                        int Z1 = (int) s67.Z1(r1.currentAccount, c0, r1.Z(n));
                                        ephemeralMessage.top_msg_id = Z1;
                                        if (Z1 != 0) {
                                            ephemeralMessage.reply_to.forum_topic = true;
                                            ephemeralMessage.flags |= 2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                r1.h1(r2, true);
                p97Var.run();
                return;
            case 4:
                jk.c0(((jaa) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_messages_forwardMessages) this.d, new Object[0]);
                return;
            case 5:
                b8c b8cVar = (b8c) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    s67 s67Var = (s67) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (s67Var != null && (message = s67Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (s67Var.f6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    op7.f(b8cVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                b1 b1Var = (b1) this.c;
                jk.J((Context) this.b, b1Var.g2, new tp9((Object) b1Var, (byte) 3), (wqb) this.d);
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
                y51[] y51VarArr = (y51[]) this.b;
                yz8 yz8Var = (yz8) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                y51VarArr[0].setText(nd6.M0(2131746301, null).concat("..."));
                y51VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(aec.t0).checkProxy(yz8Var, new o(zArr, y51VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    y51VarArr[0].setText(nd6.M0(2131743536, null));
                    asb.X(y51VarArr[0], brb.p7, null);
                    return;
                }
            case 9:
                ht htVar = (ht) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    htVar.c0((TLRPC.TL_messages_archivedStickers) tLObject2);
                    return;
                }
                return;
            case 10:
                i30 i30Var = (i30) this.c;
                ie ieVar = (ie) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                ieVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_account_saveMusic.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    te7 te7Var = i30Var.p2;
                    if (te7Var != null) {
                        te7Var.c.add(0, te7Var.d(document));
                        te7Var.e();
                    }
                    i30Var.q2.clear();
                    i30Var.q2.addAll(i30Var.p2.c);
                    i30Var.t1.f();
                    ConnectionsManager.getInstance(i30Var.a).sendRequest(tL_account_saveMusic, null);
                    return;
                }
                return;
            case 11:
                h40 h40Var = (h40) this.c;
                f40 f40Var = (f40) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = f40Var.b;
                if (h40Var.G == 4) {
                    h40Var.B = bArr;
                    try {
                        h40Var.p();
                        if (h40Var.e) {
                            v74 a = new j74(h40Var.a).a();
                            h40Var.A = a;
                            a.y(h40Var.F);
                            v74 v74Var = h40Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            ru6 ru6Var = new ru6();
                            uu6 uu6Var = new uu6();
                            List list = Collections.EMPTY_LIST;
                            iq5 iq5Var = kq5.b;
                            bc9 bc9Var = bc9.e;
                            wu6 wu6Var2 = new wu6();
                            zu6 zu6Var = zu6.d;
                            if (uu6Var.b != null && uu6Var.a == null) {
                                z = false;
                            }
                            kze.p(z);
                            if (fromFile != null) {
                                wu6Var = wu6Var2;
                                yu6Var = new yu6(fromFile, null, uu6Var.a != null ? new vu6(uu6Var) : null, null, list, null, bc9Var, -9223372036854775807L);
                            } else {
                                wu6Var = wu6Var2;
                                yu6Var = null;
                            }
                            v74Var.q0(new dv6("", new tu6(ru6Var), yu6Var, new xu6(wu6Var), lv6.M, zu6Var));
                            h40Var.A.a();
                        }
                        h40Var.s(5);
                        si2 si2Var = h40Var.f;
                        long j = h40Var.j();
                        byte[] bArr2 = h40Var.B;
                        si2Var.M(j, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        h40Var.g(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                h40 h40Var2 = (h40) this.c;
                f40 f40Var2 = (f40) this.b;
                File file2 = (File) this.d;
                nz6 nz6Var = h40Var2.g;
                long j2 = f40Var2.a;
                synchronized (((u30) nz6Var.c).c) {
                    ((u30) nz6Var.c).d.put(Long.valueOf(j2), file2);
                }
                ((u30) nz6Var.c).a.post(new t30(nz6Var, j2, (rp6) nz6Var.b, file2, (byte) 1));
                return;
            case 13:
                nz6 nz6Var2 = (nz6) this.c;
                np4 np4Var = (np4) this.b;
                eb3 eb3Var = (eb3) this.d;
                o40 o40Var = (o40) nz6Var2.c;
                String str = ifc.a;
                mb3 mb3Var = ((q74) o40Var).a.s;
                uk U = mb3Var.U();
                mb3Var.V(U, 1009, new ib3(U, np4Var, eb3Var, (byte) 23));
                return;
            case 14:
                a();
                return;
            case 15:
                de0 de0Var = (de0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    de0Var.a.b(false);
                    d41.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    de0Var.finishFragment();
                    return;
                } else {
                    de0Var.a.b(false);
                    yqb.x(null, 2131743502, d41.b0(de0Var), null);
                    return;
                }
            case 16:
                pi0 pi0Var = (pi0) this.c;
                String str2 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                pi0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("version");
                    int i6 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i7 = pi0Var.b;
                    String str3 = pi0Var.a;
                    if ((str3 == null || (rha.R(string, str3) && i6 > pi0Var.b)) && rha.R(string, pi0.c()) && i6 > pi0.d()) {
                        if (!TextUtils.isEmpty(pi0Var.d)) {
                            try {
                                new File(pi0Var.d).delete();
                            } catch (Exception e) {
                                fd4.g(e, true);
                            }
                        }
                        pi0Var.d = null;
                        pi0Var.a = string;
                        pi0Var.b = i6;
                        pi0Var.f = string2;
                        pi0Var.c = optString;
                        pi0Var.e = System.currentTimeMillis();
                        pi0Var.f();
                        if (pi0Var.b != i7) {
                            op7.e().k(op7.T4, new Object[0]);
                        }
                        hm.r(pi0Var.i);
                        ni0 ni0Var = pi0Var.i;
                        boolean z4 = f21.a;
                        hm.d3(ni0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (pi0Var.b == i7 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.H1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str4 = pi0Var.a;
                        if (str4 != null && (i2 = pi0Var.b) != 0) {
                            mi0Var = new mi0(str4, i2, pi0Var.c);
                        }
                        if (context == null || mi0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new ldc(context, mi0Var).show();
                            return;
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = pi0Var.a;
                    if (str5 == null || pi0Var.b == 0 || !rha.R(str5, string) || pi0Var.b != i6) {
                        if (!TextUtils.isEmpty(pi0Var.d)) {
                            try {
                                new File(pi0Var.d).delete();
                            } catch (Exception e3) {
                                fd4.g(e3, true);
                            }
                        }
                        pi0Var.d = null;
                        if (!rha.R(pi0.c(), string) || pi0.d() >= i6) {
                            pi0Var.a = null;
                            pi0Var.b = 0;
                            pi0Var.f = null;
                            pi0Var.c = null;
                        } else {
                            pi0Var.a = string;
                            pi0Var.b = i6;
                            pi0Var.f = string2;
                            pi0Var.c = optString;
                        }
                    } else {
                        pi0Var.f = string2;
                        pi0Var.c = optString;
                    }
                    pi0Var.e = System.currentTimeMillis();
                    pi0Var.f();
                    if (pi0Var.b != i7) {
                    }
                    hm.r(pi0Var.i);
                    ni0 ni0Var2 = pi0Var.i;
                    boolean z42 = f21.a;
                    hm.d3(ni0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    fd4.e("Failed to check for beta update at null received: " + str2, e4);
                    return;
                }
                break;
            case 17:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                cb7 cb7Var = (cb7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    cb7Var.run();
                    return;
                }
                return;
            case 18:
                k5 k5Var = (k5) this.c;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                rj6 rj6Var = (rj6) LaunchActivity.M();
                if (rj6Var == null) {
                    rj6Var = new rj6(k5Var.a);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(rj6Var);
                    }
                }
                rj6Var.F1(((TLRPC.TL_inputStorePaymentAuthCode) tL_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 19:
                pk0 pk0Var = (pk0) this.c;
                ok0 ok0Var = (ok0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                TL_account.contactBirthdays contactbirthdays = new TL_account.contactBirthdays();
                contactbirthdays.contacts = ok0Var.a;
                contactbirthdays.users = arrayList5;
                pk0Var.c = nk0.b(contactbirthdays);
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                rfc rfcVar = (rfc) this.c;
                rfc rfcVar2 = (rfc) this.d;
                if (tL_error4 != null) {
                    rfcVar.a(tL_error4);
                    return;
                } else {
                    rfcVar2.a(null);
                    return;
                }
            case 21:
                ((j5a) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 22:
                TLObject tLObject5 = (TLObject) this.d;
                ye7 ye7Var = (ye7) this.c;
                j5a j5aVar = (j5a) this.b;
                if (tLObject5 instanceof TLRPC.TL_channels_channelParticipants) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject5;
                    ye7Var.k4(tL_channels_channelParticipants.users, false);
                    ye7Var.d4(tL_channels_channelParticipants.chats, false);
                    long e5 = aec.h(aec.t0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i8 = 0; i8 < tL_channels_channelParticipants.participants.size(); i8++) {
                        TLRPC.Peer peer = tL_channels_channelParticipants.participants.get(i8).peer;
                        if (peer != null && s67.B1(peer) != e5 && (Y1 = ye7Var.Y1(Long.valueOf(peer.user_id))) != null && !nec.z(Y1) && !Y1.bot) {
                            arrayList6.add(ye7Var.n1(peer));
                        }
                    }
                    j5aVar.a(arrayList6);
                    return;
                }
                return;
            case 23:
                ((zf2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 24:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                rfc rfcVar3 = (rfc) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    TLRPC.User user = (TLRPC.User) arrayList7.get(i9);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(user.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    tp0 tp0Var = new tp0();
                    tp0Var.a = user;
                    tp0Var.b = z5;
                    arrayList8.add(tp0Var);
                }
                rfcVar3.a(arrayList8);
                return;
            case 25:
                rs0 rs0Var = (rs0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                eq eqVar = (eq) this.d;
                if (rs0Var.y == animatorSet) {
                    rs0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) eqVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    rs0Var.d.setLayerType(2, null);
                    rs0Var.n0(rs0Var.x);
                    rs0Var.c.postOnAnimation(new ns0(rs0Var, animatorSet, r6));
                    return;
                }
                return;
            case 26:
                au0 au0Var = (au0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    m11.u(context2, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject6).url);
                }
                hm.d3(new nt0(au0Var, (byte) 6), 1000L);
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                qu0 qu0Var = (qu0) this.b;
                zArr2[0] = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    qu0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 28:
                File file3 = (File) this.c;
                int[] iArr = (int[]) this.b;
                vc7 vc7Var = (vc7) this.d;
                AnimatedFileNative.d(file3.getAbsolutePath(), iArr, 0L);
                hm.c3(vc7Var);
                return;
            default:
                qw0 qw0Var = (qw0) this.c;
                uu2 uu2Var = (uu2) this.b;
                String[] strArr = (String[]) this.d;
                qw0Var.getClass();
                int length = strArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        if (qw0Var.getContext().checkSelfPermission(strArr[i10]) != 0) {
                            z = false;
                        } else {
                            i10++;
                        }
                    }
                }
                uu2Var.accept(Boolean.valueOf(z));
                return;
        }
    }

    public /* synthetic */ bu6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ bu6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ bu6(TLRPC.TL_error tL_error, rfc rfcVar, rfc rfcVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = rfcVar;
        this.d = rfcVar2;
    }
}
