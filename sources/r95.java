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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class r95 implements qkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ r95(ce ceVar, qkc qkcVar, ok0 ok0Var, Context context, int i) {
        this.d = ceVar;
        this.e = qkcVar;
        this.f = ok0Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v52 */
    @Override // qkc
    public final void a(Object obj, Object obj2) {
        la5 la5Var;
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
                ewb ewbVar = (ewb) obj4;
                final pb6 pb6Var = (pb6) obj3;
                final ha5 ha5Var = (ha5) obj;
                String str2 = (String) obj2;
                if (ha5Var != null) {
                    int i9 = ha5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = ha5Var.a;
                    String str3 = ha5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.H1 || uma.w || uma.B || djc.t0 != i7) {
                            cVar.g.u(ha5Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i7);
                        la5 la5Var2 = D.g;
                        ka5 ka5Var = ha5Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final hq7 hq7Var = new hq7(context, ewbVar, new View[0]);
                        hq7Var.z0(jwb.w0(jwb.a7, ewbVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        lf0 lf0Var = new lf0(context);
                        lf0Var.setRoundRadius(am.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            la5Var = la5Var2;
                            i = i7;
                            z = equals;
                            lf0Var.q(vs5.p(g6d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            la5Var = la5Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(lf0Var, b1f.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = la5.v(context, jh6.V(null, null, z ? 2131742766 : 2131742765, tonconnectsession2.manifest.name), 20, ewbVar);
                        v.setTypeface(am.o());
                        linearLayout2.addView(v, b1f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = am.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout2.addView(la5.g(context, K0, ewbVar), b1f.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        tzc tzcVar = new tzc(context, R.drawable.wallet_card_info, 24);
                        tzcVar.getCardHolderView().setMaxLines(2);
                        tzcVar.getCardHolderView().setSingleLine(false);
                        List<ja5> list = ka5Var.b;
                        long j = ka5Var.c;
                        tzcVar.setCardHolder(n1d.b0(((ja5) list.get(0)).a));
                        tzcVar.getBalanceView().setText(la5.j(j));
                        tzcVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout2.addView(tzcVar, b1f.o(-1, -2));
                        final byte b4 = 0;
                        tzcVar.setCardOnClickListener(new View.OnClickListener() { // from class: s95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                hq7 hq7Var2 = hq7Var;
                                switch (b5) {
                                    case 0:
                                        rs1 rs1Var = hq7Var2.h1;
                                        if (1 < hq7Var2.i1.size() && 1 != rs1Var.getCurrentPosition()) {
                                            for (View view2 : rs1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    am.w1(view2);
                                                }
                                            }
                                            rs1Var.C(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        rs1 rs1Var2 = hq7Var2.h1;
                                        if (hq7Var2.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : rs1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    am.w1(view3);
                                                }
                                            }
                                            rs1Var2.C(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        gq7 gq7Var = new gq7(context);
                        gq7Var.getContent().addView(linearLayout2, b1f.c(-2.0f, -1));
                        hq7Var.y0(gq7Var);
                        LinearLayout j2 = gp9.j(context, 1);
                        LinearLayout j3 = gp9.j(context, 0);
                        j2.addView(j3, b1f.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i10 = jwb.i6;
                        pg0 f0 = jwb.f0(jwb.w0(i10, ewbVar), 1, -1);
                        dxb M = hxb.M(i10);
                        imageView.setBackground(f0);
                        hxb.j(imageView, f0, null, M, ewbVar);
                        int i11 = jwb.G6;
                        hxb.s(imageView, i11, ewbVar, PorterDuff.Mode.SRC_IN);
                        n7f.a(imageView);
                        j3.addView(imageView, b1f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        lf0 lf0Var2 = new lf0(context);
                        lf0Var2.setRoundRadius(am.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = j2;
                            lf0Var2.q(vs5.p(g6d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = j2;
                        }
                        j3.addView(lf0Var2, b1f.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        j3.addView(linearLayout3, b1f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(am.o());
                        hxb.X(textView, i11, ewbVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, b1f.o(-1, -2));
                        textView.setText(jh6.M0(2131742737, null));
                        if (TextUtils.isEmpty(K0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            hxb.X(textView2, jwb.z6, ewbVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, b1f.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: s95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                hq7 hq7Var2 = hq7Var;
                                switch (b5) {
                                    case 0:
                                        rs1 rs1Var = hq7Var2.h1;
                                        if (1 < hq7Var2.i1.size() && 1 != rs1Var.getCurrentPosition()) {
                                            for (View view2 : rs1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    am.w1(view2);
                                                }
                                            }
                                            rs1Var.C(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        rs1 rs1Var2 = hq7Var2.h1;
                                        if (hq7Var2.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : rs1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    am.w1(view3);
                                                }
                                            }
                                            rs1Var2.C(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F = la5.F(context, jh6.M0(2131742601, null), ewbVar);
                        String C = la5.C(((ja5) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = jh6.V(null, null, 2131742466, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = jh6.V(null, null, 2131742467, objArr2);
                        }
                        F.addView(la5.b(context, w, V, null, null, ewbVar), b1f.o(-1, -2));
                        linearLayout4.addView(F, b1f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = la5.F(context, jh6.M0(2131742777, null), ewbVar);
                        for (ja5 ja5Var : list) {
                            if (ja5Var.b == null || ja5Var.d != null) {
                                str = null;
                                i3 = 2131742472;
                            } else {
                                i3 = 2131742723;
                                str = null;
                            }
                            F2.addView(la5.b(context, jh6.M0(i3, str), jh6.V(str, str, 2131742467, la5.C(ja5Var.a)), la5.a(-ja5Var.e), ja5Var.d, ewbVar), b1f.o(-1, -2));
                        }
                        linearLayout4.addView(F2, b1f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        al3 al3Var = new al3(context, (byte) 2);
                        al3Var.setFillViewport(false);
                        al3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(al3Var, b1f.o(-1, -2));
                        gq7 gq7Var2 = new gq7(context);
                        gq7Var2.getContent().addView(linearLayout5, b1f.c(-2.0f, -1));
                        hq7Var.y0(gq7Var2);
                        LinearLayout j4 = gp9.j(context, 1);
                        TextView v2 = la5.v(context, null, 14, ewbVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new sg6(am.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(jh6.V(null, null, 2131742689, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        hxb.X(v2, jwb.z6, ewbVar);
                        j4.addView(v2, b1f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(am.M(16.0f), 0, am.M(16.0f), am.M(16.0f));
                        l61 l61Var = new l61(ewbVar, context, true);
                        l61Var.setRoundRadius(24);
                        l61Var.e();
                        l61Var.setText(jh6.M0(2131742713, null));
                        linearLayout6.addView(l61Var, b1f.m(1.0f, 0, 44, 0, 6, 0));
                        l61 i12 = gwb.i(24, ewbVar, context, true);
                        i12.setText(jh6.M0(z ? 2131742562 : 2131742738, null));
                        i12.setEnabled(false);
                        linearLayout6.addView(i12, b1f.m(1.0f, 0, 44, 6, 0, 0));
                        j4.addView(linearLayout6);
                        hq7Var.A0(j4);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final la5 la5Var3 = la5Var;
                        final t95 t95Var = new t95(ha5Var, zArr2, i12, l61Var, la5Var3, hq7Var, zArr, ewbVar);
                        i12.setOnClickListener(new View.OnClickListener() { // from class: u95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                t95 t95Var2 = t95Var;
                                switch (b7) {
                                    case 0:
                                        t95Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        t95Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        l61Var.setOnClickListener(new View.OnClickListener() { // from class: u95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                t95 t95Var2 = t95Var;
                                switch (b7) {
                                    case 0:
                                        t95Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        t95Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final fa5 fa5Var = new fa5(zArr, ha5Var, hq7Var, b5);
                        long j5 = i9;
                        long j6 = ka5Var.a;
                        if (j6 == 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j5, j6) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        ha5Var.r = new wk4(hq7Var, (byte) 29);
                        final byte b7 = 0;
                        hq7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: v95
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                pb6 pb6Var2 = pb6Var;
                                ha5 ha5Var2 = ha5Var;
                                la5 la5Var4 = la5Var3;
                                Runnable runnable = fa5Var;
                                boolean[] zArr3 = zArr;
                                fa5 fa5Var2 = (fa5) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        am.r(fa5Var2);
                                        la5Var4.u(ha5Var2);
                                        if (pb6Var2 != null) {
                                            pb6Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        am.r(fa5Var2);
                                        la5Var4.u(ha5Var2);
                                        if (pb6Var2 != null) {
                                            pb6Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        hq7Var.show();
                        am.g3(fa5Var, max);
                        f92 f92Var = new f92(zArr, ha5Var, zArr2, i12, z, D, v2, hq7Var, ewbVar);
                        WalletEngine2 walletEngine2 = la5Var3.b.b;
                        if (!ha5Var.n && !la5Var3.i(ha5Var) && la5Var3.A(ha5Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(ka5Var, new qd(la5Var3, ha5Var, f92Var, (byte) 23));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(ka5Var, new p((Object) la5Var3, (Object) ha5Var, (Object) f92Var, (byte) 21));
                                break;
                            }
                        } else {
                            f92Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final la5 la5Var4 = c.D(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(ha5Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            hq7 hq7Var2 = new hq7(context, ewbVar, new View[0]);
                            hq7Var2.z0(jwb.w0(jwb.a7, ewbVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = ah4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            hxb.s(k, jwb.G6, ewbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = jwb.i6;
                            pg0 f02 = jwb.f0(jwb.w0(i13, ewbVar), 1, -1);
                            dxb M2 = hxb.M(i13);
                            k.setBackground(f02);
                            hxb.j(k, f02, null, M2, ewbVar);
                            k.setContentDescription(jh6.M0(2131752000, null));
                            k.setOnClickListener(new sg3(ha5Var, hq7Var2, (byte) 25));
                            linearLayout8.addView(k, b1f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            lf0 lf0Var3 = new lf0(context);
                            lf0Var3.setRoundRadius(am.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                lf0Var3.q(vs5.p(g6d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(lf0Var3, b1f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = la5.v(context, jh6.M0(2131742561, null), 18, ewbVar);
                            v3.setTypeface(am.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, b1f.o(-1, -2));
                            TextView v4 = la5.v(context, am.K0(tonconnectsession2.manifest.url, false), 14, ewbVar);
                            int i14 = jwb.z6;
                            hxb.X(v4, i14, ewbVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, b1f.o(-1, -2));
                            linearLayout8.addView(linearLayout9, b1f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, b1f.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(am.M(20.0f), am.M(16.0f), am.M(20.0f), am.M(16.0f));
                            int M3 = am.M(16.0f);
                            int i15 = jwb.d6;
                            ShapeDrawable b0 = jwb.b0(M3, jwb.w0(i15, ewbVar));
                            dxb M4 = hxb.M(i15);
                            linearLayout10.setBackground(b0);
                            hxb.j(linearLayout10, b0, M4, null, ewbVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = jh6.M0(2131742753, null);
                                i4 = 16;
                            }
                            TextView v5 = la5.v(context, M0, i4, ewbVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = la5.v(context, jh6.M0(2131742560, null), 14, ewbVar);
                                v6.setGravity(3);
                                v6.setTypeface(am.o());
                                hxb.X(v6, jwb.L6, ewbVar);
                                linearLayout10.addView(v6, b1f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = la5.v(context, "!", 12, ewbVar);
                                v7.setTypeface(am.o());
                                v7.setTextColor(-1);
                                int M5 = am.M(8.0f);
                                int i16 = jwb.q7;
                                ShapeDrawable b02 = jwb.b0(M5, jwb.w0(i16, ewbVar));
                                dxb M6 = hxb.M(i16);
                                v7.setBackground(b02);
                                hxb.j(v7, b02, M6, null, ewbVar);
                                linearLayout11.addView(v7, b1f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = la5.v(context, jh6.M0(2131742754, null), 14, ewbVar);
                                v8.setGravity(3);
                                v8.setTypeface(am.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, b1f.o(-1, -2));
                                linearLayout10.addView(linearLayout11, b1f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, b1f.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new n15(jSONObject, hq7Var2, ewbVar, (byte) 3));
                            }
                            al3 al3Var2 = new al3(context, (byte) 1);
                            al3Var2.addView(linearLayout10);
                            linearLayout7.addView(al3Var2, b1f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            gq7 gq7Var3 = new gq7(context);
                            gq7Var3.getContent().addView(linearLayout7, b1f.c(-2.0f, -1));
                            hq7Var2.y0(gq7Var3);
                            LinearLayout j7 = gp9.j(context, 1);
                            if (equals2) {
                                TextView v9 = la5.v(context, jh6.M0(2131742579, null), 14, ewbVar);
                                v9.setGravity(3);
                                hxb.X(v9, i14, ewbVar);
                                j7.addView(v9, b1f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
                            l61 l61Var2 = new l61(ewbVar, context, true);
                            l61Var2.setRoundRadius(24);
                            l61Var2.e();
                            l61Var2.setText(jh6.M0(2131752564, null));
                            l61 i17 = gwb.i(24, ewbVar, context, true);
                            i17.setText(jh6.M0(2131742562, null));
                            i17.setEnabled(false);
                            linearLayout12.addView(l61Var2, b1f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i17, b1f.m(1.0f, 0, 44, 6, 0, 0));
                            j7.addView(linearLayout12);
                            hq7Var2.A0(j7);
                            byte b8 = 1;
                            hq7Var2.x0 = new pu(ha5Var, b8);
                            qi4 qi4Var = new qi4((Object) al3Var2, (Object) ha5Var, (Object) i17, (byte) 14);
                            al3Var2.getViewTreeObserver().addOnScrollChangedListener(new nd(qi4Var, b8));
                            final byte b9 = 0;
                            al3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new w95(qi4Var, b9));
                            final x95 x95Var = new x95(i17, l61Var2, la5Var4, ha5Var, hq7Var2, ewbVar, qi4Var);
                            i17.setOnClickListener(new View.OnClickListener() { // from class: y95
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    x95 x95Var2 = x95Var;
                                    switch (b10) {
                                        case 0:
                                            x95Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            x95Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            l61Var2.setOnClickListener(new View.OnClickListener() { // from class: y95
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    x95 x95Var2 = x95Var;
                                    switch (b102) {
                                        case 0:
                                            x95Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            x95Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final fa5 fa5Var2 = new fa5(zArr3, ha5Var, hq7Var2, b9);
                            ha5Var.r = new wk4(hq7Var2, (byte) 29);
                            final byte b11 = 1;
                            hq7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: v95
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    pb6 pb6Var2 = pb6Var;
                                    ha5 ha5Var2 = ha5Var;
                                    la5 la5Var42 = la5Var4;
                                    Runnable runnable = fa5Var2;
                                    boolean[] zArr32 = zArr3;
                                    fa5 fa5Var22 = (fa5) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            am.r(fa5Var22);
                                            la5Var42.u(ha5Var2);
                                            if (pb6Var2 != null) {
                                                pb6Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            am.r(fa5Var22);
                                            la5Var42.u(ha5Var2);
                                            if (pb6Var2 != null) {
                                                pb6Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            hq7Var2.show();
                            am.g3(fa5Var2, Math.max(0L, i9 - la5Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            la5Var4.u(ha5Var);
                            m41.c0(la5.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    m41.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                u11 u11Var = (u11) obj5;
                li7 li7Var = (li7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if (user2 != null) {
                    li7Var.j4(user2, false, false);
                    li7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i7, user.id, tL_error);
                break;
            case 2:
                wb6 wb6Var = (wb6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = wb6Var.a;
                wb6Var.h = -1;
                if (!wb6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        wb6Var.c();
                        if (wb6Var.a()) {
                            wb6.d().g0(tL_error2, false);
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
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(wb6Var.b).getCurrentTime()) {
                                        if (wb6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            wb6Var.c();
                                            la5.q(wb6Var.a, wb6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new pb6(wb6Var, str7, (byte) 1));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i18 = this.b;
                        if (i18 < 10) {
                            ad7 ad7Var = new ad7((Object) wb6Var, (Object) str5, (Object) str6, (Object) str7, i18, (byte) 20);
                            wb6Var.j = ad7Var;
                            am.g3(ad7Var, 500L);
                            break;
                        } else {
                            wb6Var.c();
                            if (wb6Var.a()) {
                                m41.c0(jh6.M0(2131742484, null));
                                break;
                            }
                        }
                    }
                } else {
                    wb6Var.c();
                    break;
                }
                break;
            case 3:
                qkc qkcVar = (qkc) obj4;
                ok0 ok0Var = (ok0) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ce) obj5).dismiss();
                if (tL_error3 != null) {
                    qkcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            ok0Var.d(context2, new z33(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new z68(new ap1(qkcVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            lf4.g(e2, true);
                            am.f3(new k75(qkcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        lf4.g(e3, true);
                        qkcVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                l61 l61Var3 = (l61) obj6;
                vy0 vy0Var = (vy0) obj5;
                View view = (View) obj4;
                ao2 ao2Var = (ao2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                l61Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = vy0Var.E;
                    if (tL_error4 != null) {
                        zr8.u(frameLayout, vy0Var.H0, tL_error4, false);
                        break;
                    } else {
                        new m41(frameLayout, vy0Var.H0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new m41(vy0Var.E, vy0Var.H0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder o = ku2.o("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        o.append(isTestBackend);
                        lf4.b(o.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = i5d.a(ao2Var, queryParameter, currentDatacenterId, isTestBackend);
                            zd4 zd4Var = new zd4(applicationContext, j55.c);
                            String str8 = (String) ao2Var.e;
                            mfd mfdVar = zd4Var.i;
                            fee feeVar = new fee(mfdVar, str8, "/tg-wear-auth/token", a);
                            mfdVar.b.d(0, feeVar);
                            spd.a(feeVar, cl5.f).addOnSuccessListener(new n4a(ao2Var, l61Var3, (byte) 28)).addOnFailureListener(new g5d(l61Var3, b3));
                            vy0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            lf4.g(e4, true);
                            new m41(vy0Var.E, vy0Var.H0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ r95(l61 l61Var, vy0 vy0Var, int i, View view, ao2 ao2Var) {
        this.c = l61Var;
        this.d = vy0Var;
        this.b = i;
        this.e = view;
        this.f = ao2Var;
    }

    public /* synthetic */ r95(wb6 wb6Var, String str, String str2, String str3, int i) {
        this.c = wb6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ r95(Context context, int i, c cVar, ewb ewbVar, pb6 pb6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = ewbVar;
        this.f = pb6Var;
    }

    public /* synthetic */ r95(LaunchActivity launchActivity, u11 u11Var, li7 li7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = u11Var;
        this.e = li7Var;
        this.b = i;
        this.f = user;
    }
}
