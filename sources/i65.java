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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i65 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ i65(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        az0 az0Var;
        bp3 bp3Var;
        jz0 jz0Var;
        byte b = 3;
        byte b2 = 6;
        byte b3 = 2;
        final byte b4 = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                l65 l65Var = (l65) this.b;
                Context context = (Context) this.c;
                f6c f6cVar = (f6c) this.d;
                if (l65Var.z1.a == kk.a) {
                    new vgb(context, f6cVar).show();
                    break;
                }
                break;
            case 1:
                u75 u75Var = (u75) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                ms9 ms9Var = (ms9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    y56 I = y56.I(frameLayout, u75Var.K0, ms9Var);
                    c75 c75Var = new c75(Q, b5);
                    long j = ms9Var.r + ms9Var.s;
                    bb9 bb9Var = new bb9(c75Var, (byte) 19);
                    of9 of9Var = new of9(ms9Var, c75Var, (byte) 23);
                    if (ms9Var.n > 0 && j > 0) {
                        String M0 = on6.M0(2131750214, null);
                        String E = on6.E(ms9Var.n, ' ');
                        int i = j6c.z8;
                        int i2 = j6c.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i, i2, bb9Var);
                        I.a(R.drawable.menu_gram_24, null, on6.M0(2131750215, null), jk.j(j, kk.b).o(2).d(), i, i2, of9Var);
                        k95 k95Var = u75Var.D2;
                        if (k95Var == null) {
                            u75Var.M();
                            k95Var = new k95(u75Var.a1, pfe.l(u75Var.K0), u75Var.K0, cm.M(6.0f));
                            u75Var.D2 = k95Var;
                        }
                        if (!k95Var.d(ms9Var, ms9Var.getContent(), u75Var.M(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        bb9Var.run();
                        break;
                    } else {
                        of9Var.run();
                        break;
                    }
                }
                break;
            case 2:
                x75 x75Var = (x75) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                x75Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = on6.M0(2131749263, null);
                alertDialog$Builder.a.X = cm.V2(on6.M0(2131749264, null));
                alertDialog$Builder.j(on6.M0(2131749265, null), new b04((Object) x75Var, (byte) 29));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                mx7 mx7Var = (mx7) this.c;
                f6c f6cVar2 = (f6c) this.d;
                if (cm.g(jSONObject.optString("text"))) {
                    new d51(mx7Var.H, f6cVar2).i(on6.M0(2131742504, null)).j();
                    break;
                }
                break;
            case 4:
                lk8 lk8Var = (lk8) this.b;
                long[] jArr = (long[]) this.c;
                jz0 jz0Var2 = (jz0) this.d;
                lk8Var.a(Long.valueOf(jArr[0]));
                jz0Var2.dismiss();
                break;
            case 5:
                sr8 sr8Var = (sr8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!sr8Var.p1) {
                    Runnable runnable = sr8Var.y1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    jq2 jq2Var = new jq2(context2, sr8Var.u1);
                    jq2Var.y0(sr8Var.o1.a, 2);
                    jq2Var.q1 = new ty(sr8Var, bitmap, b2);
                    jq2Var.p1 = new t96(sr8Var, (byte) 1);
                    jq2Var.show();
                    break;
                }
                break;
            case 6:
                gh6 gh6Var = (gh6) this.b;
                jz0 jz0Var3 = (jz0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (gh6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gh6Var.b));
                        if (jz0Var3 == null || (az0Var = jz0Var3.c) == null) {
                            d51.j(eVar2).j();
                        } else {
                            new d51(az0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 7:
                iv6 iv6Var = (iv6) this.b;
                y56 y56Var = (y56) this.c;
                ko7 ko7Var = (ko7) this.d;
                iv6Var.getClass();
                y56Var.v();
                int i3 = ko7Var.a;
                if (iv6Var.c.getCurrentPosition() == iv6Var.w && (bp3Var = iv6Var.Q) != null) {
                    bp3Var.Y4(i3);
                    break;
                } else {
                    if (iv6Var.Q == null) {
                        iv6Var.B0(null);
                    }
                    iv6Var.P = Integer.valueOf(i3);
                    iv6Var.C0(iv6Var.w ? 1 : 0, true);
                    iv6Var.c.E(iv6Var.w ? 1 : 0);
                    break;
                }
            case 8:
                ph7 ph7Var = (ph7) this.b;
                uh7 uh7Var = (uh7) this.c;
                uh7 uh7Var2 = (uh7) this.d;
                vh7 vh7Var = ph7Var.g0;
                yg7 yg7Var = vh7Var.d;
                boolean z = yg7Var.l;
                boolean z2 = !z;
                yg7Var.l = z2;
                if (z) {
                    if (vh7Var.y) {
                        yg7Var.k = false;
                    }
                    vh7Var.y = false;
                } else if (!yg7Var.k) {
                    yg7Var.k = true;
                    vh7Var.y = true;
                }
                uh7Var.a(z2, true);
                uh7Var2.a(yg7Var.k, true);
                ph7Var.i();
                ph7Var.l(true);
                break;
            case 9:
                hj7 hj7Var = (hj7) this.b;
                ek.Q((Context) this.c, hj7Var.v1, new vw6(hj7Var, (byte) 13), (f6c) this.d, 0).m1();
                break;
            case 10:
                jz0[] jz0VarArr = (jz0[]) this.b;
                yvc yvcVar = (yvc) this.c;
                String str = (String) this.d;
                jz0 jz0Var4 = jz0VarArr[0];
                if (jz0Var4 != null) {
                    jz0Var4.dismiss();
                    jz0VarArr[0] = null;
                    yvcVar.a(str);
                    break;
                }
                break;
            case 11:
                f71 f71Var = (f71) this.b;
                jz0[] jz0VarArr2 = (jz0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!f71Var.U && (jz0Var = jz0VarArr2[0]) != null) {
                    jz0Var.dismiss();
                    jz0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                vsb vsbVar = (vsb) this.b;
                Context context3 = (Context) this.c;
                jm8 jm8Var = (jm8) this.d;
                if (!vsbVar.f1) {
                    Runnable runnable3 = vsbVar.o1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    jq2 jq2Var2 = new jq2(context3, vsbVar.k1);
                    vsbVar.x1 = jq2Var2;
                    jq2Var2.y0(vsbVar.e1.a, 2);
                    jq2Var2.q1 = new ty((m4b) vsbVar, (Object) jm8Var, (byte) 7);
                    jq2Var2.p1 = new wd0(vsbVar, jm8Var, b);
                    jq2Var2.show();
                    break;
                }
                break;
            case 13:
                sl8 sl8Var = (sl8) this.b;
                srb srbVar = (srb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                xl8 xl8Var = sl8Var.x;
                xl8Var.r0(srbVar, storyItem);
                sl8 sl8Var2 = xl8Var.X0;
                if (sl8Var2 != null) {
                    sl8Var2.a();
                    break;
                }
                break;
            case 14:
                sl8 sl8Var3 = (sl8) this.b;
                c8 c8Var = (c8) this.c;
                kub kubVar = (kub) this.d;
                c8Var.performHapticFeedback(3);
                d51 Y = d51.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, cm.Q2(on6.M0(2131745537, null), -1, 0, new ik8(sl8Var3, kubVar, b3), null)).j();
                    break;
                }
                break;
            case 15:
                ((fm8) this.b).y0((TLRPC.ChatFull) this.c, (xn5) this.d);
                break;
            case 16:
                ws8 ws8Var = (ws8) this.b;
                Context context4 = (Context) this.c;
                f6c f6cVar3 = (f6c) this.d;
                m25 m25Var = ws8Var.h;
                if (m25Var == null) {
                    m25 m25Var2 = new m25(context4, f6cVar3, on6.M0(2131743129, null), ws8Var.f);
                    ws8Var.h = m25Var2;
                    m25Var2.m(new pr8(ws8Var, b2));
                    m25Var = ws8Var.h;
                    m25Var.o1 = ws8Var.n;
                }
                m25Var.show();
                break;
            case 17:
                aa9 aa9Var = (aa9) this.b;
                y56 y56Var2 = (y56) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                y56Var2.v();
                mxa mxaVar = aa9Var.a;
                v99 v99Var = new v99(aa9Var, savedStarGift, b5);
                HashMap hashMap = ea9.d0;
                mxaVar.i(v99Var, null);
                break;
            case 18:
                igc igcVar = (igc) this.b;
                g2a g2aVar = (g2a) this.c;
                fv9 fv9Var = (fv9) this.d;
                igcVar.a();
                g2aVar.C(fv9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                w9a w9aVar = (w9a) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(w9aVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.l0();
                break;
            case 20:
                ((vja) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                fka fkaVar = (fka) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                y56 y56Var3 = (y56) this.d;
                nw0 nw0Var = new nw0(fkaVar, (byte) 12);
                uka ukaVar = fkaVar.b;
                new h44(nw0Var, ukaVar.getContext(), ukaVar.s, arrayList).show();
                y56Var3.v();
                break;
            case 22:
                neb nebVar = (neb) this.b;
                final jz0 jz0Var5 = (jz0) this.c;
                final f71 f71Var2 = (f71) this.d;
                jz0Var5.e0 = false;
                f71Var2.setLoading(true);
                nebVar.a(new yvc() { // from class: bfb
                    @Override // yvc
                    public final void a(Object obj) {
                        byte b6 = b4;
                        final f71 f71Var3 = f71Var2;
                        final jz0 jz0Var6 = jz0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    cm.g3(new Runnable() { // from class: dfb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            f71 f71Var4 = f71Var3;
                                            jz0 jz0Var7 = jz0Var6;
                                            switch (b8) {
                                                case 0:
                                                    jz0Var7.e0 = false;
                                                    f71Var4.setLoading(false);
                                                    break;
                                                default:
                                                    jz0Var7.e0 = false;
                                                    f71Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    jz0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b8 = 1;
                                    cm.g3(new Runnable() { // from class: dfb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            f71 f71Var4 = f71Var3;
                                            jz0 jz0Var7 = jz0Var6;
                                            switch (b82) {
                                                case 0:
                                                    jz0Var7.e0 = false;
                                                    f71Var4.setLoading(false);
                                                    break;
                                                default:
                                                    jz0Var7.e0 = false;
                                                    f71Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    jz0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                leb lebVar = (leb) this.b;
                final jz0 jz0Var6 = (jz0) this.c;
                final f71 f71Var3 = (f71) this.d;
                jz0Var6.e0 = false;
                f71Var3.setLoading(true);
                lebVar.a(new yvc() { // from class: bfb
                    @Override // yvc
                    public final void a(Object obj) {
                        byte b6 = b5;
                        final f71 f71Var32 = f71Var3;
                        final jz0 jz0Var62 = jz0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    cm.g3(new Runnable() { // from class: dfb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b7;
                                            f71 f71Var4 = f71Var32;
                                            jz0 jz0Var7 = jz0Var62;
                                            switch (b82) {
                                                case 0:
                                                    jz0Var7.e0 = false;
                                                    f71Var4.setLoading(false);
                                                    break;
                                                default:
                                                    jz0Var7.e0 = false;
                                                    f71Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    jz0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b8 = 1;
                                    cm.g3(new Runnable() { // from class: dfb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            f71 f71Var4 = f71Var32;
                                            jz0 jz0Var7 = jz0Var62;
                                            switch (b82) {
                                                case 0:
                                                    jz0Var7.e0 = false;
                                                    f71Var4.setLoading(false);
                                                    break;
                                                default:
                                                    jz0Var7.e0 = false;
                                                    f71Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    jz0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                omc omcVar = (omc) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                ln6 ln6Var = (ln6) this.d;
                rmc rmcVar = omcVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = rmcVar.t1;
                qmc qmcVar = rmcVar.G1;
                if (!TextUtils.equals(str2, ln6Var.f)) {
                    View view2 = qmcVar.d;
                    if (view2 == rmcVar.x1 || view2 == rmcVar.r1) {
                        rmcVar.u1 = rmcVar.t1;
                    }
                    mmc mmcVar = omcVar.e;
                    String str3 = ln6Var.f;
                    rmcVar.t1 = str3;
                    mmcVar.setText(rmc.A0(rmc.F0(str3, null, null, false)));
                    qmcVar.D(rmcVar.p1 != null ? rmcVar.q1 : rmcVar.w1);
                    rmc.K0(rmcVar.t1);
                    rmcVar.O0();
                    break;
                }
                break;
            case 25:
                au1 au1Var = (au1) this.b;
                boc bocVar = (boc) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = au1Var.b;
                bocVar.K(j2, true, false);
                TLRPC.Chat M02 = ep7.s1(au1Var.a).M0(Long.valueOf(-j2));
                d51.b0(au1Var.c).K(R.raw.msg_translate, cm.V2(M02 != null ? dg2.V(M02) ? on6.M0(2131743472, null) : on6.M0(2131743470, null) : on6.M0(2131743471, null)), on6.M0(2131743407, null), new nic((Object) au1Var, (Object) bocVar, (byte) 8)).j();
                o8Var2.d(true);
                break;
            case 26:
                ((vbd) this.b).G0((Context) this.c, (g3b) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                y56 y56Var4 = (y56) this.d;
                q83 q83Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(q83Var.f, str4)) {
                    q83Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", q83Var.g()).apply();
                    } catch (Exception e2) {
                        pj4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    q83Var.b.W();
                }
                y56Var4.v();
                break;
            default:
                ned nedVar = (ned) this.b;
                ee[] eeVarArr = (ee[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                eeVarArr[0].dismiss();
                cm.g(nedVar.s);
                runnable5.run();
                break;
        }
    }
}
