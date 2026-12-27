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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ t47(TLObject tLObject, wp7 wp7Var, wja wjaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = wp7Var;
        this.b = wjaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0305 A[Catch: Exception -> 0x035b, TryCatch #4 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #5, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0321 A[Catch: Exception -> 0x035b, TryCatch #4 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #5, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0325 A[Catch: Exception -> 0x035b, TryCatch #4 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #5, #7, #9 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [ii0, ms7] */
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
        q57 q57Var;
        s57 s57Var;
        int i2;
        TLRPC.User b2;
        byte b = 2;
        r4 = null;
        ek0 ek0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                c57 c57Var = (c57) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = c57Var.F0;
                if (tL_error == null) {
                    c57Var.G0 = false;
                    arrayList.clear();
                    arrayList.addAll(((imc) tLObject).stickers);
                    q28.f(c57Var.currentAccount).k(q28.u5, new Object[0]);
                    return;
                }
                return;
            case 1:
                dl.c0(((wp7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (qxc) this.d, Boolean.TRUE);
                return;
            case 2:
                dl.f(((wp7) this.c).currentAccount, (TLRPC.Chat) this.b, (clc) this.d);
                return;
            case 3:
                ?? r1 = (ms7) this.c;
                ?? r2 = (ArrayList) this.b;
                fk7 fk7Var = (fk7) this.d;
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
                                long n = cm3.n(ephemeralMessage.peer_id);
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
                                        int g2 = (int) hh7.g2(r1.currentAccount, d0, r1.a0(n));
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
                fk7Var.run();
                return;
            case 4:
                dl.c0(((xoa) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (w3d) this.d, new Object[0]);
                return;
            case 5:
                z7e z7eVar = (z7e) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    hh7 hh7Var = (hh7) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (hh7Var != null && (message = hh7Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (hh7Var.u6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    q28.f(z7eVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                a1 a1Var = (a1) this.c;
                dl.I((Context) this.b, a1Var.f2, new h3a(a1Var, b), (bqd) this.d);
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
                u71[] u71VarArr = (u71[]) this.b;
                yd9 yd9Var = (yd9) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                u71VarArr[0].setText(oo6.M0(2131746170, null).concat("..."));
                u71VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(aee.w0).checkProxy(yd9Var, new n(zArr, u71VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    u71VarArr[0].setText(oo6.M0(2131743362, null));
                    hrd.X(u71VarArr[0], fqd.j7, null);
                    return;
                }
            case 9:
                gu guVar = (gu) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    guVar.k0((njc) tLObject2);
                    return;
                }
                return;
            case 10:
                y40 y40Var = (y40) this.c;
                df dfVar = (df) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                dfVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    osc oscVar = new osc();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    oscVar.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    rp7 rp7Var = y40Var.o2;
                    if (rp7Var != null) {
                        rp7Var.c.add(0, rp7Var.d(document));
                        rp7Var.e();
                    }
                    y40Var.p2.clear();
                    y40Var.p2.addAll(y40Var.o2.c);
                    y40Var.s1.f();
                    ConnectionsManager.getInstance(y40Var.a).sendRequest(oscVar, null);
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
                            cd4 cd4Var = new cd4(y50Var.a);
                            int i6 = cke.s0;
                            cd4Var.b();
                            sd4 a = cd4Var.a();
                            y50Var.A = a;
                            a.y(y50Var.F);
                            sd4 sd4Var = y50Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            l57 l57Var = new l57();
                            o57 o57Var = new o57();
                            List list = Collections.EMPTY_LIST;
                            uv4 uv4Var = r06.b;
                            up9 up9Var = up9.e;
                            q57 q57Var2 = new q57();
                            t57 t57Var = t57.d;
                            if (o57Var.b != null && o57Var.a == null) {
                                z = false;
                            }
                            v2h.q(z);
                            if (fromFile != null) {
                                q57Var = q57Var2;
                                s57Var = new s57(fromFile, null, o57Var.a != null ? new p57(o57Var) : null, null, list, null, up9Var, -9223372036854775807L);
                            } else {
                                q57Var = q57Var2;
                                s57Var = null;
                            }
                            sd4Var.q0(new x57("", new n57(l57Var), s57Var, new r57(q57Var), f67.M, t57Var));
                            y50Var.A.d();
                        }
                        y50Var.u(5);
                        rl2 rl2Var = y50Var.f;
                        long k = y50Var.k();
                        byte[] bArr2 = y50Var.B;
                        rl2Var.Z(k, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        y50Var.h(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                ea7 ea7Var = (ea7) this.c;
                bx4 bx4Var = (bx4) this.b;
                we3 we3Var = (we3) this.d;
                f60 f60Var = (f60) ea7Var.c;
                String str = ufe.a;
                ef3 ef3Var = ((md4) f60Var).a.s;
                nl U = ef3Var.U();
                ef3Var.V(U, 1009, new af3(U, bx4Var, we3Var, (byte) 27));
                return;
            case 13:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.b;
                cl6 cl6Var = (cl6) this.d;
                byte b3 = 8;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new f00(cl6Var, b3));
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
                        handler.post(new f00(cl6Var, b3));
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
                    w51.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    vf0Var.finishFragment();
                    return;
                } else {
                    vf0Var.a.b(false);
                    uwb.v(null, 2131743328, w51.b0(vf0Var), null);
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
                    if ((str3 == null || (pwa.S(string, str3) && i9 > hk0Var.b)) && pwa.S(string, hk0.c()) && i9 > hk0.d()) {
                        if (!TextUtils.isEmpty(hk0Var.d)) {
                            try {
                                new File(hk0Var.d).delete();
                            } catch (Exception e) {
                                lk4.g(e, true);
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
                            q28.e().k(q28.Z4, new Object[0]);
                        }
                        an.r(hk0Var.i);
                        fk0 fk0Var = hk0Var.i;
                        boolean z4 = z31.a;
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
                            new mde(context, ek0Var).show();
                            return;
                        } catch (Exception e2) {
                            lk4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = hk0Var.a;
                    if (str5 == null || hk0Var.b == 0 || !pwa.S(str5, string) || hk0Var.b != i9) {
                        if (!TextUtils.isEmpty(hk0Var.d)) {
                            try {
                                new File(hk0Var.d).delete();
                            } catch (Exception e3) {
                                lk4.g(e3, true);
                            }
                        }
                        hk0Var.d = null;
                        if (!pwa.S(hk0.c(), string) || hk0.d() >= i9) {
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
                    boolean z42 = z31.a;
                    an.i3(fk0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    lk4.e("Failed to check for beta update at null received: " + str2, e4);
                    return;
                }
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                fl7 fl7Var = (fl7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    fl7Var.run();
                    return;
                }
                return;
            case 17:
                k5 k5Var = (k5) this.c;
                hbd hbdVar = (hbd) this.b;
                odc odcVar = (odc) this.d;
                vu6 vu6Var = (vu6) LaunchActivity.N();
                if (vu6Var == null) {
                    vu6Var = new vu6(k5Var.a);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(vu6Var);
                    }
                }
                vu6Var.W1(((TLRPC.TL_inputStorePaymentAuthCode) hbdVar.purpose).phone_number, odcVar.sent_code);
                return;
            case 18:
                hm0 hm0Var = (hm0) this.c;
                gm0 gm0Var = (gm0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                vhc vhcVar = new vhc();
                vhcVar.contacts = gm0Var.a;
                vhcVar.users = arrayList5;
                hm0Var.c = fm0.b(vhcVar);
                return;
            case 19:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                ege egeVar = (ege) this.c;
                ege egeVar2 = (ege) this.d;
                if (tL_error4 != null) {
                    egeVar.a(tL_error4);
                    return;
                } else {
                    egeVar2.a(null);
                    return;
                }
            case 20:
                ((wja) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 21:
                TLObject tLObject5 = (TLObject) this.d;
                wp7 wp7Var = (wp7) this.c;
                wja wjaVar = (wja) this.b;
                if (tLObject5 instanceof hhc) {
                    hhc hhcVar = (hhc) tLObject5;
                    wp7Var.q4(hhcVar.users, false);
                    wp7Var.j4(hhcVar.chats, false);
                    long e5 = aee.h(aee.w0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i11 = 0; i11 < hhcVar.participants.size(); i11++) {
                        TLRPC.Peer peer = hhcVar.participants.get(i11).peer;
                        if (peer != null && hh7.F1(peer) != e5 && (b2 = wp7Var.b2(Long.valueOf(peer.user_id))) != null && !nee.z(b2) && !b2.bot) {
                            arrayList6.add(wp7Var.q1(peer));
                        }
                    }
                    wjaVar.a(arrayList6);
                    return;
                }
                return;
            case 22:
                ((xi2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 23:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                ege egeVar3 = (ege) this.d;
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
                egeVar3.a(arrayList8);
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
                if (tLObject6 instanceof tnc) {
                    f31.u(context2, ((tnc) tLObject6).url);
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
                mn7 mn7Var = (mn7) this.d;
                AnimatedFileNative.d(file2.getAbsolutePath(), iArr, 0L);
                an.h3(mn7Var);
                return;
            case 28:
                hy0 hy0Var = (hy0) this.c;
                fy2 fy2Var = (fy2) this.b;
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
                fy2Var.accept(Boolean.valueOf(z));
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
                    lk4.g(e6, true);
                    return;
                }
        }
    }

    public /* synthetic */ t47(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ t47(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ t47(TLRPC.TL_error tL_error, ege egeVar, ege egeVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = egeVar;
        this.d = egeVar2;
    }
}
