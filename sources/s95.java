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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s95 implements zkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ s95(de deVar, zkc zkcVar, nk0 nk0Var, Context context, int i) {
        this.d = deVar;
        this.e = zkcVar;
        this.f = nk0Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v5 */
    @Override // zkc
    public final void a(Object obj, Object obj2) {
        ma5 ma5Var;
        int i;
        boolean z;
        int i2;
        la5 la5Var;
        final int i3;
        CharSequence V;
        String str;
        int i4;
        qb6 qb6Var;
        String M0;
        int i5;
        int i6;
        int i7;
        TL_wallet.tonConnectSession tonconnectsession;
        int i8;
        e S;
        byte b = this.a;
        byte b2 = 3;
        int i9 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        int i10 = 0;
        byte b3 = 1;
        switch (b) {
            case 0:
                Context context = (Context) obj6;
                c cVar = (c) obj5;
                iwb iwbVar = (iwb) obj4;
                final qb6 qb6Var2 = (qb6) obj3;
                final ia5 ia5Var = (ia5) obj;
                String str2 = (String) obj2;
                if (ia5Var != null) {
                    int i11 = ia5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = ia5Var.a;
                    String str3 = ia5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || bna.w || bna.B || njc.t0 != i9) {
                            cVar.g.u(ia5Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i9);
                        ma5 ma5Var2 = D.g;
                        la5 la5Var2 = ia5Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final uq7 uq7Var = new uq7(context, iwbVar, new View[0]);
                        uq7Var.z0(nwb.w0(nwb.a7, iwbVar));
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(1);
                        lf0 lf0Var = new lf0(context);
                        lf0Var.setRoundRadius(bm.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            ma5Var = ma5Var2;
                            i = i9;
                            z = equals;
                            lf0Var.q(ws5.p(q6d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            ma5Var = ma5Var2;
                            i = i9;
                            z = equals;
                        }
                        linearLayout.addView(lf0Var, k1f.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = ma5.v(context, kh6.V(null, null, z ? 2131742780 : 2131742779, tonconnectsession2.manifest.name), 20, iwbVar);
                        v.setTypeface(bm.o());
                        linearLayout.addView(v, k1f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = bm.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout.addView(ma5.g(context, K0, iwbVar), k1f.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        b0d b0dVar = new b0d(context, R.drawable.wallet_card_info, 24);
                        b0dVar.getCardHolderView().setMaxLines(2);
                        b0dVar.getCardHolderView().setSingleLine(false);
                        List<ka5> list = la5Var2.b;
                        long j = la5Var2.c;
                        b0dVar.setCardHolder(w1d.a0(((ka5) list.get(0)).a));
                        b0dVar.getBalanceView().setText(ma5.j(j));
                        b0dVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout.addView(b0dVar, k1f.o(-1, -2));
                        final byte b4 = 0;
                        b0dVar.setCardOnClickListener(new View.OnClickListener() { // from class: t95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                uq7 uq7Var2 = uq7Var;
                                switch (b5) {
                                    case 0:
                                        ts1 ts1Var = uq7Var2.h1;
                                        if (1 < uq7Var2.i1.size() && 1 != ts1Var.getCurrentPosition()) {
                                            for (View view2 : ts1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    bm.w1(view2);
                                                }
                                            }
                                            ts1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        ts1 ts1Var2 = uq7Var2.h1;
                                        if (uq7Var2.i1.size() > 0 && ts1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : ts1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    bm.w1(view3);
                                                }
                                            }
                                            ts1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        tq7 tq7Var = new tq7(context);
                        tq7Var.getContent().addView(linearLayout, k1f.c(-2.0f, -1));
                        uq7Var.y0(tq7Var);
                        LinearLayout j2 = op9.j(context, 1);
                        LinearLayout j3 = op9.j(context, 0);
                        j2.addView(j3, k1f.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = nwb.i6;
                        pg0 f0 = nwb.f0(nwb.w0(i12, iwbVar), 1, -1);
                        hxb M = lxb.M(i12);
                        imageView.setBackground(f0);
                        lxb.j(imageView, f0, null, M, iwbVar);
                        int i13 = nwb.G6;
                        lxb.s(imageView, i13, iwbVar, PorterDuff.Mode.SRC_IN);
                        w7f.a(imageView);
                        j3.addView(imageView, k1f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        lf0 lf0Var2 = new lf0(context);
                        lf0Var2.setRoundRadius(bm.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            i2 = i11;
                            la5Var = la5Var2;
                            lf0Var2.q(ws5.p(q6d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            i2 = i11;
                            la5Var = la5Var2;
                        }
                        j3.addView(lf0Var2, k1f.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        j3.addView(linearLayout2, k1f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(bm.o());
                        lxb.X(textView, i13, iwbVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout2.addView(textView, k1f.o(-1, -2));
                        textView.setText(kh6.M0(2131742751, null));
                        if (TextUtils.isEmpty(K0)) {
                            i3 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            lxb.X(textView2, nwb.z6, iwbVar);
                            i3 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout2.addView(textView2, k1f.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: t95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i3;
                                uq7 uq7Var2 = uq7Var;
                                switch (b5) {
                                    case 0:
                                        ts1 ts1Var = uq7Var2.h1;
                                        if (1 < uq7Var2.i1.size() && 1 != ts1Var.getCurrentPosition()) {
                                            for (View view2 : ts1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    bm.w1(view2);
                                                }
                                            }
                                            ts1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        ts1 ts1Var2 = uq7Var2.h1;
                                        if (uq7Var2.i1.size() > 0 && ts1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : ts1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    bm.w1(view3);
                                                }
                                            }
                                            ts1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(i3);
                        LinearLayout F = ma5.F(context, kh6.M0(2131742615, null), iwbVar);
                        String C = ma5.C(((ka5) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i3);
                        if (list.size() > i3) {
                            Integer valueOf = Integer.valueOf(list.size() - i3);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i3] = valueOf;
                            V = kh6.V(null, null, 2131742480, objArr);
                        } else {
                            Object[] objArr2 = new Object[i3];
                            objArr2[0] = C;
                            V = kh6.V(null, null, 2131742481, objArr2);
                        }
                        F.addView(ma5.b(context, w, V, null, null, iwbVar), k1f.o(-1, -2));
                        linearLayout3.addView(F, k1f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = ma5.F(context, kh6.M0(2131742791, null), iwbVar);
                        for (ka5 ka5Var : list) {
                            if (ka5Var.b == null || ka5Var.d != null) {
                                str = null;
                                i4 = 2131742486;
                            } else {
                                i4 = 2131742737;
                                str = null;
                            }
                            F2.addView(ma5.b(context, kh6.M0(i4, str), kh6.V(str, str, 2131742481, ma5.C(ka5Var.a)), ma5.a(-ka5Var.e), ka5Var.d, iwbVar), k1f.o(-1, -2));
                        }
                        linearLayout3.addView(F2, k1f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        bl3 bl3Var = new bl3(context, (byte) 2);
                        bl3Var.setFillViewport(false);
                        bl3Var.addView(linearLayout3);
                        j2.addView(bl3Var, k1f.o(-1, -2));
                        tq7 tq7Var2 = new tq7(context);
                        tq7Var2.getContent().addView(j2, k1f.c(-2.0f, -1));
                        uq7Var.y0(tq7Var2);
                        LinearLayout j4 = op9.j(context, 1);
                        TextView v2 = ma5.v(context, null, 14, iwbVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new tg6(bm.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(kh6.V(null, null, 2131742703, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        lxb.X(v2, nwb.z6, iwbVar);
                        j4.addView(v2, k1f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
                        l61 l61Var = new l61(iwbVar, context, true);
                        l61Var.setRoundRadius(24);
                        l61Var.e();
                        l61Var.setText(kh6.M0(2131742727, null));
                        linearLayout4.addView(l61Var, k1f.m(1.0f, 0, 44, 0, 6, 0));
                        l61 i14 = kwb.i(24, iwbVar, context, true);
                        i14.setText(kh6.M0(z ? 2131742576 : 2131742752, null));
                        i14.setEnabled(false);
                        linearLayout4.addView(i14, k1f.m(1.0f, 0, 44, 6, 0, 0));
                        j4.addView(linearLayout4);
                        uq7Var.A0(j4);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final ma5 ma5Var3 = ma5Var;
                        final u95 u95Var = new u95(ia5Var, zArr2, i14, l61Var, ma5Var3, uq7Var, zArr, iwbVar);
                        i14.setOnClickListener(new View.OnClickListener() { // from class: v95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                u95 u95Var2 = u95Var;
                                switch (b7) {
                                    case 0:
                                        u95Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        u95Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        l61Var.setOnClickListener(new View.OnClickListener() { // from class: v95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                u95 u95Var2 = u95Var;
                                switch (b7) {
                                    case 0:
                                        u95Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        u95Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final ga5 ga5Var = new ga5(zArr, ia5Var, uq7Var, b5);
                        long j5 = i2;
                        la5 la5Var3 = la5Var;
                        long j6 = la5Var3.a;
                        if (j6 == 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j5, j6) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        ia5Var.r = new k75(uq7Var, (byte) 2);
                        final byte b7 = 0;
                        uq7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: w95
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                qb6 qb6Var3 = qb6Var2;
                                ia5 ia5Var2 = ia5Var;
                                ma5 ma5Var4 = ma5Var3;
                                Runnable runnable = ga5Var;
                                boolean[] zArr3 = zArr;
                                ga5 ga5Var2 = (ga5) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        bm.r(ga5Var2);
                                        ma5Var4.u(ia5Var2);
                                        if (qb6Var3 != null) {
                                            qb6Var3.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        bm.r(ga5Var2);
                                        ma5Var4.u(ia5Var2);
                                        if (qb6Var3 != null) {
                                            qb6Var3.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        uq7Var.show();
                        bm.g3(ga5Var, max);
                        h92 h92Var = new h92(zArr, ia5Var, zArr2, i14, z, D, v2, uq7Var, iwbVar);
                        WalletEngine2 walletEngine2 = ma5Var3.b.b;
                        if (!ia5Var.n && !ma5Var3.i(ia5Var) && ma5Var3.A(ia5Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(la5Var3, new rd(ma5Var3, ia5Var, h92Var, (byte) 23));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(la5Var3, new p((Object) ma5Var3, (Object) ia5Var, (Object) h92Var, (byte) 21));
                                break;
                            }
                        } else {
                            h92Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final ma5 ma5Var4 = c.D(i9).g;
                        try {
                            JSONObject jSONObject = new JSONObject(ia5Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            uq7 uq7Var2 = new uq7(context, iwbVar, new View[0]);
                            uq7Var2.z0(nwb.w0(nwb.a7, iwbVar));
                            LinearLayout linearLayout5 = new LinearLayout(context);
                            linearLayout5.setOrientation(1);
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setGravity(16);
                            ImageView k = bh4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            lxb.s(k, nwb.G6, iwbVar, PorterDuff.Mode.SRC_IN);
                            int i15 = nwb.i6;
                            pg0 f02 = nwb.f0(nwb.w0(i15, iwbVar), 1, -1);
                            hxb M2 = lxb.M(i15);
                            k.setBackground(f02);
                            lxb.j(k, f02, null, M2, iwbVar);
                            k.setContentDescription(kh6.M0(2131751999, null));
                            k.setOnClickListener(new tg3(ia5Var, uq7Var2, (byte) 25));
                            linearLayout6.addView(k, k1f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            lf0 lf0Var3 = new lf0(context);
                            lf0Var3.setRoundRadius(bm.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                qb6Var = qb6Var2;
                                lf0Var3.q(ws5.p(q6d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            } else {
                                qb6Var = qb6Var2;
                            }
                            linearLayout6.addView(lf0Var3, k1f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            TextView v3 = ma5.v(context, kh6.M0(2131742575, null), 18, iwbVar);
                            v3.setTypeface(bm.o());
                            v3.setGravity(3);
                            linearLayout7.addView(v3, k1f.o(-1, -2));
                            TextView v4 = ma5.v(context, bm.K0(tonconnectsession2.manifest.url, false), 14, iwbVar);
                            int i16 = nwb.z6;
                            lxb.X(v4, i16, iwbVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout7.addView(v4, k1f.o(-1, -2));
                            linearLayout6.addView(linearLayout7, k1f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout5.addView(linearLayout6, k1f.o(-1, 56));
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setOrientation(1);
                            linearLayout8.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
                            int M3 = bm.M(16.0f);
                            int i17 = nwb.d6;
                            ShapeDrawable b0 = nwb.b0(M3, nwb.w0(i17, iwbVar));
                            hxb M4 = lxb.M(i17);
                            linearLayout8.setBackground(b0);
                            lxb.j(linearLayout8, b0, M4, null, iwbVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i5 = 14;
                            } else {
                                M0 = kh6.M0(2131742767, null);
                                i5 = 16;
                            }
                            TextView v5 = ma5.v(context, M0, i5, iwbVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = ma5.v(context, kh6.M0(2131742574, null), 14, iwbVar);
                                v6.setGravity(3);
                                v6.setTypeface(bm.o());
                                lxb.X(v6, nwb.L6, iwbVar);
                                linearLayout8.addView(v6, k1f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i6 = -2;
                                i7 = -1;
                            } else {
                                LinearLayout linearLayout9 = new LinearLayout(context);
                                linearLayout9.setGravity(16);
                                TextView v7 = ma5.v(context, "!", 12, iwbVar);
                                v7.setTypeface(bm.o());
                                v7.setTextColor(-1);
                                int M5 = bm.M(8.0f);
                                int i18 = nwb.q7;
                                ShapeDrawable b02 = nwb.b0(M5, nwb.w0(i18, iwbVar));
                                hxb M6 = lxb.M(i18);
                                v7.setBackground(b02);
                                lxb.j(v7, b02, M6, null, iwbVar);
                                linearLayout9.addView(v7, k1f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = ma5.v(context, kh6.M0(2131742768, null), 14, iwbVar);
                                v8.setGravity(3);
                                v8.setTypeface(bm.o());
                                i6 = -2;
                                i7 = -1;
                                linearLayout9.addView(v8, k1f.o(-1, -2));
                                linearLayout8.addView(linearLayout9, k1f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout8.addView(v5, k1f.o(i7, i6));
                            if (equals2) {
                                v5.setOnClickListener(new n15(jSONObject, uq7Var2, iwbVar, (byte) 3));
                            }
                            bl3 bl3Var2 = new bl3(context, (byte) 1);
                            bl3Var2.addView(linearLayout8);
                            linearLayout5.addView(bl3Var2, k1f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            tq7 tq7Var3 = new tq7(context);
                            tq7Var3.getContent().addView(linearLayout5, k1f.c(-2.0f, -1));
                            uq7Var2.y0(tq7Var3);
                            LinearLayout j7 = op9.j(context, 1);
                            if (equals2) {
                                TextView v9 = ma5.v(context, kh6.M0(2131742593, null), 14, iwbVar);
                                v9.setGravity(3);
                                lxb.X(v9, i16, iwbVar);
                                j7.addView(v9, k1f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                            l61 l61Var2 = new l61(iwbVar, context, true);
                            l61Var2.setRoundRadius(24);
                            l61Var2.e();
                            l61Var2.setText(kh6.M0(2131752563, null));
                            l61 i19 = kwb.i(24, iwbVar, context, true);
                            i19.setText(kh6.M0(2131742576, null));
                            i19.setEnabled(false);
                            linearLayout10.addView(l61Var2, k1f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout10.addView(i19, k1f.m(1.0f, 0, 44, 6, 0, 0));
                            j7.addView(linearLayout10);
                            uq7Var2.A0(j7);
                            byte b8 = 1;
                            uq7Var2.x0 = new qu(ia5Var, b8);
                            ii4 ii4Var = new ii4((Object) bl3Var2, (Object) ia5Var, (Object) i19, (byte) 15);
                            bl3Var2.getViewTreeObserver().addOnScrollChangedListener(new od(ii4Var, b8));
                            final byte b9 = 0;
                            bl3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new x95(ii4Var, b9));
                            final y95 y95Var = new y95(i19, l61Var2, ma5Var4, ia5Var, uq7Var2, iwbVar, ii4Var);
                            i19.setOnClickListener(new View.OnClickListener() { // from class: z95
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    y95 y95Var2 = y95Var;
                                    switch (b10) {
                                        case 0:
                                            y95Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            y95Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            l61Var2.setOnClickListener(new View.OnClickListener() { // from class: z95
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    y95 y95Var2 = y95Var;
                                    switch (b102) {
                                        case 0:
                                            y95Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            y95Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final ga5 ga5Var2 = new ga5(zArr3, ia5Var, uq7Var2, b9);
                            ia5Var.r = new k75(uq7Var2, (byte) 2);
                            final byte b11 = 1;
                            final qb6 qb6Var3 = qb6Var;
                            uq7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: w95
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    qb6 qb6Var32 = qb6Var3;
                                    ia5 ia5Var2 = ia5Var;
                                    ma5 ma5Var42 = ma5Var4;
                                    Runnable runnable = ga5Var2;
                                    boolean[] zArr32 = zArr3;
                                    ga5 ga5Var22 = (ga5) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            bm.r(ga5Var22);
                                            ma5Var42.u(ia5Var2);
                                            if (qb6Var32 != null) {
                                                qb6Var32.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            bm.r(ga5Var22);
                                            ma5Var42.u(ia5Var2);
                                            if (qb6Var32 != null) {
                                                qb6Var32.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            uq7Var2.show();
                            bm.g3(ga5Var2, Math.max(0L, i11 - ma5Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            ma5Var4.u(ia5Var);
                            m41.c0(ma5.h("display signing data", e));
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
                xi7 xi7Var = (xi7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if (user2 != null) {
                    xi7Var.j4(user2, false, false);
                    xi7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i9, user.id, tL_error);
                break;
            case 2:
                xb6 xb6Var = (xb6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = xb6Var.a;
                xb6Var.h = -1;
                if (!xb6Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        xb6Var.c();
                        if (xb6Var.a()) {
                            xb6.d().g0(tL_error2, false);
                            break;
                        }
                    } else {
                        if (tonconnectpending != null && (tonconnectsession = tonconnectpending.session) != null && !tonconnectsession.closed && !tonconnectsession.closing && !tonconnectsession.pending && str5.equals(tonconnectsession.dapp_client_id)) {
                            ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
                            int size = arrayList.size();
                            while (true) {
                                if (i10 < size) {
                                    TL_wallet.tonConnectRequest tonconnectrequest = arrayList.get(i10);
                                    i10++;
                                    TL_wallet.tonConnectRequest tonconnectrequest2 = tonconnectrequest;
                                    if (str6.equals(tonconnectrequest2.trace_id)) {
                                        i8 = size;
                                        if (tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(xb6Var.b).getCurrentTime()) {
                                            if (xb6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                                xb6Var.c();
                                                ma5.q(xb6Var.a, xb6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new qb6(xb6Var, str7, (byte) 3));
                                                break;
                                            }
                                        }
                                    } else {
                                        i8 = size;
                                    }
                                    size = i8;
                                }
                            }
                        }
                        int i20 = this.b;
                        if (i20 < 10) {
                            md7 md7Var = new md7((Object) xb6Var, (Object) str5, (Object) str6, (Object) str7, i20, (byte) 20);
                            xb6Var.i = md7Var;
                            bm.g3(md7Var, 500L);
                            break;
                        } else {
                            xb6Var.c();
                            if (xb6Var.a()) {
                                m41.c0(kh6.M0(2131742498, null));
                                break;
                            }
                        }
                    }
                } else {
                    xb6Var.c();
                    break;
                }
                break;
            case 3:
                zkc zkcVar = (zkc) obj4;
                nk0 nk0Var = (nk0) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((de) obj5).dismiss();
                if (tL_error3 != null) {
                    zkcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            nk0Var.d(context2, new b43(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new k78(new dp1(zkcVar, context2, i9, b2)));
                            break;
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                            bm.f3(new l75(zkcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        mf4.g(e3, true);
                        zkcVar.a(null, e3.getMessage());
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
                        js8.u(frameLayout, vy0Var.H0, tL_error4, false);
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
                        int currentDatacenterId = ConnectionsManager.getInstance(i9).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i9).isTestBackend();
                        StringBuilder o = lu2.o("wear-auth: sending /token account=", i9, " dcId=", currentDatacenterId, " isTest=");
                        o.append(isTestBackend);
                        mf4.b(o.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = s5d.a(ao2Var, queryParameter, currentDatacenterId, isTestBackend);
                            ae4 ae4Var = new ae4(applicationContext, j55.c);
                            String str8 = (String) ao2Var.e;
                            tfd tfdVar = ae4Var.i;
                            mee meeVar = new mee(tfdVar, str8, "/tg-wear-auth/token", a);
                            tfdVar.b.d(0, meeVar);
                            zpd.a(meeVar, dl5.f).addOnSuccessListener(new v7a(ao2Var, l61Var3, (byte) 27)).addOnFailureListener(new q5d(l61Var3, b3));
                            vy0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            mf4.g(e4, true);
                            new m41(vy0Var.E, vy0Var.H0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ s95(l61 l61Var, vy0 vy0Var, int i, View view, ao2 ao2Var) {
        this.c = l61Var;
        this.d = vy0Var;
        this.b = i;
        this.e = view;
        this.f = ao2Var;
    }

    public /* synthetic */ s95(xb6 xb6Var, String str, String str2, String str3, int i) {
        this.c = xb6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ s95(Context context, int i, c cVar, iwb iwbVar, qb6 qb6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = iwbVar;
        this.f = qb6Var;
    }

    public /* synthetic */ s95(LaunchActivity launchActivity, u11 u11Var, xi7 xi7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = u11Var;
        this.e = xi7Var;
        this.b = i;
        this.f = user;
    }
}
