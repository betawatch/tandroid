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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tx4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        my0 my0Var;
        om3 om3Var;
        vy0 vy0Var;
        byte b = 3;
        byte b2 = 12;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                ux4 ux4Var = (ux4) this.b;
                tu6 tu6Var = (tu6) this.c;
                wx4 wx4Var = (wx4) this.d;
                ay4 ay4Var = ux4Var.c;
                ArrayList arrayList = ay4Var.k0;
                if (arrayList.contains(tu6Var)) {
                    arrayList.remove(tu6Var);
                } else if (arrayList.size() + 1 > ay4Var.S) {
                    int i = -ay4Var.O;
                    ay4Var.O = i;
                    bm.D3(i, wx4Var, null);
                    gy0.E.a();
                    break;
                } else {
                    arrayList.add(tu6Var);
                }
                bm.Y3(ay4Var.d);
                ay4Var.k();
                break;
            case 1:
                g25 g25Var = (g25) this.b;
                Context context = (Context) this.c;
                yxb yxbVar = (yxb) this.d;
                if (g25Var.w1.a == jk.a) {
                    new z8b(context, yxbVar).show();
                    break;
                }
                break;
            case 2:
                p35 p35Var = (p35) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ml9 ml9Var = (ml9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    s06 I = s06.I(frameLayout, p35Var.H0, ml9Var);
                    x25 x25Var = new x25(Q, b4);
                    long j = ml9Var.r + ml9Var.s;
                    i49 i49Var = new i49(x25Var, (byte) 17);
                    dk9 dk9Var = new dk9(ml9Var, x25Var, (byte) 10);
                    if (ml9Var.n > 0 && j > 0) {
                        String M0 = hi6.M0(2131750238, null);
                        String E = hi6.E(ml9Var.n, ' ');
                        int i2 = cyb.z8;
                        int i3 = cyb.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i2, i3, i49Var);
                        I.a(R.drawable.menu_gram_24, null, hi6.M0(2131750239, null), ik.j(j, jk.b).o(2).d(), i2, i3, dk9Var);
                        u45 u45Var = p35Var.A2;
                        if (u45Var == null) {
                            p35Var.N();
                            u45Var = new u45(p35Var.X0, q4e.l(p35Var.H0), p35Var.H0, bm.M(6.0f));
                            p35Var.A2 = u45Var;
                        }
                        if (!u45Var.d(ml9Var, ml9Var.getContent(), p35Var.N(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        i49Var.run();
                        break;
                    } else {
                        dk9Var.run();
                        break;
                    }
                }
                break;
            case 3:
                s35 s35Var = (s35) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                s35Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = hi6.M0(2131749299, null);
                alertDialog$Builder.a.U = bm.V2(hi6.M0(2131749300, null));
                alertDialog$Builder.j(hi6.M0(2131749301, null), new gx3(s35Var, (byte) 29));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 4:
                JSONObject jSONObject = (JSONObject) this.b;
                gr7 gr7Var = (gr7) this.c;
                yxb yxbVar2 = (yxb) this.d;
                if (bm.g(jSONObject.optString("text"))) {
                    new m41(gr7Var.E, yxbVar2).i(hi6.M0(2131742542, null)).j();
                    break;
                }
                break;
            case 5:
                rd8 rd8Var = (rd8) this.b;
                long[] jArr = (long[]) this.c;
                vy0 vy0Var2 = (vy0) this.d;
                rd8Var.a(Long.valueOf(jArr[0]));
                vy0Var2.dismiss();
                break;
            case 6:
                yk8 yk8Var = (yk8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!yk8Var.m1) {
                    Runnable runnable = yk8Var.v1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    fp2 fp2Var = new fp2(context2, yk8Var.r1);
                    fp2Var.z0(yk8Var.l1.a, 2);
                    fp2Var.n1 = new oy((nwa) yk8Var, (Object) bitmap, (byte) 6);
                    fp2Var.m1 = new m46(yk8Var, (byte) 1);
                    fp2Var.show();
                    break;
                }
                break;
            case 7:
                zb6 zb6Var = (zb6) this.b;
                vy0 vy0Var3 = (vy0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (zb6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zb6Var.b));
                        if (vy0Var3 == null || (my0Var = vy0Var3.c) == null) {
                            m41.j(eVar2).j();
                        } else {
                            new m41(my0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 8:
                yp6 yp6Var = (yp6) this.b;
                s06 s06Var = (s06) this.c;
                qi7 qi7Var = (qi7) this.d;
                yp6Var.getClass();
                s06Var.v();
                int i4 = qi7Var.a;
                if (yp6Var.c.getCurrentPosition() == yp6Var.w && (om3Var = yp6Var.N) != null) {
                    om3Var.R4(i4);
                    break;
                } else {
                    if (yp6Var.N == null) {
                        yp6Var.u0(null);
                    }
                    yp6Var.M = Integer.valueOf(i4);
                    yp6Var.v0(yp6Var.w ? 1 : 0, true);
                    yp6Var.c.E(yp6Var.w ? 1 : 0);
                    break;
                }
            case 9:
                wb7 wb7Var = (wb7) this.b;
                bc7 bc7Var = (bc7) this.c;
                bc7 bc7Var2 = (bc7) this.d;
                cc7 cc7Var = wb7Var.d0;
                eb7 eb7Var = cc7Var.d;
                boolean z = eb7Var.l;
                boolean z2 = !z;
                eb7Var.l = z2;
                if (z) {
                    if (cc7Var.y) {
                        eb7Var.k = false;
                    }
                    cc7Var.y = false;
                } else if (!eb7Var.k) {
                    eb7Var.k = true;
                    cc7Var.y = true;
                }
                bc7Var.a(z2, true);
                bc7Var2.a(eb7Var.k, true);
                wb7Var.i();
                wb7Var.l(true);
                break;
            case 10:
                od7 od7Var = (od7) this.b;
                dk.Q((Context) this.c, od7Var.s1, new ts6(od7Var, b2), (yxb) this.d, 0).O2();
                break;
            case 11:
                vy0[] vy0VarArr = (vy0[]) this.b;
                xmc xmcVar = (xmc) this.c;
                String str = (String) this.d;
                vy0 vy0Var4 = vy0VarArr[0];
                if (vy0Var4 != null) {
                    vy0Var4.dismiss();
                    vy0VarArr[0] = null;
                    xmcVar.a(str);
                    break;
                }
                break;
            case 12:
                o61 o61Var = (o61) this.b;
                vy0[] vy0VarArr2 = (vy0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!o61Var.R && (vy0Var = vy0VarArr2[0]) != null) {
                    vy0Var.dismiss();
                    vy0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 13:
                ykb ykbVar = (ykb) this.b;
                Context context3 = (Context) this.c;
                qf8 qf8Var = (qf8) this.d;
                if (!ykbVar.c1) {
                    Runnable runnable3 = ykbVar.l1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    fp2 fp2Var2 = new fp2(context3, ykbVar.h1);
                    ykbVar.u1 = fp2Var2;
                    fp2Var2.z0(ykbVar.b1.a, 2);
                    fp2Var2.n1 = new oy((nwa) ykbVar, (Object) qf8Var, (byte) 7);
                    fp2Var2.m1 = new ld0(ykbVar, qf8Var, b);
                    fp2Var2.show();
                    break;
                }
                break;
            case 14:
                ze8 ze8Var = (ze8) this.b;
                wjb wjbVar = (wjb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                ef8 ef8Var = ze8Var.x;
                ef8Var.r0(wjbVar, storyItem);
                ze8 ze8Var2 = ef8Var.U0;
                if (ze8Var2 != null) {
                    ze8Var2.a();
                    break;
                }
                break;
            case 15:
                ze8 ze8Var3 = (ze8) this.b;
                c8 c8Var = (c8) this.c;
                nmb nmbVar = (nmb) this.d;
                c8Var.performHapticFeedback(3);
                m41 Y = m41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, bm.Q2(hi6.M0(2131745573, null), -1, 0, new g28(ze8Var3, nmbVar, (byte) 20), null)).j();
                    break;
                }
                break;
            case 16:
                ((mf8) this.b).z0((TLRPC.ChatFull) this.c, (bj5) this.d);
                break;
            case 17:
                em8 em8Var = (em8) this.b;
                Context context4 = (Context) this.c;
                yxb yxbVar3 = (yxb) this.d;
                iy4 iy4Var = em8Var.h;
                if (iy4Var == null) {
                    iy4 iy4Var2 = new iy4(context4, yxbVar3, hi6.M0(2131743165, null), em8Var.f);
                    em8Var.h = iy4Var2;
                    iy4Var2.n(new gl8(em8Var, (byte) 4));
                    iy4Var = em8Var.h;
                    iy4Var.l1 = em8Var.n;
                }
                iy4Var.show();
                break;
            case 18:
                f39 f39Var = (f39) this.b;
                s06 s06Var2 = (s06) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                s06Var2.v();
                lpa lpaVar = f39Var.a;
                a39 a39Var = new a39(f39Var, savedStarGift, b4);
                HashMap hashMap = j39.a0;
                lpaVar.i(a39Var, null);
                break;
            case 19:
                x7c x7cVar = (x7c) this.b;
                fv9 fv9Var = (fv9) this.c;
                fo9 fo9Var = (fo9) this.d;
                x7cVar.a();
                fv9Var.C(fo9Var);
                break;
            case 20:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                f2a f2aVar = (f2a) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(f2aVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.f0();
                break;
            case 21:
                ((zba) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 22:
                jca jcaVar = (jca) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                s06 s06Var3 = (s06) this.d;
                zv0 zv0Var = new zv0(jcaVar, b2);
                xca xcaVar = jcaVar.b;
                new l14(zv0Var, xcaVar.getContext(), xcaVar.s, arrayList2).show();
                s06Var3.v();
                break;
            case 23:
                q6b q6bVar = (q6b) this.b;
                final vy0 vy0Var5 = (vy0) this.c;
                final o61 o61Var2 = (o61) this.d;
                vy0Var5.b0 = false;
                o61Var2.setLoading(true);
                q6bVar.a(new xmc() { // from class: e7b
                    @Override // xmc
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final o61 o61Var3 = o61Var2;
                        final vy0 vy0Var6 = vy0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    bm.g3(new Runnable() { // from class: g7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            o61 o61Var4 = o61Var3;
                                            vy0 vy0Var7 = vy0Var6;
                                            switch (b7) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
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
                                    bm.g3(new Runnable() { // from class: g7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            o61 o61Var4 = o61Var3;
                                            vy0 vy0Var7 = vy0Var6;
                                            switch (b72) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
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
            case 24:
                o6b o6bVar = (o6b) this.b;
                final vy0 vy0Var6 = (vy0) this.c;
                final o61 o61Var3 = (o61) this.d;
                vy0Var6.b0 = false;
                o61Var3.setLoading(true);
                o6bVar.a(new xmc() { // from class: e7b
                    @Override // xmc
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final o61 o61Var32 = o61Var3;
                        final vy0 vy0Var62 = vy0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    bm.g3(new Runnable() { // from class: g7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            o61 o61Var4 = o61Var32;
                                            vy0 vy0Var7 = vy0Var62;
                                            switch (b72) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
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
                                    bm.g3(new Runnable() { // from class: g7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            o61 o61Var4 = o61Var32;
                                            vy0 vy0Var7 = vy0Var62;
                                            switch (b72) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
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
            case 25:
                udc udcVar = (udc) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                ei6 ei6Var = (ei6) this.d;
                xdc xdcVar = udcVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = xdcVar.q1;
                wdc wdcVar = xdcVar.D1;
                if (!TextUtils.equals(str2, ei6Var.f)) {
                    View view2 = wdcVar.d;
                    if (view2 == xdcVar.u1 || view2 == xdcVar.o1) {
                        xdcVar.r1 = xdcVar.q1;
                    }
                    sdc sdcVar = udcVar.e;
                    String str3 = ei6Var.f;
                    xdcVar.q1 = str3;
                    sdcVar.setText(xdc.A0(xdc.F0(str3, null, null, false)));
                    wdcVar.D(xdcVar.m1 != null ? xdcVar.n1 : xdcVar.t1);
                    xdc.K0(xdcVar.q1);
                    xdcVar.O0();
                    break;
                }
                break;
            case 26:
                it1 it1Var = (it1) this.b;
                hfc hfcVar = (hfc) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = it1Var.b;
                hfcVar.K(j2, true, false);
                TLRPC.Chat M02 = lj7.s1(it1Var.a).M0(Long.valueOf(-j2));
                m41.b0(it1Var.c).K(R.raw.msg_translate, bm.V2(M02 != null ? bf2.V(M02) ? hi6.M0(2131743508, null) : hi6.M0(2131743506, null) : hi6.M0(2131743507, null)), hi6.M0(2131743443, null), new gsb((Object) it1Var, (Object) hfcVar, (byte) 21)).j();
                o8Var2.d(true);
                break;
            case 27:
                ((i1d) this.b).z0((Context) this.c, (iva) this.d, view);
                break;
            case 28:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                s06 s06Var4 = (s06) this.d;
                n73 n73Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(n73Var.f, str4)) {
                    n73Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", n73Var.g()).apply();
                    } catch (Exception e2) {
                        bg4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    n73Var.b.W();
                }
                s06Var4.v();
                break;
            default:
                b4d b4dVar = (b4d) this.b;
                de[] deVarArr = (de[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                deVarArr[0].dismiss();
                bm.g(b4dVar.s);
                runnable5.run();
                break;
        }
    }
}
