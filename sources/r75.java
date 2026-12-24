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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r75(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zz0 zz0Var;
        gq3 gq3Var;
        i01 i01Var;
        byte b = 3;
        byte b2 = 12;
        byte b3 = 2;
        final byte b4 = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                u75 u75Var = (u75) this.b;
                Context context = (Context) this.c;
                h8c h8cVar = (h8c) this.d;
                if (u75Var.z1.a == kl.a) {
                    new tib(context, h8cVar).show();
                    break;
                }
                break;
            case 1:
                c95 c95Var = (c95) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                du9 du9Var = (du9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    g76 I = g76.I(frameLayout, c95Var.K0, du9Var);
                    k85 k85Var = new k85(R, b5);
                    long j = du9Var.r + du9Var.s;
                    h99 h99Var = new h99(k85Var, (byte) 24);
                    bh9 bh9Var = new bh9(du9Var, k85Var, (byte) 27);
                    if (du9Var.n > 0 && j > 0) {
                        String M0 = xo6.M0(2131750168, null);
                        String E = xo6.E(du9Var.n, ' ');
                        int i = l8c.z8;
                        int i2 = l8c.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i, i2, h99Var);
                        I.a(R.drawable.menu_gram_24, null, xo6.M0(2131750169, null), jl.j(j, kl.b).o(2).d(), i, i2, bh9Var);
                        ta5 ta5Var = c95Var.D2;
                        if (ta5Var == null) {
                            c95Var.N();
                            ta5Var = new ta5(c95Var.a1, fie.m(c95Var.K0), c95Var.K0, cn.M(6.0f));
                            c95Var.D2 = ta5Var;
                        }
                        if (!ta5Var.e(du9Var, du9Var.getContent(), c95Var.N(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        h99Var.run();
                        break;
                    } else {
                        bh9Var.run();
                        break;
                    }
                }
                break;
            case 2:
                g95 g95Var = (g95) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                g95Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = xo6.M0(2131749217, null);
                alertDialog$Builder.a.X = cn.W2(xo6.M0(2131749218, null));
                alertDialog$Builder.j(xo6.M0(2131749219, null), new g75(g95Var, b3));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                xy7 xy7Var = (xy7) this.c;
                h8c h8cVar2 = (h8c) this.d;
                if (cn.g(jSONObject.optString("text"))) {
                    new d61(xy7Var.H, h8cVar2).i(xo6.M0(2131742428, null)).j();
                    break;
                }
                break;
            case 4:
                xl8 xl8Var = (xl8) this.b;
                long[] jArr = (long[]) this.c;
                i01 i01Var2 = (i01) this.d;
                xl8Var.a(Long.valueOf(jArr[0]));
                i01Var2.dismiss();
                break;
            case 5:
                ft8 ft8Var = (ft8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!ft8Var.q1) {
                    Runnable runnable = ft8Var.z1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    mr2 mr2Var = new mr2(context2, ft8Var.v1);
                    mr2Var.A0(ft8Var.p1.a, 2);
                    mr2Var.q1 = new tz((j6b) ft8Var, (Object) bitmap, (byte) 6);
                    mr2Var.p1 = new bb6(ft8Var, (byte) 1);
                    mr2Var.show();
                    break;
                }
                break;
            case 6:
                pi6 pi6Var = (pi6) this.b;
                i01 i01Var3 = (i01) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (pi6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", pi6Var.b));
                        if (i01Var3 == null || (zz0Var = i01Var3.c) == null) {
                            d61.j(eVar2).j();
                        } else {
                            new d61(zz0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 7:
                sw6 sw6Var = (sw6) this.b;
                g76 g76Var = (g76) this.c;
                vp7 vp7Var = (vp7) this.d;
                sw6Var.getClass();
                g76Var.v();
                int i3 = vp7Var.a;
                if (sw6Var.c.getCurrentPosition() == sw6Var.w && (gq3Var = sw6Var.Q) != null) {
                    gq3Var.Y4(i3);
                    break;
                } else {
                    if (sw6Var.Q == null) {
                        sw6Var.B0(null);
                    }
                    sw6Var.P = Integer.valueOf(i3);
                    sw6Var.C0(sw6Var.w ? 1 : 0, true);
                    sw6Var.c.E(sw6Var.w ? 1 : 0);
                    break;
                }
            case 8:
                aj7 aj7Var = (aj7) this.b;
                fj7 fj7Var = (fj7) this.c;
                fj7 fj7Var2 = (fj7) this.d;
                gj7 gj7Var = aj7Var.g0;
                ji7 ji7Var = gj7Var.d;
                boolean z = ji7Var.l;
                boolean z2 = !z;
                ji7Var.l = z2;
                if (z) {
                    if (gj7Var.y) {
                        ji7Var.k = false;
                    }
                    gj7Var.y = false;
                } else if (!ji7Var.k) {
                    ji7Var.k = true;
                    gj7Var.y = true;
                }
                fj7Var.a(z2, true);
                fj7Var2.a(ji7Var.k, true);
                aj7Var.i();
                aj7Var.l(true);
                break;
            case 9:
                tk7 tk7Var = (tk7) this.b;
                el.Q((Context) this.c, tk7Var.v1, new xs6(tk7Var, (byte) 16), (h8c) this.d, 0).w1();
                break;
            case 10:
                i01[] i01VarArr = (i01[]) this.b;
                kyc kycVar = (kyc) this.c;
                String str = (String) this.d;
                i01 i01Var4 = i01VarArr[0];
                if (i01Var4 != null) {
                    i01Var4.dismiss();
                    i01VarArr[0] = null;
                    kycVar.a(str);
                    break;
                }
                break;
            case 11:
                f81 f81Var = (f81) this.b;
                i01[] i01VarArr2 = (i01[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!f81Var.U && (i01Var = i01VarArr2[0]) != null) {
                    i01Var.dismiss();
                    i01VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                xub xubVar = (xub) this.b;
                Context context3 = (Context) this.c;
                vn8 vn8Var = (vn8) this.d;
                if (!xubVar.h1) {
                    Runnable runnable3 = xubVar.q1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    mr2 mr2Var2 = new mr2(context3, xubVar.m1);
                    xubVar.z1 = mr2Var2;
                    mr2Var2.A0(xubVar.g1.a, 2);
                    mr2Var2.q1 = new tz((j6b) xubVar, (Object) vn8Var, (byte) 7);
                    mr2Var2.p1 = new we0(xubVar, vn8Var, b);
                    mr2Var2.show();
                    break;
                }
                break;
            case 13:
                en8 en8Var = (en8) this.b;
                utb utbVar = (utb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                jn8 jn8Var = en8Var.x;
                jn8Var.r0(utbVar, storyItem);
                en8 en8Var2 = jn8Var.X0;
                if (en8Var2 != null) {
                    en8Var2.a();
                    break;
                }
                break;
            case 14:
                en8 en8Var3 = (en8) this.b;
                c8 c8Var = (c8) this.c;
                lwb lwbVar = (lwb) this.d;
                c8Var.performHapticFeedback(3);
                d61 Y = d61.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, cn.R2(xo6.M0(2131745492, null), -1, 0, new bj8(en8Var3, lwbVar, (byte) 5), null)).j();
                    break;
                }
                break;
            case 15:
                ((rn8) this.b).A0((TLRPC.ChatFull) this.c, (ep5) this.d);
                break;
            case 16:
                ju8 ju8Var = (ju8) this.b;
                Context context4 = (Context) this.c;
                h8c h8cVar3 = (h8c) this.d;
                q35 q35Var = ju8Var.h;
                if (q35Var == null) {
                    q35 q35Var2 = new q35(context4, h8cVar3, xo6.M0(2131743053, null), ju8Var.f);
                    ju8Var.h = q35Var2;
                    q35Var2.m(new aq8(ju8Var, b2));
                    q35Var = ju8Var.h;
                    q35Var.o1 = ju8Var.n;
                }
                q35Var.show();
                break;
            case 17:
                ob9 ob9Var = (ob9) this.b;
                g76 g76Var2 = (g76) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                g76Var2.v();
                dza dzaVar = ob9Var.a;
                jb9 jb9Var = new jb9(ob9Var, savedStarGift, b5);
                HashMap hashMap = sb9.d0;
                dzaVar.i(jb9Var, null);
                break;
            case 18:
                oic oicVar = (oic) this.b;
                w3a w3aVar = (w3a) this.c;
                xw9 xw9Var = (xw9) this.d;
                oicVar.b();
                w3aVar.C(xw9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                kba kbaVar = (kba) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(kbaVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.l0();
                break;
            case 20:
                ((ola) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                yla ylaVar = (yla) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                g76 g76Var3 = (g76) this.d;
                mx0 mx0Var = new mx0(ylaVar, b2);
                mma mmaVar = ylaVar.b;
                new o54(mx0Var, mmaVar.getContext(), mmaVar.s, arrayList).show();
                g76Var3.v();
                break;
            case 22:
                lgb lgbVar = (lgb) this.b;
                final i01 i01Var5 = (i01) this.c;
                final f81 f81Var2 = (f81) this.d;
                i01Var5.e0 = false;
                f81Var2.setLoading(true);
                lgbVar.a(new kyc() { // from class: zgb
                    @Override // kyc
                    public final void a(Object obj) {
                        byte b6 = b4;
                        final f81 f81Var3 = f81Var2;
                        final i01 i01Var6 = i01Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    cn.h3(new Runnable() { // from class: bhb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            f81 f81Var4 = f81Var3;
                                            i01 i01Var7 = i01Var6;
                                            switch (b8) {
                                                case 0:
                                                    i01Var7.e0 = false;
                                                    f81Var4.setLoading(false);
                                                    break;
                                                default:
                                                    i01Var7.e0 = false;
                                                    f81Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    i01Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b8 = 1;
                                    cn.h3(new Runnable() { // from class: bhb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            f81 f81Var4 = f81Var3;
                                            i01 i01Var7 = i01Var6;
                                            switch (b82) {
                                                case 0:
                                                    i01Var7.e0 = false;
                                                    f81Var4.setLoading(false);
                                                    break;
                                                default:
                                                    i01Var7.e0 = false;
                                                    f81Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    i01Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                jgb jgbVar = (jgb) this.b;
                final i01 i01Var6 = (i01) this.c;
                final f81 f81Var3 = (f81) this.d;
                i01Var6.e0 = false;
                f81Var3.setLoading(true);
                jgbVar.a(new kyc() { // from class: zgb
                    @Override // kyc
                    public final void a(Object obj) {
                        byte b6 = b5;
                        final f81 f81Var32 = f81Var3;
                        final i01 i01Var62 = i01Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    cn.h3(new Runnable() { // from class: bhb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b7;
                                            f81 f81Var4 = f81Var32;
                                            i01 i01Var7 = i01Var62;
                                            switch (b82) {
                                                case 0:
                                                    i01Var7.e0 = false;
                                                    f81Var4.setLoading(false);
                                                    break;
                                                default:
                                                    i01Var7.e0 = false;
                                                    f81Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    i01Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b8 = 1;
                                    cn.h3(new Runnable() { // from class: bhb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            f81 f81Var4 = f81Var32;
                                            i01 i01Var7 = i01Var62;
                                            switch (b82) {
                                                case 0:
                                                    i01Var7.e0 = false;
                                                    f81Var4.setLoading(false);
                                                    break;
                                                default:
                                                    i01Var7.e0 = false;
                                                    f81Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    i01Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                soc socVar = (soc) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                uo6 uo6Var = (uo6) this.d;
                voc vocVar = socVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = vocVar.t1;
                uoc uocVar = vocVar.G1;
                if (!TextUtils.equals(str2, uo6Var.f)) {
                    View view2 = uocVar.d;
                    if (view2 == vocVar.x1 || view2 == vocVar.r1) {
                        vocVar.u1 = vocVar.t1;
                    }
                    qoc qocVar = socVar.e;
                    String str3 = uo6Var.f;
                    vocVar.t1 = str3;
                    qocVar.setText(voc.B0(voc.G0(str3, null, null)));
                    uocVar.D(vocVar.p1 != null ? vocVar.q1 : vocVar.w1);
                    voc.L0(vocVar.t1);
                    vocVar.P0();
                    break;
                }
                break;
            case 25:
                xu1 xu1Var = (xu1) this.b;
                hqc hqcVar = (hqc) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = xu1Var.b;
                hqcVar.K(j2, true, false);
                TLRPC.Chat N0 = pq7.v1(xu1Var.a).N0(Long.valueOf(-j2));
                d61.b0(xu1Var.c).K(R.raw.msg_translate, cn.W2(N0 != null ? hh2.V(N0) ? xo6.M0(2131743396, null) : xo6.M0(2131743394, null) : xo6.M0(2131743395, null)), xo6.M0(2131743331, null), new y9c((Object) xu1Var, (Object) hqcVar, (byte) 18)).j();
                o8Var2.d(true);
                break;
            case 26:
                ((ied) this.b).G0((Context) this.c, (c5b) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                g76 g76Var4 = (g76) this.d;
                u93 u93Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(u93Var.f, str4)) {
                    u93Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", u93Var.g()).apply();
                    } catch (Exception e2) {
                        tk4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    u93Var.b.Z();
                }
                g76Var4.v();
                break;
            default:
                bhd bhdVar = (bhd) this.b;
                ef[] efVarArr = (ef[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                efVarArr[0].dismiss();
                cn.g(bhdVar.s);
                runnable5.run();
                break;
        }
    }
}
