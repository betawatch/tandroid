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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class l35 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ l35(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        uy0 uy0Var;
        an3 an3Var;
        dz0 dz0Var;
        byte b = 7;
        byte b2 = 3;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                o35 o35Var = (o35) this.b;
                Context context = (Context) this.c;
                ule uleVar = (ule) this.d;
                if (o35Var.z1.a == vk.a) {
                    new b9b(context, uleVar).show();
                    break;
                }
                break;
            case 1:
                x45 x45Var = (x45) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                jm9 jm9Var = (jm9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    h16 I = h16.I(frameLayout, x45Var.K0, jm9Var);
                    e45 e45Var = new e45(R, b4);
                    long j = jm9Var.r + jm9Var.s;
                    gz8 gz8Var = new gz8(e45Var, (byte) 29);
                    n99 n99Var = new n99(jm9Var, e45Var, (byte) 27);
                    if (jm9Var.n > 0 && j > 0) {
                        String M0 = fj6.M0(2131750167, null);
                        String E = fj6.E(jm9Var.n, ' ');
                        int i = yle.z8;
                        int i2 = yle.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i, i2, gz8Var);
                        I.a(R.drawable.menu_gram_24, null, fj6.M0(2131750168, null), uk.j(j, vk.b).o(2).d(), i, i2, n99Var);
                        m65 m65Var = x45Var.D2;
                        if (m65Var == null) {
                            x45Var.N();
                            m65Var = new m65(x45Var.a1, awg.m(x45Var.K0), x45Var.K0, nm.M(6.0f));
                            x45Var.D2 = m65Var;
                        }
                        if (!m65Var.e(jm9Var, jm9Var.getContent(), x45Var.N(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        gz8Var.run();
                        break;
                    } else {
                        n99Var.run();
                        break;
                    }
                }
                break;
            case 2:
                au1 au1Var = (au1) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                au1Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = fj6.M0(2131749220, null);
                alertDialog$Builder.a.X = nm.X2(fj6.M0(2131749221, null));
                alertDialog$Builder.j(fj6.M0(2131749222, null), new t15(au1Var, b2));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                ts7 ts7Var = (ts7) this.c;
                ule uleVar2 = (ule) this.d;
                if (nm.g(jSONObject.optString("text"))) {
                    new v41(ts7Var.H, uleVar2).i(fj6.M0(2131742396, null)).j();
                    break;
                }
                break;
            case 4:
                hf8 hf8Var = (hf8) this.b;
                long[] jArr = (long[]) this.c;
                dz0 dz0Var2 = (dz0) this.d;
                hf8Var.a(Long.valueOf(jArr[0]));
                dz0Var2.dismiss();
                break;
            case 5:
                jm8 jm8Var = (jm8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!jm8Var.q1) {
                    Runnable runnable = jm8Var.z1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    qo2 qo2Var = new qo2(context2, jm8Var.v1);
                    qo2Var.A0(jm8Var.p1.a, 2);
                    qo2Var.q1 = new cz((vwa) jm8Var, (Object) bitmap, (byte) 6);
                    qo2Var.p1 = new x46(jm8Var, (byte) 1);
                    qo2Var.show();
                    break;
                }
                break;
            case 6:
                jc6 jc6Var = (jc6) this.b;
                dz0 dz0Var3 = (dz0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (jc6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", jc6Var.b));
                        if (dz0Var3 == null || (uy0Var = dz0Var3.c) == null) {
                            v41.j(eVar2).j();
                        } else {
                            new v41(uy0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 7:
                yq6 yq6Var = (yq6) this.b;
                h16 h16Var = (h16) this.c;
                sj7 sj7Var = (sj7) this.d;
                yq6Var.getClass();
                h16Var.v();
                int i3 = sj7Var.a;
                if (yq6Var.c.getCurrentPosition() == yq6Var.w && (an3Var = yq6Var.Q) != null) {
                    an3Var.Y4(i3);
                    break;
                } else {
                    if (yq6Var.Q == null) {
                        yq6Var.B0(null);
                    }
                    yq6Var.P = Integer.valueOf(i3);
                    yq6Var.C0(yq6Var.w ? 1 : 0, true);
                    yq6Var.c.E(yq6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                wc7 wc7Var = (wc7) this.b;
                bd7 bd7Var = (bd7) this.c;
                bd7 bd7Var2 = (bd7) this.d;
                cd7 cd7Var = wc7Var.g0;
                hc7 hc7Var = cd7Var.d;
                boolean z = hc7Var.l;
                boolean z2 = !z;
                hc7Var.l = z2;
                if (z) {
                    if (cd7Var.y) {
                        hc7Var.k = false;
                    }
                    cd7Var.y = false;
                } else if (!hc7Var.k) {
                    hc7Var.k = true;
                    cd7Var.y = true;
                }
                bd7Var.a(z2, true);
                bd7Var2.a(hc7Var.k, true);
                wc7Var.i();
                wc7Var.l(true);
                break;
            case 9:
                me7 me7Var = (me7) this.b;
                qk.Q((Context) this.c, me7Var.v1, new b96(me7Var, (byte) 19), (ule) this.d, 0).P();
                break;
            case 10:
                dz0[] dz0VarArr = (dz0[]) this.b;
                ubf ubfVar = (ubf) this.c;
                String str = (String) this.d;
                dz0 dz0Var4 = dz0VarArr[0];
                if (dz0Var4 != null) {
                    dz0Var4.dismiss();
                    dz0VarArr[0] = null;
                    ubfVar.a(str);
                    break;
                }
                break;
            case 11:
                w61 w61Var = (w61) this.b;
                dz0[] dz0VarArr2 = (dz0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!w61Var.U && (dz0Var = dz0VarArr2[0]) != null) {
                    dz0Var.dismiss();
                    dz0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                wkb wkbVar = (wkb) this.b;
                Context context3 = (Context) this.c;
                fh8 fh8Var = (fh8) this.d;
                if (!wkbVar.h1) {
                    Runnable runnable3 = wkbVar.q1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    qo2 qo2Var2 = new qo2(context3, wkbVar.m1);
                    wkbVar.z1 = qo2Var2;
                    qo2Var2.A0(wkbVar.g1.a, 2);
                    qo2Var2.q1 = new cz(wkbVar, fh8Var, b);
                    qo2Var2.p1 = new ce0(wkbVar, fh8Var, b2);
                    qo2Var2.show();
                    break;
                }
                break;
            case 13:
                og8 og8Var = (og8) this.b;
                vjb vjbVar = (vjb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                tg8 tg8Var = og8Var.x;
                tg8Var.r0(vjbVar, storyItem);
                og8 og8Var2 = tg8Var.X0;
                if (og8Var2 != null) {
                    og8Var2.a();
                    break;
                }
                break;
            case 14:
                og8 og8Var3 = (og8) this.b;
                a8 a8Var = (a8) this.c;
                lmb lmbVar = (lmb) this.d;
                a8Var.performHapticFeedback(3);
                v41 Y = v41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, nm.S2(fj6.M0(2131745462, null), -1, 0, new oc8(og8Var3, lmbVar, b), null)).j();
                    break;
                }
                break;
            case 15:
                ((bh8) this.b).A0((dxb) this.c, (lj5) this.d);
                break;
            case 16:
                mn8 mn8Var = (mn8) this.b;
                Context context4 = (Context) this.c;
                ule uleVar3 = (ule) this.d;
                lz4 lz4Var = mn8Var.h;
                if (lz4Var == null) {
                    lz4 lz4Var2 = new lz4(context4, uleVar3, fj6.M0(2131743022, null), mn8Var.f);
                    mn8Var.h = lz4Var2;
                    lz4Var2.m(new zh8(mn8Var, (byte) 16));
                    lz4Var = mn8Var.h;
                    lz4Var.o1 = mn8Var.n;
                }
                lz4Var.show();
                break;
            case 17:
                i49 i49Var = (i49) this.b;
                h16 h16Var2 = (h16) this.c;
                voc vocVar = (voc) this.d;
                h16Var2.v();
                eqa eqaVar = i49Var.a;
                d49 d49Var = new d49(i49Var, vocVar, b4);
                HashMap hashMap = l49.d0;
                eqaVar.i(d49Var, null);
                break;
            case 18:
                sve sveVar = (sve) this.b;
                bw9 bw9Var = (bw9) this.c;
                ep9 ep9Var = (ep9) this.d;
                sveVar.b();
                bw9Var.C(ep9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                m8 m8Var = (m8) this.c;
                f3a f3aVar = (f3a) this.d;
                m8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(f3aVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.m0();
                break;
            case 20:
                ((yca) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                ida idaVar = (ida) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                h16 h16Var3 = (h16) this.d;
                hw0 hw0Var = new hw0(idaVar, (byte) 12);
                wda wdaVar = idaVar.b;
                new f24(hw0Var, wdaVar.getContext(), wdaVar.s, arrayList).show();
                h16Var3.v();
                break;
            case 22:
                t6b t6bVar = (t6b) this.b;
                final dz0 dz0Var5 = (dz0) this.c;
                final w61 w61Var2 = (w61) this.d;
                dz0Var5.e0 = false;
                w61Var2.setLoading(true);
                t6bVar.a(new ubf() { // from class: i7b
                    @Override // ubf
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final w61 w61Var3 = w61Var2;
                        final dz0 dz0Var6 = dz0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    nm.i3(new Runnable() { // from class: k7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            w61 w61Var4 = w61Var3;
                                            dz0 dz0Var7 = dz0Var6;
                                            switch (b7) {
                                                case 0:
                                                    dz0Var7.e0 = false;
                                                    w61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    dz0Var7.e0 = false;
                                                    w61Var4.setLoading(false);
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
                                    nm.i3(new Runnable() { // from class: k7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            w61 w61Var4 = w61Var3;
                                            dz0 dz0Var7 = dz0Var6;
                                            switch (b72) {
                                                case 0:
                                                    dz0Var7.e0 = false;
                                                    w61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    dz0Var7.e0 = false;
                                                    w61Var4.setLoading(false);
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
                u6b u6bVar = (u6b) this.b;
                final dz0 dz0Var6 = (dz0) this.c;
                final w61 w61Var3 = (w61) this.d;
                dz0Var6.e0 = false;
                w61Var3.setLoading(true);
                u6bVar.a(new ubf() { // from class: i7b
                    @Override // ubf
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final w61 w61Var32 = w61Var3;
                        final dz0 dz0Var62 = dz0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    nm.i3(new Runnable() { // from class: k7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            w61 w61Var4 = w61Var32;
                                            dz0 dz0Var7 = dz0Var62;
                                            switch (b72) {
                                                case 0:
                                                    dz0Var7.e0 = false;
                                                    w61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    dz0Var7.e0 = false;
                                                    w61Var4.setLoading(false);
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
                                    nm.i3(new Runnable() { // from class: k7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            w61 w61Var4 = w61Var32;
                                            dz0 dz0Var7 = dz0Var62;
                                            switch (b72) {
                                                case 0:
                                                    dz0Var7.e0 = false;
                                                    w61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    dz0Var7.e0 = false;
                                                    w61Var4.setLoading(false);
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
                et1 et1Var = (et1) this.b;
                x3f x3fVar = (x3f) this.c;
                m8 m8Var2 = (m8) this.d;
                long j2 = et1Var.b;
                x3fVar.T(j2, true, false);
                bxb O0 = mk7.w1(et1Var.a).O0(Long.valueOf(-j2));
                v41.b0(et1Var.c).K(R.raw.msg_translate, nm.X2(O0 != null ? qe2.V(O0) ? fj6.M0(2131743365, null) : fj6.M0(2131743363, null) : fj6.M0(2131743364, null)), fj6.M0(2131743300, null), new lne((Object) et1Var, (Object) x3fVar, (byte) 17)).j();
                m8Var2.d(true);
                break;
            case 25:
                c cVar = (c) this.b;
                c0c c0cVar = (c0c) this.c;
                h16 h16Var4 = (h16) this.d;
                q63 q63Var = cVar.h;
                String str2 = c0cVar.currency;
                if (!TextUtils.equals(q63Var.f, str2)) {
                    q63Var.f = str2;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", q63Var.g()).apply();
                    } catch (Exception e2) {
                        ug4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    q63Var.b.Z();
                }
                h16Var4.v();
                break;
            case 26:
                ((wrf) this.b).G0((Context) this.c, (nva) this.d, view);
                break;
            default:
                puf pufVar = (puf) this.b;
                ze[] zeVarArr = (ze[]) this.c;
                Runnable runnable4 = (Runnable) this.d;
                zeVarArr[0].dismiss();
                nm.g(pufVar.s);
                runnable4.run();
                break;
        }
    }
}
