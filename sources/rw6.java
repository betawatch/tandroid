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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class rw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rw6(TLObject tLObject, qh7 qh7Var, u9a u9aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = qh7Var;
        this.b = u9aVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        sc6 sc6Var = (sc6) this.d;
        byte b = 5;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new k00(sc6Var, b));
            }
            synchronized (n50.s) {
                int i = n50.u - 1;
                n50.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = n50.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    n50.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new k00(sc6Var, b));
            }
            synchronized (n50.s) {
                int i2 = n50.u - 1;
                n50.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = n50.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    n50.t = null;
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02e6 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0302 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0306 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #3, #5, #6 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [gk7, ug0] */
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
        mx6 mx6Var;
        ox6 ox6Var;
        int i2;
        TLRPC.User X1;
        byte b = 2;
        r4 = null;
        pi0 pi0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                yw6 yw6Var = (yw6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = yw6Var.C0;
                if (tL_error == null) {
                    yw6Var.D0 = false;
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_stickers) tLObject).stickers);
                    yt7.f(yw6Var.currentAccount).k(yt7.q5, new Object[0]);
                    return;
                }
                return;
            case 1:
                xj.c0(((qh7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_channels_inviteToChannel) this.d, Boolean.TRUE);
                return;
            case 2:
                xj.f(((qh7) this.c).currentAccount, (TLRPC.Chat) this.b, (TLRPC.TL_messages_invitedUsers) this.d);
                return;
            case 3:
                ?? r1 = (gk7) this.c;
                ?? r2 = (ArrayList) this.b;
                ic7 ic7Var = (ic7) this.d;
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
                                long n = ai3.n(ephemeralMessage.peer_id);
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
                                        int a2 = (int) k97.a2(r1.currentAccount, c0, r1.Z(n));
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
                ic7Var.run();
                return;
            case 4:
                xj.c0(((vea) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_messages_forwardMessages) this.d, new Object[0]);
                return;
            case 5:
                tcc tccVar = (tcc) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    k97 k97Var = (k97) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (k97Var != null && (message = k97Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (k97Var.h6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    yt7.f(tccVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                b1 b1Var = (b1) this.c;
                xj.I((Context) this.b, b1Var.c2, new bu9(b1Var, b), (nvb) this.d);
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
                c61[] c61VarArr = (c61[]) this.b;
                k49 k49Var = (k49) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                c61VarArr[0].setText(fg6.M0(2131746281, null).concat("..."));
                c61VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(uic.t0).checkProxy(k49Var, new o(zArr, c61VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    c61VarArr[0].setText(fg6.M0(2131743510, null));
                    qwb.X(c61VarArr[0], svb.p7, null);
                    return;
                }
            case 9:
                zs zsVar = (zs) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    zsVar.c0((TLRPC.TL_messages_archivedStickers) tLObject2);
                    return;
                }
                return;
            case 10:
                l30 l30Var = (l30) this.c;
                wd wdVar = (wd) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                wdVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_account_saveMusic.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    lh7 lh7Var = l30Var.l2;
                    if (lh7Var != null) {
                        lh7Var.c.add(0, lh7Var.d(document));
                        lh7Var.e();
                    }
                    l30Var.m2.clear();
                    l30Var.m2.addAll(l30Var.l2.c);
                    l30Var.p1.f();
                    ConnectionsManager.getInstance(l30Var.a).sendRequest(tL_account_saveMusic, null);
                    return;
                }
                return;
            case 11:
                k40 k40Var = (k40) this.c;
                i40 i40Var = (i40) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = i40Var.b;
                if (k40Var.G == 4) {
                    k40Var.B = bArr;
                    try {
                        k40Var.p();
                        if (k40Var.e) {
                            k84 k84Var = new k84(k40Var.a);
                            int i6 = inc.l0;
                            u4f.p(!k84Var.A);
                            k84Var.C = false;
                            x84 a = k84Var.a();
                            k40Var.A = a;
                            a.y(k40Var.F);
                            x84 x84Var = k40Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            hx6 hx6Var = new hx6();
                            kx6 kx6Var = new kx6();
                            List list = Collections.EMPTY_LIST;
                            ws5 ws5Var = ys5.b;
                            ig9 ig9Var = ig9.e;
                            mx6 mx6Var2 = new mx6();
                            px6 px6Var = px6.d;
                            if (kx6Var.b != null && kx6Var.a == null) {
                                z = false;
                            }
                            u4f.p(z);
                            if (fromFile != null) {
                                mx6Var = mx6Var2;
                                ox6Var = new ox6(fromFile, null, kx6Var.a != null ? new lx6(kx6Var) : null, null, list, null, ig9Var, -9223372036854775807L);
                            } else {
                                mx6Var = mx6Var2;
                                ox6Var = null;
                            }
                            x84Var.q0(new tx6("", new jx6(hx6Var), ox6Var, new nx6(mx6Var), by6.M, px6Var));
                            k40Var.A.a();
                        }
                        k40Var.s(5);
                        e27 e27Var = k40Var.f;
                        long j = k40Var.j();
                        byte[] bArr2 = k40Var.B;
                        e27Var.J(j, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        k40Var.g(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                k40 k40Var2 = (k40) this.c;
                i40 i40Var2 = (i40) this.b;
                File file2 = (File) this.d;
                fj2 fj2Var = k40Var2.g;
                long j2 = i40Var2.a;
                synchronized (((x30) fj2Var.c).c) {
                    ((x30) fj2Var.c).d.put(Long.valueOf(j2), file2);
                }
                ((x30) fj2Var.c).a.post(new w30(fj2Var, j2, (is6) fj2Var.b, file2, (byte) 1));
                return;
            case 13:
                fj2 fj2Var2 = (fj2) this.c;
                or4 or4Var = (or4) this.b;
                ac3 ac3Var = (ac3) this.d;
                r40 r40Var = (r40) fj2Var2.c;
                String str = dkc.a;
                ic3 ic3Var = ((s84) r40Var).a.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 1009, new ec3(U, or4Var, ac3Var, (byte) 23));
                return;
            case 14:
                a();
                return;
            case 15:
                ge0 ge0Var = (ge0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    ge0Var.a.b(false);
                    h41.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    ge0Var.finishFragment();
                    return;
                } else {
                    ge0Var.a.b(false);
                    pvb.x(null, 2131743476, h41.b0(ge0Var), null);
                    return;
                }
            case 16:
                si0 si0Var = (si0) this.c;
                String str2 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                si0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("version");
                    int i7 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i8 = si0Var.b;
                    String str3 = si0Var.a;
                    if ((str3 == null || (fma.Q(string, str3) && i7 > si0Var.b)) && fma.Q(string, si0.c()) && i7 > si0.d()) {
                        if (!TextUtils.isEmpty(si0Var.d)) {
                            try {
                                new File(si0Var.d).delete();
                            } catch (Exception e) {
                                if4.g(e, true);
                            }
                        }
                        si0Var.d = null;
                        si0Var.a = string;
                        si0Var.b = i7;
                        si0Var.f = string2;
                        si0Var.c = optString;
                        si0Var.e = System.currentTimeMillis();
                        si0Var.f();
                        if (si0Var.b != i8) {
                            yt7.e().k(yt7.V4, new Object[0]);
                        }
                        ul.r(si0Var.i);
                        qi0 qi0Var = si0Var.i;
                        boolean z4 = j21.a;
                        ul.f3(qi0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (si0Var.b == i8 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.H1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str4 = si0Var.a;
                        if (str4 != null && (i2 = si0Var.b) != 0) {
                            pi0Var = new pi0(str4, i2, si0Var.c);
                        }
                        if (context == null || pi0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new fic(context, pi0Var).show();
                            return;
                        } catch (Exception e2) {
                            if4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = si0Var.a;
                    if (str5 == null || si0Var.b == 0 || !fma.Q(str5, string) || si0Var.b != i7) {
                        if (!TextUtils.isEmpty(si0Var.d)) {
                            try {
                                new File(si0Var.d).delete();
                            } catch (Exception e3) {
                                if4.g(e3, true);
                            }
                        }
                        si0Var.d = null;
                        if (!fma.Q(si0.c(), string) || si0.d() >= i7) {
                            si0Var.a = null;
                            si0Var.b = 0;
                            si0Var.f = null;
                            si0Var.c = null;
                        } else {
                            si0Var.a = string;
                            si0Var.b = i7;
                            si0Var.f = string2;
                            si0Var.c = optString;
                        }
                    } else {
                        si0Var.f = string2;
                        si0Var.c = optString;
                    }
                    si0Var.e = System.currentTimeMillis();
                    si0Var.f();
                    if (si0Var.b != i8) {
                    }
                    ul.r(si0Var.i);
                    qi0 qi0Var2 = si0Var.i;
                    boolean z42 = j21.a;
                    ul.f3(qi0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    if4.e("Failed to check for beta update at https://telegram.org/dl/android/apk-public-beta.json received: " + str2, e4);
                    return;
                }
                break;
            case 17:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                ge7 ge7Var = (ge7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    ge7Var.run();
                    return;
                }
                return;
            case 18:
                k5 k5Var = (k5) this.c;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                im6 im6Var = (im6) LaunchActivity.M();
                if (im6Var == null) {
                    im6Var = new im6(k5Var.a);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(im6Var);
                    }
                }
                im6Var.F1(((TLRPC.TL_inputStorePaymentAuthCode) tL_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 19:
                tk0 tk0Var = (tk0) this.c;
                sk0 sk0Var = (sk0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                TL_account.contactBirthdays contactbirthdays = new TL_account.contactBirthdays();
                contactbirthdays.contacts = sk0Var.a;
                contactbirthdays.users = arrayList5;
                tk0Var.c = rk0.b(contactbirthdays);
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                mkc mkcVar = (mkc) this.c;
                mkc mkcVar2 = (mkc) this.d;
                if (tL_error4 != null) {
                    mkcVar.a(tL_error4);
                    return;
                } else {
                    mkcVar2.a(null);
                    return;
                }
            case 21:
                ((u9a) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 22:
                TLObject tLObject5 = (TLObject) this.d;
                qh7 qh7Var = (qh7) this.c;
                u9a u9aVar = (u9a) this.b;
                if (tLObject5 instanceof TLRPC.TL_channels_channelParticipants) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject5;
                    qh7Var.k4(tL_channels_channelParticipants.users, false);
                    qh7Var.d4(tL_channels_channelParticipants.chats, false);
                    long e5 = uic.h(uic.t0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                        TLRPC.Peer peer = tL_channels_channelParticipants.participants.get(i9).peer;
                        if (peer != null && k97.C1(peer) != e5 && (X1 = qh7Var.X1(Long.valueOf(peer.user_id))) != null && !ijc.z(X1) && !X1.bot) {
                            arrayList6.add(qh7Var.m1(peer));
                        }
                    }
                    u9aVar.a(arrayList6);
                    return;
                }
                return;
            case 23:
                ((og2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 24:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                mkc mkcVar3 = (mkc) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                    TLRPC.User user = (TLRPC.User) arrayList7.get(i10);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(user.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    wp0 wp0Var = new wp0();
                    wp0Var.a = user;
                    wp0Var.b = z5;
                    arrayList8.add(wp0Var);
                }
                mkcVar3.a(arrayList8);
                return;
            case 25:
                us0 us0Var = (us0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                wp wpVar = (wp) this.d;
                if (us0Var.y == animatorSet) {
                    us0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) wpVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    us0Var.d.setLayerType(2, null);
                    us0Var.n0(us0Var.x);
                    us0Var.c.postOnAnimation(new qs0(us0Var, animatorSet, r6));
                    return;
                }
                return;
            case 26:
                eu0 eu0Var = (eu0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    q11.u(context2, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject6).url);
                }
                ul.f3(new qt0(eu0Var, (byte) 6), 1000L);
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                uu0 uu0Var = (uu0) this.b;
                zArr2[0] = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    uu0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 28:
                File file3 = (File) this.c;
                int[] iArr = (int[]) this.b;
                lf7 lf7Var = (lf7) this.d;
                AnimatedFileNative.d(file3.getAbsolutePath(), iArr, 0L);
                ul.e3(lf7Var);
                return;
            default:
                uw0 uw0Var = (uw0) this.c;
                pv2 pv2Var = (pv2) this.b;
                String[] strArr = (String[]) this.d;
                uw0Var.getClass();
                int length = strArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        if (uw0Var.getContext().checkSelfPermission(strArr[i11]) != 0) {
                            z = false;
                        } else {
                            i11++;
                        }
                    }
                }
                pv2Var.accept(Boolean.valueOf(z));
                return;
        }
    }

    public /* synthetic */ rw6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ rw6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ rw6(TLRPC.TL_error tL_error, mkc mkcVar, mkc mkcVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = mkcVar;
        this.d = mkcVar2;
    }
}
