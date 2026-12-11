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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class kx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kx6(TLObject tLObject, li7 li7Var, haa haaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = li7Var;
        this.b = haaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0305 A[Catch: Exception -> 0x035b, TryCatch #2 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #4, #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0321 A[Catch: Exception -> 0x035b, TryCatch #2 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #4, #6, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0325 A[Catch: Exception -> 0x035b, TryCatch #2 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #4, #6, #9 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [zg0, zk7] */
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
        r5 = null;
        vi0 vi0Var = null;
        boolean z = true;
        ?? r7 = 0;
        switch (this.a) {
            case 0:
                rx6 rx6Var = (rx6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = rx6Var.C0;
                if (tL_error == null) {
                    rx6Var.D0 = false;
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_stickers) tLObject).stickers);
                    ru7.f(rx6Var.currentAccount).k(ru7.q5, new Object[0]);
                    return;
                }
                return;
            case 1:
                ck.c0(((li7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_channels_inviteToChannel) this.d, Boolean.TRUE);
                return;
            case 2:
                ck.f(((li7) this.c).currentAccount, (TLRPC.Chat) this.b, (TLRPC.TL_messages_invitedUsers) this.d);
                return;
            case 3:
                ?? r1 = (zk7) this.c;
                ?? r2 = (ArrayList) this.b;
                bd7 bd7Var = (bd7) this.d;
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
                                long n = fi3.n(ephemeralMessage.peer_id);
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
                                        int a2 = (int) ca7.a2(r1.currentAccount, c0, r1.Z(n));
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
                bd7Var.run();
                return;
            case 4:
                ck.c0(((ifa) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_messages_forwardMessages) this.d, new Object[0]);
                return;
            case 5:
                hdc hdcVar = (hdc) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    ca7 ca7Var = (ca7) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (ca7Var != null && (message = ca7Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (ca7Var.i6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    ru7.f(hdcVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                b1 b1Var = (b1) this.c;
                ck.I((Context) this.b, b1Var.c2, new ou9((Object) b1Var, (byte) 3), (ewb) this.d);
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
                k59 k59Var = (k59) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                h61VarArr[0].setText(jh6.M0(2131746264, null).concat("..."));
                h61VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(djc.t0).checkProxy(k59Var, new o(zArr, h61VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    h61VarArr[0].setText(jh6.M0(2131743487, null));
                    hxb.X(h61VarArr[0], jwb.p7, null);
                    return;
                }
            case 9:
                ft ftVar = (ft) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    ftVar.d0((TLRPC.TL_messages_archivedStickers) tLObject2);
                    return;
                }
                return;
            case 10:
                p30 p30Var = (p30) this.c;
                ce ceVar = (ce) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                ceVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_account_saveMusic.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    gi7 gi7Var = p30Var.l2;
                    if (gi7Var != null) {
                        gi7Var.c.add(0, gi7Var.d(document));
                        gi7Var.e();
                    }
                    p30Var.m2.clear();
                    p30Var.m2.addAll(p30Var.l2.c);
                    p30Var.p1.f();
                    ConnectionsManager.getInstance(p30Var.a).sendRequest(tL_account_saveMusic, null);
                    return;
                }
                return;
            case 11:
                p40 p40Var = (p40) this.c;
                n40 n40Var = (n40) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = n40Var.b;
                if (p40Var.G == 4) {
                    p40Var.B = bArr;
                    try {
                        p40Var.r();
                        if (p40Var.e) {
                            n84 n84Var = new n84(p40Var.a);
                            int i6 = tnc.m0;
                            g5f.p(!n84Var.A);
                            n84Var.C = false;
                            a94 a = n84Var.a();
                            p40Var.A = a;
                            a.y(p40Var.F);
                            a94 a94Var = p40Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            ay6 ay6Var = new ay6();
                            dy6 dy6Var = new dy6();
                            List list = Collections.EMPTY_LIST;
                            zt5 zt5Var = bu5.b;
                            dh9 dh9Var = dh9.e;
                            fy6 fy6Var = new fy6();
                            iy6 iy6Var = iy6.d;
                            if (dy6Var.b != null && dy6Var.a == null) {
                                z = false;
                            }
                            g5f.p(z);
                            a94Var.q0(new my6("", new cy6(ay6Var), fromFile != null ? new hy6(fromFile, null, dy6Var.a != null ? new ey6(dy6Var) : null, null, list, null, dh9Var, -9223372036854775807L) : null, new gy6(fy6Var), uy6.M, iy6Var));
                            p40Var.A.a();
                        }
                        p40Var.u(5);
                        w27 w27Var = p40Var.f;
                        long k = p40Var.k();
                        byte[] bArr2 = p40Var.B;
                        w27Var.I(k, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        p40Var.h(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                jj2 jj2Var = (jj2) this.c;
                sr4 sr4Var = (sr4) this.b;
                dc3 dc3Var = (dc3) this.d;
                w40 w40Var = (w40) jj2Var.c;
                String str = nkc.a;
                lc3 lc3Var = ((v84) w40Var).a.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 1009, new hc3(U, sr4Var, dc3Var, (byte) 23));
                return;
            case 13:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.b;
                wd6 wd6Var = (wd6) this.d;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new tz(wd6Var, b));
                    }
                    synchronized (s50.s) {
                        int i7 = s50.u - 1;
                        s50.u = i7;
                        if (i7 == 0) {
                            ScheduledExecutorService scheduledExecutorService = s50.t;
                            scheduledExecutorService.getClass();
                            scheduledExecutorService.shutdown();
                            s50.t = null;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new tz(wd6Var, b));
                    }
                    synchronized (s50.s) {
                        int i8 = s50.u - 1;
                        s50.u = i8;
                        if (i8 == 0) {
                            ScheduledExecutorService scheduledExecutorService2 = s50.t;
                            scheduledExecutorService2.getClass();
                            scheduledExecutorService2.shutdown();
                            s50.t = null;
                        }
                        throw th2;
                    }
                }
            case 14:
                le0 le0Var = (le0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    le0Var.a.b(false);
                    m41.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    le0Var.finishFragment();
                    return;
                } else {
                    le0Var.a.b(false);
                    gwb.x(null, 2131743453, m41.b0(le0Var), null);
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
                    if ((str3 == null || (uma.Q(string, str3) && i9 > yi0Var.b)) && uma.Q(string, yi0.c()) && i9 > yi0.d()) {
                        if (!TextUtils.isEmpty(yi0Var.d)) {
                            try {
                                new File(yi0Var.d).delete();
                            } catch (Exception e) {
                                lf4.g(e, true);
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
                            ru7.e().k(ru7.V4, new Object[0]);
                        }
                        am.r(yi0Var.i);
                        wi0 wi0Var = yi0Var.i;
                        boolean z4 = o21.a;
                        am.g3(wi0Var, 1200000L);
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
                            new pic(context, vi0Var).show();
                            return;
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = yi0Var.a;
                    if (str5 == null || yi0Var.b == 0 || !uma.Q(str5, string) || yi0Var.b != i9) {
                        if (!TextUtils.isEmpty(yi0Var.d)) {
                            try {
                                new File(yi0Var.d).delete();
                            } catch (Exception e3) {
                                lf4.g(e3, true);
                            }
                        }
                        yi0Var.d = null;
                        if (!uma.Q(yi0.c(), string) || yi0.d() >= i9) {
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
                    am.r(yi0Var.i);
                    wi0 wi0Var2 = yi0Var.i;
                    boolean z42 = o21.a;
                    am.g3(wi0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    lf4.e("Failed to check for beta update at https://telegram.org/dl/android/apk-public-beta.json received: " + str2, e4);
                    return;
                }
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                ze7 ze7Var = (ze7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    ze7Var.run();
                    return;
                }
                return;
            case 17:
                k5 k5Var = (k5) this.c;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                nn6 nn6Var = (nn6) LaunchActivity.M();
                if (nn6Var == null) {
                    nn6Var = new nn6(k5Var.a);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(nn6Var);
                    }
                }
                nn6Var.H1(((TLRPC.TL_inputStorePaymentAuthCode) tL_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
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
                xkc xkcVar = (xkc) this.c;
                xkc xkcVar2 = (xkc) this.d;
                if (tL_error4 != null) {
                    xkcVar.a(tL_error4);
                    return;
                } else {
                    xkcVar2.a(null);
                    return;
                }
            case 20:
                ((haa) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 21:
                TLObject tLObject5 = (TLObject) this.d;
                li7 li7Var = (li7) this.c;
                haa haaVar = (haa) this.b;
                if (tLObject5 instanceof TLRPC.TL_channels_channelParticipants) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject5;
                    li7Var.k4(tL_channels_channelParticipants.users, false);
                    li7Var.d4(tL_channels_channelParticipants.chats, false);
                    long e5 = djc.h(djc.t0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i11 = 0; i11 < tL_channels_channelParticipants.participants.size(); i11++) {
                        TLRPC.Peer peer = tL_channels_channelParticipants.participants.get(i11).peer;
                        if (peer != null && ca7.C1(peer) != e5 && (X1 = li7Var.X1(Long.valueOf(peer.user_id))) != null && !rjc.z(X1) && !X1.bot) {
                            arrayList6.add(li7Var.m1(peer));
                        }
                    }
                    haaVar.a(arrayList6);
                    return;
                }
                return;
            case 22:
                ((rg2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 23:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                xkc xkcVar3 = (xkc) this.d;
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
                xkcVar3.a(arrayList8);
                return;
            case 24:
                zs0 zs0Var = (zs0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                dq dqVar = (dq) this.d;
                if (zs0Var.y == animatorSet) {
                    zs0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) dqVar.e;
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
                am.g3(new vt0(ju0Var, b), 1000L);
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
                eg7 eg7Var = (eg7) this.d;
                AnimatedFileNative.d(file2.getAbsolutePath(), iArr, 0L);
                am.f3(eg7Var);
                return;
            case 28:
                zw0 zw0Var = (zw0) this.c;
                tv2 tv2Var = (tv2) this.b;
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
                tv2Var.accept(Boolean.valueOf(z));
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
                    lf4.g(e6, true);
                    return;
                }
        }
    }

    public /* synthetic */ kx6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ kx6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ kx6(TLRPC.TL_error tL_error, xkc xkcVar, xkc xkcVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = xkcVar;
        this.d = xkcVar2;
    }
}
