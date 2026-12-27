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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ l75(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        uz0 uz0Var;
        zp3 zp3Var;
        d01 d01Var;
        byte b = 12;
        byte b2 = 3;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                o75 o75Var = (o75) this.b;
                Context context = (Context) this.c;
                krd krdVar = (krd) this.d;
                if (o75Var.z1.a == il.a) {
                    new mib(context, krdVar).show();
                    break;
                }
                break;
            case 1:
                x85 x85Var = (x85) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                wt9 wt9Var = (wt9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    y66 I = y66.I(frameLayout, x85Var.K0, wt9Var);
                    f85 f85Var = new f85(R, b4);
                    long j = wt9Var.r + wt9Var.s;
                    d99 d99Var = new d99(f85Var, (byte) 24);
                    wg9 wg9Var = new wg9(wt9Var, f85Var, (byte) 25);
                    if (wt9Var.n > 0 && j > 0) {
                        String M0 = qo6.M0(2131750167, null);
                        String E = qo6.E(wt9Var.n, ' ');
                        int i = ord.z8;
                        int i2 = ord.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i, i2, d99Var);
                        I.a(R.drawable.menu_gram_24, null, qo6.M0(2131750168, null), hl.j(j, il.b).o(2).d(), i, i2, wg9Var);
                        na5 na5Var = x85Var.D2;
                        if (na5Var == null) {
                            x85Var.M();
                            na5Var = new na5(x85Var.a1, r1g.m(x85Var.K0), x85Var.K0, an.M(6.0f));
                            x85Var.D2 = na5Var;
                        }
                        if (!na5Var.e(wt9Var, wt9Var.getContent(), x85Var.M(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        d99Var.run();
                        break;
                    } else {
                        wg9Var.run();
                        break;
                    }
                }
                break;
            case 2:
                a95 a95Var = (a95) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                a95Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = qo6.M0(2131749220, null);
                alertDialog$Builder.a.X = an.X2(qo6.M0(2131749221, null));
                alertDialog$Builder.j(qo6.M0(2131749222, null), new t55(a95Var, b2));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                uy7 uy7Var = (uy7) this.c;
                krd krdVar2 = (krd) this.d;
                if (an.g(jSONObject.optString("text"))) {
                    new x51(uy7Var.H, krdVar2).i(qo6.M0(2131742431, null)).j();
                    break;
                }
                break;
            case 4:
                sl8 sl8Var = (sl8) this.b;
                long[] jArr = (long[]) this.c;
                d01 d01Var2 = (d01) this.d;
                sl8Var.a(Long.valueOf(jArr[0]));
                d01Var2.dismiss();
                break;
            case 5:
                bt8 bt8Var = (bt8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!bt8Var.q1) {
                    Runnable runnable = bt8Var.z1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    er2 er2Var = new er2(context2, bt8Var.v1);
                    er2Var.A0(bt8Var.p1.a, 2);
                    er2Var.q1 = new rz((c6b) bt8Var, (Object) bitmap, (byte) 6);
                    er2Var.p1 = new ta6(bt8Var, (byte) 1);
                    er2Var.show();
                    break;
                }
                break;
            case 6:
                ji6 ji6Var = (ji6) this.b;
                d01 d01Var3 = (d01) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (ji6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ji6Var.b));
                        if (d01Var3 == null || (uz0Var = d01Var3.c) == null) {
                            x51.j(eVar2).j();
                        } else {
                            new x51(uz0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 7:
                lw6 lw6Var = (lw6) this.b;
                y66 y66Var = (y66) this.c;
                qp7 qp7Var = (qp7) this.d;
                lw6Var.getClass();
                y66Var.v();
                int i3 = qp7Var.a;
                if (lw6Var.c.getCurrentPosition() == lw6Var.w && (zp3Var = lw6Var.Q) != null) {
                    zp3Var.Y4(i3);
                    break;
                } else {
                    if (lw6Var.Q == null) {
                        lw6Var.B0(null);
                    }
                    lw6Var.P = Integer.valueOf(i3);
                    lw6Var.C0(lw6Var.w ? 1 : 0, true);
                    lw6Var.c.E(lw6Var.w ? 1 : 0);
                    break;
                }
            case 8:
                ri7 ri7Var = (ri7) this.b;
                wi7 wi7Var = (wi7) this.c;
                wi7 wi7Var2 = (wi7) this.d;
                xi7 xi7Var = ri7Var.g0;
                zh7 zh7Var = xi7Var.d;
                boolean z = zh7Var.l;
                boolean z2 = !z;
                zh7Var.l = z2;
                if (z) {
                    if (xi7Var.y) {
                        zh7Var.k = false;
                    }
                    xi7Var.y = false;
                } else if (!zh7Var.k) {
                    zh7Var.k = true;
                    xi7Var.y = true;
                }
                wi7Var.a(z2, true);
                wi7Var2.a(zh7Var.k, true);
                ri7Var.i();
                ri7Var.l(true);
                break;
            case 9:
                jk7 jk7Var = (jk7) this.b;
                dl.Q((Context) this.c, jk7Var.v1, new cs6(jk7Var, (byte) 17), (krd) this.d, 0).c1();
                break;
            case 10:
                d01[] d01VarArr = (d01[]) this.b;
                qhe qheVar = (qhe) this.c;
                String str = (String) this.d;
                d01 d01Var4 = d01VarArr[0];
                if (d01Var4 != null) {
                    d01Var4.dismiss();
                    d01VarArr[0] = null;
                    qheVar.a(str);
                    break;
                }
                break;
            case 11:
                z71 z71Var = (z71) this.b;
                d01[] d01VarArr2 = (d01[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!z71Var.U && (d01Var = d01VarArr2[0]) != null) {
                    d01Var.dismiss();
                    d01VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                qub qubVar = (qub) this.b;
                Context context3 = (Context) this.c;
                rn8 rn8Var = (rn8) this.d;
                if (!qubVar.h1) {
                    Runnable runnable3 = qubVar.q1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    er2 er2Var2 = new er2(context3, qubVar.m1);
                    qubVar.z1 = er2Var2;
                    er2Var2.A0(qubVar.g1.a, 2);
                    er2Var2.q1 = new rz((c6b) qubVar, (Object) rn8Var, (byte) 7);
                    er2Var2.p1 = new ue0(qubVar, rn8Var, b2);
                    er2Var2.show();
                    break;
                }
                break;
            case 13:
                an8 an8Var = (an8) this.b;
                ntb ntbVar = (ntb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                fn8 fn8Var = an8Var.x;
                fn8Var.r0(ntbVar, storyItem);
                an8 an8Var2 = fn8Var.X0;
                if (an8Var2 != null) {
                    an8Var2.a();
                    break;
                }
                break;
            case 14:
                an8 an8Var3 = (an8) this.b;
                c8 c8Var = (c8) this.c;
                ewb ewbVar = (ewb) this.d;
                c8Var.performHapticFeedback(3);
                x51 Y = x51.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, an.S2(qo6.M0(2131745495, null), -1, 0, new wi8(an8Var3, ewbVar, (byte) 5), null)).j();
                    break;
                }
                break;
            case 15:
                ((nn8) this.b).A0((TLRPC.ChatFull) this.c, (vo5) this.d);
                break;
            case 16:
                fu8 fu8Var = (fu8) this.b;
                Context context4 = (Context) this.c;
                krd krdVar3 = (krd) this.d;
                l35 l35Var = fu8Var.h;
                if (l35Var == null) {
                    l35 l35Var2 = new l35(context4, krdVar3, qo6.M0(2131743056, null), fu8Var.f);
                    fu8Var.h = l35Var2;
                    l35Var2.m(new vp8(fu8Var, b));
                    l35Var = fu8Var.h;
                    l35Var.o1 = fu8Var.n;
                }
                l35Var.show();
                break;
            case 17:
                kb9 kb9Var = (kb9) this.b;
                y66 y66Var2 = (y66) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                y66Var2.v();
                uya uyaVar = kb9Var.a;
                fb9 fb9Var = new fb9(kb9Var, savedStarGift, b4);
                HashMap hashMap = ob9.d0;
                uyaVar.i(fb9Var, null);
                break;
            case 18:
                r1e r1eVar = (r1e) this.b;
                p3a p3aVar = (p3a) this.c;
                qw9 qw9Var = (qw9) this.d;
                r1eVar.b();
                p3aVar.C(qw9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                cba cbaVar = (cba) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(cbaVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.m0();
                break;
            case 20:
                ((gla) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                qla qlaVar = (qla) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                y66 y66Var3 = (y66) this.d;
                hx0 hx0Var = new hx0(qlaVar, b);
                ema emaVar = qlaVar.b;
                new i54(hx0Var, emaVar.getContext(), emaVar.s, arrayList).show();
                y66Var3.v();
                break;
            case 22:
                fgb fgbVar = (fgb) this.b;
                final d01 d01Var5 = (d01) this.c;
                final z71 z71Var2 = (z71) this.d;
                d01Var5.e0 = false;
                z71Var2.setLoading(true);
                fgbVar.a(new qhe() { // from class: tgb
                    @Override // qhe
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final z71 z71Var3 = z71Var2;
                        final d01 d01Var6 = d01Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    an.i3(new Runnable() { // from class: vgb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            z71 z71Var4 = z71Var3;
                                            d01 d01Var7 = d01Var6;
                                            switch (b7) {
                                                case 0:
                                                    d01Var7.e0 = false;
                                                    z71Var4.setLoading(false);
                                                    break;
                                                default:
                                                    d01Var7.e0 = false;
                                                    z71Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    d01Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    an.i3(new Runnable() { // from class: vgb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            z71 z71Var4 = z71Var3;
                                            d01 d01Var7 = d01Var6;
                                            switch (b72) {
                                                case 0:
                                                    d01Var7.e0 = false;
                                                    z71Var4.setLoading(false);
                                                    break;
                                                default:
                                                    d01Var7.e0 = false;
                                                    z71Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    d01Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                dgb dgbVar = (dgb) this.b;
                final d01 d01Var6 = (d01) this.c;
                final z71 z71Var3 = (z71) this.d;
                d01Var6.e0 = false;
                z71Var3.setLoading(true);
                dgbVar.a(new qhe() { // from class: tgb
                    @Override // qhe
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final z71 z71Var32 = z71Var3;
                        final d01 d01Var62 = d01Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    an.i3(new Runnable() { // from class: vgb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            z71 z71Var4 = z71Var32;
                                            d01 d01Var7 = d01Var62;
                                            switch (b72) {
                                                case 0:
                                                    d01Var7.e0 = false;
                                                    z71Var4.setLoading(false);
                                                    break;
                                                default:
                                                    d01Var7.e0 = false;
                                                    z71Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    d01Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    an.i3(new Runnable() { // from class: vgb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            z71 z71Var4 = z71Var32;
                                            d01 d01Var7 = d01Var62;
                                            switch (b72) {
                                                case 0:
                                                    d01Var7.e0 = false;
                                                    z71Var4.setLoading(false);
                                                    break;
                                                default:
                                                    d01Var7.e0 = false;
                                                    z71Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    d01Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                x7e x7eVar = (x7e) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                no6 no6Var = (no6) this.d;
                a8e a8eVar = x7eVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = a8eVar.t1;
                z7e z7eVar = a8eVar.G1;
                if (!TextUtils.equals(str2, no6Var.f)) {
                    View view2 = z7eVar.d;
                    if (view2 == a8eVar.x1 || view2 == a8eVar.r1) {
                        a8eVar.u1 = a8eVar.t1;
                    }
                    v7e v7eVar = x7eVar.e;
                    String str3 = no6Var.f;
                    a8eVar.t1 = str3;
                    v7eVar.setText(a8e.B0(a8e.G0(str3, null, null)));
                    z7eVar.D(a8eVar.p1 != null ? a8eVar.q1 : a8eVar.w1);
                    a8e.L0(a8eVar.t1);
                    a8eVar.P0();
                    break;
                }
                break;
            case 25:
                qu1 qu1Var = (qu1) this.b;
                l9e l9eVar = (l9e) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = qu1Var.b;
                l9eVar.L(j2, true, false);
                TLRPC.Chat O0 = kq7.w1(qu1Var.a).O0(Long.valueOf(-j2));
                x51.b0(qu1Var.c).K(R.raw.msg_translate, an.X2(O0 != null ? yg2.V(O0) ? qo6.M0(2131743399, null) : qo6.M0(2131743397, null) : qo6.M0(2131743398, null)), qo6.M0(2131743334, null), new rud((Object) qu1Var, (Object) l9eVar, (byte) 16)).j();
                o8Var2.d(true);
                break;
            case 26:
                ((pxe) this.b).G0((Context) this.c, (u4b) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                y66 y66Var4 = (y66) this.d;
                l93 l93Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(l93Var.f, str4)) {
                    l93Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", l93Var.g()).apply();
                    } catch (Exception e2) {
                        mk4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    l93Var.b.Z();
                }
                y66Var4.v();
                break;
            default:
                j0f j0fVar = (j0f) this.b;
                df[] dfVarArr = (df[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                dfVarArr[0].dismiss();
                an.g(j0fVar.s);
                runnable5.run();
                break;
        }
    }
}
