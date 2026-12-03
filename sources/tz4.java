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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tz4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        by0 by0Var;
        rl3 rl3Var;
        ky0 ky0Var;
        byte b = 6;
        byte b2 = 3;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                wz4 wz4Var = (wz4) this.b;
                Context context = (Context) this.c;
                rtb rtbVar = (rtb) this.d;
                if (wz4Var.w1.a == wj.a) {
                    new v4b(context, rtbVar).show();
                    break;
                }
                break;
            case 1:
                g15 g15Var = (g15) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ai9 ai9Var = (ai9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    by5 I = by5.I(frameLayout, g15Var.H0, ai9Var);
                    ai9Var.b(I, new o05(Q, b4), new oh4((Object) g15Var, (Object) ai9Var, (Object) I, (byte) 10));
                    break;
                }
                break;
            case 2:
                j15 j15Var = (j15) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                j15Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = of6.M0(2131749324, null);
                alertDialog$Builder.a.U = ol.T2(of6.M0(2131749325, null));
                alertDialog$Builder.j(of6.M0(2131749326, null), new iw3(j15Var, (byte) 29));
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                uo7 uo7Var = (uo7) this.c;
                rtb rtbVar2 = (rtb) this.d;
                if (ol.g(jSONObject.optString("text"))) {
                    new b41(uo7Var.E, rtbVar2).i(of6.M0(2131742626, null)).j();
                    break;
                }
                break;
            case 4:
                z98 z98Var = (z98) this.b;
                long[] jArr = (long[]) this.c;
                ky0 ky0Var2 = (ky0) this.d;
                z98Var.a(Long.valueOf(jArr[0]));
                ky0Var2.dismiss();
                break;
            case 5:
                jh8 jh8Var = (jh8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!jh8Var.F1) {
                    Runnable runnable = jh8Var.O1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    jo2 jo2Var = new jo2(context2, jh8Var.K1);
                    jo2Var.z0(jh8Var.E1.a, 2);
                    jo2Var.n1 = new dy(jh8Var, bitmap, b);
                    jo2Var.m1 = new v16(jh8Var, (byte) 1);
                    jo2Var.show();
                    break;
                }
                break;
            case 6:
                f96 f96Var = (f96) this.b;
                ky0 ky0Var3 = (ky0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (f96Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", f96Var.b));
                        if (ky0Var3 == null || (by0Var = ky0Var3.c) == null) {
                            b41.j(eVar2).j();
                        } else {
                            new b41(by0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
                break;
            case 7:
                en6 en6Var = (en6) this.b;
                by5 by5Var = (by5) this.c;
                eg7 eg7Var = (eg7) this.d;
                en6Var.getClass();
                by5Var.v();
                int i = eg7Var.a;
                if (en6Var.c.getCurrentPosition() == en6Var.w && (rl3Var = en6Var.N) != null) {
                    rl3Var.Q4(i);
                    break;
                } else {
                    if (en6Var.N == null) {
                        en6Var.t0(null);
                    }
                    en6Var.M = Integer.valueOf(i);
                    en6Var.u0(en6Var.w ? 1 : 0, true);
                    en6Var.c.D(en6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                o97 o97Var = (o97) this.b;
                t97 t97Var = (t97) this.c;
                t97 t97Var2 = (t97) this.d;
                u97 u97Var = o97Var.d0;
                w87 w87Var = u97Var.d;
                boolean z = w87Var.l;
                boolean z2 = !z;
                w87Var.l = z2;
                if (z) {
                    if (u97Var.y) {
                        w87Var.k = false;
                    }
                    u97Var.y = false;
                } else if (!w87Var.k) {
                    w87Var.k = true;
                    u97Var.y = true;
                }
                t97Var.a(z2, true);
                t97Var2.a(w87Var.k, true);
                o97Var.i();
                o97Var.l(true);
                break;
            case 9:
                cb7 cb7Var = (cb7) this.b;
                qj.Q((Context) this.c, cb7Var.s1, new zp6(cb7Var, (byte) 12), (rtb) this.d, 0).W0();
                break;
            case 10:
                ky0[] ky0VarArr = (ky0[]) this.b;
                pic picVar = (pic) this.c;
                String str = (String) this.d;
                ky0 ky0Var4 = ky0VarArr[0];
                if (ky0Var4 != null) {
                    ky0Var4.dismiss();
                    ky0VarArr[0] = null;
                    picVar.a(str);
                    break;
                }
                break;
            case 11:
                a61 a61Var = (a61) this.b;
                ky0[] ky0VarArr2 = (ky0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!a61Var.R && (ky0Var = ky0VarArr2[0]) != null) {
                    ky0Var.dismiss();
                    ky0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                rgb rgbVar = (rgb) this.b;
                Context context3 = (Context) this.c;
                zb8 zb8Var = (zb8) this.d;
                if (!rgbVar.v1) {
                    Runnable runnable3 = rgbVar.E1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    jo2 jo2Var2 = new jo2(context3, rgbVar.A1);
                    rgbVar.N1 = jo2Var2;
                    jo2Var2.z0(rgbVar.u1.a, 2);
                    jo2Var2.n1 = new dy((psa) rgbVar, (Object) zb8Var, (byte) 7);
                    jo2Var2.m1 = new zc0(rgbVar, zb8Var, b2);
                    jo2Var2.show();
                    break;
                }
                break;
            case 13:
                hb8 hb8Var = (hb8) this.b;
                pfb pfbVar = (pfb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                nb8 nb8Var = hb8Var.x;
                nb8Var.z0(pfbVar, storyItem);
                hb8 hb8Var2 = nb8Var.n1;
                if (hb8Var2 != null) {
                    hb8Var2.a();
                    break;
                }
                break;
            case 14:
                hb8 hb8Var3 = (hb8) this.b;
                a8 a8Var = (a8) this.c;
                gib gibVar = (gib) this.d;
                a8Var.performHapticFeedback(3);
                b41 Y = b41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, ol.O2(of6.M0(2131745648, null), -1, 0, new c78(hb8Var3, gibVar, b), null)).j();
                    break;
                }
                break;
            case 15:
                ((vb8) this.b).z0((TLRPC.ChatFull) this.c, (lg5) this.d);
                break;
            case 16:
                ni8 ni8Var = (ni8) this.b;
                Context context4 = (Context) this.c;
                rtb rtbVar3 = (rtb) this.d;
                ax4 ax4Var = ni8Var.h;
                if (ax4Var == null) {
                    ax4 ax4Var2 = new ax4(context4, rtbVar3, of6.M0(2131743248, null), ni8Var.f);
                    ni8Var.h = ax4Var2;
                    ax4Var2.n(new u58(ni8Var, (byte) 25));
                    ax4Var = ni8Var.h;
                    ax4Var.l1 = ni8Var.n;
                }
                ax4Var.show();
                break;
            case 17:
                jz8 jz8Var = (jz8) this.b;
                by5 by5Var2 = (by5) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                by5Var2.v();
                qla qlaVar = jz8Var.a;
                cz8 cz8Var = new cz8(jz8Var, savedStarGift, b4);
                HashMap hashMap = nz8.V;
                qlaVar.h(cz8Var, null);
                break;
            case 18:
                n3c n3cVar = (n3c) this.b;
                tr9 tr9Var = (tr9) this.c;
                uk9 uk9Var = (uk9) this.d;
                n3cVar.a();
                tr9Var.C(uk9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                m8 m8Var = (m8) this.c;
                ry9 ry9Var = (ry9) this.d;
                m8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(ry9Var.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                break;
            case 20:
                ((l8a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                v8a v8aVar = (v8a) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                by5 by5Var3 = (by5) this.d;
                ov0 ov0Var = new ov0(v8aVar, (byte) 11);
                j9a j9aVar = v8aVar.b;
                new o04(ov0Var, j9aVar.getContext(), j9aVar.s, arrayList).show();
                by5Var3.v();
                break;
            case 22:
                n2b n2bVar = (n2b) this.b;
                final ky0 ky0Var5 = (ky0) this.c;
                final a61 a61Var2 = (a61) this.d;
                ky0Var5.b0 = false;
                a61Var2.setLoading(true);
                n2bVar.a(new pic() { // from class: c3b
                    @Override // pic
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final a61 a61Var3 = a61Var2;
                        final ky0 ky0Var6 = ky0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    ol.e3(new Runnable() { // from class: e3b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            a61 a61Var4 = a61Var3;
                                            ky0 ky0Var7 = ky0Var6;
                                            switch (b7) {
                                                case 0:
                                                    ky0Var7.b0 = false;
                                                    a61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ky0Var7.b0 = false;
                                                    a61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ky0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    ol.e3(new Runnable() { // from class: e3b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            a61 a61Var4 = a61Var3;
                                            ky0 ky0Var7 = ky0Var6;
                                            switch (b72) {
                                                case 0:
                                                    ky0Var7.b0 = false;
                                                    a61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ky0Var7.b0 = false;
                                                    a61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ky0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                k2b k2bVar = (k2b) this.b;
                final ky0 ky0Var6 = (ky0) this.c;
                final a61 a61Var3 = (a61) this.d;
                ky0Var6.b0 = false;
                a61Var3.setLoading(true);
                k2bVar.a(new pic() { // from class: c3b
                    @Override // pic
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final a61 a61Var32 = a61Var3;
                        final ky0 ky0Var62 = ky0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    ol.e3(new Runnable() { // from class: e3b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            a61 a61Var4 = a61Var32;
                                            ky0 ky0Var7 = ky0Var62;
                                            switch (b72) {
                                                case 0:
                                                    ky0Var7.b0 = false;
                                                    a61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ky0Var7.b0 = false;
                                                    a61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ky0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    ol.e3(new Runnable() { // from class: e3b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            a61 a61Var4 = a61Var32;
                                            ky0 ky0Var7 = ky0Var62;
                                            switch (b72) {
                                                case 0:
                                                    ky0Var7.b0 = false;
                                                    a61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ky0Var7.b0 = false;
                                                    a61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ky0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                l9c l9cVar = (l9c) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                lf6 lf6Var = (lf6) this.d;
                o9c o9cVar = l9cVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = o9cVar.q1;
                n9c n9cVar = o9cVar.D1;
                if (!TextUtils.equals(str2, lf6Var.f)) {
                    View view2 = n9cVar.d;
                    if (view2 == o9cVar.u1 || view2 == o9cVar.o1) {
                        o9cVar.r1 = o9cVar.q1;
                    }
                    j9c j9cVar = l9cVar.e;
                    String str3 = lf6Var.f;
                    o9cVar.q1 = str3;
                    j9cVar.setText(o9c.z0(o9c.E0(str3, null, null)));
                    n9cVar.D(o9cVar.m1 != null ? o9cVar.n1 : o9cVar.t1);
                    o9c.J0(o9cVar.q1);
                    o9cVar.N0();
                    break;
                }
                break;
            case 25:
                at1 at1Var = (at1) this.b;
                yac yacVar = (yac) this.c;
                m8 m8Var2 = (m8) this.d;
                long j = at1Var.b;
                yacVar.J(j, true, false);
                TLRPC.Chat M0 = yg7.s1(at1Var.a).M0(Long.valueOf(-j));
                b41.b0(at1Var.c).K(R.raw.msg_translate, ol.T2(M0 != null ? ne2.V(M0) ? of6.M0(2131743591, null) : of6.M0(2131743589, null) : of6.M0(2131743590, null)), of6.M0(2131743526, null), new bac(at1Var, yacVar, b4)).j();
                m8Var2.d(true);
                break;
            case 26:
                ((xwc) this.b).y0((Context) this.c, (hra) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                by5 by5Var4 = (by5) this.d;
                r63 r63Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(r63Var.f, str4)) {
                    r63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", r63Var.g()).apply();
                    } catch (Exception e2) {
                        ue4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    r63Var.b.W();
                }
                by5Var4.v();
                break;
            default:
                rzc rzcVar = (rzc) this.b;
                pd[] pdVarArr = (pd[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                pdVarArr[0].dismiss();
                ol.g(rzcVar.s);
                runnable5.run();
                break;
        }
    }
}
