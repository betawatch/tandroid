// default package

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g65 implements ggc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g65(id idVar, ggc ggcVar, vj0 vj0Var, Context context, int i) {
        this.d = idVar;
        this.e = ggcVar;
        this.f = vj0Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v53 */
    @Override // ggc
    public final void a(Object obj, Object obj2) {
        a75 a75Var;
        int i;
        boolean z;
        LinearLayout linearLayout;
        final int i2;
        CharSequence V;
        String str;
        int i3;
        String M0;
        int i4;
        int i5;
        int i6;
        TL_wallet.tonConnectSession tonconnectsession;
        e S;
        byte b = this.a;
        byte b2 = 3;
        int i7 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        int i8 = 0;
        byte b3 = 1;
        switch (b) {
            case 0:
                Context context = (Context) obj6;
                c cVar = (c) obj5;
                trb trbVar = (trb) obj4;
                final d86 d86Var = (d86) obj3;
                final w65 w65Var = (w65) obj;
                String str2 = (String) obj2;
                if (w65Var != null) {
                    int i9 = w65Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = w65Var.a;
                    String str3 = w65Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || qia.w || qia.B || wec.t0 != i7) {
                            cVar.g.u(w65Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i7);
                        a75 a75Var2 = D.g;
                        z65 z65Var = w65Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final fn7 fn7Var = new fn7(context, trbVar, new View[0]);
                        fn7Var.F0(xrb.v0(xrb.a7, trbVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        de0 de0Var = new de0(context);
                        de0Var.setRoundRadius(hl.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            a75Var = a75Var2;
                            i = i7;
                            z = equals;
                            de0Var.q(mp5.p(y1d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            a75Var = a75Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(de0Var, rwe.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = a75.v(context, xd6.V(null, null, z ? 2131742839 : 2131742838, tonconnectsession2.manifest.name), 20, trbVar);
                        v.setTypeface(hl.o());
                        linearLayout2.addView(v, rwe.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = hl.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout2.addView(a75.g(context, K0, trbVar), rwe.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        lvc lvcVar = new lvc(context, R.drawable.wallet_card_info, 24);
                        lvcVar.getCardHolderView().setMaxLines(2);
                        lvcVar.getCardHolderView().setSingleLine(false);
                        List<y65> list = z65Var.b;
                        long j = z65Var.c;
                        lvcVar.setCardHolder(hxc.Z(((y65) list.get(0)).a));
                        lvcVar.getBalanceView().setText(a75.j(j));
                        lvcVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout2.addView(lvcVar, rwe.o(-1, -2));
                        final byte b4 = 0;
                        lvcVar.setCardOnClickListener(new View.OnClickListener() { // from class: h65
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                fn7 fn7Var2 = fn7Var;
                                switch (b5) {
                                    case 0:
                                        kr1 kr1Var = fn7Var2.l1;
                                        if (1 < fn7Var2.m1.size() && 1 != kr1Var.getCurrentPosition()) {
                                            for (View view2 : kr1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    hl.u1(view2);
                                                }
                                            }
                                            kr1Var.F(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        kr1 kr1Var2 = fn7Var2.l1;
                                        if (fn7Var2.m1.size() > 0 && kr1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : kr1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    hl.u1(view3);
                                                }
                                            }
                                            kr1Var2.F(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        en7 en7Var = new en7(context);
                        en7Var.getContent().addView(linearLayout2, rwe.c(-2.0f, -1));
                        fn7Var.E0(en7Var);
                        LinearLayout i10 = jl9.i(context, 1);
                        LinearLayout i11 = jl9.i(context, 0);
                        i10.addView(i11, rwe.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = xrb.i6;
                        hf0 f0 = xrb.f0(xrb.v0(i12, trbVar), 1, -1);
                        rsb M = vsb.M(i12);
                        imageView.setBackground(f0);
                        vsb.j(imageView, f0, null, M, trbVar);
                        int i13 = xrb.G6;
                        vsb.s(imageView, i13, trbVar, PorterDuff.Mode.SRC_IN);
                        c3f.a(imageView);
                        i11.addView(imageView, rwe.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        de0 de0Var2 = new de0(context);
                        de0Var2.setRoundRadius(hl.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = i10;
                            de0Var2.q(mp5.p(y1d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = i10;
                        }
                        i11.addView(de0Var2, rwe.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        i11.addView(linearLayout3, rwe.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(hl.o());
                        vsb.X(textView, i13, trbVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, rwe.o(-1, -2));
                        textView.setText(xd6.M0(2131742810, null));
                        if (TextUtils.isEmpty(K0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            vsb.X(textView2, xrb.z6, trbVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, rwe.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: h65
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                fn7 fn7Var2 = fn7Var;
                                switch (b5) {
                                    case 0:
                                        kr1 kr1Var = fn7Var2.l1;
                                        if (1 < fn7Var2.m1.size() && 1 != kr1Var.getCurrentPosition()) {
                                            for (View view2 : kr1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    hl.u1(view2);
                                                }
                                            }
                                            kr1Var.F(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        kr1 kr1Var2 = fn7Var2.l1;
                                        if (fn7Var2.m1.size() > 0 && kr1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : kr1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    hl.u1(view3);
                                                }
                                            }
                                            kr1Var2.F(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F = a75.F(context, xd6.M0(2131742674, null), trbVar);
                        String C = a75.C(((y65) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = xd6.V(null, null, 2131742539, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = xd6.V(null, null, 2131742540, objArr2);
                        }
                        F.addView(a75.b(context, w, V, null, null, trbVar), rwe.o(-1, -2));
                        linearLayout4.addView(F, rwe.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = a75.F(context, xd6.M0(2131742850, null), trbVar);
                        for (y65 y65Var : list) {
                            if (y65Var.b == null || y65Var.d != null) {
                                str = null;
                                i3 = 2131742545;
                            } else {
                                i3 = 2131742796;
                                str = null;
                            }
                            F2.addView(a75.b(context, xd6.M0(i3, str), xd6.V(str, str, 2131742540, a75.C(y65Var.a)), a75.a(-y65Var.e), y65Var.d, trbVar), rwe.o(-1, -2));
                        }
                        linearLayout4.addView(F2, rwe.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        fj3 fj3Var = new fj3(context, (byte) 2);
                        fj3Var.setFillViewport(false);
                        fj3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(fj3Var, rwe.o(-1, -2));
                        en7 en7Var2 = new en7(context);
                        en7Var2.getContent().addView(linearLayout5, rwe.c(-2.0f, -1));
                        fn7Var.E0(en7Var2);
                        LinearLayout i14 = jl9.i(context, 1);
                        TextView v2 = a75.v(context, null, 14, trbVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new gd6(hl.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(xd6.V(null, null, 2131742762, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        vsb.X(v2, xrb.z6, trbVar);
                        i14.addView(v2, rwe.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(16.0f));
                        d51 d51Var = new d51(trbVar, context, true);
                        d51Var.setRoundRadius(24);
                        d51Var.e();
                        d51Var.setText(xd6.M0(2131742786, null));
                        linearLayout6.addView(d51Var, rwe.m(1.0f, 0, 44, 0, 6, 0));
                        d51 i15 = irb.i(24, trbVar, context, true);
                        i15.setText(xd6.M0(z ? 2131742635 : 2131742811, null));
                        i15.setEnabled(false);
                        linearLayout6.addView(i15, rwe.m(1.0f, 0, 44, 6, 0, 0));
                        i14.addView(linearLayout6);
                        fn7Var.G0(i14);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final a75 a75Var3 = a75Var;
                        final i65 i65Var = new i65(w65Var, zArr2, i15, d51Var, a75Var3, fn7Var, zArr, trbVar);
                        i15.setOnClickListener(new View.OnClickListener() { // from class: j65
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                i65 i65Var2 = i65Var;
                                switch (b7) {
                                    case 0:
                                        i65Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        i65Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        d51Var.setOnClickListener(new View.OnClickListener() { // from class: j65
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                i65 i65Var2 = i65Var;
                                switch (b7) {
                                    case 0:
                                        i65Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        i65Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final u65 u65Var = new u65(zArr, w65Var, fn7Var, b5);
                        long j2 = i9;
                        long j3 = z65Var.a;
                        if (j3 == 0) {
                            j3 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        w65Var.r = new qm4(fn7Var, (byte) 25);
                        final byte b7 = 0;
                        fn7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: k65
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                d86 d86Var2 = d86Var;
                                w65 w65Var2 = w65Var;
                                a75 a75Var4 = a75Var3;
                                Runnable runnable = u65Var;
                                boolean[] zArr3 = zArr;
                                u65 u65Var2 = (u65) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        hl.r(u65Var2);
                                        a75Var4.u(w65Var2);
                                        if (d86Var2 != null) {
                                            d86Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        hl.r(u65Var2);
                                        a75Var4.u(w65Var2);
                                        if (d86Var2 != null) {
                                            d86Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        fn7Var.show();
                        hl.e3(u65Var, max);
                        q72 q72Var = new q72(zArr, w65Var, zArr2, i15, z, D, v2, fn7Var, trbVar);
                        WalletEngine2 walletEngine2 = a75Var3.b.b;
                        if (!w65Var.n && !a75Var3.i(w65Var) && a75Var3.A(w65Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(z65Var, new ft(a75Var3, w65Var, q72Var, (byte) 22));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(z65Var, new p((Object) a75Var3, (Object) w65Var, (Object) q72Var, (byte) 21));
                                break;
                            }
                        } else {
                            q72Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final a75 a75Var4 = c.D(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(w65Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            fn7 fn7Var2 = new fn7(context, trbVar, new View[0]);
                            fn7Var2.F0(xrb.v0(xrb.a7, trbVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = se4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            vsb.s(k, xrb.G6, trbVar, PorterDuff.Mode.SRC_IN);
                            int i16 = xrb.i6;
                            hf0 f02 = xrb.f0(xrb.v0(i16, trbVar), 1, -1);
                            rsb M2 = vsb.M(i16);
                            k.setBackground(f02);
                            vsb.j(k, f02, null, M2, trbVar);
                            k.setContentDescription(xd6.M0(2131751998, null));
                            k.setOnClickListener(new ve3(w65Var, fn7Var2, (byte) 22));
                            linearLayout8.addView(k, rwe.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            de0 de0Var3 = new de0(context);
                            de0Var3.setRoundRadius(hl.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                de0Var3.q(mp5.p(y1d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(de0Var3, rwe.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = a75.v(context, xd6.M0(2131742634, null), 18, trbVar);
                            v3.setTypeface(hl.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, rwe.o(-1, -2));
                            TextView v4 = a75.v(context, hl.K0(tonconnectsession2.manifest.url, false), 14, trbVar);
                            int i17 = xrb.z6;
                            vsb.X(v4, i17, trbVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, rwe.o(-1, -2));
                            linearLayout8.addView(linearLayout9, rwe.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, rwe.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(hl.M(20.0f), hl.M(16.0f), hl.M(20.0f), hl.M(16.0f));
                            int M3 = hl.M(16.0f);
                            int i18 = xrb.d6;
                            ShapeDrawable b0 = xrb.b0(M3, xrb.v0(i18, trbVar));
                            rsb M4 = vsb.M(i18);
                            linearLayout10.setBackground(b0);
                            vsb.j(linearLayout10, b0, M4, null, trbVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = xd6.M0(2131742826, null);
                                i4 = 16;
                            }
                            TextView v5 = a75.v(context, M0, i4, trbVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = a75.v(context, xd6.M0(2131742633, null), 14, trbVar);
                                v6.setGravity(3);
                                v6.setTypeface(hl.o());
                                vsb.X(v6, xrb.L6, trbVar);
                                linearLayout10.addView(v6, rwe.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = a75.v(context, "!", 12, trbVar);
                                v7.setTypeface(hl.o());
                                v7.setTextColor(-1);
                                int M5 = hl.M(8.0f);
                                int i19 = xrb.q7;
                                ShapeDrawable b02 = xrb.b0(M5, xrb.v0(i19, trbVar));
                                rsb M6 = vsb.M(i19);
                                v7.setBackground(b02);
                                vsb.j(v7, b02, M6, null, trbVar);
                                linearLayout11.addView(v7, rwe.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = a75.v(context, xd6.M0(2131742827, null), 14, trbVar);
                                v8.setGravity(3);
                                v8.setTypeface(hl.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, rwe.o(-1, -2));
                                linearLayout10.addView(linearLayout11, rwe.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, rwe.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new dy4(jSONObject, fn7Var2, trbVar, (byte) 3));
                            }
                            fj3 fj3Var2 = new fj3(context, (byte) 1);
                            fj3Var2.addView(linearLayout10);
                            linearLayout7.addView(fj3Var2, rwe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            en7 en7Var3 = new en7(context);
                            en7Var3.getContent().addView(linearLayout7, rwe.c(-2.0f, -1));
                            fn7Var2.E0(en7Var3);
                            LinearLayout i20 = jl9.i(context, 1);
                            if (equals2) {
                                TextView v9 = a75.v(context, xd6.M0(2131742652, null), 14, trbVar);
                                v9.setGravity(3);
                                vsb.X(v9, i17, trbVar);
                                i20.addView(v9, rwe.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(hl.M(16.0f), hl.M(16.0f), hl.M(16.0f), hl.M(16.0f));
                            d51 d51Var2 = new d51(trbVar, context, true);
                            d51Var2.setRoundRadius(24);
                            d51Var2.e();
                            d51Var2.setText(xd6.M0(2131752562, null));
                            d51 i21 = irb.i(24, trbVar, context, true);
                            i21.setText(xd6.M0(2131742635, null));
                            i21.setEnabled(false);
                            linearLayout12.addView(d51Var2, rwe.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i21, rwe.m(1.0f, 0, 44, 6, 0, 0));
                            i20.addView(linearLayout12);
                            fn7Var2.G0(i20);
                            byte b8 = 1;
                            fn7Var2.z0 = new tt(w65Var, b8);
                            uf4 uf4Var = new uf4((Object) fj3Var2, (Object) w65Var, (Object) i21, (byte) 17);
                            fj3Var2.getViewTreeObserver().addOnScrollChangedListener(new cd(uf4Var, b8));
                            final byte b9 = 0;
                            fj3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new l65(uf4Var, b9));
                            final m65 m65Var = new m65(i21, d51Var2, a75Var4, w65Var, fn7Var2, trbVar, uf4Var);
                            i21.setOnClickListener(new View.OnClickListener() { // from class: n65
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    m65 m65Var2 = m65Var;
                                    switch (b10) {
                                        case 0:
                                            m65Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            m65Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            d51Var2.setOnClickListener(new View.OnClickListener() { // from class: n65
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    m65 m65Var2 = m65Var;
                                    switch (b102) {
                                        case 0:
                                            m65Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            m65Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final u65 u65Var2 = new u65(zArr3, w65Var, fn7Var2, b9);
                            w65Var.r = new qm4(fn7Var2, (byte) 25);
                            final byte b11 = 1;
                            fn7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: k65
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    d86 d86Var2 = d86Var;
                                    w65 w65Var2 = w65Var;
                                    a75 a75Var42 = a75Var4;
                                    Runnable runnable = u65Var2;
                                    boolean[] zArr32 = zArr3;
                                    u65 u65Var22 = (u65) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            hl.r(u65Var22);
                                            a75Var42.u(w65Var2);
                                            if (d86Var2 != null) {
                                                d86Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            hl.r(u65Var22);
                                            a75Var42.u(w65Var2);
                                            if (d86Var2 != null) {
                                                d86Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            fn7Var2.show();
                            hl.e3(u65Var2, Math.max(0L, i9 - a75Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            a75Var4.u(w65Var);
                            e31.c0(a75.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    e31.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                m01 m01Var = (m01) obj5;
                ef7 ef7Var = (ef7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (m01Var != null) {
                    m01Var.b();
                }
                if (user2 != null) {
                    ef7Var.i4(user2, false, false);
                    ef7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i7, user.id, tL_error);
                break;
            case 2:
                k86 k86Var = (k86) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = k86Var.a;
                k86Var.h = -1;
                if (!k86Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        k86Var.c();
                        if (k86Var.a()) {
                            k86.d().g0(tL_error2, false);
                            break;
                        }
                    } else {
                        if (tonconnectpending != null && (tonconnectsession = tonconnectpending.session) != null && !tonconnectsession.closed && !tonconnectsession.closing && !tonconnectsession.pending && str5.equals(tonconnectsession.dapp_client_id)) {
                            ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
                            int size = arrayList.size();
                            while (true) {
                                if (i8 < size) {
                                    TL_wallet.tonConnectRequest tonconnectrequest = arrayList.get(i8);
                                    i8++;
                                    TL_wallet.tonConnectRequest tonconnectrequest2 = tonconnectrequest;
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(k86Var.b).getCurrentTime()) {
                                        if (k86Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            k86Var.c();
                                            a75.q(k86Var.a, k86Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new d86(k86Var, str7, (byte) 3));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i22 = this.b;
                        if (i22 < 10) {
                            u97 u97Var = new u97((Object) k86Var, (Object) str5, (Object) str6, (Object) str7, i22, (byte) 20);
                            k86Var.i = u97Var;
                            hl.e3(u97Var, 500L);
                            break;
                        } else {
                            k86Var.c();
                            if (k86Var.a()) {
                                e31.c0(xd6.M0(2131742557, null));
                                break;
                            }
                        }
                    }
                } else {
                    k86Var.c();
                    break;
                }
                break;
            case 3:
                ggc ggcVar = (ggc) obj4;
                vj0 vj0Var = (vj0) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((id) obj5).dismiss();
                if (tL_error3 != null) {
                    ggcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            vj0Var.c(context2, new d23(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new u28(new rn1(ggcVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                            hl.d3(new z35(ggcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        ed4.g(e3, true);
                        ggcVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                d51 d51Var3 = (d51) obj6;
                nx0 nx0Var = (nx0) obj5;
                View view = (View) obj4;
                km2 km2Var = (km2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                d51Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = nx0Var.F;
                    if (tL_error4 != null) {
                        tn8.u(frameLayout, nx0Var.J0, tL_error4, false);
                        break;
                    } else {
                        new e31(frameLayout, nx0Var.J0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new e31(nx0Var.F, nx0Var.J0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder o = ls2.o("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        o.append(isTestBackend);
                        ed4.b(o.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = y0d.a(km2Var, queryParameter, currentDatacenterId, isTestBackend);
                            sb4 sb4Var = new sb4(applicationContext, x15.c);
                            String str8 = (String) km2Var.e;
                            dbd dbdVar = sb4Var.i;
                            x9e x9eVar = new x9e(dbdVar, str8, "/tg-wear-auth/token", a);
                            dbdVar.b.d(0, x9eVar);
                            ild.a(x9eVar, sh5.f).addOnSuccessListener(new r0a(km2Var, d51Var3, (byte) 27)).addOnFailureListener(new w0d(d51Var3, b3));
                            nx0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            ed4.g(e4, true);
                            new e31(nx0Var.F, nx0Var.J0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ g65(d51 d51Var, nx0 nx0Var, int i, View view, km2 km2Var) {
        this.c = d51Var;
        this.d = nx0Var;
        this.b = i;
        this.e = view;
        this.f = km2Var;
    }

    public /* synthetic */ g65(k86 k86Var, String str, String str2, String str3, int i) {
        this.c = k86Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ g65(Context context, int i, c cVar, trb trbVar, d86 d86Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = trbVar;
        this.f = d86Var;
    }

    public /* synthetic */ g65(LaunchActivity launchActivity, m01 m01Var, ef7 ef7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = m01Var;
        this.e = ef7Var;
        this.b = i;
        this.f = user;
    }
}
