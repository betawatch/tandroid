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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class f95 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, rtb rtbVar) {
        af0 af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(38.0f));
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.q(user);
        af0Var.g(user, oc0Var);
        linearLayout.addView(af0Var, sye.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = r85.v(context, charSequence, 20, rtbVar);
        v.setTypeface(ol.o());
        linearLayout.addView(v, sye.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = lhc.p(user);
        if (TextUtils.isEmpty(p)) {
            linearLayout.addView(new View(context), sye.o(-1, 12));
            return;
        }
        linearLayout.addView(r85.g(context, "@" + p, rtbVar), sye.t(-2, -2, 1, 36, 6, 36, 12));
    }

    public static void b(uo7 uo7Var, e95 e95Var) {
        uo7Var.c0 = false;
        uo7Var.x0 = new fu(e95Var, (byte) 2);
        uo7Var.setOnDismissListener(new o1(e95Var, (byte) 23));
        uo7Var.show();
        ol.e3(new ii4(e95Var, uo7Var, (byte) 19), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final rtb rtbVar, c95 c95Var) {
        String M0;
        int i2;
        final c D = c.D(i);
        boolean equals = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
        final uo7 uo7Var = new uo7(context, rtbVar, new View[0]);
        uo7Var.z0(wtb.v0(wtb.a7, rtbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, of6.V(null, null, 2131742833, lhc.r(user)), rtbVar);
        LinearLayout j = cn9.j(context, 1);
        j.setPadding(ol.M(20.0f), ol.M(16.0f), ol.M(20.0f), ol.M(16.0f));
        int M = ol.M(16.0f);
        int i3 = wtb.d6;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i3, rtbVar));
        qub M2 = uub.M(i3);
        j.setBackground(b0);
        uub.j(j, b0, M2, null, rtbVar);
        TextView v = r85.v(context, of6.M0(equals ? 2131742627 : 2131742821, null), 14, rtbVar);
        v.setGravity(3);
        v.setTypeface(ol.o());
        uub.X(v, equals ? wtb.L6 : wtb.q7, rtbVar);
        j.addView(v, sye.k(0.0f, 0.0f, 0.0f, equals ? 12.0f : 4.0f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i2 = 14;
        } else {
            M0 = of6.M0(2131742820, null);
            i2 = 16;
        }
        TextView v2 = r85.v(context, M0, i2, rtbVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, sye.o(-1, -2));
        b95 b95Var = new b95(context, ds7.q5);
        b95Var.addView(j);
        linearLayout.addView(b95Var, sye.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        to7 to7Var = new to7(context);
        to7Var.getContent().addView(linearLayout, sye.c(-2.0f, -1));
        uo7Var.y0(to7Var);
        LinearLayout j2 = cn9.j(context, 1);
        if (equals) {
            TextView v3 = r85.v(context, of6.M0(2131742646, null), 14, rtbVar);
            v3.setGravity(3);
            uub.X(v3, wtb.z6, rtbVar);
            j2.addView(v3, sye.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        a61 a61Var = new a61(rtbVar, context, true);
        a61Var.setRoundRadius(24);
        a61Var.e();
        a61Var.setText(of6.M0(2131752562, null));
        final a61 i4 = ttb.i(24, rtbVar, context, true);
        i4.setText(of6.M0(2131742629, null));
        linearLayout2.addView(a61Var, sye.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(i4, sye.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        uo7Var.A0(j2);
        final e95 e95Var = new e95(uo7Var, c95Var);
        final oh4 oh4Var = new oh4(e95Var, i4, a61Var, (byte) 20);
        e95Var.g = oh4Var;
        a61Var.setOnClickListener(new u85(e95Var, (byte) 1));
        i4.setOnClickListener(new View.OnClickListener() { // from class: a95
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final e95 e95Var2 = e95Var;
                if (e95Var2.a() || e95Var2.d) {
                    return;
                }
                e95Var2.d = true;
                final a61 a61Var2 = i4;
                a61Var2.setLoading(true);
                final oh4 oh4Var2 = oh4Var;
                oh4Var2.run();
                final int i5 = i;
                final uo7 uo7Var2 = uo7Var;
                final rtb rtbVar2 = rtbVar;
                final String str2 = str;
                final JSONObject jSONObject2 = jSONObject;
                final TLRPC.User user2 = user;
                final c cVar = D;
                final byte[] bArr2 = bArr;
                cVar.F(true, false, false, new iic() { // from class: w85
                    @Override // iic
                    public final void a(Object obj, Object obj2) {
                        e95 e95Var3 = e95Var2;
                        a61 a61Var3 = a61Var2;
                        uo7 uo7Var3 = uo7Var2;
                        rtb rtbVar3 = rtbVar2;
                        oh4 oh4Var3 = oh4Var2;
                        c cVar2 = cVar;
                        String str3 = str2;
                        byte[] bArr3 = bArr2;
                        int i6 = i5;
                        TLRPC.User user3 = user2;
                        JSONObject jSONObject3 = jSONObject2;
                        l65 l65Var = (l65) obj;
                        String str4 = (String) obj2;
                        if (e95Var3.e) {
                            return;
                        }
                        if (l65Var == null || str4 != null) {
                            e95Var3.d = false;
                            a61Var3.setLoading(false);
                            if (str4 != null) {
                                b41.d0(str4, uo7Var3.E, rtbVar3);
                            }
                            oh4Var3.run();
                            return;
                        }
                        if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                            Utilities.e.c(new xk0(l65Var.b(), str3, bArr3, jSONObject3, "bot" + user3.id, ConnectionsManager.getInstance(i6).getCurrentTime(), e95Var3, cVar2, (byte) 2));
                            return;
                        }
                        b41.c0(of6.M0(2131742503, null));
                        e95Var3.d = false;
                        if (!e95Var3.f) {
                            e95Var3.f = true;
                            e95Var3.b.a();
                        }
                        if (e95Var3.e) {
                            return;
                        }
                        e95Var3.a.dismiss();
                    }
                });
            }
        });
        b(uo7Var, e95Var);
        oh4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final q85 q85Var, final String str, final byte[] bArr, final rtb rtbVar, c95 c95Var) {
        final c D = c.D(i);
        char c = 0;
        final uo7 uo7Var = new uo7(context, rtbVar, new View[0]);
        uo7Var.z0(wtb.v0(wtb.a7, rtbVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, of6.V(null, null, 2131742832, lhc.r(user)), rtbVar);
        kxc kxcVar = new kxc(context, R.drawable.wallet_card_info, 24);
        kxcVar.getCardHolderView().setMaxLines(2);
        kxcVar.getCardHolderView().setSingleLine(false);
        List<p85> list = q85Var.b;
        kxcVar.setCardHolder(gzc.a0(((p85) list.get(0)).a));
        un balanceView = kxcVar.getBalanceView();
        long j = q85Var.c;
        balanceView.setText(r85.j(j));
        kxcVar.getUsdBalanceView().setText(D.q(j, false));
        linearLayout.addView(kxcVar, sye.o(-1, -2));
        LinearLayout F = r85.F(context, of6.M0(2131742844, null), rtbVar);
        for (p85 p85Var : list) {
            String M0 = of6.M0((p85Var.b == null || p85Var.d != null) ? 2131742539 : 2131742790, null);
            Object[] objArr = new Object[1];
            objArr[c] = r85.C(p85Var.a);
            LinearLayout linearLayout2 = F;
            linearLayout2.addView(r85.b(context, M0, of6.V(null, null, 2131742534, objArr), r85.a(-p85Var.e), p85Var.d, rtbVar), sye.o(-1, -2));
            F = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F;
        b95 b95Var = new b95(context, ds7.O3);
        b95Var.addView(linearLayout3);
        linearLayout.addView(b95Var, sye.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        to7 to7Var = new to7(context);
        to7Var.getContent().addView(linearLayout, sye.c(-2.0f, -1));
        uo7Var.y0(to7Var);
        LinearLayout j2 = cn9.j(context, 1);
        TextView v = r85.v(context, null, 14, rtbVar);
        uub.X(v, wtb.z6, rtbVar);
        j2.addView(v, sye.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(16.0f));
        a61 a61Var = new a61(rtbVar, context, true);
        a61Var.setRoundRadius(24);
        a61Var.e();
        a61Var.setText(of6.M0(2131742780, null));
        linearLayout4.addView(a61Var, sye.m(1.0f, 0, 44, 0, 6, 0));
        final a61 i2 = ttb.i(24, rtbVar, context, true);
        i2.setText(of6.M0(2131742805, null));
        linearLayout4.addView(i2, sye.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        uo7Var.A0(j2);
        final e95 e95Var = new e95(uo7Var, c95Var);
        final int[] iArr = {0};
        final cp1 cp1Var = new cp1(e95Var, i2, iArr, a61Var, (byte) 29);
        final Runnable[] runnableArr = {new bd7((Object) e95Var, (Object) iArr, (Object) v, (Object) cp1Var, (Object) D, (Object) q85Var, (byte) 16)};
        zr7 zr7Var = new zr7() { // from class: t85
            @Override // zr7
            public final void didReceivedNotification(int i3, int i4, Object[] objArr2) {
                if (iArr[0] != 2 || D.A() < q85Var.c) {
                    return;
                }
                runnableArr[0].run();
            }
        };
        ds7.f(i).a(zr7Var, ds7.c4);
        e95Var.h = new en3(i, (Object) zr7Var, (byte) 14);
        e95Var.g = cp1Var;
        a61Var.setOnClickListener(new u85(e95Var, (byte) 0));
        i2.setOnClickListener(new View.OnClickListener() { // from class: v85
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final e95 e95Var2 = e95.this;
                if (e95Var2.a() || e95Var2.d) {
                    return;
                }
                int i3 = iArr[0];
                final int i4 = i;
                final rtb rtbVar2 = rtbVar;
                if (i3 == 2) {
                    xwc.O0(i4, rtbVar2, context);
                    return;
                }
                if (i3 == 1) {
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i4);
                    final q85 q85Var2 = q85Var;
                    long j3 = q85Var2.a;
                    if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                        b41.c0(of6.M0(2131742502, null));
                        e95Var2.d = false;
                        if (!e95Var2.f) {
                            e95Var2.f = true;
                            e95Var2.b.a();
                        }
                        if (e95Var2.e) {
                            return;
                        }
                        e95Var2.a.dismiss();
                        return;
                    }
                    e95Var2.d = true;
                    a61 a61Var2 = i2;
                    a61Var2.setLoading(true);
                    cp1 cp1Var2 = cp1Var;
                    cp1Var2.run();
                    final uo7 uo7Var2 = uo7Var;
                    final fv0 fv0Var = new fv0(e95Var2, a61Var2, uo7Var2, rtbVar2, cp1Var2, (byte) 7);
                    final c cVar = D;
                    final String str2 = str;
                    final byte[] bArr2 = bArr;
                    final TLRPC.User user2 = user;
                    cVar.F(true, false, false, new iic() { // from class: x85
                        @Override // iic
                        public final void a(Object obj, Object obj2) {
                            final e95 e95Var3 = e95.this;
                            fv0 fv0Var2 = fv0Var;
                            final c cVar2 = cVar;
                            final String str3 = str2;
                            final byte[] bArr3 = bArr2;
                            final q85 q85Var3 = q85Var2;
                            final TLRPC.User user3 = user2;
                            final int i5 = i4;
                            final uo7 uo7Var3 = uo7Var2;
                            final rtb rtbVar3 = rtbVar2;
                            l65 l65Var = (l65) obj;
                            String str4 = (String) obj2;
                            if (e95Var3.e) {
                                return;
                            }
                            if (l65Var == null || str4 != null) {
                                fv0Var2.a(str4);
                                return;
                            }
                            if (str3.equals(cVar2.y()) && Arrays.equals(bArr3, cVar2.E())) {
                                final WalletEngine2 walletEngine2 = cVar2.b;
                                if (walletEngine2 == null) {
                                    fv0Var2.a(of6.M0(2131742503, null));
                                    return;
                                } else {
                                    final l65 b = l65Var.b();
                                    Utilities.e.c(new Runnable() { // from class: y85
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final l65 l65Var2 = l65.this;
                                            final String str5 = str3;
                                            final byte[] bArr4 = bArr3;
                                            final byte[] f = f95.f(l65Var2, str5, bArr4);
                                            final e95 e95Var4 = e95Var3;
                                            final WalletEngine2 walletEngine22 = walletEngine2;
                                            final q85 q85Var4 = q85Var3;
                                            final TLRPC.User user4 = user3;
                                            final int i6 = i5;
                                            final c cVar3 = cVar2;
                                            final uo7 uo7Var4 = uo7Var3;
                                            final rtb rtbVar4 = rtbVar3;
                                            ol.d3(new Runnable() { // from class: z85
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    e95 e95Var5 = e95.this;
                                                    WalletEngine2 walletEngine23 = walletEngine22;
                                                    l65 l65Var3 = l65Var2;
                                                    q85 q85Var5 = q85Var4;
                                                    TLRPC.User user5 = user4;
                                                    int i7 = i6;
                                                    c cVar4 = cVar3;
                                                    uo7 uo7Var5 = uo7Var4;
                                                    String str6 = str5;
                                                    byte[] bArr5 = bArr4;
                                                    byte[] bArr6 = f;
                                                    rtb rtbVar5 = rtbVar4;
                                                    try {
                                                        if (!e95Var5.e) {
                                                            walletEngine23.prepareTonConnectTransfer(l65Var3, q85Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new s85(i7, cVar4, uo7Var5, e95Var5, str6, bArr5, bArr6, rtbVar5));
                                                        }
                                                    } finally {
                                                        l65Var3.close();
                                                    }
                                                }
                                            });
                                        }
                                    });
                                    return;
                                }
                            }
                            b41.c0(of6.M0(2131742503, null));
                            e95Var3.d = false;
                            if (!e95Var3.f) {
                                e95Var3.f = true;
                                e95Var3.b.a();
                            }
                            if (e95Var3.e) {
                                return;
                            }
                            e95Var3.a.dismiss();
                        }
                    });
                }
            }
        });
        b(uo7Var, e95Var);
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

    public static byte[] f(l65 l65Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(l65Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            ue4.g(e, true);
            return null;
        }
    }
}
