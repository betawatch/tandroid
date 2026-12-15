// default package

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class ub5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, ayb aybVar) {
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(38.0f));
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.q(user);
        mf0Var.g(user, ad0Var);
        linearLayout.addView(mf0Var, j3f.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = fb5.v(context, charSequence, 20, aybVar);
        v.setTypeface(bm.o());
        linearLayout.addView(v, j3f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = tlc.p(user);
        if (TextUtils.isEmpty(p)) {
            linearLayout.addView(new View(context), j3f.o(-1, 12));
            return;
        }
        linearLayout.addView(fb5.g(context, "@" + p, aybVar), j3f.t(-2, -2, 1, 36, 6, 36, 12));
    }

    public static void b(hr7 hr7Var, tb5 tb5Var) {
        hr7Var.c0 = false;
        hr7Var.x0 = new qu(tb5Var, (byte) 2);
        hr7Var.setOnDismissListener(new o1(tb5Var, (byte) 23));
        hr7Var.show();
        bm.g3(new si4(tb5Var, hr7Var, (byte) 23), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final ayb aybVar, rb5 rb5Var) {
        String M0;
        int i2;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
        final hr7 hr7Var = new hr7(context, aybVar, new View[0]);
        hr7Var.z0(eyb.u0(eyb.U6, aybVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, ii6.V(null, null, 2131742749, tlc.r(user)), aybVar);
        LinearLayout i3 = qs9.i(context, 1);
        i3.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
        int M = bm.M(16.0f);
        int i4 = eyb.X5;
        ShapeDrawable Y = eyb.Y(M, eyb.u0(i4, aybVar));
        czb M2 = gzb.M(i4);
        i3.setBackground(Y);
        gzb.j(i3, Y, M2, null, aybVar);
        TextView v = fb5.v(context, ii6.M0(equals ? 2131742543 : 2131742737, null), 14, aybVar);
        v.setGravity(3);
        v.setTypeface(bm.o());
        gzb.X(v, equals ? eyb.F6 : eyb.k7, aybVar);
        i3.addView(v, j3f.k(0.0f, 0.0f, 0.0f, equals ? 12.0f : 4.0f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i2 = 14;
        } else {
            M0 = ii6.M0(2131742736, null);
            i2 = 16;
        }
        TextView v2 = fb5.v(context, M0, i2, aybVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        i3.addView(v2, j3f.o(-1, -2));
        qb5 qb5Var = new qb5(context, sv7.q5);
        qb5Var.addView(i3);
        linearLayout.addView(qb5Var, j3f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        gr7 gr7Var = new gr7(context);
        gr7Var.getContent().addView(linearLayout, j3f.c(-2.0f, -1));
        hr7Var.y0(gr7Var);
        LinearLayout i5 = qs9.i(context, 1);
        if (equals) {
            TextView v3 = fb5.v(context, ii6.M0(2131742562, null), 14, aybVar);
            v3.setGravity(3);
            gzb.X(v3, eyb.t6, aybVar);
            i5.addView(v3, j3f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        o61 o61Var = new o61(aybVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        o61Var.setText(ii6.M0(2131752564, null));
        final o61 i6 = l4c.i(24, aybVar, context, true);
        i6.setText(ii6.M0(2131742545, null));
        linearLayout2.addView(o61Var, j3f.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i6, j3f.m(1.0f, 0, 44, 6, 0, 0));
        i5.addView(linearLayout2);
        hr7Var.A0(i5);
        final tb5 tb5Var = new tb5(hr7Var, rb5Var);
        final pj4 pj4Var = new pj4(tb5Var, i6, o61Var, (byte) 18);
        tb5Var.g = pj4Var;
        o61Var.setOnClickListener(new jb5(tb5Var, (byte) 1));
        i6.setOnClickListener(new View.OnClickListener() { // from class: pb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final tb5 tb5Var2 = tb5Var;
                if (tb5Var2.a() || tb5Var2.d) {
                    return;
                }
                tb5Var2.d = true;
                final o61 o61Var2 = i6;
                o61Var2.setLoading(true);
                final pj4 pj4Var2 = pj4Var;
                pj4Var2.run();
                final int i7 = i;
                final hr7 hr7Var2 = hr7Var;
                final ayb aybVar2 = aybVar;
                final String str2 = str;
                final JSONObject jSONObject2 = jSONObject;
                final TLRPC.User user2 = user;
                final c cVar = D;
                final byte[] bArr2 = bArr;
                cVar.F(true, false, false, new smc() { // from class: lb5
                    @Override // smc
                    public final void a(Object obj, Object obj2) {
                        tb5 tb5Var3 = tb5Var2;
                        o61 o61Var3 = o61Var2;
                        hr7 hr7Var3 = hr7Var2;
                        ayb aybVar3 = aybVar2;
                        pj4 pj4Var3 = pj4Var2;
                        c cVar2 = cVar;
                        String str3 = str2;
                        byte[] bArr3 = bArr2;
                        int i8 = i7;
                        TLRPC.User user3 = user2;
                        JSONObject jSONObject3 = jSONObject2;
                        z85 z85Var = (z85) obj;
                        String str4 = (String) obj2;
                        if (tb5Var3.e) {
                            return;
                        }
                        if (z85Var == null || str4 != null) {
                            tb5Var3.d = false;
                            o61Var3.setLoading(false);
                            if (str4 != null) {
                                m41.d0(str4, hr7Var3.E, aybVar3);
                            }
                            pj4Var3.run();
                            return;
                        }
                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                            Utilities.e.b(new kl0(z85Var.b(), str3, bArr3, jSONObject3, "bot" + user3.id, ConnectionsManager.getInstance(i8).getCurrentTime(), tb5Var3, cVar2, (byte) 2));
                            return;
                        }
                        m41.c0(ii6.M0(2131742416, null));
                        tb5Var3.d = false;
                        if (!tb5Var3.f) {
                            tb5Var3.f = true;
                            tb5Var3.b.a();
                        }
                        if (tb5Var3.e) {
                            return;
                        }
                        tb5Var3.a.dismiss();
                    }
                });
            }
        });
        b(hr7Var, tb5Var);
        pj4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final eb5 eb5Var, final String str, final byte[] bArr, final ayb aybVar, rb5 rb5Var) {
        final c D = c.D(i);
        char c = 0;
        final hr7 hr7Var = new hr7(context, aybVar, new View[0]);
        hr7Var.z0(eyb.u0(eyb.U6, aybVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, ii6.V(null, null, 2131742748, tlc.r(user)), aybVar);
        w1d w1dVar = new w1d(context, R.drawable.wallet_card_info, 24);
        w1dVar.getCardHolderView().setMaxLines(2);
        w1dVar.getCardHolderView().setSingleLine(false);
        List<db5> list = eb5Var.b;
        w1dVar.setCardHolder(t3d.b0(((db5) list.get(0)).a));
        jo balanceView = w1dVar.getBalanceView();
        long j = eb5Var.c;
        balanceView.setText(fb5.j(j));
        w1dVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(w1dVar, j3f.o(-1, -2));
        LinearLayout F = fb5.F(context, ii6.M0(2131742760, null), aybVar);
        for (db5 db5Var : list) {
            String M0 = ii6.M0((db5Var.b == null || db5Var.d != null) ? 2131742452 : 2131742706, null);
            Object[] objArr = new Object[1];
            objArr[c] = fb5.C(db5Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(fb5.b(context, M0, ii6.V(null, null, 2131742447, objArr), fb5.a(-db5Var.e), db5Var.d, aybVar), j3f.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        qb5 qb5Var = new qb5(context, sv7.O3);
        qb5Var.addView(linearLayout3);
        linearLayout.addView(qb5Var, j3f.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        gr7 gr7Var = new gr7(context);
        gr7Var.getContent().addView(linearLayout, j3f.c(-2.0f, -1));
        hr7Var.y0(gr7Var);
        LinearLayout i2 = qs9.i(context, 1);
        TextView v = fb5.v(context, null, 14, aybVar);
        gzb.X(v, eyb.t6, aybVar);
        i2.addView(v, j3f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
        o61 o61Var = new o61(aybVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        o61Var.setText(ii6.M0(2131742696, null));
        linearLayout4.addView(o61Var, j3f.m(1.0f, 0, 44, 0, 6, 0));
        final o61 i3 = l4c.i(24, aybVar, context, true);
        i3.setText(ii6.M0(2131742721, null));
        linearLayout4.addView(i3, j3f.m(1.0f, 0, 44, 6, 0, 0));
        i2.addView(linearLayout4);
        hr7Var.A0(i2);
        final tb5 tb5Var = new tb5(hr7Var, rb5Var);
        final int[] iArr = {0};
        final hb5 hb5Var = new hb5(tb5Var, i3, iArr, o61Var);
        Runnable[] runnableArr = {new ag7((Object) tb5Var, (Object) iArr, (Object) v, (Object) hb5Var, (Object) D, (Object) eb5Var, (byte) 16)};
        ib5 ib5Var = new ib5(iArr, D, eb5Var, runnableArr, (byte) 0);
        sv7.f(i).a(ib5Var, sv7.e4);
        tb5Var.h = new f33(i, (Object) ib5Var, (byte) 15);
        tb5Var.g = hb5Var;
        o61Var.setOnClickListener(new jb5(tb5Var, (byte) 0));
        i3.setOnClickListener(new View.OnClickListener() { // from class: kb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final tb5 tb5Var2 = tb5.this;
                if (tb5Var2.a() || tb5Var2.d) {
                    return;
                }
                int i4 = iArr[0];
                final int i5 = i;
                final ayb aybVar2 = aybVar;
                if (i4 == 2) {
                    k1d.P0(i5, aybVar2, context);
                    return;
                }
                if (i4 == 1) {
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    final eb5 eb5Var2 = eb5Var;
                    long j2 = eb5Var2.a;
                    if (j2 != 0 && j2 <= connectionsManager.getCurrentTime()) {
                        m41.c0(ii6.M0(2131742415, null));
                        tb5Var2.d = false;
                        if (!tb5Var2.f) {
                            tb5Var2.f = true;
                            tb5Var2.b.a();
                        }
                        if (tb5Var2.e) {
                            return;
                        }
                        tb5Var2.a.dismiss();
                        return;
                    }
                    tb5Var2.d = true;
                    o61 o61Var2 = i3;
                    o61Var2.setLoading(true);
                    hb5 hb5Var2 = hb5Var;
                    hb5Var2.run();
                    final hr7 hr7Var2 = hr7Var;
                    final qv0 qv0Var = new qv0(tb5Var2, o61Var2, hr7Var2, aybVar2, hb5Var2, (byte) 7);
                    final c cVar = D;
                    final String str2 = str;
                    final byte[] bArr2 = bArr;
                    final TLRPC.User user2 = user;
                    cVar.F(true, false, false, new smc() { // from class: mb5
                        @Override // smc
                        public final void a(Object obj, Object obj2) {
                            final tb5 tb5Var3 = tb5.this;
                            qv0 qv0Var2 = qv0Var;
                            final c cVar2 = cVar;
                            final String str3 = str2;
                            final byte[] bArr3 = bArr2;
                            final eb5 eb5Var3 = eb5Var2;
                            final TLRPC.User user3 = user2;
                            final int i6 = i5;
                            final hr7 hr7Var3 = hr7Var2;
                            final ayb aybVar3 = aybVar2;
                            z85 z85Var = (z85) obj;
                            String str4 = (String) obj2;
                            if (tb5Var3.e) {
                                return;
                            }
                            if (z85Var == null || str4 != null) {
                                qv0Var2.a(str4);
                                return;
                            }
                            if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                final WalletEngine2 walletEngine2 = cVar2.b;
                                if (walletEngine2 == null) {
                                    qv0Var2.a(ii6.M0(2131742416, null));
                                    return;
                                } else {
                                    final z85 b = z85Var.b();
                                    Utilities.e.b(new Runnable() { // from class: nb5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final z85 z85Var2 = z85.this;
                                            final String str5 = str3;
                                            final byte[] bArr4 = bArr3;
                                            final byte[] f = ub5.f(z85Var2, str5, bArr4);
                                            final tb5 tb5Var4 = tb5Var3;
                                            final WalletEngine2 walletEngine22 = walletEngine2;
                                            final eb5 eb5Var4 = eb5Var3;
                                            final TLRPC.User user4 = user3;
                                            final int i7 = i6;
                                            final c cVar3 = cVar2;
                                            final hr7 hr7Var4 = hr7Var3;
                                            final ayb aybVar4 = aybVar3;
                                            bm.f3(new Runnable() { // from class: ob5
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    tb5 tb5Var5 = tb5.this;
                                                    WalletEngine2 walletEngine23 = walletEngine22;
                                                    z85 z85Var3 = z85Var2;
                                                    eb5 eb5Var5 = eb5Var4;
                                                    TLRPC.User user5 = user4;
                                                    int i8 = i7;
                                                    c cVar4 = cVar3;
                                                    hr7 hr7Var5 = hr7Var4;
                                                    String str6 = str5;
                                                    byte[] bArr5 = bArr4;
                                                    byte[] bArr6 = f;
                                                    ayb aybVar5 = aybVar4;
                                                    try {
                                                        if (!tb5Var5.e) {
                                                            walletEngine23.prepareTonConnectTransfer(z85Var3, eb5Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new gb5(i8, cVar4, hr7Var5, tb5Var5, str6, bArr5, bArr6, aybVar5));
                                                        }
                                                    } finally {
                                                        z85Var3.close();
                                                    }
                                                }
                                            });
                                        }
                                    });
                                    return;
                                }
                            }
                            m41.c0(ii6.M0(2131742416, null));
                            tb5Var3.d = false;
                            if (!tb5Var3.f) {
                                tb5Var3.f = true;
                                tb5Var3.b.a();
                            }
                            if (tb5Var3.e) {
                                return;
                            }
                            tb5Var3.a.dismiss();
                        }
                    });
                }
            }
        });
        b(hr7Var, tb5Var);
        runnableArr[0].run();
    }

    public static TL_wallet.tonConnectSession e() {
        TL_wallet.tonConnectSession tonconnectsession = new TL_wallet.tonConnectSession();
        byte[] bArr = new byte[32];
        SecureRandom secureRandom = Utilities.b;
        secureRandom.nextBytes(bArr);
        tonconnectsession.dapp_client_id = Utilities.f(bArr).toLowerCase(Locale.ROOT);
        byte[] bArr2 = new byte[32];
        tonconnectsession.nonce = bArr2;
        secureRandom.nextBytes(bArr2);
        return tonconnectsession;
    }

    public static byte[] f(z85 z85Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(z85Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            cg4.g(e, true);
            return null;
        }
    }
}
