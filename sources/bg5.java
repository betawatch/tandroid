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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bg5 implements xfe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bg5(df dfVar, xfe xfeVar, om0 om0Var, Context context, int i) {
        this.d = dfVar;
        this.e = xfeVar;
        this.f = om0Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v47 */
    @Override // xfe
    public final void a(Object obj, Object obj2) {
        ug5 ug5Var;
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
        e T;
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
                bqd bqdVar = (bqd) obj4;
                final vi6 vi6Var = (vi6) obj3;
                final rg5 rg5Var = (rg5) obj;
                String str2 = (String) obj2;
                if (rg5Var != null) {
                    int i9 = rg5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = rg5Var.a;
                    String str3 = rg5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.M1 || pwa.v || pwa.A || aee.w0 != i7) {
                            cVar.g.u(rg5Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c F = c.F(i7);
                        ug5 ug5Var2 = F.g;
                        tg5 tg5Var = rg5Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final gy7 gy7Var = new gy7(context, bqdVar, new View[0]);
                        gy7Var.A0(fqd.u0(fqd.U6, bqdVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        vg0 vg0Var = new vg0(context);
                        vg0Var.setRoundRadius(an.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            ug5Var = ug5Var2;
                            i = i7;
                            z = equals;
                            vg0Var.q(mz5.p(b3f.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            ug5Var = ug5Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(vg0Var, hyg.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = ug5.v(context, oo6.V(null, null, z ? 2131742640 : 2131742639, tonconnectsession2.manifest.name), 20, bqdVar);
                        v.setTypeface(an.o());
                        linearLayout2.addView(v, hyg.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String L0 = an.L0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(L0)) {
                            linearLayout2.addView(ug5.g(context, L0, bqdVar), hyg.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        nwe nweVar = new nwe(context, R.drawable.wallet_card_info, 24);
                        nweVar.getCardHolderView().setMaxLines(2);
                        nweVar.getCardHolderView().setSingleLine(false);
                        List<sg5> list = tg5Var.b;
                        long j = tg5Var.c;
                        nweVar.setCardHolder(kye.i0(((sg5) list.get(0)).a));
                        nweVar.getBalanceView().setText(ug5.j(j));
                        nweVar.getUsdBalanceView().setText(F.s(j, false));
                        linearLayout2.addView(nweVar, hyg.o(-1, -2));
                        final byte b4 = 0;
                        nweVar.setCardOnClickListener(new View.OnClickListener() { // from class: cg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                gy7 gy7Var2 = gy7Var;
                                switch (b5) {
                                    case 0:
                                        yt1 yt1Var = gy7Var2.k1;
                                        if (1 < gy7Var2.l1.size() && 1 != yt1Var.getCurrentPosition()) {
                                            for (View view2 : yt1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    an.x1(view2);
                                                }
                                            }
                                            yt1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        yt1 yt1Var2 = gy7Var2.k1;
                                        if (gy7Var2.l1.size() > 0 && yt1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : yt1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    an.x1(view3);
                                                }
                                            }
                                            yt1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        fy7 fy7Var = new fy7(context);
                        fy7Var.getContent().addView(linearLayout2, hyg.c(-2.0f, -1));
                        gy7Var.z0(fy7Var);
                        LinearLayout j2 = dd9.j(context, 1);
                        LinearLayout j3 = dd9.j(context, 0);
                        j2.addView(j3, hyg.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i10 = fqd.c6;
                        f3a d0 = fqd.d0(fqd.u0(i10, bqdVar), 1, -1);
                        drd M = hrd.M(i10);
                        imageView.setBackground(d0);
                        hrd.j(imageView, d0, null, M, bqdVar);
                        int i11 = fqd.A6;
                        hrd.s(imageView, i11, bqdVar, PorterDuff.Mode.SRC_IN);
                        y4h.a(imageView);
                        j3.addView(imageView, hyg.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        vg0 vg0Var2 = new vg0(context);
                        vg0Var2.setRoundRadius(an.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = j2;
                            vg0Var2.q(mz5.p(b3f.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = j2;
                        }
                        j3.addView(vg0Var2, hyg.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        j3.addView(linearLayout3, hyg.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(an.o());
                        hrd.X(textView, i11, bqdVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, hyg.o(-1, -2));
                        textView.setText(oo6.M0(2131742610, null));
                        if (TextUtils.isEmpty(L0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            hrd.X(textView2, fqd.t6, bqdVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, hyg.o(-1, -2));
                            textView2.setText(L0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: cg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                gy7 gy7Var2 = gy7Var;
                                switch (b5) {
                                    case 0:
                                        yt1 yt1Var = gy7Var2.k1;
                                        if (1 < gy7Var2.l1.size() && 1 != yt1Var.getCurrentPosition()) {
                                            for (View view2 : yt1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    an.x1(view2);
                                                }
                                            }
                                            yt1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        yt1 yt1Var2 = gy7Var2.k1;
                                        if (gy7Var2.l1.size() > 0 && yt1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : yt1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    an.x1(view3);
                                                }
                                            }
                                            yt1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F2 = ug5.F(context, oo6.M0(2131742474, null), bqdVar);
                        String C = ug5.C(((sg5) list.get(0)).a);
                        SpannableStringBuilder y = c.y(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = oo6.V(null, null, 2131742335, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = oo6.V(null, null, 2131742336, objArr2);
                        }
                        F2.addView(ug5.b(context, y, V, null, null, bqdVar), hyg.o(-1, -2));
                        linearLayout4.addView(F2, hyg.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F3 = ug5.F(context, oo6.M0(2131742651, null), bqdVar);
                        for (sg5 sg5Var : list) {
                            if (sg5Var.b == null || sg5Var.d != null) {
                                str = null;
                                i3 = 2131742341;
                            } else {
                                i3 = 2131742596;
                                str = null;
                            }
                            F3.addView(ug5.b(context, oo6.M0(i3, str), oo6.V(str, str, 2131742336, ug5.C(sg5Var.a)), ug5.a(-sg5Var.e), sg5Var.d, bqdVar), hyg.o(-1, -2));
                        }
                        linearLayout4.addView(F3, hyg.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        yo3 yo3Var = new yo3(context, (byte) 2);
                        yo3Var.setFillViewport(false);
                        yo3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(yo3Var, hyg.o(-1, -2));
                        fy7 fy7Var2 = new fy7(context);
                        fy7Var2.getContent().addView(linearLayout5, hyg.c(-2.0f, -1));
                        gy7Var.z0(fy7Var2);
                        LinearLayout j4 = dd9.j(context, 1);
                        TextView v2 = ug5.v(context, null, 14, bqdVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new xn6(an.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(oo6.V(null, null, 2131742562, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        hrd.X(v2, fqd.t6, bqdVar);
                        j4.addView(v2, hyg.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(16.0f));
                        y71 y71Var = new y71(bqdVar, context, true);
                        y71Var.setRoundRadius(24);
                        y71Var.e();
                        y71Var.setText(oo6.M0(2131742586, null));
                        linearLayout6.addView(y71Var, hyg.m(1.0f, 0, 44, 0, 6, 0));
                        y71 g = uwb.g(24, bqdVar, context, true);
                        g.setText(oo6.M0(z ? 2131742434 : 2131742611, null));
                        g.setEnabled(false);
                        linearLayout6.addView(g, hyg.m(1.0f, 0, 44, 6, 0, 0));
                        j4.addView(linearLayout6);
                        gy7Var.B0(j4);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final ug5 ug5Var3 = ug5Var;
                        final dg5 dg5Var = new dg5(rg5Var, zArr2, g, y71Var, ug5Var3, gy7Var, zArr, bqdVar);
                        g.setOnClickListener(new View.OnClickListener() { // from class: eg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                dg5 dg5Var2 = dg5Var;
                                switch (b7) {
                                    case 0:
                                        dg5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        dg5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        y71Var.setOnClickListener(new View.OnClickListener() { // from class: eg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                dg5 dg5Var2 = dg5Var;
                                switch (b7) {
                                    case 0:
                                        dg5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        dg5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final pg5 pg5Var = new pg5(zArr, rg5Var, gy7Var, b5);
                        long j5 = i9;
                        long j6 = tg5Var.a;
                        if (j6 == 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j5, j6) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        rg5Var.r = new kb5(gy7Var, (byte) 6);
                        final byte b7 = 0;
                        gy7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fg5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                vi6 vi6Var2 = vi6Var;
                                rg5 rg5Var2 = rg5Var;
                                ug5 ug5Var4 = ug5Var3;
                                Runnable runnable = pg5Var;
                                boolean[] zArr3 = zArr;
                                pg5 pg5Var2 = (pg5) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        an.r(pg5Var2);
                                        ug5Var4.u(rg5Var2);
                                        if (vi6Var2 != null) {
                                            vi6Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        an.r(pg5Var2);
                                        ug5Var4.u(rg5Var2);
                                        if (vi6Var2 != null) {
                                            vi6Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        gy7Var.show();
                        an.i3(pg5Var, max);
                        xa2 xa2Var = new xa2(zArr, rg5Var, zArr2, g, z, F, v2, gy7Var, bqdVar);
                        WalletEngine2 walletEngine2 = ug5Var3.b.b;
                        if (!rg5Var.n && !ug5Var3.i(rg5Var) && ug5Var3.A(rg5Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(tg5Var, new ho7(ug5Var3, rg5Var, xa2Var, (byte) 24));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(tg5Var, new o((Object) ug5Var3, (Object) rg5Var, (Object) xa2Var, (byte) 21));
                                break;
                            }
                        } else {
                            xa2Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final ug5 ug5Var4 = c.F(i7).g;
                        try {
                            JSONObject c = p4h.c(rg5Var.k);
                            boolean equals2 = "text".equals(c.optString(TeXSymbolParser.TYPE_ATTR));
                            gy7 gy7Var2 = new gy7(context, bqdVar, new View[0]);
                            gy7Var2.A0(fqd.u0(fqd.U6, bqdVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView l = jl4.l(context, R.drawable.ic_ab_close);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            hrd.s(l, fqd.A6, bqdVar, PorterDuff.Mode.SRC_IN);
                            int i12 = fqd.c6;
                            f3a d02 = fqd.d0(fqd.u0(i12, bqdVar), 1, -1);
                            drd M2 = hrd.M(i12);
                            l.setBackground(d02);
                            hrd.j(l, d02, null, M2, bqdVar);
                            l.setContentDescription(oo6.M0(2131751964, null));
                            l.setOnClickListener(new pk3(rg5Var, gy7Var2, (byte) 25));
                            linearLayout8.addView(l, hyg.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            vg0 vg0Var3 = new vg0(context);
                            vg0Var3.setRoundRadius(an.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                vg0Var3.q(mz5.p(b3f.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(vg0Var3, hyg.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = ug5.v(context, oo6.M0(2131742433, null), 18, bqdVar);
                            v3.setTypeface(an.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, hyg.o(-1, -2));
                            TextView v4 = ug5.v(context, an.L0(tonconnectsession2.manifest.url, false), 14, bqdVar);
                            int i13 = fqd.t6;
                            hrd.X(v4, i13, bqdVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, hyg.o(-1, -2));
                            linearLayout8.addView(linearLayout9, hyg.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, hyg.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(an.M(20.0f), an.M(16.0f), an.M(20.0f), an.M(16.0f));
                            int M3 = an.M(16.0f);
                            int i14 = fqd.X5;
                            ShapeDrawable Z = fqd.Z(M3, fqd.u0(i14, bqdVar));
                            drd M4 = hrd.M(i14);
                            linearLayout10.setBackground(Z);
                            hrd.j(linearLayout10, Z, M4, null, bqdVar);
                            if (equals2) {
                                M0 = c.optString("text");
                                i4 = 14;
                            } else {
                                M0 = oo6.M0(2131742627, null);
                                i4 = 16;
                            }
                            TextView v5 = ug5.v(context, M0, i4, bqdVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = ug5.v(context, oo6.M0(2131742432, null), 14, bqdVar);
                                v6.setGravity(3);
                                v6.setTypeface(an.o());
                                hrd.X(v6, fqd.F6, bqdVar);
                                linearLayout10.addView(v6, hyg.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = ug5.v(context, "!", 12, bqdVar);
                                v7.setTypeface(an.o());
                                v7.setTextColor(-1);
                                int M5 = an.M(8.0f);
                                int i15 = fqd.k7;
                                ShapeDrawable Z2 = fqd.Z(M5, fqd.u0(i15, bqdVar));
                                drd M6 = hrd.M(i15);
                                v7.setBackground(Z2);
                                hrd.j(v7, Z2, M6, null, bqdVar);
                                linearLayout11.addView(v7, hyg.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = ug5.v(context, oo6.M0(2131742628, null), 14, bqdVar);
                                v8.setGravity(3);
                                v8.setTypeface(an.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, hyg.o(-1, -2));
                                linearLayout10.addView(linearLayout11, hyg.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, hyg.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new k75(c, gy7Var2, bqdVar, (byte) 3));
                            }
                            yo3 yo3Var2 = new yo3(context, (byte) 1);
                            yo3Var2.addView(linearLayout10);
                            linearLayout7.addView(yo3Var2, hyg.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            fy7 fy7Var3 = new fy7(context);
                            fy7Var3.getContent().addView(linearLayout7, hyg.c(-2.0f, -1));
                            gy7Var2.z0(fy7Var3);
                            LinearLayout j7 = dd9.j(context, 1);
                            if (equals2) {
                                TextView v9 = ug5.v(context, oo6.M0(2131742451, null), 14, bqdVar);
                                v9.setGravity(3);
                                hrd.X(v9, i13, bqdVar);
                                j7.addView(v9, hyg.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                            y71 y71Var2 = new y71(bqdVar, context, true);
                            y71Var2.setRoundRadius(24);
                            y71Var2.e();
                            y71Var2.setText(oo6.M0(2131752532, null));
                            y71 g2 = uwb.g(24, bqdVar, context, true);
                            g2.setText(oo6.M0(2131742434, null));
                            g2.setEnabled(false);
                            linearLayout12.addView(y71Var2, hyg.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(g2, hyg.m(1.0f, 0, 44, 6, 0, 0));
                            j7.addView(linearLayout12);
                            gy7Var2.B0(j7);
                            byte b8 = 1;
                            gy7Var2.A0 = new qv(rg5Var, b8);
                            in4 in4Var = new in4((Object) yo3Var2, (Object) rg5Var, (Object) g2, (byte) 16);
                            yo3Var2.getViewTreeObserver().addOnScrollChangedListener(new pe(in4Var, b8));
                            final byte b9 = 0;
                            yo3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new gg5(in4Var, b9));
                            final hg5 hg5Var = new hg5(g2, y71Var2, ug5Var4, rg5Var, gy7Var2, bqdVar, in4Var);
                            g2.setOnClickListener(new View.OnClickListener() { // from class: ig5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    hg5 hg5Var2 = hg5Var;
                                    switch (b10) {
                                        case 0:
                                            hg5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            hg5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            y71Var2.setOnClickListener(new View.OnClickListener() { // from class: ig5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    hg5 hg5Var2 = hg5Var;
                                    switch (b102) {
                                        case 0:
                                            hg5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            hg5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final pg5 pg5Var2 = new pg5(zArr3, rg5Var, gy7Var2, b9);
                            rg5Var.r = new kb5(gy7Var2, (byte) 6);
                            final byte b11 = 1;
                            gy7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: fg5
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    vi6 vi6Var2 = vi6Var;
                                    rg5 rg5Var2 = rg5Var;
                                    ug5 ug5Var42 = ug5Var4;
                                    Runnable runnable = pg5Var2;
                                    boolean[] zArr32 = zArr3;
                                    pg5 pg5Var22 = (pg5) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            an.r(pg5Var22);
                                            ug5Var42.u(rg5Var2);
                                            if (vi6Var2 != null) {
                                                vi6Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            an.r(pg5Var22);
                                            ug5Var42.u(rg5Var2);
                                            if (vi6Var2 != null) {
                                                vi6Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            gy7Var2.show();
                            an.i3(pg5Var2, Math.max(0L, i9 - ug5Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            ug5Var4.u(rg5Var);
                            w51.c0(ug5.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    w51.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                e31 e31Var = (e31) obj5;
                wp7 wp7Var = (wp7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.I1;
                if (e31Var != null) {
                    e31Var.b();
                }
                if (user2 != null) {
                    wp7Var.p4(user2, false, false);
                    wp7Var.k3(user2, 0, true, null);
                }
                launchActivity.n0(i7, user.id, tL_error);
                break;
            case 2:
                cj6 cj6Var = (cj6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                spc spcVar = (spc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = cj6Var.a;
                cj6Var.h = -1;
                if (!cj6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        cj6Var.c();
                        if (cj6Var.a()) {
                            cj6.d().g0(tL_error2, false);
                            break;
                        }
                    } else {
                        if (spcVar != null && (tonconnectsession = spcVar.session) != null && !tonconnectsession.closed && !tonconnectsession.closing && !tonconnectsession.pending && str5.equals(tonconnectsession.dapp_client_id)) {
                            ArrayList<TL_wallet.tonConnectRequest> arrayList = spcVar.requests;
                            int size = arrayList.size();
                            while (true) {
                                if (i8 < size) {
                                    TL_wallet.tonConnectRequest tonconnectrequest = arrayList.get(i8);
                                    i8++;
                                    TL_wallet.tonConnectRequest tonconnectrequest2 = tonconnectrequest;
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == spcVar.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(cj6Var.b).getCurrentTime()) {
                                        if (cj6Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                            cj6Var.c();
                                            ug5.q(cj6Var.a, cj6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, T.getResourceProvider(), new vi6(cj6Var, str7, (byte) 3));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i16 = this.b;
                        if (i16 < 10) {
                            ek7 ek7Var = new ek7((Object) cj6Var, (Object) str5, (Object) str6, (Object) str7, i16, (byte) 20);
                            cj6Var.j = ek7Var;
                            an.i3(ek7Var, 500L);
                            break;
                        } else {
                            cj6Var.c();
                            if (cj6Var.a()) {
                                w51.c0(oo6.M0(2131742353, null));
                                break;
                            }
                        }
                    }
                } else {
                    cj6Var.c();
                    break;
                }
                break;
            case 3:
                xfe xfeVar = (xfe) obj4;
                om0 om0Var = (om0) obj3;
                Context context2 = (Context) obj6;
                xfc xfcVar = (xfc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((df) obj5).dismiss();
                if (tL_error3 != null) {
                    xfeVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            om0Var.c(context2, new k63(new JSONObject(xfcVar.options.data).getJSONObject("publicKey").toString()), new ef8(new gq1(xfeVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            lk4.g(e2, true);
                            an.h3(new ud5(xfeVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        lk4.g(e3, true);
                        xfeVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                y71 y71Var3 = (y71) obj6;
                d01 d01Var = (d01) obj5;
                View view = (View) obj4;
                iq2 iq2Var = (iq2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                y71Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = d01Var.H;
                    if (tL_error4 != null) {
                        g09.v(frameLayout, d01Var.K0, tL_error4, false);
                        break;
                    } else {
                        new w51(frameLayout, d01Var.K0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new w51(d01Var.H, d01Var.K0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder p = rw2.p("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        p.append(isTestBackend);
                        lk4.b(p.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = d2f.a(iq2Var, queryParameter, currentDatacenterId, isTestBackend);
                            zi4 zi4Var = new zi4(applicationContext, tb5.c);
                            String str8 = (String) iq2Var.e;
                            icf icfVar = zi4Var.i;
                            xag xagVar = new xag(icfVar, str8, "/tg-wear-auth/token", a);
                            icfVar.b.d(0, xagVar);
                            smf.a(xagVar, jgg.e).addOnSuccessListener(new tpe(iq2Var, y71Var3, (byte) 4)).addOnFailureListener(new b2f(y71Var3, b3));
                            d01Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            lk4.g(e4, true);
                            new w51(d01Var.H, d01Var.K0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ bg5(y71 y71Var, d01 d01Var, int i, View view, iq2 iq2Var) {
        this.c = y71Var;
        this.d = d01Var;
        this.b = i;
        this.e = view;
        this.f = iq2Var;
    }

    public /* synthetic */ bg5(cj6 cj6Var, String str, String str2, String str3, int i) {
        this.c = cj6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ bg5(Context context, int i, c cVar, bqd bqdVar, vi6 vi6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = bqdVar;
        this.f = vi6Var;
    }

    public /* synthetic */ bg5(LaunchActivity launchActivity, e31 e31Var, wp7 wp7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = e31Var;
        this.e = wp7Var;
        this.b = i;
        this.f = user;
    }
}
