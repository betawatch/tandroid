// default package

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n15 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n15(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        my0 my0Var;
        am3 am3Var;
        vy0 vy0Var;
        byte b = 3;
        byte b2 = 2;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                q15 q15Var = (q15) this.b;
                Context context = (Context) this.c;
                ewb ewbVar = (ewb) this.d;
                if (q15Var.w1.a == ik.a) {
                    new j7b(context, ewbVar).show();
                    break;
                }
                break;
            case 1:
                a35 a35Var = (a35) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                hk9 hk9Var = (hk9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    uz5 I = uz5.I(frameLayout, a35Var.H0, hk9Var);
                    i25 i25Var = new i25(Q, b4);
                    long j = hk9Var.s + hk9Var.w;
                    b59 b59Var = new b59(i25Var, (byte) 15);
                    yi9 yi9Var = new yi9(hk9Var, i25Var, (byte) 9);
                    if (hk9Var.r > 0 && j > 0) {
                        String M0 = jh6.M0(2131750242, null);
                        String E = jh6.E(hk9Var.r, ' ');
                        int i = jwb.F8;
                        int i2 = jwb.E8;
                        I.a(R.drawable.settings_stars, null, M0, E, i, i2, b59Var);
                        I.a(R.drawable.menu_gram_24, null, jh6.M0(2131750243, null), hk.j(j, ik.b).o(2).d(), i, i2, yi9Var);
                        h45 h45Var = a35Var.A2;
                        if (h45Var == null) {
                            a35Var.N();
                            h45Var = new h45(a35Var.X0, o2e.l(a35Var.H0), a35Var.H0, am.M(6.0f));
                            a35Var.A2 = h45Var;
                        }
                        if (!h45Var.d(hk9Var, hk9Var.getContent(), a35Var.N(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        b59Var.run();
                        break;
                    } else {
                        yi9Var.run();
                        break;
                    }
                }
                break;
            case 2:
                e35 e35Var = (e35) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                e35Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = jh6.M0(2131749308, null);
                alertDialog$Builder.a.U = am.V2(jh6.M0(2131749309, null));
                alertDialog$Builder.j(jh6.M0(2131749310, null), new c35(e35Var, b4));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                hq7 hq7Var = (hq7) this.c;
                ewb ewbVar2 = (ewb) this.d;
                if (am.g(jSONObject.optString("text"))) {
                    new m41(hq7Var.E, ewbVar2).i(jh6.M0(2131742559, null)).j();
                    break;
                }
                break;
            case 4:
                mc8 mc8Var = (mc8) this.b;
                long[] jArr = (long[]) this.c;
                vy0 vy0Var2 = (vy0) this.d;
                mc8Var.a(Long.valueOf(jArr[0]));
                vy0Var2.dismiss();
                break;
            case 5:
                vj8 vj8Var = (vj8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!vj8Var.l1) {
                    Runnable runnable = vj8Var.u1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    to2 to2Var = new to2(context2, vj8Var.q1);
                    to2Var.z0(vj8Var.k1.a, 2);
                    to2Var.n1 = new ny((cva) vj8Var, (Object) bitmap, (byte) 6);
                    to2Var.m1 = new o36(vj8Var, (byte) 1);
                    to2Var.show();
                    break;
                }
                break;
            case 6:
                bb6 bb6Var = (bb6) this.b;
                vy0 vy0Var3 = (vy0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (bb6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", bb6Var.b));
                        if (vy0Var3 == null || (my0Var = vy0Var3.c) == null) {
                            m41.j(eVar2).j();
                        } else {
                            new m41(my0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 7:
                bp6 bp6Var = (bp6) this.b;
                uz5 uz5Var = (uz5) this.c;
                qh7 qh7Var = (qh7) this.d;
                bp6Var.getClass();
                uz5Var.v();
                int i3 = qh7Var.a;
                if (bp6Var.c.getCurrentPosition() == bp6Var.w && (am3Var = bp6Var.N) != null) {
                    am3Var.R4(i3);
                    break;
                } else {
                    if (bp6Var.N == null) {
                        bp6Var.u0(null);
                    }
                    bp6Var.M = Integer.valueOf(i3);
                    bp6Var.v0(bp6Var.w ? 1 : 0, true);
                    bp6Var.c.C(bp6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                ya7 ya7Var = (ya7) this.b;
                db7 db7Var = (db7) this.c;
                db7 db7Var2 = (db7) this.d;
                eb7 eb7Var = ya7Var.d0;
                ga7 ga7Var = eb7Var.d;
                boolean z = ga7Var.l;
                boolean z2 = !z;
                ga7Var.l = z2;
                if (z) {
                    if (eb7Var.y) {
                        ga7Var.k = false;
                    }
                    eb7Var.y = false;
                } else if (!ga7Var.k) {
                    ga7Var.k = true;
                    eb7Var.y = true;
                }
                db7Var.a(z2, true);
                db7Var2.a(ga7Var.k, true);
                ya7Var.i();
                ya7Var.l(true);
                break;
            case 9:
                oc7 oc7Var = (oc7) this.b;
                ck.Q((Context) this.c, oc7Var.s1, new cp6(oc7Var, (byte) 13), (ewb) this.d, 0).U0();
                break;
            case 10:
                vy0[] vy0VarArr = (vy0[]) this.b;
                xkc xkcVar = (xkc) this.c;
                String str = (String) this.d;
                vy0 vy0Var4 = vy0VarArr[0];
                if (vy0Var4 != null) {
                    vy0Var4.dismiss();
                    vy0VarArr[0] = null;
                    xkcVar.a(str);
                    break;
                }
                break;
            case 11:
                l61 l61Var = (l61) this.b;
                vy0[] vy0VarArr2 = (vy0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!l61Var.R && (vy0Var = vy0VarArr2[0]) != null) {
                    vy0Var.dismiss();
                    vy0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                fjb fjbVar = (fjb) this.b;
                Context context3 = (Context) this.c;
                le8 le8Var = (le8) this.d;
                if (!fjbVar.b1) {
                    Runnable runnable3 = fjbVar.k1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    to2 to2Var2 = new to2(context3, fjbVar.g1);
                    fjbVar.t1 = to2Var2;
                    to2Var2.z0(fjbVar.a1.a, 2);
                    to2Var2.n1 = new ny((cva) fjbVar, (Object) le8Var, (byte) 7);
                    to2Var2.m1 = new kd0(fjbVar, le8Var, b);
                    to2Var2.show();
                    break;
                }
                break;
            case 13:
                ud8 ud8Var = (ud8) this.b;
                cib cibVar = (cib) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                zd8 zd8Var = ud8Var.x;
                zd8Var.r0(cibVar, storyItem);
                ud8 ud8Var2 = zd8Var.T0;
                if (ud8Var2 != null) {
                    ud8Var2.a();
                    break;
                }
                break;
            case 14:
                ud8 ud8Var3 = (ud8) this.b;
                c8 c8Var = (c8) this.c;
                ukb ukbVar = (ukb) this.d;
                c8Var.performHapticFeedback(3);
                m41 Y = m41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, am.Q2(jh6.M0(2131745589, null), -1, 0, new m38(ud8Var3, ukbVar, (byte) 19), null)).j();
                    break;
                }
                break;
            case 15:
                ((he8) this.b).z0((TLRPC.ChatFull) this.c, (ei5) this.d);
                break;
            case 16:
                bl8 bl8Var = (bl8) this.b;
                Context context4 = (Context) this.c;
                ewb ewbVar3 = (ewb) this.d;
                sx4 sx4Var = bl8Var.h;
                if (sx4Var == null) {
                    sx4 sx4Var2 = new sx4(context4, ewbVar3, jh6.M0(2131743181, null), bl8Var.f);
                    bl8Var.h = sx4Var2;
                    sx4Var2.n(new ok8(bl8Var, b2));
                    sx4Var = bl8Var.h;
                    sx4Var.l1 = bl8Var.n;
                }
                sx4Var.show();
                break;
            case 17:
                z19 z19Var = (z19) this.b;
                uz5 uz5Var2 = (uz5) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                uz5Var2.v();
                aoa aoaVar = z19Var.a;
                u19 u19Var = new u19(z19Var, savedStarGift, b4);
                HashMap hashMap = d29.a0;
                aoaVar.i(u19Var, null);
                break;
            case 18:
                x5c x5cVar = (x5c) this.b;
                xt9 xt9Var = (xt9) this.c;
                xm9 xm9Var = (xm9) this.d;
                x5cVar.a();
                xt9Var.C(xm9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                w0a w0aVar = (w0a) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(w0aVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.f0();
                break;
            case 20:
                ((saa) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                cba cbaVar = (cba) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                uz5 uz5Var3 = (uz5) this.d;
                zv0 zv0Var = new zv0(cbaVar, (byte) 12);
                qba qbaVar = cbaVar.b;
                new w04(zv0Var, qbaVar.getContext(), qbaVar.s, arrayList).show();
                uz5Var3.v();
                break;
            case 22:
                b5b b5bVar = (b5b) this.b;
                final vy0 vy0Var5 = (vy0) this.c;
                final l61 l61Var2 = (l61) this.d;
                vy0Var5.b0 = false;
                l61Var2.setLoading(true);
                b5bVar.a(new xkc() { // from class: p5b
                    @Override // xkc
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final l61 l61Var3 = l61Var2;
                        final vy0 vy0Var6 = vy0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    am.g3(new Runnable() { // from class: r5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            l61 l61Var4 = l61Var3;
                                            vy0 vy0Var7 = vy0Var6;
                                            switch (b7) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    vy0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    am.g3(new Runnable() { // from class: r5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            l61 l61Var4 = l61Var3;
                                            vy0 vy0Var7 = vy0Var6;
                                            switch (b72) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    vy0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                z4b z4bVar = (z4b) this.b;
                final vy0 vy0Var6 = (vy0) this.c;
                final l61 l61Var3 = (l61) this.d;
                vy0Var6.b0 = false;
                l61Var3.setLoading(true);
                z4bVar.a(new xkc() { // from class: p5b
                    @Override // xkc
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final l61 l61Var32 = l61Var3;
                        final vy0 vy0Var62 = vy0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    am.g3(new Runnable() { // from class: r5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            l61 l61Var4 = l61Var32;
                                            vy0 vy0Var7 = vy0Var62;
                                            switch (b72) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    vy0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    am.g3(new Runnable() { // from class: r5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            l61 l61Var4 = l61Var32;
                                            vy0 vy0Var7 = vy0Var62;
                                            switch (b72) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    vy0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                ubc ubcVar = (ubc) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                gh6 gh6Var = (gh6) this.d;
                xbc xbcVar = ubcVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = xbcVar.q1;
                wbc wbcVar = xbcVar.D1;
                if (!TextUtils.equals(str2, gh6Var.f)) {
                    View view2 = wbcVar.d;
                    if (view2 == xbcVar.u1 || view2 == xbcVar.o1) {
                        xbcVar.r1 = xbcVar.q1;
                    }
                    sbc sbcVar = ubcVar.e;
                    String str3 = gh6Var.f;
                    xbcVar.q1 = str3;
                    sbcVar.setText(xbc.A0(xbc.F0(str3, null, null, false)));
                    wbcVar.D(xbcVar.m1 != null ? xbcVar.n1 : xbcVar.t1);
                    xbc.K0(xbcVar.q1);
                    xbcVar.O0();
                    break;
                }
                break;
            case 25:
                it1 it1Var = (it1) this.b;
                hdc hdcVar = (hdc) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = it1Var.b;
                hdcVar.K(j2, true, false);
                TLRPC.Chat M02 = li7.s1(it1Var.a).M0(Long.valueOf(-j2));
                m41.b0(it1Var.c).K(R.raw.msg_translate, am.V2(M02 != null ? ve2.V(M02) ? jh6.M0(2131743524, null) : jh6.M0(2131743522, null) : jh6.M0(2131743523, null)), jh6.M0(2131743459, null), new nqb((Object) it1Var, (Object) hdcVar, (byte) 21)).j();
                o8Var2.d(true);
                break;
            case 26:
                ((hzc) this.b).z0((Context) this.c, (xta) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                uz5 uz5Var4 = (uz5) this.d;
                z63 z63Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(z63Var.f, str4)) {
                    z63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", z63Var.g()).apply();
                    } catch (Exception e2) {
                        lf4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    z63Var.b.W();
                }
                uz5Var4.v();
                break;
            default:
                x1d x1dVar = (x1d) this.b;
                ce[] ceVarArr = (ce[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                ceVarArr[0].dismiss();
                am.g(x1dVar.s);
                runnable5.run();
                break;
        }
    }
}
