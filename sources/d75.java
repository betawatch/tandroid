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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d75 implements ohc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ d75(hd hdVar, ohc ohcVar, m33 m33Var, Context context, int i) {
        this.d = hdVar;
        this.e = ohcVar;
        this.f = m33Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v53 */
    @Override // ohc
    public final void a(Object obj, Object obj2) {
        x75 x75Var;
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
                atb atbVar = (atb) obj4;
                final z86 z86Var = (z86) obj3;
                final t75 t75Var = (t75) obj;
                String str2 = (String) obj2;
                if (t75Var != null) {
                    int i9 = t75Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = t75Var.a;
                    String str3 = t75Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || wja.w || wja.B || dgc.t0 != i7) {
                            cVar.g.u(t75Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i7);
                        x75 x75Var2 = D.g;
                        w75 w75Var = t75Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final fo7 fo7Var = new fo7(context, atbVar, new View[0]);
                        fo7Var.z0(etb.v0(etb.a7, atbVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        ne0 ne0Var = new ne0(context);
                        ne0Var.setRoundRadius(gl.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            x75Var = x75Var2;
                            i = i7;
                            z = equals;
                            ne0Var.q(iq5.p(c3d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            x75Var = x75Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(ne0Var, vxe.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = x75.v(context, ue6.V(null, null, z ? 2131742837 : 2131742836, tonconnectsession2.manifest.name), 20, atbVar);
                        v.setTypeface(gl.o());
                        linearLayout2.addView(v, vxe.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = gl.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout2.addView(x75.g(context, K0, atbVar), vxe.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        pwc pwcVar = new pwc(context, R.drawable.wallet_card_info, 24);
                        pwcVar.getCardHolderView().setMaxLines(2);
                        pwcVar.getCardHolderView().setSingleLine(false);
                        List<v75> list = w75Var.b;
                        long j = w75Var.c;
                        pwcVar.setCardHolder(myc.a0(((v75) list.get(0)).a));
                        pwcVar.getBalanceView().setText(x75.j(j));
                        pwcVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout2.addView(pwcVar, vxe.o(-1, -2));
                        final byte b4 = 0;
                        pwcVar.setCardOnClickListener(new View.OnClickListener() { // from class: e75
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
                        eo7Var.getContent().addView(linearLayout2, vxe.c(-2.0f, -1));
                        fo7Var.y0(eo7Var);
                        LinearLayout i10 = nm9.i(context, 1);
                        LinearLayout i11 = nm9.i(context, 0);
                        i10.addView(i11, vxe.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = etb.i6;
                        rf0 f0 = etb.f0(etb.v0(i12, atbVar), 1, -1);
                        ytb M = cub.M(i12);
                        imageView.setBackground(f0);
                        cub.j(imageView, f0, null, M, atbVar);
                        int i13 = etb.G6;
                        cub.s(imageView, i13, atbVar, PorterDuff.Mode.SRC_IN);
                        g4f.a(imageView);
                        i11.addView(imageView, vxe.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        ne0 ne0Var2 = new ne0(context);
                        ne0Var2.setRoundRadius(gl.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = i10;
                            ne0Var2.q(iq5.p(c3d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = i10;
                        }
                        i11.addView(ne0Var2, vxe.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        i11.addView(linearLayout3, vxe.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(gl.o());
                        cub.X(textView, i13, atbVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, vxe.o(-1, -2));
                        textView.setText(ue6.M0(2131742808, null));
                        if (TextUtils.isEmpty(K0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            cub.X(textView2, etb.z6, atbVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, vxe.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: e75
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
                        LinearLayout F = x75.F(context, ue6.M0(2131742672, null), atbVar);
                        String C = x75.C(((v75) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = ue6.V(null, null, 2131742537, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = ue6.V(null, null, 2131742538, objArr2);
                        }
                        F.addView(x75.b(context, w, V, null, null, atbVar), vxe.o(-1, -2));
                        linearLayout4.addView(F, vxe.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = x75.F(context, ue6.M0(2131742848, null), atbVar);
                        for (v75 v75Var : list) {
                            if (v75Var.b == null || v75Var.d != null) {
                                str = null;
                                i3 = 2131742543;
                            } else {
                                i3 = 2131742794;
                                str = null;
                            }
                            F2.addView(x75.b(context, ue6.M0(i3, str), ue6.V(str, str, 2131742538, x75.C(v75Var.a)), x75.a(-v75Var.e), v75Var.d, atbVar), vxe.o(-1, -2));
                        }
                        linearLayout4.addView(F2, vxe.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        yj3 yj3Var = new yj3(context, (byte) 2);
                        yj3Var.setFillViewport(false);
                        yj3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(yj3Var, vxe.o(-1, -2));
                        eo7 eo7Var2 = new eo7(context);
                        eo7Var2.getContent().addView(linearLayout5, vxe.c(-2.0f, -1));
                        fo7Var.y0(eo7Var2);
                        LinearLayout i14 = nm9.i(context, 1);
                        TextView v2 = x75.v(context, null, 14, atbVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new de6(gl.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(ue6.V(null, null, 2131742760, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        cub.X(v2, etb.z6, atbVar);
                        i14.addView(v2, vxe.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(16.0f));
                        o51 o51Var = new o51(atbVar, context, true);
                        o51Var.setRoundRadius(24);
                        o51Var.e();
                        o51Var.setText(ue6.M0(2131742784, null));
                        linearLayout6.addView(o51Var, vxe.m(1.0f, 0, 44, 0, 6, 0));
                        o51 i15 = psb.i(24, atbVar, context, true);
                        i15.setText(ue6.M0(z ? 2131742633 : 2131742809, null));
                        i15.setEnabled(false);
                        linearLayout6.addView(i15, vxe.m(1.0f, 0, 44, 6, 0, 0));
                        i14.addView(linearLayout6);
                        fo7Var.A0(i14);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final x75 x75Var3 = x75Var;
                        final f75 f75Var = new f75(t75Var, zArr2, i15, o51Var, x75Var3, fo7Var, zArr, atbVar);
                        i15.setOnClickListener(new View.OnClickListener() { // from class: g75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                f75 f75Var2 = f75Var;
                                switch (b7) {
                                    case 0:
                                        f75Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        f75Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        o51Var.setOnClickListener(new View.OnClickListener() { // from class: g75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                f75 f75Var2 = f75Var;
                                switch (b7) {
                                    case 0:
                                        f75Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        f75Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final r75 r75Var = new r75(zArr, t75Var, fo7Var, b5);
                        long j2 = i9;
                        long j3 = w75Var.a;
                        if (j3 == 0) {
                            j3 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        t75Var.r = new lj4(fo7Var, (byte) 28);
                        final byte b7 = 0;
                        fo7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: h75
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                z86 z86Var2 = z86Var;
                                t75 t75Var2 = t75Var;
                                x75 x75Var4 = x75Var3;
                                Runnable runnable = r75Var;
                                boolean[] zArr3 = zArr;
                                r75 r75Var2 = (r75) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        gl.r(r75Var2);
                                        x75Var4.u(t75Var2);
                                        if (z86Var2 != null) {
                                            z86Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        gl.r(r75Var2);
                                        x75Var4.u(t75Var2);
                                        if (z86Var2 != null) {
                                            z86Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        fo7Var.show();
                        gl.e3(r75Var, max);
                        l82 l82Var = new l82(zArr, t75Var, zArr2, i15, z, D, v2, fo7Var, atbVar);
                        WalletEngine2 walletEngine2 = x75Var3.b.b;
                        if (!t75Var.n && !x75Var3.i(t75Var) && x75Var3.A(t75Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(w75Var, new et(x75Var3, t75Var, l82Var, (byte) 22));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(w75Var, new p((Object) x75Var3, (Object) t75Var, (Object) l82Var, (byte) 21));
                                break;
                            }
                        } else {
                            l82Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final x75 x75Var4 = c.D(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(t75Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            fo7 fo7Var2 = new fo7(context, atbVar, new View[0]);
                            fo7Var2.z0(etb.v0(etb.a7, atbVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = nf4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            cub.s(k, etb.G6, atbVar, PorterDuff.Mode.SRC_IN);
                            int i16 = etb.i6;
                            rf0 f02 = etb.f0(etb.v0(i16, atbVar), 1, -1);
                            ytb M2 = cub.M(i16);
                            k.setBackground(f02);
                            cub.j(k, f02, null, M2, atbVar);
                            k.setContentDescription(ue6.M0(2131751998, null));
                            k.setOnClickListener(new pf3(t75Var, fo7Var2, (byte) 22));
                            linearLayout8.addView(k, vxe.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            ne0 ne0Var3 = new ne0(context);
                            ne0Var3.setRoundRadius(gl.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                ne0Var3.q(iq5.p(c3d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(ne0Var3, vxe.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = x75.v(context, ue6.M0(2131742632, null), 18, atbVar);
                            v3.setTypeface(gl.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, vxe.o(-1, -2));
                            TextView v4 = x75.v(context, gl.K0(tonconnectsession2.manifest.url, false), 14, atbVar);
                            int i17 = etb.z6;
                            cub.X(v4, i17, atbVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, vxe.o(-1, -2));
                            linearLayout8.addView(linearLayout9, vxe.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, vxe.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(gl.M(20.0f), gl.M(16.0f), gl.M(20.0f), gl.M(16.0f));
                            int M3 = gl.M(16.0f);
                            int i18 = etb.d6;
                            ShapeDrawable b0 = etb.b0(M3, etb.v0(i18, atbVar));
                            ytb M4 = cub.M(i18);
                            linearLayout10.setBackground(b0);
                            cub.j(linearLayout10, b0, M4, null, atbVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = ue6.M0(2131742824, null);
                                i4 = 16;
                            }
                            TextView v5 = x75.v(context, M0, i4, atbVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = x75.v(context, ue6.M0(2131742631, null), 14, atbVar);
                                v6.setGravity(3);
                                v6.setTypeface(gl.o());
                                cub.X(v6, etb.L6, atbVar);
                                linearLayout10.addView(v6, vxe.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = x75.v(context, "!", 12, atbVar);
                                v7.setTypeface(gl.o());
                                v7.setTextColor(-1);
                                int M5 = gl.M(8.0f);
                                int i19 = etb.q7;
                                ShapeDrawable b02 = etb.b0(M5, etb.v0(i19, atbVar));
                                ytb M6 = cub.M(i19);
                                v7.setBackground(b02);
                                cub.j(v7, b02, M6, null, atbVar);
                                linearLayout11.addView(v7, vxe.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = x75.v(context, ue6.M0(2131742825, null), 14, atbVar);
                                v8.setGravity(3);
                                v8.setTypeface(gl.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, vxe.o(-1, -2));
                                linearLayout10.addView(linearLayout11, vxe.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, vxe.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new zy4(jSONObject, fo7Var2, atbVar, (byte) 3));
                            }
                            yj3 yj3Var2 = new yj3(context, (byte) 1);
                            yj3Var2.addView(linearLayout10);
                            linearLayout7.addView(yj3Var2, vxe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            eo7 eo7Var3 = new eo7(context);
                            eo7Var3.getContent().addView(linearLayout7, vxe.c(-2.0f, -1));
                            fo7Var2.y0(eo7Var3);
                            LinearLayout i20 = nm9.i(context, 1);
                            if (equals2) {
                                TextView v9 = x75.v(context, ue6.M0(2131742650, null), 14, atbVar);
                                v9.setGravity(3);
                                cub.X(v9, i17, atbVar);
                                i20.addView(v9, vxe.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
                            o51 o51Var2 = new o51(atbVar, context, true);
                            o51Var2.setRoundRadius(24);
                            o51Var2.e();
                            o51Var2.setText(ue6.M0(2131752562, null));
                            o51 i21 = psb.i(24, atbVar, context, true);
                            i21.setText(ue6.M0(2131742633, null));
                            i21.setEnabled(false);
                            linearLayout12.addView(o51Var2, vxe.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i21, vxe.m(1.0f, 0, 44, 6, 0, 0));
                            i20.addView(linearLayout12);
                            fo7Var2.A0(i20);
                            byte b8 = 1;
                            fo7Var2.x0 = new st(t75Var, b8);
                            tg4 tg4Var = new tg4((Object) yj3Var2, (Object) t75Var, (Object) i21, (byte) 16);
                            yj3Var2.getViewTreeObserver().addOnScrollChangedListener(new bd(tg4Var, b8));
                            final byte b9 = 0;
                            yj3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new i75(tg4Var, b9));
                            final j75 j75Var = new j75(i21, o51Var2, x75Var4, t75Var, fo7Var2, atbVar, tg4Var);
                            i21.setOnClickListener(new View.OnClickListener() { // from class: k75
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    j75 j75Var2 = j75Var;
                                    switch (b10) {
                                        case 0:
                                            j75Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            j75Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            o51Var2.setOnClickListener(new View.OnClickListener() { // from class: k75
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    j75 j75Var2 = j75Var;
                                    switch (b102) {
                                        case 0:
                                            j75Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            j75Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final r75 r75Var2 = new r75(zArr3, t75Var, fo7Var2, b9);
                            t75Var.r = new lj4(fo7Var2, (byte) 28);
                            final byte b11 = 1;
                            fo7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: h75
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    z86 z86Var2 = z86Var;
                                    t75 t75Var2 = t75Var;
                                    x75 x75Var42 = x75Var4;
                                    Runnable runnable = r75Var2;
                                    boolean[] zArr32 = zArr3;
                                    r75 r75Var22 = (r75) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            gl.r(r75Var22);
                                            x75Var42.u(t75Var2);
                                            if (z86Var2 != null) {
                                                z86Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            gl.r(r75Var22);
                                            x75Var42.u(t75Var2);
                                            if (z86Var2 != null) {
                                                z86Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            fo7Var2.show();
                            gl.e3(r75Var2, Math.max(0L, i9 - x75Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            x75Var4.u(t75Var);
                            p31.c0(x75.h("display signing data", e));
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
                                            x75.q(i96Var.a, i96Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new z86(i96Var, str7, (byte) 3));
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
                                p31.c0(ue6.M0(2131742555, null));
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
                ohc ohcVar = (ohc) obj4;
                m33 m33Var = (m33) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((hd) obj5).dismiss();
                if (tL_error3 != null) {
                    ohcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            m33Var.c(context2, new x23(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new y38(new do1(ohcVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            zd4.g(e2, true);
                            gl.d3(new w45(ohcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        zd4.g(e3, true);
                        ohcVar.a(null, e3.getMessage());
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
                        zo8.u(frameLayout, yx0Var.H0, tL_error4, false);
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
                        zd4.b(o.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = c2d.a(dn2Var, queryParameter, currentDatacenterId, isTestBackend);
                            nc4 nc4Var = new nc4(applicationContext, v25.c);
                            String str8 = (String) dn2Var.e;
                            hcd hcdVar = nc4Var.i;
                            abe abeVar = new abe(hcdVar, str8, "/tg-wear-auth/token", a);
                            hcdVar.b.d(0, abeVar);
                            mmd.a(abeVar, pi5.f).addOnSuccessListener(new u1a(dn2Var, o51Var3, (byte) 27)).addOnFailureListener(new a2d(o51Var3, b3));
                            yx0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            zd4.g(e4, true);
                            new p31(yx0Var.E, yx0Var.H0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ d75(o51 o51Var, yx0 yx0Var, int i, View view, dn2 dn2Var) {
        this.c = o51Var;
        this.d = yx0Var;
        this.b = i;
        this.e = view;
        this.f = dn2Var;
    }

    public /* synthetic */ d75(i96 i96Var, String str, String str2, String str3, int i) {
        this.c = i96Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ d75(Context context, int i, c cVar, atb atbVar, z86 z86Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = atbVar;
        this.f = z86Var;
    }

    public /* synthetic */ d75(LaunchActivity launchActivity, x01 x01Var, fg7 fg7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = x01Var;
        this.e = fg7Var;
        this.b = i;
        this.f = user;
    }
}
