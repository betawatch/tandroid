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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ua5 implements vpc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ua5(de deVar, vpc vpcVar, x43 x43Var, Context context, int i) {
        this.d = deVar;
        this.e = vpcVar;
        this.f = x43Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v42 */
    @Override // vpc
    public final void a(Object obj, Object obj2) {
        pb5 pb5Var;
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
                k0c k0cVar = (k0c) obj4;
                final cd6 cd6Var = (cd6) obj3;
                final lb5 lb5Var = (lb5) obj;
                String str2 = (String) obj2;
                if (lb5Var != null) {
                    int i9 = lb5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = lb5Var.a;
                    String str3 = lb5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.K1 || hqa.v || hqa.A || znc.t0 != i7) {
                            cVar.g.u(lb5Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c F = c.F(i7);
                        pb5 pb5Var2 = F.g;
                        ob5 ob5Var = lb5Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final ls7 ls7Var = new ls7(context, k0cVar, new View[0]);
                        ls7Var.A0(p0c.u0(p0c.U6, k0cVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        mf0 mf0Var = new mf0(context);
                        mf0Var.setRoundRadius(bm.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            pb5Var = pb5Var2;
                            i = i7;
                            z = equals;
                            mf0Var.q(gu5.p(vbd.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            pb5Var = pb5Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(mf0Var, o6f.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = pb5.v(context, wi6.V(null, null, z ? 2131742668 : 2131742667, tonconnectsession2.manifest.name), 20, k0cVar);
                        v.setTypeface(bm.o());
                        linearLayout2.addView(v, o6f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String L0 = bm.L0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(L0)) {
                            linearLayout2.addView(pb5.g(context, L0, k0cVar), o6f.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        f5d f5dVar = new f5d(context, R.drawable.wallet_card_info, 24);
                        f5dVar.getCardHolderView().setMaxLines(2);
                        f5dVar.getCardHolderView().setSingleLine(false);
                        List<nb5> list = ob5Var.b;
                        long j = ob5Var.c;
                        f5dVar.setCardHolder(b7d.a0(((nb5) list.get(0)).a));
                        f5dVar.getBalanceView().setText(pb5.j(j));
                        f5dVar.getUsdBalanceView().setText(F.s(j, false));
                        linearLayout2.addView(f5dVar, o6f.o(-1, -2));
                        final byte b4 = 0;
                        f5dVar.setCardOnClickListener(new View.OnClickListener() { // from class: va5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                ls7 ls7Var2 = ls7Var;
                                switch (b5) {
                                    case 0:
                                        ks1 ks1Var = ls7Var2.h1;
                                        if (1 < ls7Var2.i1.size() && 1 != ks1Var.getCurrentPosition()) {
                                            for (View view2 : ks1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    bm.x1(view2);
                                                }
                                            }
                                            ks1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        ks1 ks1Var2 = ls7Var2.h1;
                                        if (ls7Var2.i1.size() > 0 && ks1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : ks1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    bm.x1(view3);
                                                }
                                            }
                                            ks1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ks7 ks7Var = new ks7(context);
                        ks7Var.getContent().addView(linearLayout2, o6f.c(-2.0f, -1));
                        ls7Var.z0(ks7Var);
                        LinearLayout i10 = nu9.i(context, 1);
                        LinearLayout i11 = nu9.i(context, 0);
                        i10.addView(i11, o6f.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = p0c.c6;
                        tx9 d0 = p0c.d0(p0c.u0(i12, k0cVar), 1, -1);
                        n1c M = r1c.M(i12);
                        imageView.setBackground(d0);
                        r1c.j(imageView, d0, null, M, k0cVar);
                        int i13 = p0c.A6;
                        r1c.s(imageView, i13, k0cVar, PorterDuff.Mode.SRC_IN);
                        cdf.a(imageView);
                        i11.addView(imageView, o6f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        mf0 mf0Var2 = new mf0(context);
                        mf0Var2.setRoundRadius(bm.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = i10;
                            mf0Var2.q(gu5.p(vbd.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = i10;
                        }
                        i11.addView(mf0Var2, o6f.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        i11.addView(linearLayout3, o6f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(bm.o());
                        r1c.X(textView, i13, k0cVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, o6f.o(-1, -2));
                        textView.setText(wi6.M0(2131742638, null));
                        if (TextUtils.isEmpty(L0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            r1c.X(textView2, p0c.t6, k0cVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, o6f.o(-1, -2));
                            textView2.setText(L0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: va5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                ls7 ls7Var2 = ls7Var;
                                switch (b5) {
                                    case 0:
                                        ks1 ks1Var = ls7Var2.h1;
                                        if (1 < ls7Var2.i1.size() && 1 != ks1Var.getCurrentPosition()) {
                                            for (View view2 : ks1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    bm.x1(view2);
                                                }
                                            }
                                            ks1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        ks1 ks1Var2 = ls7Var2.h1;
                                        if (ls7Var2.i1.size() > 0 && ks1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : ks1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    bm.x1(view3);
                                                }
                                            }
                                            ks1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F2 = pb5.F(context, wi6.M0(2131742502, null), k0cVar);
                        String C = pb5.C(((nb5) list.get(0)).a);
                        SpannableStringBuilder y = c.y(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = wi6.V(null, null, 2131742363, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = wi6.V(null, null, 2131742364, objArr2);
                        }
                        F2.addView(pb5.b(context, y, V, null, null, k0cVar), o6f.o(-1, -2));
                        linearLayout4.addView(F2, o6f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F3 = pb5.F(context, wi6.M0(2131742679, null), k0cVar);
                        for (nb5 nb5Var : list) {
                            if (nb5Var.b == null || nb5Var.d != null) {
                                str = null;
                                i3 = 2131742369;
                            } else {
                                i3 = 2131742624;
                                str = null;
                            }
                            F3.addView(pb5.b(context, wi6.M0(i3, str), wi6.V(str, str, 2131742364, pb5.C(nb5Var.a)), pb5.a(-nb5Var.e), nb5Var.d, k0cVar), o6f.o(-1, -2));
                        }
                        linearLayout4.addView(F3, o6f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        nl3 nl3Var = new nl3(context, (byte) 2);
                        nl3Var.setFillViewport(false);
                        nl3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(nl3Var, o6f.o(-1, -2));
                        ks7 ks7Var2 = new ks7(context);
                        ks7Var2.getContent().addView(linearLayout5, o6f.c(-2.0f, -1));
                        ls7Var.z0(ks7Var2);
                        LinearLayout i14 = nu9.i(context, 1);
                        TextView v2 = pb5.v(context, null, 14, k0cVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new fi6(bm.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(wi6.V(null, null, 2131742590, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        r1c.X(v2, p0c.t6, k0cVar);
                        i14.addView(v2, o6f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
                        l61 l61Var = new l61(k0cVar, context, true);
                        l61Var.setRoundRadius(24);
                        l61Var.e();
                        l61Var.setText(wi6.M0(2131742614, null));
                        linearLayout6.addView(l61Var, o6f.m(1.0f, 0, 44, 0, 6, 0));
                        l61 i15 = m0c.i(24, k0cVar, context, true);
                        i15.setText(wi6.M0(z ? 2131742462 : 2131742639, null));
                        i15.setEnabled(false);
                        linearLayout6.addView(i15, o6f.m(1.0f, 0, 44, 6, 0, 0));
                        i14.addView(linearLayout6);
                        ls7Var.B0(i14);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final wa5 wa5Var = new wa5(lb5Var, zArr2, i15, l61Var, pb5Var, ls7Var, zArr, k0cVar);
                        i15.setOnClickListener(new View.OnClickListener() { // from class: xa5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                wa5 wa5Var2 = wa5Var;
                                switch (b7) {
                                    case 0:
                                        wa5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        wa5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        l61Var.setOnClickListener(new View.OnClickListener() { // from class: xa5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                wa5 wa5Var2 = wa5Var;
                                switch (b7) {
                                    case 0:
                                        wa5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        wa5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final jb5 jb5Var = new jb5(zArr, lb5Var, ls7Var, b5);
                        long j2 = i9;
                        long j3 = ob5Var.a;
                        if (j3 == 0) {
                            j3 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        lb5Var.r = new ya5(ls7Var, (byte) 0);
                        final byte b7 = 0;
                        final pb5 pb5Var3 = pb5Var;
                        ls7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: za5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                cd6 cd6Var2 = cd6Var;
                                lb5 lb5Var2 = lb5Var;
                                pb5 pb5Var4 = pb5Var3;
                                Runnable runnable = jb5Var;
                                boolean[] zArr3 = zArr;
                                jb5 jb5Var2 = (jb5) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        bm.r(jb5Var2);
                                        pb5Var4.u(lb5Var2);
                                        if (cd6Var2 != null) {
                                            cd6Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        bm.r(jb5Var2);
                                        pb5Var4.u(lb5Var2);
                                        if (cd6Var2 != null) {
                                            cd6Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ls7Var.show();
                        bm.h3(jb5Var, max);
                        a92 a92Var = new a92(zArr, lb5Var, zArr2, i15, z, F, v2, ls7Var, k0cVar);
                        WalletEngine2 walletEngine2 = pb5Var3.b.b;
                        if (!lb5Var.n && !pb5Var3.i(lb5Var) && pb5Var3.A(lb5Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(ob5Var, new rd(pb5Var3, lb5Var, a92Var, (byte) 23));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(ob5Var, new p((Object) pb5Var3, (Object) lb5Var, (Object) a92Var, (byte) 21));
                                break;
                            }
                        } else {
                            a92Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final pb5 pb5Var4 = c.F(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(lb5Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            ls7 ls7Var2 = new ls7(context, k0cVar, new View[0]);
                            ls7Var2.A0(p0c.u0(p0c.U6, k0cVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = ho4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            r1c.s(k, p0c.A6, k0cVar, PorterDuff.Mode.SRC_IN);
                            int i16 = p0c.c6;
                            tx9 d02 = p0c.d0(p0c.u0(i16, k0cVar), 1, -1);
                            n1c M2 = r1c.M(i16);
                            k.setBackground(d02);
                            r1c.j(k, d02, null, M2, k0cVar);
                            k.setContentDescription(wi6.M0(2131751997, null));
                            k.setOnClickListener(new bh3(lb5Var, ls7Var2, (byte) 25));
                            linearLayout8.addView(k, o6f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            mf0 mf0Var3 = new mf0(context);
                            mf0Var3.setRoundRadius(bm.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                mf0Var3.q(gu5.p(vbd.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(mf0Var3, o6f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = pb5.v(context, wi6.M0(2131742461, null), 18, k0cVar);
                            v3.setTypeface(bm.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, o6f.o(-1, -2));
                            TextView v4 = pb5.v(context, bm.L0(tonconnectsession2.manifest.url, false), 14, k0cVar);
                            int i17 = p0c.t6;
                            r1c.X(v4, i17, k0cVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, o6f.o(-1, -2));
                            linearLayout8.addView(linearLayout9, o6f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, o6f.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
                            int M3 = bm.M(16.0f);
                            int i18 = p0c.X5;
                            ShapeDrawable Z = p0c.Z(M3, p0c.u0(i18, k0cVar));
                            n1c M4 = r1c.M(i18);
                            linearLayout10.setBackground(Z);
                            r1c.j(linearLayout10, Z, M4, null, k0cVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = wi6.M0(2131742655, null);
                                i4 = 16;
                            }
                            TextView v5 = pb5.v(context, M0, i4, k0cVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = pb5.v(context, wi6.M0(2131742460, null), 14, k0cVar);
                                v6.setGravity(3);
                                v6.setTypeface(bm.o());
                                r1c.X(v6, p0c.F6, k0cVar);
                                linearLayout10.addView(v6, o6f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = pb5.v(context, "!", 12, k0cVar);
                                v7.setTypeface(bm.o());
                                v7.setTextColor(-1);
                                int M5 = bm.M(8.0f);
                                int i19 = p0c.k7;
                                ShapeDrawable Z2 = p0c.Z(M5, p0c.u0(i19, k0cVar));
                                n1c M6 = r1c.M(i19);
                                v7.setBackground(Z2);
                                r1c.j(v7, Z2, M6, null, k0cVar);
                                linearLayout11.addView(v7, o6f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = pb5.v(context, wi6.M0(2131742656, null), 14, k0cVar);
                                v8.setGravity(3);
                                v8.setTypeface(bm.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, o6f.o(-1, -2));
                                linearLayout10.addView(linearLayout11, o6f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, o6f.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new p25(jSONObject, ls7Var2, k0cVar, (byte) 3));
                            }
                            nl3 nl3Var2 = new nl3(context, (byte) 1);
                            nl3Var2.addView(linearLayout10);
                            linearLayout7.addView(nl3Var2, o6f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            ks7 ks7Var3 = new ks7(context);
                            ks7Var3.getContent().addView(linearLayout7, o6f.c(-2.0f, -1));
                            ls7Var2.z0(ks7Var3);
                            LinearLayout i20 = nu9.i(context, 1);
                            if (equals2) {
                                TextView v9 = pb5.v(context, wi6.M0(2131742479, null), 14, k0cVar);
                                v9.setGravity(3);
                                r1c.X(v9, i17, k0cVar);
                                i20.addView(v9, o6f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                            l61 l61Var2 = new l61(k0cVar, context, true);
                            l61Var2.setRoundRadius(24);
                            l61Var2.e();
                            l61Var2.setText(wi6.M0(2131752564, null));
                            l61 i21 = m0c.i(24, k0cVar, context, true);
                            i21.setText(wi6.M0(2131742462, null));
                            i21.setEnabled(false);
                            linearLayout12.addView(l61Var2, o6f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i21, o6f.m(1.0f, 0, 44, 6, 0, 0));
                            i20.addView(linearLayout12);
                            ls7Var2.B0(i20);
                            byte b8 = 1;
                            ls7Var2.x0 = new qu(lb5Var, b8);
                            ui4 ui4Var = new ui4((Object) nl3Var2, (Object) lb5Var, (Object) i21, (byte) 16);
                            nl3Var2.getViewTreeObserver().addOnScrollChangedListener(new od(ui4Var, b8));
                            final byte b9 = 0;
                            nl3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new ab5(ui4Var, b9));
                            final bb5 bb5Var = new bb5(i21, l61Var2, pb5Var4, lb5Var, ls7Var2, k0cVar, ui4Var);
                            i21.setOnClickListener(new View.OnClickListener() { // from class: cb5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    bb5 bb5Var2 = bb5Var;
                                    switch (b10) {
                                        case 0:
                                            bb5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            bb5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            l61Var2.setOnClickListener(new View.OnClickListener() { // from class: cb5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    bb5 bb5Var2 = bb5Var;
                                    switch (b102) {
                                        case 0:
                                            bb5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            bb5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final jb5 jb5Var2 = new jb5(zArr3, lb5Var, ls7Var2, b9);
                            lb5Var.r = new ya5(ls7Var2, b9);
                            final byte b11 = 1;
                            ls7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: za5
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    cd6 cd6Var2 = cd6Var;
                                    lb5 lb5Var2 = lb5Var;
                                    pb5 pb5Var42 = pb5Var4;
                                    Runnable runnable = jb5Var2;
                                    boolean[] zArr32 = zArr3;
                                    jb5 jb5Var22 = (jb5) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            bm.r(jb5Var22);
                                            pb5Var42.u(lb5Var2);
                                            if (cd6Var2 != null) {
                                                cd6Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            bm.r(jb5Var22);
                                            pb5Var42.u(lb5Var2);
                                            if (cd6Var2 != null) {
                                                cd6Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            ls7Var2.show();
                            bm.h3(jb5Var2, Math.max(0L, i9 - pb5Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            pb5Var4.u(lb5Var);
                            j41.c0(pb5.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    j41.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                r11 r11Var = (r11) obj5;
                pk7 pk7Var = (pk7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.G1;
                if (r11Var != null) {
                    r11Var.b();
                }
                if (user2 != null) {
                    pk7Var.l4(user2, false, false);
                    pk7Var.h3(user2, 0, true, null);
                }
                launchActivity.n0(i7, user.id, tL_error);
                break;
            case 2:
                jd6 jd6Var = (jd6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = jd6Var.a;
                jd6Var.h = -1;
                if (!jd6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        jd6Var.c();
                        if (jd6Var.a()) {
                            jd6.d().g0(tL_error2, false);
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
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(jd6Var.b).getCurrentTime()) {
                                        if (jd6Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                            jd6Var.c();
                                            pb5.q(jd6Var.a, jd6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, T.getResourceProvider(), new cd6(jd6Var, str7, (byte) 1));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i22 = this.b;
                        if (i22 < 10) {
                            ef7 ef7Var = new ef7((Object) jd6Var, (Object) str5, (Object) str6, (Object) str7, i22, (byte) 20);
                            jd6Var.j = ef7Var;
                            bm.h3(ef7Var, 500L);
                            break;
                        } else {
                            jd6Var.c();
                            if (jd6Var.a()) {
                                j41.c0(wi6.M0(2131742381, null));
                                break;
                            }
                        }
                    }
                } else {
                    jd6Var.c();
                    break;
                }
                break;
            case 3:
                vpc vpcVar = (vpc) obj4;
                x43 x43Var = (x43) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((de) obj5).dismiss();
                if (tL_error3 != null) {
                    vpcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            x43Var.d(context2, new i43(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new w98(new vo1(vpcVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            bm.g3(new n85(vpcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        zf4.g(e3, true);
                        vpcVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                l61 l61Var3 = (l61) obj6;
                ry0 ry0Var = (ry0) obj5;
                View view = (View) obj4;
                ko2 ko2Var = (ko2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                l61Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = ry0Var.E;
                    if (tL_error4 != null) {
                        vu8.v(frameLayout, ry0Var.H0, tL_error4, false);
                        break;
                    } else {
                        new j41(frameLayout, ry0Var.H0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new j41(ry0Var.E, ry0Var.H0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder n = xu2.n("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        n.append(isTestBackend);
                        zf4.b(n.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = xad.a(ko2Var, queryParameter, currentDatacenterId, isTestBackend);
                            ne4 ne4Var = new ne4(applicationContext, m65.c);
                            String str8 = (String) ko2Var.e;
                            bld bldVar = ne4Var.i;
                            uje ujeVar = new uje(bldVar, str8, "/tg-wear-auth/token", a);
                            bldVar.b.d(0, ujeVar);
                            dvd.a(ujeVar, nm5.f).addOnSuccessListener(new vad(ko2Var, l61Var3)).addOnFailureListener(new uad(l61Var3, b3));
                            ry0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            zf4.g(e4, true);
                            new j41(ry0Var.E, ry0Var.H0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ ua5(l61 l61Var, ry0 ry0Var, int i, View view, ko2 ko2Var) {
        this.c = l61Var;
        this.d = ry0Var;
        this.b = i;
        this.e = view;
        this.f = ko2Var;
    }

    public /* synthetic */ ua5(jd6 jd6Var, String str, String str2, String str3, int i) {
        this.c = jd6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ ua5(Context context, int i, c cVar, k0c k0cVar, cd6 cd6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = k0cVar;
        this.f = cd6Var;
    }

    public /* synthetic */ ua5(LaunchActivity launchActivity, r11 r11Var, pk7 pk7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = r11Var;
        this.e = pk7Var;
        this.b = i;
        this.f = user;
    }
}
