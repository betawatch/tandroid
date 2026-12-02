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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uz4(Object obj, Object obj2, Object obj3, byte b) {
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
                xz4 xz4Var = (xz4) this.b;
                Context context = (Context) this.c;
                stb stbVar = (stb) this.d;
                if (xz4Var.w1.a == wj.a) {
                    new w4b(context, stbVar).show();
                    break;
                }
                break;
            case 1:
                h15 h15Var = (h15) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                bi9 bi9Var = (bi9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    cy5 I = cy5.I(frameLayout, h15Var.H0, bi9Var);
                    bi9Var.b(I, new p05(Q, b4), new ph4((Object) h15Var, (Object) bi9Var, (Object) I, (byte) 10));
                    break;
                }
                break;
            case 2:
                k15 k15Var = (k15) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                k15Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = pf6.M0(2131749324, null);
                alertDialog$Builder.a.U = ol.T2(pf6.M0(2131749325, null));
                alertDialog$Builder.j(pf6.M0(2131749326, null), new iw3(k15Var, (byte) 29));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                vo7 vo7Var = (vo7) this.c;
                stb stbVar2 = (stb) this.d;
                if (ol.g(jSONObject.optString("text"))) {
                    new b41(vo7Var.E, stbVar2).i(pf6.M0(2131742626, null)).j();
                    break;
                }
                break;
            case 4:
                aa8 aa8Var = (aa8) this.b;
                long[] jArr = (long[]) this.c;
                ky0 ky0Var2 = (ky0) this.d;
                aa8Var.a(Long.valueOf(jArr[0]));
                ky0Var2.dismiss();
                break;
            case 5:
                kh8 kh8Var = (kh8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!kh8Var.F1) {
                    Runnable runnable = kh8Var.O1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    jo2 jo2Var = new jo2(context2, kh8Var.K1);
                    jo2Var.z0(kh8Var.E1.a, 2);
                    jo2Var.n1 = new dy(kh8Var, bitmap, b);
                    jo2Var.m1 = new w16(kh8Var, (byte) 1);
                    jo2Var.show();
                    break;
                }
                break;
            case 6:
                g96 g96Var = (g96) this.b;
                ky0 ky0Var3 = (ky0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (g96Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", g96Var.b));
                        if (ky0Var3 == null || (by0Var = ky0Var3.c) == null) {
                            b41.j(eVar2).j();
                        } else {
                            new b41(by0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
                break;
            case 7:
                fn6 fn6Var = (fn6) this.b;
                cy5 cy5Var = (cy5) this.c;
                fg7 fg7Var = (fg7) this.d;
                fn6Var.getClass();
                cy5Var.v();
                int i = fg7Var.a;
                if (fn6Var.c.getCurrentPosition() == fn6Var.w && (rl3Var = fn6Var.N) != null) {
                    rl3Var.Q4(i);
                    break;
                } else {
                    if (fn6Var.N == null) {
                        fn6Var.t0(null);
                    }
                    fn6Var.M = Integer.valueOf(i);
                    fn6Var.u0(fn6Var.w ? 1 : 0, true);
                    fn6Var.c.D(fn6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                p97 p97Var = (p97) this.b;
                u97 u97Var = (u97) this.c;
                u97 u97Var2 = (u97) this.d;
                v97 v97Var = p97Var.d0;
                x87 x87Var = v97Var.d;
                boolean z = x87Var.l;
                boolean z2 = !z;
                x87Var.l = z2;
                if (z) {
                    if (v97Var.y) {
                        x87Var.k = false;
                    }
                    v97Var.y = false;
                } else if (!x87Var.k) {
                    x87Var.k = true;
                    v97Var.y = true;
                }
                u97Var.a(z2, true);
                u97Var2.a(x87Var.k, true);
                p97Var.i();
                p97Var.l(true);
                break;
            case 9:
                db7 db7Var = (db7) this.b;
                qj.Q((Context) this.c, db7Var.s1, new aq6(db7Var, (byte) 12), (stb) this.d, 0).W0();
                break;
            case 10:
                ky0[] ky0VarArr = (ky0[]) this.b;
                qic qicVar = (qic) this.c;
                String str = (String) this.d;
                ky0 ky0Var4 = ky0VarArr[0];
                if (ky0Var4 != null) {
                    ky0Var4.dismiss();
                    ky0VarArr[0] = null;
                    qicVar.a(str);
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
                sgb sgbVar = (sgb) this.b;
                Context context3 = (Context) this.c;
                ac8 ac8Var = (ac8) this.d;
                if (!sgbVar.v1) {
                    Runnable runnable3 = sgbVar.E1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    jo2 jo2Var2 = new jo2(context3, sgbVar.A1);
                    sgbVar.N1 = jo2Var2;
                    jo2Var2.z0(sgbVar.u1.a, 2);
                    jo2Var2.n1 = new dy((qsa) sgbVar, (Object) ac8Var, (byte) 7);
                    jo2Var2.m1 = new zc0(sgbVar, ac8Var, b2);
                    jo2Var2.show();
                    break;
                }
                break;
            case 13:
                ib8 ib8Var = (ib8) this.b;
                qfb qfbVar = (qfb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                ob8 ob8Var = ib8Var.x;
                ob8Var.z0(qfbVar, storyItem);
                ib8 ib8Var2 = ob8Var.n1;
                if (ib8Var2 != null) {
                    ib8Var2.a();
                    break;
                }
                break;
            case 14:
                ib8 ib8Var3 = (ib8) this.b;
                a8 a8Var = (a8) this.c;
                hib hibVar = (hib) this.d;
                a8Var.performHapticFeedback(3);
                b41 Y = b41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, ol.O2(pf6.M0(2131745648, null), -1, 0, new d78(ib8Var3, hibVar, b), null)).j();
                    break;
                }
                break;
            case 15:
                ((wb8) this.b).z0((TLRPC.ChatFull) this.c, (mg5) this.d);
                break;
            case 16:
                oi8 oi8Var = (oi8) this.b;
                Context context4 = (Context) this.c;
                stb stbVar3 = (stb) this.d;
                bx4 bx4Var = oi8Var.h;
                if (bx4Var == null) {
                    bx4 bx4Var2 = new bx4(context4, stbVar3, pf6.M0(2131743248, null), oi8Var.f);
                    oi8Var.h = bx4Var2;
                    bx4Var2.n(new v58(oi8Var, (byte) 25));
                    bx4Var = oi8Var.h;
                    bx4Var.l1 = oi8Var.n;
                }
                bx4Var.show();
                break;
            case 17:
                kz8 kz8Var = (kz8) this.b;
                cy5 cy5Var2 = (cy5) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                cy5Var2.v();
                rla rlaVar = kz8Var.a;
                dz8 dz8Var = new dz8(kz8Var, savedStarGift, b4);
                HashMap hashMap = oz8.V;
                rlaVar.h(dz8Var, null);
                break;
            case 18:
                o3c o3cVar = (o3c) this.b;
                ur9 ur9Var = (ur9) this.c;
                vk9 vk9Var = (vk9) this.d;
                o3cVar.a();
                ur9Var.C(vk9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                m8 m8Var = (m8) this.c;
                sy9 sy9Var = (sy9) this.d;
                m8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(sy9Var.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                break;
            case 20:
                ((m8a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                w8a w8aVar = (w8a) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                cy5 cy5Var3 = (cy5) this.d;
                ov0 ov0Var = new ov0(w8aVar, (byte) 11);
                k9a k9aVar = w8aVar.b;
                new o04(ov0Var, k9aVar.getContext(), k9aVar.s, arrayList).show();
                cy5Var3.v();
                break;
            case 22:
                o2b o2bVar = (o2b) this.b;
                final ky0 ky0Var5 = (ky0) this.c;
                final a61 a61Var2 = (a61) this.d;
                ky0Var5.b0 = false;
                a61Var2.setLoading(true);
                o2bVar.a(new qic() { // from class: d3b
                    @Override // qic
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final a61 a61Var3 = a61Var2;
                        final ky0 ky0Var6 = ky0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    ol.e3(new Runnable() { // from class: f3b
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
                                    ol.e3(new Runnable() { // from class: f3b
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
                l2b l2bVar = (l2b) this.b;
                final ky0 ky0Var6 = (ky0) this.c;
                final a61 a61Var3 = (a61) this.d;
                ky0Var6.b0 = false;
                a61Var3.setLoading(true);
                l2bVar.a(new qic() { // from class: d3b
                    @Override // qic
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final a61 a61Var32 = a61Var3;
                        final ky0 ky0Var62 = ky0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    ol.e3(new Runnable() { // from class: f3b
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
                                    ol.e3(new Runnable() { // from class: f3b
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
                m9c m9cVar = (m9c) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                mf6 mf6Var = (mf6) this.d;
                p9c p9cVar = m9cVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = p9cVar.q1;
                o9c o9cVar = p9cVar.D1;
                if (!TextUtils.equals(str2, mf6Var.f)) {
                    View view2 = o9cVar.d;
                    if (view2 == p9cVar.u1 || view2 == p9cVar.o1) {
                        p9cVar.r1 = p9cVar.q1;
                    }
                    k9c k9cVar = m9cVar.e;
                    String str3 = mf6Var.f;
                    p9cVar.q1 = str3;
                    k9cVar.setText(p9c.z0(p9c.E0(str3, null, null)));
                    o9cVar.D(p9cVar.m1 != null ? p9cVar.n1 : p9cVar.t1);
                    p9c.J0(p9cVar.q1);
                    p9cVar.N0();
                    break;
                }
                break;
            case 25:
                at1 at1Var = (at1) this.b;
                zac zacVar = (zac) this.c;
                m8 m8Var2 = (m8) this.d;
                long j = at1Var.b;
                zacVar.J(j, true, false);
                TLRPC.Chat M0 = zg7.s1(at1Var.a).M0(Long.valueOf(-j));
                b41.b0(at1Var.c).K(R.raw.msg_translate, ol.T2(M0 != null ? ne2.V(M0) ? pf6.M0(2131743591, null) : pf6.M0(2131743589, null) : pf6.M0(2131743590, null)), pf6.M0(2131743526, null), new cac(at1Var, zacVar, b4)).j();
                m8Var2.d(true);
                break;
            case 26:
                ((ywc) this.b).y0((Context) this.c, (ira) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                cy5 cy5Var4 = (cy5) this.d;
                r63 r63Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(r63Var.f, str4)) {
                    r63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", r63Var.g()).apply();
                    } catch (Exception e2) {
                        ve4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    r63Var.b.W();
                }
                cy5Var4.v();
                break;
            default:
                szc szcVar = (szc) this.b;
                pd[] pdVarArr = (pd[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                pdVarArr[0].dismiss();
                ol.g(szcVar.s);
                runnable5.run();
                break;
        }
    }
}
