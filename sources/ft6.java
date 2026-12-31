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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ft6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ft6(jxb jxbVar, yjf yjfVar, yjf yjfVar2) {
        this.a = (byte) 20;
        this.b = jxbVar;
        this.c = yjfVar;
        this.d = yjfVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ea A[Catch: Exception -> 0x0340, TryCatch #0 {Exception -> 0x0340, blocks: (B:102:0x022d, B:104:0x0250, B:106:0x0256, B:108:0x028c, B:110:0x0290, B:112:0x0294, B:114:0x029a, B:116:0x029e, B:117:0x02dd, B:119:0x02ea, B:120:0x02f5, B:122:0x0306, B:124:0x030a, B:126:0x030e, B:128:0x0312, B:130:0x0316, B:131:0x0318, B:133:0x031c, B:135:0x0320, B:138:0x032b, B:144:0x033c, B:150:0x02a3, B:152:0x02ab, B:157:0x02b7, B:158:0x02ba, B:160:0x02c6, B:162:0x02cc, B:163:0x02d5, B:164:0x025a, B:166:0x0264, B:168:0x026a, B:170:0x0272, B:175:0x027e, B:176:0x0281, B:172:0x0279, B:140:0x0332, B:154:0x02b2), top: B:101:0x022d, inners: #2, #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0306 A[Catch: Exception -> 0x0340, TryCatch #0 {Exception -> 0x0340, blocks: (B:102:0x022d, B:104:0x0250, B:106:0x0256, B:108:0x028c, B:110:0x0290, B:112:0x0294, B:114:0x029a, B:116:0x029e, B:117:0x02dd, B:119:0x02ea, B:120:0x02f5, B:122:0x0306, B:124:0x030a, B:126:0x030e, B:128:0x0312, B:130:0x0316, B:131:0x0318, B:133:0x031c, B:135:0x0320, B:138:0x032b, B:144:0x033c, B:150:0x02a3, B:152:0x02ab, B:157:0x02b7, B:158:0x02ba, B:160:0x02c6, B:162:0x02cc, B:163:0x02d5, B:164:0x025a, B:166:0x0264, B:168:0x026a, B:170:0x0272, B:175:0x027e, B:176:0x0281, B:172:0x0279, B:140:0x0332, B:154:0x02b2), top: B:101:0x022d, inners: #2, #3, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x030a A[Catch: Exception -> 0x0340, TryCatch #0 {Exception -> 0x0340, blocks: (B:102:0x022d, B:104:0x0250, B:106:0x0256, B:108:0x028c, B:110:0x0290, B:112:0x0294, B:114:0x029a, B:116:0x029e, B:117:0x02dd, B:119:0x02ea, B:120:0x02f5, B:122:0x0306, B:124:0x030a, B:126:0x030e, B:128:0x0312, B:130:0x0316, B:131:0x0318, B:133:0x031c, B:135:0x0320, B:138:0x032b, B:144:0x033c, B:150:0x02a3, B:152:0x02ab, B:157:0x02b7, B:158:0x02ba, B:160:0x02c6, B:162:0x02cc, B:163:0x02d5, B:164:0x025a, B:166:0x0264, B:168:0x026a, B:170:0x0272, B:175:0x027e, B:176:0x0281, B:172:0x0279, B:140:0x0332, B:154:0x02b2), top: B:101:0x022d, inners: #2, #3, #7 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [jh0, wi7] */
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
        fac facVar;
        ViewGroup viewGroup;
        qw6 qw6Var;
        sw6 sw6Var;
        int i2;
        s8d b2;
        byte b = 2;
        r4 = null;
        fj0 fj0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                cw6 cw6Var = (cw6) this.c;
                jxb jxbVar = (jxb) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = cw6Var.F0;
                if (jxbVar == null) {
                    cw6Var.G0 = false;
                    arrayList.clear();
                    arrayList.addAll(((lpd) tLObject).stickers);
                    ws7.f(cw6Var.currentAccount).k(ws7.u5, new Object[0]);
                    return;
                }
                return;
            case 1:
                sk.c0(((gg7) this.c).currentAccount, (jxb) this.b, null, (y2e) this.d, Boolean.TRUE);
                return;
            case 2:
                sk.f(((gg7) this.c).currentAccount, (iqb) this.b, (lnd) this.d);
                return;
            case 3:
                ?? r1 = (wi7) this.c;
                ?? r2 = (ArrayList) this.b;
                va7 va7Var = (va7) this.d;
                int size = r2.size();
                while (r6 < size) {
                    Object obj = r2.get(r6);
                    r6++;
                    fxb fxbVar = (fxb) obj;
                    if (fxbVar.top_msg_id == 0) {
                        ihc ihcVar = fxbVar.reply_to;
                        if (ihcVar instanceof jhc) {
                            int i3 = ihcVar.reply_to_top_id;
                            if (i3 != 0) {
                                ihcVar.forum_topic = true;
                                fxbVar.top_msg_id = i3;
                                fxbVar.flags |= 2;
                            } else if (ihcVar.reply_to_msg_id != 0) {
                                long n = nth.n(fxbVar.peer_id);
                                ihc ihcVar2 = fxbVar.reply_to;
                                boolean z2 = ihcVar2.reply_to_ephemeral;
                                int i4 = ihcVar2.reply_to_msg_id;
                                if (z2) {
                                    fxb Y = r1.Y(i4, n);
                                    if (Y != null && (i = Y.top_msg_id) != 0) {
                                        fxbVar.reply_to.forum_topic = true;
                                        fxbVar.top_msg_id = i;
                                        fxbVar.flags |= 2;
                                    }
                                } else {
                                    fac e0 = r1.e0(n, i4);
                                    if (e0 != null) {
                                        int h2 = (int) z77.h2(r1.currentAccount, e0, r1.b0(n));
                                        fxbVar.top_msg_id = h2;
                                        if (h2 != 0) {
                                            fxbVar.reply_to.forum_topic = true;
                                            fxbVar.flags |= 2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                r1.m1(r2, true);
                va7Var.run();
                return;
            case 4:
                sk.c0(((hba) this.c).currentAccount, (jxb) this.b, null, (c9e) this.d, new Object[0]);
                return;
            case 5:
                ecf ecfVar = (ecf) this.c;
                String str = (String) this.b;
                z77 z77Var = (z77) this.d;
                ecfVar.N.remove(str);
                fac facVar2 = z77Var.k;
                if (facVar2.translatedUntranslatedStart >= 0) {
                    facVar2.translatedUntranslatedStart = -1;
                    facVar2.translatedText = null;
                    ws7.f(ecfVar.currentAccount).k(ws7.O1, z77Var);
                    return;
                }
                return;
            case 6:
                ecf ecfVar2 = (ecf) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    z77 z77Var2 = (z77) arrayList3.get(i5);
                    fac facVar3 = (fac) arrayList2.get(i5);
                    if (z77Var2 != null && (facVar = z77Var2.k) != null && facVar3 != null) {
                        facVar.translatedText = facVar3.translatedText;
                        facVar.translatedPoll = facVar3.translatedPoll;
                        facVar.translatedToLanguage = facVar3.translatedToLanguage;
                        if (z77Var2.w6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    ws7.f(ecfVar2.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 7:
                a1 a1Var = (a1) this.c;
                sk.I((Context) this.b, a1Var.f2, new tq9(a1Var, b), (wue) this.d);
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
                g61[] g61VarArr = (g61[]) this.b;
                i29 i29Var = (i29) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                g61VarArr[0].setText(rf6.M0(2131746137, null).concat("..."));
                g61VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(zhf.w0).checkProxy(i29Var, new n(zArr, g61VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    g61VarArr[0].setText(rf6.M0(2131743326, null));
                    bwe.X(g61VarArr[0], ave.j7, null);
                    return;
                }
            case 10:
                tt ttVar = (tt) this.c;
                jxb jxbVar2 = (jxb) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (jxbVar2 == null) {
                    ttVar.j0((bld) tLObject2);
                    return;
                }
                return;
            case 11:
                e40 e40Var = (e40) this.c;
                bf bfVar = (bf) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                bfVar.dismiss();
                if (tLObject3 instanceof rfc) {
                    yxd yxdVar = new yxd();
                    d1c d1cVar = new d1c((byte) 0);
                    yxdVar.id = d1cVar;
                    TLRPC.Document document = ((rfc) tLObject3).document;
                    d1cVar.id = document.id;
                    d1cVar.access_hash = document.access_hash;
                    d1cVar.file_reference = document.file_reference;
                    bg7 bg7Var = e40Var.o2;
                    if (bg7Var != null) {
                        bg7Var.c.add(0, bg7Var.d(document));
                        bg7Var.e();
                    }
                    e40Var.p2.clear();
                    e40Var.p2.addAll(e40Var.o2.c);
                    e40Var.s1.f();
                    ConnectionsManager.getInstance(e40Var.a).sendRequest(yxdVar, null);
                    return;
                }
                return;
            case 12:
                e50 e50Var = (e50) this.c;
                b50 b50Var = (b50) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = b50Var.b;
                if (e50Var.G == 4) {
                    e50Var.B = bArr;
                    try {
                        e50Var.r();
                        if (e50Var.e) {
                            o74 o74Var = new o74(e50Var.a);
                            int i6 = bof.s0;
                            o74Var.b();
                            e84 a = o74Var.a();
                            e50Var.A = a;
                            a.y(e50Var.F);
                            e84 e84Var = e50Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            lw6 lw6Var = new lw6();
                            ow6 ow6Var = new ow6();
                            List list = Collections.EMPTY_LIST;
                            mp4 mp4Var = vr5.b;
                            wd9 wd9Var = wd9.e;
                            qw6 qw6Var2 = new qw6();
                            tw6 tw6Var = tw6.d;
                            if (ow6Var.b != null && ow6Var.a == null) {
                                z = false;
                            }
                            a7i.q(z);
                            if (fromFile != null) {
                                qw6Var = qw6Var2;
                                sw6Var = new sw6(fromFile, null, ow6Var.a != null ? new pw6(ow6Var) : null, null, list, null, wd9Var, -9223372036854775807L);
                            } else {
                                qw6Var = qw6Var2;
                                sw6Var = null;
                            }
                            e84Var.q0(new ww6("", new nw6(lw6Var), sw6Var, new rw6(qw6Var), ex6.M, tw6Var));
                            e50Var.A.a();
                        }
                        e50Var.u(5);
                        uh2 uh2Var = e50Var.f;
                        long k = e50Var.k();
                        byte[] bArr2 = e50Var.B;
                        uh2Var.k0(k, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        e50Var.h(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 13:
                e17 e17Var = (e17) this.c;
                qq4 qq4Var = (qq4) this.b;
                ma3 ma3Var = (ma3) this.d;
                l50 l50Var = (l50) e17Var.c;
                String str2 = pjf.a;
                ua3 ua3Var = ((y74) l50Var).a.s;
                cl U = ua3Var.U();
                ua3Var.V(U, 1009, new qa3(U, qq4Var, ma3Var, (byte) 27));
                return;
            case 14:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.b;
                pb6 pb6Var = (pb6) this.d;
                byte b3 = 8;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new mz(pb6Var, b3));
                    }
                    synchronized (i60.s) {
                        int i7 = i60.u - 1;
                        i60.u = i7;
                        if (i7 == 0) {
                            ScheduledExecutorService scheduledExecutorService = i60.t;
                            scheduledExecutorService.getClass();
                            scheduledExecutorService.shutdown();
                            i60.t = null;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new mz(pb6Var, b3));
                    }
                    synchronized (i60.s) {
                        int i8 = i60.u - 1;
                        i60.u = i8;
                        if (i8 == 0) {
                            ScheduledExecutorService scheduledExecutorService2 = i60.t;
                            scheduledExecutorService2.getClass();
                            scheduledExecutorService2.shutdown();
                            i60.t = null;
                        }
                        throw th2;
                    }
                }
            case 15:
                xe0 xe0Var = (xe0) this.c;
                jxb jxbVar3 = (jxb) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (jxbVar3 != null) {
                    xe0Var.a.b(false);
                    j41.c0(jxbVar3);
                    return;
                } else if (!loa.d(flb.a, tLObject4)) {
                    xe0Var.finishFragment();
                    return;
                } else {
                    xe0Var.a.b(false);
                    loa.v(null, 2131743292, j41.b0(xe0Var), null);
                    return;
                }
            case 16:
                ij0 ij0Var = (ij0) this.c;
                String str3 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                ij0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    String string = jSONObject.getString("version");
                    int i9 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i10 = ij0Var.b;
                    String str4 = ij0Var.a;
                    if ((str4 == null || (oia.S(string, str4) && i9 > ij0Var.b)) && oia.S(string, ij0.c()) && i9 > ij0.d()) {
                        if (!TextUtils.isEmpty(ij0Var.d)) {
                            try {
                                new File(ij0Var.d).delete();
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                        }
                        ij0Var.d = null;
                        ij0Var.a = string;
                        ij0Var.b = i9;
                        ij0Var.f = string2;
                        ij0Var.c = optString;
                        ij0Var.e = System.currentTimeMillis();
                        ij0Var.f();
                        if (ij0Var.b != i10) {
                            ws7.e().k(ws7.Z4, new Object[0]);
                        }
                        pm.r(ij0Var.i);
                        gj0 gj0Var = ij0Var.i;
                        boolean z4 = n21.a;
                        pm.i3(gj0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (ij0Var.b == i10 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.N1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str5 = ij0Var.a;
                        if (str5 != null && (i2 = ij0Var.b) != 0) {
                            fj0Var = new fj0(str5, i2, ij0Var.c);
                        }
                        if (context == null || fj0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new khf(context, fj0Var).show();
                            return;
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                            return;
                        }
                    }
                    String str6 = ij0Var.a;
                    if (str6 == null || ij0Var.b == 0 || !oia.S(str6, string) || ij0Var.b != i9) {
                        if (!TextUtils.isEmpty(ij0Var.d)) {
                            try {
                                new File(ij0Var.d).delete();
                            } catch (Exception e3) {
                                qe4.g(e3, true);
                            }
                        }
                        ij0Var.d = null;
                        if (!oia.S(ij0.c(), string) || ij0.d() >= i9) {
                            ij0Var.a = null;
                            ij0Var.b = 0;
                            ij0Var.f = null;
                            ij0Var.c = null;
                        } else {
                            ij0Var.a = string;
                            ij0Var.b = i9;
                            ij0Var.f = string2;
                            ij0Var.c = optString;
                        }
                    } else {
                        ij0Var.f = string2;
                        ij0Var.c = optString;
                    }
                    ij0Var.e = System.currentTimeMillis();
                    ij0Var.f();
                    if (ij0Var.b != i10) {
                    }
                    pm.r(ij0Var.i);
                    gj0 gj0Var2 = ij0Var.i;
                    boolean z42 = n21.a;
                    pm.i3(gj0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    qe4.e("Failed to check for beta update at null received: " + str3, e4);
                    return;
                }
                break;
            case 17:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                vb7 vb7Var = (vb7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    vb7Var.run();
                    return;
                }
                return;
            case 18:
                l5 l5Var = (l5) this.c;
                nge ngeVar = (nge) this.b;
                z6d z6dVar = (z6d) this.d;
                tl6 tl6Var = (tl6) LaunchActivity.N();
                if (tl6Var == null) {
                    tl6Var = new tl6(l5Var.a);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(tl6Var);
                    }
                }
                tl6Var.W1(((i7c) ngeVar.purpose).phone_number, z6dVar.sent_code);
                return;
            case 19:
                gl0 gl0Var = (gl0) this.c;
                fl0 fl0Var = (fl0) this.b;
                ArrayList<s8d> arrayList5 = (ArrayList) this.d;
                bid bidVar = new bid();
                bidVar.contacts = fl0Var.a;
                bidVar.users = arrayList5;
                gl0Var.c = r7g.t(bidVar);
                return;
            case 20:
                jxb jxbVar4 = (jxb) this.b;
                yjf yjfVar = (yjf) this.c;
                yjf yjfVar2 = (yjf) this.d;
                if (jxbVar4 != null) {
                    yjfVar.a(jxbVar4);
                    return;
                } else {
                    yjfVar2.a(null);
                    return;
                }
            case 21:
                ((n6a) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 22:
                TLObject tLObject5 = (TLObject) this.d;
                gg7 gg7Var = (gg7) this.c;
                n6a n6aVar = (n6a) this.b;
                if (tLObject5 instanceof ihd) {
                    ihd ihdVar = (ihd) tLObject5;
                    gg7Var.o4(ihdVar.users, false);
                    gg7Var.h4(ihdVar.chats, false);
                    long e5 = zhf.h(zhf.w0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i11 = 0; i11 < ihdVar.participants.size(); i11++) {
                        bnc bncVar = ihdVar.participants.get(i11).peer;
                        if (bncVar != null && z77.G1(bncVar) != e5 && (b2 = gg7Var.b2(Long.valueOf(bncVar.user_id))) != null && !iif.z(b2) && !b2.bot) {
                            arrayList6.add(gg7Var.p1(bncVar));
                        }
                    }
                    n6aVar.a(arrayList6);
                    return;
                }
                return;
            case 23:
                ((af2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 24:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                yjf yjfVar3 = (yjf) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                    s8d s8dVar = (s8d) arrayList7.get(i12);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(s8dVar.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    hq0 hq0Var = new hq0();
                    hq0Var.a = s8dVar;
                    hq0Var.b = z5;
                    arrayList8.add(hq0Var);
                }
                yjfVar3.a(arrayList8);
                return;
            case 25:
                zs0 zs0Var = (zs0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                sq sqVar = (sq) this.d;
                if (zs0Var.y == animatorSet) {
                    zs0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) sqVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    zs0Var.d.setLayerType(2, null);
                    zs0Var.u0(zs0Var.x);
                    zs0Var.c.postOnAnimation(new ws0(zs0Var, animatorSet, r6));
                    return;
                }
                return;
            case 26:
                gu0 gu0Var = (gu0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof qrd) {
                    j4h.u(context2, ((qrd) tLObject6).url);
                }
                pm.i3(new tt0(gu0Var, (byte) 6), 1000L);
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                wu0 wu0Var = (wu0) this.b;
                zArr2[0] = false;
                if (loa.d(flb.b, tLObject7)) {
                    wu0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 28:
                File file2 = (File) this.c;
                int[] iArr = (int[]) this.b;
                yd7 yd7Var = (yd7) this.d;
                AnimatedFileNative.d(file2.getAbsolutePath(), iArr, 0L);
                pm.h3(yd7Var);
                return;
            default:
                ww0 ww0Var = (ww0) this.c;
                au2 au2Var = (au2) this.b;
                String[] strArr = (String[]) this.d;
                ww0Var.getClass();
                int length = strArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 < length) {
                        if (ww0Var.getContext().checkSelfPermission(strArr[i13]) != 0) {
                            z = false;
                        } else {
                            i13++;
                        }
                    }
                }
                au2Var.accept(Boolean.valueOf(z));
                return;
        }
    }

    public /* synthetic */ ft6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ ft6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ ft6(TLObject tLObject, gg7 gg7Var, n6a n6aVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = gg7Var;
        this.b = n6aVar;
    }
}
