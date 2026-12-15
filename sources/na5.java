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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na5 implements vmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ na5(de deVar, vmc vmcVar, b53 b53Var, Context context, int i) {
        this.d = deVar;
        this.e = vmcVar;
        this.f = b53Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v39 */
    @Override // vmc
    public final void a(Object obj, Object obj2) {
        eb5 eb5Var;
        int i;
        ib5 ib5Var;
        LinearLayout linearLayout;
        final int i2;
        CharSequence V;
        String str;
        int i3;
        qc6 qc6Var;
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
                cyb cybVar = (cyb) obj4;
                final qc6 qc6Var2 = (qc6) obj3;
                final eb5 eb5Var2 = (eb5) obj;
                String str2 = (String) obj2;
                if (eb5Var2 != null) {
                    int i9 = eb5Var2.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = eb5Var2.a;
                    String str3 = eb5Var2.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.H1 || joa.w || joa.B || ilc.t0 != i7) {
                            cVar.g.u(eb5Var2);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i7);
                        ib5 ib5Var2 = D.g;
                        hb5 hb5Var = eb5Var2.f;
                        boolean equals = "signMessage".equals(str3);
                        final jr7 jr7Var = new jr7(context, cybVar, new View[0]);
                        jr7Var.z0(gyb.u0(gyb.U6, cybVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        mf0 mf0Var = new mf0(context);
                        mf0Var.setRoundRadius(bm.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            eb5Var = eb5Var2;
                            i = i7;
                            ib5Var = ib5Var2;
                            mf0Var.q(vt5.p(p8d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            eb5Var = eb5Var2;
                            i = i7;
                            ib5Var = ib5Var2;
                        }
                        linearLayout2.addView(mf0Var, l3f.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = ib5.v(context, ki6.V(null, null, equals ? 2131742749 : 2131742748, tonconnectsession2.manifest.name), 20, cybVar);
                        v.setTypeface(bm.o());
                        linearLayout2.addView(v, l3f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = bm.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout2.addView(ib5.g(context, K0, cybVar), l3f.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        y1d y1dVar = new y1d(context, R.drawable.wallet_card_info, 24);
                        y1dVar.getCardHolderView().setMaxLines(2);
                        y1dVar.getCardHolderView().setSingleLine(false);
                        List<gb5> list = hb5Var.b;
                        long j = hb5Var.c;
                        y1dVar.setCardHolder(v3d.b0(((gb5) list.get(0)).a));
                        y1dVar.getBalanceView().setText(ib5.j(j));
                        y1dVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout2.addView(y1dVar, l3f.o(-1, -2));
                        final byte b4 = 0;
                        y1dVar.setCardOnClickListener(new View.OnClickListener() { // from class: oa5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                jr7 jr7Var2 = jr7Var;
                                switch (b5) {
                                    case 0:
                                        rs1 rs1Var = jr7Var2.h1;
                                        if (1 < jr7Var2.i1.size() && 1 != rs1Var.getCurrentPosition()) {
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
                                        rs1 rs1Var2 = jr7Var2.h1;
                                        if (jr7Var2.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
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
                        ir7 ir7Var = new ir7(context);
                        ir7Var.getContent().addView(linearLayout2, l3f.c(-2.0f, -1));
                        jr7Var.y0(ir7Var);
                        LinearLayout i10 = ss9.i(context, 1);
                        LinearLayout i11 = ss9.i(context, 0);
                        i10.addView(i11, l3f.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = gyb.c6;
                        zv9 c0 = gyb.c0(gyb.u0(i12, cybVar), 1, -1);
                        ezb M = izb.M(i12);
                        imageView.setBackground(c0);
                        izb.j(imageView, c0, null, M, cybVar);
                        int i13 = gyb.A6;
                        izb.s(imageView, i13, cybVar, PorterDuff.Mode.SRC_IN);
                        v9f.a(imageView);
                        i11.addView(imageView, l3f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        mf0 mf0Var2 = new mf0(context);
                        mf0Var2.setRoundRadius(bm.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = i10;
                            mf0Var2.q(vt5.p(p8d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = i10;
                        }
                        i11.addView(mf0Var2, l3f.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        i11.addView(linearLayout3, l3f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(bm.o());
                        izb.X(textView, i13, cybVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, l3f.o(-1, -2));
                        textView.setText(ki6.M0(2131742720, null));
                        if (TextUtils.isEmpty(K0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            izb.X(textView2, gyb.t6, cybVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, l3f.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: oa5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                jr7 jr7Var2 = jr7Var;
                                switch (b5) {
                                    case 0:
                                        rs1 rs1Var = jr7Var2.h1;
                                        if (1 < jr7Var2.i1.size() && 1 != rs1Var.getCurrentPosition()) {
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
                                        rs1 rs1Var2 = jr7Var2.h1;
                                        if (jr7Var2.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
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
                        LinearLayout F = ib5.F(context, ki6.M0(2131742584, null), cybVar);
                        String C = ib5.C(((gb5) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = ki6.V(null, null, 2131742446, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = ki6.V(null, null, 2131742447, objArr2);
                        }
                        F.addView(ib5.b(context, w, V, null, null, cybVar), l3f.o(-1, -2));
                        linearLayout4.addView(F, l3f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = ib5.F(context, ki6.M0(2131742760, null), cybVar);
                        for (gb5 gb5Var : list) {
                            if (gb5Var.b == null || gb5Var.d != null) {
                                str = null;
                                i3 = 2131742452;
                            } else {
                                i3 = 2131742706;
                                str = null;
                            }
                            F2.addView(ib5.b(context, ki6.M0(i3, str), ki6.V(str, str, 2131742447, ib5.C(gb5Var.a)), ib5.a(-gb5Var.e), gb5Var.d, cybVar), l3f.o(-1, -2));
                        }
                        linearLayout4.addView(F2, l3f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        ol3 ol3Var = new ol3(context, (byte) 2);
                        ol3Var.setFillViewport(false);
                        ol3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(ol3Var, l3f.o(-1, -2));
                        ir7 ir7Var2 = new ir7(context);
                        ir7Var2.getContent().addView(linearLayout5, l3f.c(-2.0f, -1));
                        jr7Var.y0(ir7Var2);
                        LinearLayout i14 = ss9.i(context, 1);
                        TextView v2 = ib5.v(context, null, 14, cybVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new th6(bm.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(ki6.V(null, null, 2131742672, spannableStringBuilder));
                        v2.setVisibility(equals ? 8 : 0);
                        izb.X(v2, gyb.t6, cybVar);
                        i14.addView(v2, l3f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
                        o61 o61Var = new o61(cybVar, context, true);
                        o61Var.setRoundRadius(24);
                        o61Var.e();
                        o61Var.setText(ki6.M0(2131742696, null));
                        linearLayout6.addView(o61Var, l3f.m(1.0f, 0, 44, 0, 6, 0));
                        o61 i15 = n4c.i(24, cybVar, context, true);
                        i15.setText(ki6.M0(equals ? 2131742545 : 2131742721, null));
                        i15.setEnabled(false);
                        linearLayout6.addView(i15, l3f.m(1.0f, 0, 44, 6, 0, 0));
                        i14.addView(linearLayout6);
                        jr7Var.A0(i14);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final eb5 eb5Var3 = eb5Var;
                        final ib5 ib5Var3 = ib5Var;
                        final pa5 pa5Var = new pa5(eb5Var3, zArr2, i15, o61Var, ib5Var3, jr7Var, zArr, cybVar);
                        i15.setOnClickListener(new View.OnClickListener() { // from class: qa5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                pa5 pa5Var2 = pa5Var;
                                switch (b7) {
                                    case 0:
                                        pa5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        pa5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        o61Var.setOnClickListener(new View.OnClickListener() { // from class: qa5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                pa5 pa5Var2 = pa5Var;
                                switch (b7) {
                                    case 0:
                                        pa5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        pa5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final cb5 cb5Var = new cb5(zArr, eb5Var3, jr7Var, b5);
                        long j2 = i9;
                        long j3 = hb5Var.a;
                        if (j3 == 0) {
                            j3 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        eb5Var3.r = new ra5(jr7Var, (byte) 0);
                        final byte b7 = 0;
                        jr7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sa5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                qc6 qc6Var3 = qc6Var2;
                                eb5 eb5Var4 = eb5Var3;
                                ib5 ib5Var4 = ib5Var3;
                                Runnable runnable = cb5Var;
                                boolean[] zArr3 = zArr;
                                cb5 cb5Var2 = (cb5) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        bm.r(cb5Var2);
                                        ib5Var4.u(eb5Var4);
                                        if (qc6Var3 != null) {
                                            qc6Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        bm.r(cb5Var2);
                                        ib5Var4.u(eb5Var4);
                                        if (qc6Var3 != null) {
                                            qc6Var3.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        jr7Var.show();
                        bm.g3(cb5Var, max);
                        f92 f92Var = new f92(zArr, eb5Var3, zArr2, i15, equals, D, v2, jr7Var, cybVar);
                        WalletEngine2 walletEngine2 = ib5Var3.b.b;
                        if (!eb5Var3.n && !ib5Var3.i(eb5Var3) && ib5Var3.A(eb5Var3) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(hb5Var, new rd(ib5Var3, eb5Var3, f92Var, (byte) 23));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(hb5Var, new p((Object) ib5Var3, (Object) eb5Var3, (Object) f92Var, (byte) 21));
                                break;
                            }
                        } else {
                            f92Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final ib5 ib5Var4 = c.D(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(eb5Var2.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            jr7 jr7Var2 = new jr7(context, cybVar, new View[0]);
                            jr7Var2.z0(gyb.u0(gyb.U6, cybVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = jo4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            izb.s(k, gyb.A6, cybVar, PorterDuff.Mode.SRC_IN);
                            int i16 = gyb.c6;
                            zv9 c02 = gyb.c0(gyb.u0(i16, cybVar), 1, -1);
                            ezb M2 = izb.M(i16);
                            k.setBackground(c02);
                            izb.j(k, c02, null, M2, cybVar);
                            k.setContentDescription(ki6.M0(2131752000, null));
                            k.setOnClickListener(new eh3(eb5Var2, jr7Var2, (byte) 25));
                            linearLayout8.addView(k, l3f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            mf0 mf0Var3 = new mf0(context);
                            mf0Var3.setRoundRadius(bm.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                qc6Var = qc6Var2;
                                mf0Var3.q(vt5.p(p8d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            } else {
                                qc6Var = qc6Var2;
                            }
                            linearLayout8.addView(mf0Var3, l3f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = ib5.v(context, ki6.M0(2131742544, null), 18, cybVar);
                            v3.setTypeface(bm.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, l3f.o(-1, -2));
                            TextView v4 = ib5.v(context, bm.K0(tonconnectsession2.manifest.url, false), 14, cybVar);
                            int i17 = gyb.t6;
                            izb.X(v4, i17, cybVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, l3f.o(-1, -2));
                            linearLayout8.addView(linearLayout9, l3f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, l3f.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
                            int M3 = bm.M(16.0f);
                            int i18 = gyb.X5;
                            ShapeDrawable Y = gyb.Y(M3, gyb.u0(i18, cybVar));
                            ezb M4 = izb.M(i18);
                            linearLayout10.setBackground(Y);
                            izb.j(linearLayout10, Y, M4, null, cybVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = ki6.M0(2131742736, null);
                                i4 = 16;
                            }
                            TextView v5 = ib5.v(context, M0, i4, cybVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = ib5.v(context, ki6.M0(2131742543, null), 14, cybVar);
                                v6.setGravity(3);
                                v6.setTypeface(bm.o());
                                izb.X(v6, gyb.F6, cybVar);
                                linearLayout10.addView(v6, l3f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = ib5.v(context, "!", 12, cybVar);
                                v7.setTypeface(bm.o());
                                v7.setTextColor(-1);
                                int M5 = bm.M(8.0f);
                                int i19 = gyb.k7;
                                ShapeDrawable Y2 = gyb.Y(M5, gyb.u0(i19, cybVar));
                                ezb M6 = izb.M(i19);
                                v7.setBackground(Y2);
                                izb.j(v7, Y2, M6, null, cybVar);
                                linearLayout11.addView(v7, l3f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = ib5.v(context, ki6.M0(2131742737, null), 14, cybVar);
                                v8.setGravity(3);
                                v8.setTypeface(bm.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, l3f.o(-1, -2));
                                linearLayout10.addView(linearLayout11, l3f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, l3f.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new wx4(jSONObject, jr7Var2, cybVar, (byte) 4));
                            }
                            ol3 ol3Var2 = new ol3(context, (byte) 1);
                            ol3Var2.addView(linearLayout10);
                            linearLayout7.addView(ol3Var2, l3f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            ir7 ir7Var3 = new ir7(context);
                            ir7Var3.getContent().addView(linearLayout7, l3f.c(-2.0f, -1));
                            jr7Var2.y0(ir7Var3);
                            LinearLayout i20 = ss9.i(context, 1);
                            if (equals2) {
                                TextView v9 = ib5.v(context, ki6.M0(2131742562, null), 14, cybVar);
                                v9.setGravity(3);
                                izb.X(v9, i17, cybVar);
                                i20.addView(v9, l3f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                            o61 o61Var2 = new o61(cybVar, context, true);
                            o61Var2.setRoundRadius(24);
                            o61Var2.e();
                            o61Var2.setText(ki6.M0(2131752564, null));
                            o61 i21 = n4c.i(24, cybVar, context, true);
                            i21.setText(ki6.M0(2131742545, null));
                            i21.setEnabled(false);
                            linearLayout12.addView(o61Var2, l3f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i21, l3f.m(1.0f, 0, 44, 6, 0, 0));
                            i20.addView(linearLayout12);
                            jr7Var2.A0(i20);
                            byte b8 = 1;
                            jr7Var2.x0 = new qu(eb5Var2, b8);
                            pj4 pj4Var = new pj4((Object) ol3Var2, (Object) eb5Var2, (Object) i21, (byte) 14);
                            ol3Var2.getViewTreeObserver().addOnScrollChangedListener(new od(pj4Var, b8));
                            final byte b9 = 0;
                            ol3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new ta5(pj4Var, b9));
                            final ua5 ua5Var = new ua5(i21, o61Var2, ib5Var4, eb5Var2, jr7Var2, cybVar, pj4Var);
                            i21.setOnClickListener(new View.OnClickListener() { // from class: va5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    ua5 ua5Var2 = ua5Var;
                                    switch (b10) {
                                        case 0:
                                            ua5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            ua5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            o61Var2.setOnClickListener(new View.OnClickListener() { // from class: va5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    ua5 ua5Var2 = ua5Var;
                                    switch (b102) {
                                        case 0:
                                            ua5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            ua5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final cb5 cb5Var2 = new cb5(zArr3, eb5Var2, jr7Var2, b9);
                            eb5Var2.r = new ra5(jr7Var2, b9);
                            final byte b11 = 1;
                            final qc6 qc6Var3 = qc6Var;
                            jr7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: sa5
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    qc6 qc6Var32 = qc6Var3;
                                    eb5 eb5Var4 = eb5Var2;
                                    ib5 ib5Var42 = ib5Var4;
                                    Runnable runnable = cb5Var2;
                                    boolean[] zArr32 = zArr3;
                                    cb5 cb5Var22 = (cb5) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            bm.r(cb5Var22);
                                            ib5Var42.u(eb5Var4);
                                            if (qc6Var32 != null) {
                                                qc6Var32.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            bm.r(cb5Var22);
                                            ib5Var42.u(eb5Var4);
                                            if (qc6Var32 != null) {
                                                qc6Var32.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            jr7Var2.show();
                            bm.g3(cb5Var2, Math.max(0L, i9 - ib5Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            ib5Var4.u(eb5Var2);
                            m41.c0(ib5.h("display signing data", e));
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
                oj7 oj7Var = (oj7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if (user2 != null) {
                    oj7Var.j4(user2, false, false);
                    oj7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i7, user.id, tL_error);
                break;
            case 2:
                xc6 xc6Var = (xc6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = xc6Var.a;
                xc6Var.h = -1;
                if (!xc6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        xc6Var.c();
                        if (xc6Var.a()) {
                            xc6.d().g0(tL_error2, false);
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
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(xc6Var.b).getCurrentTime()) {
                                        if (xc6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            xc6Var.c();
                                            ib5.q(xc6Var.a, xc6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new qc6(xc6Var, str7, (byte) 1));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i22 = this.b;
                        if (i22 < 10) {
                            de7 de7Var = new de7((Object) xc6Var, (Object) str5, (Object) str6, (Object) str7, i22, (byte) 20);
                            xc6Var.j = de7Var;
                            bm.g3(de7Var, 500L);
                            break;
                        } else {
                            xc6Var.c();
                            if (xc6Var.a()) {
                                m41.c0(ki6.M0(2131742464, null));
                                break;
                            }
                        }
                    }
                } else {
                    xc6Var.c();
                    break;
                }
                break;
            case 3:
                vmc vmcVar = (vmc) obj4;
                b53 b53Var = (b53) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((de) obj5).dismiss();
                if (tL_error3 != null) {
                    vmcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            b53Var.c(context2, new m43(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new g88(new yo1(vmcVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            cg4.g(e2, true);
                            bm.f3(new f85(vmcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        cg4.g(e3, true);
                        vmcVar.a(null, e3.getMessage());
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
                        ft8.v(frameLayout, vy0Var.H0, tL_error4, false);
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
                        cg4.b(n.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = q7d.a(mo2Var, queryParameter, currentDatacenterId, isTestBackend);
                            qe4 qe4Var = new qe4(applicationContext, e65.c);
                            String str8 = (String) mo2Var.e;
                            rhd rhdVar = qe4Var.i;
                            lge lgeVar = new lge(rhdVar, str8, "/tg-wear-auth/token", a);
                            rhdVar.b.d(0, lgeVar);
                            yrd.a(lgeVar, cm5.f).addOnSuccessListener(new o7d(mo2Var, o61Var3)).addOnFailureListener(new n7d(o61Var3, b3));
                            vy0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            cg4.g(e4, true);
                            new m41(vy0Var.E, vy0Var.H0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ na5(o61 o61Var, vy0 vy0Var, int i, View view, mo2 mo2Var) {
        this.c = o61Var;
        this.d = vy0Var;
        this.b = i;
        this.e = view;
        this.f = mo2Var;
    }

    public /* synthetic */ na5(xc6 xc6Var, String str, String str2, String str3, int i) {
        this.c = xc6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ na5(Context context, int i, c cVar, cyb cybVar, qc6 qc6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = cybVar;
        this.f = qc6Var;
    }

    public /* synthetic */ na5(LaunchActivity launchActivity, u11 u11Var, oj7 oj7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = u11Var;
        this.e = oj7Var;
        this.b = i;
        this.f = user;
    }
}
