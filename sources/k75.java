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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k75 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k75(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        uz0 uz0Var;
        yp3 yp3Var;
        d01 d01Var;
        byte b = 12;
        byte b2 = 3;
        byte b3 = 2;
        final byte b4 = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                n75 n75Var = (n75) this.b;
                Context context = (Context) this.c;
                bqd bqdVar = (bqd) this.d;
                if (n75Var.z1.a == il.a) {
                    new nhb(context, bqdVar).show();
                    break;
                }
                break;
            case 1:
                w85 w85Var = (w85) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                xs9 xs9Var = (xs9) this.d;
                e R = LaunchActivity.R();
                if (R != null) {
                    w66 I = w66.I(frameLayout, w85Var.K0, xs9Var);
                    e85 e85Var = new e85(R, b5);
                    long j = xs9Var.r + xs9Var.s;
                    e89 e89Var = new e89(e85Var, (byte) 24);
                    eg9 eg9Var = new eg9(xs9Var, e85Var, (byte) 22);
                    if (xs9Var.n > 0 && j > 0) {
                        String M0 = oo6.M0(2131750167, null);
                        String E = oo6.E(xs9Var.n, ' ');
                        int i = fqd.z8;
                        int i2 = fqd.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i, i2, e89Var);
                        I.a(R.drawable.menu_gram_24, null, oo6.M0(2131750168, null), hl.j(j, il.b).o(2).d(), i, i2, eg9Var);
                        ma5 ma5Var = w85Var.D2;
                        if (ma5Var == null) {
                            w85Var.M();
                            ma5Var = new ma5(w85Var.a1, d0g.m(w85Var.K0), w85Var.K0, an.M(6.0f));
                            w85Var.D2 = ma5Var;
                        }
                        if (!ma5Var.e(xs9Var, xs9Var.getContent(), w85Var.M(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        e89Var.run();
                        break;
                    } else {
                        eg9Var.run();
                        break;
                    }
                }
                break;
            case 2:
                z85 z85Var = (z85) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                z85Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.V = oo6.M0(2131749220, null);
                alertDialog$Builder.a.X = an.X2(oo6.M0(2131749221, null));
                alertDialog$Builder.j(oo6.M0(2131749222, null), new s55(z85Var, b2));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                gy7 gy7Var = (gy7) this.c;
                bqd bqdVar2 = (bqd) this.d;
                if (an.g(jSONObject.optString("text"))) {
                    new w51(gy7Var.H, bqdVar2).i(oo6.M0(2131742431, null)).j();
                    break;
                }
                break;
            case 4:
                sk8 sk8Var = (sk8) this.b;
                long[] jArr = (long[]) this.c;
                d01 d01Var2 = (d01) this.d;
                sk8Var.a(Long.valueOf(jArr[0]));
                d01Var2.dismiss();
                break;
            case 5:
                bs8 bs8Var = (bs8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!bs8Var.q1) {
                    Runnable runnable = bs8Var.z1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    dr2 dr2Var = new dr2(context2, bs8Var.v1);
                    dr2Var.A0(bs8Var.p1.a, 2);
                    dr2Var.q1 = new rz((d5b) bs8Var, (Object) bitmap, (byte) 6);
                    dr2Var.p1 = new ra6(bs8Var, (byte) 1);
                    dr2Var.show();
                    break;
                }
                break;
            case 6:
                hi6 hi6Var = (hi6) this.b;
                d01 d01Var3 = (d01) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (hi6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", hi6Var.b));
                        if (d01Var3 == null || (uz0Var = d01Var3.c) == null) {
                            w51.j(eVar2).j();
                        } else {
                            new w51(uz0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 7:
                jw6 jw6Var = (jw6) this.b;
                w66 w66Var = (w66) this.c;
                cp7 cp7Var = (cp7) this.d;
                jw6Var.getClass();
                w66Var.v();
                int i3 = cp7Var.a;
                if (jw6Var.c.getCurrentPosition() == jw6Var.w && (yp3Var = jw6Var.Q) != null) {
                    yp3Var.Y4(i3);
                    break;
                } else {
                    if (jw6Var.Q == null) {
                        jw6Var.B0(null);
                    }
                    jw6Var.P = Integer.valueOf(i3);
                    jw6Var.C0(jw6Var.w ? 1 : 0, true);
                    jw6Var.c.E(jw6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                di7 di7Var = (di7) this.b;
                ii7 ii7Var = (ii7) this.c;
                ii7 ii7Var2 = (ii7) this.d;
                ji7 ji7Var = di7Var.g0;
                lh7 lh7Var = ji7Var.d;
                boolean z = lh7Var.l;
                boolean z2 = !z;
                lh7Var.l = z2;
                if (z) {
                    if (ji7Var.y) {
                        lh7Var.k = false;
                    }
                    ji7Var.y = false;
                } else if (!lh7Var.k) {
                    lh7Var.k = true;
                    ji7Var.y = true;
                }
                ii7Var.a(z2, true);
                ii7Var2.a(lh7Var.k, true);
                di7Var.i();
                di7Var.l(true);
                break;
            case 9:
                vj7 vj7Var = (vj7) this.b;
                dl.Q((Context) this.c, vj7Var.v1, new as6(vj7Var, (byte) 16), (bqd) this.d, 0).b1();
                break;
            case 10:
                d01[] d01VarArr = (d01[]) this.b;
                ege egeVar = (ege) this.c;
                String str = (String) this.d;
                d01 d01Var4 = d01VarArr[0];
                if (d01Var4 != null) {
                    d01Var4.dismiss();
                    d01VarArr[0] = null;
                    egeVar.a(str);
                    break;
                }
                break;
            case 11:
                y71 y71Var = (y71) this.b;
                d01[] d01VarArr2 = (d01[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!y71Var.U && (d01Var = d01VarArr2[0]) != null) {
                    d01Var.dismiss();
                    d01VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                rtb rtbVar = (rtb) this.b;
                Context context3 = (Context) this.c;
                rm8 rm8Var = (rm8) this.d;
                if (!rtbVar.h1) {
                    Runnable runnable3 = rtbVar.q1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    dr2 dr2Var2 = new dr2(context3, rtbVar.m1);
                    rtbVar.z1 = dr2Var2;
                    dr2Var2.A0(rtbVar.g1.a, 2);
                    dr2Var2.q1 = new rz((d5b) rtbVar, (Object) rm8Var, (byte) 7);
                    dr2Var2.p1 = new ue0(rtbVar, rm8Var, b2);
                    dr2Var2.show();
                    break;
                }
                break;
            case 13:
                am8 am8Var = (am8) this.b;
                osb osbVar = (osb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                fm8 fm8Var = am8Var.x;
                fm8Var.r0(osbVar, storyItem);
                am8 am8Var2 = fm8Var.X0;
                if (am8Var2 != null) {
                    am8Var2.a();
                    break;
                }
                break;
            case 14:
                am8 am8Var3 = (am8) this.b;
                c8 c8Var = (c8) this.c;
                gvb gvbVar = (gvb) this.d;
                c8Var.performHapticFeedback(3);
                w51 Y = w51.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, an.S2(oo6.M0(2131745495, null), -1, 0, new qk8(am8Var3, gvbVar, b3), null)).j();
                    break;
                }
                break;
            case 15:
                ((nm8) this.b).A0((TLRPC.ChatFull) this.c, (to5) this.d);
                break;
            case 16:
                ft8 ft8Var = (ft8) this.b;
                Context context4 = (Context) this.c;
                bqd bqdVar3 = (bqd) this.d;
                k35 k35Var = ft8Var.h;
                if (k35Var == null) {
                    k35 k35Var2 = new k35(context4, bqdVar3, oo6.M0(2131743056, null), ft8Var.f);
                    ft8Var.h = k35Var2;
                    k35Var2.m(new vo8(ft8Var, b));
                    k35Var = ft8Var.h;
                    k35Var.o1 = ft8Var.n;
                }
                k35Var.show();
                break;
            case 17:
                la9 la9Var = (la9) this.b;
                w66 w66Var2 = (w66) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                w66Var2.v();
                vxa vxaVar = la9Var.a;
                ga9 ga9Var = new ga9(la9Var, savedStarGift, b5);
                HashMap hashMap = pa9.d0;
                vxaVar.i(ga9Var, null);
                break;
            case 18:
                f0e f0eVar = (f0e) this.b;
                q2a q2aVar = (q2a) this.c;
                rv9 rv9Var = (rv9) this.d;
                f0eVar.b();
                q2aVar.C(rv9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                daa daaVar = (daa) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(daaVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.m0();
                break;
            case 20:
                ((gka) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                qka qkaVar = (qka) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                w66 w66Var3 = (w66) this.d;
                hx0 hx0Var = new hx0(qkaVar, b);
                ela elaVar = qkaVar.b;
                new h54(hx0Var, elaVar.getContext(), elaVar.s, arrayList).show();
                w66Var3.v();
                break;
            case 22:
                gfb gfbVar = (gfb) this.b;
                final d01 d01Var5 = (d01) this.c;
                final y71 y71Var2 = (y71) this.d;
                d01Var5.e0 = false;
                y71Var2.setLoading(true);
                gfbVar.a(new ege() { // from class: ufb
                    @Override // ege
                    public final void a(Object obj) {
                        byte b6 = b4;
                        final y71 y71Var3 = y71Var2;
                        final d01 d01Var6 = d01Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    an.i3(new Runnable() { // from class: wfb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            y71 y71Var4 = y71Var3;
                                            d01 d01Var7 = d01Var6;
                                            switch (b8) {
                                                case 0:
                                                    d01Var7.e0 = false;
                                                    y71Var4.setLoading(false);
                                                    break;
                                                default:
                                                    d01Var7.e0 = false;
                                                    y71Var4.setLoading(false);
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
                                    final byte b8 = 1;
                                    an.i3(new Runnable() { // from class: wfb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            y71 y71Var4 = y71Var3;
                                            d01 d01Var7 = d01Var6;
                                            switch (b82) {
                                                case 0:
                                                    d01Var7.e0 = false;
                                                    y71Var4.setLoading(false);
                                                    break;
                                                default:
                                                    d01Var7.e0 = false;
                                                    y71Var4.setLoading(false);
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
                efb efbVar = (efb) this.b;
                final d01 d01Var6 = (d01) this.c;
                final y71 y71Var3 = (y71) this.d;
                d01Var6.e0 = false;
                y71Var3.setLoading(true);
                efbVar.a(new ege() { // from class: ufb
                    @Override // ege
                    public final void a(Object obj) {
                        byte b6 = b5;
                        final y71 y71Var32 = y71Var3;
                        final d01 d01Var62 = d01Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    an.i3(new Runnable() { // from class: wfb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b7;
                                            y71 y71Var4 = y71Var32;
                                            d01 d01Var7 = d01Var62;
                                            switch (b82) {
                                                case 0:
                                                    d01Var7.e0 = false;
                                                    y71Var4.setLoading(false);
                                                    break;
                                                default:
                                                    d01Var7.e0 = false;
                                                    y71Var4.setLoading(false);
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
                                    final byte b8 = 1;
                                    an.i3(new Runnable() { // from class: wfb
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            y71 y71Var4 = y71Var32;
                                            d01 d01Var7 = d01Var62;
                                            switch (b82) {
                                                case 0:
                                                    d01Var7.e0 = false;
                                                    y71Var4.setLoading(false);
                                                    break;
                                                default:
                                                    d01Var7.e0 = false;
                                                    y71Var4.setLoading(false);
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
                l6e l6eVar = (l6e) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                lo6 lo6Var = (lo6) this.d;
                o6e o6eVar = l6eVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = o6eVar.t1;
                n6e n6eVar = o6eVar.G1;
                if (!TextUtils.equals(str2, lo6Var.f)) {
                    View view2 = n6eVar.d;
                    if (view2 == o6eVar.x1 || view2 == o6eVar.r1) {
                        o6eVar.u1 = o6eVar.t1;
                    }
                    j6e j6eVar = l6eVar.e;
                    String str3 = lo6Var.f;
                    o6eVar.t1 = str3;
                    j6eVar.setText(o6e.B0(o6e.G0(str3, null, null)));
                    n6eVar.D(o6eVar.p1 != null ? o6eVar.q1 : o6eVar.w1);
                    o6e.L0(o6eVar.t1);
                    o6eVar.P0();
                    break;
                }
                break;
            case 25:
                pu1 pu1Var = (pu1) this.b;
                z7e z7eVar = (z7e) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = pu1Var.b;
                z7eVar.L(j2, true, false);
                TLRPC.Chat O0 = wp7.w1(pu1Var.a).O0(Long.valueOf(-j2));
                w51.b0(pu1Var.c).K(R.raw.msg_translate, an.X2(O0 != null ? xg2.V(O0) ? oo6.M0(2131743399, null) : oo6.M0(2131743397, null) : oo6.M0(2131743398, null)), oo6.M0(2131743334, null), new vvd((Object) pu1Var, (Object) z7eVar, (byte) 13)).j();
                o8Var2.d(true);
                break;
            case 26:
                ((bwe) this.b).G0((Context) this.c, (v3b) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                w66 w66Var4 = (w66) this.d;
                k93 k93Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(k93Var.f, str4)) {
                    k93Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", k93Var.g()).apply();
                    } catch (Exception e2) {
                        lk4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    k93Var.b.Z();
                }
                w66Var4.v();
                break;
            default:
                vye vyeVar = (vye) this.b;
                df[] dfVarArr = (df[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                dfVarArr[0].dismiss();
                an.g(vyeVar.s);
                runnable5.run();
                break;
        }
    }
}
