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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ey4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        dy0 dy0Var;
        bl3 bl3Var;
        my0 my0Var;
        byte b = 3;
        byte b2 = 11;
        byte b3 = 2;
        final byte b4 = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                hy4 hy4Var = (hy4) this.b;
                Context context = (Context) this.c;
                wqb wqbVar = (wqb) this.d;
                if (hy4Var.A1.a == pk.a) {
                    new y1b(context, wqbVar).show();
                    break;
                }
                break;
            case 1:
                rz4 rz4Var = (rz4) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                kf9 kf9Var = (kf9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    bw5 G = bw5.G(frameLayout, rz4Var.J0, kf9Var);
                    kf9Var.b(G, new zy4(Q, b5), new wf4(rz4Var, kf9Var, G, b2));
                    break;
                }
                break;
            case 2:
                uz4 uz4Var = (uz4) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                uz4Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = nd6.M0(2131749300, null);
                alertDialog$Builder.a.U = hm.S2(nd6.M0(2131749301, null));
                alertDialog$Builder.j(nd6.M0(2131749302, null), new ux4(uz4Var, b3));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 3:
                JSONObject jSONObject = (JSONObject) this.b;
                ym7 ym7Var = (ym7) this.c;
                wqb wqbVar2 = (wqb) this.d;
                if (hm.g(jSONObject.optString("text"))) {
                    new d41(ym7Var.F, wqbVar2).i(nd6.M0(2131742608, null)).j();
                    break;
                }
                break;
            case 4:
                j78 j78Var = (j78) this.b;
                long[] jArr = (long[]) this.c;
                my0 my0Var2 = (my0) this.d;
                j78Var.a(Long.valueOf(jArr[0]));
                my0Var2.dismiss();
                break;
            case 5:
                re8 re8Var = (re8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!re8Var.B1) {
                    Runnable runnable = re8Var.K1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    zn2 zn2Var = new zn2(context2, re8Var.G1);
                    zn2Var.F0(re8Var.A1.a, 2);
                    zn2Var.r1 = new ry((spa) re8Var, (Object) bitmap, (byte) 6);
                    zn2Var.q1 = new wz5(re8Var, (byte) 1);
                    zn2Var.show();
                    break;
                }
                break;
            case 6:
                g76 g76Var = (g76) this.b;
                my0 my0Var3 = (my0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (g76Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", g76Var.b));
                        if (my0Var3 == null || (dy0Var = my0Var3.c) == null) {
                            d41.j(eVar2).j();
                        } else {
                            new d41(dy0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
                break;
            case 7:
                fl6 fl6Var = (fl6) this.b;
                bw5 bw5Var = (bw5) this.c;
                ee7 ee7Var = (ee7) this.d;
                fl6Var.getClass();
                bw5Var.u();
                int i = ee7Var.a;
                if (fl6Var.c.getCurrentPosition() == 0 && (bl3Var = fl6Var.M) != null) {
                    bl3Var.Q4(i);
                    break;
                } else {
                    if (fl6Var.M == null) {
                        fl6Var.t0(null);
                    }
                    fl6Var.L = Integer.valueOf(i);
                    fl6Var.u0(0, true);
                    fl6Var.c.F(0);
                    break;
                }
                break;
            case 8:
                n77 n77Var = (n77) this.b;
                s77 s77Var = (s77) this.c;
                s77 s77Var2 = (s77) this.d;
                t77 t77Var = n77Var.d0;
                w67 w67Var = t77Var.d;
                boolean z = w67Var.l;
                boolean z2 = !z;
                w67Var.l = z2;
                if (z) {
                    if (t77Var.y) {
                        w67Var.k = false;
                    }
                    t77Var.y = false;
                } else if (!w67Var.k) {
                    w67Var.k = true;
                    t77Var.y = true;
                }
                s77Var.a(z2, true);
                s77Var2.a(w67Var.k, true);
                n77Var.i();
                n77Var.l(true);
                break;
            case 9:
                d97 d97Var = (d97) this.b;
                jk.Q((Context) this.c, d97Var.w1, new lh6(d97Var, (byte) 15), (wqb) this.d, 0).p1();
                break;
            case 10:
                my0[] my0VarArr = (my0[]) this.b;
                rfc rfcVar = (rfc) this.c;
                String str = (String) this.d;
                my0 my0Var4 = my0VarArr[0];
                if (my0Var4 != null) {
                    my0Var4.dismiss();
                    my0VarArr[0] = null;
                    rfcVar.a(str);
                    break;
                }
                break;
            case 11:
                c61 c61Var = (c61) this.b;
                my0[] my0VarArr2 = (my0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!c61Var.R && (my0Var = my0VarArr2[0]) != null) {
                    my0Var.dismiss();
                    my0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 12:
                wdb wdbVar = (wdb) this.b;
                Context context3 = (Context) this.c;
                j98 j98Var = (j98) this.d;
                if (!wdbVar.r1) {
                    Runnable runnable3 = wdbVar.A1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    zn2 zn2Var2 = new zn2(context3, wdbVar.w1);
                    wdbVar.J1 = zn2Var2;
                    zn2Var2.F0(wdbVar.q1.a, 2);
                    zn2Var2.r1 = new ry((spa) wdbVar, (Object) j98Var, (byte) 7);
                    zn2Var2.q1 = new cd0(wdbVar, j98Var, b);
                    zn2Var2.show();
                    break;
                }
                break;
            case 13:
                r88 r88Var = (r88) this.b;
                ucb ucbVar = (ucb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                x88 x88Var = r88Var.x;
                x88Var.x0(ucbVar, storyItem);
                r88 r88Var2 = x88Var.j1;
                if (r88Var2 != null) {
                    r88Var2.a();
                    break;
                }
                break;
            case 14:
                r88 r88Var3 = (r88) this.b;
                a8 a8Var = (a8) this.c;
                lfb lfbVar = (lfb) this.d;
                a8Var.performHapticFeedback(3);
                d41 Y = d41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, hm.N2(nd6.M0(2131745629, null), -1, 0, new h78(r88Var3, lfbVar, b3), null)).j();
                    break;
                }
                break;
            case 15:
                ((f98) this.b).F0((TLRPC.ChatFull) this.c, (le5) this.d);
                break;
            case 16:
                vf8 vf8Var = (vf8) this.b;
                Context context4 = (Context) this.c;
                wqb wqbVar3 = (wqb) this.d;
                kv4 kv4Var = vf8Var.h;
                if (kv4Var == null) {
                    kv4 kv4Var2 = new kv4(context4, wqbVar3, nd6.M0(2131743230, null), vf8Var.f);
                    vf8Var.h = kv4Var2;
                    kv4Var2.n(new z48(vf8Var, (byte) 23));
                    kv4Var = vf8Var.h;
                    kv4Var.p1 = vf8Var.n;
                }
                kv4Var.show();
                break;
            case 17:
                qw8 qw8Var = (qw8) this.b;
                bw5 bw5Var2 = (bw5) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                bw5Var2.u();
                xia xiaVar = qw8Var.a;
                jw8 jw8Var = new jw8(qw8Var, savedStarGift, b5);
                HashMap hashMap = uw8.V;
                xiaVar.h(jw8Var, null);
                break;
            case 18:
                ds2 ds2Var = (ds2) this.b;
                cp9 cp9Var = (cp9) this.c;
                ci9 ci9Var = (ci9) this.d;
                ds2Var.m();
                cp9Var.C(ci9Var);
                break;
            case 19:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                m8 m8Var = (m8) this.c;
                bw9 bw9Var = (bw9) this.d;
                m8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(bw9Var.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.e0();
                break;
            case 20:
                ((t5a) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 21:
                d6a d6aVar = (d6a) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                bw5 bw5Var3 = (bw5) this.d;
                qv0 qv0Var = new qv0(d6aVar, b2);
                r6a r6aVar = d6aVar.b;
                new qz3(qv0Var, r6aVar.getContext(), r6aVar.s, arrayList).show();
                bw5Var3.u();
                break;
            case 22:
                rza rzaVar = (rza) this.b;
                final my0 my0Var5 = (my0) this.c;
                final c61 c61Var2 = (c61) this.d;
                my0Var5.c0 = false;
                c61Var2.setLoading(true);
                rzaVar.a(new rfc() { // from class: f0b
                    @Override // rfc
                    public final void a(Object obj) {
                        byte b6 = b4;
                        final c61 c61Var3 = c61Var2;
                        final my0 my0Var6 = my0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    hm.d3(new Runnable() { // from class: h0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b8 = b7;
                                            c61 c61Var4 = c61Var3;
                                            my0 my0Var7 = my0Var6;
                                            switch (b8) {
                                                case 0:
                                                    my0Var7.c0 = false;
                                                    c61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    my0Var7.c0 = false;
                                                    c61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    my0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b8 = 1;
                                    hm.d3(new Runnable() { // from class: h0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            c61 c61Var4 = c61Var3;
                                            my0 my0Var7 = my0Var6;
                                            switch (b82) {
                                                case 0:
                                                    my0Var7.c0 = false;
                                                    c61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    my0Var7.c0 = false;
                                                    c61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    my0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 23:
                oza ozaVar = (oza) this.b;
                final my0 my0Var6 = (my0) this.c;
                final c61 c61Var3 = (c61) this.d;
                my0Var6.c0 = false;
                c61Var3.setLoading(true);
                ozaVar.a(new rfc() { // from class: f0b
                    @Override // rfc
                    public final void a(Object obj) {
                        byte b6 = b5;
                        final c61 c61Var32 = c61Var3;
                        final my0 my0Var62 = my0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b6) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 0;
                                    hm.d3(new Runnable() { // from class: h0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b7;
                                            c61 c61Var4 = c61Var32;
                                            my0 my0Var7 = my0Var62;
                                            switch (b82) {
                                                case 0:
                                                    my0Var7.c0 = false;
                                                    c61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    my0Var7.c0 = false;
                                                    c61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    my0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b8 = 1;
                                    hm.d3(new Runnable() { // from class: h0b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b82 = b8;
                                            c61 c61Var4 = c61Var32;
                                            my0 my0Var7 = my0Var62;
                                            switch (b82) {
                                                case 0:
                                                    my0Var7.c0 = false;
                                                    c61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    my0Var7.c0 = false;
                                                    c61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    my0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                p6c p6cVar = (p6c) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                ld6 ld6Var = (ld6) this.d;
                s6c s6cVar = p6cVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = s6cVar.u1;
                r6c r6cVar = s6cVar.H1;
                if (!TextUtils.equals(str2, ld6Var.f)) {
                    View view2 = r6cVar.d;
                    if (view2 == s6cVar.y1 || view2 == s6cVar.s1) {
                        s6cVar.v1 = s6cVar.u1;
                    }
                    n6c n6cVar = p6cVar.e;
                    String str3 = ld6Var.f;
                    s6cVar.u1 = str3;
                    n6cVar.setText(s6c.F0(s6c.K0(str3, null, null)));
                    r6cVar.D(s6cVar.q1 != null ? s6cVar.r1 : s6cVar.x1);
                    s6c.P0(s6cVar.u1);
                    s6cVar.T0();
                    break;
                }
                break;
            case 25:
                at1 at1Var = (at1) this.b;
                b8c b8cVar = (b8c) this.c;
                m8 m8Var2 = (m8) this.d;
                long j = at1Var.b;
                b8cVar.J(j, true, false);
                TLRPC.Chat N0 = ye7.t1(at1Var.a).N0(Long.valueOf(-j));
                d41.b0(at1Var.c).K(R.raw.msg_translate, hm.S2(N0 != null ? de2.V(N0) ? nd6.M0(2131743573, null) : nd6.M0(2131743571, null) : nd6.M0(2131743572, null)), nd6.M0(2131743508, null), new wbb((Object) at1Var, (Object) b8cVar, (byte) 26)).j();
                m8Var2.d(true);
                break;
            case 26:
                ((ytc) this.b).y0((Context) this.c, (moa) this.d, view);
                break;
            case 27:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                bw5 bw5Var4 = (bw5) this.d;
                z53 z53Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(z53Var.f, str4)) {
                    z53Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", z53Var.g()).apply();
                    } catch (Exception e2) {
                        fd4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    z53Var.b.T();
                }
                bw5Var4.u();
                break;
            default:
                qwc qwcVar = (qwc) this.b;
                ie[] ieVarArr = (ie[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                ieVarArr[0].dismiss();
                hm.g(qwcVar.s);
                runnable5.run();
                break;
        }
    }
}
