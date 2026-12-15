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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ka5 implements qmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ka5(de deVar, qmc qmcVar, b53 b53Var, Context context, int i) {
        this.d = deVar;
        this.e = qmcVar;
        this.f = b53Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v52 */
    @Override // qmc
    public final void a(Object obj, Object obj2) {
        eb5 eb5Var;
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
                yxb yxbVar = (yxb) obj4;
                final nc6 nc6Var = (nc6) obj3;
                final ab5 ab5Var = (ab5) obj;
                String str2 = (String) obj2;
                if (ab5Var != null) {
                    int i9 = ab5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = ab5Var.a;
                    String str3 = ab5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.H1 || goa.w || goa.B || dlc.t0 != i7) {
                            cVar.g.u(ab5Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i7);
                        eb5 eb5Var2 = D.g;
                        db5 db5Var = ab5Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final gr7 gr7Var = new gr7(context, yxbVar, new View[0]);
                        gr7Var.z0(cyb.u0(cyb.U6, yxbVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        mf0 mf0Var = new mf0(context);
                        mf0Var.setRoundRadius(bm.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            eb5Var = eb5Var2;
                            i = i7;
                            z = equals;
                            mf0Var.q(st5.p(k8d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            eb5Var = eb5Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(mf0Var, h3f.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = eb5.v(context, hi6.V(null, null, z ? 2131742749 : 2131742748, tonconnectsession2.manifest.name), 20, yxbVar);
                        v.setTypeface(bm.o());
                        linearLayout2.addView(v, h3f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = bm.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout2.addView(eb5.g(context, K0, yxbVar), h3f.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        u1d u1dVar = new u1d(context, R.drawable.wallet_card_info, 24);
                        u1dVar.getCardHolderView().setMaxLines(2);
                        u1dVar.getCardHolderView().setSingleLine(false);
                        List<cb5> list = db5Var.b;
                        long j = db5Var.c;
                        u1dVar.setCardHolder(r3d.b0(((cb5) list.get(0)).a));
                        u1dVar.getBalanceView().setText(eb5.j(j));
                        u1dVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout2.addView(u1dVar, h3f.o(-1, -2));
                        final byte b4 = 0;
                        u1dVar.setCardOnClickListener(new View.OnClickListener() { // from class: la5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                gr7 gr7Var2 = gr7Var;
                                switch (b5) {
                                    case 0:
                                        rs1 rs1Var = gr7Var2.h1;
                                        if (1 < gr7Var2.i1.size() && 1 != rs1Var.getCurrentPosition()) {
                                            for (View view2 : rs1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    bm.w1(view2);
                                                }
                                            }
                                            rs1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        rs1 rs1Var2 = gr7Var2.h1;
                                        if (gr7Var2.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : rs1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    bm.w1(view3);
                                                }
                                            }
                                            rs1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        fr7 fr7Var = new fr7(context);
                        fr7Var.getContent().addView(linearLayout2, h3f.c(-2.0f, -1));
                        gr7Var.y0(fr7Var);
                        LinearLayout i10 = ps9.i(context, 1);
                        LinearLayout i11 = ps9.i(context, 0);
                        i10.addView(i11, h3f.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = cyb.c6;
                        wv9 c0 = cyb.c0(cyb.u0(i12, yxbVar), 1, -1);
                        azb M = ezb.M(i12);
                        imageView.setBackground(c0);
                        ezb.j(imageView, c0, null, M, yxbVar);
                        int i13 = cyb.A6;
                        ezb.s(imageView, i13, yxbVar, PorterDuff.Mode.SRC_IN);
                        r9f.a(imageView);
                        i11.addView(imageView, h3f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        mf0 mf0Var2 = new mf0(context);
                        mf0Var2.setRoundRadius(bm.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = i10;
                            mf0Var2.q(st5.p(k8d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = i10;
                        }
                        i11.addView(mf0Var2, h3f.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        i11.addView(linearLayout3, h3f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(bm.o());
                        ezb.X(textView, i13, yxbVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, h3f.o(-1, -2));
                        textView.setText(hi6.M0(2131742720, null));
                        if (TextUtils.isEmpty(K0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            ezb.X(textView2, cyb.t6, yxbVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, h3f.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: la5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                gr7 gr7Var2 = gr7Var;
                                switch (b5) {
                                    case 0:
                                        rs1 rs1Var = gr7Var2.h1;
                                        if (1 < gr7Var2.i1.size() && 1 != rs1Var.getCurrentPosition()) {
                                            for (View view2 : rs1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    bm.w1(view2);
                                                }
                                            }
                                            rs1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        rs1 rs1Var2 = gr7Var2.h1;
                                        if (gr7Var2.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : rs1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    bm.w1(view3);
                                                }
                                            }
                                            rs1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F = eb5.F(context, hi6.M0(2131742584, null), yxbVar);
                        String C = eb5.C(((cb5) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = hi6.V(null, null, 2131742446, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = hi6.V(null, null, 2131742447, objArr2);
                        }
                        F.addView(eb5.b(context, w, V, null, null, yxbVar), h3f.o(-1, -2));
                        linearLayout4.addView(F, h3f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = eb5.F(context, hi6.M0(2131742760, null), yxbVar);
                        for (cb5 cb5Var : list) {
                            if (cb5Var.b == null || cb5Var.d != null) {
                                str = null;
                                i3 = 2131742452;
                            } else {
                                i3 = 2131742706;
                                str = null;
                            }
                            F2.addView(eb5.b(context, hi6.M0(i3, str), hi6.V(str, str, 2131742447, eb5.C(cb5Var.a)), eb5.a(-cb5Var.e), cb5Var.d, yxbVar), h3f.o(-1, -2));
                        }
                        linearLayout4.addView(F2, h3f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        ol3 ol3Var = new ol3(context, (byte) 2);
                        ol3Var.setFillViewport(false);
                        ol3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(ol3Var, h3f.o(-1, -2));
                        fr7 fr7Var2 = new fr7(context);
                        fr7Var2.getContent().addView(linearLayout5, h3f.c(-2.0f, -1));
                        gr7Var.y0(fr7Var2);
                        LinearLayout i14 = ps9.i(context, 1);
                        TextView v2 = eb5.v(context, null, 14, yxbVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new qh6(bm.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(hi6.V(null, null, 2131742672, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        ezb.X(v2, cyb.t6, yxbVar);
                        i14.addView(v2, h3f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
                        o61 o61Var = new o61(yxbVar, context, true);
                        o61Var.setRoundRadius(24);
                        o61Var.e();
                        o61Var.setText(hi6.M0(2131742696, null));
                        linearLayout6.addView(o61Var, h3f.m(1.0f, 0, 44, 0, 6, 0));
                        o61 i15 = j4c.i(24, yxbVar, context, true);
                        i15.setText(hi6.M0(z ? 2131742545 : 2131742721, null));
                        i15.setEnabled(false);
                        linearLayout6.addView(i15, h3f.m(1.0f, 0, 44, 6, 0, 0));
                        i14.addView(linearLayout6);
                        gr7Var.A0(i14);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final eb5 eb5Var3 = eb5Var;
                        final ma5 ma5Var = new ma5(ab5Var, zArr2, i15, o61Var, eb5Var3, gr7Var, zArr, yxbVar);
                        i15.setOnClickListener(new View.OnClickListener() { // from class: na5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                ma5 ma5Var2 = ma5Var;
                                switch (b7) {
                                    case 0:
                                        ma5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        ma5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        o61Var.setOnClickListener(new View.OnClickListener() { // from class: na5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                ma5 ma5Var2 = ma5Var;
                                switch (b7) {
                                    case 0:
                                        ma5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        ma5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final ya5 ya5Var = new ya5(zArr, ab5Var, gr7Var, b5);
                        long j2 = i9;
                        long j3 = db5Var.a;
                        if (j3 == 0) {
                            j3 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        ab5Var.r = new kl4(gr7Var, (byte) 29);
                        final byte b7 = 0;
                        gr7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: oa5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                nc6 nc6Var2 = nc6Var;
                                ab5 ab5Var2 = ab5Var;
                                eb5 eb5Var4 = eb5Var3;
                                Runnable runnable = ya5Var;
                                boolean[] zArr3 = zArr;
                                ya5 ya5Var2 = (ya5) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        bm.r(ya5Var2);
                                        eb5Var4.u(ab5Var2);
                                        if (nc6Var2 != null) {
                                            nc6Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        bm.r(ya5Var2);
                                        eb5Var4.u(ab5Var2);
                                        if (nc6Var2 != null) {
                                            nc6Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        gr7Var.show();
                        bm.g3(ya5Var, max);
                        f92 f92Var = new f92(zArr, ab5Var, zArr2, i15, z, D, v2, gr7Var, yxbVar);
                        WalletEngine2 walletEngine2 = eb5Var3.b.b;
                        if (!ab5Var.n && !eb5Var3.i(ab5Var) && eb5Var3.A(ab5Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(db5Var, new rd(eb5Var3, ab5Var, f92Var, (byte) 23));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(db5Var, new p((Object) eb5Var3, (Object) ab5Var, (Object) f92Var, (byte) 21));
                                break;
                            }
                        } else {
                            f92Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final eb5 eb5Var4 = c.D(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(ab5Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            gr7 gr7Var2 = new gr7(context, yxbVar, new View[0]);
                            gr7Var2.z0(cyb.u0(cyb.U6, yxbVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = io4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            ezb.s(k, cyb.A6, yxbVar, PorterDuff.Mode.SRC_IN);
                            int i16 = cyb.c6;
                            wv9 c02 = cyb.c0(cyb.u0(i16, yxbVar), 1, -1);
                            azb M2 = ezb.M(i16);
                            k.setBackground(c02);
                            ezb.j(k, c02, null, M2, yxbVar);
                            k.setContentDescription(hi6.M0(2131752000, null));
                            k.setOnClickListener(new eh3(ab5Var, gr7Var2, (byte) 25));
                            linearLayout8.addView(k, h3f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            mf0 mf0Var3 = new mf0(context);
                            mf0Var3.setRoundRadius(bm.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                mf0Var3.q(st5.p(k8d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(mf0Var3, h3f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = eb5.v(context, hi6.M0(2131742544, null), 18, yxbVar);
                            v3.setTypeface(bm.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, h3f.o(-1, -2));
                            TextView v4 = eb5.v(context, bm.K0(tonconnectsession2.manifest.url, false), 14, yxbVar);
                            int i17 = cyb.t6;
                            ezb.X(v4, i17, yxbVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, h3f.o(-1, -2));
                            linearLayout8.addView(linearLayout9, h3f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, h3f.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
                            int M3 = bm.M(16.0f);
                            int i18 = cyb.X5;
                            ShapeDrawable Y = cyb.Y(M3, cyb.u0(i18, yxbVar));
                            azb M4 = ezb.M(i18);
                            linearLayout10.setBackground(Y);
                            ezb.j(linearLayout10, Y, M4, null, yxbVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = hi6.M0(2131742736, null);
                                i4 = 16;
                            }
                            TextView v5 = eb5.v(context, M0, i4, yxbVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = eb5.v(context, hi6.M0(2131742543, null), 14, yxbVar);
                                v6.setGravity(3);
                                v6.setTypeface(bm.o());
                                ezb.X(v6, cyb.F6, yxbVar);
                                linearLayout10.addView(v6, h3f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = eb5.v(context, "!", 12, yxbVar);
                                v7.setTypeface(bm.o());
                                v7.setTextColor(-1);
                                int M5 = bm.M(8.0f);
                                int i19 = cyb.k7;
                                ShapeDrawable Y2 = cyb.Y(M5, cyb.u0(i19, yxbVar));
                                azb M6 = ezb.M(i19);
                                v7.setBackground(Y2);
                                ezb.j(v7, Y2, M6, null, yxbVar);
                                linearLayout11.addView(v7, h3f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = eb5.v(context, hi6.M0(2131742737, null), 14, yxbVar);
                                v8.setGravity(3);
                                v8.setTypeface(bm.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, h3f.o(-1, -2));
                                linearLayout10.addView(linearLayout11, h3f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, h3f.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new tx4(jSONObject, gr7Var2, yxbVar, (byte) 4));
                            }
                            ol3 ol3Var2 = new ol3(context, (byte) 1);
                            ol3Var2.addView(linearLayout10);
                            linearLayout7.addView(ol3Var2, h3f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            fr7 fr7Var3 = new fr7(context);
                            fr7Var3.getContent().addView(linearLayout7, h3f.c(-2.0f, -1));
                            gr7Var2.y0(fr7Var3);
                            LinearLayout i20 = ps9.i(context, 1);
                            if (equals2) {
                                TextView v9 = eb5.v(context, hi6.M0(2131742562, null), 14, yxbVar);
                                v9.setGravity(3);
                                ezb.X(v9, i17, yxbVar);
                                i20.addView(v9, h3f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                            o61 o61Var2 = new o61(yxbVar, context, true);
                            o61Var2.setRoundRadius(24);
                            o61Var2.e();
                            o61Var2.setText(hi6.M0(2131752564, null));
                            o61 i21 = j4c.i(24, yxbVar, context, true);
                            i21.setText(hi6.M0(2131742545, null));
                            i21.setEnabled(false);
                            linearLayout12.addView(o61Var2, h3f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i21, h3f.m(1.0f, 0, 44, 6, 0, 0));
                            i20.addView(linearLayout12);
                            gr7Var2.A0(i20);
                            byte b8 = 1;
                            gr7Var2.x0 = new qu(ab5Var, b8);
                            oj4 oj4Var = new oj4((Object) ol3Var2, (Object) ab5Var, (Object) i21, (byte) 14);
                            ol3Var2.getViewTreeObserver().addOnScrollChangedListener(new od(oj4Var, b8));
                            final byte b9 = 0;
                            ol3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new pa5(oj4Var, b9));
                            final qa5 qa5Var = new qa5(i21, o61Var2, eb5Var4, ab5Var, gr7Var2, yxbVar, oj4Var);
                            i21.setOnClickListener(new View.OnClickListener() { // from class: ra5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    qa5 qa5Var2 = qa5Var;
                                    switch (b10) {
                                        case 0:
                                            qa5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            qa5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            o61Var2.setOnClickListener(new View.OnClickListener() { // from class: ra5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    qa5 qa5Var2 = qa5Var;
                                    switch (b102) {
                                        case 0:
                                            qa5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            qa5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final ya5 ya5Var2 = new ya5(zArr3, ab5Var, gr7Var2, b9);
                            ab5Var.r = new kl4(gr7Var2, (byte) 29);
                            final byte b11 = 1;
                            gr7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: oa5
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    nc6 nc6Var2 = nc6Var;
                                    ab5 ab5Var2 = ab5Var;
                                    eb5 eb5Var42 = eb5Var4;
                                    Runnable runnable = ya5Var2;
                                    boolean[] zArr32 = zArr3;
                                    ya5 ya5Var22 = (ya5) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            bm.r(ya5Var22);
                                            eb5Var42.u(ab5Var2);
                                            if (nc6Var2 != null) {
                                                nc6Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            bm.r(ya5Var22);
                                            eb5Var42.u(ab5Var2);
                                            if (nc6Var2 != null) {
                                                nc6Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            gr7Var2.show();
                            bm.g3(ya5Var2, Math.max(0L, i9 - eb5Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            eb5Var4.u(ab5Var);
                            m41.c0(eb5.h("display signing data", e));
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
                lj7 lj7Var = (lj7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if (user2 != null) {
                    lj7Var.j4(user2, false, false);
                    lj7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i7, user.id, tL_error);
                break;
            case 2:
                uc6 uc6Var = (uc6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = uc6Var.a;
                uc6Var.h = -1;
                if (!uc6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        uc6Var.c();
                        if (uc6Var.a()) {
                            uc6.d().g0(tL_error2, false);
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
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(uc6Var.b).getCurrentTime()) {
                                        if (uc6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            uc6Var.c();
                                            eb5.q(uc6Var.a, uc6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new nc6(uc6Var, str7, (byte) 1));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i22 = this.b;
                        if (i22 < 10) {
                            ae7 ae7Var = new ae7((Object) uc6Var, (Object) str5, (Object) str6, (Object) str7, i22, (byte) 20);
                            uc6Var.j = ae7Var;
                            bm.g3(ae7Var, 500L);
                            break;
                        } else {
                            uc6Var.c();
                            if (uc6Var.a()) {
                                m41.c0(hi6.M0(2131742464, null));
                                break;
                            }
                        }
                    }
                } else {
                    uc6Var.c();
                    break;
                }
                break;
            case 3:
                qmc qmcVar = (qmc) obj4;
                b53 b53Var = (b53) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((de) obj5).dismiss();
                if (tL_error3 != null) {
                    qmcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            b53Var.c(context2, new m43(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new d88(new yo1(qmcVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            bg4.g(e2, true);
                            bm.f3(new c85(qmcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        bg4.g(e3, true);
                        qmcVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                o61 o61Var3 = (o61) obj6;
                vy0 vy0Var = (vy0) obj5;
                View view = (View) obj4;
                mo2 mo2Var = (mo2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                o61Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = vy0Var.E;
                    if (tL_error4 != null) {
                        ct8.v(frameLayout, vy0Var.H0, tL_error4, false);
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
                        StringBuilder n = zu2.n("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        n.append(isTestBackend);
                        bg4.b(n.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = m7d.a(mo2Var, queryParameter, currentDatacenterId, isTestBackend);
                            pe4 pe4Var = new pe4(applicationContext, b65.c);
                            String str8 = (String) mo2Var.e;
                            nhd nhdVar = pe4Var.i;
                            hge hgeVar = new hge(nhdVar, str8, "/tg-wear-auth/token", a);
                            nhdVar.b.d(0, hgeVar);
                            urd.a(hgeVar, zl5.f).addOnSuccessListener(new k7d(mo2Var, o61Var3)).addOnFailureListener(new j7d(o61Var3, b3));
                            vy0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            bg4.g(e4, true);
                            new m41(vy0Var.E, vy0Var.H0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ ka5(o61 o61Var, vy0 vy0Var, int i, View view, mo2 mo2Var) {
        this.c = o61Var;
        this.d = vy0Var;
        this.b = i;
        this.e = view;
        this.f = mo2Var;
    }

    public /* synthetic */ ka5(uc6 uc6Var, String str, String str2, String str3, int i) {
        this.c = uc6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ ka5(Context context, int i, c cVar, yxb yxbVar, nc6 nc6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = yxbVar;
        this.f = nc6Var;
    }

    public /* synthetic */ ka5(LaunchActivity launchActivity, u11 u11Var, lj7 lj7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = u11Var;
        this.e = lj7Var;
        this.b = i;
        this.f = user;
    }
}
