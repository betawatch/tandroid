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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ux4(Object obj, Object obj2, Object obj3, byte b) {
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
                vx4 vx4Var = (vx4) this.b;
                uu6 uu6Var = (uu6) this.c;
                xx4 xx4Var = (xx4) this.d;
                by4 by4Var = vx4Var.c;
                ArrayList arrayList = by4Var.k0;
                if (arrayList.contains(uu6Var)) {
                    arrayList.remove(uu6Var);
                } else if (arrayList.size() + 1 > by4Var.S) {
                    int i = -by4Var.O;
                    by4Var.O = i;
                    bm.D3(i, xx4Var, null);
                    gy0.E.a();
                    break;
                } else {
                    arrayList.add(uu6Var);
                }
                bm.Y3(by4Var.d);
                by4Var.k();
                break;
            case 1:
                h25 h25Var = (h25) this.b;
                Context context = (Context) this.c;
                ayb aybVar = (ayb) this.d;
                if (h25Var.w1.a == jk.a) {
                    new a9b(context, aybVar).show();
                    break;
                }
                break;
            case 2:
                q35 q35Var = (q35) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                nl9 nl9Var = (nl9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    t06 I = t06.I(frameLayout, q35Var.H0, nl9Var);
                    y25 y25Var = new y25(Q, b4);
                    long j = nl9Var.r + nl9Var.s;
                    j49 j49Var = new j49(y25Var, (byte) 17);
                    ek9 ek9Var = new ek9(nl9Var, y25Var, (byte) 10);
                    if (nl9Var.n > 0 && j > 0) {
                        String M0 = ii6.M0(2131750238, null);
                        String E = ii6.E(nl9Var.n, ' ');
                        int i2 = eyb.z8;
                        int i3 = eyb.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i2, i3, j49Var);
                        I.a(R.drawable.menu_gram_24, null, ii6.M0(2131750239, null), ik.j(j, jk.b).o(2).d(), i2, i3, ek9Var);
                        v45 v45Var = q35Var.A2;
                        if (v45Var == null) {
                            q35Var.N();
                            v45Var = new v45(q35Var.X0, s4e.l(q35Var.H0), q35Var.H0, bm.M(6.0f));
                            q35Var.A2 = v45Var;
                        }
                        if (!v45Var.d(nl9Var, nl9Var.getContent(), q35Var.N(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        j49Var.run();
                        break;
                    } else {
                        ek9Var.run();
                        break;
                    }
                }
                break;
            case 3:
                t35 t35Var = (t35) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                t35Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = ii6.M0(2131749299, null);
                alertDialog$Builder.a.U = bm.V2(ii6.M0(2131749300, null));
                alertDialog$Builder.j(ii6.M0(2131749301, null), new hx3(t35Var, (byte) 29));
                alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 4:
                JSONObject jSONObject = (JSONObject) this.b;
                hr7 hr7Var = (hr7) this.c;
                ayb aybVar2 = (ayb) this.d;
                if (bm.g(jSONObject.optString("text"))) {
                    new m41(hr7Var.E, aybVar2).i(ii6.M0(2131742542, null)).j();
                    break;
                }
                break;
            case 5:
                sd8 sd8Var = (sd8) this.b;
                long[] jArr = (long[]) this.c;
                vy0 vy0Var2 = (vy0) this.d;
                sd8Var.a(Long.valueOf(jArr[0]));
                vy0Var2.dismiss();
                break;
            case 6:
                zk8 zk8Var = (zk8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!zk8Var.m1) {
                    Runnable runnable = zk8Var.v1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    fp2 fp2Var = new fp2(context2, zk8Var.r1);
                    fp2Var.z0(zk8Var.l1.a, 2);
                    fp2Var.n1 = new oy((owa) zk8Var, (Object) bitmap, (byte) 6);
                    fp2Var.m1 = new n46(zk8Var, (byte) 1);
                    fp2Var.show();
                    break;
                }
                break;
            case 7:
                ac6 ac6Var = (ac6) this.b;
                vy0 vy0Var3 = (vy0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (ac6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ac6Var.b));
                        if (vy0Var3 == null || (my0Var = vy0Var3.c) == null) {
                            m41.j(eVar2).j();
                        } else {
                            new m41(my0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 8:
                zp6 zp6Var = (zp6) this.b;
                t06 t06Var = (t06) this.c;
                ri7 ri7Var = (ri7) this.d;
                zp6Var.getClass();
                t06Var.v();
                int i4 = ri7Var.a;
                if (zp6Var.c.getCurrentPosition() == zp6Var.w && (om3Var = zp6Var.N) != null) {
                    om3Var.R4(i4);
                    break;
                } else {
                    if (zp6Var.N == null) {
                        zp6Var.u0(null);
                    }
                    zp6Var.M = Integer.valueOf(i4);
                    zp6Var.v0(zp6Var.w ? 1 : 0, true);
                    zp6Var.c.E(zp6Var.w ? 1 : 0);
                    break;
                }
            case 9:
                xb7 xb7Var = (xb7) this.b;
                cc7 cc7Var = (cc7) this.c;
                cc7 cc7Var2 = (cc7) this.d;
                dc7 dc7Var = xb7Var.d0;
                fb7 fb7Var = dc7Var.d;
                boolean z = fb7Var.l;
                boolean z2 = !z;
                fb7Var.l = z2;
                if (z) {
                    if (dc7Var.y) {
                        fb7Var.k = false;
                    }
                    dc7Var.y = false;
                } else if (!fb7Var.k) {
                    fb7Var.k = true;
                    dc7Var.y = true;
                }
                cc7Var.a(z2, true);
                cc7Var2.a(fb7Var.k, true);
                xb7Var.i();
                xb7Var.l(true);
                break;
            case 10:
                pd7 pd7Var = (pd7) this.b;
                dk.Q((Context) this.c, pd7Var.s1, new us6(pd7Var, b2), (ayb) this.d, 0).O2();
                break;
            case 11:
                vy0[] vy0VarArr = (vy0[]) this.b;
                zmc zmcVar = (zmc) this.c;
                String str = (String) this.d;
                vy0 vy0Var4 = vy0VarArr[0];
                if (vy0Var4 != null) {
                    vy0Var4.dismiss();
                    vy0VarArr[0] = null;
                    zmcVar.a(str);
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
                blb blbVar = (blb) this.b;
                Context context3 = (Context) this.c;
                rf8 rf8Var = (rf8) this.d;
                if (!blbVar.c1) {
                    Runnable runnable3 = blbVar.l1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    fp2 fp2Var2 = new fp2(context3, blbVar.h1);
                    blbVar.u1 = fp2Var2;
                    fp2Var2.z0(blbVar.b1.a, 2);
                    fp2Var2.n1 = new oy((owa) blbVar, (Object) rf8Var, (byte) 7);
                    fp2Var2.m1 = new ld0(blbVar, rf8Var, b);
                    fp2Var2.show();
                    break;
                }
                break;
            case 14:
                af8 af8Var = (af8) this.b;
                zjb zjbVar = (zjb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                ff8 ff8Var = af8Var.x;
                ff8Var.r0(zjbVar, storyItem);
                af8 af8Var2 = ff8Var.U0;
                if (af8Var2 != null) {
                    af8Var2.a();
                    break;
                }
                break;
            case 15:
                af8 af8Var3 = (af8) this.b;
                c8 c8Var = (c8) this.c;
                qmb qmbVar = (qmb) this.d;
                c8Var.performHapticFeedback(3);
                m41 Y = m41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, bm.Q2(ii6.M0(2131745573, null), -1, 0, new h28(af8Var3, qmbVar, (byte) 20), null)).j();
                    break;
                }
                break;
            case 16:
                ((nf8) this.b).z0((TLRPC.ChatFull) this.c, (cj5) this.d);
                break;
            case 17:
                fm8 fm8Var = (fm8) this.b;
                Context context4 = (Context) this.c;
                ayb aybVar3 = (ayb) this.d;
                jy4 jy4Var = fm8Var.h;
                if (jy4Var == null) {
                    jy4 jy4Var2 = new jy4(context4, aybVar3, ii6.M0(2131743165, null), fm8Var.f);
                    fm8Var.h = jy4Var2;
                    jy4Var2.n(new hl8(fm8Var, (byte) 4));
                    jy4Var = fm8Var.h;
                    jy4Var.l1 = fm8Var.n;
                }
                jy4Var.show();
                break;
            case 18:
                g39 g39Var = (g39) this.b;
                t06 t06Var2 = (t06) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                t06Var2.v();
                mpa mpaVar = g39Var.a;
                b39 b39Var = new b39(g39Var, savedStarGift, b4);
                HashMap hashMap = k39.a0;
                mpaVar.i(b39Var, null);
                break;
            case 19:
                z7c z7cVar = (z7c) this.b;
                gv9 gv9Var = (gv9) this.c;
                go9 go9Var = (go9) this.d;
                z7cVar.a();
                gv9Var.C(go9Var);
                break;
            case 20:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                g2a g2aVar = (g2a) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(g2aVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.f0();
                break;
            case 21:
                ((aca) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 22:
                kca kcaVar = (kca) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                t06 t06Var3 = (t06) this.d;
                zv0 zv0Var = new zv0(kcaVar, b2);
                yca ycaVar = kcaVar.b;
                new m14(zv0Var, ycaVar.getContext(), ycaVar.s, arrayList2).show();
                t06Var3.v();
                break;
            case 23:
                r6b r6bVar = (r6b) this.b;
                final vy0 vy0Var5 = (vy0) this.c;
                final o61 o61Var2 = (o61) this.d;
                vy0Var5.b0 = false;
                o61Var2.setLoading(true);
                r6bVar.a(new zmc() { // from class: f7b
                    @Override // zmc
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final o61 o61Var3 = o61Var2;
                        final vy0 vy0Var6 = vy0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    bm.g3(new Runnable() { // from class: h7b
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
                                    bm.g3(new Runnable() { // from class: h7b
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
                p6b p6bVar = (p6b) this.b;
                final vy0 vy0Var6 = (vy0) this.c;
                final o61 o61Var3 = (o61) this.d;
                vy0Var6.b0 = false;
                o61Var3.setLoading(true);
                p6bVar.a(new zmc() { // from class: f7b
                    @Override // zmc
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final o61 o61Var32 = o61Var3;
                        final vy0 vy0Var62 = vy0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    bm.g3(new Runnable() { // from class: h7b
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
                                    bm.g3(new Runnable() { // from class: h7b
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
                wdc wdcVar = (wdc) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                fi6 fi6Var = (fi6) this.d;
                zdc zdcVar = wdcVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = zdcVar.q1;
                ydc ydcVar = zdcVar.D1;
                if (!TextUtils.equals(str2, fi6Var.f)) {
                    View view2 = ydcVar.d;
                    if (view2 == zdcVar.u1 || view2 == zdcVar.o1) {
                        zdcVar.r1 = zdcVar.q1;
                    }
                    udc udcVar = wdcVar.e;
                    String str3 = fi6Var.f;
                    zdcVar.q1 = str3;
                    udcVar.setText(zdc.A0(zdc.F0(str3, null, null, false)));
                    ydcVar.D(zdcVar.m1 != null ? zdcVar.n1 : zdcVar.t1);
                    zdc.K0(zdcVar.q1);
                    zdcVar.O0();
                    break;
                }
                break;
            case 26:
                it1 it1Var = (it1) this.b;
                jfc jfcVar = (jfc) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = it1Var.b;
                jfcVar.K(j2, true, false);
                TLRPC.Chat M02 = mj7.s1(it1Var.a).M0(Long.valueOf(-j2));
                m41.b0(it1Var.c).K(R.raw.msg_translate, bm.V2(M02 != null ? bf2.V(M02) ? ii6.M0(2131743508, null) : ii6.M0(2131743506, null) : ii6.M0(2131743507, null)), ii6.M0(2131743443, null), new apb((Object) it1Var, (Object) jfcVar, (byte) 22)).j();
                o8Var2.d(true);
                break;
            case 27:
                ((k1d) this.b).z0((Context) this.c, (jva) this.d, view);
                break;
            case 28:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                t06 t06Var4 = (t06) this.d;
                n73 n73Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(n73Var.f, str4)) {
                    n73Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", n73Var.g()).apply();
                    } catch (Exception e2) {
                        cg4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    n73Var.b.W();
                }
                t06Var4.v();
                break;
            default:
                d4d d4dVar = (d4d) this.b;
                de[] deVarArr = (de[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                deVarArr[0].dismiss();
                bm.g(d4dVar.s);
                runnable5.run();
                break;
        }
    }
}
