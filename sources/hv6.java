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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class hv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hv6(TLObject tLObject, fg7 fg7Var, m7a m7aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = fg7Var;
        this.b = m7aVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        ib6 ib6Var = (ib6) this.d;
        byte b = 5;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new rz(ib6Var, b));
            }
            synchronized (u40.s) {
                int i = u40.u - 1;
                u40.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = u40.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    u40.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new rz(ib6Var, b));
            }
            synchronized (u40.s) {
                int i2 = u40.u - 1;
                u40.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = u40.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    u40.t = null;
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02e6 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #2, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0302 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #2, #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0306 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #2, #4, #6 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [bg0, vi7] */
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
        cw6 cw6Var;
        ew6 ew6Var;
        int i2;
        TLRPC.User X1;
        byte b = 2;
        r4 = null;
        wh0 wh0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                ov6 ov6Var = (ov6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = ov6Var.C0;
                if (tL_error == null) {
                    ov6Var.D0 = false;
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_stickers) tLObject).stickers);
                    nr7.f(ov6Var.currentAccount).k(nr7.o5, new Object[0]);
                    return;
                }
                return;
            case 1:
                ij.c0(((fg7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_channels_inviteToChannel) this.d, Boolean.TRUE);
                return;
            case 2:
                ij.f(((fg7) this.c).currentAccount, (TLRPC.Chat) this.b, (TLRPC.TL_messages_invitedUsers) this.d);
                return;
            case 3:
                ?? r1 = (vi7) this.c;
                ?? r2 = (ArrayList) this.b;
                wa7 wa7Var = (wa7) this.d;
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
                                long n = bh3.n(ephemeralMessage.peer_id);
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
                                        int Z1 = (int) a87.Z1(r1.currentAccount, c0, r1.Z(n));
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
                wa7Var.run();
                return;
            case 4:
                ij.c0(((nca) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_messages_forwardMessages) this.d, new Object[0]);
                return;
            case 5:
                dac dacVar = (dac) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    a87 a87Var = (a87) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (a87Var != null && (message = a87Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (a87Var.f6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    nr7.f(dacVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                b1 b1Var = (b1) this.c;
                ij.I((Context) this.b, b1Var.c2, new tr9(b1Var, b), (ysb) this.d);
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
                k51[] k51VarArr = (k51[]) this.b;
                b29 b29Var = (b29) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                k51VarArr[0].setText(ve6.M0(2131746325, null).concat("..."));
                k51VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(bgc.t0).checkProxy(b29Var, new o(zArr, k51VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    k51VarArr[0].setText(ve6.M0(2131743560, null));
                    aub.X(k51VarArr[0], ctb.p7, null);
                    return;
                }
            case 9:
                gs gsVar = (gs) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    gsVar.b0((TLRPC.TL_messages_archivedStickers) tLObject2);
                    return;
                }
                return;
            case 10:
                s20 s20Var = (s20) this.c;
                hd hdVar = (hd) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                hdVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_account_saveMusic.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    ag7 ag7Var = s20Var.l2;
                    if (ag7Var != null) {
                        ag7Var.c.add(0, ag7Var.d(document));
                        ag7Var.e();
                    }
                    s20Var.m2.clear();
                    s20Var.m2.addAll(s20Var.l2.c);
                    s20Var.p1.f();
                    ConnectionsManager.getInstance(s20Var.a).sendRequest(tL_account_saveMusic, null);
                    return;
                }
                return;
            case 11:
                r30 r30Var = (r30) this.c;
                p30 p30Var = (p30) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = p30Var.b;
                if (r30Var.G == 4) {
                    r30Var.B = bArr;
                    try {
                        r30Var.p();
                        if (r30Var.e) {
                            z74 a = new m74(r30Var.a).a();
                            r30Var.A = a;
                            a.y(r30Var.F);
                            z74 z74Var = r30Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            xv6 xv6Var = new xv6();
                            aw6 aw6Var = new aw6();
                            List list = Collections.EMPTY_LIST;
                            nr5 nr5Var = pr5.b;
                            ce9 ce9Var = ce9.e;
                            cw6 cw6Var2 = new cw6();
                            fw6 fw6Var = fw6.d;
                            if (aw6Var.b != null && aw6Var.a == null) {
                                z = false;
                            }
                            x1f.p(z);
                            if (fromFile != null) {
                                cw6Var = cw6Var2;
                                ew6Var = new ew6(fromFile, null, aw6Var.a != null ? new bw6(aw6Var) : null, null, list, null, ce9Var, -9223372036854775807L);
                            } else {
                                cw6Var = cw6Var2;
                                ew6Var = null;
                            }
                            z74Var.q0(new jw6("", new zv6(xv6Var), ew6Var, new dw6(cw6Var), rw6.M, fw6Var));
                            r30Var.A.a();
                        }
                        r30Var.s(5);
                        u07 u07Var = r30Var.f;
                        long j = r30Var.j();
                        byte[] bArr2 = r30Var.B;
                        u07Var.N(j, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        r30Var.g(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                r30 r30Var2 = (r30) this.c;
                p30 p30Var2 = (p30) this.b;
                File file2 = (File) this.d;
                ni2 ni2Var = r30Var2.g;
                long j2 = p30Var2.a;
                synchronized (((e30) ni2Var.c).c) {
                    ((e30) ni2Var.c).d.put(Long.valueOf(j2), file2);
                }
                ((e30) ni2Var.c).a.post(new d30(ni2Var, j2, (yq6) ni2Var.b, file2, (byte) 1));
                return;
            case 13:
                ni2 ni2Var2 = (ni2) this.c;
                kq4 kq4Var = (kq4) this.b;
                cb3 cb3Var = (cb3) this.d;
                y30 y30Var = (y30) ni2Var2.c;
                String str = jhc.a;
                kb3 kb3Var = ((u74) y30Var).a.s;
                tj U = kb3Var.U();
                kb3Var.V(U, 1009, new gb3(U, kq4Var, cb3Var, (byte) 23));
                return;
            case 14:
                a();
                return;
            case 15:
                nd0 nd0Var = (nd0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    nd0Var.a.b(false);
                    p31.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    nd0Var.finishFragment();
                    return;
                } else {
                    nd0Var.a.b(false);
                    nsb.y(null, 2131743526, p31.b0(nd0Var), null);
                    return;
                }
            case 16:
                zh0 zh0Var = (zh0) this.c;
                String str2 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                zh0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("version");
                    int i6 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i7 = zh0Var.b;
                    String str3 = zh0Var.a;
                    if ((str3 == null || (vja.R(string, str3) && i6 > zh0Var.b)) && vja.R(string, zh0.c()) && i6 > zh0.d()) {
                        if (!TextUtils.isEmpty(zh0Var.d)) {
                            try {
                                new File(zh0Var.d).delete();
                            } catch (Exception e) {
                                ae4.g(e, true);
                            }
                        }
                        zh0Var.d = null;
                        zh0Var.a = string;
                        zh0Var.b = i6;
                        zh0Var.f = string2;
                        zh0Var.c = optString;
                        zh0Var.e = System.currentTimeMillis();
                        zh0Var.f();
                        if (zh0Var.b != i7) {
                            nr7.e().k(nr7.T4, new Object[0]);
                        }
                        gl.r(zh0Var.i);
                        xh0 xh0Var = zh0Var.i;
                        boolean z4 = r11.a;
                        gl.e3(xh0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (zh0Var.b == i7 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.H1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str4 = zh0Var.a;
                        if (str4 != null && (i2 = zh0Var.b) != 0) {
                            wh0Var = new wh0(str4, i2, zh0Var.c);
                        }
                        if (context == null || wh0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new mfc(context, wh0Var).show();
                            return;
                        } catch (Exception e2) {
                            ae4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = zh0Var.a;
                    if (str5 == null || zh0Var.b == 0 || !vja.R(str5, string) || zh0Var.b != i6) {
                        if (!TextUtils.isEmpty(zh0Var.d)) {
                            try {
                                new File(zh0Var.d).delete();
                            } catch (Exception e3) {
                                ae4.g(e3, true);
                            }
                        }
                        zh0Var.d = null;
                        if (!vja.R(zh0.c(), string) || zh0.d() >= i6) {
                            zh0Var.a = null;
                            zh0Var.b = 0;
                            zh0Var.f = null;
                            zh0Var.c = null;
                        } else {
                            zh0Var.a = string;
                            zh0Var.b = i6;
                            zh0Var.f = string2;
                            zh0Var.c = optString;
                        }
                    } else {
                        zh0Var.f = string2;
                        zh0Var.c = optString;
                    }
                    zh0Var.e = System.currentTimeMillis();
                    zh0Var.f();
                    if (zh0Var.b != i7) {
                    }
                    gl.r(zh0Var.i);
                    xh0 xh0Var2 = zh0Var.i;
                    boolean z42 = r11.a;
                    gl.e3(xh0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    ae4.e("Failed to check for beta update at https://telegram.org/dl/android/apk-public-beta.json received: " + str2, e4);
                    return;
                }
                break;
            case 17:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                jc7 jc7Var = (jc7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    jc7Var.run();
                    return;
                }
                return;
            case 18:
                k5 k5Var = (k5) this.c;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                yk6 yk6Var = (yk6) LaunchActivity.M();
                if (yk6Var == null) {
                    yk6Var = new yk6(k5Var.a);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(yk6Var);
                    }
                }
                yk6Var.E1(((TLRPC.TL_inputStorePaymentAuthCode) tL_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 19:
                ak0 ak0Var = (ak0) this.c;
                zj0 zj0Var = (zj0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                TL_account.contactBirthdays contactbirthdays = new TL_account.contactBirthdays();
                contactbirthdays.contacts = zj0Var.a;
                contactbirthdays.users = arrayList5;
                ak0Var.c = yj0.b(contactbirthdays);
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                shc shcVar = (shc) this.c;
                shc shcVar2 = (shc) this.d;
                if (tL_error4 != null) {
                    shcVar.a(tL_error4);
                    return;
                } else {
                    shcVar2.a(null);
                    return;
                }
            case 21:
                ((m7a) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 22:
                TLObject tLObject5 = (TLObject) this.d;
                fg7 fg7Var = (fg7) this.c;
                m7a m7aVar = (m7a) this.b;
                if (tLObject5 instanceof TLRPC.TL_channels_channelParticipants) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject5;
                    fg7Var.j4(tL_channels_channelParticipants.users, false);
                    fg7Var.c4(tL_channels_channelParticipants.chats, false);
                    long e5 = bgc.h(bgc.t0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i8 = 0; i8 < tL_channels_channelParticipants.participants.size(); i8++) {
                        TLRPC.Peer peer = tL_channels_channelParticipants.participants.get(i8).peer;
                        if (peer != null && a87.B1(peer) != e5 && (X1 = fg7Var.X1(Long.valueOf(peer.user_id))) != null && !ogc.z(X1) && !X1.bot) {
                            arrayList6.add(fg7Var.m1(peer));
                        }
                    }
                    m7aVar.a(arrayList6);
                    return;
                }
                return;
            case 23:
                ((wf2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 24:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                shc shcVar3 = (shc) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                    TLRPC.User user = (TLRPC.User) arrayList7.get(i9);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(user.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    ep0 ep0Var = new ep0();
                    ep0Var.a = user;
                    ep0Var.b = z5;
                    arrayList8.add(ep0Var);
                }
                shcVar3.a(arrayList8);
                return;
            case 25:
                cs0 cs0Var = (cs0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                dp dpVar = (dp) this.d;
                if (cs0Var.y == animatorSet) {
                    cs0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) dpVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    cs0Var.d.setLayerType(2, null);
                    cs0Var.m0(cs0Var.x);
                    cs0Var.c.postOnAnimation(new yr0(cs0Var, animatorSet, r6));
                    return;
                }
                return;
            case 26:
                mt0 mt0Var = (mt0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    y01.u(context2, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject6).url);
                }
                gl.e3(new ys0(mt0Var, (byte) 6), 1000L);
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                cu0 cu0Var = (cu0) this.b;
                zArr2[0] = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    cu0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 28:
                File file3 = (File) this.c;
                int[] iArr = (int[]) this.b;
                ce7 ce7Var = (ce7) this.d;
                AnimatedFileNative.d(file3.getAbsolutePath(), iArr, 0L);
                gl.d3(ce7Var);
                return;
            default:
                cw0 cw0Var = (cw0) this.c;
                su2 su2Var = (su2) this.b;
                String[] strArr = (String[]) this.d;
                cw0Var.getClass();
                int length = strArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        if (cw0Var.getContext().checkSelfPermission(strArr[i10]) != 0) {
                            z = false;
                        } else {
                            i10++;
                        }
                    }
                }
                su2Var.accept(Boolean.valueOf(z));
                return;
        }
    }

    public /* synthetic */ hv6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ hv6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ hv6(TLRPC.TL_error tL_error, shc shcVar, shc shcVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = shcVar;
        this.d = shcVar2;
    }
}
