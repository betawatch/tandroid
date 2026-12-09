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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        bm3 bm3Var;
        vy0 vy0Var;
        byte b = 3;
        final byte b2 = 1;
        final byte b3 = 0;
        switch (this.a) {
            case 0:
                q15 q15Var = (q15) this.b;
                Context context = (Context) this.c;
                iwb iwbVar = (iwb) this.d;
                if (q15Var.w1.a == jk.a) {
                    new o7b(context, iwbVar).show();
                    break;
                }
                break;
            case 1:
                a35 a35Var = (a35) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                pk9 pk9Var = (pk9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    wz5 I = wz5.I(frameLayout, a35Var.H0, pk9Var);
                    i25 i25Var = new i25(Q, b3);
                    long j = pk9Var.s + pk9Var.w;
                    o39 o39Var = new o39(i25Var, (byte) 17);
                    hj9 hj9Var = new hj9(pk9Var, i25Var, (byte) 9);
                    if (pk9Var.r > 0 && j > 0) {
                        String M0 = kh6.M0(2131750241, null);
                        String E = kh6.E(pk9Var.r, ' ');
                        int i = nwb.F8;
                        int i2 = nwb.E8;
                        I.a(R.drawable.settings_stars, null, M0, E, i, i2, o39Var);
                        I.a(R.drawable.menu_gram_24, null, kh6.M0(2131750242, null), ik.j(j, jk.b).o(2).d(), i, i2, hj9Var);
                        h45 h45Var = a35Var.z2;
                        if (h45Var == null) {
                            a35Var.N();
                            h45Var = new h45(a35Var.X0, v2e.l(a35Var.H0), a35Var.H0, bm.M(6.0f));
                            a35Var.z2 = h45Var;
                        }
                        if (!h45Var.d(pk9Var, pk9Var.getContent(), a35Var.N(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        o39Var.run();
                        break;
                    } else {
                        hj9Var.run();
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
                alertDialog$Builder.a.S = kh6.M0(2131749316, null);
                alertDialog$Builder.a.U = bm.V2(kh6.M0(2131749317, null));
                alertDialog$Builder.j(kh6.M0(2131749318, null), new c35(e35Var, b3));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                uq7 uq7Var = (uq7) this.c;
                iwb iwbVar2 = (iwb) this.d;
                if (bm.g(jSONObject.optString("text"))) {
                    new m41(uq7Var.E, iwbVar2).i(kh6.M0(2131742573, null)).j();
                    break;
                }
                break;
            case 4:
                vc8 vc8Var = (vc8) this.b;
                long[] jArr = (long[]) this.c;
                vy0 vy0Var2 = (vy0) this.d;
                vc8Var.a(Long.valueOf(jArr[0]));
                vy0Var2.dismiss();
                break;
            case 5:
                ek8 ek8Var = (ek8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!ek8Var.l1) {
                    Runnable runnable = ek8Var.u1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    to2 to2Var = new to2(context2, ek8Var.q1);
                    to2Var.z0(ek8Var.k1.a, 2);
                    to2Var.n1 = new oy((iva) ek8Var, (Object) bitmap, (byte) 6);
                    to2Var.m1 = new q36(ek8Var, (byte) 1);
                    to2Var.show();
                    break;
                }
                break;
            case 6:
                cb6 cb6Var = (cb6) this.b;
                vy0 vy0Var3 = (vy0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (cb6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", cb6Var.b));
                        if (vy0Var3 == null || (my0Var = vy0Var3.c) == null) {
                            m41.j(eVar2).j();
                        } else {
                            new m41(my0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 7:
                cp6 cp6Var = (cp6) this.b;
                wz5 wz5Var = (wz5) this.c;
                di7 di7Var = (di7) this.d;
                cp6Var.getClass();
                wz5Var.v();
                int i3 = di7Var.a;
                if (cp6Var.c.getCurrentPosition() == cp6Var.w && (bm3Var = cp6Var.N) != null) {
                    bm3Var.Q4(i3);
                    break;
                } else {
                    if (cp6Var.N == null) {
                        cp6Var.t0(null);
                    }
                    cp6Var.M = Integer.valueOf(i3);
                    cp6Var.u0(cp6Var.w ? 1 : 0, true);
                    cp6Var.c.E(cp6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                lb7 lb7Var = (lb7) this.b;
                qb7 qb7Var = (qb7) this.c;
                qb7 qb7Var2 = (qb7) this.d;
                rb7 rb7Var = lb7Var.d0;
                ta7 ta7Var = rb7Var.d;
                boolean z = ta7Var.l;
                boolean z2 = !z;
                ta7Var.l = z2;
                if (z) {
                    if (rb7Var.y) {
                        ta7Var.k = false;
                    }
                    rb7Var.y = false;
                } else if (!ta7Var.k) {
                    ta7Var.k = true;
                    rb7Var.y = true;
                }
                qb7Var.a(z2, true);
                qb7Var2.a(ta7Var.k, true);
                lb7Var.i();
                lb7Var.l(true);
                break;
            case 9:
                ad7 ad7Var = (ad7) this.b;
                dk.Q((Context) this.c, ad7Var.s1, new dp6(ad7Var, (byte) 13), (iwb) this.d, 0).P0();
                break;
            case 10:
                vy0[] vy0VarArr = (vy0[]) this.b;
                glc glcVar = (glc) this.c;
                String str = (String) this.d;
                vy0 vy0Var4 = vy0VarArr[0];
                if (vy0Var4 != null) {
                    vy0Var4.dismiss();
                    vy0VarArr[0] = null;
                    glcVar.a(str);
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
                kjb kjbVar = (kjb) this.b;
                Context context3 = (Context) this.c;
                ue8 ue8Var = (ue8) this.d;
                if (!kjbVar.b1) {
                    Runnable runnable3 = kjbVar.k1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    to2 to2Var2 = new to2(context3, kjbVar.g1);
                    kjbVar.t1 = to2Var2;
                    to2Var2.z0(kjbVar.a1.a, 2);
                    to2Var2.n1 = new oy((iva) kjbVar, (Object) ue8Var, (byte) 7);
                    to2Var2.m1 = new kd0(kjbVar, ue8Var, b);
                    to2Var2.show();
                    break;
                }
                break;
            case 13:
                de8 de8Var = (de8) this.b;
                iib iibVar = (iib) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                ie8 ie8Var = de8Var.x;
                ie8Var.r0(iibVar, storyItem);
                de8 de8Var2 = ie8Var.T0;
                if (de8Var2 != null) {
                    de8Var2.a();
                    break;
                }
                break;
            case 14:
                de8 de8Var3 = (de8) this.b;
                c8 c8Var = (c8) this.c;
                zkb zkbVar = (zkb) this.d;
                c8Var.performHapticFeedback(3);
                m41 Y = m41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, bm.Q2(kh6.M0(2131745597, null), -1, 0, new y38(de8Var3, zkbVar, (byte) 19), null)).j();
                    break;
                }
                break;
            case 15:
                ((qe8) this.b).z0((TLRPC.ChatFull) this.c, (ei5) this.d);
                break;
            case 16:
                kl8 kl8Var = (kl8) this.b;
                Context context4 = (Context) this.c;
                iwb iwbVar3 = (iwb) this.d;
                ux4 ux4Var = kl8Var.h;
                if (ux4Var == null) {
                    ux4 ux4Var2 = new ux4(context4, iwbVar3, kh6.M0(2131743195, null), kl8Var.f);
                    kl8Var.h = ux4Var2;
                    ux4Var2.n(new mk8(kl8Var, (byte) 4));
                    ux4Var = kl8Var.h;
                    ux4Var.l1 = kl8Var.n;
                }
                ux4Var.show();
                break;
            case 17:
                k29 k29Var = (k29) this.b;
                wz5 wz5Var2 = (wz5) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                wz5Var2.v();
                goa goaVar = k29Var.a;
                f29 f29Var = new f29(k29Var, savedStarGift, b3);
                HashMap hashMap = o29.a0;
                goaVar.i(f29Var, null);
                break;
            case 18:
                d6c d6cVar = (d6c) this.b;
                fu9 fu9Var = (fu9) this.c;
                gn9 gn9Var = (gn9) this.d;
                d6cVar.a();
                fu9Var.C(gn9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                f1a f1aVar = (f1a) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(f1aVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                break;
            case 20:
                ((zaa) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                jba jbaVar = (jba) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                wz5 wz5Var3 = (wz5) this.d;
                zv0 zv0Var = new zv0(jbaVar, (byte) 11);
                xba xbaVar = jbaVar.b;
                new y04(zv0Var, xbaVar.getContext(), xbaVar.s, arrayList).show();
                wz5Var3.v();
                break;
            case 22:
                f5b f5bVar = (f5b) this.b;
                final vy0 vy0Var5 = (vy0) this.c;
                final l61 l61Var2 = (l61) this.d;
                vy0Var5.b0 = false;
                l61Var2.setLoading(true);
                f5bVar.a(new glc() { // from class: t5b
                    @Override // glc
                    public final void a(Object obj) {
                        byte b4 = b2;
                        final l61 l61Var3 = l61Var2;
                        final vy0 vy0Var6 = vy0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b4) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b5 = 0;
                                    bm.g3(new Runnable() { // from class: v5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b5;
                                            l61 l61Var4 = l61Var3;
                                            vy0 vy0Var7 = vy0Var6;
                                            switch (b6) {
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
                                    final byte b6 = 1;
                                    bm.g3(new Runnable() { // from class: v5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b6;
                                            l61 l61Var4 = l61Var3;
                                            vy0 vy0Var7 = vy0Var6;
                                            switch (b62) {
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
                d5b d5bVar = (d5b) this.b;
                final vy0 vy0Var6 = (vy0) this.c;
                final l61 l61Var3 = (l61) this.d;
                vy0Var6.b0 = false;
                l61Var3.setLoading(true);
                d5bVar.a(new glc() { // from class: t5b
                    @Override // glc
                    public final void a(Object obj) {
                        byte b4 = b3;
                        final l61 l61Var32 = l61Var3;
                        final vy0 vy0Var62 = vy0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b4) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b5 = 0;
                                    bm.g3(new Runnable() { // from class: v5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b5;
                                            l61 l61Var4 = l61Var32;
                                            vy0 vy0Var7 = vy0Var62;
                                            switch (b62) {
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
                                    final byte b6 = 1;
                                    bm.g3(new Runnable() { // from class: v5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b6;
                                            l61 l61Var4 = l61Var32;
                                            vy0 vy0Var7 = vy0Var62;
                                            switch (b62) {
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
                acc accVar = (acc) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                hh6 hh6Var = (hh6) this.d;
                dcc dccVar = accVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = dccVar.q1;
                ccc cccVar = dccVar.D1;
                if (!TextUtils.equals(str2, hh6Var.f)) {
                    View view2 = cccVar.d;
                    if (view2 == dccVar.u1 || view2 == dccVar.o1) {
                        dccVar.r1 = dccVar.q1;
                    }
                    ybc ybcVar = accVar.e;
                    String str3 = hh6Var.f;
                    dccVar.q1 = str3;
                    ybcVar.setText(dcc.A0(dcc.F0(str3, null, null, false)));
                    cccVar.D(dccVar.m1 != null ? dccVar.n1 : dccVar.t1);
                    dcc.K0(dccVar.q1);
                    dccVar.O0();
                    break;
                }
                break;
            case 25:
                lt1 lt1Var = (lt1) this.b;
                ndc ndcVar = (ndc) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = lt1Var.b;
                ndcVar.K(j2, true, false);
                TLRPC.Chat M02 = xi7.s1(lt1Var.a).M0(Long.valueOf(-j2));
                m41.b0(lt1Var.c).K(R.raw.msg_translate, bm.V2(M02 != null ? we2.V(M02) ? kh6.M0(2131743538, null) : kh6.M0(2131743536, null) : kh6.M0(2131743537, null)), kh6.M0(2131743473, null), new rqb((Object) lt1Var, (Object) ndcVar, (byte) 21)).j();
                o8Var2.d(true);
                break;
            case 26:
                ((ozc) this.b).y0((Context) this.c, (eua) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                wz5 wz5Var4 = (wz5) this.d;
                b73 b73Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(b73Var.f, str4)) {
                    b73Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", b73Var.g()).apply();
                    } catch (Exception e2) {
                        mf4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    b73Var.b.W();
                }
                wz5Var4.v();
                break;
            default:
                h2d h2dVar = (h2d) this.b;
                de[] deVarArr = (de[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                deVarArr[0].dismiss();
                bm.g(h2dVar.s);
                runnable5.run();
                break;
        }
    }
}
