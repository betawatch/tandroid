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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class qz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ qz6(TLObject tLObject, mk7 mk7Var, nca ncaVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = mk7Var;
        this.b = ncaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ea A[Catch: Exception -> 0x0340, TryCatch #0 {Exception -> 0x0340, blocks: (B:102:0x022d, B:104:0x0250, B:106:0x0256, B:108:0x028c, B:110:0x0290, B:112:0x0294, B:114:0x029a, B:116:0x029e, B:117:0x02dd, B:119:0x02ea, B:120:0x02f5, B:122:0x0306, B:124:0x030a, B:126:0x030e, B:128:0x0312, B:130:0x0316, B:131:0x0318, B:133:0x031c, B:135:0x0320, B:138:0x032b, B:144:0x033c, B:150:0x02a3, B:152:0x02ab, B:157:0x02b7, B:158:0x02ba, B:160:0x02c6, B:162:0x02cc, B:163:0x02d5, B:164:0x025a, B:166:0x0264, B:168:0x026a, B:170:0x0272, B:175:0x027e, B:176:0x0281, B:172:0x0279, B:140:0x0332, B:154:0x02b2), top: B:101:0x022d, inners: #2, #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0306 A[Catch: Exception -> 0x0340, TryCatch #0 {Exception -> 0x0340, blocks: (B:102:0x022d, B:104:0x0250, B:106:0x0256, B:108:0x028c, B:110:0x0290, B:112:0x0294, B:114:0x029a, B:116:0x029e, B:117:0x02dd, B:119:0x02ea, B:120:0x02f5, B:122:0x0306, B:124:0x030a, B:126:0x030e, B:128:0x0312, B:130:0x0316, B:131:0x0318, B:133:0x031c, B:135:0x0320, B:138:0x032b, B:144:0x033c, B:150:0x02a3, B:152:0x02ab, B:157:0x02b7, B:158:0x02ba, B:160:0x02c6, B:162:0x02cc, B:163:0x02d5, B:164:0x025a, B:166:0x0264, B:168:0x026a, B:170:0x0272, B:175:0x027e, B:176:0x0281, B:172:0x0279, B:140:0x0332, B:154:0x02b2), top: B:101:0x022d, inners: #2, #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x030a A[Catch: Exception -> 0x0340, TryCatch #0 {Exception -> 0x0340, blocks: (B:102:0x022d, B:104:0x0250, B:106:0x0256, B:108:0x028c, B:110:0x0290, B:112:0x0294, B:114:0x029a, B:116:0x029e, B:117:0x02dd, B:119:0x02ea, B:120:0x02f5, B:122:0x0306, B:124:0x030a, B:126:0x030e, B:128:0x0312, B:130:0x0316, B:131:0x0318, B:133:0x031c, B:135:0x0320, B:138:0x032b, B:144:0x033c, B:150:0x02a3, B:152:0x02ab, B:157:0x02b7, B:158:0x02ba, B:160:0x02c6, B:162:0x02cc, B:163:0x02d5, B:164:0x025a, B:166:0x0264, B:168:0x026a, B:170:0x0272, B:175:0x027e, B:176:0x0281, B:172:0x0279, B:140:0x0332, B:154:0x02b2), top: B:101:0x022d, inners: #2, #3, #7 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [cn7, ph0] */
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
        n07 n07Var;
        p07 p07Var;
        int i2;
        k2d b2;
        byte b = 2;
        r4 = null;
        lj0 lj0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                zz6 zz6Var = (zz6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = zz6Var.F0;
                if (tL_error == null) {
                    zz6Var.G0 = false;
                    arrayList.clear();
                    arrayList.addAll(((ygd) tLObject).stickers);
                    ex7.f(zz6Var.currentAccount).k(ex7.u5, new Object[0]);
                    return;
                }
                return;
            case 1:
                qk.c0(((mk7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (wtd) this.d, Boolean.TRUE);
                return;
            case 2:
                qk.f(((mk7) this.c).currentAccount, (bxb) this.b, (efd) this.d);
                return;
            case 3:
                ?? r1 = (cn7) this.c;
                ?? r2 = (ArrayList) this.b;
                ye7 ye7Var = (ye7) this.d;
                int size = r2.size();
                while (r6 < size) {
                    Object obj = r2.get(r6);
                    r6++;
                    k2c k2cVar = (k2c) obj;
                    if (k2cVar.top_msg_id == 0) {
                        TLRPC.MessageReplyHeader messageReplyHeader = k2cVar.reply_to;
                        if (messageReplyHeader instanceof TLRPC.TL_messageReplyHeader) {
                            int i3 = messageReplyHeader.reply_to_top_id;
                            if (i3 != 0) {
                                messageReplyHeader.forum_topic = true;
                                k2cVar.top_msg_id = i3;
                                k2cVar.flags |= 2;
                            } else if (messageReplyHeader.reply_to_msg_id != 0) {
                                long n = gj3.n(k2cVar.peer_id);
                                TLRPC.MessageReplyHeader messageReplyHeader2 = k2cVar.reply_to;
                                boolean z2 = messageReplyHeader2.reply_to_ephemeral;
                                int i4 = messageReplyHeader2.reply_to_msg_id;
                                if (z2) {
                                    k2c Y = r1.Y(i4, n);
                                    if (Y != null && (i = Y.top_msg_id) != 0) {
                                        k2cVar.reply_to.forum_topic = true;
                                        k2cVar.top_msg_id = i;
                                        k2cVar.flags |= 2;
                                    }
                                } else {
                                    TLRPC.Message e0 = r1.e0(n, i4);
                                    if (e0 != null) {
                                        int h2 = (int) dc7.h2(r1.currentAccount, e0, r1.b0(n));
                                        k2cVar.top_msg_id = h2;
                                        if (h2 != 0) {
                                            k2cVar.reply_to.forum_topic = true;
                                            k2cVar.flags |= 2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                r1.m1(r2, true);
                ye7Var.run();
                return;
            case 4:
                qk.c0(((oha) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (b0e) this.d, new Object[0]);
                return;
            case 5:
                x3f x3fVar = (x3f) this.c;
                String str = (String) this.b;
                dc7 dc7Var = (dc7) this.d;
                x3fVar.N.remove(str);
                TLRPC.Message message2 = dc7Var.k;
                if (message2.translatedUntranslatedStart >= 0) {
                    message2.translatedUntranslatedStart = -1;
                    message2.translatedText = null;
                    ex7.f(x3fVar.currentAccount).k(ex7.O1, dc7Var);
                    return;
                }
                return;
            case 6:
                x3f x3fVar2 = (x3f) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    dc7 dc7Var2 = (dc7) arrayList3.get(i5);
                    TLRPC.Message message3 = (TLRPC.Message) arrayList2.get(i5);
                    if (dc7Var2 != null && (message = dc7Var2.k) != null && message3 != null) {
                        message.translatedText = message3.translatedText;
                        message.translatedPoll = message3.translatedPoll;
                        message.translatedToLanguage = message3.translatedToLanguage;
                        if (dc7Var2.w6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    ex7.f(x3fVar2.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 7:
                a1 a1Var = (a1) this.c;
                qk.I((Context) this.b, a1Var.f2, new sw9(a1Var, b), (ule) this.d);
                return;
            case 8:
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
            case 9:
                boolean[] zArr = (boolean[]) this.c;
                s61[] s61VarArr = (s61[]) this.b;
                r79 r79Var = (r79) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                s61VarArr[0].setText(fj6.M0(2131746137, null).concat("..."));
                s61VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(t9f.w0).checkProxy(r79Var, new n(zArr, s61VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    s61VarArr[0].setText(fj6.M0(2131743328, null));
                    ane.X(s61VarArr[0], yle.j7, null);
                    return;
                }
            case 10:
                st stVar = (st) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    stVar.k0((vcd) tLObject2);
                    return;
                }
                return;
            case 11:
                j40 j40Var = (j40) this.c;
                ze zeVar = (ze) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                zeVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    wod wodVar = new wod();
                    z5c z5cVar = new z5c((byte) 0);
                    wodVar.id = z5cVar;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    z5cVar.id = document.id;
                    z5cVar.access_hash = document.access_hash;
                    z5cVar.file_reference = document.file_reference;
                    hk7 hk7Var = j40Var.o2;
                    if (hk7Var != null) {
                        hk7Var.c.add(0, hk7Var.d(document));
                        hk7Var.e();
                    }
                    j40Var.p2.clear();
                    j40Var.p2.addAll(j40Var.o2.c);
                    j40Var.s1.f();
                    ConnectionsManager.getInstance(j40Var.a).sendRequest(wodVar, null);
                    return;
                }
                return;
            case 12:
                j50 j50Var = (j50) this.c;
                g50 g50Var = (g50) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = g50Var.b;
                if (j50Var.G == 4) {
                    j50Var.B = bArr;
                    try {
                        j50Var.r();
                        if (j50Var.e) {
                            p94 p94Var = new p94(j50Var.a);
                            int i6 = yff.s0;
                            p94Var.b();
                            fa4 a = p94Var.a();
                            j50Var.A = a;
                            a.y(j50Var.F);
                            fa4 fa4Var = j50Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            i07 i07Var = new i07();
                            l07 l07Var = new l07();
                            List list = Collections.EMPTY_LIST;
                            yr4 yr4Var = fv5.b;
                            gj9 gj9Var = gj9.e;
                            n07 n07Var2 = new n07();
                            q07 q07Var = q07.d;
                            if (l07Var.b != null && l07Var.a == null) {
                                z = false;
                            }
                            wyh.q(z);
                            if (fromFile != null) {
                                n07Var = n07Var2;
                                p07Var = new p07(fromFile, null, l07Var.a != null ? new m07(l07Var) : null, null, list, null, gj9Var, -9223372036854775807L);
                            } else {
                                n07Var = n07Var2;
                                p07Var = null;
                            }
                            fa4Var.q0(new u07("", new k07(i07Var), p07Var, new o07(n07Var), c17.M, q07Var));
                            j50Var.A.a();
                        }
                        j50Var.u(5);
                        gj2 gj2Var = j50Var.f;
                        long k = j50Var.k();
                        byte[] bArr2 = j50Var.B;
                        gj2Var.X(k, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        j50Var.h(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 13:
                c57 c57Var = (c57) this.c;
                et4 et4Var = (et4) this.b;
                bc3 bc3Var = (bc3) this.d;
                q50 q50Var = (q50) c57Var.c;
                String str2 = lbf.a;
                jc3 jc3Var = ((z94) q50Var).a.s;
                al U = jc3Var.U();
                jc3Var.V(U, 1009, new fc3(U, et4Var, bc3Var, (byte) 27));
                return;
            case 14:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.b;
                df6 df6Var = (df6) this.d;
                byte b3 = 8;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new qz(df6Var, b3));
                    }
                    synchronized (n60.s) {
                        int i7 = n60.u - 1;
                        n60.u = i7;
                        if (i7 == 0) {
                            ScheduledExecutorService scheduledExecutorService = n60.t;
                            scheduledExecutorService.getClass();
                            scheduledExecutorService.shutdown();
                            n60.t = null;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new qz(df6Var, b3));
                    }
                    synchronized (n60.s) {
                        int i8 = n60.u - 1;
                        n60.u = i8;
                        if (i8 == 0) {
                            ScheduledExecutorService scheduledExecutorService2 = n60.t;
                            scheduledExecutorService2.getClass();
                            scheduledExecutorService2.shutdown();
                            n60.t = null;
                        }
                        throw th2;
                    }
                }
            case 15:
                cf0 cf0Var = (cf0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    cf0Var.a.b(false);
                    v41.e0(tL_error3);
                    return;
                } else if (!mob.d(psb.a, tLObject4)) {
                    cf0Var.finishFragment();
                    return;
                } else {
                    cf0Var.a.b(false);
                    mob.w(null, 2131743294, v41.b0(cf0Var), null);
                    return;
                }
            case 16:
                oj0 oj0Var = (oj0) this.c;
                String str3 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                oj0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    String string = jSONObject.getString("version");
                    int i9 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i10 = oj0Var.b;
                    String str4 = oj0Var.a;
                    if ((str4 == null || (apa.S(string, str4) && i9 > oj0Var.b)) && apa.S(string, oj0.c()) && i9 > oj0.d()) {
                        if (!TextUtils.isEmpty(oj0Var.d)) {
                            try {
                                new File(oj0Var.d).delete();
                            } catch (Exception e) {
                                ug4.g(e, true);
                            }
                        }
                        oj0Var.d = null;
                        oj0Var.a = string;
                        oj0Var.b = i9;
                        oj0Var.f = string2;
                        oj0Var.c = optString;
                        oj0Var.e = System.currentTimeMillis();
                        oj0Var.f();
                        if (oj0Var.b != i10) {
                            ex7.e().k(ex7.Z4, new Object[0]);
                        }
                        nm.r(oj0Var.i);
                        mj0 mj0Var = oj0Var.i;
                        boolean z4 = z21.a;
                        nm.i3(mj0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (oj0Var.b == i10 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.N1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str5 = oj0Var.a;
                        if (str5 != null && (i2 = oj0Var.b) != 0) {
                            lj0Var = new lj0(str5, i2, oj0Var.c);
                        }
                        if (context == null || lj0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new g9f(context, lj0Var).show();
                            return;
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                            return;
                        }
                    }
                    String str6 = oj0Var.a;
                    if (str6 == null || oj0Var.b == 0 || !apa.S(str6, string) || oj0Var.b != i9) {
                        if (!TextUtils.isEmpty(oj0Var.d)) {
                            try {
                                new File(oj0Var.d).delete();
                            } catch (Exception e3) {
                                ug4.g(e3, true);
                            }
                        }
                        oj0Var.d = null;
                        if (!apa.S(oj0.c(), string) || oj0.d() >= i9) {
                            oj0Var.a = null;
                            oj0Var.b = 0;
                            oj0Var.f = null;
                            oj0Var.c = null;
                        } else {
                            oj0Var.a = string;
                            oj0Var.b = i9;
                            oj0Var.f = string2;
                            oj0Var.c = optString;
                        }
                    } else {
                        oj0Var.f = string2;
                        oj0Var.c = optString;
                    }
                    oj0Var.e = System.currentTimeMillis();
                    oj0Var.f();
                    if (oj0Var.b != i10) {
                    }
                    nm.r(oj0Var.i);
                    mj0 mj0Var2 = oj0Var.i;
                    boolean z42 = z21.a;
                    nm.i3(mj0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    ug4.e("Failed to check for beta update at https://telegram.org/dl/android/apk-public-beta.json received: " + str3, e4);
                    return;
                }
                break;
            case 17:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                qg7 qg7Var = (qg7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    qg7Var.run();
                    return;
                }
                return;
            case 18:
                j5 j5Var = (j5) this.c;
                m7e m7eVar = (m7e) this.b;
                r0d r0dVar = (r0d) this.d;
                kp6 kp6Var = (kp6) LaunchActivity.N();
                if (kp6Var == null) {
                    kp6Var = new kp6(j5Var.a);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(kp6Var);
                    }
                }
                kp6Var.W1(((ebc) m7eVar.purpose).phone_number, r0dVar.sent_code);
                return;
            case 19:
                ml0 ml0Var = (ml0) this.c;
                ll0 ll0Var = (ll0) this.b;
                ArrayList<k2d> arrayList5 = (ArrayList) this.d;
                z9d z9dVar = new z9d();
                z9dVar.contacts = ll0Var.a;
                z9dVar.users = arrayList5;
                ml0Var.c = zzf.o(z9dVar);
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                ubf ubfVar = (ubf) this.c;
                ubf ubfVar2 = (ubf) this.d;
                if (tL_error4 != null) {
                    ubfVar.a(tL_error4);
                    return;
                } else {
                    ubfVar2.a(null);
                    return;
                }
            case 21:
                ((nca) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 22:
                TLObject tLObject5 = (TLObject) this.d;
                mk7 mk7Var = (mk7) this.c;
                nca ncaVar = (nca) this.b;
                if (tLObject5 instanceof g9d) {
                    g9d g9dVar = (g9d) tLObject5;
                    mk7Var.o4(g9dVar.users, false);
                    mk7Var.h4(g9dVar.chats, false);
                    long e5 = t9f.h(t9f.w0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i11 = 0; i11 < g9dVar.participants.size(); i11++) {
                        ukc ukcVar = g9dVar.participants.get(i11).peer;
                        if (ukcVar != null && dc7.G1(ukcVar) != e5 && (b2 = mk7Var.b2(Long.valueOf(ukcVar.user_id))) != null && !faf.z(b2) && !b2.bot) {
                            arrayList6.add(mk7Var.p1(ukcVar));
                        }
                    }
                    ncaVar.a(arrayList6);
                    return;
                }
                return;
            case 23:
                ((ng2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 24:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                ubf ubfVar3 = (ubf) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                    k2d k2dVar = (k2d) arrayList7.get(i12);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(k2dVar.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    pq0 pq0Var = new pq0();
                    pq0Var.a = k2dVar;
                    pq0Var.b = z5;
                    arrayList8.add(pq0Var);
                }
                ubfVar3.a(arrayList8);
                return;
            case 25:
                kt0 kt0Var = (kt0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                qq qqVar = (qq) this.d;
                if (kt0Var.y == animatorSet) {
                    kt0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) qqVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    kt0Var.d.setLayerType(2, null);
                    kt0Var.v0(kt0Var.x);
                    kt0Var.c.postOnAnimation(new ht0(kt0Var, animatorSet, r6));
                    return;
                }
                return;
            case 26:
                ru0 ru0Var = (ru0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof xid) {
                    f21.u(context2, ((xid) tLObject6).url);
                }
                nm.i3(new eu0(ru0Var, (byte) 6), 1000L);
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                hv0 hv0Var = (hv0) this.b;
                zArr2[0] = false;
                if (mob.d(psb.b, tLObject7)) {
                    hv0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 28:
                File file2 = (File) this.c;
                int[] iArr = (int[]) this.b;
                di7 di7Var = (di7) this.d;
                AnimatedFileNative.d(file2.getAbsolutePath(), iArr, 0L);
                nm.h3(di7Var);
                return;
            default:
                hx0 hx0Var = (hx0) this.c;
                pv2 pv2Var = (pv2) this.b;
                String[] strArr = (String[]) this.d;
                hx0Var.getClass();
                int length = strArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 < length) {
                        if (hx0Var.getContext().checkSelfPermission(strArr[i13]) != 0) {
                            z = false;
                        } else {
                            i13++;
                        }
                    }
                }
                pv2Var.accept(Boolean.valueOf(z));
                return;
        }
    }

    public /* synthetic */ qz6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ qz6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ qz6(TLRPC.TL_error tL_error, ubf ubfVar, ubf ubfVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = ubfVar;
        this.d = ubfVar2;
    }
}
