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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k35 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k35(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        uy0 uy0Var;
        zm3 zm3Var;
        dz0 dz0Var;
        byte b = 3;
        byte b2 = 2;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                n35 n35Var = (n35) this.b;
                Context context = (Context) this.c;
                wie wieVar = (wie) this.d;
                if (n35Var.z1.a == vk.a) {
                    new i7b(context, wieVar).show();
                    break;
                }
                break;
            case 1:
                w45 w45Var = (w45) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                rk9 rk9Var = (rk9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    g16 I = g16.I(frameLayout, w45Var.K0, rk9Var);
                    d45 d45Var = new d45(R, b4);
                    long j = rk9Var.r + rk9Var.s;
                    qy8 qy8Var = new qy8(d45Var, (byte) 27);
                    e89 e89Var = new e89(rk9Var, d45Var, (byte) 22);
                    if (rk9Var.n > 0 && j > 0) {
                        String M0 = ki6.M0(2131750167, null);
                        String E = ki6.E(rk9Var.n, ' ');
                        int i = aje.z8;
                        int i2 = aje.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i, i2, qy8Var);
                        I.a(R.drawable.menu_gram_24, null, ki6.M0(2131750168, null), uk.j(j, vk.b).o(2).d(), i, i2, e89Var);
                        l65 l65Var = w45Var.D2;
                        if (l65Var == null) {
                            w45Var.N();
                            l65Var = new l65(w45Var.a1, ksg.m(w45Var.K0), w45Var.K0, nm.M(6.0f));
                            w45Var.D2 = l65Var;
                        }
                        if (!l65Var.e(rk9Var, rk9Var.getContent(), w45Var.N(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        qy8Var.run();
                        break;
                    } else {
                        e89Var.run();
                        break;
                    }
                }
                break;
            case 2:
                yt1 yt1Var = (yt1) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                yt1Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = ki6.M0(2131749220, null);
                alertDialog$Builder.a.X = nm.X2(ki6.M0(2131749221, null));
                alertDialog$Builder.j(ki6.M0(2131749222, null), new s15(yt1Var, b));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                or7 or7Var = (or7) this.c;
                wie wieVar2 = (wie) this.d;
                if (nm.g(jSONObject.optString("text"))) {
                    new u41(or7Var.H, wieVar2).i(ki6.M0(2131742431, null)).j();
                    break;
                }
                break;
            case 4:
                pd8 pd8Var = (pd8) this.b;
                long[] jArr = (long[]) this.c;
                dz0 dz0Var2 = (dz0) this.d;
                pd8Var.a(Long.valueOf(jArr[0]));
                dz0Var2.dismiss();
                break;
            case 5:
                rk8 rk8Var = (rk8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!rk8Var.q1) {
                    Runnable runnable = rk8Var.z1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    po2 po2Var = new po2(context2, rk8Var.v1);
                    po2Var.A0(rk8Var.p1.a, 2);
                    po2Var.q1 = new cz((ava) rk8Var, (Object) bitmap, (byte) 6);
                    po2Var.p1 = new w46(rk8Var, (byte) 1);
                    po2Var.show();
                    break;
                }
                break;
            case 6:
                fc6 fc6Var = (fc6) this.b;
                dz0 dz0Var3 = (dz0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (fc6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", fc6Var.b));
                        if (dz0Var3 == null || (uy0Var = dz0Var3.c) == null) {
                            u41.j(eVar2).j();
                        } else {
                            new u41(uy0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 7:
                dq6 dq6Var = (dq6) this.b;
                g16 g16Var = (g16) this.c;
                ni7 ni7Var = (ni7) this.d;
                dq6Var.getClass();
                g16Var.v();
                int i3 = ni7Var.a;
                if (dq6Var.c.getCurrentPosition() == dq6Var.w && (zm3Var = dq6Var.Q) != null) {
                    zm3Var.Y4(i3);
                    break;
                } else {
                    if (dq6Var.Q == null) {
                        dq6Var.B0(null);
                    }
                    dq6Var.P = Integer.valueOf(i3);
                    dq6Var.C0(dq6Var.w ? 1 : 0, true);
                    dq6Var.c.E(dq6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                qb7 qb7Var = (qb7) this.b;
                vb7 vb7Var = (vb7) this.c;
                vb7 vb7Var2 = (vb7) this.d;
                wb7 wb7Var = qb7Var.g0;
                bb7 bb7Var = wb7Var.d;
                boolean z = bb7Var.l;
                boolean z2 = !z;
                bb7Var.l = z2;
                if (z) {
                    if (wb7Var.y) {
                        bb7Var.k = false;
                    }
                    wb7Var.y = false;
                } else if (!bb7Var.k) {
                    bb7Var.k = true;
                    wb7Var.y = true;
                }
                vb7Var.a(z2, true);
                vb7Var2.a(bb7Var.k, true);
                qb7Var.i();
                qb7Var.l(true);
                break;
            case 9:
                gd7 gd7Var = (gd7) this.b;
                qk.Q((Context) this.c, gd7Var.v1, new vl6(gd7Var, (byte) 16), (wie) this.d, 0).P();
                break;
            case 10:
                dz0[] dz0VarArr = (dz0[]) this.b;
                d8f d8fVar = (d8f) this.c;
                String str = (String) this.d;
                dz0 dz0Var4 = dz0VarArr[0];
                if (dz0Var4 != null) {
                    dz0Var4.dismiss();
                    dz0VarArr[0] = null;
                    d8fVar.a(str);
                    break;
                }
                break;
            case 11:
                v61 v61Var = (v61) this.b;
                dz0[] dz0VarArr2 = (dz0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!v61Var.U && (dz0Var = dz0VarArr2[0]) != null) {
                    dz0Var.dismiss();
                    dz0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                bjb bjbVar = (bjb) this.b;
                Context context3 = (Context) this.c;
                nf8 nf8Var = (nf8) this.d;
                if (!bjbVar.h1) {
                    Runnable runnable3 = bjbVar.q1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    po2 po2Var2 = new po2(context3, bjbVar.m1);
                    bjbVar.z1 = po2Var2;
                    po2Var2.A0(bjbVar.g1.a, 2);
                    po2Var2.q1 = new cz((ava) bjbVar, (Object) nf8Var, (byte) 7);
                    po2Var2.p1 = new ce0(bjbVar, nf8Var, b);
                    po2Var2.show();
                    break;
                }
                break;
            case 13:
                we8 we8Var = (we8) this.b;
                aib aibVar = (aib) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                bf8 bf8Var = we8Var.x;
                bf8Var.r0(aibVar, storyItem);
                we8 we8Var2 = bf8Var.X0;
                if (we8Var2 != null) {
                    we8Var2.a();
                    break;
                }
                break;
            case 14:
                we8 we8Var3 = (we8) this.b;
                a8 a8Var = (a8) this.c;
                qkb qkbVar = (qkb) this.d;
                a8Var.performHapticFeedback(3);
                u41 Y = u41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, nm.S2(ki6.M0(2131745495, null), -1, 0, new nd8(we8Var3, qkbVar, b2), null)).j();
                    break;
                }
                break;
            case 15:
                ((jf8) this.b).A0((vub) this.c, (jj5) this.d);
                break;
            case 16:
                ul8 ul8Var = (ul8) this.b;
                Context context4 = (Context) this.c;
                wie wieVar3 = (wie) this.d;
                kz4 kz4Var = ul8Var.h;
                if (kz4Var == null) {
                    kz4 kz4Var2 = new kz4(context4, wieVar3, ki6.M0(2131743056, null), ul8Var.f);
                    ul8Var.h = kz4Var2;
                    kz4Var2.m(new hh8(ul8Var, (byte) 14));
                    kz4Var = ul8Var.h;
                    kz4Var.o1 = ul8Var.n;
                }
                kz4Var.show();
                break;
            case 17:
                q29 q29Var = (q29) this.b;
                g16 g16Var2 = (g16) this.c;
                dmc dmcVar = (dmc) this.d;
                g16Var2.v();
                loa loaVar = q29Var.a;
                m29 m29Var = new m29(q29Var, dmcVar, b4);
                HashMap hashMap = t29.d0;
                loaVar.i(m29Var, null);
                break;
            case 18:
                rse rseVar = (rse) this.b;
                hu9 hu9Var = (hu9) this.c;
                ln9 ln9Var = (ln9) this.d;
                rseVar.b();
                hu9Var.C(ln9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                m8 m8Var = (m8) this.c;
                m1a m1aVar = (m1a) this.d;
                m8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(m1aVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.m0();
                break;
            case 20:
                ((eba) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                oba obaVar = (oba) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                g16 g16Var3 = (g16) this.d;
                hw0 hw0Var = new hw0(obaVar, (byte) 12);
                cca ccaVar = obaVar.b;
                new e24(hw0Var, ccaVar.getContext(), ccaVar.s, arrayList).show();
                g16Var3.v();
                break;
            case 22:
                a5b a5bVar = (a5b) this.b;
                final dz0 dz0Var5 = (dz0) this.c;
                final v61 v61Var2 = (v61) this.d;
                dz0Var5.e0 = false;
                v61Var2.setLoading(true);
                a5bVar.a(new d8f() { // from class: p5b
                    @Override // d8f
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final v61 v61Var3 = v61Var2;
                        final dz0 dz0Var6 = dz0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    nm.i3(new Runnable() { // from class: r5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            v61 v61Var4 = v61Var3;
                                            dz0 dz0Var7 = dz0Var6;
                                            switch (b7) {
                                                case 0:
                                                    dz0Var7.e0 = false;
                                                    v61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    dz0Var7.e0 = false;
                                                    v61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    dz0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    nm.i3(new Runnable() { // from class: r5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            v61 v61Var4 = v61Var3;
                                            dz0 dz0Var7 = dz0Var6;
                                            switch (b72) {
                                                case 0:
                                                    dz0Var7.e0 = false;
                                                    v61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    dz0Var7.e0 = false;
                                                    v61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    dz0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                b5b b5bVar = (b5b) this.b;
                final dz0 dz0Var6 = (dz0) this.c;
                final v61 v61Var3 = (v61) this.d;
                dz0Var6.e0 = false;
                v61Var3.setLoading(true);
                b5bVar.a(new d8f() { // from class: p5b
                    @Override // d8f
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final v61 v61Var32 = v61Var3;
                        final dz0 dz0Var62 = dz0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    nm.i3(new Runnable() { // from class: r5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            v61 v61Var4 = v61Var32;
                                            dz0 dz0Var7 = dz0Var62;
                                            switch (b72) {
                                                case 0:
                                                    dz0Var7.e0 = false;
                                                    v61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    dz0Var7.e0 = false;
                                                    v61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    dz0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    nm.i3(new Runnable() { // from class: r5b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            v61 v61Var4 = v61Var32;
                                            dz0 dz0Var7 = dz0Var62;
                                            switch (b72) {
                                                case 0:
                                                    dz0Var7.e0 = false;
                                                    v61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    dz0Var7.e0 = false;
                                                    v61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    dz0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                wye wyeVar = (wye) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                hi6 hi6Var = (hi6) this.d;
                yye yyeVar = wyeVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = yyeVar.t1;
                xye xyeVar = yyeVar.G1;
                if (!TextUtils.equals(str2, hi6Var.f)) {
                    View view2 = xyeVar.d;
                    if (view2 == yyeVar.x1 || view2 == yyeVar.r1) {
                        yyeVar.u1 = yyeVar.t1;
                    }
                    uye uyeVar = wyeVar.e;
                    String str3 = hi6Var.f;
                    yyeVar.t1 = str3;
                    uyeVar.setText(yye.B0(yye.G0(str3, null, null)));
                    xyeVar.D(yyeVar.p1 != null ? yyeVar.q1 : yyeVar.w1);
                    yye.L0(yyeVar.t1);
                    yyeVar.P0();
                    break;
                }
                break;
            case 25:
                ct1 ct1Var = (ct1) this.b;
                i0f i0fVar = (i0f) this.c;
                m8 m8Var2 = (m8) this.d;
                long j2 = ct1Var.b;
                i0fVar.L(j2, true, false);
                tub O0 = gj7.w1(ct1Var.a).O0(Long.valueOf(-j2));
                u41.b0(ct1Var.c).K(R.raw.msg_translate, nm.X2(O0 != null ? pe2.V(O0) ? ki6.M0(2131743399, null) : ki6.M0(2131743397, null) : ki6.M0(2131743398, null)), ki6.M0(2131743334, null), new joe((Object) ct1Var, (Object) i0fVar, (byte) 13)).j();
                m8Var2.d(true);
                break;
            case 26:
                c cVar = (c) this.b;
                uxb uxbVar = (uxb) this.c;
                g16 g16Var4 = (g16) this.d;
                p63 p63Var = cVar.h;
                String str4 = uxbVar.currency;
                if (!TextUtils.equals(p63Var.f, str4)) {
                    p63Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", p63Var.g()).apply();
                    } catch (Exception e2) {
                        tg4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    p63Var.b.Z();
                }
                g16Var4.v();
                break;
            case 27:
                ((cof) this.b).G0((Context) this.c, (tta) this.d, view);
                break;
            default:
                wqf wqfVar = (wqf) this.b;
                ze[] zeVarArr = (ze[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                zeVarArr[0].dismiss();
                nm.g(wqfVar.s);
                runnable5.run();
                break;
        }
    }
}
