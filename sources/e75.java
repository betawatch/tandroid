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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e75 implements lhc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ e75(hd hdVar, lhc lhcVar, m33 m33Var, Context context, int i) {
        this.d = hdVar;
        this.e = lhcVar;
        this.f = m33Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v53 */
    @Override // lhc
    public final void a(Object obj, Object obj2) {
        y75 y75Var;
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
                ysb ysbVar = (ysb) obj4;
                final a96 a96Var = (a96) obj3;
                final u75 u75Var = (u75) obj;
                String str2 = (String) obj2;
                if (u75Var != null) {
                    int i9 = u75Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = u75Var.a;
                    String str3 = u75Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || vja.w || vja.B || bgc.t0 != i7) {
                            cVar.g.u(u75Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i7);
                        y75 y75Var2 = D.g;
                        x75 x75Var = u75Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final fo7 fo7Var = new fo7(context, ysbVar, new View[0]);
                        fo7Var.z0(ctb.v0(ctb.a7, ysbVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        ne0 ne0Var = new ne0(context);
                        ne0Var.setRoundRadius(gl.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            y75Var = y75Var2;
                            i = i7;
                            z = equals;
                            ne0Var.q(jq5.p(b3d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            y75Var = y75Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(ne0Var, uxe.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = y75.v(context, ve6.V(null, null, z ? 2131742839 : 2131742838, tonconnectsession2.manifest.name), 20, ysbVar);
                        v.setTypeface(gl.o());
                        linearLayout2.addView(v, uxe.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = gl.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout2.addView(y75.g(context, K0, ysbVar), uxe.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        owc owcVar = new owc(context, R.drawable.wallet_card_info, 24);
                        owcVar.getCardHolderView().setMaxLines(2);
                        owcVar.getCardHolderView().setSingleLine(false);
                        List<w75> list = x75Var.b;
                        long j = x75Var.c;
                        owcVar.setCardHolder(lyc.Z(((w75) list.get(0)).a));
                        owcVar.getBalanceView().setText(y75.j(j));
                        owcVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout2.addView(owcVar, uxe.o(-1, -2));
                        final byte b4 = 0;
                        owcVar.setCardOnClickListener(new View.OnClickListener() { // from class: f75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                fo7 fo7Var2 = fo7Var;
                                switch (b5) {
                                    case 0:
                                        vr1 vr1Var = fo7Var2.h1;
                                        if (1 < fo7Var2.i1.size() && 1 != vr1Var.getCurrentPosition()) {
                                            for (View view2 : vr1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    gl.u1(view2);
                                                }
                                            }
                                            vr1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        vr1 vr1Var2 = fo7Var2.h1;
                                        if (fo7Var2.i1.size() > 0 && vr1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : vr1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    gl.u1(view3);
                                                }
                                            }
                                            vr1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        eo7 eo7Var = new eo7(context);
                        eo7Var.getContent().addView(linearLayout2, uxe.c(-2.0f, -1));
                        fo7Var.y0(eo7Var);
                        LinearLayout i10 = mm9.i(context, 1);
                        LinearLayout i11 = mm9.i(context, 0);
                        i10.addView(i11, uxe.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = ctb.i6;
                        rf0 f0 = ctb.f0(ctb.v0(i12, ysbVar), 1, -1);
                        wtb M = aub.M(i12);
                        imageView.setBackground(f0);
                        aub.j(imageView, f0, null, M, ysbVar);
                        int i13 = ctb.G6;
                        aub.s(imageView, i13, ysbVar, PorterDuff.Mode.SRC_IN);
                        f4f.a(imageView);
                        i11.addView(imageView, uxe.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        ne0 ne0Var2 = new ne0(context);
                        ne0Var2.setRoundRadius(gl.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = i10;
                            ne0Var2.q(jq5.p(b3d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = i10;
                        }
                        i11.addView(ne0Var2, uxe.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        i11.addView(linearLayout3, uxe.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(gl.o());
                        aub.X(textView, i13, ysbVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, uxe.o(-1, -2));
                        textView.setText(ve6.M0(2131742810, null));
                        if (TextUtils.isEmpty(K0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            aub.X(textView2, ctb.z6, ysbVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, uxe.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: f75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                fo7 fo7Var2 = fo7Var;
                                switch (b5) {
                                    case 0:
                                        vr1 vr1Var = fo7Var2.h1;
                                        if (1 < fo7Var2.i1.size() && 1 != vr1Var.getCurrentPosition()) {
                                            for (View view2 : vr1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    gl.u1(view2);
                                                }
                                            }
                                            vr1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        vr1 vr1Var2 = fo7Var2.h1;
                                        if (fo7Var2.i1.size() > 0 && vr1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : vr1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    gl.u1(view3);
                                                }
                                            }
                                            vr1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F = y75.F(context, ve6.M0(2131742674, null), ysbVar);
                        String C = y75.C(((w75) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = ve6.V(null, null, 2131742539, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = ve6.V(null, null, 2131742540, objArr2);
                        }
                        F.addView(y75.b(context, w, V, null, null, ysbVar), uxe.o(-1, -2));
                        linearLayout4.addView(F, uxe.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = y75.F(context, ve6.M0(2131742850, null), ysbVar);
                        for (w75 w75Var : list) {
                            if (w75Var.b == null || w75Var.d != null) {
                                str = null;
                                i3 = 2131742545;
                            } else {
                                i3 = 2131742796;
                                str = null;
                            }
                            F2.addView(y75.b(context, ve6.M0(i3, str), ve6.V(str, str, 2131742540, y75.C(w75Var.a)), y75.a(-w75Var.e), w75Var.d, ysbVar), uxe.o(-1, -2));
                        }
                        linearLayout4.addView(F2, uxe.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        yj3 yj3Var = new yj3(context, (byte) 2);
                        yj3Var.setFillViewport(false);
                        yj3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(yj3Var, uxe.o(-1, -2));
                        eo7 eo7Var2 = new eo7(context);
                        eo7Var2.getContent().addView(linearLayout5, uxe.c(-2.0f, -1));
                        fo7Var.y0(eo7Var2);
                        LinearLayout i14 = mm9.i(context, 1);
                        TextView v2 = y75.v(context, null, 14, ysbVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new ee6(gl.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(ve6.V(null, null, 2131742762, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        aub.X(v2, ctb.z6, ysbVar);
                        i14.addView(v2, uxe.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(16.0f));
                        o51 o51Var = new o51(ysbVar, context, true);
                        o51Var.setRoundRadius(24);
                        o51Var.e();
                        o51Var.setText(ve6.M0(2131742786, null));
                        linearLayout6.addView(o51Var, uxe.m(1.0f, 0, 44, 0, 6, 0));
                        o51 i15 = nsb.i(24, ysbVar, context, true);
                        i15.setText(ve6.M0(z ? 2131742635 : 2131742811, null));
                        i15.setEnabled(false);
                        linearLayout6.addView(i15, uxe.m(1.0f, 0, 44, 6, 0, 0));
                        i14.addView(linearLayout6);
                        fo7Var.A0(i14);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final y75 y75Var3 = y75Var;
                        final g75 g75Var = new g75(u75Var, zArr2, i15, o51Var, y75Var3, fo7Var, zArr, ysbVar);
                        i15.setOnClickListener(new View.OnClickListener() { // from class: h75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                g75 g75Var2 = g75Var;
                                switch (b7) {
                                    case 0:
                                        g75Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        g75Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        o51Var.setOnClickListener(new View.OnClickListener() { // from class: h75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                g75 g75Var2 = g75Var;
                                switch (b7) {
                                    case 0:
                                        g75Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        g75Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final s75 s75Var = new s75(zArr, u75Var, fo7Var, b5);
                        long j2 = i9;
                        long j3 = x75Var.a;
                        if (j3 == 0) {
                            j3 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        u75Var.r = new ql4(fo7Var, (byte) 26);
                        final byte b7 = 0;
                        fo7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i75
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                a96 a96Var2 = a96Var;
                                u75 u75Var2 = u75Var;
                                y75 y75Var4 = y75Var3;
                                Runnable runnable = s75Var;
                                boolean[] zArr3 = zArr;
                                s75 s75Var2 = (s75) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        gl.r(s75Var2);
                                        y75Var4.u(u75Var2);
                                        if (a96Var2 != null) {
                                            a96Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        gl.r(s75Var2);
                                        y75Var4.u(u75Var2);
                                        if (a96Var2 != null) {
                                            a96Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        fo7Var.show();
                        gl.e3(s75Var, max);
                        l82 l82Var = new l82(zArr, u75Var, zArr2, i15, z, D, v2, fo7Var, ysbVar);
                        WalletEngine2 walletEngine2 = y75Var3.b.b;
                        if (!u75Var.n && !y75Var3.i(u75Var) && y75Var3.A(u75Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(x75Var, new et(y75Var3, u75Var, l82Var, (byte) 22));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(x75Var, new p((Object) y75Var3, (Object) u75Var, (Object) l82Var, (byte) 21));
                                break;
                            }
                        } else {
                            l82Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final y75 y75Var4 = c.D(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(u75Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            fo7 fo7Var2 = new fo7(context, ysbVar, new View[0]);
                            fo7Var2.z0(ctb.v0(ctb.a7, ysbVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = of4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            aub.s(k, ctb.G6, ysbVar, PorterDuff.Mode.SRC_IN);
                            int i16 = ctb.i6;
                            rf0 f02 = ctb.f0(ctb.v0(i16, ysbVar), 1, -1);
                            wtb M2 = aub.M(i16);
                            k.setBackground(f02);
                            aub.j(k, f02, null, M2, ysbVar);
                            k.setContentDescription(ve6.M0(2131751998, null));
                            k.setOnClickListener(new pf3(u75Var, fo7Var2, (byte) 22));
                            linearLayout8.addView(k, uxe.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            ne0 ne0Var3 = new ne0(context);
                            ne0Var3.setRoundRadius(gl.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                ne0Var3.q(jq5.p(b3d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(ne0Var3, uxe.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = y75.v(context, ve6.M0(2131742634, null), 18, ysbVar);
                            v3.setTypeface(gl.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, uxe.o(-1, -2));
                            TextView v4 = y75.v(context, gl.K0(tonconnectsession2.manifest.url, false), 14, ysbVar);
                            int i17 = ctb.z6;
                            aub.X(v4, i17, ysbVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, uxe.o(-1, -2));
                            linearLayout8.addView(linearLayout9, uxe.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, uxe.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(gl.M(20.0f), gl.M(16.0f), gl.M(20.0f), gl.M(16.0f));
                            int M3 = gl.M(16.0f);
                            int i18 = ctb.d6;
                            ShapeDrawable b0 = ctb.b0(M3, ctb.v0(i18, ysbVar));
                            wtb M4 = aub.M(i18);
                            linearLayout10.setBackground(b0);
                            aub.j(linearLayout10, b0, M4, null, ysbVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = ve6.M0(2131742826, null);
                                i4 = 16;
                            }
                            TextView v5 = y75.v(context, M0, i4, ysbVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = y75.v(context, ve6.M0(2131742633, null), 14, ysbVar);
                                v6.setGravity(3);
                                v6.setTypeface(gl.o());
                                aub.X(v6, ctb.L6, ysbVar);
                                linearLayout10.addView(v6, uxe.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = y75.v(context, "!", 12, ysbVar);
                                v7.setTypeface(gl.o());
                                v7.setTextColor(-1);
                                int M5 = gl.M(8.0f);
                                int i19 = ctb.q7;
                                ShapeDrawable b02 = ctb.b0(M5, ctb.v0(i19, ysbVar));
                                wtb M6 = aub.M(i19);
                                v7.setBackground(b02);
                                aub.j(v7, b02, M6, null, ysbVar);
                                linearLayout11.addView(v7, uxe.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = y75.v(context, ve6.M0(2131742827, null), 14, ysbVar);
                                v8.setGravity(3);
                                v8.setTypeface(gl.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, uxe.o(-1, -2));
                                linearLayout10.addView(linearLayout11, uxe.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, uxe.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new az4(jSONObject, fo7Var2, ysbVar, (byte) 3));
                            }
                            yj3 yj3Var2 = new yj3(context, (byte) 1);
                            yj3Var2.addView(linearLayout10);
                            linearLayout7.addView(yj3Var2, uxe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            eo7 eo7Var3 = new eo7(context);
                            eo7Var3.getContent().addView(linearLayout7, uxe.c(-2.0f, -1));
                            fo7Var2.y0(eo7Var3);
                            LinearLayout i20 = mm9.i(context, 1);
                            if (equals2) {
                                TextView v9 = y75.v(context, ve6.M0(2131742652, null), 14, ysbVar);
                                v9.setGravity(3);
                                aub.X(v9, i17, ysbVar);
                                i20.addView(v9, uxe.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                            o51 o51Var2 = new o51(ysbVar, context, true);
                            o51Var2.setRoundRadius(24);
                            o51Var2.e();
                            o51Var2.setText(ve6.M0(2131752562, null));
                            o51 i21 = nsb.i(24, ysbVar, context, true);
                            i21.setText(ve6.M0(2131742635, null));
                            i21.setEnabled(false);
                            linearLayout12.addView(o51Var2, uxe.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i21, uxe.m(1.0f, 0, 44, 6, 0, 0));
                            i20.addView(linearLayout12);
                            fo7Var2.A0(i20);
                            byte b8 = 1;
                            fo7Var2.x0 = new st(u75Var, b8);
                            ug4 ug4Var = new ug4((Object) yj3Var2, (Object) u75Var, (Object) i21, (byte) 16);
                            yj3Var2.getViewTreeObserver().addOnScrollChangedListener(new bd(ug4Var, b8));
                            final byte b9 = 0;
                            yj3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new j75(ug4Var, b9));
                            final k75 k75Var = new k75(i21, o51Var2, y75Var4, u75Var, fo7Var2, ysbVar, ug4Var);
                            i21.setOnClickListener(new View.OnClickListener() { // from class: l75
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    k75 k75Var2 = k75Var;
                                    switch (b10) {
                                        case 0:
                                            k75Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            k75Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            o51Var2.setOnClickListener(new View.OnClickListener() { // from class: l75
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    k75 k75Var2 = k75Var;
                                    switch (b102) {
                                        case 0:
                                            k75Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            k75Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final s75 s75Var2 = new s75(zArr3, u75Var, fo7Var2, b9);
                            u75Var.r = new ql4(fo7Var2, (byte) 26);
                            final byte b11 = 1;
                            fo7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: i75
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    a96 a96Var2 = a96Var;
                                    u75 u75Var2 = u75Var;
                                    y75 y75Var42 = y75Var4;
                                    Runnable runnable = s75Var2;
                                    boolean[] zArr32 = zArr3;
                                    s75 s75Var22 = (s75) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            gl.r(s75Var22);
                                            y75Var42.u(u75Var2);
                                            if (a96Var2 != null) {
                                                a96Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            gl.r(s75Var22);
                                            y75Var42.u(u75Var2);
                                            if (a96Var2 != null) {
                                                a96Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            fo7Var2.show();
                            gl.e3(s75Var2, Math.max(0L, i9 - y75Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            y75Var4.u(u75Var);
                            p31.c0(y75.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    p31.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                x01 x01Var = (x01) obj5;
                fg7 fg7Var = (fg7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (x01Var != null) {
                    x01Var.b();
                }
                if (user2 != null) {
                    fg7Var.i4(user2, false, false);
                    fg7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i7, user.id, tL_error);
                break;
            case 2:
                i96 i96Var = (i96) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = i96Var.a;
                i96Var.h = -1;
                if (!i96Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        i96Var.c();
                        if (i96Var.a()) {
                            i96.d().g0(tL_error2, false);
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
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(i96Var.b).getCurrentTime()) {
                                        if (i96Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            i96Var.c();
                                            y75.q(i96Var.a, i96Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new a96(i96Var, str7, (byte) 3));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i22 = this.b;
                        if (i22 < 10) {
                            va7 va7Var = new va7((Object) i96Var, (Object) str5, (Object) str6, (Object) str7, i22, (byte) 20);
                            i96Var.i = va7Var;
                            gl.e3(va7Var, 500L);
                            break;
                        } else {
                            i96Var.c();
                            if (i96Var.a()) {
                                p31.c0(ve6.M0(2131742557, null));
                                break;
                            }
                        }
                    }
                } else {
                    i96Var.c();
                    break;
                }
                break;
            case 3:
                lhc lhcVar = (lhc) obj4;
                m33 m33Var = (m33) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((hd) obj5).dismiss();
                if (tL_error3 != null) {
                    lhcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            m33Var.c(context2, new x23(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new x38(new do1(lhcVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            ae4.g(e2, true);
                            gl.d3(new x45(lhcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        ae4.g(e3, true);
                        lhcVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                o51 o51Var3 = (o51) obj6;
                yx0 yx0Var = (yx0) obj5;
                View view = (View) obj4;
                dn2 dn2Var = (dn2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                o51Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = yx0Var.E;
                    if (tL_error4 != null) {
                        yo8.u(frameLayout, yx0Var.H0, tL_error4, false);
                        break;
                    } else {
                        new p31(frameLayout, yx0Var.H0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new p31(yx0Var.E, yx0Var.H0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder o = et2.o("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        o.append(isTestBackend);
                        ae4.b(o.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = b2d.a(dn2Var, queryParameter, currentDatacenterId, isTestBackend);
                            oc4 oc4Var = new oc4(applicationContext, w25.c);
                            String str8 = (String) dn2Var.e;
                            gcd gcdVar = oc4Var.i;
                            zae zaeVar = new zae(gcdVar, str8, "/tg-wear-auth/token", a);
                            gcdVar.b.d(0, zaeVar);
                            lmd.a(zaeVar, qi5.f).addOnSuccessListener(new t1a(dn2Var, o51Var3, (byte) 27)).addOnFailureListener(new z1d(o51Var3, b3));
                            yx0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            ae4.g(e4, true);
                            new p31(yx0Var.E, yx0Var.H0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ e75(o51 o51Var, yx0 yx0Var, int i, View view, dn2 dn2Var) {
        this.c = o51Var;
        this.d = yx0Var;
        this.b = i;
        this.e = view;
        this.f = dn2Var;
    }

    public /* synthetic */ e75(i96 i96Var, String str, String str2, String str3, int i) {
        this.c = i96Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ e75(Context context, int i, c cVar, ysb ysbVar, a96 a96Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = ysbVar;
        this.f = a96Var;
    }

    public /* synthetic */ e75(LaunchActivity launchActivity, x01 x01Var, fg7 fg7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = x01Var;
        this.e = fg7Var;
        this.b = i;
        this.f = user;
    }
}
