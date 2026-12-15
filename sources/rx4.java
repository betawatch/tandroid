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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rx4 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rx4(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        my0 my0Var;
        nm3 nm3Var;
        vy0 vy0Var;
        byte b = 3;
        byte b2 = 12;
        final byte b3 = 1;
        final byte b4 = 0;
        switch (this.a) {
            case 0:
                sx4 sx4Var = (sx4) this.b;
                qu6 qu6Var = (qu6) this.c;
                ux4 ux4Var = (ux4) this.d;
                yx4 yx4Var = sx4Var.c;
                ArrayList arrayList = yx4Var.k0;
                if (arrayList.contains(qu6Var)) {
                    arrayList.remove(qu6Var);
                } else if (arrayList.size() + 1 > yx4Var.S) {
                    int i = -yx4Var.O;
                    yx4Var.O = i;
                    bm.D3(i, ux4Var, null);
                    gy0.E.a();
                    break;
                } else {
                    arrayList.add(qu6Var);
                }
                bm.Y3(yx4Var.d);
                yx4Var.k();
                break;
            case 1:
                e25 e25Var = (e25) this.b;
                Context context = (Context) this.c;
                rxb rxbVar = (rxb) this.d;
                if (e25Var.w1.a == jk.a) {
                    new w8b(context, rxbVar).show();
                    break;
                }
                break;
            case 2:
                n35 n35Var = (n35) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                jl9 jl9Var = (jl9) this.d;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    q06 I = q06.I(frameLayout, n35Var.H0, jl9Var);
                    v25 v25Var = new v25(Q, b4);
                    long j = jl9Var.r + jl9Var.s;
                    f49 f49Var = new f49(v25Var, (byte) 17);
                    ak9 ak9Var = new ak9(jl9Var, v25Var, (byte) 9);
                    if (jl9Var.n > 0 && j > 0) {
                        String M0 = fi6.M0(2131750238, null);
                        String E = fi6.E(jl9Var.n, ' ');
                        int i2 = vxb.z8;
                        int i3 = vxb.y8;
                        I.a(R.drawable.settings_stars, null, M0, E, i2, i3, f49Var);
                        I.a(R.drawable.menu_gram_24, null, fi6.M0(2131750239, null), ik.j(j, jk.b).o(2).d(), i2, i3, ak9Var);
                        s45 s45Var = n35Var.A2;
                        if (s45Var == null) {
                            n35Var.N();
                            s45Var = new s45(n35Var.X0, g4e.l(n35Var.H0), n35Var.H0, bm.M(6.0f));
                            n35Var.A2 = s45Var;
                        }
                        if (!s45Var.d(jl9Var, jl9Var.getContent(), n35Var.N(), I)) {
                            I.c0();
                            break;
                        }
                    } else if (j <= 0) {
                        f49Var.run();
                        break;
                    } else {
                        ak9Var.run();
                        break;
                    }
                }
                break;
            case 3:
                q35 q35Var = (q35) this.b;
                Activity activity = (Activity) this.c;
                e eVar = (e) this.d;
                q35Var.dismiss();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                alertDialog$Builder.a.S = fi6.M0(2131749299, null);
                alertDialog$Builder.a.U = bm.V2(fi6.M0(2131749300, null));
                alertDialog$Builder.j(fi6.M0(2131749301, null), new ex3(q35Var, (byte) 29));
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                eVar.showDialog(alertDialog$Builder.a);
                break;
            case 4:
                JSONObject jSONObject = (JSONObject) this.b;
                dr7 dr7Var = (dr7) this.c;
                rxb rxbVar2 = (rxb) this.d;
                if (bm.g(jSONObject.optString("text"))) {
                    new m41(dr7Var.E, rxbVar2).i(fi6.M0(2131742542, null)).j();
                    break;
                }
                break;
            case 5:
                od8 od8Var = (od8) this.b;
                long[] jArr = (long[]) this.c;
                vy0 vy0Var2 = (vy0) this.d;
                od8Var.a(Long.valueOf(jArr[0]));
                vy0Var2.dismiss();
                break;
            case 6:
                vk8 vk8Var = (vk8) this.b;
                Context context2 = (Context) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                if (!vk8Var.m1) {
                    Runnable runnable = vk8Var.v1;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    fp2 fp2Var = new fp2(context2, vk8Var.r1);
                    fp2Var.z0(vk8Var.l1.a, 2);
                    fp2Var.n1 = new oy((kwa) vk8Var, (Object) bitmap, (byte) 6);
                    fp2Var.m1 = new k46(vk8Var, (byte) 1);
                    fp2Var.show();
                    break;
                }
                break;
            case 7:
                xb6 xb6Var = (xb6) this.b;
                vy0 vy0Var3 = (vy0) this.c;
                e eVar2 = (e) this.d;
                try {
                    if (xb6Var.b != null) {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", xb6Var.b));
                        if (vy0Var3 == null || (my0Var = vy0Var3.c) == null) {
                            m41.j(eVar2).j();
                        } else {
                            new m41(my0Var, null).k(false).j();
                        }
                    }
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 8:
                wp6 wp6Var = (wp6) this.b;
                q06 q06Var = (q06) this.c;
                ni7 ni7Var = (ni7) this.d;
                wp6Var.getClass();
                q06Var.v();
                int i4 = ni7Var.a;
                if (wp6Var.c.getCurrentPosition() == wp6Var.w && (nm3Var = wp6Var.N) != null) {
                    nm3Var.R4(i4);
                    break;
                } else {
                    if (wp6Var.N == null) {
                        wp6Var.u0(null);
                    }
                    wp6Var.M = Integer.valueOf(i4);
                    wp6Var.v0(wp6Var.w ? 1 : 0, true);
                    wp6Var.c.E(wp6Var.w ? 1 : 0);
                    break;
                }
            case 9:
                sb7 sb7Var = (sb7) this.b;
                xb7 xb7Var = (xb7) this.c;
                xb7 xb7Var2 = (xb7) this.d;
                yb7 yb7Var = sb7Var.d0;
                bb7 bb7Var = yb7Var.d;
                boolean z = bb7Var.l;
                boolean z2 = !z;
                bb7Var.l = z2;
                if (z) {
                    if (yb7Var.y) {
                        bb7Var.k = false;
                    }
                    yb7Var.y = false;
                } else if (!bb7Var.k) {
                    bb7Var.k = true;
                    yb7Var.y = true;
                }
                xb7Var.a(z2, true);
                xb7Var2.a(bb7Var.k, true);
                sb7Var.i();
                sb7Var.l(true);
                break;
            case 10:
                ld7 ld7Var = (ld7) this.b;
                dk.Q((Context) this.c, ld7Var.s1, new rs6(ld7Var, b2), (rxb) this.d, 0).O2();
                break;
            case 11:
                vy0[] vy0VarArr = (vy0[]) this.b;
                qmc qmcVar = (qmc) this.c;
                String str = (String) this.d;
                vy0 vy0Var4 = vy0VarArr[0];
                if (vy0Var4 != null) {
                    vy0Var4.dismiss();
                    vy0VarArr[0] = null;
                    qmcVar.a(str);
                    break;
                }
                break;
            case 12:
                o61 o61Var = (o61) this.b;
                vy0[] vy0VarArr2 = (vy0[]) this.c;
                Runnable runnable2 = (Runnable) this.d;
                if (!o61Var.R && (vy0Var = vy0VarArr2[0]) != null) {
                    vy0Var.dismiss();
                    vy0VarArr2[0] = null;
                    runnable2.run();
                    break;
                }
                break;
            case 13:
                rkb rkbVar = (rkb) this.b;
                Context context3 = (Context) this.c;
                nf8 nf8Var = (nf8) this.d;
                if (!rkbVar.c1) {
                    Runnable runnable3 = rkbVar.l1;
                    if (runnable3 != null) {
                        runnable3.run();
                        break;
                    }
                } else {
                    fp2 fp2Var2 = new fp2(context3, rkbVar.h1);
                    rkbVar.u1 = fp2Var2;
                    fp2Var2.z0(rkbVar.b1.a, 2);
                    fp2Var2.n1 = new oy((kwa) rkbVar, (Object) nf8Var, (byte) 7);
                    fp2Var2.m1 = new ld0(rkbVar, nf8Var, b);
                    fp2Var2.show();
                    break;
                }
                break;
            case 14:
                we8 we8Var = (we8) this.b;
                pjb pjbVar = (pjb) this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                bf8 bf8Var = we8Var.x;
                bf8Var.r0(pjbVar, storyItem);
                we8 we8Var2 = bf8Var.U0;
                if (we8Var2 != null) {
                    we8Var2.a();
                    break;
                }
                break;
            case 15:
                we8 we8Var3 = (we8) this.b;
                c8 c8Var = (c8) this.c;
                gmb gmbVar = (gmb) this.d;
                c8Var.performHapticFeedback(3);
                m41 Y = m41.Y();
                if (Y != null) {
                    Y.Q(R.raw.ic_save_to_gallery, 36, bm.Q2(fi6.M0(2131745573, null), -1, 0, new p48(we8Var3, gmbVar, (byte) 19), null)).j();
                    break;
                }
                break;
            case 16:
                ((jf8) this.b).z0((TLRPC.ChatFull) this.c, (zi5) this.d);
                break;
            case 17:
                bm8 bm8Var = (bm8) this.b;
                Context context4 = (Context) this.c;
                rxb rxbVar3 = (rxb) this.d;
                gy4 gy4Var = bm8Var.h;
                if (gy4Var == null) {
                    gy4 gy4Var2 = new gy4(context4, rxbVar3, fi6.M0(2131743165, null), bm8Var.f);
                    bm8Var.h = gy4Var2;
                    gy4Var2.n(new dl8(bm8Var, (byte) 4));
                    gy4Var = bm8Var.h;
                    gy4Var.l1 = bm8Var.n;
                }
                gy4Var.show();
                break;
            case 18:
                c39 c39Var = (c39) this.b;
                q06 q06Var2 = (q06) this.c;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.d;
                q06Var2.v();
                ipa ipaVar = c39Var.a;
                x29 x29Var = new x29(c39Var, savedStarGift, b4);
                HashMap hashMap = g39.a0;
                ipaVar.i(x29Var, null);
                break;
            case 19:
                q7c q7cVar = (q7c) this.b;
                cv9 cv9Var = (cv9) this.c;
                co9 co9Var = (co9) this.d;
                q7cVar.a();
                cv9Var.C(co9Var);
                break;
            case 20:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) this.b;
                o8 o8Var = (o8) this.c;
                c2a c2aVar = (c2a) this.d;
                o8Var.d(true);
                LongSparseArray l = saveToGallerySettingsActivity.getUserConfig().l(saveToGallerySettingsActivity.a);
                l.remove(c2aVar.d);
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, l);
                saveToGallerySettingsActivity.f0();
                break;
            case 21:
                ((wba) this.b).a(view, (HashSet) this.c, (Runnable) this.d);
                break;
            case 22:
                gca gcaVar = (gca) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                q06 q06Var3 = (q06) this.d;
                zv0 zv0Var = new zv0(gcaVar, b2);
                uca ucaVar = gcaVar.b;
                new j14(zv0Var, ucaVar.getContext(), ucaVar.s, arrayList2).show();
                q06Var3.v();
                break;
            case 23:
                n6b n6bVar = (n6b) this.b;
                final vy0 vy0Var5 = (vy0) this.c;
                final o61 o61Var2 = (o61) this.d;
                vy0Var5.b0 = false;
                o61Var2.setLoading(true);
                n6bVar.a(new qmc() { // from class: b7b
                    @Override // qmc
                    public final void a(Object obj) {
                        byte b5 = b3;
                        final o61 o61Var3 = o61Var2;
                        final vy0 vy0Var6 = vy0Var5;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    bm.g3(new Runnable() { // from class: d7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b7 = b6;
                                            o61 o61Var4 = o61Var3;
                                            vy0 vy0Var7 = vy0Var6;
                                            switch (b7) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    vy0Var6.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    bm.g3(new Runnable() { // from class: d7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            o61 o61Var4 = o61Var3;
                                            vy0 vy0Var7 = vy0Var6;
                                            switch (b72) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    vy0Var6.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 24:
                l6b l6bVar = (l6b) this.b;
                final vy0 vy0Var6 = (vy0) this.c;
                final o61 o61Var3 = (o61) this.d;
                vy0Var6.b0 = false;
                o61Var3.setLoading(true);
                l6bVar.a(new qmc() { // from class: b7b
                    @Override // qmc
                    public final void a(Object obj) {
                        byte b5 = b4;
                        final o61 o61Var32 = o61Var3;
                        final vy0 vy0Var62 = vy0Var6;
                        Boolean bool = (Boolean) obj;
                        switch (b5) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    final byte b6 = 0;
                                    bm.g3(new Runnable() { // from class: d7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b6;
                                            o61 o61Var4 = o61Var32;
                                            vy0 vy0Var7 = vy0Var62;
                                            switch (b72) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    vy0Var62.dismiss();
                                    break;
                                }
                            default:
                                if (!bool.booleanValue()) {
                                    final byte b7 = 1;
                                    bm.g3(new Runnable() { // from class: d7b
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b72 = b7;
                                            o61 o61Var4 = o61Var32;
                                            vy0 vy0Var7 = vy0Var62;
                                            switch (b72) {
                                                case 0:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                                default:
                                                    vy0Var7.b0 = false;
                                                    o61Var4.setLoading(false);
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    break;
                                } else {
                                    vy0Var62.dismiss();
                                    break;
                                }
                        }
                    }
                });
                break;
            case 25:
                ndc ndcVar = (ndc) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                ci6 ci6Var = (ci6) this.d;
                qdc qdcVar = ndcVar.n;
                Runnable runnable4 = runnableArr[0];
                if (runnable4 != null) {
                    runnable4.run();
                }
                String str2 = qdcVar.q1;
                pdc pdcVar = qdcVar.D1;
                if (!TextUtils.equals(str2, ci6Var.f)) {
                    View view2 = pdcVar.d;
                    if (view2 == qdcVar.u1 || view2 == qdcVar.o1) {
                        qdcVar.r1 = qdcVar.q1;
                    }
                    ldc ldcVar = ndcVar.e;
                    String str3 = ci6Var.f;
                    qdcVar.q1 = str3;
                    ldcVar.setText(qdc.A0(qdc.F0(str3, null, null, false)));
                    pdcVar.D(qdcVar.m1 != null ? qdcVar.n1 : qdcVar.t1);
                    qdc.K0(qdcVar.q1);
                    qdcVar.O0();
                    break;
                }
                break;
            case 26:
                it1 it1Var = (it1) this.b;
                afc afcVar = (afc) this.c;
                o8 o8Var2 = (o8) this.d;
                long j2 = it1Var.b;
                afcVar.K(j2, true, false);
                TLRPC.Chat M02 = ij7.s1(it1Var.a).M0(Long.valueOf(-j2));
                m41.b0(it1Var.c).K(R.raw.msg_translate, bm.V2(M02 != null ? bf2.V(M02) ? fi6.M0(2131743508, null) : fi6.M0(2131743506, null) : fi6.M0(2131743507, null)), fi6.M0(2131743443, null), new zrb((Object) it1Var, (Object) afcVar, (byte) 21)).j();
                o8Var2.d(true);
                break;
            case 27:
                ((z0d) this.b).z0((Context) this.c, (fva) this.d, view);
                break;
            case 28:
                c cVar = (c) this.b;
                TL_wallet.currencyRate currencyrate = (TL_wallet.currencyRate) this.c;
                q06 q06Var4 = (q06) this.d;
                n73 n73Var = cVar.h;
                String str4 = currencyrate.currency;
                if (!TextUtils.equals(n73Var.f, str4)) {
                    n73Var.f = str4;
                    try {
                        a.b.getSharedPreferences("gram_wallet", 0).edit().putString("currency", n73Var.g()).apply();
                    } catch (Exception e2) {
                        zf4.e("[gram-wallet] failed to save currency prefs", e2);
                    }
                    n73Var.b.W();
                }
                q06Var4.v();
                break;
            default:
                r3d r3dVar = (r3d) this.b;
                de[] deVarArr = (de[]) this.c;
                Runnable runnable5 = (Runnable) this.d;
                deVarArr[0].dismiss();
                bm.g(r3dVar.s);
                runnable5.run();
                break;
        }
    }
}
