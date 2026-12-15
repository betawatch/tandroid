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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract class rb5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, rxb rxbVar) {
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(38.0f));
        ad0 ad0Var = new ad0((rxb) null);
        ad0Var.q(user);
        mf0Var.g(user, ad0Var);
        linearLayout.addView(mf0Var, x2f.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = cb5.v(context, charSequence, 20, rxbVar);
        v.setTypeface(bm.o());
        linearLayout.addView(v, x2f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = klc.p(user);
        if (TextUtils.isEmpty(p)) {
            linearLayout.addView(new View(context), x2f.o(-1, 12));
            return;
        }
        linearLayout.addView(cb5.g(context, "@" + p, rxbVar), x2f.t(-2, -2, 1, 36, 6, 36, 12));
    }

    public static void b(dr7 dr7Var, qb5 qb5Var) {
        dr7Var.c0 = false;
        dr7Var.x0 = new qu(qb5Var, (byte) 2);
        dr7Var.setOnDismissListener(new o1(qb5Var, (byte) 23));
        dr7Var.show();
        bm.g3(new pi4(qb5Var, dr7Var, (byte) 23), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final rxb rxbVar, ob5 ob5Var) {
        String M0;
        int i2;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
        final dr7 dr7Var = new dr7(context, rxbVar, new View[0]);
        dr7Var.z0(vxb.u0(vxb.U6, rxbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, fi6.V(null, null, 2131742749, klc.r(user)), rxbVar);
        LinearLayout i3 = ms9.i(context, 1);
        i3.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
        int M = bm.M(16.0f);
        int i4 = vxb.X5;
        ShapeDrawable Y = vxb.Y(M, vxb.u0(i4, rxbVar));
        tyb M2 = xyb.M(i4);
        i3.setBackground(Y);
        xyb.j(i3, Y, M2, null, rxbVar);
        TextView v = cb5.v(context, fi6.M0(equals ? 2131742543 : 2131742737, null), 14, rxbVar);
        v.setGravity(3);
        v.setTypeface(bm.o());
        xyb.X(v, equals ? vxb.F6 : vxb.k7, rxbVar);
        i3.addView(v, x2f.k(0.0f, 0.0f, 0.0f, equals ? 12.0f : 4.0f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i2 = 14;
        } else {
            M0 = fi6.M0(2131742736, null);
            i2 = 16;
        }
        TextView v2 = cb5.v(context, M0, i2, rxbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        i3.addView(v2, x2f.o(-1, -2));
        nb5 nb5Var = new nb5(context, ov7.q5);
        nb5Var.addView(i3);
        linearLayout.addView(nb5Var, x2f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        cr7 cr7Var = new cr7(context);
        cr7Var.getContent().addView(linearLayout, x2f.c(-2.0f, -1));
        dr7Var.y0(cr7Var);
        LinearLayout i5 = ms9.i(context, 1);
        if (equals) {
            TextView v3 = cb5.v(context, fi6.M0(2131742562, null), 14, rxbVar);
            v3.setGravity(3);
            xyb.X(v3, vxb.t6, rxbVar);
            i5.addView(v3, x2f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        o61 o61Var = new o61(rxbVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        o61Var.setText(fi6.M0(2131752564, null));
        final o61 i6 = c4c.i(24, rxbVar, context, true);
        i6.setText(fi6.M0(2131742545, null));
        linearLayout2.addView(o61Var, x2f.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i6, x2f.m(1.0f, 0, 44, 6, 0, 0));
        i5.addView(linearLayout2);
        dr7Var.A0(i5);
        final qb5 qb5Var = new qb5(dr7Var, ob5Var);
        final mj4 mj4Var = new mj4(qb5Var, i6, o61Var, (byte) 18);
        qb5Var.g = mj4Var;
        o61Var.setOnClickListener(new gb5(qb5Var, (byte) 1));
        i6.setOnClickListener(new View.OnClickListener() { // from class: mb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final qb5 qb5Var2 = qb5Var;
                if (qb5Var2.a() || qb5Var2.d) {
                    return;
                }
                qb5Var2.d = true;
                final o61 o61Var2 = i6;
                o61Var2.setLoading(true);
                final mj4 mj4Var2 = mj4Var;
                mj4Var2.run();
                final int i7 = i;
                final dr7 dr7Var2 = dr7Var;
                final rxb rxbVar2 = rxbVar;
                final String str2 = str;
                final JSONObject jSONObject2 = jSONObject;
                final TLRPC.User user2 = user;
                final c cVar = D;
                final byte[] bArr2 = bArr;
                cVar.F(true, false, false, new jmc() { // from class: ib5
                    @Override // jmc
                    public final void a(Object obj, Object obj2) {
                        qb5 qb5Var3 = qb5Var2;
                        o61 o61Var3 = o61Var2;
                        dr7 dr7Var3 = dr7Var2;
                        rxb rxbVar3 = rxbVar2;
                        mj4 mj4Var3 = mj4Var2;
                        c cVar2 = cVar;
                        String str3 = str2;
                        byte[] bArr3 = bArr2;
                        int i8 = i7;
                        TLRPC.User user3 = user2;
                        JSONObject jSONObject3 = jSONObject2;
                        w85 w85Var = (w85) obj;
                        String str4 = (String) obj2;
                        if (qb5Var3.e) {
                            return;
                        }
                        if (w85Var == null || str4 != null) {
                            qb5Var3.d = false;
                            o61Var3.setLoading(false);
                            if (str4 != null) {
                                m41.d0(str4, dr7Var3.E, rxbVar3);
                            }
                            mj4Var3.run();
                            return;
                        }
                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                            Utilities.e.b(new kl0(w85Var.b(), str3, bArr3, jSONObject3, "bot" + user3.id, ConnectionsManager.getInstance(i8).getCurrentTime(), qb5Var3, cVar2, (byte) 2));
                            return;
                        }
                        m41.c0(fi6.M0(2131742416, null));
                        qb5Var3.d = false;
                        if (!qb5Var3.f) {
                            qb5Var3.f = true;
                            qb5Var3.b.a();
                        }
                        if (qb5Var3.e) {
                            return;
                        }
                        qb5Var3.a.dismiss();
                    }
                });
            }
        });
        b(dr7Var, qb5Var);
        mj4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final bb5 bb5Var, final String str, final byte[] bArr, final rxb rxbVar, ob5 ob5Var) {
        final c D = c.D(i);
        char c = 0;
        final dr7 dr7Var = new dr7(context, rxbVar, new View[0]);
        dr7Var.z0(vxb.u0(vxb.U6, rxbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, fi6.V(null, null, 2131742748, klc.r(user)), rxbVar);
        l1d l1dVar = new l1d(context, R.drawable.wallet_card_info, 24);
        l1dVar.getCardHolderView().setMaxLines(2);
        l1dVar.getCardHolderView().setSingleLine(false);
        List<ab5> list = bb5Var.b;
        l1dVar.setCardHolder(h3d.b0(((ab5) list.get(0)).a));
        jo balanceView = l1dVar.getBalanceView();
        long j = bb5Var.c;
        balanceView.setText(cb5.j(j));
        l1dVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(l1dVar, x2f.o(-1, -2));
        LinearLayout F = cb5.F(context, fi6.M0(2131742760, null), rxbVar);
        for (ab5 ab5Var : list) {
            String M0 = fi6.M0((ab5Var.b == null || ab5Var.d != null) ? 2131742452 : 2131742706, null);
            Object[] objArr = new Object[1];
            objArr[c] = cb5.C(ab5Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(cb5.b(context, M0, fi6.V(null, null, 2131742447, objArr), cb5.a(-ab5Var.e), ab5Var.d, rxbVar), x2f.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        nb5 nb5Var = new nb5(context, ov7.O3);
        nb5Var.addView(linearLayout3);
        linearLayout.addView(nb5Var, x2f.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        cr7 cr7Var = new cr7(context);
        cr7Var.getContent().addView(linearLayout, x2f.c(-2.0f, -1));
        dr7Var.y0(cr7Var);
        LinearLayout i2 = ms9.i(context, 1);
        TextView v = cb5.v(context, null, 14, rxbVar);
        xyb.X(v, vxb.t6, rxbVar);
        i2.addView(v, x2f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
        o61 o61Var = new o61(rxbVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        o61Var.setText(fi6.M0(2131742696, null));
        linearLayout4.addView(o61Var, x2f.m(1.0f, 0, 44, 0, 6, 0));
        final o61 i3 = c4c.i(24, rxbVar, context, true);
        i3.setText(fi6.M0(2131742721, null));
        linearLayout4.addView(i3, x2f.m(1.0f, 0, 44, 6, 0, 0));
        i2.addView(linearLayout4);
        dr7Var.A0(i2);
        final qb5 qb5Var = new qb5(dr7Var, ob5Var);
        final int[] iArr = {0};
        final eb5 eb5Var = new eb5(qb5Var, i3, iArr, o61Var);
        Runnable[] runnableArr = {new wf7((Object) qb5Var, (Object) iArr, (Object) v, (Object) eb5Var, (Object) D, (Object) bb5Var, (byte) 16)};
        fb5 fb5Var = new fb5(iArr, D, bb5Var, runnableArr, (byte) 0);
        ov7.f(i).a(fb5Var, ov7.e4);
        qb5Var.h = new f33(i, (Object) fb5Var, (byte) 15);
        qb5Var.g = eb5Var;
        o61Var.setOnClickListener(new gb5(qb5Var, (byte) 0));
        i3.setOnClickListener(new View.OnClickListener() { // from class: hb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final qb5 qb5Var2 = qb5.this;
                if (qb5Var2.a() || qb5Var2.d) {
                    return;
                }
                int i4 = iArr[0];
                final int i5 = i;
                final rxb rxbVar2 = rxbVar;
                if (i4 == 2) {
                    z0d.P0(i5, rxbVar2, context);
                    return;
                }
                if (i4 == 1) {
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    final bb5 bb5Var2 = bb5Var;
                    long j2 = bb5Var2.a;
                    if (j2 != 0 && j2 <= connectionsManager.getCurrentTime()) {
                        m41.c0(fi6.M0(2131742415, null));
                        qb5Var2.d = false;
                        if (!qb5Var2.f) {
                            qb5Var2.f = true;
                            qb5Var2.b.a();
                        }
                        if (qb5Var2.e) {
                            return;
                        }
                        qb5Var2.a.dismiss();
                        return;
                    }
                    qb5Var2.d = true;
                    o61 o61Var2 = i3;
                    o61Var2.setLoading(true);
                    eb5 eb5Var2 = eb5Var;
                    eb5Var2.run();
                    final dr7 dr7Var2 = dr7Var;
                    final qv0 qv0Var = new qv0(qb5Var2, o61Var2, dr7Var2, rxbVar2, eb5Var2, (byte) 7);
                    final c cVar = D;
                    final String str2 = str;
                    final byte[] bArr2 = bArr;
                    final TLRPC.User user2 = user;
                    cVar.F(true, false, false, new jmc() { // from class: jb5
                        @Override // jmc
                        public final void a(Object obj, Object obj2) {
                            final qb5 qb5Var3 = qb5.this;
                            qv0 qv0Var2 = qv0Var;
                            final c cVar2 = cVar;
                            final String str3 = str2;
                            final byte[] bArr3 = bArr2;
                            final bb5 bb5Var3 = bb5Var2;
                            final TLRPC.User user3 = user2;
                            final int i6 = i5;
                            final dr7 dr7Var3 = dr7Var2;
                            final rxb rxbVar3 = rxbVar2;
                            w85 w85Var = (w85) obj;
                            String str4 = (String) obj2;
                            if (qb5Var3.e) {
                                return;
                            }
                            if (w85Var == null || str4 != null) {
                                qv0Var2.a(str4);
                                return;
                            }
                            if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                final WalletEngine2 walletEngine2 = cVar2.b;
                                if (walletEngine2 == null) {
                                    qv0Var2.a(fi6.M0(2131742416, null));
                                    return;
                                } else {
                                    final w85 b = w85Var.b();
                                    Utilities.e.b(new Runnable() { // from class: kb5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final w85 w85Var2 = w85.this;
                                            final String str5 = str3;
                                            final byte[] bArr4 = bArr3;
                                            final byte[] f = rb5.f(w85Var2, str5, bArr4);
                                            final qb5 qb5Var4 = qb5Var3;
                                            final WalletEngine2 walletEngine22 = walletEngine2;
                                            final bb5 bb5Var4 = bb5Var3;
                                            final TLRPC.User user4 = user3;
                                            final int i7 = i6;
                                            final c cVar3 = cVar2;
                                            final dr7 dr7Var4 = dr7Var3;
                                            final rxb rxbVar4 = rxbVar3;
                                            bm.f3(new Runnable() { // from class: lb5
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    qb5 qb5Var5 = qb5.this;
                                                    WalletEngine2 walletEngine23 = walletEngine22;
                                                    w85 w85Var3 = w85Var2;
                                                    bb5 bb5Var5 = bb5Var4;
                                                    TLRPC.User user5 = user4;
                                                    int i8 = i7;
                                                    c cVar4 = cVar3;
                                                    dr7 dr7Var5 = dr7Var4;
                                                    String str6 = str5;
                                                    byte[] bArr5 = bArr4;
                                                    byte[] bArr6 = f;
                                                    rxb rxbVar5 = rxbVar4;
                                                    try {
                                                        if (!qb5Var5.e) {
                                                            walletEngine23.prepareTonConnectTransfer(w85Var3, bb5Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new db5(i8, cVar4, dr7Var5, qb5Var5, str6, bArr5, bArr6, rxbVar5));
                                                        }
                                                    } finally {
                                                        w85Var3.close();
                                                    }
                                                }
                                            });
                                        }
                                    });
                                    return;
                                }
                            }
                            m41.c0(fi6.M0(2131742416, null));
                            qb5Var3.d = false;
                            if (!qb5Var3.f) {
                                qb5Var3.f = true;
                                qb5Var3.b.a();
                            }
                            if (qb5Var3.e) {
                                return;
                            }
                            qb5Var3.a.dismiss();
                        }
                    });
                }
            }
        });
        b(dr7Var, qb5Var);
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

    public static byte[] f(w85 w85Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(w85Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            zf4.g(e, true);
            return null;
        }
    }
}
