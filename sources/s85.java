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
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class s85 {
    public static final ArrayList a = new ArrayList();

    public static void a(Context context, LinearLayout linearLayout, w8d w8dVar, CharSequence charSequence, ave aveVar) {
        vf0 vf0Var = new vf0(context);
        vf0Var.setRoundRadius(pm.M(38.0f));
        md0 md0Var = new md0((ave) null);
        md0Var.p(w8dVar);
        vf0Var.h(w8dVar, md0Var);
        linearLayout.addView(vf0Var, f2i.t(76, 76, 1, 0, 24, 0, 0));
        TextView v = e85.v(context, charSequence, 20, aveVar);
        v.setTypeface(pm.o());
        linearLayout.addView(v, f2i.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
        String p = hif.p(w8dVar);
        if (TextUtils.isEmpty(p)) {
            linearLayout.addView(new View(context), f2i.o(-1, 12));
            return;
        }
        linearLayout.addView(e85.g(context, "@" + p, aveVar), f2i.t(-2, -2, 1, 36, 6, 36, 12));
    }

    public static void b(zl7 zl7Var, r85 r85Var) {
        zl7Var.f0 = false;
        zl7Var.A0 = new dv(r85Var, (byte) 2);
        zl7Var.setOnDismissListener(new n1(r85Var, (byte) 23));
        zl7Var.show();
        pm.i3(new f65(r85Var, zl7Var, (byte) 2), 700L);
    }

    public static void c(Context context, final int i, final w8d w8dVar, final JSONObject jSONObject, final String str, final byte[] bArr, final ave aveVar, p85 p85Var) {
        String M0;
        int i2;
        final c F = c.F(i);
        boolean equals = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
        final zl7 zl7Var = new zl7(context, aveVar, new View[0]);
        zl7Var.A0(eve.u0(eve.U6, aveVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, w8dVar, md6.V(null, null, 2131742541, hif.r(w8dVar)), aveVar);
        LinearLayout j = s98.j(context, 1);
        j.setPadding(pm.M(20.0f), pm.M(16.0f), pm.M(20.0f), pm.M(16.0f));
        int M = pm.M(16.0f);
        int i3 = eve.X5;
        ShapeDrawable Z = eve.Z(M, eve.u0(i3, aveVar));
        bwe M2 = fwe.M(i3);
        j.setBackground(Z);
        fwe.j(j, Z, M2, null, aveVar);
        TextView v = e85.v(context, md6.M0(equals ? 2131742333 : 2131742529, null), 14, aveVar);
        v.setGravity(3);
        v.setTypeface(pm.o());
        fwe.X(v, equals ? eve.F6 : eve.k7, aveVar);
        j.addView(v, f2i.k(0.0f, 0.0f, 0.0f, equals ? 12.0f : 4.0f, -1, -2));
        if (equals) {
            M0 = jSONObject.optString("text");
            i2 = 14;
        } else {
            M0 = md6.M0(2131742528, null);
            i2 = 16;
        }
        TextView v2 = e85.v(context, M0, i2, aveVar);
        v2.setGravity(3);
        if (equals) {
            v2.setTypeface(Typeface.MONOSPACE);
        }
        j.addView(v2, f2i.o(-1, -2));
        o85 o85Var = new o85(context, jq7.q5);
        o85Var.addView(j);
        linearLayout.addView(o85Var, f2i.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
        yl7 yl7Var = new yl7(context);
        yl7Var.getContent().addView(linearLayout, f2i.c(-2.0f, -1));
        zl7Var.z0(yl7Var);
        LinearLayout j2 = s98.j(context, 1);
        if (equals) {
            TextView v3 = e85.v(context, md6.M0(2131742352, null), 14, aveVar);
            v3.setGravity(3);
            fwe.X(v3, eve.t6, aveVar);
            j2.addView(v3, f2i.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        e61 e61Var = new e61(aveVar, context, true);
        e61Var.setRoundRadius(24);
        e61Var.e();
        e61Var.setText(md6.M0(2131752532, null));
        final e61 g = dja.g(24, aveVar, context, true);
        g.setText(md6.M0(2131742335, null));
        linearLayout2.addView(e61Var, f2i.m(1.0f, 0, 44, 0, 6, 0));
        linearLayout2.addView(g, f2i.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout2);
        zl7Var.B0(j2);
        final r85 r85Var = new r85(zl7Var, p85Var);
        final pf4 pf4Var = new pf4(r85Var, g, e61Var, (byte) 21);
        r85Var.g = pf4Var;
        e61Var.setOnClickListener(new h85(r85Var, (byte) 1));
        g.setOnClickListener(new View.OnClickListener() { // from class: n85
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final r85 r85Var2 = r85Var;
                if (r85Var2.a() || r85Var2.d) {
                    return;
                }
                r85Var2.d = true;
                final e61 e61Var2 = g;
                e61Var2.setLoading(true);
                final pf4 pf4Var2 = pf4Var;
                pf4Var2.run();
                final int i4 = i;
                final zl7 zl7Var2 = zl7Var;
                final w8d w8dVar2 = w8dVar;
                final ave aveVar2 = aveVar;
                final String str2 = str;
                final JSONObject jSONObject2 = jSONObject;
                final c cVar = F;
                final byte[] bArr2 = bArr;
                cVar.H(true, false, false, new qjf() { // from class: k85
                    @Override // qjf
                    public final void a(Object obj, Object obj2) {
                        r85 r85Var3 = r85Var2;
                        e61 e61Var3 = e61Var2;
                        zl7 zl7Var3 = zl7Var2;
                        ave aveVar3 = aveVar2;
                        pf4 pf4Var3 = pf4Var2;
                        c cVar2 = cVar;
                        String str3 = str2;
                        byte[] bArr3 = bArr2;
                        int i5 = i4;
                        w8d w8dVar3 = w8dVar2;
                        JSONObject jSONObject3 = jSONObject2;
                        z55 z55Var = (z55) obj;
                        String str4 = (String) obj2;
                        if (r85Var3.e) {
                            return;
                        }
                        if (z55Var == null || str4 != null) {
                            r85Var3.d = false;
                            e61Var3.setLoading(false);
                            if (str4 != null) {
                                d41.e0(str4, zl7Var3.H, aveVar3);
                            }
                            pf4Var3.run();
                            return;
                        }
                        if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                            Utilities.e.b(new rl0(z55Var.b(), str3, bArr3, jSONObject3, "bot" + w8dVar3.id, ConnectionsManager.getInstance(i5).getCurrentTime(), r85Var3, cVar2, (byte) 3));
                            return;
                        }
                        d41.d0(md6.M0(2131742206, null));
                        r85Var3.d = false;
                        if (!r85Var3.f) {
                            r85Var3.f = true;
                            r85Var3.b.a();
                        }
                        if (r85Var3.e) {
                            return;
                        }
                        r85Var3.a.dismiss();
                    }
                });
            }
        });
        b(zl7Var, r85Var);
        pf4Var.run();
    }

    public static void d(final Context context, final int i, final w8d w8dVar, final d85 d85Var, final String str, final byte[] bArr, final ave aveVar, p85 p85Var) {
        final c F = c.F(i);
        char c = 0;
        final zl7 zl7Var = new zl7(context, aveVar, new View[0]);
        zl7Var.A0(eve.u0(eve.U6, aveVar));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        a(context, linearLayout, w8dVar, md6.V(null, null, 2131742540, hif.r(w8dVar)), aveVar);
        e0g e0gVar = new e0g(context, R.drawable.wallet_card_info, 24);
        e0gVar.getCardHolderView().setMaxLines(2);
        e0gVar.getCardHolderView().setSingleLine(false);
        List<c85> list = d85Var.b;
        e0gVar.setCardHolder(y1g.g0(((c85) list.get(0)).a));
        xo balanceView = e0gVar.getBalanceView();
        long j = d85Var.c;
        balanceView.setText(e85.j(j));
        e0gVar.getUsdBalanceView().setText(F.s(j, false));
        linearLayout.addView(e0gVar, f2i.o(-1, -2));
        LinearLayout F2 = e85.F(context, md6.M0(2131742552, null), aveVar);
        for (c85 c85Var : list) {
            String M0 = md6.M0((c85Var.b == null || c85Var.d != null) ? 2131742242 : 2131742497, null);
            Object[] objArr = new Object[1];
            objArr[c] = e85.C(c85Var.a);
            LinearLayout linearLayout2 = F2;
            linearLayout2.addView(e85.b(context, M0, md6.V(null, null, 2131742237, objArr), e85.a(-c85Var.e), c85Var.d, aveVar), f2i.o(-1, -2));
            F2 = linearLayout2;
            c = 0;
        }
        LinearLayout linearLayout3 = F2;
        o85 o85Var = new o85(context, 240);
        o85Var.addView(linearLayout3);
        linearLayout.addView(o85Var, f2i.k(12.0f, 6.0f, 12.0f, 0.0f, -1, -2));
        yl7 yl7Var = new yl7(context);
        yl7Var.getContent().addView(linearLayout, f2i.c(-2.0f, -1));
        zl7Var.z0(yl7Var);
        LinearLayout j2 = s98.j(context, 1);
        TextView v = e85.v(context, null, 14, aveVar);
        fwe.X(v, eve.t6, aveVar);
        j2.addView(v, f2i.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
        LinearLayout linearLayout4 = new LinearLayout(context);
        linearLayout4.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(16.0f));
        e61 e61Var = new e61(aveVar, context, true);
        e61Var.setRoundRadius(24);
        e61Var.e();
        e61Var.setText(md6.M0(2131742487, null));
        linearLayout4.addView(e61Var, f2i.m(1.0f, 0, 44, 0, 6, 0));
        final e61 g = dja.g(24, aveVar, context, true);
        g.setText(md6.M0(2131742512, null));
        linearLayout4.addView(g, f2i.m(1.0f, 0, 44, 6, 0, 0));
        j2.addView(linearLayout4);
        zl7Var.B0(j2);
        final r85 r85Var = new r85(zl7Var, p85Var);
        final int[] iArr = {0};
        final po1 po1Var = new po1(r85Var, g, iArr, e61Var, (byte) 28);
        Runnable[] runnableArr = {new h97((Object) r85Var, (Object) iArr, (Object) v, (Object) po1Var, (Object) F, (Object) d85Var, (byte) 17)};
        g85 g85Var = new g85(iArr, F, d85Var, runnableArr, (byte) 0);
        jq7.f(i).a(g85Var, jq7.i4);
        r85Var.h = new wz2(i, (Object) g85Var, (byte) 14);
        r85Var.g = po1Var;
        e61Var.setOnClickListener(new h85(r85Var, (byte) 0));
        g.setOnClickListener(new View.OnClickListener() { // from class: i85
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final r85 r85Var2 = r85.this;
                if (r85Var2.a() || r85Var2.d) {
                    return;
                }
                int i2 = iArr[0];
                final int i3 = i;
                final ave aveVar2 = aveVar;
                if (i2 == 2) {
                    szf.Y0(i3, aveVar2, context);
                    return;
                }
                if (i2 == 1) {
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final d85 d85Var2 = d85Var;
                    long j3 = d85Var2.a;
                    if (j3 != 0 && j3 <= connectionsManager.getCurrentTime()) {
                        d41.d0(md6.M0(2131742205, null));
                        r85Var2.d = false;
                        if (!r85Var2.f) {
                            r85Var2.f = true;
                            r85Var2.b.a();
                        }
                        if (r85Var2.e) {
                            return;
                        }
                        r85Var2.a.dismiss();
                        return;
                    }
                    r85Var2.d = true;
                    e61 e61Var2 = g;
                    e61Var2.setLoading(true);
                    po1 po1Var2 = po1Var;
                    po1Var2.run();
                    final zl7 zl7Var2 = zl7Var;
                    final jv0 jv0Var = new jv0(r85Var2, e61Var2, zl7Var2, aveVar2, po1Var2, (byte) 7);
                    final c cVar = F;
                    final String str2 = str;
                    final byte[] bArr2 = bArr;
                    final w8d w8dVar2 = w8dVar;
                    cVar.H(true, false, false, new qjf() { // from class: j85
                        @Override // qjf
                        public final void a(Object obj, Object obj2) {
                            final r85 r85Var3 = r85.this;
                            jv0 jv0Var2 = jv0Var;
                            final c cVar2 = cVar;
                            final String str3 = str2;
                            final byte[] bArr3 = bArr2;
                            final d85 d85Var3 = d85Var2;
                            final w8d w8dVar3 = w8dVar2;
                            final int i4 = i3;
                            final zl7 zl7Var3 = zl7Var2;
                            final ave aveVar3 = aveVar2;
                            z55 z55Var = (z55) obj;
                            String str4 = (String) obj2;
                            if (r85Var3.e) {
                                return;
                            }
                            if (z55Var == null || str4 != null) {
                                jv0Var2.a(str4);
                                return;
                            }
                            if (str3.equals(cVar2.A()) && Arrays.equals(bArr3, cVar2.G())) {
                                final WalletEngine2 walletEngine2 = cVar2.b;
                                if (walletEngine2 == null) {
                                    jv0Var2.a(md6.M0(2131742206, null));
                                    return;
                                } else {
                                    final z55 b = z55Var.b();
                                    Utilities.e.b(new Runnable() { // from class: l85
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final z55 z55Var2 = z55.this;
                                            final String str5 = str3;
                                            final byte[] bArr4 = bArr3;
                                            final byte[] f = s85.f(z55Var2, str5, bArr4);
                                            final r85 r85Var4 = r85Var3;
                                            final WalletEngine2 walletEngine22 = walletEngine2;
                                            final d85 d85Var4 = d85Var3;
                                            final w8d w8dVar4 = w8dVar3;
                                            final int i5 = i4;
                                            final c cVar3 = cVar2;
                                            final zl7 zl7Var4 = zl7Var3;
                                            final ave aveVar4 = aveVar3;
                                            pm.h3(new Runnable() { // from class: m85
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    r85 r85Var5 = r85.this;
                                                    WalletEngine2 walletEngine23 = walletEngine22;
                                                    z55 z55Var3 = z55Var2;
                                                    d85 d85Var5 = d85Var4;
                                                    w8d w8dVar5 = w8dVar4;
                                                    int i6 = i5;
                                                    c cVar4 = cVar3;
                                                    zl7 zl7Var5 = zl7Var4;
                                                    String str6 = str5;
                                                    byte[] bArr5 = bArr4;
                                                    byte[] bArr6 = f;
                                                    ave aveVar5 = aveVar4;
                                                    try {
                                                        if (!r85Var5.e) {
                                                            walletEngine23.prepareTonConnectTransfer(z55Var3, d85Var5, "widget:" + w8dVar5.id + ":" + Utilities.b.nextLong(), new f85(i6, cVar4, zl7Var5, r85Var5, str6, bArr5, bArr6, aveVar5));
                                                        }
                                                    } finally {
                                                        z55Var3.close();
                                                    }
                                                }
                                            });
                                        }
                                    });
                                    return;
                                }
                            }
                            d41.d0(md6.M0(2131742206, null));
                            r85Var3.d = false;
                            if (!r85Var3.f) {
                                r85Var3.f = true;
                                r85Var3.b.a();
                            }
                            if (r85Var3.e) {
                                return;
                            }
                            r85Var3.a.dismiss();
                        }
                    });
                }
            }
        });
        b(zl7Var, r85Var);
        runnableArr[0].run();
    }

    public static y1d e() {
        y1d y1dVar = new y1d();
        byte[] bArr = new byte[32];
        SecureRandom secureRandom = Utilities.b;
        secureRandom.nextBytes(bArr);
        y1dVar.dapp_client_id = Utilities.f(bArr).toLowerCase(Locale.ROOT);
        byte[] bArr2 = new byte[32];
        y1dVar.nonce = bArr2;
        secureRandom.nextBytes(bArr2);
        return y1dVar;
    }

    public static byte[] f(z55 z55Var, String str, byte[] bArr) {
        try {
            return Base64.decode(WalletEngine2.tonConnectCrypto(z55Var, e(), str, bArr, new JSONObject().put("account", true)).getJSONObject("account").getString("walletStateInit"), 2);
        } catch (Exception e) {
            xc4.g(e, true);
            return null;
        }
    }
}
