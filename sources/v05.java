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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v05 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ v05(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jy0 jy0Var;
        jl3 jl3Var;
        sy0 sy0Var;
        byte b = 7;
        byte b2 = 3;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                x05 x05Var = (x05) this.b;
                Context context = (Context) this.c;
                wue wueVar = (wue) this.d;
                if (x05Var.z1.a == xk.a) {
                    new d2b(context, wueVar).show();
                    break;
                }
                break;
            case 1:
                d25 d25Var = (d25) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                xg9 xg9Var = (xg9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    wx5 I = wx5.I(frameLayout, d25Var.K0, xg9Var);
                    m15 m15Var = new m15(R, b4);
                    long j = xg9Var.r + xg9Var.s;
                    nv8 nv8Var = new nv8(m15Var, (byte) 26);
                    e49 e49Var = new e49(xg9Var, m15Var, (byte) 27);
                    if (xg9Var.n > 0 && j > 0) {
                        String M0 = rf6.M0(2131750167, null);
                        String E = rf6.E(xg9Var.n, ' ');
                        int i = ave.z8;
                        int i2 = ave.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i, i2, nv8Var);
                        I.a(R.drawable.menu_gram_24, null, rf6.M0(2131750168, null), wk.j(j, xk.b).o(2).d(), i, i2, e49Var);
                        s35 s35Var = d25Var.D2;
                        if (s35Var == null) {
                            d25Var.M();
                            s35Var = new s35(d25Var.a1, u3h.m(d25Var.K0), d25Var.K0, pm.M(6.0f));
                            d25Var.D2 = s35Var;
                        }
                        if (!s35Var.e(xg9Var, xg9Var.getContent(), d25Var.M(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        nv8Var.run();
                        break;
                    } else {
                        e49Var.run();
                        break;
                    }
                }
                break;
            case 2:
                ct1 ct1Var = (ct1) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                ct1Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = rf6.M0(2131749220, null);
                alertDialog$Builder.a.X = pm.X2(rf6.M0(2131749221, null));
                alertDialog$Builder.j(rf6.M0(2131749222, null), new dz4(ct1Var, b2));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                no7 no7Var = (no7) this.c;
                wue wueVar2 = (wue) this.d;
                if (pm.g(jSONObject.optString("text"))) {
                    new j41(no7Var.H, wueVar2).i(rf6.M0(2131742394, null)).j();
                    break;
                }
                break;
            case 4:
                qa8 qa8Var = (qa8) this.b;
                long[] jArr = (long[]) this.c;
                sy0 sy0Var2 = (sy0) this.d;
                qa8Var.a(Long.valueOf(jArr[0]));
                sy0Var2.dismiss();
                break;
            case 5:
                oh8 oh8Var = (oh8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!oh8Var.q1) {
                    Runnable runnable = oh8Var.z1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    cn2 cn2Var = new cn2(context2, oh8Var.v1);
                    cn2Var.z0(oh8Var.p1.a, 2);
                    cn2Var.q1 = new yy(oh8Var, bitmap, b);
                    cn2Var.p1 = new m16(oh8Var, (byte) 1);
                    cn2Var.show();
                    break;
                }
                break;
            case 6:
                w86 w86Var = (w86) this.b;
                sy0 sy0Var3 = (sy0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (w86Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", w86Var.b));
                        if (sy0Var3 == null || (jy0Var = sy0Var3.c) == null) {
                            j41.j(eVar2).j();
                        } else {
                            new j41(jy0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 7:
                hn6 hn6Var = (hn6) this.b;
                wx5 wx5Var = (wx5) this.c;
                mf7 mf7Var = (mf7) this.d;
                hn6Var.getClass();
                wx5Var.v();
                int i3 = mf7Var.a;
                if (hn6Var.c.getCurrentPosition() == hn6Var.w && (jl3Var = hn6Var.Q) != null) {
                    jl3Var.Y4(i3);
                    break;
                } else {
                    if (hn6Var.Q == null) {
                        hn6Var.A0(null);
                    }
                    hn6Var.P = Integer.valueOf(i3);
                    hn6Var.B0(hn6Var.w ? 1 : 0, true);
                    hn6Var.c.C(hn6Var.w ? 1 : 0);
                    break;
                }
            case 8:
                s87 s87Var = (s87) this.b;
                x87 x87Var = (x87) this.c;
                x87 x87Var2 = (x87) this.d;
                y87 y87Var = s87Var.g0;
                d87 d87Var = y87Var.d;
                boolean z = d87Var.l;
                boolean z2 = !z;
                d87Var.l = z2;
                if (z) {
                    if (y87Var.y) {
                        d87Var.k = false;
                    }
                    y87Var.y = false;
                } else if (!d87Var.k) {
                    d87Var.k = true;
                    y87Var.y = true;
                }
                x87Var.a(z2, true);
                x87Var2.a(d87Var.k, true);
                s87Var.i();
                s87Var.l(true);
                break;
            case 9:
                ga7 ga7Var = (ga7) this.b;
                sk.Q((Context) this.c, ga7Var.v1, new q56(ga7Var, (byte) 20), (wue) this.d, 0).u();
                break;
            case 10:
                sy0[] sy0VarArr = (sy0[]) this.b;
                yjf yjfVar = (yjf) this.c;
                String str = (String) this.d;
                sy0 sy0Var4 = sy0VarArr[0];
                if (sy0Var4 != null) {
                    sy0Var4.dismiss();
                    sy0VarArr[0] = null;
                    yjfVar.a(str);
                    break;
                }
                break;
            case 11:
                k61 k61Var = (k61) this.b;
                sy0[] sy0VarArr2 = (sy0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!k61Var.U && (sy0Var = sy0VarArr2[0]) != null) {
                    sy0Var.dismiss();
                    sy0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                sdb sdbVar = (sdb) this.b;
                Context context3 = (Context) this.c;
                jc8 jc8Var = (jc8) this.d;
                if (!sdbVar.h1) {
                    Runnable runnable3 = sdbVar.q1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    cn2 cn2Var2 = new cn2(context3, sdbVar.m1);
                    sdbVar.z1 = cn2Var2;
                    cn2Var2.z0(sdbVar.g1.a, 2);
                    cn2Var2.q1 = new yy((dqa) sdbVar, (Object) jc8Var, (byte) 8);
                    cn2Var2.p1 = new xd0(sdbVar, jc8Var, b2);
                    cn2Var2.show();
                    break;
                }
                break;
            case 13:
                sb8 sb8Var = (sb8) this.b;
                rcb rcbVar = (rcb) this.c;
                e0d e0dVar = (e0d) this.d;
                xb8 xb8Var = sb8Var.x;
                xb8Var.r0(rcbVar, e0dVar);
                sb8 sb8Var2 = xb8Var.X0;
                if (sb8Var2 != null) {
                    sb8Var2.a();
                    break;
                }
                break;
            case 14:
                sb8 sb8Var3 = (sb8) this.b;
                c8 c8Var = (c8) this.c;
                efb efbVar = (efb) this.d;
                c8Var.performHapticFeedback(3);
                j41 Y = j41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, pm.S2(rf6.M0(2131745462, null), -1, 0, new y78(sb8Var3, efbVar, b), null)).j();
                    break;
                }
                break;
            case 15:
                ((fc8) this.b).z0((lqb) this.c, (mg5) this.d);
                break;
            case 16:
                ri8 ri8Var = (ri8) this.b;
                Context context4 = (Context) this.c;
                wue wueVar3 = (wue) this.d;
                vw4 vw4Var = ri8Var.h;
                if (vw4Var == null) {
                    vw4 vw4Var2 = new vw4(context4, wueVar3, rf6.M0(2131743020, null), ri8Var.f);
                    ri8Var.h = vw4Var2;
                    vw4Var2.n(new ke8(ri8Var, (byte) 13));
                    vw4Var = ri8Var.h;
                    vw4Var.o1 = ri8Var.n;
                }
                vw4Var.show();
                break;
            case 17:
                cz8 cz8Var = (cz8) this.b;
                wx5 wx5Var2 = (wx5) this.c;
                etc etcVar = (etc) this.d;
                wx5Var2.v();
                sja sjaVar = cz8Var.a;
                xy8 xy8Var = new xy8(cz8Var, etcVar, b4);
                HashMap hashMap = fz8.d0;
                sjaVar.i(xy8Var, null);
                break;
            case 18:
                o4f o4fVar = (o4f) this.b;
                cq9 cq9Var = (cq9) this.c;
                rj9 rj9Var = (rj9) this.d;
                o4fVar.b();
                cq9Var.C(rj9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                hx9 hx9Var = (hx9) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(hx9Var.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.l0();
                break;
            case 20:
                ((y6a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                xc9 xc9Var = (xc9) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                wx5 wx5Var3 = (wx5) this.d;
                wv0 wv0Var = new wv0(xc9Var, (byte) 12);
                u7a u7aVar = (u7a) xc9Var.c;
                new l04(wv0Var, u7aVar.getContext(), u7aVar.s, arrayList).show();
                wx5Var3.v();
                break;
            case 22:
                wza wzaVar = (wza) this.b;
                final sy0 sy0Var5 = (sy0) this.c;
                final k61 k61Var2 = (k61) this.d;
                sy0Var5.e0 = false;
                k61Var2.setLoading(true);
                wzaVar.a(new yjf() { // from class: m0b
                    @Override // yjf
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final k61 k61Var3 = k61Var2;
                        final sy0 sy0Var6 = sy0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    pm.i3(new Runnable() { // from class: o0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            k61 k61Var4 = k61Var3;
                                            sy0 sy0Var7 = sy0Var6;
                                            switch (b7) {
                                                case 0:
                                                    sy0Var7.e0 = false;
                                                    k61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    sy0Var7.e0 = false;
                                                    k61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    sy0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    pm.i3(new Runnable() { // from class: o0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            k61 k61Var4 = k61Var3;
                                            sy0 sy0Var7 = sy0Var6;
                                            switch (b72) {
                                                case 0:
                                                    sy0Var7.e0 = false;
                                                    k61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    sy0Var7.e0 = false;
                                                    k61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    sy0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                xza xzaVar = (xza) this.b;
                final sy0 sy0Var6 = (sy0) this.c;
                final k61 k61Var3 = (k61) this.d;
                sy0Var6.e0 = false;
                k61Var3.setLoading(true);
                xzaVar.a(new yjf() { // from class: m0b
                    @Override // yjf
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final k61 k61Var32 = k61Var3;
                        final sy0 sy0Var62 = sy0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    pm.i3(new Runnable() { // from class: o0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            k61 k61Var4 = k61Var32;
                                            sy0 sy0Var7 = sy0Var62;
                                            switch (b72) {
                                                case 0:
                                                    sy0Var7.e0 = false;
                                                    k61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    sy0Var7.e0 = false;
                                                    k61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    sy0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    pm.i3(new Runnable() { // from class: o0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            k61 k61Var4 = k61Var32;
                                            sy0 sy0Var7 = sy0Var62;
                                            switch (b72) {
                                                case 0:
                                                    sy0Var7.e0 = false;
                                                    k61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    sy0Var7.e0 = false;
                                                    k61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    sy0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                hs1 hs1Var = (hs1) this.b;
                ecf ecfVar = (ecf) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = hs1Var.b;
                ecfVar.T(j2, true, false);
                iqb O0 = gg7.w1(hs1Var.a).O0(Long.valueOf(-j2));
                j41.b0(hs1Var.c).K(R.raw.msg_translate, pm.X2(O0 != null ? gd2.V(O0) ? rf6.M0(2131743363, null) : rf6.M0(2131743361, null) : rf6.M0(2131743362, null)), rf6.M0(2131743298, null), new mwe((Object) hs1Var, (Object) ecfVar, (byte) 17)).j();
                o8Var2.d(true);
                break;
            case 25:
                c cVar = (c) this.b;
                mub mubVar = (mub) this.c;
                wx5 wx5Var4 = (wx5) this.d;
                b53 b53Var = cVar.h;
                String str2 = mubVar.currency;
                if (!TextUtils.equals(b53Var.f, str2)) {
                    b53Var.f = str2;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", b53Var.g()).apply();
                    } catch (Exception e2) {
                        qe4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    b53Var.b.Z();
                }
                wx5Var4.v();
                break;
            case 26:
                ((wzf) this.b).F0((Context) this.c, (woa) this.d, view);
                break;
            default:
                n2g n2gVar = (n2g) this.b;
                bf[] bfVarArr = (bf[]) this.c;
                Runnable runnable4 = (Runnable) this.d;
                bfVarArr[0].dismiss();
                pm.g(n2gVar.s);
                runnable4.run();
                break;
        }
    }
}
