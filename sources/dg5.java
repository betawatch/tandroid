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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dg5 implements jhe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ dg5(df dfVar, jhe jheVar, om0 om0Var, Context context, int i) {
        this.d = dfVar;
        this.e = jheVar;
        this.f = om0Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v47 */
    @Override // jhe
    public final void a(Object obj, Object obj2) {
        wg5 wg5Var;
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
                krd krdVar = (krd) obj4;
                final xi6 xi6Var = (xi6) obj3;
                final tg5 tg5Var = (tg5) obj;
                String str2 = (String) obj2;
                if (tg5Var != null) {
                    int i9 = tg5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = tg5Var.a;
                    String str3 = tg5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.M1 || pxa.v || pxa.A || mfe.w0 != i7) {
                            cVar.g.u(tg5Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c F = c.F(i7);
                        wg5 wg5Var2 = F.g;
                        vg5 vg5Var = tg5Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final uy7 uy7Var = new uy7(context, krdVar, new View[0]);
                        uy7Var.A0(ord.u0(ord.U6, krdVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        vg0 vg0Var = new vg0(context);
                        vg0Var.setRoundRadius(an.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            wg5Var = wg5Var2;
                            i = i7;
                            z = equals;
                            vg0Var.q(oz5.p(r4f.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            wg5Var = wg5Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(vg0Var, tzg.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = wg5.v(context, qo6.V(null, null, z ? 2131742640 : 2131742639, tonconnectsession2.manifest.name), 20, krdVar);
                        v.setTypeface(an.o());
                        linearLayout2.addView(v, tzg.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String L0 = an.L0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(L0)) {
                            linearLayout2.addView(wg5.g(context, L0, krdVar), tzg.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        cye cyeVar = new cye(context, R.drawable.wallet_card_info, 24);
                        cyeVar.getCardHolderView().setMaxLines(2);
                        cyeVar.getCardHolderView().setSingleLine(false);
                        List<ug5> list = vg5Var.b;
                        long j = vg5Var.c;
                        cyeVar.setCardHolder(yze.i0(((ug5) list.get(0)).a));
                        cyeVar.getBalanceView().setText(wg5.j(j));
                        cyeVar.getUsdBalanceView().setText(F.s(j, false));
                        linearLayout2.addView(cyeVar, tzg.o(-1, -2));
                        final byte b4 = 0;
                        cyeVar.setCardOnClickListener(new View.OnClickListener() { // from class: eg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                uy7 uy7Var2 = uy7Var;
                                switch (b5) {
                                    case 0:
                                        zt1 zt1Var = uy7Var2.k1;
                                        if (1 < uy7Var2.l1.size() && 1 != zt1Var.getCurrentPosition()) {
                                            for (View view2 : zt1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    an.x1(view2);
                                                }
                                            }
                                            zt1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        zt1 zt1Var2 = uy7Var2.k1;
                                        if (uy7Var2.l1.size() > 0 && zt1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : zt1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    an.x1(view3);
                                                }
                                            }
                                            zt1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ty7 ty7Var = new ty7(context);
                        ty7Var.getContent().addView(linearLayout2, tzg.c(-2.0f, -1));
                        uy7Var.z0(ty7Var);
                        LinearLayout j2 = de9.j(context, 1);
                        LinearLayout j3 = de9.j(context, 0);
                        j2.addView(j3, tzg.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i10 = ord.c6;
                        e4a d0 = ord.d0(ord.u0(i10, krdVar), 1, -1);
                        msd M = qsd.M(i10);
                        imageView.setBackground(d0);
                        qsd.j(imageView, d0, null, M, krdVar);
                        int i11 = ord.A6;
                        qsd.s(imageView, i11, krdVar, PorterDuff.Mode.SRC_IN);
                        m6h.a(imageView);
                        j3.addView(imageView, tzg.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        vg0 vg0Var2 = new vg0(context);
                        vg0Var2.setRoundRadius(an.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = j2;
                            vg0Var2.q(oz5.p(r4f.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = j2;
                        }
                        j3.addView(vg0Var2, tzg.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        j3.addView(linearLayout3, tzg.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(an.o());
                        qsd.X(textView, i11, krdVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, tzg.o(-1, -2));
                        textView.setText(qo6.M0(2131742610, null));
                        if (TextUtils.isEmpty(L0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            qsd.X(textView2, ord.t6, krdVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, tzg.o(-1, -2));
                            textView2.setText(L0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: eg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                uy7 uy7Var2 = uy7Var;
                                switch (b5) {
                                    case 0:
                                        zt1 zt1Var = uy7Var2.k1;
                                        if (1 < uy7Var2.l1.size() && 1 != zt1Var.getCurrentPosition()) {
                                            for (View view2 : zt1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    an.x1(view2);
                                                }
                                            }
                                            zt1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        zt1 zt1Var2 = uy7Var2.k1;
                                        if (uy7Var2.l1.size() > 0 && zt1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : zt1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    an.x1(view3);
                                                }
                                            }
                                            zt1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F2 = wg5.F(context, qo6.M0(2131742474, null), krdVar);
                        String C = wg5.C(((ug5) list.get(0)).a);
                        SpannableStringBuilder y = c.y(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = qo6.V(null, null, 2131742335, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = qo6.V(null, null, 2131742336, objArr2);
                        }
                        F2.addView(wg5.b(context, y, V, null, null, krdVar), tzg.o(-1, -2));
                        linearLayout4.addView(F2, tzg.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F3 = wg5.F(context, qo6.M0(2131742651, null), krdVar);
                        for (ug5 ug5Var : list) {
                            if (ug5Var.b == null || ug5Var.d != null) {
                                str = null;
                                i3 = 2131742341;
                            } else {
                                i3 = 2131742596;
                                str = null;
                            }
                            F3.addView(wg5.b(context, qo6.M0(i3, str), qo6.V(str, str, 2131742336, wg5.C(ug5Var.a)), wg5.a(-ug5Var.e), ug5Var.d, krdVar), tzg.o(-1, -2));
                        }
                        linearLayout4.addView(F3, tzg.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        zo3 zo3Var = new zo3(context, (byte) 2);
                        zo3Var.setFillViewport(false);
                        zo3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(zo3Var, tzg.o(-1, -2));
                        ty7 ty7Var2 = new ty7(context);
                        ty7Var2.getContent().addView(linearLayout5, tzg.c(-2.0f, -1));
                        uy7Var.z0(ty7Var2);
                        LinearLayout j4 = de9.j(context, 1);
                        TextView v2 = wg5.v(context, null, 14, krdVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new zn6(an.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(qo6.V(null, null, 2131742562, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        qsd.X(v2, ord.t6, krdVar);
                        j4.addView(v2, tzg.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(16.0f));
                        z71 z71Var = new z71(krdVar, context, true);
                        z71Var.setRoundRadius(24);
                        z71Var.e();
                        z71Var.setText(qo6.M0(2131742586, null));
                        linearLayout6.addView(z71Var, tzg.m(1.0f, 0, 44, 0, 6, 0));
                        z71 g = ayb.g(24, krdVar, context, true);
                        g.setText(qo6.M0(z ? 2131742434 : 2131742611, null));
                        g.setEnabled(false);
                        linearLayout6.addView(g, tzg.m(1.0f, 0, 44, 6, 0, 0));
                        j4.addView(linearLayout6);
                        uy7Var.B0(j4);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final wg5 wg5Var3 = wg5Var;
                        final fg5 fg5Var = new fg5(tg5Var, zArr2, g, z71Var, wg5Var3, uy7Var, zArr, krdVar);
                        g.setOnClickListener(new View.OnClickListener() { // from class: gg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                fg5 fg5Var2 = fg5Var;
                                switch (b7) {
                                    case 0:
                                        fg5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        fg5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        z71Var.setOnClickListener(new View.OnClickListener() { // from class: gg5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                fg5 fg5Var2 = fg5Var;
                                switch (b7) {
                                    case 0:
                                        fg5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        fg5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final rg5 rg5Var = new rg5(zArr, tg5Var, uy7Var, b5);
                        long j5 = i9;
                        long j6 = vg5Var.a;
                        if (j6 == 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j5, j6) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        tg5Var.r = new lb5(uy7Var, (byte) 6);
                        final byte b7 = 0;
                        uy7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: hg5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                xi6 xi6Var2 = xi6Var;
                                tg5 tg5Var2 = tg5Var;
                                wg5 wg5Var4 = wg5Var3;
                                Runnable runnable = rg5Var;
                                boolean[] zArr3 = zArr;
                                rg5 rg5Var2 = (rg5) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        an.r(rg5Var2);
                                        wg5Var4.u(tg5Var2);
                                        if (xi6Var2 != null) {
                                            xi6Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        an.r(rg5Var2);
                                        wg5Var4.u(tg5Var2);
                                        if (xi6Var2 != null) {
                                            xi6Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        uy7Var.show();
                        an.i3(rg5Var, max);
                        ya2 ya2Var = new ya2(zArr, tg5Var, zArr2, g, z, F, v2, uy7Var, krdVar);
                        WalletEngine2 walletEngine2 = wg5Var3.b.b;
                        if (!tg5Var.n && !wg5Var3.i(tg5Var) && wg5Var3.A(tg5Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(vg5Var, new vo7(wg5Var3, tg5Var, ya2Var, (byte) 24));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(vg5Var, new o((Object) wg5Var3, (Object) tg5Var, (Object) ya2Var, (byte) 21));
                                break;
                            }
                        } else {
                            ya2Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final wg5 wg5Var4 = c.F(i7).g;
                        try {
                            JSONObject c = d6h.c(tg5Var.k);
                            boolean equals2 = "text".equals(c.optString(TeXSymbolParser.TYPE_ATTR));
                            uy7 uy7Var2 = new uy7(context, krdVar, new View[0]);
                            uy7Var2.A0(ord.u0(ord.U6, krdVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView l = kl4.l(context, R.drawable.ic_ab_close);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            qsd.s(l, ord.A6, krdVar, PorterDuff.Mode.SRC_IN);
                            int i12 = ord.c6;
                            e4a d02 = ord.d0(ord.u0(i12, krdVar), 1, -1);
                            msd M2 = qsd.M(i12);
                            l.setBackground(d02);
                            qsd.j(l, d02, null, M2, krdVar);
                            l.setContentDescription(qo6.M0(2131751964, null));
                            l.setOnClickListener(new qk3(tg5Var, uy7Var2, (byte) 25));
                            linearLayout8.addView(l, tzg.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            vg0 vg0Var3 = new vg0(context);
                            vg0Var3.setRoundRadius(an.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                vg0Var3.q(oz5.p(r4f.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(vg0Var3, tzg.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = wg5.v(context, qo6.M0(2131742433, null), 18, krdVar);
                            v3.setTypeface(an.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, tzg.o(-1, -2));
                            TextView v4 = wg5.v(context, an.L0(tonconnectsession2.manifest.url, false), 14, krdVar);
                            int i13 = ord.t6;
                            qsd.X(v4, i13, krdVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, tzg.o(-1, -2));
                            linearLayout8.addView(linearLayout9, tzg.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, tzg.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(an.M(20.0f), an.M(16.0f), an.M(20.0f), an.M(16.0f));
                            int M3 = an.M(16.0f);
                            int i14 = ord.X5;
                            ShapeDrawable Z = ord.Z(M3, ord.u0(i14, krdVar));
                            msd M4 = qsd.M(i14);
                            linearLayout10.setBackground(Z);
                            qsd.j(linearLayout10, Z, M4, null, krdVar);
                            if (equals2) {
                                M0 = c.optString("text");
                                i4 = 14;
                            } else {
                                M0 = qo6.M0(2131742627, null);
                                i4 = 16;
                            }
                            TextView v5 = wg5.v(context, M0, i4, krdVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = wg5.v(context, qo6.M0(2131742432, null), 14, krdVar);
                                v6.setGravity(3);
                                v6.setTypeface(an.o());
                                qsd.X(v6, ord.F6, krdVar);
                                linearLayout10.addView(v6, tzg.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = wg5.v(context, "!", 12, krdVar);
                                v7.setTypeface(an.o());
                                v7.setTextColor(-1);
                                int M5 = an.M(8.0f);
                                int i15 = ord.k7;
                                ShapeDrawable Z2 = ord.Z(M5, ord.u0(i15, krdVar));
                                msd M6 = qsd.M(i15);
                                v7.setBackground(Z2);
                                qsd.j(v7, Z2, M6, null, krdVar);
                                linearLayout11.addView(v7, tzg.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = wg5.v(context, qo6.M0(2131742628, null), 14, krdVar);
                                v8.setGravity(3);
                                v8.setTypeface(an.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, tzg.o(-1, -2));
                                linearLayout10.addView(linearLayout11, tzg.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, tzg.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new l75(c, uy7Var2, krdVar, (byte) 3));
                            }
                            zo3 zo3Var2 = new zo3(context, (byte) 1);
                            zo3Var2.addView(linearLayout10);
                            linearLayout7.addView(zo3Var2, tzg.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            ty7 ty7Var3 = new ty7(context);
                            ty7Var3.getContent().addView(linearLayout7, tzg.c(-2.0f, -1));
                            uy7Var2.z0(ty7Var3);
                            LinearLayout j7 = de9.j(context, 1);
                            if (equals2) {
                                TextView v9 = wg5.v(context, qo6.M0(2131742451, null), 14, krdVar);
                                v9.setGravity(3);
                                qsd.X(v9, i13, krdVar);
                                j7.addView(v9, tzg.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                            z71 z71Var2 = new z71(krdVar, context, true);
                            z71Var2.setRoundRadius(24);
                            z71Var2.e();
                            z71Var2.setText(qo6.M0(2131752532, null));
                            z71 g2 = ayb.g(24, krdVar, context, true);
                            g2.setText(qo6.M0(2131742434, null));
                            g2.setEnabled(false);
                            linearLayout12.addView(z71Var2, tzg.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(g2, tzg.m(1.0f, 0, 44, 6, 0, 0));
                            j7.addView(linearLayout12);
                            uy7Var2.B0(j7);
                            byte b8 = 1;
                            uy7Var2.A0 = new qv(tg5Var, b8);
                            jn4 jn4Var = new jn4((Object) zo3Var2, (Object) tg5Var, (Object) g2, (byte) 16);
                            zo3Var2.getViewTreeObserver().addOnScrollChangedListener(new pe(jn4Var, b8));
                            final byte b9 = 0;
                            zo3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new ig5(jn4Var, b9));
                            final jg5 jg5Var = new jg5(g2, z71Var2, wg5Var4, tg5Var, uy7Var2, krdVar, jn4Var);
                            g2.setOnClickListener(new View.OnClickListener() { // from class: kg5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    jg5 jg5Var2 = jg5Var;
                                    switch (b10) {
                                        case 0:
                                            jg5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            jg5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            z71Var2.setOnClickListener(new View.OnClickListener() { // from class: kg5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    jg5 jg5Var2 = jg5Var;
                                    switch (b102) {
                                        case 0:
                                            jg5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            jg5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final rg5 rg5Var2 = new rg5(zArr3, tg5Var, uy7Var2, b9);
                            tg5Var.r = new lb5(uy7Var2, (byte) 6);
                            final byte b11 = 1;
                            uy7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: hg5
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    xi6 xi6Var2 = xi6Var;
                                    tg5 tg5Var2 = tg5Var;
                                    wg5 wg5Var42 = wg5Var4;
                                    Runnable runnable = rg5Var2;
                                    boolean[] zArr32 = zArr3;
                                    rg5 rg5Var22 = (rg5) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            an.r(rg5Var22);
                                            wg5Var42.u(tg5Var2);
                                            if (xi6Var2 != null) {
                                                xi6Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            an.r(rg5Var22);
                                            wg5Var42.u(tg5Var2);
                                            if (xi6Var2 != null) {
                                                xi6Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            uy7Var2.show();
                            an.i3(rg5Var2, Math.max(0L, i9 - wg5Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            wg5Var4.u(tg5Var);
                            x51.c0(wg5.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    x51.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                f31 f31Var = (f31) obj5;
                kq7 kq7Var = (kq7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.I1;
                if (f31Var != null) {
                    f31Var.b();
                }
                if (user2 != null) {
                    kq7Var.p4(user2, false, false);
                    kq7Var.k3(user2, 0, true, null);
                }
                launchActivity.n0(i7, user.id, tL_error);
                break;
            case 2:
                ej6 ej6Var = (ej6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                arc arcVar = (arc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = ej6Var.a;
                ej6Var.h = -1;
                if (!ej6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        ej6Var.c();
                        if (ej6Var.a()) {
                            ej6.d().g0(tL_error2, false);
                            break;
                        }
                    } else {
                        if (arcVar != null && (tonconnectsession = arcVar.session) != null && !tonconnectsession.closed && !tonconnectsession.closing && !tonconnectsession.pending && str5.equals(tonconnectsession.dapp_client_id)) {
                            ArrayList<TL_wallet.tonConnectRequest> arrayList = arcVar.requests;
                            int size = arrayList.size();
                            while (true) {
                                if (i8 < size) {
                                    TL_wallet.tonConnectRequest tonconnectrequest = arrayList.get(i8);
                                    i8++;
                                    TL_wallet.tonConnectRequest tonconnectrequest2 = tonconnectrequest;
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == arcVar.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(ej6Var.b).getCurrentTime()) {
                                        if (ej6Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                            ej6Var.c();
                                            wg5.q(ej6Var.a, ej6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, T.getResourceProvider(), new xi6(ej6Var, str7, (byte) 3));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i16 = this.b;
                        if (i16 < 10) {
                            tk7 tk7Var = new tk7((Object) ej6Var, (Object) str5, (Object) str6, (Object) str7, i16, (byte) 20);
                            ej6Var.j = tk7Var;
                            an.i3(tk7Var, 500L);
                            break;
                        } else {
                            ej6Var.c();
                            if (ej6Var.a()) {
                                x51.c0(qo6.M0(2131742353, null));
                                break;
                            }
                        }
                    }
                } else {
                    ej6Var.c();
                    break;
                }
                break;
            case 3:
                jhe jheVar = (jhe) obj4;
                om0 om0Var = (om0) obj3;
                Context context2 = (Context) obj6;
                fhc fhcVar = (fhc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((df) obj5).dismiss();
                if (tL_error3 != null) {
                    jheVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            om0Var.c(context2, new l63(new JSONObject(fhcVar.options.data).getJSONObject("publicKey").toString()), new eg8(new hq1(jheVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                            an.h3(new vd5(jheVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        mk4.g(e3, true);
                        jheVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                z71 z71Var3 = (z71) obj6;
                d01 d01Var = (d01) obj5;
                View view = (View) obj4;
                jq2 jq2Var = (jq2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                z71Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = d01Var.H;
                    if (tL_error4 != null) {
                        g19.v(frameLayout, d01Var.K0, tL_error4, false);
                        break;
                    } else {
                        new x51(frameLayout, d01Var.K0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new x51(d01Var.H, d01Var.K0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder p = sw2.p("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        p.append(isTestBackend);
                        mk4.b(p.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = s3f.a(jq2Var, queryParameter, currentDatacenterId, isTestBackend);
                            aj4 aj4Var = new aj4(applicationContext, ub5.c);
                            String str8 = (String) jq2Var.e;
                            xdf xdfVar = aj4Var.i;
                            mcg mcgVar = new mcg(xdfVar, str8, "/tg-wear-auth/token", a);
                            xdfVar.b.d(0, mcgVar);
                            gof.a(mcgVar, yhg.e).addOnSuccessListener(new ire(jq2Var, z71Var3, (byte) 4)).addOnFailureListener(new q3f(z71Var3, b3));
                            d01Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            mk4.g(e4, true);
                            new x51(d01Var.H, d01Var.K0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ dg5(z71 z71Var, d01 d01Var, int i, View view, jq2 jq2Var) {
        this.c = z71Var;
        this.d = d01Var;
        this.b = i;
        this.e = view;
        this.f = jq2Var;
    }

    public /* synthetic */ dg5(ej6 ej6Var, String str, String str2, String str3, int i) {
        this.c = ej6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ dg5(Context context, int i, c cVar, krd krdVar, xi6 xi6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = krdVar;
        this.f = xi6Var;
    }

    public /* synthetic */ dg5(LaunchActivity launchActivity, f31 f31Var, kq7 kq7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = f31Var;
        this.e = kq7Var;
        this.b = i;
        this.f = user;
    }
}
