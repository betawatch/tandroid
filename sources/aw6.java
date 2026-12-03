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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class aw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ aw6(TLObject tLObject, zg7 zg7Var, c8a c8aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = zg7Var;
        this.b = c8aVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        cc6 cc6Var = (cc6) this.d;
        byte b = 5;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new e00(cc6Var, b));
            }
            synchronized (h50.s) {
                int i = h50.u - 1;
                h50.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = h50.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    h50.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new e00(cc6Var, b));
            }
            synchronized (h50.s) {
                int i2 = h50.u - 1;
                h50.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = h50.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    h50.t = null;
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02e6 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0302 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0306 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #3, #5, #6 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [og0, pj7] */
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
        vw6 vw6Var;
        xw6 xw6Var;
        int i2;
        TLRPC.User X1;
        byte b = 2;
        r4 = null;
        ji0 ji0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                hw6 hw6Var = (hw6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = hw6Var.C0;
                if (tL_error == null) {
                    hw6Var.D0 = false;
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_stickers) tLObject).stickers);
                    es7.f(hw6Var.currentAccount).k(es7.o5, new Object[0]);
                    return;
                }
                return;
            case 1:
                qj.c0(((zg7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_channels_inviteToChannel) this.d, Boolean.TRUE);
                return;
            case 2:
                qj.f(((zg7) this.c).currentAccount, (TLRPC.Chat) this.b, (TLRPC.TL_messages_invitedUsers) this.d);
                return;
            case 3:
                ?? r1 = (pj7) this.c;
                ?? r2 = (ArrayList) this.b;
                pb7 pb7Var = (pb7) this.d;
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
                                        int Z1 = (int) t87.Z1(r1.currentAccount, c0, r1.Z(n));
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
                pb7Var.run();
                return;
            case 4:
                qj.c0(((dda) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_messages_forwardMessages) this.d, new Object[0]);
                return;
            case 5:
                zac zacVar = (zac) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    t87 t87Var = (t87) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (t87Var != null && (message = t87Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (t87Var.g6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    es7.f(zacVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                b1 b1Var = (b1) this.c;
                qj.I((Context) this.b, b1Var.c2, new ls9(b1Var, b), (stb) this.d);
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
                w51[] w51VarArr = (w51[]) this.b;
                t29 t29Var = (t29) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                w51VarArr[0].setText(pf6.M0(2131746320, null).concat("..."));
                w51VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(ygc.t0).checkProxy(t29Var, new o(zArr, w51VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    w51VarArr[0].setText(pf6.M0(2131743554, null));
                    vub.X(w51VarArr[0], xtb.p7, null);
                    return;
                }
            case 9:
                ts tsVar = (ts) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    tsVar.c0((TLRPC.TL_messages_archivedStickers) tLObject2);
                    return;
                }
                return;
            case 10:
                f30 f30Var = (f30) this.c;
                pd pdVar = (pd) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                pdVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_account_saveMusic.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    ug7 ug7Var = f30Var.l2;
                    if (ug7Var != null) {
                        ug7Var.c.add(0, ug7Var.d(document));
                        ug7Var.e();
                    }
                    f30Var.m2.clear();
                    f30Var.m2.addAll(f30Var.l2.c);
                    f30Var.p1.f();
                    ConnectionsManager.getInstance(f30Var.a).sendRequest(tL_account_saveMusic, null);
                    return;
                }
                return;
            case 11:
                e40 e40Var = (e40) this.c;
                c40 c40Var = (c40) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = c40Var.b;
                if (e40Var.G == 4) {
                    e40Var.B = bArr;
                    try {
                        e40Var.p();
                        if (e40Var.e) {
                            g84 g84Var = new g84(e40Var.a);
                            int i6 = mlc.l0;
                            w2f.p(!g84Var.A);
                            g84Var.C = false;
                            t84 a = g84Var.a();
                            e40Var.A = a;
                            a.y(e40Var.F);
                            t84 t84Var = e40Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            qw6 qw6Var = new qw6();
                            tw6 tw6Var = new tw6();
                            List list = Collections.EMPTY_LIST;
                            hs5 hs5Var = js5.b;
                            te9 te9Var = te9.e;
                            vw6 vw6Var2 = new vw6();
                            yw6 yw6Var = yw6.d;
                            if (tw6Var.b != null && tw6Var.a == null) {
                                z = false;
                            }
                            w2f.p(z);
                            if (fromFile != null) {
                                vw6Var = vw6Var2;
                                xw6Var = new xw6(fromFile, null, tw6Var.a != null ? new uw6(tw6Var) : null, null, list, null, te9Var, -9223372036854775807L);
                            } else {
                                vw6Var = vw6Var2;
                                xw6Var = null;
                            }
                            t84Var.q0(new cx6("", new sw6(qw6Var), xw6Var, new ww6(vw6Var), kx6.M, yw6Var));
                            e40Var.A.a();
                        }
                        e40Var.s(5);
                        n17 n17Var = e40Var.f;
                        long j = e40Var.j();
                        byte[] bArr2 = e40Var.B;
                        n17Var.M(j, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        e40Var.g(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                e40 e40Var2 = (e40) this.c;
                c40 c40Var2 = (c40) this.b;
                File file2 = (File) this.d;
                aj2 aj2Var = e40Var2.g;
                long j2 = c40Var2.a;
                synchronized (((r30) aj2Var.c).c) {
                    ((r30) aj2Var.c).d.put(Long.valueOf(j2), file2);
                }
                ((r30) aj2Var.c).a.post(new q30(aj2Var, j2, (rr6) aj2Var.b, file2, (byte) 1));
                return;
            case 13:
                aj2 aj2Var2 = (aj2) this.c;
                dr4 dr4Var = (dr4) this.b;
                vb3 vb3Var = (vb3) this.d;
                l40 l40Var = (l40) aj2Var2.c;
                String str = hic.a;
                dc3 dc3Var = ((o84) l40Var).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1009, new zb3(U, dr4Var, vb3Var, (byte) 23));
                return;
            case 14:
                a();
                return;
            case 15:
                ae0 ae0Var = (ae0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    ae0Var.a.b(false);
                    b41.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    ae0Var.finishFragment();
                    return;
                } else {
                    ae0Var.a.b(false);
                    utb.x(null, 2131743520, b41.b0(ae0Var), null);
                    return;
                }
            case 16:
                mi0 mi0Var = (mi0) this.c;
                String str2 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                mi0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("version");
                    int i7 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i8 = mi0Var.b;
                    String str3 = mi0Var.a;
                    if ((str3 == null || (mka.R(string, str3) && i7 > mi0Var.b)) && mka.R(string, mi0.c()) && i7 > mi0.d()) {
                        if (!TextUtils.isEmpty(mi0Var.d)) {
                            try {
                                new File(mi0Var.d).delete();
                            } catch (Exception e) {
                                ve4.g(e, true);
                            }
                        }
                        mi0Var.d = null;
                        mi0Var.a = string;
                        mi0Var.b = i7;
                        mi0Var.f = string2;
                        mi0Var.c = optString;
                        mi0Var.e = System.currentTimeMillis();
                        mi0Var.f();
                        if (mi0Var.b != i8) {
                            es7.e().k(es7.T4, new Object[0]);
                        }
                        ol.r(mi0Var.i);
                        ki0 ki0Var = mi0Var.i;
                        boolean z4 = d21.a;
                        ol.e3(ki0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (mi0Var.b == i8 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.H1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str4 = mi0Var.a;
                        if (str4 != null && (i2 = mi0Var.b) != 0) {
                            ji0Var = new ji0(str4, i2, mi0Var.c);
                        }
                        if (context == null || ji0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new jgc(context, ji0Var).show();
                            return;
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = mi0Var.a;
                    if (str5 == null || mi0Var.b == 0 || !mka.R(str5, string) || mi0Var.b != i7) {
                        if (!TextUtils.isEmpty(mi0Var.d)) {
                            try {
                                new File(mi0Var.d).delete();
                            } catch (Exception e3) {
                                ve4.g(e3, true);
                            }
                        }
                        mi0Var.d = null;
                        if (!mka.R(mi0.c(), string) || mi0.d() >= i7) {
                            mi0Var.a = null;
                            mi0Var.b = 0;
                            mi0Var.f = null;
                            mi0Var.c = null;
                        } else {
                            mi0Var.a = string;
                            mi0Var.b = i7;
                            mi0Var.f = string2;
                            mi0Var.c = optString;
                        }
                    } else {
                        mi0Var.f = string2;
                        mi0Var.c = optString;
                    }
                    mi0Var.e = System.currentTimeMillis();
                    mi0Var.f();
                    if (mi0Var.b != i8) {
                    }
                    ol.r(mi0Var.i);
                    ki0 ki0Var2 = mi0Var.i;
                    boolean z42 = d21.a;
                    ol.e3(ki0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    ve4.e("Failed to check for beta update at https://telegram.org/dl/android/apk-public-beta.json received: " + str2, e4);
                    return;
                }
                break;
            case 17:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                cd7 cd7Var = (cd7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    cd7Var.run();
                    return;
                }
                return;
            case 18:
                k5 k5Var = (k5) this.c;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                sl6 sl6Var = (sl6) LaunchActivity.M();
                if (sl6Var == null) {
                    sl6Var = new sl6(k5Var.a);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(sl6Var);
                    }
                }
                sl6Var.F1(((TLRPC.TL_inputStorePaymentAuthCode) tL_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 19:
                nk0 nk0Var = (nk0) this.c;
                mk0 mk0Var = (mk0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                TL_account.contactBirthdays contactbirthdays = new TL_account.contactBirthdays();
                contactbirthdays.contacts = mk0Var.a;
                contactbirthdays.users = arrayList5;
                nk0Var.c = lk0.b(contactbirthdays);
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                qic qicVar = (qic) this.c;
                qic qicVar2 = (qic) this.d;
                if (tL_error4 != null) {
                    qicVar.a(tL_error4);
                    return;
                } else {
                    qicVar2.a(null);
                    return;
                }
            case 21:
                ((c8a) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 22:
                TLObject tLObject5 = (TLObject) this.d;
                zg7 zg7Var = (zg7) this.c;
                c8a c8aVar = (c8a) this.b;
                if (tLObject5 instanceof TLRPC.TL_channels_channelParticipants) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject5;
                    zg7Var.i4(tL_channels_channelParticipants.users, false);
                    zg7Var.b4(tL_channels_channelParticipants.chats, false);
                    long e5 = ygc.h(ygc.t0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                        TLRPC.Peer peer = tL_channels_channelParticipants.participants.get(i9).peer;
                        if (peer != null && t87.B1(peer) != e5 && (X1 = zg7Var.X1(Long.valueOf(peer.user_id))) != null && !mhc.z(X1) && !X1.bot) {
                            arrayList6.add(zg7Var.m1(peer));
                        }
                    }
                    c8aVar.a(arrayList6);
                    return;
                }
                return;
            case 23:
                ((jg2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 24:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                qic qicVar3 = (qic) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                    TLRPC.User user = (TLRPC.User) arrayList7.get(i10);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(user.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    qp0 qp0Var = new qp0();
                    qp0Var.a = user;
                    qp0Var.b = z5;
                    arrayList8.add(qp0Var);
                }
                qicVar3.a(arrayList8);
                return;
            case 25:
                os0 os0Var = (os0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                qp qpVar = (qp) this.d;
                if (os0Var.y == animatorSet) {
                    os0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) qpVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    os0Var.d.setLayerType(2, null);
                    os0Var.n0(os0Var.x);
                    os0Var.c.postOnAnimation(new ks0(os0Var, animatorSet, r6));
                    return;
                }
                return;
            case 26:
                yt0 yt0Var = (yt0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    k11.u(context2, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject6).url);
                }
                ol.e3(new kt0(yt0Var, (byte) 6), 1000L);
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                ou0 ou0Var = (ou0) this.b;
                zArr2[0] = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    ou0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 28:
                File file3 = (File) this.c;
                int[] iArr = (int[]) this.b;
                ve7 ve7Var = (ve7) this.d;
                AnimatedFileNative.d(file3.getAbsolutePath(), iArr, 0L);
                ol.d3(ve7Var);
                return;
            default:
                ow0 ow0Var = (ow0) this.c;
                lv2 lv2Var = (lv2) this.b;
                String[] strArr = (String[]) this.d;
                ow0Var.getClass();
                int length = strArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        if (ow0Var.getContext().checkSelfPermission(strArr[i11]) != 0) {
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

    public /* synthetic */ aw6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ aw6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ aw6(TLRPC.TL_error tL_error, qic qicVar, qic qicVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = qicVar;
        this.d = qicVar2;
    }
}
