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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class hg5 implements vwc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hg5(ef efVar, vwc vwcVar, h73 h73Var, Context context, int i) {
        this.d = efVar;
        this.e = vwcVar;
        this.f = h73Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v43 */
    @Override // vwc
    public final void a(Object obj, Object obj2) {
        xg5 xg5Var;
        bh5 bh5Var;
        boolean z;
        LinearLayout linearLayout;
        final int i;
        CharSequence V;
        String str;
        int i2;
        String M0;
        int i3;
        int i4;
        int i5;
        TL_wallet.tonConnectSession tonconnectsession;
        e T;
        byte b = this.a;
        byte b2 = 3;
        int i6 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        int i7 = 0;
        byte b3 = 1;
        switch (b) {
            case 0:
                Context context = (Context) obj6;
                c cVar = (c) obj5;
                z6c z6cVar = (z6c) obj4;
                final bj6 bj6Var = (bj6) obj3;
                final xg5 xg5Var2 = (xg5) obj;
                String str2 = (String) obj2;
                if (xg5Var2 != null) {
                    int i8 = xg5Var2.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = xg5Var2.a;
                    String str3 = xg5Var2.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.M1 || xwa.v || xwa.A || yuc.w0 != i6) {
                            cVar.g.u(xg5Var2);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c F = c.F(i6);
                        bh5 bh5Var2 = F.g;
                        ah5 ah5Var = xg5Var2.f;
                        boolean equals = "signMessage".equals(str3);
                        final jy7 jy7Var = new jy7(context, z6cVar, new View[0]);
                        jy7Var.A0(d7c.u0(d7c.U6, z6cVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        yg0 yg0Var = new yg0(context);
                        yg0Var.setRoundRadius(cn.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            xg5Var = xg5Var2;
                            bh5Var = bh5Var2;
                            z = equals;
                            yg0Var.q(tz5.p(bkd.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            xg5Var = xg5Var2;
                            bh5Var = bh5Var2;
                            z = equals;
                        }
                        linearLayout2.addView(yg0Var, eff.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = bh5.v(context, uo6.V(null, null, z ? 2131742640 : 2131742639, tonconnectsession2.manifest.name), 20, z6cVar);
                        v.setTypeface(cn.o());
                        linearLayout2.addView(v, eff.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String L0 = cn.L0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(L0)) {
                            linearLayout2.addView(bh5.g(context, L0, z6cVar), eff.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        kdd kddVar = new kdd(context, R.drawable.wallet_card_info, 24);
                        kddVar.getCardHolderView().setMaxLines(2);
                        kddVar.getCardHolderView().setSingleLine(false);
                        List<zg5> list = ah5Var.b;
                        long j = ah5Var.c;
                        kddVar.setCardHolder(hfd.h0(((zg5) list.get(0)).a));
                        kddVar.getBalanceView().setText(bh5.j(j));
                        kddVar.getUsdBalanceView().setText(F.s(j, false));
                        linearLayout2.addView(kddVar, eff.o(-1, -2));
                        final byte b4 = 0;
                        kddVar.setCardOnClickListener(new View.OnClickListener() { // from class: ig5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                jy7 jy7Var2 = jy7Var;
                                switch (b5) {
                                    case 0:
                                        eu1 eu1Var = jy7Var2.k1;
                                        if (1 < jy7Var2.l1.size() && 1 != eu1Var.getCurrentPosition()) {
                                            for (View view2 : eu1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    cn.x1(view2);
                                                }
                                            }
                                            eu1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        eu1 eu1Var2 = jy7Var2.k1;
                                        if (jy7Var2.l1.size() > 0 && eu1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : eu1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    cn.x1(view3);
                                                }
                                            }
                                            eu1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        iy7 iy7Var = new iy7(context);
                        iy7Var.getContent().addView(linearLayout2, eff.c(-2.0f, -1));
                        jy7Var.z0(iy7Var);
                        LinearLayout j2 = hd9.j(context, 1);
                        LinearLayout j3 = hd9.j(context, 0);
                        j2.addView(j3, eff.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i9 = d7c.c6;
                        k3a d0 = d7c.d0(d7c.u0(i9, z6cVar), 1, -1);
                        b8c M = f8c.M(i9);
                        imageView.setBackground(d0);
                        f8c.j(imageView, d0, null, M, z6cVar);
                        int i10 = d7c.A6;
                        f8c.s(imageView, i10, z6cVar, PorterDuff.Mode.SRC_IN);
                        slf.a(imageView);
                        j3.addView(imageView, eff.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        yg0 yg0Var2 = new yg0(context);
                        yg0Var2.setRoundRadius(cn.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = j2;
                            yg0Var2.q(tz5.p(bkd.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = j2;
                        }
                        j3.addView(yg0Var2, eff.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        j3.addView(linearLayout3, eff.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(cn.o());
                        f8c.X(textView, i10, z6cVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, eff.o(-1, -2));
                        textView.setText(uo6.M0(2131742610, null));
                        if (TextUtils.isEmpty(L0)) {
                            i = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            f8c.X(textView2, d7c.t6, z6cVar);
                            i = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, eff.o(-1, -2));
                            textView2.setText(L0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: ig5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i;
                                jy7 jy7Var2 = jy7Var;
                                switch (b5) {
                                    case 0:
                                        eu1 eu1Var = jy7Var2.k1;
                                        if (1 < jy7Var2.l1.size() && 1 != eu1Var.getCurrentPosition()) {
                                            for (View view2 : eu1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    cn.x1(view2);
                                                }
                                            }
                                            eu1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        eu1 eu1Var2 = jy7Var2.k1;
                                        if (jy7Var2.l1.size() > 0 && eu1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : eu1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    cn.x1(view3);
                                                }
                                            }
                                            eu1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i);
                        LinearLayout F2 = bh5.F(context, uo6.M0(2131742474, null), z6cVar);
                        String C = bh5.C(((zg5) list.get(0)).a);
                        SpannableStringBuilder y = c.y(j, i);
                        if (list.size() > i) {
                            Integer valueOf = Integer.valueOf(list.size() - i);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i] = valueOf;
                            V = uo6.V(null, null, 2131742335, objArr);
                        } else {
                            Object[] objArr2 = new Object[i];
                            objArr2[0] = C;
                            V = uo6.V(null, null, 2131742336, objArr2);
                        }
                        F2.addView(bh5.b(context, y, V, null, null, z6cVar), eff.o(-1, -2));
                        linearLayout4.addView(F2, eff.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F3 = bh5.F(context, uo6.M0(2131742651, null), z6cVar);
                        for (zg5 zg5Var : list) {
                            if (zg5Var.b == null || zg5Var.d != null) {
                                str = null;
                                i2 = 2131742341;
                            } else {
                                i2 = 2131742596;
                                str = null;
                            }
                            F3.addView(bh5.b(context, uo6.M0(i2, str), uo6.V(str, str, 2131742336, bh5.C(zg5Var.a)), bh5.a(-zg5Var.e), zg5Var.d, z6cVar), eff.o(-1, -2));
                        }
                        linearLayout4.addView(F3, eff.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        ep3 ep3Var = new ep3(context, (byte) 2);
                        ep3Var.setFillViewport(false);
                        ep3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(ep3Var, eff.o(-1, -2));
                        iy7 iy7Var2 = new iy7(context);
                        iy7Var2.getContent().addView(linearLayout5, eff.c(-2.0f, -1));
                        jy7Var.z0(iy7Var2);
                        LinearLayout j4 = hd9.j(context, 1);
                        TextView v2 = bh5.v(context, null, 14, z6cVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new do6(cn.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(uo6.V(null, null, 2131742562, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        f8c.X(v2, d7c.t6, z6cVar);
                        j4.addView(v2, eff.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(16.0f));
                        d81 d81Var = new d81(z6cVar, context, true);
                        d81Var.setRoundRadius(24);
                        d81Var.e();
                        d81Var.setText(uo6.M0(2131742586, null));
                        linearLayout6.addView(d81Var, eff.m(1.0f, 0, 44, 0, 6, 0));
                        d81 g = bxb.g(24, z6cVar, context, true);
                        g.setText(uo6.M0(z ? 2131742434 : 2131742611, null));
                        g.setEnabled(false);
                        linearLayout6.addView(g, eff.m(1.0f, 0, 44, 6, 0, 0));
                        j4.addView(linearLayout6);
                        jy7Var.B0(j4);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final xg5 xg5Var3 = xg5Var;
                        final bh5 bh5Var3 = bh5Var;
                        final jg5 jg5Var = new jg5(xg5Var3, zArr2, g, d81Var, bh5Var3, jy7Var, zArr, z6cVar);
                        g.setOnClickListener(new View.OnClickListener() { // from class: kg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                jg5 jg5Var2 = jg5Var;
                                switch (b7) {
                                    case 0:
                                        jg5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        jg5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        d81Var.setOnClickListener(new View.OnClickListener() { // from class: kg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                jg5 jg5Var2 = jg5Var;
                                switch (b7) {
                                    case 0:
                                        jg5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        jg5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final vg5 vg5Var = new vg5(zArr, xg5Var3, jy7Var, b5);
                        long j5 = i8;
                        long j6 = ah5Var.a;
                        if (j6 == 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j5, j6) - ConnectionsManager.getInstance(i6).getCurrentTime()) * 1000;
                        xg5Var3.r = new w85(jy7Var, (byte) 8);
                        final byte b7 = 0;
                        jy7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lg5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                bj6 bj6Var2 = bj6Var;
                                xg5 xg5Var4 = xg5Var3;
                                bh5 bh5Var4 = bh5Var3;
                                Runnable runnable = vg5Var;
                                boolean[] zArr3 = zArr;
                                vg5 vg5Var2 = (vg5) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        cn.r(vg5Var2);
                                        bh5Var4.u(xg5Var4);
                                        if (bj6Var2 != null) {
                                            bj6Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        cn.r(vg5Var2);
                                        bh5Var4.u(xg5Var4);
                                        if (bj6Var2 != null) {
                                            bj6Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        jy7Var.show();
                        cn.h3(vg5Var, max);
                        db2 db2Var = new db2(zArr, xg5Var3, zArr2, g, z, F, v2, jy7Var, z6cVar);
                        WalletEngine2 walletEngine2 = bh5Var3.b.b;
                        if (!xg5Var3.n && !bh5Var3.i(xg5Var3) && bh5Var3.A(xg5Var3) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(ah5Var, new se(bh5Var3, xg5Var3, db2Var, (byte) 23));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(ah5Var, new o((Object) bh5Var3, (Object) xg5Var3, (Object) db2Var, (byte) 21));
                                break;
                            }
                        } else {
                            db2Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final bh5 bh5Var4 = c.F(i6).g;
                        try {
                            JSONObject jSONObject = new JSONObject(xg5Var2.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            jy7 jy7Var2 = new jy7(context, z6cVar, new View[0]);
                            jy7Var2.A0(d7c.u0(d7c.U6, z6cVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView l = pl4.l(context, R.drawable.ic_ab_close);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            f8c.s(l, d7c.A6, z6cVar, PorterDuff.Mode.SRC_IN);
                            int i11 = d7c.c6;
                            k3a d02 = d7c.d0(d7c.u0(i11, z6cVar), 1, -1);
                            b8c M2 = f8c.M(i11);
                            l.setBackground(d02);
                            f8c.j(l, d02, null, M2, z6cVar);
                            l.setContentDescription(uo6.M0(2131751964, null));
                            l.setOnClickListener(new wk3(xg5Var2, jy7Var2, (byte) 25));
                            linearLayout8.addView(l, eff.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            yg0 yg0Var3 = new yg0(context);
                            yg0Var3.setRoundRadius(cn.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                yg0Var3.q(tz5.p(bkd.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(yg0Var3, eff.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = bh5.v(context, uo6.M0(2131742433, null), 18, z6cVar);
                            v3.setTypeface(cn.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, eff.o(-1, -2));
                            TextView v4 = bh5.v(context, cn.L0(tonconnectsession2.manifest.url, false), 14, z6cVar);
                            int i12 = d7c.t6;
                            f8c.X(v4, i12, z6cVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, eff.o(-1, -2));
                            linearLayout8.addView(linearLayout9, eff.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, eff.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(cn.M(20.0f), cn.M(16.0f), cn.M(20.0f), cn.M(16.0f));
                            int M3 = cn.M(16.0f);
                            int i13 = d7c.X5;
                            ShapeDrawable Z = d7c.Z(M3, d7c.u0(i13, z6cVar));
                            b8c M4 = f8c.M(i13);
                            linearLayout10.setBackground(Z);
                            f8c.j(linearLayout10, Z, M4, null, z6cVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i3 = 14;
                            } else {
                                M0 = uo6.M0(2131742627, null);
                                i3 = 16;
                            }
                            TextView v5 = bh5.v(context, M0, i3, z6cVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = bh5.v(context, uo6.M0(2131742432, null), 14, z6cVar);
                                v6.setGravity(3);
                                v6.setTypeface(cn.o());
                                f8c.X(v6, d7c.F6, z6cVar);
                                linearLayout10.addView(v6, eff.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i4 = -1;
                                i5 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = bh5.v(context, "!", 12, z6cVar);
                                v7.setTypeface(cn.o());
                                v7.setTextColor(-1);
                                int M5 = cn.M(8.0f);
                                int i14 = d7c.k7;
                                ShapeDrawable Z2 = d7c.Z(M5, d7c.u0(i14, z6cVar));
                                b8c M6 = f8c.M(i14);
                                v7.setBackground(Z2);
                                f8c.j(v7, Z2, M6, null, z6cVar);
                                linearLayout11.addView(v7, eff.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = bh5.v(context, uo6.M0(2131742628, null), 14, z6cVar);
                                v8.setGravity(3);
                                v8.setTypeface(cn.o());
                                i4 = -1;
                                i5 = -2;
                                linearLayout11.addView(v8, eff.o(-1, -2));
                                linearLayout10.addView(linearLayout11, eff.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, eff.o(i4, i5));
                            if (equals2) {
                                v5.setOnClickListener(new o75(jSONObject, jy7Var2, z6cVar, (byte) 3));
                            }
                            ep3 ep3Var2 = new ep3(context, (byte) 1);
                            ep3Var2.addView(linearLayout10);
                            linearLayout7.addView(ep3Var2, eff.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            iy7 iy7Var3 = new iy7(context);
                            iy7Var3.getContent().addView(linearLayout7, eff.c(-2.0f, -1));
                            jy7Var2.z0(iy7Var3);
                            LinearLayout j7 = hd9.j(context, 1);
                            if (equals2) {
                                TextView v9 = bh5.v(context, uo6.M0(2131742451, null), 14, z6cVar);
                                v9.setGravity(3);
                                f8c.X(v9, i12, z6cVar);
                                j7.addView(v9, eff.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
                            d81 d81Var2 = new d81(z6cVar, context, true);
                            d81Var2.setRoundRadius(24);
                            d81Var2.e();
                            d81Var2.setText(uo6.M0(2131752532, null));
                            d81 g2 = bxb.g(24, z6cVar, context, true);
                            g2.setText(uo6.M0(2131742434, null));
                            g2.setEnabled(false);
                            linearLayout12.addView(d81Var2, eff.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(g2, eff.m(1.0f, 0, 44, 6, 0, 0));
                            j7.addView(linearLayout12);
                            jy7Var2.B0(j7);
                            byte b8 = 1;
                            jy7Var2.A0 = new sv(xg5Var2, b8);
                            on4 on4Var = new on4((Object) ep3Var2, (Object) xg5Var2, (Object) g2, (byte) 16);
                            ep3Var2.getViewTreeObserver().addOnScrollChangedListener(new pe(on4Var, b8));
                            final byte b9 = 0;
                            ep3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new mg5(on4Var, b9));
                            final ng5 ng5Var = new ng5(g2, d81Var2, bh5Var4, xg5Var2, jy7Var2, z6cVar, on4Var);
                            g2.setOnClickListener(new View.OnClickListener() { // from class: og5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    ng5 ng5Var2 = ng5Var;
                                    switch (b10) {
                                        case 0:
                                            ng5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            ng5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            d81Var2.setOnClickListener(new View.OnClickListener() { // from class: og5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    ng5 ng5Var2 = ng5Var;
                                    switch (b102) {
                                        case 0:
                                            ng5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            ng5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final vg5 vg5Var2 = new vg5(zArr3, xg5Var2, jy7Var2, b9);
                            xg5Var2.r = new w85(jy7Var2, (byte) 8);
                            final byte b11 = 1;
                            jy7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: lg5
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    bj6 bj6Var2 = bj6Var;
                                    xg5 xg5Var4 = xg5Var2;
                                    bh5 bh5Var42 = bh5Var4;
                                    Runnable runnable = vg5Var2;
                                    boolean[] zArr32 = zArr3;
                                    vg5 vg5Var22 = (vg5) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            cn.r(vg5Var22);
                                            bh5Var42.u(xg5Var4);
                                            if (bj6Var2 != null) {
                                                bj6Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            cn.r(vg5Var22);
                                            bh5Var42.u(xg5Var4);
                                            if (bj6Var2 != null) {
                                                bj6Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            jy7Var2.show();
                            cn.h3(vg5Var2, Math.max(0L, i8 - bh5Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            bh5Var4.u(xg5Var2);
                            b61.c0(bh5.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    b61.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                j31 j31Var = (j31) obj5;
                cq7 cq7Var = (cq7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.I1;
                if (j31Var != null) {
                    j31Var.b();
                }
                if (user2 != null) {
                    cq7Var.o4(user2, false, false);
                    cq7Var.k3(user2, 0, true, null);
                }
                launchActivity.n0(i6, user.id, tL_error);
                break;
            case 2:
                ij6 ij6Var = (ij6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = ij6Var.a;
                ij6Var.h = -1;
                if (!ij6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        ij6Var.c();
                        if (ij6Var.a()) {
                            ij6.d().g0(tL_error2, false);
                            break;
                        }
                    } else {
                        if (tonconnectpending != null && (tonconnectsession = tonconnectpending.session) != null && !tonconnectsession.closed && !tonconnectsession.closing && !tonconnectsession.pending && str5.equals(tonconnectsession.dapp_client_id)) {
                            ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
                            int size = arrayList.size();
                            while (true) {
                                if (i7 < size) {
                                    TL_wallet.tonConnectRequest tonconnectrequest = arrayList.get(i7);
                                    i7++;
                                    TL_wallet.tonConnectRequest tonconnectrequest2 = tonconnectrequest;
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(ij6Var.b).getCurrentTime()) {
                                        if (ij6Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                            ij6Var.c();
                                            bh5.q(ij6Var.a, ij6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, T.getResourceProvider(), new bj6(ij6Var, str7, (byte) 1));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i15 = this.b;
                        if (i15 < 10) {
                            pk7 pk7Var = new pk7((Object) ij6Var, (Object) str5, (Object) str6, (Object) str7, i15, (byte) 20);
                            ij6Var.j = pk7Var;
                            cn.h3(pk7Var, 500L);
                            break;
                        } else {
                            ij6Var.c();
                            if (ij6Var.a()) {
                                b61.c0(uo6.M0(2131742353, null));
                                break;
                            }
                        }
                    }
                } else {
                    ij6Var.c();
                    break;
                }
                break;
            case 3:
                vwc vwcVar = (vwc) obj4;
                h73 h73Var = (h73) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ef) obj5).dismiss();
                if (tL_error3 != null) {
                    vwcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            h73Var.c(context2, new r63(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new jf8(new lq1(vwcVar, context2, i6, b2)));
                            break;
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                            cn.g3(new yd5(vwcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        rk4.g(e3, true);
                        vwcVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                d81 d81Var3 = (d81) obj6;
                h01 h01Var = (h01) obj5;
                View view = (View) obj4;
                pq2 pq2Var = (pq2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                d81Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = h01Var.H;
                    if (tL_error4 != null) {
                        k09.v(frameLayout, h01Var.K0, tL_error4, false);
                        break;
                    } else {
                        new b61(frameLayout, h01Var.K0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new b61(h01Var.H, h01Var.K0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i6).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i6).isTestBackend();
                        StringBuilder p = yw2.p("wear-auth: sending /token account=", i6, " dcId=", currentDatacenterId, " isTest=");
                        p.append(isTestBackend);
                        rk4.b(p.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = cjd.a(pq2Var, queryParameter, currentDatacenterId, isTestBackend);
                            fj4 fj4Var = new fj4(applicationContext, xb5.c);
                            String str8 = (String) pq2Var.e;
                            itd itdVar = fj4Var.i;
                            xre xreVar = new xre(itdVar, str8, "/tg-wear-auth/token", a);
                            itdVar.b.d(0, xreVar);
                            q3e.a(xreVar, jxe.e).addOnSuccessListener(new jfd(pq2Var, d81Var3, b2)).addOnFailureListener(new ajd(d81Var3, b3));
                            h01Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            rk4.g(e4, true);
                            new b61(h01Var.H, h01Var.K0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ hg5(d81 d81Var, h01 h01Var, int i, View view, pq2 pq2Var) {
        this.c = d81Var;
        this.d = h01Var;
        this.b = i;
        this.e = view;
        this.f = pq2Var;
    }

    public /* synthetic */ hg5(ij6 ij6Var, String str, String str2, String str3, int i) {
        this.c = ij6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ hg5(Context context, int i, c cVar, z6c z6cVar, bj6 bj6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = z6cVar;
        this.f = bj6Var;
    }

    public /* synthetic */ hg5(LaunchActivity launchActivity, j31 j31Var, cq7 cq7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = j31Var;
        this.e = cq7Var;
        this.b = i;
        this.f = user;
    }
}
