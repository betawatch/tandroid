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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p25 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ p25(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        iy0 iy0Var;
        om3 om3Var;
        ry0 ry0Var;
        byte b = 3;
        final byte b2 = 1;
        final byte b3 = 0;
        switch (this.a) {
            case 0:
                s25 s25Var = (s25) this.b;
                Context context = (Context) this.c;
                k0c k0cVar = (k0c) this.d;
                if (s25Var.w1.a == jk.a) {
                    new vab(context, k0cVar).show();
                    break;
                }
                break;
            case 1:
                a45 a45Var = (a45) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                jn9 jn9Var = (jn9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    g16 I = g16.I(frameLayout, a45Var.H0, jn9Var);
                    i35 i35Var = new i35(R, b3);
                    long j = jn9Var.r + jn9Var.s;
                    j69 j69Var = new j69(i35Var, (byte) 17);
                    yc9 yc9Var = new yc9(jn9Var, i35Var, (byte) 15);
                    if (jn9Var.n > 0 && j > 0) {
                        String M0 = wi6.M0(2131750201, null);
                        String E = wi6.E(jn9Var.n, ' ');
                        int i = p0c.z8;
                        int i2 = p0c.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i, i2, j69Var);
                        I.a(R.drawable.menu_gram_24, null, wi6.M0(2131750202, null), ik.j(j, jk.b).o(2).d(), i, i2, yc9Var);
                        g55 g55Var = a45Var.A2;
                        if (g55Var == null) {
                            a45Var.O();
                            g55Var = new g55(a45Var.X0, v7e.m(a45Var.H0), a45Var.H0, bm.M(6.0f));
                            a45Var.A2 = g55Var;
                        }
                        if (!g55Var.d(jn9Var, jn9Var.getContent(), a45Var.O(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        j69Var.run();
                        break;
                    } else {
                        yc9Var.run();
                        break;
                    }
                }
                break;
            case 2:
                e45 e45Var = (e45) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                e45Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = wi6.M0(2131749250, null);
                alertDialog$Builder.a.U = bm.W2(wi6.M0(2131749251, null));
                alertDialog$Builder.j(wi6.M0(2131749252, null), new c45(e45Var, b3));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                ls7 ls7Var = (ls7) this.c;
                k0c k0cVar2 = (k0c) this.d;
                if (bm.g(jSONObject.optString("text"))) {
                    new j41(ls7Var.E, k0cVar2).i(wi6.M0(2131742459, null)).j();
                    break;
                }
                break;
            case 4:
                jf8 jf8Var = (jf8) this.b;
                long[] jArr = (long[]) this.c;
                ry0 ry0Var2 = (ry0) this.d;
                jf8Var.a(Long.valueOf(jArr[0]));
                ry0Var2.dismiss();
                break;
            case 5:
                sm8 sm8Var = (sm8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!sm8Var.n1) {
                    Runnable runnable = sm8Var.w1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    dp2 dp2Var = new dp2(context2, sm8Var.s1);
                    dp2Var.A0(sm8Var.m1.a, 2);
                    dp2Var.n1 = new oy((pya) sm8Var, (Object) bitmap, (byte) 6);
                    dp2Var.m1 = new a56(sm8Var, (byte) 1);
                    dp2Var.show();
                    break;
                }
                break;
            case 6:
                oc6 oc6Var = (oc6) this.b;
                ry0 ry0Var3 = (ry0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (oc6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", oc6Var.b));
                        if (ry0Var3 == null || (iy0Var = ry0Var3.c) == null) {
                            j41.j(eVar2).j();
                        } else {
                            new j41(iy0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
                break;
            case 7:
                qq6 qq6Var = (qq6) this.b;
                g16 g16Var = (g16) this.c;
                vj7 vj7Var = (vj7) this.d;
                qq6Var.getClass();
                g16Var.v();
                int i3 = vj7Var.a;
                if (qq6Var.c.getCurrentPosition() == qq6Var.w && (om3Var = qq6Var.N) != null) {
                    om3Var.R4(i3);
                    break;
                } else {
                    if (qq6Var.N == null) {
                        qq6Var.u0(null);
                    }
                    qq6Var.M = Integer.valueOf(i3);
                    qq6Var.v0(qq6Var.w ? 1 : 0, true);
                    qq6Var.c.E(qq6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                bd7 bd7Var = (bd7) this.b;
                gd7 gd7Var = (gd7) this.c;
                gd7 gd7Var2 = (gd7) this.d;
                hd7 hd7Var = bd7Var.d0;
                jc7 jc7Var = hd7Var.d;
                boolean z = jc7Var.l;
                boolean z2 = !z;
                jc7Var.l = z2;
                if (z) {
                    if (hd7Var.y) {
                        jc7Var.k = false;
                    }
                    hd7Var.y = false;
                } else if (!jc7Var.k) {
                    jc7Var.k = true;
                    hd7Var.y = true;
                }
                gd7Var.a(z2, true);
                gd7Var2.a(jc7Var.k, true);
                bd7Var.i();
                bd7Var.l(true);
                break;
            case 9:
                se7 se7Var = (se7) this.b;
                dk.Q((Context) this.c, se7Var.s1, new rq6(se7Var, (byte) 14), (k0c) this.d, 0).i1();
                break;
            case 10:
                ry0[] ry0VarArr = (ry0[]) this.b;
                cqc cqcVar = (cqc) this.c;
                String str = (String) this.d;
                ry0 ry0Var4 = ry0VarArr[0];
                if (ry0Var4 != null) {
                    ry0Var4.dismiss();
                    ry0VarArr[0] = null;
                    cqcVar.a(str);
                    break;
                }
                break;
            case 11:
                l61 l61Var = (l61) this.b;
                ry0[] ry0VarArr2 = (ry0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!l61Var.R && (ry0Var = ry0VarArr2[0]) != null) {
                    ry0Var.dismiss();
                    ry0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                bnb bnbVar = (bnb) this.b;
                Context context3 = (Context) this.c;
                hh8 hh8Var = (hh8) this.d;
                if (!bnbVar.e1) {
                    Runnable runnable3 = bnbVar.n1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    dp2 dp2Var2 = new dp2(context3, bnbVar.j1);
                    bnbVar.w1 = dp2Var2;
                    dp2Var2.A0(bnbVar.d1.a, 2);
                    dp2Var2.n1 = new oy((pya) bnbVar, (Object) hh8Var, (byte) 7);
                    dp2Var2.m1 = new ld0(bnbVar, hh8Var, b);
                    dp2Var2.show();
                    break;
                }
                break;
            case 13:
                qg8 qg8Var = (qg8) this.b;
                zlb zlbVar = (zlb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                vg8 vg8Var = qg8Var.x;
                vg8Var.r0(zlbVar, storyItem);
                qg8 qg8Var2 = vg8Var.U0;
                if (qg8Var2 != null) {
                    qg8Var2.a();
                    break;
                }
                break;
            case 14:
                qg8 qg8Var3 = (qg8) this.b;
                c8 c8Var = (c8) this.c;
                qob qobVar = (qob) this.d;
                c8Var.performHapticFeedback(3);
                j41 Y = j41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, bm.R2(wi6.M0(2131745523, null), -1, 0, new b08(qg8Var3, qobVar, (byte) 25), null)).j();
                    break;
                }
                break;
            case 15:
                ((dh8) this.b).A0((TLRPC.ChatFull) this.c, (pj5) this.d);
                break;
            case 16:
                xn8 xn8Var = (xn8) this.b;
                Context context4 = (Context) this.c;
                k0c k0cVar3 = (k0c) this.d;
                py4 py4Var = xn8Var.h;
                if (py4Var == null) {
                    py4 py4Var2 = new py4(context4, k0cVar3, wi6.M0(2131743084, null), xn8Var.f);
                    xn8Var.h = py4Var2;
                    py4Var2.n(new zm8(xn8Var, (byte) 4));
                    py4Var = xn8Var.h;
                    py4Var.l1 = xn8Var.n;
                }
                py4Var.show();
                break;
            case 17:
                x49 x49Var = (x49) this.b;
                g16 g16Var2 = (g16) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                g16Var2.v();
                mra mraVar = x49Var.a;
                s49 s49Var = new s49(x49Var, savedStarGift, b3);
                HashMap hashMap = b59.a0;
                mraVar.i(s49Var, null);
                break;
            case 18:
                qac qacVar = (qac) this.b;
                dx9 dx9Var = (dx9) this.c;
                dq9 dq9Var = (dq9) this.d;
                qacVar.b();
                dx9Var.C(dq9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                b4a b4aVar = (b4a) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(b4aVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                break;
            case 20:
                ((xda) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                iea ieaVar = (iea) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                g16 g16Var3 = (g16) this.d;
                vv0 vv0Var = new vv0(ieaVar, (byte) 12);
                wea weaVar = ieaVar.b;
                new l14(vv0Var, weaVar.getContext(), weaVar.s, arrayList).show();
                g16Var3.v();
                break;
            case 22:
                n8b n8bVar = (n8b) this.b;
                final ry0 ry0Var5 = (ry0) this.c;
                final l61 l61Var2 = (l61) this.d;
                ry0Var5.b0 = false;
                l61Var2.setLoading(true);
                n8bVar.a(new cqc() { // from class: b9b
                    @Override // cqc
                    public final void a(Object obj) {
                        byte b4 = b2;
                        final l61 l61Var3 = l61Var2;
                        final ry0 ry0Var6 = ry0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b4) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b5 = 0;
                                    bm.h3(new Runnable() { // from class: d9b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b6 = b5;
                                            l61 l61Var4 = l61Var3;
                                            ry0 ry0Var7 = ry0Var6;
                                            switch (b6) {
                                                case 0:
                                                    ry0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ry0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ry0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 1;
                                    bm.h3(new Runnable() { // from class: d9b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b6;
                                            l61 l61Var4 = l61Var3;
                                            ry0 ry0Var7 = ry0Var6;
                                            switch (b62) {
                                                case 0:
                                                    ry0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ry0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ry0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                l8b l8bVar = (l8b) this.b;
                final ry0 ry0Var6 = (ry0) this.c;
                final l61 l61Var3 = (l61) this.d;
                ry0Var6.b0 = false;
                l61Var3.setLoading(true);
                l8bVar.a(new cqc() { // from class: b9b
                    @Override // cqc
                    public final void a(Object obj) {
                        byte b4 = b3;
                        final l61 l61Var32 = l61Var3;
                        final ry0 ry0Var62 = ry0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b4) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b5 = 0;
                                    bm.h3(new Runnable() { // from class: d9b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b5;
                                            l61 l61Var4 = l61Var32;
                                            ry0 ry0Var7 = ry0Var62;
                                            switch (b62) {
                                                case 0:
                                                    ry0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ry0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ry0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 1;
                                    bm.h3(new Runnable() { // from class: d9b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b62 = b6;
                                            l61 l61Var4 = l61Var32;
                                            ry0 ry0Var7 = ry0Var62;
                                            switch (b62) {
                                                case 0:
                                                    ry0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ry0Var7.b0 = false;
                                                    l61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ry0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                ngc ngcVar = (ngc) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                ti6 ti6Var = (ti6) this.d;
                qgc qgcVar = ngcVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = qgcVar.q1;
                pgc pgcVar = qgcVar.D1;
                if (!TextUtils.equals(str2, ti6Var.f)) {
                    View view2 = pgcVar.d;
                    if (view2 == qgcVar.u1 || view2 == qgcVar.o1) {
                        qgcVar.r1 = qgcVar.q1;
                    }
                    lgc lgcVar = ngcVar.e;
                    String str3 = ti6Var.f;
                    qgcVar.q1 = str3;
                    lgcVar.setText(qgc.B0(qgc.G0(str3, null, null)));
                    pgcVar.D(qgcVar.m1 != null ? qgcVar.n1 : qgcVar.t1);
                    qgc.L0(qgcVar.q1);
                    qgcVar.P0();
                    break;
                }
                break;
            case 25:
                bt1 bt1Var = (bt1) this.b;
                aic aicVar = (aic) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = bt1Var.b;
                aicVar.K(j2, true, false);
                TLRPC.Chat M02 = pk7.u1(bt1Var.a).M0(Long.valueOf(-j2));
                j41.b0(bt1Var.c).K(R.raw.msg_translate, bm.W2(M02 != null ? bf2.V(M02) ? wi6.M0(2131743427, null) : wi6.M0(2131743425, null) : wi6.M0(2131743426, null)), wi6.M0(2131743362, null), new pfc(bt1Var, aicVar, b)).j();
                o8Var2.d(true);
                break;
            case 26:
                ((s4d) this.b).z0((Context) this.c, (kxa) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                g16 g16Var4 = (g16) this.d;
                i73 i73Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(i73Var.f, str4)) {
                    i73Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", i73Var.g()).apply();
                    } catch (Exception e2) {
                        zf4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    i73Var.b.Z();
                }
                g16Var4.v();
                break;
            default:
                l7d l7dVar = (l7d) this.b;
                de[] deVarArr = (de[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                deVarArr[0].dismiss();
                bm.g(l7dVar.s);
                runnable5.run();
                break;
        }
    }
}
