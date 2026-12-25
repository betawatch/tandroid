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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o75(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        yz0 yz0Var;
        eq3 eq3Var;
        h01 h01Var;
        byte b = 14;
        byte b2 = 3;
        byte b3 = 2;
        final byte b4 = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                r75 r75Var = (r75) this.b;
                Context context = (Context) this.c;
                z6c z6cVar = (z6c) this.d;
                if (r75Var.z1.a == kl.a) {
                    new uhb(context, z6cVar).show();
                    break;
                }
                break;
            case 1:
                b95 b95Var = (b95) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ct9 ct9Var = (ct9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    d76 I = d76.I(frameLayout, b95Var.K0, ct9Var);
                    i85 i85Var = new i85(R, b5);
                    long j = ct9Var.r + ct9Var.s;
                    s69 s69Var = new s69(i85Var, (byte) 26);
                    jg9 jg9Var = new jg9(ct9Var, i85Var, (byte) 23);
                    if (ct9Var.n > 0 && j > 0) {
                        String M0 = uo6.M0(2131750167, null);
                        String E = uo6.E(ct9Var.n, ' ');
                        int i = d7c.z8;
                        int i2 = d7c.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i, i2, s69Var);
                        I.a(R.drawable.menu_gram_24, null, uo6.M0(2131750168, null), jl.j(j, kl.b).o(2).d(), i, i2, jg9Var);
                        ra5 ra5Var = b95Var.D2;
                        if (ra5Var == null) {
                            b95Var.N();
                            ra5Var = new ra5(b95Var.a1, che.m(b95Var.K0), b95Var.K0, cn.M(6.0f));
                            b95Var.D2 = ra5Var;
                        }
                        if (!ra5Var.e(ct9Var, ct9Var.getContent(), b95Var.N(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        s69Var.run();
                        break;
                    } else {
                        jg9Var.run();
                        break;
                    }
                }
                break;
            case 2:
                e95 e95Var = (e95) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                e95Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = uo6.M0(2131749220, null);
                alertDialog$Builder.a.X = cn.W2(uo6.M0(2131749221, null));
                alertDialog$Builder.j(uo6.M0(2131749222, null), new w55(e95Var, b2));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                jy7 jy7Var = (jy7) this.c;
                z6c z6cVar2 = (z6c) this.d;
                if (cn.g(jSONObject.optString("text"))) {
                    new b61(jy7Var.H, z6cVar2).i(uo6.M0(2131742431, null)).j();
                    break;
                }
                break;
            case 4:
                xk8 xk8Var = (xk8) this.b;
                long[] jArr = (long[]) this.c;
                h01 h01Var2 = (h01) this.d;
                xk8Var.a(Long.valueOf(jArr[0]));
                h01Var2.dismiss();
                break;
            case 5:
                fs8 fs8Var = (fs8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!fs8Var.q1) {
                    Runnable runnable = fs8Var.z1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    kr2 kr2Var = new kr2(context2, fs8Var.v1);
                    kr2Var.A0(fs8Var.p1.a, 2);
                    kr2Var.q1 = new tz((k5b) fs8Var, (Object) bitmap, (byte) 6);
                    kr2Var.p1 = new ya6(fs8Var, (byte) 1);
                    kr2Var.show();
                    break;
                }
                break;
            case 6:
                ni6 ni6Var = (ni6) this.b;
                h01 h01Var3 = (h01) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (ni6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", ni6Var.b));
                        if (h01Var3 == null || (yz0Var = h01Var3.c) == null) {
                            b61.j(eVar2).j();
                        } else {
                            new b61(yz0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 7:
                pw6 pw6Var = (pw6) this.b;
                d76 d76Var = (d76) this.c;
                ip7 ip7Var = (ip7) this.d;
                pw6Var.getClass();
                d76Var.v();
                int i3 = ip7Var.a;
                if (pw6Var.c.getCurrentPosition() == pw6Var.w && (eq3Var = pw6Var.Q) != null) {
                    eq3Var.Y4(i3);
                    break;
                } else {
                    if (pw6Var.Q == null) {
                        pw6Var.B0(null);
                    }
                    pw6Var.P = Integer.valueOf(i3);
                    pw6Var.C0(pw6Var.w ? 1 : 0, true);
                    pw6Var.c.E(pw6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                mi7 mi7Var = (mi7) this.b;
                ri7 ri7Var = (ri7) this.c;
                ri7 ri7Var2 = (ri7) this.d;
                si7 si7Var = mi7Var.g0;
                uh7 uh7Var = si7Var.d;
                boolean z = uh7Var.l;
                boolean z2 = !z;
                uh7Var.l = z2;
                if (z) {
                    if (si7Var.y) {
                        uh7Var.k = false;
                    }
                    si7Var.y = false;
                } else if (!uh7Var.k) {
                    uh7Var.k = true;
                    si7Var.y = true;
                }
                ri7Var.a(z2, true);
                ri7Var2.a(uh7Var.k, true);
                mi7Var.i();
                mi7Var.l(true);
                break;
            case 9:
                ek7 ek7Var = (ek7) this.b;
                el.Q((Context) this.c, ek7Var.v1, new gs6(ek7Var, (byte) 16), (z6c) this.d, 0).v1();
                break;
            case 10:
                h01[] h01VarArr = (h01[]) this.b;
                cxc cxcVar = (cxc) this.c;
                String str = (String) this.d;
                h01 h01Var4 = h01VarArr[0];
                if (h01Var4 != null) {
                    h01Var4.dismiss();
                    h01VarArr[0] = null;
                    cxcVar.a(str);
                    break;
                }
                break;
            case 11:
                d81 d81Var = (d81) this.b;
                h01[] h01VarArr2 = (h01[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!d81Var.U && (h01Var = h01VarArr2[0]) != null) {
                    h01Var.dismiss();
                    h01VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                ytb ytbVar = (ytb) this.b;
                Context context3 = (Context) this.c;
                vm8 vm8Var = (vm8) this.d;
                if (!ytbVar.h1) {
                    Runnable runnable3 = ytbVar.q1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    kr2 kr2Var2 = new kr2(context3, ytbVar.m1);
                    ytbVar.z1 = kr2Var2;
                    kr2Var2.A0(ytbVar.g1.a, 2);
                    kr2Var2.q1 = new tz((k5b) ytbVar, (Object) vm8Var, (byte) 7);
                    kr2Var2.p1 = new we0(ytbVar, vm8Var, b2);
                    kr2Var2.show();
                    break;
                }
                break;
            case 13:
                em8 em8Var = (em8) this.b;
                wsb wsbVar = (wsb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                jm8 jm8Var = em8Var.x;
                jm8Var.r0(wsbVar, storyItem);
                em8 em8Var2 = jm8Var.X0;
                if (em8Var2 != null) {
                    em8Var2.a();
                    break;
                }
                break;
            case 14:
                em8 em8Var3 = (em8) this.b;
                c8 c8Var = (c8) this.c;
                nvb nvbVar = (nvb) this.d;
                c8Var.performHapticFeedback(3);
                b61 Y = b61.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, cn.R2(uo6.M0(2131745495, null), -1, 0, new vk8(em8Var3, nvbVar, b3), null)).j();
                    break;
                }
                break;
            case 15:
                ((rm8) this.b).A0((TLRPC.ChatFull) this.c, (ap5) this.d);
                break;
            case 16:
                jt8 jt8Var = (jt8) this.b;
                Context context4 = (Context) this.c;
                z6c z6cVar3 = (z6c) this.d;
                o35 o35Var = jt8Var.h;
                if (o35Var == null) {
                    o35 o35Var2 = new o35(context4, z6cVar3, uo6.M0(2131743056, null), jt8Var.f);
                    jt8Var.h = o35Var2;
                    o35Var2.m(new uo8(jt8Var, (byte) 14));
                    o35Var = jt8Var.h;
                    o35Var.o1 = jt8Var.n;
                }
                o35Var.show();
                break;
            case 17:
                pa9 pa9Var = (pa9) this.b;
                d76 d76Var2 = (d76) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                d76Var2.v();
                dya dyaVar = pa9Var.a;
                ka9 ka9Var = new ka9(pa9Var, savedStarGift, b5);
                HashMap hashMap = ta9.d0;
                dyaVar.i(ka9Var, null);
                break;
            case 18:
                ehc ehcVar = (ehc) this.b;
                v2a v2aVar = (v2a) this.c;
                xv9 xv9Var = (xv9) this.d;
                ehcVar.b();
                v2aVar.C(xv9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                kaa kaaVar = (kaa) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(kaaVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.l0();
                break;
            case 20:
                ((nka) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                xka xkaVar = (xka) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                d76 d76Var3 = (d76) this.d;
                lx0 lx0Var = new lx0(xkaVar, (byte) 12);
                mla mlaVar = xkaVar.b;
                new m54(lx0Var, mlaVar.getContext(), mlaVar.s, arrayList).show();
                d76Var3.v();
                break;
            case 22:
                mfb mfbVar = (mfb) this.b;
                final h01 h01Var5 = (h01) this.c;
                final d81 d81Var2 = (d81) this.d;
                h01Var5.e0 = false;
                d81Var2.setLoading(true);
                mfbVar.a(new cxc() { // from class: agb
                    @Override // cxc
                    public final void a(Object obj) {
                        byte b6 = b4;
                        final d81 d81Var3 = d81Var2;
                        final h01 h01Var6 = h01Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    cn.h3(new Runnable() { // from class: cgb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            d81 d81Var4 = d81Var3;
                                            h01 h01Var7 = h01Var6;
                                            switch (b8) {
                                                case 0:
                                                    h01Var7.e0 = false;
                                                    d81Var4.setLoading(false);
                                                    break;
                                                default:
                                                    h01Var7.e0 = false;
                                                    d81Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    h01Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b8 = 1;
                                    cn.h3(new Runnable() { // from class: cgb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            d81 d81Var4 = d81Var3;
                                            h01 h01Var7 = h01Var6;
                                            switch (b82) {
                                                case 0:
                                                    h01Var7.e0 = false;
                                                    d81Var4.setLoading(false);
                                                    break;
                                                default:
                                                    h01Var7.e0 = false;
                                                    d81Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    h01Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                kfb kfbVar = (kfb) this.b;
                final h01 h01Var6 = (h01) this.c;
                final d81 d81Var3 = (d81) this.d;
                h01Var6.e0 = false;
                d81Var3.setLoading(true);
                kfbVar.a(new cxc() { // from class: agb
                    @Override // cxc
                    public final void a(Object obj) {
                        byte b6 = b5;
                        final d81 d81Var32 = d81Var3;
                        final h01 h01Var62 = h01Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    cn.h3(new Runnable() { // from class: cgb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b7;
                                            d81 d81Var4 = d81Var32;
                                            h01 h01Var7 = h01Var62;
                                            switch (b82) {
                                                case 0:
                                                    h01Var7.e0 = false;
                                                    d81Var4.setLoading(false);
                                                    break;
                                                default:
                                                    h01Var7.e0 = false;
                                                    d81Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    h01Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b8 = 1;
                                    cn.h3(new Runnable() { // from class: cgb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            d81 d81Var4 = d81Var32;
                                            h01 h01Var7 = h01Var62;
                                            switch (b82) {
                                                case 0:
                                                    h01Var7.e0 = false;
                                                    d81Var4.setLoading(false);
                                                    break;
                                                default:
                                                    h01Var7.e0 = false;
                                                    d81Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    h01Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                lnc lncVar = (lnc) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                ro6 ro6Var = (ro6) this.d;
                onc oncVar = lncVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = oncVar.t1;
                nnc nncVar = oncVar.G1;
                if (!TextUtils.equals(str2, ro6Var.f)) {
                    View view2 = nncVar.d;
                    if (view2 == oncVar.x1 || view2 == oncVar.r1) {
                        oncVar.u1 = oncVar.t1;
                    }
                    jnc jncVar = lncVar.e;
                    String str3 = ro6Var.f;
                    oncVar.t1 = str3;
                    jncVar.setText(onc.B0(onc.G0(str3, null, null)));
                    nncVar.D(oncVar.p1 != null ? oncVar.q1 : oncVar.w1);
                    onc.L0(oncVar.t1);
                    oncVar.P0();
                    break;
                }
                break;
            case 25:
                vu1 vu1Var = (vu1) this.b;
                yoc yocVar = (yoc) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = vu1Var.b;
                yocVar.K(j2, true, false);
                TLRPC.Chat O0 = cq7.w1(vu1Var.a).O0(Long.valueOf(-j2));
                b61.b0(vu1Var.c).K(R.raw.msg_translate, cn.W2(O0 != null ? fh2.V(O0) ? uo6.M0(2131743399, null) : uo6.M0(2131743397, null) : uo6.M0(2131743398, null)), uo6.M0(2131743334, null), new wbc(vu1Var, yocVar, b)).j();
                o8Var2.d(true);
                break;
            case 26:
                ((ycd) this.b).G0((Context) this.c, (c4b) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                d76 d76Var4 = (d76) this.d;
                s93 s93Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(s93Var.f, str4)) {
                    s93Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", s93Var.g()).apply();
                    } catch (Exception e2) {
                        rk4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    s93Var.b.Z();
                }
                d76Var4.v();
                break;
            default:
                tfd tfdVar = (tfd) this.b;
                ef[] efVarArr = (ef[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                efVarArr[0].dismiss();
                cn.g(tfdVar.s);
                runnable5.run();
                break;
        }
    }
}
