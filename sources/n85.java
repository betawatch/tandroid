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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class n85 implements fkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ n85(wd wdVar, fkc fkcVar, ik0 ik0Var, Context context, int i) {
        this.d = wdVar;
        this.e = fkcVar;
        this.f = ik0Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v52 */
    @Override // fkc
    public final void a(Object obj, Object obj2) {
        h95 h95Var;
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
                nvb nvbVar = (nvb) obj4;
                final ka6 ka6Var = (ka6) obj3;
                final d95 d95Var = (d95) obj;
                String str2 = (String) obj2;
                if (d95Var != null) {
                    int i9 = d95Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = d95Var.a;
                    String str3 = d95Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || fma.w || fma.B || uic.t0 != i7) {
                            cVar.g.u(d95Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i7);
                        h95 h95Var2 = D.g;
                        g95 g95Var = d95Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final mp7 mp7Var = new mp7(context, nvbVar, new View[0]);
                        mp7Var.z0(svb.w0(svb.a7, nvbVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        gf0 gf0Var = new gf0(context);
                        gf0Var.setRoundRadius(ul.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            h95Var = h95Var2;
                            i = i7;
                            z = equals;
                            gf0Var.q(sr5.p(x5d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            h95Var = h95Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(gf0Var, n0f.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = h95.v(context, fg6.V(null, null, z ? 2131742789 : 2131742788, tonconnectsession2.manifest.name), 20, nvbVar);
                        v.setTypeface(ul.o());
                        linearLayout2.addView(v, n0f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = ul.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout2.addView(h95.g(context, K0, nvbVar), n0f.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        jzc jzcVar = new jzc(context, R.drawable.wallet_card_info, 24);
                        jzcVar.getCardHolderView().setMaxLines(2);
                        jzcVar.getCardHolderView().setSingleLine(false);
                        List<f95> list = g95Var.b;
                        long j = g95Var.c;
                        jzcVar.setCardHolder(d1d.a0(((f95) list.get(0)).a));
                        jzcVar.getBalanceView().setText(h95.j(j));
                        jzcVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout2.addView(jzcVar, n0f.o(-1, -2));
                        final byte b4 = 0;
                        jzcVar.setCardOnClickListener(new View.OnClickListener() { // from class: o85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                mp7 mp7Var2 = mp7Var;
                                switch (b5) {
                                    case 0:
                                        os1 os1Var = mp7Var2.h1;
                                        if (1 < mp7Var2.i1.size() && 1 != os1Var.getCurrentPosition()) {
                                            for (View view2 : os1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    ul.v1(view2);
                                                }
                                            }
                                            os1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        os1 os1Var2 = mp7Var2.h1;
                                        if (mp7Var2.i1.size() > 0 && os1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : os1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    ul.v1(view3);
                                                }
                                            }
                                            os1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        lp7 lp7Var = new lp7(context);
                        lp7Var.getContent().addView(linearLayout2, n0f.c(-2.0f, -1));
                        mp7Var.y0(lp7Var);
                        LinearLayout j2 = to9.j(context, 1);
                        LinearLayout j3 = to9.j(context, 0);
                        j2.addView(j3, n0f.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i10 = svb.i6;
                        kg0 f0 = svb.f0(svb.w0(i10, nvbVar), 1, -1);
                        mwb M = qwb.M(i10);
                        imageView.setBackground(f0);
                        qwb.j(imageView, f0, null, M, nvbVar);
                        int i11 = svb.G6;
                        qwb.s(imageView, i11, nvbVar, PorterDuff.Mode.SRC_IN);
                        b7f.a(imageView);
                        j3.addView(imageView, n0f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        gf0 gf0Var2 = new gf0(context);
                        gf0Var2.setRoundRadius(ul.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = j2;
                            gf0Var2.q(sr5.p(x5d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = j2;
                        }
                        j3.addView(gf0Var2, n0f.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        j3.addView(linearLayout3, n0f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(ul.o());
                        qwb.X(textView, i11, nvbVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, n0f.o(-1, -2));
                        textView.setText(fg6.M0(2131742760, null));
                        if (TextUtils.isEmpty(K0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            qwb.X(textView2, svb.z6, nvbVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, n0f.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: o85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                mp7 mp7Var2 = mp7Var;
                                switch (b5) {
                                    case 0:
                                        os1 os1Var = mp7Var2.h1;
                                        if (1 < mp7Var2.i1.size() && 1 != os1Var.getCurrentPosition()) {
                                            for (View view2 : os1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    ul.v1(view2);
                                                }
                                            }
                                            os1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        os1 os1Var2 = mp7Var2.h1;
                                        if (mp7Var2.i1.size() > 0 && os1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : os1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    ul.v1(view3);
                                                }
                                            }
                                            os1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F = h95.F(context, fg6.M0(2131742624, null), nvbVar);
                        String C = h95.C(((f95) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = fg6.V(null, null, 2131742489, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = fg6.V(null, null, 2131742490, objArr2);
                        }
                        F.addView(h95.b(context, w, V, null, null, nvbVar), n0f.o(-1, -2));
                        linearLayout4.addView(F, n0f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = h95.F(context, fg6.M0(2131742800, null), nvbVar);
                        for (f95 f95Var : list) {
                            if (f95Var.b == null || f95Var.d != null) {
                                str = null;
                                i3 = 2131742495;
                            } else {
                                i3 = 2131742746;
                                str = null;
                            }
                            F2.addView(h95.b(context, fg6.M0(i3, str), fg6.V(str, str, 2131742490, h95.C(f95Var.a)), h95.a(-f95Var.e), f95Var.d, nvbVar), n0f.o(-1, -2));
                        }
                        linearLayout4.addView(F2, n0f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        xk3 xk3Var = new xk3(context, (byte) 2);
                        xk3Var.setFillViewport(false);
                        xk3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(xk3Var, n0f.o(-1, -2));
                        lp7 lp7Var2 = new lp7(context);
                        lp7Var2.getContent().addView(linearLayout5, n0f.c(-2.0f, -1));
                        mp7Var.y0(lp7Var2);
                        LinearLayout j4 = to9.j(context, 1);
                        TextView v2 = h95.v(context, null, 14, nvbVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new of6(ul.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(fg6.V(null, null, 2131742712, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        qwb.X(v2, svb.z6, nvbVar);
                        j4.addView(v2, n0f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(16.0f));
                        g61 g61Var = new g61(nvbVar, context, true);
                        g61Var.setRoundRadius(24);
                        g61Var.e();
                        g61Var.setText(fg6.M0(2131742736, null));
                        linearLayout6.addView(g61Var, n0f.m(1.0f, 0, 44, 0, 6, 0));
                        g61 i12 = pvb.i(24, nvbVar, context, true);
                        i12.setText(fg6.M0(z ? 2131742585 : 2131742761, null));
                        i12.setEnabled(false);
                        linearLayout6.addView(i12, n0f.m(1.0f, 0, 44, 6, 0, 0));
                        j4.addView(linearLayout6);
                        mp7Var.A0(j4);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final h95 h95Var3 = h95Var;
                        final p85 p85Var = new p85(d95Var, zArr2, i12, g61Var, h95Var3, mp7Var, zArr, nvbVar);
                        i12.setOnClickListener(new View.OnClickListener() { // from class: q85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                p85 p85Var2 = p85Var;
                                switch (b7) {
                                    case 0:
                                        p85Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        p85Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        g61Var.setOnClickListener(new View.OnClickListener() { // from class: q85
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                p85 p85Var2 = p85Var;
                                switch (b7) {
                                    case 0:
                                        p85Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        p85Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final b95 b95Var = new b95(zArr, d95Var, mp7Var, b5);
                        long j5 = i9;
                        long j6 = g95Var.a;
                        if (j6 == 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j5, j6) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        d95Var.r = new sk4(mp7Var, (byte) 28);
                        final byte b7 = 0;
                        mp7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: r85
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                ka6 ka6Var2 = ka6Var;
                                d95 d95Var2 = d95Var;
                                h95 h95Var4 = h95Var3;
                                Runnable runnable = b95Var;
                                boolean[] zArr3 = zArr;
                                b95 b95Var2 = (b95) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        ul.r(b95Var2);
                                        h95Var4.u(d95Var2);
                                        if (ka6Var2 != null) {
                                            ka6Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        ul.r(b95Var2);
                                        h95Var4.u(d95Var2);
                                        if (ka6Var2 != null) {
                                            ka6Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        mp7Var.show();
                        ul.f3(b95Var, max);
                        d92 d92Var = new d92(zArr, d95Var, zArr2, i12, z, D, v2, mp7Var, nvbVar);
                        WalletEngine2 walletEngine2 = h95Var3.b.b;
                        if (!d95Var.n && !h95Var3.i(d95Var) && h95Var3.A(d95Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(g95Var, new yt(h95Var3, d95Var, d92Var, (byte) 22));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(g95Var, new p((Object) h95Var3, (Object) d95Var, (Object) d92Var, (byte) 21));
                                break;
                            }
                        } else {
                            d92Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final h95 h95Var4 = c.D(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(d95Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            mp7 mp7Var2 = new mp7(context, nvbVar, new View[0]);
                            mp7Var2.z0(svb.w0(svb.a7, nvbVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = xg4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            qwb.s(k, svb.G6, nvbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = svb.i6;
                            kg0 f02 = svb.f0(svb.w0(i13, nvbVar), 1, -1);
                            mwb M2 = qwb.M(i13);
                            k.setBackground(f02);
                            qwb.j(k, f02, null, M2, nvbVar);
                            k.setContentDescription(fg6.M0(2131751999, null));
                            k.setOnClickListener(new og3(d95Var, mp7Var2, (byte) 23));
                            linearLayout8.addView(k, n0f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            gf0 gf0Var3 = new gf0(context);
                            gf0Var3.setRoundRadius(ul.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                gf0Var3.q(sr5.p(x5d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(gf0Var3, n0f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = h95.v(context, fg6.M0(2131742584, null), 18, nvbVar);
                            v3.setTypeface(ul.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, n0f.o(-1, -2));
                            TextView v4 = h95.v(context, ul.K0(tonconnectsession2.manifest.url, false), 14, nvbVar);
                            int i14 = svb.z6;
                            qwb.X(v4, i14, nvbVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, n0f.o(-1, -2));
                            linearLayout8.addView(linearLayout9, n0f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, n0f.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(ul.M(20.0f), ul.M(16.0f), ul.M(20.0f), ul.M(16.0f));
                            int M3 = ul.M(16.0f);
                            int i15 = svb.d6;
                            ShapeDrawable b0 = svb.b0(M3, svb.w0(i15, nvbVar));
                            mwb M4 = qwb.M(i15);
                            linearLayout10.setBackground(b0);
                            qwb.j(linearLayout10, b0, M4, null, nvbVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = fg6.M0(2131742776, null);
                                i4 = 16;
                            }
                            TextView v5 = h95.v(context, M0, i4, nvbVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = h95.v(context, fg6.M0(2131742583, null), 14, nvbVar);
                                v6.setGravity(3);
                                v6.setTypeface(ul.o());
                                qwb.X(v6, svb.L6, nvbVar);
                                linearLayout10.addView(v6, n0f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = h95.v(context, "!", 12, nvbVar);
                                v7.setTypeface(ul.o());
                                v7.setTextColor(-1);
                                int M5 = ul.M(8.0f);
                                int i16 = svb.q7;
                                ShapeDrawable b02 = svb.b0(M5, svb.w0(i16, nvbVar));
                                mwb M6 = qwb.M(i16);
                                v7.setBackground(b02);
                                qwb.j(v7, b02, M6, null, nvbVar);
                                linearLayout11.addView(v7, n0f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = h95.v(context, fg6.M0(2131742777, null), 14, nvbVar);
                                v8.setGravity(3);
                                v8.setTypeface(ul.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, n0f.o(-1, -2));
                                linearLayout10.addView(linearLayout11, n0f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, n0f.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new j05(jSONObject, mp7Var2, nvbVar, (byte) 3));
                            }
                            xk3 xk3Var2 = new xk3(context, (byte) 1);
                            xk3Var2.addView(linearLayout10);
                            linearLayout7.addView(xk3Var2, n0f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            lp7 lp7Var3 = new lp7(context);
                            lp7Var3.getContent().addView(linearLayout7, n0f.c(-2.0f, -1));
                            mp7Var2.y0(lp7Var3);
                            LinearLayout j7 = to9.j(context, 1);
                            if (equals2) {
                                TextView v9 = h95.v(context, fg6.M0(2131742602, null), 14, nvbVar);
                                v9.setGravity(3);
                                qwb.X(v9, i14, nvbVar);
                                j7.addView(v9, n0f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
                            g61 g61Var2 = new g61(nvbVar, context, true);
                            g61Var2.setRoundRadius(24);
                            g61Var2.e();
                            g61Var2.setText(fg6.M0(2131752563, null));
                            g61 i17 = pvb.i(24, nvbVar, context, true);
                            i17.setText(fg6.M0(2131742585, null));
                            i17.setEnabled(false);
                            linearLayout12.addView(g61Var2, n0f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i17, n0f.m(1.0f, 0, 44, 6, 0, 0));
                            j7.addView(linearLayout12);
                            mp7Var2.A0(j7);
                            byte b8 = 1;
                            mp7Var2.x0 = new lu(d95Var, b8);
                            ei4 ei4Var = new ei4((Object) xk3Var2, (Object) d95Var, (Object) i17, (byte) 16);
                            xk3Var2.getViewTreeObserver().addOnScrollChangedListener(new pd(ei4Var, b8));
                            final byte b9 = 0;
                            xk3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new s85(ei4Var, b9));
                            final t85 t85Var = new t85(i17, g61Var2, h95Var4, d95Var, mp7Var2, nvbVar, ei4Var);
                            i17.setOnClickListener(new View.OnClickListener() { // from class: u85
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    t85 t85Var2 = t85Var;
                                    switch (b10) {
                                        case 0:
                                            t85Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            t85Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            g61Var2.setOnClickListener(new View.OnClickListener() { // from class: u85
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    t85 t85Var2 = t85Var;
                                    switch (b102) {
                                        case 0:
                                            t85Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            t85Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final b95 b95Var2 = new b95(zArr3, d95Var, mp7Var2, b9);
                            d95Var.r = new sk4(mp7Var2, (byte) 28);
                            final byte b11 = 1;
                            mp7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: r85
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    ka6 ka6Var2 = ka6Var;
                                    d95 d95Var2 = d95Var;
                                    h95 h95Var42 = h95Var4;
                                    Runnable runnable = b95Var2;
                                    boolean[] zArr32 = zArr3;
                                    b95 b95Var22 = (b95) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            ul.r(b95Var22);
                                            h95Var42.u(d95Var2);
                                            if (ka6Var2 != null) {
                                                ka6Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            ul.r(b95Var22);
                                            h95Var42.u(d95Var2);
                                            if (ka6Var2 != null) {
                                                ka6Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            mp7Var2.show();
                            ul.f3(b95Var2, Math.max(0L, i9 - h95Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            h95Var4.u(d95Var);
                            h41.c0(h95.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    h41.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                p11 p11Var = (p11) obj5;
                qh7 qh7Var = (qh7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (p11Var != null) {
                    p11Var.b();
                }
                if (user2 != null) {
                    qh7Var.j4(user2, false, false);
                    qh7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i7, user.id, tL_error);
                break;
            case 2:
                sa6 sa6Var = (sa6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = sa6Var.a;
                sa6Var.h = -1;
                if (!sa6Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        sa6Var.c();
                        if (sa6Var.a()) {
                            sa6.d().g0(tL_error2, false);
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
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(sa6Var.b).getCurrentTime()) {
                                        if (sa6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            sa6Var.c();
                                            h95.q(sa6Var.a, sa6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new ka6(sa6Var, str7, (byte) 3));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i18 = this.b;
                        if (i18 < 10) {
                            hc7 hc7Var = new hc7((Object) sa6Var, (Object) str5, (Object) str6, (Object) str7, i18, (byte) 20);
                            sa6Var.i = hc7Var;
                            ul.f3(hc7Var, 500L);
                            break;
                        } else {
                            sa6Var.c();
                            if (sa6Var.a()) {
                                h41.c0(fg6.M0(2131742507, null));
                                break;
                            }
                        }
                    }
                } else {
                    sa6Var.c();
                    break;
                }
                break;
            case 3:
                fkc fkcVar = (fkc) obj4;
                ik0 ik0Var = (ik0) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((wd) obj5).dismiss();
                if (tL_error3 != null) {
                    fkcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            ik0Var.c(context2, new v33(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new f68(new yo1(fkcVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            if4.g(e2, true);
                            ul.e3(new g65(fkcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        if4.g(e3, true);
                        fkcVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                g61 g61Var3 = (g61) obj6;
                qy0 qy0Var = (qy0) obj5;
                View view = (View) obj4;
                vn2 vn2Var = (vn2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                g61Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = qy0Var.E;
                    if (tL_error4 != null) {
                        er8.u(frameLayout, qy0Var.H0, tL_error4, false);
                        break;
                    } else {
                        new h41(frameLayout, qy0Var.H0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new h41(qy0Var.E, qy0Var.H0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder o = gu2.o("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        o.append(isTestBackend);
                        if4.b(o.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = x4d.a(vn2Var, queryParameter, currentDatacenterId, isTestBackend);
                            wd4 wd4Var = new wd4(applicationContext, f45.c);
                            String str8 = (String) vn2Var.e;
                            afd afdVar = wd4Var.i;
                            tde tdeVar = new tde(afdVar, str8, "/tg-wear-auth/token", a);
                            afdVar.b.d(0, tdeVar);
                            gpd.a(tdeVar, zj5.f).addOnSuccessListener(new b7a(vn2Var, g61Var3, (byte) 27)).addOnFailureListener(new v4d(g61Var3, b3));
                            qy0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            if4.g(e4, true);
                            new h41(qy0Var.E, qy0Var.H0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ n85(g61 g61Var, qy0 qy0Var, int i, View view, vn2 vn2Var) {
        this.c = g61Var;
        this.d = qy0Var;
        this.b = i;
        this.e = view;
        this.f = vn2Var;
    }

    public /* synthetic */ n85(sa6 sa6Var, String str, String str2, String str3, int i) {
        this.c = sa6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ n85(Context context, int i, c cVar, nvb nvbVar, ka6 ka6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = nvbVar;
        this.f = ka6Var;
    }

    public /* synthetic */ n85(LaunchActivity launchActivity, p11 p11Var, qh7 qh7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = p11Var;
        this.e = qh7Var;
        this.b = i;
        this.f = user;
    }
}
