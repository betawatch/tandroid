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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dy4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ex0 ex0Var;
        gk3 gk3Var;
        nx0 nx0Var;
        byte b = 6;
        byte b2 = 3;
        byte b3 = 11;
        final byte b4 = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                gy4 gy4Var = (gy4) this.b;
                Context context = (Context) this.c;
                trb trbVar = (trb) this.d;
                if (gy4Var.A1.a == pj.a) {
                    new y2b(context, trbVar).show();
                    break;
                }
                break;
            case 1:
                qz4 qz4Var = (qz4) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                hg9 hg9Var = (hg9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    jw5 I = jw5.I(frameLayout, qz4Var.J0, hg9Var);
                    hg9Var.b(I, new yy4(Q, b5), new uf4(qz4Var, hg9Var, I, b3));
                    break;
                }
                break;
            case 2:
                tz4 tz4Var = (tz4) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                tz4Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = xd6.M0(2131749324, null);
                alertDialog$Builder.a.U = hl.T2(xd6.M0(2131749325, null));
                alertDialog$Builder.j(xd6.M0(2131749326, null), new yu3(tz4Var, (byte) 28));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                fn7 fn7Var = (fn7) this.c;
                trb trbVar2 = (trb) this.d;
                if (hl.g(jSONObject.optString("text"))) {
                    new e31(fn7Var.F, trbVar2).i(xd6.M0(2131742632, null)).j();
                    break;
                }
                break;
            case 4:
                g88 g88Var = (g88) this.b;
                long[] jArr = (long[]) this.c;
                nx0 nx0Var2 = (nx0) this.d;
                g88Var.a(Long.valueOf(jArr[0]));
                nx0Var2.dismiss();
                break;
            case 5:
                pf8 pf8Var = (pf8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!pf8Var.B1) {
                    Runnable runnable = pf8Var.K1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    cn2 cn2Var = new cn2(context2, pf8Var.G1);
                    cn2Var.F0(pf8Var.A1.a, 2);
                    cn2Var.r1 = new qx(pf8Var, bitmap, b);
                    cn2Var.q1 = new e06(pf8Var, (byte) 1);
                    cn2Var.show();
                    break;
                }
                break;
            case 6:
                p76 p76Var = (p76) this.b;
                nx0 nx0Var3 = (nx0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (p76Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", p76Var.b));
                        if (nx0Var3 == null || (ex0Var = nx0Var3.c) == null) {
                            e31.j(eVar2).j();
                        } else {
                            new e31(ex0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
                break;
            case 7:
                ol6 ol6Var = (ol6) this.b;
                jw5 jw5Var = (jw5) this.c;
                ke7 ke7Var = (ke7) this.d;
                ol6Var.getClass();
                jw5Var.v();
                int i = ke7Var.a;
                if (ol6Var.c.getCurrentPosition() == ol6Var.w && (gk3Var = ol6Var.N) != null) {
                    gk3Var.P4(i);
                    break;
                } else {
                    if (ol6Var.N == null) {
                        ol6Var.s0(null);
                    }
                    ol6Var.M = Integer.valueOf(i);
                    ol6Var.t0(ol6Var.w ? 1 : 0, true);
                    ol6Var.c.F(ol6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                v77 v77Var = (v77) this.b;
                a87 a87Var = (a87) this.c;
                a87 a87Var2 = (a87) this.d;
                b87 b87Var = v77Var.d0;
                e77 e77Var = b87Var.d;
                boolean z = e77Var.l;
                boolean z2 = !z;
                e77Var.l = z2;
                if (z) {
                    if (b87Var.y) {
                        e77Var.k = false;
                    }
                    b87Var.y = false;
                } else if (!e77Var.k) {
                    e77Var.k = true;
                    b87Var.y = true;
                }
                a87Var.a(z2, true);
                a87Var2.a(e77Var.k, true);
                v77Var.i();
                v77Var.l(true);
                break;
            case 9:
                j97 j97Var = (j97) this.b;
                jj.Q((Context) this.c, j97Var.w1, new fp6(j97Var, b3), (trb) this.d, 0).p1();
                break;
            case 10:
                nx0[] nx0VarArr = (nx0[]) this.b;
                ngc ngcVar = (ngc) this.c;
                String str = (String) this.d;
                nx0 nx0Var4 = nx0VarArr[0];
                if (nx0Var4 != null) {
                    nx0Var4.dismiss();
                    nx0VarArr[0] = null;
                    ngcVar.a(str);
                    break;
                }
                break;
            case 11:
                d51 d51Var = (d51) this.b;
                nx0[] nx0VarArr2 = (nx0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!d51Var.R && (nx0Var = nx0VarArr2[0]) != null) {
                    nx0Var.dismiss();
                    nx0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                ueb uebVar = (ueb) this.b;
                Context context3 = (Context) this.c;
                fa8 fa8Var = (fa8) this.d;
                if (!uebVar.r1) {
                    Runnable runnable3 = uebVar.A1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    cn2 cn2Var2 = new cn2(context3, uebVar.w1);
                    uebVar.J1 = cn2Var2;
                    cn2Var2.F0(uebVar.q1.a, 2);
                    cn2Var2.r1 = new qx((sqa) uebVar, (Object) fa8Var, (byte) 7);
                    cn2Var2.q1 = new cc0(uebVar, fa8Var, b2);
                    cn2Var2.show();
                    break;
                }
                break;
            case 13:
                o98 o98Var = (o98) this.b;
                sdb sdbVar = (sdb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                t98 t98Var = o98Var.x;
                t98Var.x0(sdbVar, storyItem);
                o98 o98Var2 = t98Var.j1;
                if (o98Var2 != null) {
                    o98Var2.a();
                    break;
                }
                break;
            case 14:
                o98 o98Var3 = (o98) this.b;
                a8 a8Var = (a8) this.c;
                jgb jgbVar = (jgb) this.d;
                a8Var.performHapticFeedback(3);
                e31 Y = e31.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, hl.O2(xd6.M0(2131745653, null), -1, 0, new i58(o98Var3, jgbVar, b), null)).j();
                    break;
                }
                break;
            case 15:
                ((ba8) this.b).F0((TLRPC.ChatFull) this.c, (te5) this.d);
                break;
            case 16:
                tg8 tg8Var = (tg8) this.b;
                Context context4 = (Context) this.c;
                trb trbVar3 = (trb) this.d;
                kv4 kv4Var = tg8Var.h;
                if (kv4Var == null) {
                    kv4 kv4Var2 = new kv4(context4, trbVar3, xd6.M0(2131743254, null), tg8Var.f);
                    tg8Var.h = kv4Var2;
                    kv4Var2.n(new a68(tg8Var, (byte) 22));
                    kv4Var = tg8Var.h;
                    kv4Var.p1 = tg8Var.n;
                }
                kv4Var.show();
                break;
            case 17:
                px8 px8Var = (px8) this.b;
                jw5 jw5Var2 = (jw5) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                jw5Var2.v();
                wja wjaVar = px8Var.a;
                ix8 ix8Var = new ix8(px8Var, savedStarGift, b5);
                HashMap hashMap = tx8.V;
                wjaVar.h(ix8Var, null);
                break;
            case 18:
                m1c m1cVar = (m1c) this.b;
                aq9 aq9Var = (aq9) this.c;
                bj9 bj9Var = (bj9) this.d;
                m1cVar.a();
                aq9Var.C(bj9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                m8 m8Var = (m8) this.c;
                zw9 zw9Var = (zw9) this.d;
                m8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(zw9Var.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.d0();
                break;
            case 20:
                ((t6a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                d7a d7aVar = (d7a) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                jw5 jw5Var3 = (jw5) this.d;
                qu0 qu0Var = new qu0(d7aVar, b3);
                r7a r7aVar = d7aVar.b;
                new xy3(qu0Var, r7aVar.getContext(), r7aVar.s, arrayList).show();
                jw5Var3.v();
                break;
            case 22:
                q0b q0bVar = (q0b) this.b;
                final nx0 nx0Var5 = (nx0) this.c;
                final d51 d51Var2 = (d51) this.d;
                nx0Var5.c0 = false;
                d51Var2.setLoading(true);
                q0bVar.a(new ngc() { // from class: f1b
                    @Override // ngc
                    public final void a(Object obj) {
                        byte b6 = b4;
                        final d51 d51Var3 = d51Var2;
                        final nx0 nx0Var6 = nx0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    hl.e3(new Runnable() { // from class: h1b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            d51 d51Var4 = d51Var3;
                                            nx0 nx0Var7 = nx0Var6;
                                            switch (b8) {
                                                case 0:
                                                    nx0Var7.c0 = false;
                                                    d51Var4.setLoading(false);
                                                    break;
                                                default:
                                                    nx0Var7.c0 = false;
                                                    d51Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    nx0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b8 = 1;
                                    hl.e3(new Runnable() { // from class: h1b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            d51 d51Var4 = d51Var3;
                                            nx0 nx0Var7 = nx0Var6;
                                            switch (b82) {
                                                case 0:
                                                    nx0Var7.c0 = false;
                                                    d51Var4.setLoading(false);
                                                    break;
                                                default:
                                                    nx0Var7.c0 = false;
                                                    d51Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    nx0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                n0b n0bVar = (n0b) this.b;
                final nx0 nx0Var6 = (nx0) this.c;
                final d51 d51Var3 = (d51) this.d;
                nx0Var6.c0 = false;
                d51Var3.setLoading(true);
                n0bVar.a(new ngc() { // from class: f1b
                    @Override // ngc
                    public final void a(Object obj) {
                        byte b6 = b5;
                        final d51 d51Var32 = d51Var3;
                        final nx0 nx0Var62 = nx0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    hl.e3(new Runnable() { // from class: h1b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b7;
                                            d51 d51Var4 = d51Var32;
                                            nx0 nx0Var7 = nx0Var62;
                                            switch (b82) {
                                                case 0:
                                                    nx0Var7.c0 = false;
                                                    d51Var4.setLoading(false);
                                                    break;
                                                default:
                                                    nx0Var7.c0 = false;
                                                    d51Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    nx0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b8 = 1;
                                    hl.e3(new Runnable() { // from class: h1b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            d51 d51Var4 = d51Var32;
                                            nx0 nx0Var7 = nx0Var62;
                                            switch (b82) {
                                                case 0:
                                                    nx0Var7.c0 = false;
                                                    d51Var4.setLoading(false);
                                                    break;
                                                default:
                                                    nx0Var7.c0 = false;
                                                    d51Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    nx0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                m7c m7cVar = (m7c) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                ud6 ud6Var = (ud6) this.d;
                p7c p7cVar = m7cVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = p7cVar.u1;
                o7c o7cVar = p7cVar.H1;
                if (!TextUtils.equals(str2, ud6Var.f)) {
                    View view2 = o7cVar.d;
                    if (view2 == p7cVar.y1 || view2 == p7cVar.s1) {
                        p7cVar.v1 = p7cVar.u1;
                    }
                    k7c k7cVar = m7cVar.e;
                    String str3 = ud6Var.f;
                    p7cVar.u1 = str3;
                    k7cVar.setText(p7c.F0(p7c.K0(str3, null, null)));
                    o7cVar.D(p7cVar.q1 != null ? p7cVar.r1 : p7cVar.x1);
                    p7c.P0(p7cVar.u1);
                    p7cVar.T0();
                    break;
                }
                break;
            case 25:
                cs1 cs1Var = (cs1) this.b;
                y8c y8cVar = (y8c) this.c;
                m8 m8Var2 = (m8) this.d;
                long j = cs1Var.b;
                y8cVar.J(j, true, false);
                TLRPC.Chat M0 = ef7.s1(cs1Var.a).M0(Long.valueOf(-j));
                e31.b0(cs1Var.c).K(R.raw.msg_translate, hl.T2(M0 != null ? gd2.V(M0) ? xd6.M0(2131743597, null) : xd6.M0(2131743595, null) : xd6.M0(2131743596, null)), xd6.M0(2131743532, null), new pcb((Object) cs1Var, (Object) y8cVar, (byte) 29)).j();
                m8Var2.d(true);
                break;
            case 26:
                ((zuc) this.b).x0((Context) this.c, (kpa) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                jw5 jw5Var4 = (jw5) this.d;
                d53 d53Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(d53Var.f, str4)) {
                    d53Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", d53Var.g()).apply();
                    } catch (Exception e2) {
                        ed4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    d53Var.b.W();
                }
                jw5Var4.v();
                break;
            default:
                rxc rxcVar = (rxc) this.b;
                id[] idVarArr = (id[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                idVarArr[0].dismiss();
                hl.g(rxcVar.s);
                runnable5.run();
                break;
        }
    }
}
