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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class az4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ az4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        px0 px0Var;
        yk3 yk3Var;
        yx0 yx0Var;
        byte b = 3;
        byte b2 = 29;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                dz4 dz4Var = (dz4) this.b;
                Context context = (Context) this.c;
                ysb ysbVar = (ysb) this.d;
                if (dz4Var.w1.a == oj.a) {
                    new c4b(context, ysbVar).show();
                    break;
                }
                break;
            case 1:
                n05 n05Var = (n05) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                lh9 lh9Var = (lh9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    ix5 I = ix5.I(frameLayout, n05Var.H0, lh9Var);
                    lh9Var.b(I, new vz4(Q, b4), new ug4((Object) n05Var, (Object) lh9Var, (Object) I, (byte) 10));
                    break;
                }
                break;
            case 2:
                q05 q05Var = (q05) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                q05Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = ve6.M0(2131749324, null);
                alertDialog$Builder.a.U = gl.T2(ve6.M0(2131749325, null));
                alertDialog$Builder.j(ve6.M0(2131749326, null), new pv3(q05Var, b2));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                fo7 fo7Var = (fo7) this.c;
                ysb ysbVar2 = (ysb) this.d;
                if (gl.g(jSONObject.optString("text"))) {
                    new p31(fo7Var.E, ysbVar2).i(ve6.M0(2131742632, null)).j();
                    break;
                }
                break;
            case 4:
                j98 j98Var = (j98) this.b;
                long[] jArr = (long[]) this.c;
                yx0 yx0Var2 = (yx0) this.d;
                j98Var.a(Long.valueOf(jArr[0]));
                yx0Var2.dismiss();
                break;
            case 5:
                tg8 tg8Var = (tg8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!tg8Var.B1) {
                    Runnable runnable = tg8Var.K1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    vn2 vn2Var = new vn2(context2, tg8Var.G1);
                    vn2Var.z0(tg8Var.A1.a, 2);
                    vn2Var.n1 = new px((wra) tg8Var, (Object) bitmap, (byte) 6);
                    vn2Var.m1 = new c16(tg8Var, (byte) 1);
                    vn2Var.show();
                    break;
                }
                break;
            case 6:
                m86 m86Var = (m86) this.b;
                yx0 yx0Var3 = (yx0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (m86Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", m86Var.b));
                        if (yx0Var3 == null || (px0Var = yx0Var3.c) == null) {
                            p31.j(eVar2).j();
                        } else {
                            new p31(px0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
                break;
            case 7:
                mm6 mm6Var = (mm6) this.b;
                ix5 ix5Var = (ix5) this.c;
                lf7 lf7Var = (lf7) this.d;
                mm6Var.getClass();
                ix5Var.v();
                int i = lf7Var.a;
                if (mm6Var.c.getCurrentPosition() == mm6Var.w && (yk3Var = mm6Var.N) != null) {
                    yk3Var.P4(i);
                    break;
                } else {
                    if (mm6Var.N == null) {
                        mm6Var.s0(null);
                    }
                    mm6Var.M = Integer.valueOf(i);
                    mm6Var.t0(mm6Var.w ? 1 : 0, true);
                    mm6Var.c.E(mm6Var.w ? 1 : 0);
                    break;
                }
                break;
            case 8:
                w87 w87Var = (w87) this.b;
                b97 b97Var = (b97) this.c;
                b97 b97Var2 = (b97) this.d;
                c97 c97Var = w87Var.d0;
                e87 e87Var = c97Var.d;
                boolean z = e87Var.l;
                boolean z2 = !z;
                e87Var.l = z2;
                if (z) {
                    if (c97Var.y) {
                        e87Var.k = false;
                    }
                    c97Var.y = false;
                } else if (!e87Var.k) {
                    e87Var.k = true;
                    c97Var.y = true;
                }
                b97Var.a(z2, true);
                b97Var2.a(e87Var.k, true);
                w87Var.i();
                w87Var.l(true);
                break;
            case 9:
                ka7 ka7Var = (ka7) this.b;
                ij.Q((Context) this.c, ka7Var.s1, new hp6(ka7Var, (byte) 12), (ysb) this.d, 0).W0();
                break;
            case 10:
                yx0[] yx0VarArr = (yx0[]) this.b;
                shc shcVar = (shc) this.c;
                String str = (String) this.d;
                yx0 yx0Var4 = yx0VarArr[0];
                if (yx0Var4 != null) {
                    yx0Var4.dismiss();
                    yx0VarArr[0] = null;
                    shcVar.a(str);
                    break;
                }
                break;
            case 11:
                o51 o51Var = (o51) this.b;
                yx0[] yx0VarArr2 = (yx0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!o51Var.R && (yx0Var = yx0VarArr2[0]) != null) {
                    yx0Var.dismiss();
                    yx0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                yfb yfbVar = (yfb) this.b;
                Context context3 = (Context) this.c;
                jb8 jb8Var = (jb8) this.d;
                if (!yfbVar.r1) {
                    Runnable runnable3 = yfbVar.A1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    vn2 vn2Var2 = new vn2(context3, yfbVar.w1);
                    yfbVar.J1 = vn2Var2;
                    vn2Var2.z0(yfbVar.q1.a, 2);
                    vn2Var2.n1 = new px((wra) yfbVar, (Object) jb8Var, (byte) 7);
                    vn2Var2.m1 = new mc0(yfbVar, jb8Var, b);
                    vn2Var2.show();
                    break;
                }
                break;
            case 13:
                ra8 ra8Var = (ra8) this.b;
                web webVar = (web) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                xa8 xa8Var = ra8Var.x;
                xa8Var.x0(webVar, storyItem);
                ra8 ra8Var2 = xa8Var.j1;
                if (ra8Var2 != null) {
                    ra8Var2.a();
                    break;
                }
                break;
            case 14:
                ra8 ra8Var3 = (ra8) this.b;
                a8 a8Var = (a8) this.c;
                nhb nhbVar = (nhb) this.d;
                a8Var.performHapticFeedback(3);
                p31 Y = p31.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, gl.O2(ve6.M0(2131745653, null), -1, 0, new l68(ra8Var3, nhbVar, (byte) 5), null)).j();
                    break;
                }
                break;
            case 15:
                ((fb8) this.b).z0((TLRPC.ChatFull) this.c, (sf5) this.d);
                break;
            case 16:
                xh8 xh8Var = (xh8) this.b;
                Context context4 = (Context) this.c;
                ysb ysbVar3 = (ysb) this.d;
                hw4 hw4Var = xh8Var.h;
                if (hw4Var == null) {
                    hw4 hw4Var2 = new hw4(context4, ysbVar3, ve6.M0(2131743254, null), xh8Var.f);
                    xh8Var.h = hw4Var2;
                    hw4Var2.n(new a78(xh8Var, (byte) 23));
                    hw4Var = xh8Var.h;
                    hw4Var.l1 = xh8Var.n;
                }
                hw4Var.show();
                break;
            case 17:
                sy8 sy8Var = (sy8) this.b;
                ix5 ix5Var2 = (ix5) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                ix5Var2.v();
                bla blaVar = sy8Var.a;
                ly8 ly8Var = new ly8(sy8Var, savedStarGift, b4);
                HashMap hashMap = wy8.V;
                blaVar.h(ly8Var, null);
                break;
            case 18:
                t2c t2cVar = (t2c) this.b;
                dr9 dr9Var = (dr9) this.c;
                ek9 ek9Var = (ek9) this.d;
                t2cVar.a();
                dr9Var.C(ek9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                m8 m8Var = (m8) this.c;
                by9 by9Var = (by9) this.d;
                m8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(by9Var.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.d0();
                break;
            case 20:
                ((w7a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                g8a g8aVar = (g8a) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ix5 ix5Var3 = (ix5) this.d;
                cv0 cv0Var = new cv0(g8aVar, (byte) 11);
                u8a u8aVar = g8aVar.b;
                new uz3(cv0Var, u8aVar.getContext(), u8aVar.s, arrayList).show();
                ix5Var3.v();
                break;
            case 22:
                u1b u1bVar = (u1b) this.b;
                final yx0 yx0Var5 = (yx0) this.c;
                final o51 o51Var2 = (o51) this.d;
                yx0Var5.b0 = false;
                o51Var2.setLoading(true);
                u1bVar.a(new shc() { // from class: j2b
                    @Override // shc
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final o51 o51Var3 = o51Var2;
                        final yx0 yx0Var6 = yx0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    gl.e3(new Runnable() { // from class: l2b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            o51 o51Var4 = o51Var3;
                                            yx0 yx0Var7 = yx0Var6;
                                            switch (b7) {
                                                case 0:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                                default:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    yx0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    gl.e3(new Runnable() { // from class: l2b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            o51 o51Var4 = o51Var3;
                                            yx0 yx0Var7 = yx0Var6;
                                            switch (b72) {
                                                case 0:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                                default:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    yx0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                r1b r1bVar = (r1b) this.b;
                final yx0 yx0Var6 = (yx0) this.c;
                final o51 o51Var3 = (o51) this.d;
                yx0Var6.b0 = false;
                o51Var3.setLoading(true);
                r1bVar.a(new shc() { // from class: j2b
                    @Override // shc
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final o51 o51Var32 = o51Var3;
                        final yx0 yx0Var62 = yx0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    gl.e3(new Runnable() { // from class: l2b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            o51 o51Var4 = o51Var32;
                                            yx0 yx0Var7 = yx0Var62;
                                            switch (b72) {
                                                case 0:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                                default:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    yx0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    gl.e3(new Runnable() { // from class: l2b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            o51 o51Var4 = o51Var32;
                                            yx0 yx0Var7 = yx0Var62;
                                            switch (b72) {
                                                case 0:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                                default:
                                                    yx0Var7.b0 = false;
                                                    o51Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    yx0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                r8c r8cVar = (r8c) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                se6 se6Var = (se6) this.d;
                u8c u8cVar = r8cVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = u8cVar.q1;
                t8c t8cVar = u8cVar.D1;
                if (!TextUtils.equals(str2, se6Var.f)) {
                    View view2 = t8cVar.d;
                    if (view2 == u8cVar.u1 || view2 == u8cVar.o1) {
                        u8cVar.r1 = u8cVar.q1;
                    }
                    p8c p8cVar = r8cVar.e;
                    String str3 = se6Var.f;
                    u8cVar.q1 = str3;
                    p8cVar.setText(u8c.z0(u8c.E0(str3, null, null)));
                    t8cVar.D(u8cVar.m1 != null ? u8cVar.n1 : u8cVar.t1);
                    u8c.J0(u8cVar.q1);
                    u8cVar.N0();
                    break;
                }
                break;
            case 25:
                ns1 ns1Var = (ns1) this.b;
                dac dacVar = (dac) this.c;
                m8 m8Var2 = (m8) this.d;
                long j = ns1Var.b;
                dacVar.J(j, true, false);
                TLRPC.Chat M0 = fg7.s1(ns1Var.a).M0(Long.valueOf(-j));
                p31.b0(ns1Var.c).K(R.raw.msg_translate, gl.T2(M0 != null ? ae2.V(M0) ? ve6.M0(2131743597, null) : ve6.M0(2131743595, null) : ve6.M0(2131743596, null)), ve6.M0(2131743532, null), new sdb(ns1Var, dacVar, b2)).j();
                m8Var2.d(true);
                break;
            case 26:
                ((cwc) this.b).x0((Context) this.c, (rqa) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                ix5 ix5Var4 = (ix5) this.d;
                y53 y53Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(y53Var.f, str4)) {
                    y53Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", y53Var.g()).apply();
                    } catch (Exception e2) {
                        ae4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    y53Var.b.W();
                }
                ix5Var4.v();
                break;
            default:
                vyc vycVar = (vyc) this.b;
                hd[] hdVarArr = (hd[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                hdVarArr[0].dismiss();
                gl.g(vycVar.s);
                runnable5.run();
                break;
        }
    }
}
