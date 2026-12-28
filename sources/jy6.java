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
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jy6(TLObject tLObject, gj7 gj7Var, taa taaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = gj7Var;
        this.b = taaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0309 A[Catch: Exception -> 0x035f, TryCatch #0 {Exception -> 0x035f, blocks: (B:113:0x024c, B:115:0x026f, B:117:0x0275, B:119:0x02ab, B:121:0x02af, B:123:0x02b3, B:125:0x02b9, B:127:0x02bd, B:128:0x02fc, B:130:0x0309, B:131:0x0314, B:133:0x0325, B:135:0x0329, B:137:0x032d, B:139:0x0331, B:141:0x0335, B:142:0x0337, B:144:0x033b, B:146:0x033f, B:149:0x034a, B:155:0x035b, B:161:0x02c2, B:163:0x02ca, B:168:0x02d6, B:169:0x02d9, B:171:0x02e5, B:173:0x02eb, B:174:0x02f4, B:175:0x0279, B:177:0x0283, B:179:0x0289, B:181:0x0291, B:186:0x029d, B:187:0x02a0, B:183:0x0298, B:151:0x0351, B:165:0x02d1), top: B:112:0x024c, inners: #2, #3, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0325 A[Catch: Exception -> 0x035f, TryCatch #0 {Exception -> 0x035f, blocks: (B:113:0x024c, B:115:0x026f, B:117:0x0275, B:119:0x02ab, B:121:0x02af, B:123:0x02b3, B:125:0x02b9, B:127:0x02bd, B:128:0x02fc, B:130:0x0309, B:131:0x0314, B:133:0x0325, B:135:0x0329, B:137:0x032d, B:139:0x0331, B:141:0x0335, B:142:0x0337, B:144:0x033b, B:146:0x033f, B:149:0x034a, B:155:0x035b, B:161:0x02c2, B:163:0x02ca, B:168:0x02d6, B:169:0x02d9, B:171:0x02e5, B:173:0x02eb, B:174:0x02f4, B:175:0x0279, B:177:0x0283, B:179:0x0289, B:181:0x0291, B:186:0x029d, B:187:0x02a0, B:183:0x0298, B:151:0x0351, B:165:0x02d1), top: B:112:0x024c, inners: #2, #3, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0329 A[Catch: Exception -> 0x035f, TryCatch #0 {Exception -> 0x035f, blocks: (B:113:0x024c, B:115:0x026f, B:117:0x0275, B:119:0x02ab, B:121:0x02af, B:123:0x02b3, B:125:0x02b9, B:127:0x02bd, B:128:0x02fc, B:130:0x0309, B:131:0x0314, B:133:0x0325, B:135:0x0329, B:137:0x032d, B:139:0x0331, B:141:0x0335, B:142:0x0337, B:144:0x033b, B:146:0x033f, B:149:0x034a, B:155:0x035b, B:161:0x02c2, B:163:0x02ca, B:168:0x02d6, B:169:0x02d9, B:171:0x02e5, B:173:0x02eb, B:174:0x02f4, B:175:0x0279, B:177:0x0283, B:179:0x0289, B:181:0x0291, B:186:0x029d, B:187:0x02a0, B:183:0x0298, B:151:0x0351, B:165:0x02d1), top: B:112:0x024c, inners: #2, #3, #9 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [ph0, xl7] */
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
        gz6 gz6Var;
        iz6 iz6Var;
        int i2;
        qzc b2;
        byte b = 2;
        r4 = null;
        lj0 lj0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                sy6 sy6Var = (sy6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = sy6Var.F0;
                if (tL_error == null) {
                    sy6Var.G0 = false;
                    arrayList.clear();
                    arrayList.addAll(((eed) tLObject).stickers);
                    yv7.f(sy6Var.currentAccount).k(yv7.u5, new Object[0]);
                    return;
                }
                return;
            case 1:
                qk.c0(((gj7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (brd) this.d, Boolean.TRUE);
                return;
            case 2:
                qk.f(((gj7) this.c).currentAccount, (tub) this.b, (kcd) this.d);
                return;
            case 3:
                ?? r1 = (xl7) this.c;
                ?? r2 = (ArrayList) this.b;
                rd7 rd7Var = (rd7) this.d;
                int size = r2.size();
                while (r6 < size) {
                    Object obj = r2.get(r6);
                    r6++;
                    tzb tzbVar = (tzb) obj;
                    if (tzbVar.top_msg_id == 0) {
                        TLRPC.MessageReplyHeader messageReplyHeader = tzbVar.reply_to;
                        if (messageReplyHeader instanceof TLRPC.TL_messageReplyHeader) {
                            int i3 = messageReplyHeader.reply_to_top_id;
                            if (i3 != 0) {
                                messageReplyHeader.forum_topic = true;
                                tzbVar.top_msg_id = i3;
                                tzbVar.flags |= 2;
                            } else if (messageReplyHeader.reply_to_msg_id != 0) {
                                long n = fj3.n(tzbVar.peer_id);
                                TLRPC.MessageReplyHeader messageReplyHeader2 = tzbVar.reply_to;
                                boolean z2 = messageReplyHeader2.reply_to_ephemeral;
                                int i4 = messageReplyHeader2.reply_to_msg_id;
                                if (z2) {
                                    tzb X = r1.X(i4, n);
                                    if (X != null && (i = X.top_msg_id) != 0) {
                                        tzbVar.reply_to.forum_topic = true;
                                        tzbVar.top_msg_id = i;
                                        tzbVar.flags |= 2;
                                    }
                                } else {
                                    TLRPC.Message d0 = r1.d0(n, i4);
                                    if (d0 != null) {
                                        int h2 = (int) xa7.h2(r1.currentAccount, d0, r1.a0(n));
                                        tzbVar.top_msg_id = h2;
                                        if (h2 != 0) {
                                            tzbVar.reply_to.forum_topic = true;
                                            tzbVar.flags |= 2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                r1.l1(r2, true);
                rd7Var.run();
                return;
            case 4:
                qk.c0(((vfa) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (gxd) this.d, new Object[0]);
                return;
            case 5:
                i0f i0fVar = (i0f) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    xa7 xa7Var = (xa7) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (xa7Var != null && (message = xa7Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (xa7Var.v6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    yv7.f(i0fVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                a1 a1Var = (a1) this.c;
                qk.I((Context) this.b, a1Var.f2, new yu9(a1Var, b), (wie) this.d);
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
                r61[] r61VarArr = (r61[]) this.b;
                y59 y59Var = (y59) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                r61VarArr[0].setText(ki6.M0(2131746170, null).concat("..."));
                r61VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(b6f.w0).checkProxy(y59Var, new n(zArr, r61VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    r61VarArr[0].setText(ki6.M0(2131743362, null));
                    cke.X(r61VarArr[0], aje.j7, null);
                    return;
                }
            case 9:
                st stVar = (st) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    stVar.k0((bad) tLObject2);
                    return;
                }
                return;
            case 10:
                j40 j40Var = (j40) this.c;
                ze zeVar = (ze) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                zeVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    bmd bmdVar = new bmd();
                    i3c i3cVar = new i3c((byte) 0);
                    bmdVar.id = i3cVar;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    i3cVar.id = document.id;
                    i3cVar.access_hash = document.access_hash;
                    i3cVar.file_reference = document.file_reference;
                    bj7 bj7Var = j40Var.o2;
                    if (bj7Var != null) {
                        bj7Var.c.add(0, bj7Var.d(document));
                        bj7Var.e();
                    }
                    j40Var.p2.clear();
                    j40Var.p2.addAll(j40Var.o2.c);
                    j40Var.s1.f();
                    ConnectionsManager.getInstance(j40Var.a).sendRequest(bmdVar, null);
                    return;
                }
                return;
            case 11:
                j50 j50Var = (j50) this.c;
                g50 g50Var = (g50) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = g50Var.b;
                if (j50Var.G == 4) {
                    j50Var.B = bArr;
                    try {
                        j50Var.r();
                        if (j50Var.e) {
                            o94 o94Var = new o94(j50Var.a);
                            int i6 = ccf.s0;
                            o94Var.b();
                            ea4 a = o94Var.a();
                            j50Var.A = a;
                            a.y(j50Var.F);
                            ea4 ea4Var = j50Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            bz6 bz6Var = new bz6();
                            ez6 ez6Var = new ez6();
                            List list = Collections.EMPTY_LIST;
                            xr4 xr4Var = dv5.b;
                            oh9 oh9Var = oh9.e;
                            gz6 gz6Var2 = new gz6();
                            jz6 jz6Var = jz6.d;
                            if (ez6Var.b != null && ez6Var.a == null) {
                                z = false;
                            }
                            evh.q(z);
                            if (fromFile != null) {
                                gz6Var = gz6Var2;
                                iz6Var = new iz6(fromFile, null, ez6Var.a != null ? new fz6(ez6Var) : null, null, list, null, oh9Var, -9223372036854775807L);
                            } else {
                                gz6Var = gz6Var2;
                                iz6Var = null;
                            }
                            ea4Var.q0(new nz6("", new dz6(bz6Var), iz6Var, new hz6(gz6Var), vz6.M, jz6Var));
                            j50Var.A.a();
                        }
                        j50Var.u(5);
                        fj2 fj2Var = j50Var.f;
                        long k = j50Var.k();
                        byte[] bArr2 = j50Var.B;
                        fj2Var.Z(k, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        j50Var.h(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                v37 v37Var = (v37) this.c;
                dt4 dt4Var = (dt4) this.b;
                ac3 ac3Var = (ac3) this.d;
                q50 q50Var = (q50) v37Var.c;
                String str = t7f.a;
                ic3 ic3Var = ((y94) q50Var).a.s;
                al U = ic3Var.U();
                ic3Var.V(U, 1009, new ec3(U, dt4Var, ac3Var, (byte) 27));
                return;
            case 13:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.b;
                ze6 ze6Var = (ze6) this.d;
                byte b3 = 8;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new qz(ze6Var, b3));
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
                        handler.post(new qz(ze6Var, b3));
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
            case 14:
                cf0 cf0Var = (cf0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    cf0Var.a.b(false);
                    u41.e0(tL_error3);
                    return;
                } else if (!emb.d(hqb.a, tLObject4)) {
                    cf0Var.finishFragment();
                    return;
                } else {
                    cf0Var.a.b(false);
                    emb.w(null, 2131743328, u41.b0(cf0Var), null);
                    return;
                }
            case 15:
                oj0 oj0Var = (oj0) this.c;
                String str2 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                oj0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("version");
                    int i9 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i10 = oj0Var.b;
                    String str3 = oj0Var.a;
                    if ((str3 == null || (fna.S(string, str3) && i9 > oj0Var.b)) && fna.S(string, oj0.c()) && i9 > oj0.d()) {
                        if (!TextUtils.isEmpty(oj0Var.d)) {
                            try {
                                new File(oj0Var.d).delete();
                            } catch (Exception e) {
                                tg4.g(e, true);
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
                            yv7.e().k(yv7.Z4, new Object[0]);
                        }
                        nm.r(oj0Var.i);
                        mj0 mj0Var = oj0Var.i;
                        boolean z4 = y21.a;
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
                        String str4 = oj0Var.a;
                        if (str4 != null && (i2 = oj0Var.b) != 0) {
                            lj0Var = new lj0(str4, i2, oj0Var.c);
                        }
                        if (context == null || lj0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new o5f(context, lj0Var).show();
                            return;
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = oj0Var.a;
                    if (str5 == null || oj0Var.b == 0 || !fna.S(str5, string) || oj0Var.b != i9) {
                        if (!TextUtils.isEmpty(oj0Var.d)) {
                            try {
                                new File(oj0Var.d).delete();
                            } catch (Exception e3) {
                                tg4.g(e3, true);
                            }
                        }
                        oj0Var.d = null;
                        if (!fna.S(oj0.c(), string) || oj0.d() >= i9) {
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
                    boolean z42 = y21.a;
                    nm.i3(mj0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    tg4.e("Failed to check for beta update at null received: " + str2, e4);
                    return;
                }
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                jf7 jf7Var = (jf7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    jf7Var.run();
                    return;
                }
                return;
            case 17:
                j5 j5Var = (j5) this.c;
                p4e p4eVar = (p4e) this.b;
                yxc yxcVar = (yxc) this.d;
                po6 po6Var = (po6) LaunchActivity.N();
                if (po6Var == null) {
                    po6Var = new po6(j5Var.a);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(po6Var);
                    }
                }
                po6Var.W1(((n8c) p4eVar.purpose).phone_number, yxcVar.sent_code);
                return;
            case 18:
                ml0 ml0Var = (ml0) this.c;
                ll0 ll0Var = (ll0) this.b;
                ArrayList<qzc> arrayList5 = (ArrayList) this.d;
                f7d f7dVar = new f7d();
                f7dVar.contacts = ll0Var.a;
                f7dVar.users = arrayList5;
                ml0Var.c = ewf.o(f7dVar);
                return;
            case 19:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                d8f d8fVar = (d8f) this.c;
                d8f d8fVar2 = (d8f) this.d;
                if (tL_error4 != null) {
                    d8fVar.a(tL_error4);
                    return;
                } else {
                    d8fVar2.a(null);
                    return;
                }
            case 20:
                ((taa) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 21:
                TLObject tLObject5 = (TLObject) this.d;
                gj7 gj7Var = (gj7) this.c;
                taa taaVar = (taa) this.b;
                if (tLObject5 instanceof m6d) {
                    m6d m6dVar = (m6d) tLObject5;
                    gj7Var.q4(m6dVar.users, false);
                    gj7Var.j4(m6dVar.chats, false);
                    long e5 = b6f.h(b6f.w0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i11 = 0; i11 < m6dVar.participants.size(); i11++) {
                        cic cicVar = m6dVar.participants.get(i11).peer;
                        if (cicVar != null && xa7.G1(cicVar) != e5 && (b2 = gj7Var.b2(Long.valueOf(cicVar.user_id))) != null && !n6f.z(b2) && !b2.bot) {
                            arrayList6.add(gj7Var.p1(cicVar));
                        }
                    }
                    taaVar.a(arrayList6);
                    return;
                }
                return;
            case 22:
                ((mg2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 23:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                d8f d8fVar3 = (d8f) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                    qzc qzcVar = (qzc) arrayList7.get(i12);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(qzcVar.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    pq0 pq0Var = new pq0();
                    pq0Var.a = qzcVar;
                    pq0Var.b = z5;
                    arrayList8.add(pq0Var);
                }
                d8fVar3.a(arrayList8);
                return;
            case 24:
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
            case 25:
                ru0 ru0Var = (ru0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof dgd) {
                    e21.u(context2, ((dgd) tLObject6).url);
                }
                nm.i3(new eu0(ru0Var, (byte) 6), 1000L);
                return;
            case 26:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                hv0 hv0Var = (hv0) this.b;
                zArr2[0] = false;
                if (emb.d(hqb.b, tLObject7)) {
                    hv0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 27:
                File file2 = (File) this.c;
                int[] iArr = (int[]) this.b;
                xg7 xg7Var = (xg7) this.d;
                AnimatedFileNative.d(file2.getAbsolutePath(), iArr, 0L);
                nm.h3(xg7Var);
                return;
            case 28:
                hx0 hx0Var = (hx0) this.c;
                ov2 ov2Var = (ov2) this.b;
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
                ov2Var.accept(Boolean.valueOf(z));
                return;
            default:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.c;
                String str6 = (String) this.b;
                String str7 = (String) this.d;
                try {
                    hx0 hx0Var2 = botWebViewContainer$BotWebViewProxy.a;
                    if (hx0Var2 != null) {
                        boolean z6 = hx0.U0;
                        hx0Var2.C(botWebViewContainer$BotWebViewProxy, hx0Var2.d(), str6, str7);
                        return;
                    }
                    return;
                } catch (Exception e6) {
                    tg4.g(e6, true);
                    return;
                }
        }
    }

    public /* synthetic */ jy6(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ jy6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ jy6(TLRPC.TL_error tL_error, d8f d8fVar, d8f d8fVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = d8fVar;
        this.d = d8fVar2;
    }
}
