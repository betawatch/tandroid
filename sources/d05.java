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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d05 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ d05(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        cy0 cy0Var;
        rl3 rl3Var;
        ly0 ly0Var;
        byte b = 3;
        byte b2 = 29;
        byte b3 = 11;
        final byte b4 = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                g05 g05Var = (g05) this.b;
                Context context = (Context) this.c;
                hvb hvbVar = (hvb) this.d;
                if (g05Var.w1.a == xj.a) {
                    new i6b(context, hvbVar).show();
                    break;
                }
                break;
            case 1:
                q15 q15Var = (q15) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                hj9 hj9Var = (hj9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    ny5 I = ny5.I(frameLayout, q15Var.H0, hj9Var);
                    hj9Var.b(I, new y05(Q, b5), new ai4((Object) q15Var, (Object) hj9Var, (Object) I, (byte) 10));
                    break;
                }
                break;
            case 2:
                t15 t15Var = (t15) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                t15Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = ag6.M0(2131749324, null);
                alertDialog$Builder.a.U = pl.U2(ag6.M0(2131749325, null));
                alertDialog$Builder.j(ag6.M0(2131749326, null), new kw3(t15Var, b2));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                gp7 gp7Var = (gp7) this.c;
                hvb hvbVar2 = (hvb) this.d;
                if (pl.g(jSONObject.optString("text"))) {
                    new c41(gp7Var.E, hvbVar2).i(ag6.M0(2131742581, null)).j();
                    break;
                }
                break;
            case 4:
                jb8 jb8Var = (jb8) this.b;
                long[] jArr = (long[]) this.c;
                ly0 ly0Var2 = (ly0) this.d;
                jb8Var.a(Long.valueOf(jArr[0]));
                ly0Var2.dismiss();
                break;
            case 5:
                ri8 ri8Var = (ri8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!ri8Var.F1) {
                    Runnable runnable = ri8Var.O1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    ko2 ko2Var = new ko2(context2, ri8Var.K1);
                    ko2Var.z0(ri8Var.E1.a, 2);
                    ko2Var.n1 = new ey((cua) ri8Var, (Object) bitmap, (byte) 6);
                    ko2Var.m1 = new g26(ri8Var, (byte) 1);
                    ko2Var.show();
                    break;
                }
                break;
            case 6:
                r96 r96Var = (r96) this.b;
                ly0 ly0Var3 = (ly0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (r96Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", r96Var.b));
                        if (ly0Var3 == null || (cy0Var = ly0Var3.c) == null) {
                            c41.j(eVar2).j();
                        } else {
                            new c41(cy0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
                break;
            case 7:
                qn6 qn6Var = (qn6) this.b;
                ny5 ny5Var = (ny5) this.c;
                qg7 qg7Var = (qg7) this.d;
                qn6Var.getClass();
                ny5Var.v();
                int i = qg7Var.a;
                if (qn6Var.c.getCurrentPosition() == qn6Var.w && (rl3Var = qn6Var.N) != null) {
                    rl3Var.Q4(i);
                    break;
                } else {
                    if (qn6Var.N == null) {
                        qn6Var.t0(null);
                    }
                    qn6Var.M = Integer.valueOf(i);
                    qn6Var.u0(qn6Var.w ? 1 : 0, true);
                    qn6Var.c.D(qn6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                aa7 aa7Var = (aa7) this.b;
                fa7 fa7Var = (fa7) this.c;
                fa7 fa7Var2 = (fa7) this.d;
                ga7 ga7Var = aa7Var.d0;
                i97 i97Var = ga7Var.d;
                boolean z = i97Var.l;
                boolean z2 = !z;
                i97Var.l = z2;
                if (z) {
                    if (ga7Var.y) {
                        i97Var.k = false;
                    }
                    ga7Var.y = false;
                } else if (!i97Var.k) {
                    i97Var.k = true;
                    ga7Var.y = true;
                }
                fa7Var.a(z2, true);
                fa7Var2.a(i97Var.k, true);
                aa7Var.i();
                aa7Var.l(true);
                break;
            case 9:
                pb7 pb7Var = (pb7) this.b;
                rj.Q((Context) this.c, pb7Var.s1, new mq6(pb7Var, (byte) 12), (hvb) this.d, 0).W0();
                break;
            case 10:
                ly0[] ly0VarArr = (ly0[]) this.b;
                fkc fkcVar = (fkc) this.c;
                String str = (String) this.d;
                ly0 ly0Var4 = ly0VarArr[0];
                if (ly0Var4 != null) {
                    ly0Var4.dismiss();
                    ly0VarArr[0] = null;
                    fkcVar.a(str);
                    break;
                }
                break;
            case 11:
                b61 b61Var = (b61) this.b;
                ly0[] ly0VarArr2 = (ly0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!b61Var.R && (ly0Var = ly0VarArr2[0]) != null) {
                    ly0Var.dismiss();
                    ly0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                fib fibVar = (fib) this.b;
                Context context3 = (Context) this.c;
                id8 id8Var = (id8) this.d;
                if (!fibVar.v1) {
                    Runnable runnable3 = fibVar.E1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    ko2 ko2Var2 = new ko2(context3, fibVar.A1);
                    fibVar.N1 = ko2Var2;
                    ko2Var2.z0(fibVar.u1.a, 2);
                    ko2Var2.n1 = new ey((cua) fibVar, (Object) id8Var, (byte) 7);
                    ko2Var2.m1 = new ad0(fibVar, id8Var, b);
                    ko2Var2.show();
                    break;
                }
                break;
            case 13:
                rc8 rc8Var = (rc8) this.b;
                dhb dhbVar = (dhb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                wc8 wc8Var = rc8Var.x;
                wc8Var.z0(dhbVar, storyItem);
                rc8 rc8Var2 = wc8Var.n1;
                if (rc8Var2 != null) {
                    rc8Var2.a();
                    break;
                }
                break;
            case 14:
                rc8 rc8Var3 = (rc8) this.b;
                b8 b8Var = (b8) this.c;
                ujb ujbVar = (ujb) this.d;
                b8Var.performHapticFeedback(3);
                c41 Y = c41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, pl.P2(ag6.M0(2131745605, null), -1, 0, new s38(rc8Var3, ujbVar, (byte) 16), null)).j();
                    break;
                }
                break;
            case 15:
                ((ed8) this.b).z0((TLRPC.ChatFull) this.c, (ug5) this.d);
                break;
            case 16:
                wj8 wj8Var = (wj8) this.b;
                Context context4 = (Context) this.c;
                hvb hvbVar3 = (hvb) this.d;
                kx4 kx4Var = wj8Var.h;
                if (kx4Var == null) {
                    kx4 kx4Var2 = new kx4(context4, hvbVar3, ag6.M0(2131743203, null), wj8Var.f);
                    wj8Var.h = kx4Var2;
                    kx4Var2.n(new s58(wj8Var, b2));
                    kx4Var = wj8Var.h;
                    kx4Var.l1 = wj8Var.n;
                }
                kx4Var.show();
                break;
            case 17:
                s09 s09Var = (s09) this.b;
                ny5 ny5Var2 = (ny5) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                ny5Var2.v();
                ana anaVar = s09Var.a;
                n09 n09Var = new n09(s09Var, savedStarGift, b5);
                HashMap hashMap = w09.W;
                anaVar.i(n09Var, null);
                break;
            case 18:
                c5c c5cVar = (c5c) this.b;
                zs9 zs9Var = (zs9) this.c;
                bm9 bm9Var = (bm9) this.d;
                c5cVar.a();
                zs9Var.C(bm9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                n8 n8Var = (n8) this.c;
                zz9 zz9Var = (zz9) this.d;
                n8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(zz9Var.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                break;
            case 20:
                ((t9a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                daa daaVar = (daa) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ny5 ny5Var3 = (ny5) this.d;
                pv0 pv0Var = new pv0(daaVar, b3);
                raa raaVar = daaVar.b;
                new p04(pv0Var, raaVar.getContext(), raaVar.s, arrayList).show();
                ny5Var3.v();
                break;
            case 22:
                b4b b4bVar = (b4b) this.b;
                final ly0 ly0Var5 = (ly0) this.c;
                final b61 b61Var2 = (b61) this.d;
                ly0Var5.b0 = false;
                b61Var2.setLoading(true);
                b4bVar.a(new fkc() { // from class: p4b
                    @Override // fkc
                    public final void a(Object obj) {
                        byte b6 = b4;
                        final b61 b61Var3 = b61Var2;
                        final ly0 ly0Var6 = ly0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    pl.f3(new Runnable() { // from class: r4b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            b61 b61Var4 = b61Var3;
                                            ly0 ly0Var7 = ly0Var6;
                                            switch (b8) {
                                                case 0:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ly0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b8 = 1;
                                    pl.f3(new Runnable() { // from class: r4b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            b61 b61Var4 = b61Var3;
                                            ly0 ly0Var7 = ly0Var6;
                                            switch (b82) {
                                                case 0:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ly0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                z3b z3bVar = (z3b) this.b;
                final ly0 ly0Var6 = (ly0) this.c;
                final b61 b61Var3 = (b61) this.d;
                ly0Var6.b0 = false;
                b61Var3.setLoading(true);
                z3bVar.a(new fkc() { // from class: p4b
                    @Override // fkc
                    public final void a(Object obj) {
                        byte b6 = b5;
                        final b61 b61Var32 = b61Var3;
                        final ly0 ly0Var62 = ly0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    pl.f3(new Runnable() { // from class: r4b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b7;
                                            b61 b61Var4 = b61Var32;
                                            ly0 ly0Var7 = ly0Var62;
                                            switch (b82) {
                                                case 0:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ly0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b8 = 1;
                                    pl.f3(new Runnable() { // from class: r4b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            b61 b61Var4 = b61Var32;
                                            ly0 ly0Var7 = ly0Var62;
                                            switch (b82) {
                                                case 0:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    ly0Var7.b0 = false;
                                                    b61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    ly0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                abc abcVar = (abc) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                xf6 xf6Var = (xf6) this.d;
                dbc dbcVar = abcVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = dbcVar.q1;
                cbc cbcVar = dbcVar.D1;
                if (!TextUtils.equals(str2, xf6Var.f)) {
                    View view2 = cbcVar.d;
                    if (view2 == dbcVar.u1 || view2 == dbcVar.o1) {
                        dbcVar.r1 = dbcVar.q1;
                    }
                    yac yacVar = abcVar.e;
                    String str3 = xf6Var.f;
                    dbcVar.q1 = str3;
                    yacVar.setText(dbc.A0(dbc.F0(str3, null, null)));
                    cbcVar.D(dbcVar.m1 != null ? dbcVar.n1 : dbcVar.t1);
                    dbc.K0(dbcVar.q1);
                    dbcVar.O0();
                    break;
                }
                break;
            case 25:
                at1 at1Var = (at1) this.b;
                ncc nccVar = (ncc) this.c;
                n8 n8Var2 = (n8) this.d;
                long j = at1Var.b;
                nccVar.K(j, true, false);
                TLRPC.Chat M0 = kh7.s1(at1Var.a).M0(Long.valueOf(-j));
                c41.b0(at1Var.c).K(R.raw.msg_translate, pl.U2(M0 != null ? ne2.V(M0) ? ag6.M0(2131743546, null) : ag6.M0(2131743544, null) : ag6.M0(2131743545, null)), ag6.M0(2131743481, null), new q0c(at1Var, nccVar, b3)).j();
                n8Var2.d(true);
                break;
            case 26:
                ((pyc) this.b).y0((Context) this.c, (usa) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                ny5 ny5Var4 = (ny5) this.d;
                r63 r63Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(r63Var.f, str4)) {
                    r63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", r63Var.g()).apply();
                    } catch (Exception e2) {
                        ef4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    r63Var.b.W();
                }
                ny5Var4.v();
                break;
            default:
                g1d g1dVar = (g1d) this.b;
                qd[] qdVarArr = (qd[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                qdVarArr[0].dismiss();
                pl.g(g1dVar.s);
                runnable5.run();
                break;
        }
    }
}
