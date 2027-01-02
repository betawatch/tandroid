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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ar6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ar6(bvb bvbVar, xjf xjfVar, xjf xjfVar2) {
        this.a = (byte) 20;
        this.b = bvbVar;
        this.c = xjfVar;
        this.d = xjfVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ea A[Catch: Exception -> 0x0340, TryCatch #0 {Exception -> 0x0340, blocks: (B:102:0x022d, B:104:0x0250, B:106:0x0256, B:108:0x028c, B:110:0x0290, B:112:0x0294, B:114:0x029a, B:116:0x029e, B:117:0x02dd, B:119:0x02ea, B:120:0x02f5, B:122:0x0306, B:124:0x030a, B:126:0x030e, B:128:0x0312, B:130:0x0316, B:131:0x0318, B:133:0x031c, B:135:0x0320, B:138:0x032b, B:144:0x033c, B:150:0x02a3, B:152:0x02ab, B:157:0x02b7, B:158:0x02ba, B:160:0x02c6, B:162:0x02cc, B:163:0x02d5, B:164:0x025a, B:166:0x0264, B:168:0x026a, B:170:0x0272, B:175:0x027e, B:176:0x0281, B:172:0x0279, B:140:0x0332, B:154:0x02b2), top: B:101:0x022d, inners: #2, #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0306 A[Catch: Exception -> 0x0340, TryCatch #0 {Exception -> 0x0340, blocks: (B:102:0x022d, B:104:0x0250, B:106:0x0256, B:108:0x028c, B:110:0x0290, B:112:0x0294, B:114:0x029a, B:116:0x029e, B:117:0x02dd, B:119:0x02ea, B:120:0x02f5, B:122:0x0306, B:124:0x030a, B:126:0x030e, B:128:0x0312, B:130:0x0316, B:131:0x0318, B:133:0x031c, B:135:0x0320, B:138:0x032b, B:144:0x033c, B:150:0x02a3, B:152:0x02ab, B:157:0x02b7, B:158:0x02ba, B:160:0x02c6, B:162:0x02cc, B:163:0x02d5, B:164:0x025a, B:166:0x0264, B:168:0x026a, B:170:0x0272, B:175:0x027e, B:176:0x0281, B:172:0x0279, B:140:0x0332, B:154:0x02b2), top: B:101:0x022d, inners: #2, #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x030a A[Catch: Exception -> 0x0340, TryCatch #0 {Exception -> 0x0340, blocks: (B:102:0x022d, B:104:0x0250, B:106:0x0256, B:108:0x028c, B:110:0x0290, B:112:0x0294, B:114:0x029a, B:116:0x029e, B:117:0x02dd, B:119:0x02ea, B:120:0x02f5, B:122:0x0306, B:124:0x030a, B:126:0x030e, B:128:0x0312, B:130:0x0316, B:131:0x0318, B:133:0x031c, B:135:0x0320, B:138:0x032b, B:144:0x033c, B:150:0x02a3, B:152:0x02ab, B:157:0x02b7, B:158:0x02ba, B:160:0x02c6, B:162:0x02cc, B:163:0x02d5, B:164:0x025a, B:166:0x0264, B:168:0x026a, B:170:0x0272, B:175:0x027e, B:176:0x0281, B:172:0x0279, B:140:0x0332, B:154:0x02b2), top: B:101:0x022d, inners: #2, #3, #7 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [hg7, ih0] */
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
        a9c a9cVar;
        ViewGroup viewGroup;
        iu6 iu6Var;
        ku6 ku6Var;
        int i2;
        w8d b2;
        byte b = 2;
        r4 = null;
        ej0 ej0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                ut6 ut6Var = (ut6) this.c;
                bvb bvbVar = (bvb) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = ut6Var.F0;
                if (bvbVar == null) {
                    ut6Var.G0 = false;
                    arrayList.clear();
                    arrayList.addAll(((rpd) tLObject).stickers);
                    jq7.f(ut6Var.currentAccount).k(jq7.u5, new Object[0]);
                    return;
                }
                return;
            case 1:
                sk.c0(((rd7) this.c).currentAccount, (bvb) this.b, null, (d3e) this.d, Boolean.TRUE);
                return;
            case 2:
                sk.f(((rd7) this.c).currentAccount, (jlb) this.b, (qnd) this.d);
                return;
            case 3:
                ?? r1 = (hg7) this.c;
                ?? r2 = (ArrayList) this.b;
                j87 j87Var = (j87) this.d;
                int size = r2.size();
                while (r6 < size) {
                    Object obj = r2.get(r6);
                    r6++;
                    xub xubVar = (xub) obj;
                    if (xubVar.top_msg_id == 0) {
                        agc agcVar = xubVar.reply_to;
                        if (agcVar instanceof bgc) {
                            int i3 = agcVar.reply_to_top_id;
                            if (i3 != 0) {
                                agcVar.forum_topic = true;
                                xubVar.top_msg_id = i3;
                                xubVar.flags |= 2;
                            } else if (agcVar.reply_to_msg_id != 0) {
                                long n = pth.n(xubVar.peer_id);
                                agc agcVar2 = xubVar.reply_to;
                                boolean z2 = agcVar2.reply_to_ephemeral;
                                int i4 = agcVar2.reply_to_msg_id;
                                if (z2) {
                                    xub Y = r1.Y(i4, n);
                                    if (Y != null && (i = Y.top_msg_id) != 0) {
                                        xubVar.reply_to.forum_topic = true;
                                        xubVar.top_msg_id = i;
                                        xubVar.flags |= 2;
                                    }
                                } else {
                                    a9c e0 = r1.e0(n, i4);
                                    if (e0 != null) {
                                        int h2 = (int) n57.h2(r1.currentAccount, e0, r1.b0(n));
                                        xubVar.top_msg_id = h2;
                                        if (h2 != 0) {
                                            xubVar.reply_to.forum_topic = true;
                                            xubVar.flags |= 2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                r1.m1(r2, true);
                j87Var.run();
                return;
            case 4:
                sk.c0(((u6a) this.c).currentAccount, (bvb) this.b, null, (h9e) this.d, new Object[0]);
                return;
            case 5:
                fcf fcfVar = (fcf) this.c;
                String str = (String) this.b;
                n57 n57Var = (n57) this.d;
                fcfVar.N.remove(str);
                a9c a9cVar2 = n57Var.k;
                if (a9cVar2.translatedUntranslatedStart >= 0) {
                    a9cVar2.translatedUntranslatedStart = -1;
                    a9cVar2.translatedText = null;
                    jq7.f(fcfVar.currentAccount).k(jq7.O1, n57Var);
                    return;
                }
                return;
            case 6:
                fcf fcfVar2 = (fcf) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    n57 n57Var2 = (n57) arrayList3.get(i5);
                    a9c a9cVar3 = (a9c) arrayList2.get(i5);
                    if (n57Var2 != null && (a9cVar = n57Var2.k) != null && a9cVar3 != null) {
                        a9cVar.translatedText = a9cVar3.translatedText;
                        a9cVar.translatedPoll = a9cVar3.translatedPoll;
                        a9cVar.translatedToLanguage = a9cVar3.translatedToLanguage;
                        if (n57Var2.w6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    jq7.f(fcfVar2.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 7:
                a1 a1Var = (a1) this.c;
                sk.I((Context) this.b, a1Var.f2, new mm9(a1Var, b), (ave) this.d);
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
                a61[] a61VarArr = (a61[]) this.b;
                zy8 zy8Var = (zy8) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                a61VarArr[0].setText(md6.M0(2131746137, null).concat("..."));
                a61VarArr[0].b.f(false);
                try {
                    ConnectionsManager.getInstance(yhf.w0).checkProxy(zy8Var, new n(zArr, a61VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    a61VarArr[0].setText(md6.M0(2131743264, null));
                    fwe.X(a61VarArr[0], eve.j7, null);
                    return;
                }
            case 10:
                tt ttVar = (tt) this.c;
                bvb bvbVar2 = (bvb) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (bvbVar2 == null) {
                    ttVar.i0((fld) tLObject2);
                    return;
                }
                return;
            case 11:
                d40 d40Var = (d40) this.c;
                bf bfVar = (bf) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                bfVar.dismiss();
                if (tLObject3 instanceof kec) {
                    dyd dydVar = new dyd();
                    izb izbVar = new izb((byte) 0);
                    dydVar.id = izbVar;
                    dsb dsbVar = ((kec) tLObject3).document;
                    izbVar.id = dsbVar.id;
                    izbVar.access_hash = dsbVar.access_hash;
                    izbVar.file_reference = dsbVar.file_reference;
                    md7 md7Var = d40Var.o2;
                    if (md7Var != null) {
                        md7Var.c.add(0, md7Var.d(dsbVar));
                        md7Var.e();
                    }
                    d40Var.p2.clear();
                    d40Var.p2.addAll(d40Var.o2.c);
                    d40Var.s1.f();
                    ConnectionsManager.getInstance(d40Var.a).sendRequest(dydVar, null);
                    return;
                }
                return;
            case 12:
                d50 d50Var = (d50) this.c;
                a50 a50Var = (a50) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = a50Var.b;
                if (d50Var.G == 4) {
                    d50Var.B = bArr;
                    try {
                        d50Var.r();
                        if (d50Var.e) {
                            w54 w54Var = new w54(d50Var.a);
                            int i6 = aof.s0;
                            w54Var.b();
                            m64 a = w54Var.a();
                            d50Var.A = a;
                            a.y(d50Var.F);
                            m64 m64Var = d50Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            du6 du6Var = new du6();
                            gu6 gu6Var = new gu6();
                            List list = Collections.EMPTY_LIST;
                            sn4 sn4Var = xp5.b;
                            da9 da9Var = da9.e;
                            iu6 iu6Var2 = new iu6();
                            mu6 mu6Var = mu6.d;
                            if (gu6Var.b != null && gu6Var.a == null) {
                                z = false;
                            }
                            d7i.q(z);
                            if (fromFile != null) {
                                iu6Var = iu6Var2;
                                ku6Var = new ku6(fromFile, null, gu6Var.a != null ? new hu6(gu6Var) : null, null, list, null, da9Var, -9223372036854775807L);
                            } else {
                                iu6Var = iu6Var2;
                                ku6Var = null;
                            }
                            m64Var.q0(new pu6("", new fu6(du6Var), ku6Var, new ju6(iu6Var), xu6.M, mu6Var));
                            d50Var.A.a();
                        }
                        d50Var.u(5);
                        yg2 yg2Var = d50Var.f;
                        long k = d50Var.k();
                        byte[] bArr2 = d50Var.B;
                        yg2Var.T(k, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        d50Var.h(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 13:
                xy6 xy6Var = (xy6) this.c;
                wo4 wo4Var = (wo4) this.b;
                h93 h93Var = (h93) this.d;
                k50 k50Var = (k50) xy6Var.c;
                String str2 = ojf.a;
                p93 p93Var = ((g64) k50Var).a.s;
                cl U = p93Var.U();
                p93Var.V(U, 1009, new l93(U, wo4Var, h93Var, (byte) 27));
                return;
            case 14:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.b;
                m96 m96Var = (m96) this.d;
                byte b3 = 8;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new lz(m96Var, b3));
                    }
                    synchronized (h60.s) {
                        int i7 = h60.u - 1;
                        h60.u = i7;
                        if (i7 == 0) {
                            ScheduledExecutorService scheduledExecutorService = h60.t;
                            scheduledExecutorService.getClass();
                            scheduledExecutorService.shutdown();
                            h60.t = null;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new lz(m96Var, b3));
                    }
                    synchronized (h60.s) {
                        int i8 = h60.u - 1;
                        h60.u = i8;
                        if (i8 == 0) {
                            ScheduledExecutorService scheduledExecutorService2 = h60.t;
                            scheduledExecutorService2.getClass();
                            scheduledExecutorService2.shutdown();
                            h60.t = null;
                        }
                        throw th2;
                    }
                }
            case 15:
                we0 we0Var = (we0) this.c;
                bvb bvbVar3 = (bvb) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (bvbVar3 != null) {
                    we0Var.a.b(false);
                    d41.c0(bvbVar3);
                    return;
                } else if (!dja.b(xfb.a, tLObject4)) {
                    we0Var.finishFragment();
                    return;
                } else {
                    we0Var.a.b(false);
                    dja.u(null, 2131743230, d41.b0(we0Var), null);
                    return;
                }
            case 16:
                hj0 hj0Var = (hj0) this.c;
                String str3 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                hj0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    String string = jSONObject.getString("version");
                    int i9 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i10 = hj0Var.b;
                    String str4 = hj0Var.a;
                    if ((str4 == null || (yda.S(string, str4) && i9 > hj0Var.b)) && yda.S(string, hj0.c()) && i9 > hj0.d()) {
                        if (!TextUtils.isEmpty(hj0Var.d)) {
                            try {
                                new File(hj0Var.d).delete();
                            } catch (Exception e) {
                                xc4.g(e, true);
                            }
                        }
                        hj0Var.d = null;
                        hj0Var.a = string;
                        hj0Var.b = i9;
                        hj0Var.f = string2;
                        hj0Var.c = optString;
                        hj0Var.e = System.currentTimeMillis();
                        hj0Var.f();
                        if (hj0Var.b != i10) {
                            jq7.e().k(jq7.Z4, new Object[0]);
                        }
                        pm.r(hj0Var.i);
                        fj0 fj0Var = hj0Var.i;
                        boolean z4 = i21.a;
                        pm.i3(fj0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (hj0Var.b == i10 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.N1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str5 = hj0Var.a;
                        if (str5 != null && (i2 = hj0Var.b) != 0) {
                            ej0Var = new ej0(str5, i2, hj0Var.c);
                        }
                        if (context == null || ej0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new jhf(context, ej0Var).show();
                            return;
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                            return;
                        }
                    }
                    String str6 = hj0Var.a;
                    if (str6 == null || hj0Var.b == 0 || !yda.S(str6, string) || hj0Var.b != i9) {
                        if (!TextUtils.isEmpty(hj0Var.d)) {
                            try {
                                new File(hj0Var.d).delete();
                            } catch (Exception e3) {
                                xc4.g(e3, true);
                            }
                        }
                        hj0Var.d = null;
                        if (!yda.S(hj0.c(), string) || hj0.d() >= i9) {
                            hj0Var.a = null;
                            hj0Var.b = 0;
                            hj0Var.f = null;
                            hj0Var.c = null;
                        } else {
                            hj0Var.a = string;
                            hj0Var.b = i9;
                            hj0Var.f = string2;
                            hj0Var.c = optString;
                        }
                    } else {
                        hj0Var.f = string2;
                        hj0Var.c = optString;
                    }
                    hj0Var.e = System.currentTimeMillis();
                    hj0Var.f();
                    if (hj0Var.b != i10) {
                    }
                    pm.r(hj0Var.i);
                    fj0 fj0Var2 = hj0Var.i;
                    boolean z42 = i21.a;
                    pm.i3(fj0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    xc4.e("Failed to check for beta update at https://telegram.org/dl/android/apk-public-beta.json received: " + str3, e4);
                    return;
                }
                break;
            case 17:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                h97 h97Var = (h97) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    h97Var.run();
                    return;
                }
                return;
            case 18:
                l5 l5Var = (l5) this.c;
                vge vgeVar = (vge) this.b;
                d7d d7dVar = (d7d) this.d;
                pj6 pj6Var = (pj6) LaunchActivity.N();
                if (pj6Var == null) {
                    pj6Var = new pj6(l5Var.a);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(pj6Var);
                    }
                }
                pj6Var.W1(((s5c) vgeVar.purpose).phone_number, d7dVar.sent_code);
                return;
            case 19:
                el0 el0Var = (el0) this.c;
                dl0 dl0Var = (dl0) this.b;
                ArrayList<w8d> arrayList5 = (ArrayList) this.d;
                fid fidVar = new fid();
                fidVar.contacts = dl0Var.a;
                fidVar.users = arrayList5;
                el0Var.c = m7g.D(fidVar);
                return;
            case 20:
                bvb bvbVar4 = (bvb) this.b;
                xjf xjfVar = (xjf) this.c;
                xjf xjfVar2 = (xjf) this.d;
                if (bvbVar4 != null) {
                    xjfVar.a(bvbVar4);
                    return;
                } else {
                    xjfVar2.a(null);
                    return;
                }
            case 21:
                ((c2a) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 22:
                TLObject tLObject5 = (TLObject) this.d;
                rd7 rd7Var = (rd7) this.c;
                c2a c2aVar = (c2a) this.b;
                if (tLObject5 instanceof mhd) {
                    mhd mhdVar = (mhd) tLObject5;
                    rd7Var.o4(mhdVar.users, false);
                    rd7Var.h4(mhdVar.chats, false);
                    long e5 = yhf.h(yhf.w0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i11 = 0; i11 < mhdVar.participants.size(); i11++) {
                        ylc ylcVar = mhdVar.participants.get(i11).peer;
                        if (ylcVar != null && n57.G1(ylcVar) != e5 && (b2 = rd7Var.b2(Long.valueOf(ylcVar.user_id))) != null && !hif.z(b2) && !b2.bot) {
                            arrayList6.add(rd7Var.p1(ylcVar));
                        }
                    }
                    c2aVar.a(arrayList6);
                    return;
                }
                return;
            case 23:
                ((fe2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 24:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                xjf xjfVar3 = (xjf) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                    w8d w8dVar = (w8d) arrayList7.get(i12);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(w8dVar.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    eq0 eq0Var = new eq0();
                    eq0Var.a = w8dVar;
                    eq0Var.b = z5;
                    arrayList8.add(eq0Var);
                }
                xjfVar3.a(arrayList8);
                return;
            case 25:
                ws0 ws0Var = (ws0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                sq sqVar = (sq) this.d;
                if (ws0Var.y == animatorSet) {
                    ws0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) sqVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    ws0Var.d.setLayerType(2, null);
                    ws0Var.v0(ws0Var.x);
                    ws0Var.c.postOnAnimation(new ts0(ws0Var, animatorSet, r6));
                    return;
                }
                return;
            case 26:
                du0 du0Var = (du0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof vrd) {
                    i4h.u(context2, ((vrd) tLObject6).url);
                }
                pm.i3(new qt0(du0Var, (byte) 6), 1000L);
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                tu0 tu0Var = (tu0) this.b;
                zArr2[0] = false;
                if (dja.b(xfb.b, tLObject7)) {
                    tu0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 28:
                File file2 = (File) this.c;
                int[] iArr = (int[]) this.b;
                lb7 lb7Var = (lb7) this.d;
                AnimatedFileNative.d(file2.getAbsolutePath(), iArr, 0L);
                pm.h3(lb7Var);
                return;
            default:
                sw0 sw0Var = (sw0) this.c;
                dt2 dt2Var = (dt2) this.b;
                String[] strArr = (String[]) this.d;
                sw0Var.getClass();
                int length = strArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 < length) {
                        if (sw0Var.getContext().checkSelfPermission(strArr[i13]) != 0) {
                            z = false;
                        } else {
                            i13++;
                        }
                    }
                }
                dt2Var.accept(Boolean.valueOf(z));
                return;
        }
    }

    public /* synthetic */ ar6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ ar6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ ar6(TLObject tLObject, rd7 rd7Var, c2a c2aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = rd7Var;
        this.b = c2aVar;
    }
}
