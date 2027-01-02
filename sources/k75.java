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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class k75 implements qjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k75(bf bfVar, qjf qjfVar, m13 m13Var, Context context, int i) {
        this.d = bfVar;
        this.e = qjfVar;
        this.f = m13Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v32 */
    @Override // qjf
    public final void a(Object obj, Object obj2) {
        e85 e85Var;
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
        y1d y1dVar;
        e T;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 4;
        int i7 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        int i8 = 0;
        byte b4 = 1;
        switch (b) {
            case 0:
                Context context = (Context) obj6;
                c cVar = (c) obj5;
                ave aveVar = (ave) obj4;
                final g76 g76Var = (g76) obj3;
                final b85 b85Var = (b85) obj;
                String str2 = (String) obj2;
                if (b85Var != null) {
                    int i9 = b85Var.c;
                    y1d y1dVar2 = b85Var.a;
                    String str3 = b85Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.M1 || yda.v || yda.A || yhf.w0 != i7) {
                            cVar.g.u(b85Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c F = c.F(i7);
                        e85 e85Var2 = F.g;
                        d85 d85Var = b85Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final zl7 zl7Var = new zl7(context, aveVar, new View[0]);
                        zl7Var.A0(eve.u0(eve.U6, aveVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        vf0 vf0Var = new vf0(context);
                        vf0Var.setRoundRadius(pm.M(38.0f));
                        scd scdVar = y1dVar2.manifest.icon;
                        if (scdVar != null) {
                            e85Var = e85Var2;
                            i = i7;
                            z = equals;
                            vf0Var.q(vo5.p(k6g.c(scdVar)), "76_76", null, y1dVar2.manifest);
                        } else {
                            e85Var = e85Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(vf0Var, f2i.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = e85.v(context, md6.V(null, null, z ? 2131742541 : 2131742540, y1dVar2.manifest.name), 20, aveVar);
                        v.setTypeface(pm.o());
                        linearLayout2.addView(v, f2i.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String L0 = pm.L0(y1dVar2.manifest.url, false);
                        if (!TextUtils.isEmpty(L0)) {
                            linearLayout2.addView(e85.g(context, L0, aveVar), f2i.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        e0g e0gVar = new e0g(context, R.drawable.wallet_card_info, 24);
                        e0gVar.getCardHolderView().setMaxLines(2);
                        e0gVar.getCardHolderView().setSingleLine(false);
                        List<c85> list = d85Var.b;
                        long j = d85Var.c;
                        e0gVar.setCardHolder(y1g.g0(((c85) list.get(0)).a));
                        e0gVar.getBalanceView().setText(e85.j(j));
                        e0gVar.getUsdBalanceView().setText(F.s(j, false));
                        linearLayout2.addView(e0gVar, f2i.o(-1, -2));
                        final byte b5 = 0;
                        e0gVar.setCardOnClickListener(new View.OnClickListener() { // from class: l75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b6 = b5;
                                zl7 zl7Var2 = zl7Var;
                                switch (b6) {
                                    case 0:
                                        lr1 lr1Var = zl7Var2.k1;
                                        if (1 < zl7Var2.l1.size() && 1 != lr1Var.getCurrentPosition()) {
                                            for (View view2 : lr1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    pm.x1(view2);
                                                }
                                            }
                                            lr1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        lr1 lr1Var2 = zl7Var2.k1;
                                        if (zl7Var2.l1.size() > 0 && lr1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : lr1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    pm.x1(view3);
                                                }
                                            }
                                            lr1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        yl7 yl7Var = new yl7(context);
                        yl7Var.getContent().addView(linearLayout2, f2i.c(-2.0f, -1));
                        zl7Var.z0(yl7Var);
                        LinearLayout j2 = s98.j(context, 1);
                        LinearLayout j3 = s98.j(context, 0);
                        j2.addView(j3, f2i.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i10 = eve.c6;
                        km9 d0 = eve.d0(eve.u0(i10, aveVar), 1, -1);
                        bwe M = fwe.M(i10);
                        imageView.setBackground(d0);
                        fwe.j(imageView, d0, null, M, aveVar);
                        int i11 = eve.A6;
                        fwe.s(imageView, i11, aveVar, PorterDuff.Mode.SRC_IN);
                        bai.a(imageView);
                        j3.addView(imageView, f2i.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        vf0 vf0Var2 = new vf0(context);
                        vf0Var2.setRoundRadius(pm.M(22.0f));
                        scd scdVar2 = y1dVar2.manifest.icon;
                        if (scdVar2 != null) {
                            linearLayout = j2;
                            vf0Var2.q(vo5.p(k6g.c(scdVar2)), "44_44", null, y1dVar2.manifest);
                        } else {
                            linearLayout = j2;
                        }
                        j3.addView(vf0Var2, f2i.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        j3.addView(linearLayout3, f2i.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(pm.o());
                        fwe.X(textView, i11, aveVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, f2i.o(-1, -2));
                        textView.setText(md6.M0(2131742511, null));
                        if (TextUtils.isEmpty(L0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            fwe.X(textView2, eve.t6, aveVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, f2i.o(-1, -2));
                            textView2.setText(L0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: l75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b6 = i2;
                                zl7 zl7Var2 = zl7Var;
                                switch (b6) {
                                    case 0:
                                        lr1 lr1Var = zl7Var2.k1;
                                        if (1 < zl7Var2.l1.size() && 1 != lr1Var.getCurrentPosition()) {
                                            for (View view2 : lr1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    pm.x1(view2);
                                                }
                                            }
                                            lr1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        lr1 lr1Var2 = zl7Var2.k1;
                                        if (zl7Var2.l1.size() > 0 && lr1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : lr1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    pm.x1(view3);
                                                }
                                            }
                                            lr1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F2 = e85.F(context, md6.M0(2131742375, null), aveVar);
                        String C = e85.C(((c85) list.get(0)).a);
                        SpannableStringBuilder y = c.y(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = md6.V(null, null, 2131742236, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = md6.V(null, null, 2131742237, objArr2);
                        }
                        F2.addView(e85.b(context, y, V, null, null, aveVar), f2i.o(-1, -2));
                        linearLayout4.addView(F2, f2i.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F3 = e85.F(context, md6.M0(2131742552, null), aveVar);
                        for (c85 c85Var : list) {
                            if (c85Var.b == null || c85Var.d != null) {
                                str = null;
                                i3 = 2131742242;
                            } else {
                                i3 = 2131742497;
                                str = null;
                            }
                            F3.addView(e85.b(context, md6.M0(i3, str), md6.V(str, str, 2131742237, e85.C(c85Var.a)), e85.a(-c85Var.e), c85Var.d, aveVar), f2i.o(-1, -2));
                        }
                        linearLayout4.addView(F3, f2i.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        gj3 gj3Var = new gj3(context, (byte) 2);
                        gj3Var.setFillViewport(false);
                        gj3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(gj3Var, f2i.o(-1, -2));
                        yl7 yl7Var2 = new yl7(context);
                        yl7Var2.getContent().addView(linearLayout5, f2i.c(-2.0f, -1));
                        zl7Var.z0(yl7Var2);
                        LinearLayout j4 = s98.j(context, 1);
                        TextView v2 = e85.v(context, null, 14, aveVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new hc6(pm.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(md6.V(null, null, 2131742463, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        fwe.X(v2, eve.t6, aveVar);
                        j4.addView(v2, f2i.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(16.0f));
                        e61 e61Var = new e61(aveVar, context, true);
                        e61Var.setRoundRadius(24);
                        e61Var.e();
                        e61Var.setText(md6.M0(2131742487, null));
                        linearLayout6.addView(e61Var, f2i.m(1.0f, 0, 44, 0, 6, 0));
                        e61 g = dja.g(24, aveVar, context, true);
                        g.setText(md6.M0(z ? 2131742335 : 2131742512, null));
                        g.setEnabled(false);
                        linearLayout6.addView(g, f2i.m(1.0f, 0, 44, 6, 0, 0));
                        j4.addView(linearLayout6);
                        zl7Var.B0(j4);
                        final byte b6 = 1;
                        final byte b7 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final e85 e85Var3 = e85Var;
                        final m75 m75Var = new m75(b85Var, zArr2, g, e61Var, e85Var3, zl7Var, zArr, aveVar);
                        g.setOnClickListener(new View.OnClickListener() { // from class: n75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b8 = b7;
                                m75 m75Var2 = m75Var;
                                switch (b8) {
                                    case 0:
                                        m75Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        m75Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        e61Var.setOnClickListener(new View.OnClickListener() { // from class: n75
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b8 = b6;
                                m75 m75Var2 = m75Var;
                                switch (b8) {
                                    case 0:
                                        m75Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        m75Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final z75 z75Var = new z75(zArr, b85Var, zl7Var, b6);
                        long j5 = i9;
                        long j6 = d85Var.a;
                        if (j6 == 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j5, j6) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        b85Var.r = new c55(zl7Var, (byte) 4);
                        final byte b8 = 0;
                        zl7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o75
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b9 = b8;
                                g76 g76Var2 = g76Var;
                                b85 b85Var2 = b85Var;
                                e85 e85Var4 = e85Var3;
                                Runnable runnable = z75Var;
                                boolean[] zArr3 = zArr;
                                z75 z75Var2 = (z75) runnable;
                                switch (b9) {
                                    case 0:
                                        zArr3[0] = true;
                                        pm.r(z75Var2);
                                        e85Var4.u(b85Var2);
                                        if (g76Var2 != null) {
                                            g76Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        pm.r(z75Var2);
                                        e85Var4.u(b85Var2);
                                        if (g76Var2 != null) {
                                            g76Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        zl7Var.show();
                        pm.i3(z75Var, max);
                        c72 c72Var = new c72(zArr, b85Var, zArr2, g, z, F, v2, zl7Var, aveVar);
                        WalletEngine2 walletEngine2 = e85Var3.b.b;
                        if (!b85Var.n && !e85Var3.i(b85Var) && e85Var3.A(b85Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(d85Var, new ec7(e85Var3, b85Var, c72Var, (byte) 25));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(d85Var, new p((Object) e85Var3, (Object) b85Var, (Object) c72Var, (byte) 21));
                                break;
                            }
                        } else {
                            c72Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final e85 e85Var4 = c.F(i7).g;
                        try {
                            JSONObject c = y8i.c(b85Var.k);
                            boolean equals2 = "text".equals(c.optString(TeXSymbolParser.TYPE_ATTR));
                            zl7 zl7Var2 = new zl7(context, aveVar, new View[0]);
                            zl7Var2.A0(eve.u0(eve.U6, aveVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView m = vd4.m(context, R.drawable.ic_ab_close);
                            m.setScaleType(ImageView.ScaleType.CENTER);
                            fwe.s(m, eve.A6, aveVar, PorterDuff.Mode.SRC_IN);
                            int i12 = eve.c6;
                            km9 d02 = eve.d0(eve.u0(i12, aveVar), 1, -1);
                            bwe M2 = fwe.M(i12);
                            m.setBackground(d02);
                            fwe.j(m, d02, null, M2, aveVar);
                            m.setContentDescription(md6.M0(2131751964, null));
                            m.setOnClickListener(new sf3(b85Var, zl7Var2, (byte) 24));
                            linearLayout8.addView(m, f2i.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            vf0 vf0Var3 = new vf0(context);
                            vf0Var3.setRoundRadius(pm.M(22.0f));
                            scd scdVar3 = y1dVar2.manifest.icon;
                            if (scdVar3 != null) {
                                vf0Var3.q(vo5.p(k6g.c(scdVar3)), "44_44", null, y1dVar2.manifest);
                            }
                            linearLayout8.addView(vf0Var3, f2i.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = e85.v(context, md6.M0(2131742334, null), 18, aveVar);
                            v3.setTypeface(pm.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, f2i.o(-1, -2));
                            TextView v4 = e85.v(context, pm.L0(y1dVar2.manifest.url, false), 14, aveVar);
                            int i13 = eve.t6;
                            fwe.X(v4, i13, aveVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, f2i.o(-1, -2));
                            linearLayout8.addView(linearLayout9, f2i.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, f2i.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(pm.M(20.0f), pm.M(16.0f), pm.M(20.0f), pm.M(16.0f));
                            int M3 = pm.M(16.0f);
                            int i14 = eve.X5;
                            ShapeDrawable Z = eve.Z(M3, eve.u0(i14, aveVar));
                            bwe M4 = fwe.M(i14);
                            linearLayout10.setBackground(Z);
                            fwe.j(linearLayout10, Z, M4, null, aveVar);
                            if (equals2) {
                                M0 = c.optString("text");
                                i4 = 14;
                            } else {
                                M0 = md6.M0(2131742528, null);
                                i4 = 16;
                            }
                            TextView v5 = e85.v(context, M0, i4, aveVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = e85.v(context, md6.M0(2131742333, null), 14, aveVar);
                                v6.setGravity(3);
                                v6.setTypeface(pm.o());
                                fwe.X(v6, eve.F6, aveVar);
                                linearLayout10.addView(v6, f2i.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -2;
                                i6 = -1;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = e85.v(context, "!", 12, aveVar);
                                v7.setTypeface(pm.o());
                                v7.setTextColor(-1);
                                int M5 = pm.M(8.0f);
                                int i15 = eve.k7;
                                ShapeDrawable Z2 = eve.Z(M5, eve.u0(i15, aveVar));
                                bwe M6 = fwe.M(i15);
                                v7.setBackground(Z2);
                                fwe.j(v7, Z2, M6, null, aveVar);
                                linearLayout11.addView(v7, f2i.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = e85.v(context, md6.M0(2131742529, null), 14, aveVar);
                                v8.setGravity(3);
                                v8.setTypeface(pm.o());
                                i5 = -2;
                                i6 = -1;
                                linearLayout11.addView(v8, f2i.o(-1, -2));
                                linearLayout10.addView(linearLayout11, f2i.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, f2i.o(i6, i5));
                            if (equals2) {
                                v5.setOnClickListener(new zy4(c, zl7Var2, aveVar, (byte) 3));
                            }
                            gj3 gj3Var2 = new gj3(context, (byte) 1);
                            gj3Var2.addView(linearLayout10);
                            linearLayout7.addView(gj3Var2, f2i.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            yl7 yl7Var3 = new yl7(context);
                            yl7Var3.getContent().addView(linearLayout7, f2i.c(-2.0f, -1));
                            zl7Var2.z0(yl7Var3);
                            LinearLayout j7 = s98.j(context, 1);
                            if (equals2) {
                                TextView v9 = e85.v(context, md6.M0(2131742352, null), 14, aveVar);
                                v9.setGravity(3);
                                fwe.X(v9, i13, aveVar);
                                j7.addView(v9, f2i.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                            e61 e61Var2 = new e61(aveVar, context, true);
                            e61Var2.setRoundRadius(24);
                            e61Var2.e();
                            e61Var2.setText(md6.M0(2131752532, null));
                            e61 g2 = dja.g(24, aveVar, context, true);
                            g2.setText(md6.M0(2131742335, null));
                            g2.setEnabled(false);
                            linearLayout12.addView(e61Var2, f2i.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(g2, f2i.m(1.0f, 0, 44, 6, 0, 0));
                            j7.addView(linearLayout12);
                            zl7Var2.B0(j7);
                            byte b9 = 1;
                            zl7Var2.A0 = new dv(b85Var, b9);
                            pf4 pf4Var = new pf4((Object) gj3Var2, (Object) b85Var, (Object) g2, (byte) 17);
                            gj3Var2.getViewTreeObserver().addOnScrollChangedListener(new ne(pf4Var, b9));
                            final byte b10 = 0;
                            gj3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new p75(pf4Var, b10));
                            final q75 q75Var = new q75(g2, e61Var2, e85Var4, b85Var, zl7Var2, aveVar, pf4Var);
                            g2.setOnClickListener(new View.OnClickListener() { // from class: r75
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b11 = b10;
                                    q75 q75Var2 = q75Var;
                                    switch (b11) {
                                        case 0:
                                            q75Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            q75Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b11 = 1;
                            e61Var2.setOnClickListener(new View.OnClickListener() { // from class: r75
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b112 = b11;
                                    q75 q75Var2 = q75Var;
                                    switch (b112) {
                                        case 0:
                                            q75Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            q75Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final z75 z75Var2 = new z75(zArr3, b85Var, zl7Var2, b10);
                            b85Var.r = new c55(zl7Var2, (byte) 4);
                            final byte b12 = 1;
                            zl7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o75
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b92 = b12;
                                    g76 g76Var2 = g76Var;
                                    b85 b85Var2 = b85Var;
                                    e85 e85Var42 = e85Var4;
                                    Runnable runnable = z75Var2;
                                    boolean[] zArr32 = zArr3;
                                    z75 z75Var22 = (z75) runnable;
                                    switch (b92) {
                                        case 0:
                                            zArr32[0] = true;
                                            pm.r(z75Var22);
                                            e85Var42.u(b85Var2);
                                            if (g76Var2 != null) {
                                                g76Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            pm.r(z75Var22);
                                            e85Var42.u(b85Var2);
                                            if (g76Var2 != null) {
                                                g76Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            zl7Var2.show();
                            pm.i3(z75Var2, Math.max(0L, i9 - e85Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            e85Var4.u(b85Var);
                            d41.d0(e85.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    d41.d0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                o11 o11Var = (o11) obj5;
                rd7 rd7Var = (rd7) obj4;
                w8d w8dVar = (w8d) obj3;
                w8d w8dVar2 = (w8d) obj;
                bvb bvbVar = (bvb) obj2;
                String str4 = LaunchActivity.I1;
                if (o11Var != null) {
                    o11Var.b();
                }
                if (w8dVar2 != null) {
                    rd7Var.n4(w8dVar2, false, false);
                    rd7Var.i3(w8dVar2, 0, true, null);
                }
                launchActivity.n0(i7, w8dVar.id, bvbVar);
                break;
            case 2:
                m76 m76Var = (m76) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                kvd kvdVar = (kvd) obj;
                bvb bvbVar2 = (bvb) obj2;
                LaunchActivity launchActivity2 = m76Var.a;
                m76Var.h = -1;
                if (!m76Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (bvbVar2 != null) {
                        m76Var.c();
                        if (m76Var.a()) {
                            m76.d().f0(bvbVar2, false);
                            break;
                        }
                    } else {
                        if (kvdVar != null && (y1dVar = kvdVar.session) != null && !y1dVar.closed && !y1dVar.closing && !y1dVar.pending && str5.equals(y1dVar.dapp_client_id)) {
                            ArrayList<x1d> arrayList = kvdVar.requests;
                            int size = arrayList.size();
                            while (true) {
                                if (i8 < size) {
                                    x1d x1dVar = arrayList.get(i8);
                                    i8++;
                                    x1d x1dVar2 = x1dVar;
                                    if (str6.equals(x1dVar2.trace_id) && x1dVar2.session_id == kvdVar.session.id && x1dVar2.expires > ConnectionsManager.getInstance(m76Var.b).getCurrentTime()) {
                                        if (m76Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                            m76Var.c();
                                            e85.q(m76Var.a, m76Var.b, x1dVar2.session_id, x1dVar2.msg_id, T.getResourceProvider(), new g76(m76Var, str7, (byte) 1));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i16 = this.b;
                        if (i16 < 10) {
                            h87 h87Var = new h87((Object) m76Var, (Object) str5, (Object) str6, (Object) str7, i16, (byte) 20);
                            m76Var.j = h87Var;
                            pm.i3(h87Var, 500L);
                            break;
                        } else {
                            m76Var.c();
                            if (m76Var.a()) {
                                d41.d0(md6.M0(2131742254, null));
                                break;
                            }
                        }
                    }
                } else {
                    m76Var.c();
                    break;
                }
                break;
            case 3:
                qjf qjfVar = (qjf) obj4;
                m13 m13Var = (m13) obj3;
                Context context2 = (Context) obj6;
                med medVar = (med) obj;
                bvb bvbVar3 = (bvb) obj2;
                ((bf) obj5).dismiss();
                if (bvbVar3 != null) {
                    qjfVar.a(null, bvbVar3.text);
                    break;
                } else {
                    try {
                        try {
                            m13Var.b(context2, new y03(new JSONObject(medVar.options.data).getJSONObject("publicKey").toString()), new z28(new co1(qjfVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                            pm.h3(new d55(qjfVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        xc4.g(e3, true);
                        qjfVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                e61 e61Var3 = (e61) obj6;
                ny0 ny0Var = (ny0) obj5;
                View view = (View) obj4;
                ll2 ll2Var = (ll2) obj3;
                s8d s8dVar = (s8d) obj;
                bvb bvbVar4 = (bvb) obj2;
                e61Var3.setLoading(false);
                if (!(s8dVar instanceof t8d)) {
                    FrameLayout frameLayout = ny0Var.H;
                    if (bvbVar4 != null) {
                        qm8.v(frameLayout, ny0Var.K0, bvbVar4, false);
                        break;
                    } else {
                        new d41(frameLayout, ny0Var.K0).g0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((t8d) s8dVar).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new d41(ny0Var.H, ny0Var.K0).g0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder p = sr2.p("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        p.append(isTestBackend);
                        xc4.b(p.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = o5g.a(ll2Var, queryParameter, currentDatacenterId, isTestBackend);
                            mb4 mb4Var = new mb4(applicationContext, c35.c);
                            String str8 = (String) ll2Var.e;
                            nfg nfgVar = mb4Var.i;
                            vdh vdhVar = new vdh(nfgVar, str8, "/tg-wear-auth/token", a);
                            nfgVar.b.d(0, vdhVar);
                            spg.a(vdhVar, hjh.f).addOnSuccessListener(new ttf(ll2Var, e61Var3, b3)).addOnFailureListener(new m5g(e61Var3, b4));
                            ny0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            xc4.g(e4, true);
                            new d41(ny0Var.H, ny0Var.K0).g0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ k75(e61 e61Var, ny0 ny0Var, int i, View view, ll2 ll2Var) {
        this.c = e61Var;
        this.d = ny0Var;
        this.b = i;
        this.e = view;
        this.f = ll2Var;
    }

    public /* synthetic */ k75(m76 m76Var, String str, String str2, String str3, int i) {
        this.c = m76Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ k75(Context context, int i, c cVar, ave aveVar, g76 g76Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = aveVar;
        this.f = g76Var;
    }

    public /* synthetic */ k75(LaunchActivity launchActivity, o11 o11Var, rd7 rd7Var, int i, w8d w8dVar) {
        this.c = launchActivity;
        this.d = o11Var;
        this.e = rd7Var;
        this.b = i;
        this.f = w8dVar;
    }
}
