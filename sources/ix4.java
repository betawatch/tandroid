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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ix4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ex0 ex0Var;
        dk3 dk3Var;
        nx0 nx0Var;
        byte b = 3;
        byte b2 = 11;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                lx4 lx4Var = (lx4) this.b;
                Context context = (Context) this.c;
                kqb kqbVar = (kqb) this.d;
                if (lx4Var.A1.a == oj.a) {
                    new s1b(context, kqbVar).show();
                    break;
                }
                break;
            case 1:
                vy4 vy4Var = (vy4) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                af9 af9Var = (af9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    gv5 I = gv5.I(frameLayout, vy4Var.J0, af9Var);
                    af9Var.b(I, new dy4(Q, b4), new of4(vy4Var, af9Var, I, b2));
                    break;
                }
                break;
            case 2:
                yy4 yy4Var = (yy4) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                yy4Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = sc6.M0(2131749324, null);
                alertDialog$Builder.a.U = gl.T2(sc6.M0(2131749325, null));
                alertDialog$Builder.j(sc6.M0(2131749326, null), new ou3(yy4Var, (byte) 29));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                dm7 dm7Var = (dm7) this.c;
                kqb kqbVar2 = (kqb) this.d;
                if (gl.g(jSONObject.optString("text"))) {
                    new e31(dm7Var.F, kqbVar2).i(sc6.M0(2131742632, null)).j();
                    break;
                }
                break;
            case 4:
                z68 z68Var = (z68) this.b;
                long[] jArr = (long[]) this.c;
                nx0 nx0Var2 = (nx0) this.d;
                z68Var.a(Long.valueOf(jArr[0]));
                nx0Var2.dismiss();
                break;
            case 5:
                he8 he8Var = (he8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!he8Var.v1) {
                    Runnable runnable = he8Var.E1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    bn2 bn2Var = new bn2(context2, he8Var.A1);
                    bn2Var.F0(he8Var.u1.a, 2);
                    bn2Var.r1 = new qx((kpa) he8Var, (Object) bitmap, (byte) 6);
                    bn2Var.q1 = new bz5(he8Var, (byte) 1);
                    bn2Var.show();
                    break;
                }
                break;
            case 6:
                l66 l66Var = (l66) this.b;
                nx0 nx0Var3 = (nx0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (l66Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", l66Var.b));
                        if (nx0Var3 == null || (ex0Var = nx0Var3.c) == null) {
                            e31.j(eVar2).j();
                        } else {
                            new e31(ex0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
                break;
            case 7:
                kk6 kk6Var = (kk6) this.b;
                gv5 gv5Var = (gv5) this.c;
                id7 id7Var = (id7) this.d;
                kk6Var.getClass();
                gv5Var.v();
                int i = id7Var.a;
                if (kk6Var.c.getCurrentPosition() == kk6Var.w && (dk3Var = kk6Var.N) != null) {
                    dk3Var.P4(i);
                    break;
                } else {
                    if (kk6Var.N == null) {
                        kk6Var.r0(null);
                    }
                    kk6Var.M = Integer.valueOf(i);
                    kk6Var.s0(kk6Var.w ? 1 : 0, true);
                    kk6Var.c.F(kk6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                t67 t67Var = (t67) this.b;
                y67 y67Var = (y67) this.c;
                y67 y67Var2 = (y67) this.d;
                z67 z67Var = t67Var.d0;
                c67 c67Var = z67Var.d;
                boolean z = c67Var.l;
                boolean z2 = !z;
                c67Var.l = z2;
                if (z) {
                    if (z67Var.y) {
                        c67Var.k = false;
                    }
                    z67Var.y = false;
                } else if (!c67Var.k) {
                    c67Var.k = true;
                    z67Var.y = true;
                }
                y67Var.a(z2, true);
                y67Var2.a(c67Var.k, true);
                t67Var.i();
                t67Var.l(true);
                break;
            case 9:
                h87 h87Var = (h87) this.b;
                ij.Q((Context) this.c, h87Var.w1, new gn6(h87Var, (byte) 12), (kqb) this.d, 0).o1();
                break;
            case 10:
                nx0[] nx0VarArr = (nx0[]) this.b;
                gfc gfcVar = (gfc) this.c;
                String str = (String) this.d;
                nx0 nx0Var4 = nx0VarArr[0];
                if (nx0Var4 != null) {
                    nx0Var4.dismiss();
                    nx0VarArr[0] = null;
                    gfcVar.a(str);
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
                ndb ndbVar = (ndb) this.b;
                Context context3 = (Context) this.c;
                y88 y88Var = (y88) this.d;
                if (!ndbVar.l1) {
                    Runnable runnable3 = ndbVar.u1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    bn2 bn2Var2 = new bn2(context3, ndbVar.q1);
                    ndbVar.D1 = bn2Var2;
                    bn2Var2.F0(ndbVar.k1.a, 2);
                    bn2Var2.r1 = new qx((kpa) ndbVar, (Object) y88Var, (byte) 7);
                    bn2Var2.q1 = new cc0(ndbVar, y88Var, b);
                    bn2Var2.show();
                    break;
                }
                break;
            case 13:
                h88 h88Var = (h88) this.b;
                mcb mcbVar = (mcb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                m88 m88Var = h88Var.x;
                m88Var.x0(mcbVar, storyItem);
                h88 h88Var2 = m88Var.d1;
                if (h88Var2 != null) {
                    h88Var2.a();
                    break;
                }
                break;
            case 14:
                h88 h88Var3 = (h88) this.b;
                a8 a8Var = (a8) this.c;
                cfb cfbVar = (cfb) this.d;
                a8Var.performHapticFeedback(3);
                e31 Y = e31.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, gl.O2(sc6.M0(2131745653, null), -1, 0, new b48(h88Var3, cfbVar, (byte) 5), null)).j();
                    break;
                }
                break;
            case 15:
                ((u88) this.b).F0((TLRPC.ChatFull) this.c, (pd5) this.d);
                break;
            case 16:
                lf8 lf8Var = (lf8) this.b;
                Context context4 = (Context) this.c;
                kqb kqbVar3 = (kqb) this.d;
                xu4 xu4Var = lf8Var.h;
                if (xu4Var == null) {
                    xu4 xu4Var2 = new xu4(context4, kqbVar3, sc6.M0(2131743254, null), lf8Var.f);
                    lf8Var.h = xu4Var2;
                    xu4Var2.n(new h58(lf8Var, (byte) 21));
                    xu4Var = lf8Var.h;
                    xu4Var.p1 = lf8Var.n;
                }
                xu4Var.show();
                break;
            case 17:
                gw8 gw8Var = (gw8) this.b;
                gv5 gv5Var2 = (gv5) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                gv5Var2.v();
                pia piaVar = gw8Var.a;
                zv8 zv8Var = new zv8(gw8Var, savedStarGift, b4);
                HashMap hashMap = kw8.V;
                piaVar.h(zv8Var, null);
                break;
            case 18:
                gr2 gr2Var = (gr2) this.b;
                so9 so9Var = (so9) this.c;
                uh9 uh9Var = (uh9) this.d;
                gr2Var.n();
                so9Var.C(uh9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                m8 m8Var = (m8) this.c;
                rv9 rv9Var = (rv9) this.d;
                m8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(rv9Var.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.c0();
                break;
            case 20:
                ((m5a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                w5a w5aVar = (w5a) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                gv5 gv5Var3 = (gv5) this.d;
                qu0 qu0Var = new qu0(w5aVar, b2);
                k6a k6aVar = w5aVar.b;
                new uy3(qu0Var, k6aVar.getContext(), k6aVar.s, arrayList).show();
                gv5Var3.v();
                break;
            case 22:
                jza jzaVar = (jza) this.b;
                final nx0 nx0Var5 = (nx0) this.c;
                final d51 d51Var2 = (d51) this.d;
                nx0Var5.c0 = false;
                d51Var2.setLoading(true);
                jzaVar.a(new gfc() { // from class: xza
                    @Override // gfc
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final d51 d51Var3 = d51Var2;
                        final nx0 nx0Var6 = nx0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    gl.e3(new Runnable() { // from class: zza
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            d51 d51Var4 = d51Var3;
                                            nx0 nx0Var7 = nx0Var6;
                                            switch (b7) {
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
                                    final byte b7 = 1;
                                    gl.e3(new Runnable() { // from class: zza
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            d51 d51Var4 = d51Var3;
                                            nx0 nx0Var7 = nx0Var6;
                                            switch (b72) {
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
                gza gzaVar = (gza) this.b;
                final nx0 nx0Var6 = (nx0) this.c;
                final d51 d51Var3 = (d51) this.d;
                nx0Var6.c0 = false;
                d51Var3.setLoading(true);
                gzaVar.a(new gfc() { // from class: xza
                    @Override // gfc
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final d51 d51Var32 = d51Var3;
                        final nx0 nx0Var62 = nx0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    gl.e3(new Runnable() { // from class: zza
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            d51 d51Var4 = d51Var32;
                                            nx0 nx0Var7 = nx0Var62;
                                            switch (b72) {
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
                                    final byte b7 = 1;
                                    gl.e3(new Runnable() { // from class: zza
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            d51 d51Var4 = d51Var32;
                                            nx0 nx0Var7 = nx0Var62;
                                            switch (b72) {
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
                f6c f6cVar = (f6c) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                qc6 qc6Var = (qc6) this.d;
                i6c i6cVar = f6cVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = i6cVar.u1;
                h6c h6cVar = i6cVar.H1;
                if (!TextUtils.equals(str2, qc6Var.f)) {
                    View view2 = h6cVar.d;
                    if (view2 == i6cVar.y1 || view2 == i6cVar.s1) {
                        i6cVar.v1 = i6cVar.u1;
                    }
                    d6c d6cVar = f6cVar.e;
                    String str3 = qc6Var.f;
                    i6cVar.u1 = str3;
                    d6cVar.setText(i6c.F0(i6c.K0(str3, null, null)));
                    h6cVar.D(i6cVar.q1 != null ? i6cVar.r1 : i6cVar.x1);
                    i6c.P0(i6cVar.u1);
                    i6cVar.T0();
                    break;
                }
                break;
            case 25:
                cs1 cs1Var = (cs1) this.b;
                r7c r7cVar = (r7c) this.c;
                m8 m8Var2 = (m8) this.d;
                long j = cs1Var.b;
                r7cVar.J(j, true, false);
                TLRPC.Chat M0 = ce7.s1(cs1Var.a).M0(Long.valueOf(-j));
                e31.b0(cs1Var.c).K(R.raw.msg_translate, gl.T2(M0 != null ? fd2.V(M0) ? sc6.M0(2131743597, null) : sc6.M0(2131743595, null) : sc6.M0(2131743596, null)), sc6.M0(2131743532, null), new pbb((Object) cs1Var, (Object) r7cVar, (byte) 28)).j();
                m8Var2.d(true);
                break;
            case 26:
                ((otc) this.b).x0((Context) this.c, (doa) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                gv5 gv5Var4 = (gv5) this.d;
                b53 b53Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(b53Var.f, str4)) {
                    b53Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", b53Var.g()).apply();
                    } catch (Exception e2) {
                        yc4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    b53Var.b.T();
                }
                gv5Var4.v();
                break;
            default:
                gwc gwcVar = (gwc) this.b;
                hd[] hdVarArr = (hd[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                hdVarArr[0].dismiss();
                gl.g(gwcVar.s);
                runnable5.run();
                break;
        }
    }
}
