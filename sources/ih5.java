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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class ih5 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, TLRPC.User user, CharSequence charSequence, bqd bqdVar) {
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(38.0f));
        je0 je0Var = new je0((bqd) null);
        je0Var.q(user);
        vg0Var.g(user, je0Var);
        linearLayout.addView(vg0Var, hyg.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = ug5.v(context, charSequence, 20, bqdVar);
        v.setTypeface(an.o());
        linearLayout.addView(v, hyg.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = nee.p(user);
        if (TextUtils.isEmpty(p)) {
            linearLayout.addView(new View(context), hyg.o(-1, 12));
            return;
        }
        linearLayout.addView(ug5.g(context, "@" + p, bqdVar), hyg.t(-2, -2, 1, 36, 6, 36, 12));
    }

    public static void b(gy7 gy7Var, hh5 hh5Var) {
        gy7Var.f0 = false;
        gy7Var.A0 = new qv(hh5Var, (byte) 2);
        gy7Var.setOnDismissListener(new n1(hh5Var, (byte) 23));
        gy7Var.show();
        an.i3(new xe5(hh5Var, gy7Var, (byte) 2), 700L);
    }

    public static void c(Context context, final int i, final TLRPC.User user, final JSONObject jSONObject, final String str, final byte[] bArr, final bqd bqdVar, fh5 fh5Var) {
        String M0;
        int i2;
        final c F = c.F(i);
        boolean equals = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
        final gy7 gy7Var = new gy7(context, bqdVar, new View[0]);
        gy7Var.A0(fqd.u0(fqd.U6, bqdVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, oo6.V(null, null, 2131742640, nee.r(user)), bqdVar);
        LinearLayout j = dd9.j(context, 1);
        j.setPadding(an.M(20.0f), an.M(16.0f), an.M(20.0f), an.M(16.0f));
        int M = an.M(16.0f);
        int i3 = fqd.X5;
        ShapeDrawable Z = fqd.Z(M, fqd.u0(i3, bqdVar));
        drd M2 = hrd.M(i3);
        j.setBackground(Z);
        hrd.j(j, Z, M2, null, bqdVar);
        TextView v = ug5.v(context, oo6.M0(equals ? 2131742432 : 2131742628, null), 14, bqdVar);
        v.setGravity(3);
        v.setTypeface(an.o());
        hrd.X(v, equals ? fqd.F6 : fqd.k7, bqdVar);
        j.addView(v, hyg.k(0.0f, 0.0f, 0.0f, equals ? 12.0f : 4.0f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i2 = 14;
        } else {
            M0 = oo6.M0(2131742627, null);
            i2 = 16;
        }
        TextView v2 = ug5.v(context, M0, i2, bqdVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, hyg.o(-1, -2));
        eh5 eh5Var = new eh5(context, q28.q5);
        eh5Var.addView(j);
        linearLayout.addView(eh5Var, hyg.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        fy7 fy7Var = new fy7(context);
        fy7Var.getContent().addView(linearLayout, hyg.c(-2.0f, -1));
        gy7Var.z0(fy7Var);
        LinearLayout j2 = dd9.j(context, 1);
        if (equals) {
            TextView v3 = ug5.v(context, oo6.M0(2131742451, null), 14, bqdVar);
            v3.setGravity(3);
            hrd.X(v3, fqd.t6, bqdVar);
            j2.addView(v3, hyg.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        y71 y71Var = new y71(bqdVar, context, true);
        y71Var.setRoundRadius(24);
        y71Var.e();
        y71Var.setText(oo6.M0(2131752532, null));
        final y71 g = uwb.g(24, bqdVar, context, true);
        g.setText(oo6.M0(2131742434, null));
        linearLayout2.addView(y71Var, hyg.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(g, hyg.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        gy7Var.B0(j2);
        final hh5 hh5Var = new hh5(gy7Var, fh5Var);
        final in4 in4Var = new in4(hh5Var, g, y71Var, (byte) 20);
        hh5Var.g = in4Var;
        y71Var.setOnClickListener(new xg5(hh5Var, (byte) 1));
        g.setOnClickListener(new View.OnClickListener() { // from class: dh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final hh5 hh5Var2 = hh5Var;
                if (hh5Var2.a() || hh5Var2.d) {
                    return;
                }
                hh5Var2.d = true;
                final y71 y71Var2 = g;
                y71Var2.setLoading(true);
                final in4 in4Var2 = in4Var;
                in4Var2.run();
                final int i4 = i;
                final gy7 gy7Var2 = gy7Var;
                final bqd bqdVar2 = bqdVar;
                final String str2 = str;
                final JSONObject jSONObject2 = jSONObject;
                final TLRPC.User user2 = user;
                final c cVar = F;
                final byte[] bArr2 = bArr;
                cVar.H(true, false, false, new xfe() { // from class: zg5
                    @Override // xfe
                    public final void a(Object obj, Object obj2) {
                        hh5 hh5Var3 = hh5Var2;
                        y71 y71Var3 = y71Var2;
                        gy7 gy7Var3 = gy7Var2;
                        bqd bqdVar3 = bqdVar2;
                        in4 in4Var3 = in4Var2;
                        c cVar2 = cVar;
                        String str3 = str2;
                        byte[] bArr3 = bArr2;
                        int i5 = i4;
                        TLRPC.User user3 = user2;
                        JSONObject jSONObject3 = jSONObject2;
                        qe5 qe5Var = (qe5) obj;
                        String str4 = (String) obj2;
                        if (hh5Var3.e) {
                            return;
                        }
                        if (qe5Var == null || str4 != null) {
                            hh5Var3.d = false;
                            y71Var3.setLoading(false);
                            if (str4 != null) {
                                w51.d0(str4, gy7Var3.H, bqdVar3);
                            }
                            in4Var3.run();
                            return;
                        }
                        if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                            Utilities.e.b(new wm0(qe5Var.b(), str3, bArr3, jSONObject3, "bot" + user3.id, ConnectionsManager.getInstance(i5).getCurrentTime(), hh5Var3, cVar2, (byte) 3));
                            return;
                        }
                        w51.c0(oo6.M0(2131742305, null));
                        hh5Var3.d = false;
                        if (!hh5Var3.f) {
                            hh5Var3.f = true;
                            hh5Var3.b.a();
                        }
                        if (hh5Var3.e) {
                            return;
                        }
                        hh5Var3.a.dismiss();
                    }
                });
            }
        });
        b(gy7Var, hh5Var);
        in4Var.run();
    }

    public static void d(final Context context, final int i, final TLRPC.User user, final tg5 tg5Var, final String str, final byte[] bArr, final bqd bqdVar, fh5 fh5Var) {
        final c F = c.F(i);
        char c = 0;
        final gy7 gy7Var = new gy7(context, bqdVar, new View[0]);
        gy7Var.A0(fqd.u0(fqd.U6, bqdVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, user, oo6.V(null, null, 2131742639, nee.r(user)), bqdVar);
        nwe nweVar = new nwe(context, R.drawable.wallet_card_info, 24);
        nweVar.getCardHolderView().setMaxLines(2);
        nweVar.getCardHolderView().setSingleLine(false);
        List<sg5> list = tg5Var.b;
        nweVar.setCardHolder(kye.i0(((sg5) list.get(0)).a));
        ip balanceView = nweVar.getBalanceView();
        long j = tg5Var.c;
        balanceView.setText(ug5.j(j));
        nweVar.getUsdBalanceView().setText(F.s(j, false));
        linearLayout.addView(nweVar, hyg.o(-1, -2));
        LinearLayout F2 = ug5.F(context, oo6.M0(2131742651, null), bqdVar);
        for (sg5 sg5Var : list) {
            String M0 = oo6.M0((sg5Var.b == null || sg5Var.d != null) ? 2131742341 : 2131742596, null);
            Object[] objArr = new Object[1];
            objArr[c] = ug5.C(sg5Var.a);
            LinearLayout linearLayout2 = F2;
            linearLayout2.addView(ug5.b(context, M0, oo6.V(null, null, 2131742336, objArr), ug5.a(-sg5Var.e), sg5Var.d, bqdVar), hyg.o(-1, -2));
            F2 = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F2;
        eh5 eh5Var = new eh5(context, q28.P3);
        eh5Var.addView(linearLayout3);
        linearLayout.addView(eh5Var, hyg.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        fy7 fy7Var = new fy7(context);
        fy7Var.getContent().addView(linearLayout, hyg.c(-2.0f, -1));
        gy7Var.z0(fy7Var);
        LinearLayout j2 = dd9.j(context, 1);
        TextView v = ug5.v(context, null, 14, bqdVar);
        hrd.X(v, fqd.t6, bqdVar);
        j2.addView(v, hyg.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(16.0f));
        y71 y71Var = new y71(bqdVar, context, true);
        y71Var.setRoundRadius(24);
        y71Var.e();
        y71Var.setText(oo6.M0(2131742586, null));
        linearLayout4.addView(y71Var, hyg.m(1.0f, 0, 44, 0, 6, 0));
        final y71 g = uwb.g(24, bqdVar, context, true);
        g.setText(oo6.M0(2131742611, null));
        linearLayout4.addView(g, hyg.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        gy7Var.B0(j2);
        final hh5 hh5Var = new hh5(gy7Var, fh5Var);
        final int[] iArr = {0};
        final wq1 wq1Var = new wq1(hh5Var, g, iArr, y71Var, (byte) 28);
        Runnable[] runnableArr = {new fl7((Object) hh5Var, (Object) iArr, (Object) v, (Object) wq1Var, (Object) F, (Object) tg5Var, (byte) 17)};
        wg5 wg5Var = new wg5(iArr, F, tg5Var, runnableArr, (byte) 0);
        q28.f(i).a(wg5Var, q28.i4);
        hh5Var.h = new e53(i, (Object) wg5Var, (byte) 14);
        hh5Var.g = wq1Var;
        y71Var.setOnClickListener(new xg5(hh5Var, (byte) 0));
        g.setOnClickListener(new View.OnClickListener() { // from class: yg5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final hh5 hh5Var2 = hh5.this;
                if (hh5Var2.a() || hh5Var2.d) {
                    return;
                }
                int i2 = iArr[0];
                final int i3 = i;
                final bqd bqdVar2 = bqdVar;
                if (i2 == 2) {
                    bwe.Y0(i3, bqdVar2, context);
                    return;
                }
                if (i2 == 1) {
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final tg5 tg5Var2 = tg5Var;
                    long j3 = tg5Var2.a;
                    if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                        w51.c0(oo6.M0(2131742304, null));
                        hh5Var2.d = false;
                        if (!hh5Var2.f) {
                            hh5Var2.f = true;
                            hh5Var2.b.a();
                        }
                        if (hh5Var2.e) {
                            return;
                        }
                        hh5Var2.a.dismiss();
                        return;
                    }
                    hh5Var2.d = true;
                    y71 y71Var2 = g;
                    y71Var2.setLoading(true);
                    wq1 wq1Var2 = wq1Var;
                    wq1Var2.run();
                    final gy7 gy7Var2 = gy7Var;
                    final yw0 yw0Var = new yw0(hh5Var2, y71Var2, gy7Var2, bqdVar2, wq1Var2, (byte) 7);
                    final c cVar = F;
                    final String str2 = str;
                    final byte[] bArr2 = bArr;
                    final TLRPC.User user2 = user;
                    cVar.H(true, false, false, new xfe() { // from class: ah5
                        @Override // xfe
                        public final void a(Object obj, Object obj2) {
                            final hh5 hh5Var3 = hh5.this;
                            yw0 yw0Var2 = yw0Var;
                            final c cVar2 = cVar;
                            final String str3 = str2;
                            final byte[] bArr3 = bArr2;
                            final tg5 tg5Var3 = tg5Var2;
                            final TLRPC.User user3 = user2;
                            final int i4 = i3;
                            final gy7 gy7Var3 = gy7Var2;
                            final bqd bqdVar3 = bqdVar2;
                            qe5 qe5Var = (qe5) obj;
                            String str4 = (String) obj2;
                            if (hh5Var3.e) {
                                return;
                            }
                            if (qe5Var == null || str4 != null) {
                                yw0Var2.a(str4);
                                return;
                            }
                            if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                final WalletEngine2 walletEngine2 = cVar2.b;
                                if (walletEngine2 == null) {
                                    yw0Var2.a(oo6.M0(2131742305, null));
                                    return;
                                } else {
                                    final qe5 b = qe5Var.b();
                                    Utilities.e.b(new Runnable() { // from class: bh5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final qe5 qe5Var2 = qe5.this;
                                            final String str5 = str3;
                                            final byte[] bArr4 = bArr3;
                                            final byte[] f = ih5.f(qe5Var2, str5, bArr4);
                                            final hh5 hh5Var4 = hh5Var3;
                                            final WalletEngine2 walletEngine22 = walletEngine2;
                                            final tg5 tg5Var4 = tg5Var3;
                                            final TLRPC.User user4 = user3;
                                            final int i5 = i4;
                                            final c cVar3 = cVar2;
                                            final gy7 gy7Var4 = gy7Var3;
                                            final bqd bqdVar4 = bqdVar3;
                                            an.h3(new Runnable() { // from class: ch5
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    hh5 hh5Var5 = hh5.this;
                                                    WalletEngine2 walletEngine23 = walletEngine22;
                                                    qe5 qe5Var3 = qe5Var2;
                                                    tg5 tg5Var5 = tg5Var4;
                                                    TLRPC.User user5 = user4;
                                                    int i6 = i5;
                                                    c cVar4 = cVar3;
                                                    gy7 gy7Var5 = gy7Var4;
                                                    String str6 = str5;
                                                    byte[] bArr5 = bArr4;
                                                    byte[] bArr6 = f;
                                                    bqd bqdVar5 = bqdVar4;
                                                    try {
                                                        if (!hh5Var5.e) {
                                                            walletEngine23.prepareTonConnectTransfer(qe5Var3, tg5Var5, "widget:" + user5.id + ":" + Utilities.b.nextLong(), new vg5(i6, cVar4, gy7Var5, hh5Var5, str6, bArr5, bArr6, bqdVar5));
                                                        }
                                                    } finally {
                                                        qe5Var3.close();
                                                    }
                                                }
                                            });
                                        }
                                    });
                                    return;
                                }
                            }
                            w51.c0(oo6.M0(2131742305, null));
                            hh5Var3.d = false;
                            if (!hh5Var3.f) {
                                hh5Var3.f = true;
                                hh5Var3.b.a();
                            }
                            if (hh5Var3.e) {
                                return;
                            }
                            hh5Var3.a.dismiss();
                        }
                    });
                }
            }
        });
        b(gy7Var, hh5Var);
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

    public static byte[] f(qe5 qe5Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(qe5Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            lk4.g(e, true);
            return null;
        }
    }
}
