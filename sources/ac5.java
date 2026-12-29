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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ac5 implements nbf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ac5(ze zeVar, nbf nbfVar, e43 e43Var, Context context, int i) {
        this.d = zeVar;
        this.e = nbfVar;
        this.f = e43Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v43 */
    @Override // nbf
    public final void a(Object obj, Object obj2) {
        rc5 rc5Var;
        uc5 uc5Var;
        int i;
        LinearLayout linearLayout;
        final int i2;
        CharSequence V;
        String str;
        int i3;
        String M0;
        int i4;
        int i5;
        int i6;
        lvc lvcVar;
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
                ule uleVar = (ule) obj4;
                final xc6 xc6Var = (xc6) obj3;
                final rc5 rc5Var2 = (rc5) obj;
                String str2 = (String) obj2;
                if (rc5Var2 != null) {
                    int i9 = rc5Var2.c;
                    lvc lvcVar2 = rc5Var2.a;
                    String str3 = rc5Var2.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.M1 || apa.v || apa.A || t9f.w0 != i7) {
                            cVar.g.u(rc5Var2);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c F = c.F(i7);
                        uc5 uc5Var2 = F.g;
                        tc5 tc5Var = rc5Var2.f;
                        boolean equals = "signMessage".equals(str3);
                        final ts7 ts7Var = new ts7(context, uleVar, new View[0]);
                        ts7Var.A0(yle.u0(yle.U6, uleVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        cg0 cg0Var = new cg0(context);
                        cg0Var.setRoundRadius(nm.M(38.0f));
                        z4d z4dVar = lvcVar2.manifest.icon;
                        if (z4dVar != null) {
                            rc5Var = rc5Var2;
                            uc5Var = uc5Var2;
                            i = i7;
                            cg0Var.q(au5.p(wyf.c(z4dVar)), "76_76", null, lvcVar2.manifest);
                        } else {
                            rc5Var = rc5Var2;
                            uc5Var = uc5Var2;
                            i = i7;
                        }
                        linearLayout2.addView(cg0Var, euh.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = uc5.v(context, fj6.V(null, null, equals ? 2131742605 : 2131742604, lvcVar2.manifest.name), 20, uleVar);
                        v.setTypeface(nm.o());
                        linearLayout2.addView(v, euh.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String L0 = nm.L0(lvcVar2.manifest.url, false);
                        if (!TextUtils.isEmpty(L0)) {
                            linearLayout2.addView(uc5.g(context, L0, uleVar), euh.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        isf isfVar = new isf(context, R.drawable.wallet_card_info, 24);
                        isfVar.getCardHolderView().setMaxLines(2);
                        isfVar.getCardHolderView().setSingleLine(false);
                        List<sc5> list = tc5Var.b;
                        long j = tc5Var.c;
                        isfVar.setCardHolder(euf.i0(((sc5) list.get(0)).a));
                        isfVar.getBalanceView().setText(uc5.j(j));
                        isfVar.getUsdBalanceView().setText(F.s(j, false));
                        linearLayout2.addView(isfVar, euh.o(-1, -2));
                        final byte b4 = 0;
                        isfVar.setCardOnClickListener(new View.OnClickListener() { // from class: bc5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                ts7 ts7Var2 = ts7Var;
                                switch (b5) {
                                    case 0:
                                        os1 os1Var = ts7Var2.k1;
                                        if (1 < ts7Var2.l1.size() && 1 != os1Var.getCurrentPosition()) {
                                            for (View view2 : os1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    nm.x1(view2);
                                                }
                                            }
                                            os1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        os1 os1Var2 = ts7Var2.k1;
                                        if (ts7Var2.l1.size() > 0 && os1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : os1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    nm.x1(view3);
                                                }
                                            }
                                            os1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ss7 ss7Var = new ss7(context);
                        ss7Var.getContent().addView(linearLayout2, euh.c(-2.0f, -1));
                        ts7Var.z0(ss7Var);
                        LinearLayout j2 = y69.j(context, 1);
                        LinearLayout j3 = y69.j(context, 0);
                        j2.addView(j3, euh.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i10 = yle.c6;
                        qw9 d0 = yle.d0(yle.u0(i10, uleVar), 1, -1);
                        wme M = ane.M(i10);
                        imageView.setBackground(d0);
                        ane.j(imageView, d0, null, M, uleVar);
                        int i11 = yle.A6;
                        ane.s(imageView, i11, uleVar, PorterDuff.Mode.SRC_IN);
                        u0i.a(imageView);
                        j3.addView(imageView, euh.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        cg0 cg0Var2 = new cg0(context);
                        cg0Var2.setRoundRadius(nm.M(22.0f));
                        z4d z4dVar2 = lvcVar2.manifest.icon;
                        if (z4dVar2 != null) {
                            linearLayout = j2;
                            cg0Var2.q(au5.p(wyf.c(z4dVar2)), "44_44", null, lvcVar2.manifest);
                        } else {
                            linearLayout = j2;
                        }
                        j3.addView(cg0Var2, euh.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        j3.addView(linearLayout3, euh.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(nm.o());
                        ane.X(textView, i11, uleVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, euh.o(-1, -2));
                        textView.setText(fj6.M0(2131742575, null));
                        if (TextUtils.isEmpty(L0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            ane.X(textView2, yle.t6, uleVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, euh.o(-1, -2));
                            textView2.setText(L0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: bc5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                ts7 ts7Var2 = ts7Var;
                                switch (b5) {
                                    case 0:
                                        os1 os1Var = ts7Var2.k1;
                                        if (1 < ts7Var2.l1.size() && 1 != os1Var.getCurrentPosition()) {
                                            for (View view2 : os1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    nm.x1(view2);
                                                }
                                            }
                                            os1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        os1 os1Var2 = ts7Var2.k1;
                                        if (ts7Var2.l1.size() > 0 && os1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : os1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    nm.x1(view3);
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
                        LinearLayout F2 = uc5.F(context, fj6.M0(2131742439, null), uleVar);
                        String C = uc5.C(((sc5) list.get(0)).a);
                        SpannableStringBuilder y = c.y(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = fj6.V(null, null, 2131742300, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = fj6.V(null, null, 2131742301, objArr2);
                        }
                        F2.addView(uc5.b(context, y, V, null, null, uleVar), euh.o(-1, -2));
                        linearLayout4.addView(F2, euh.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F3 = uc5.F(context, fj6.M0(2131742616, null), uleVar);
                        for (sc5 sc5Var : list) {
                            if (sc5Var.b == null || sc5Var.d != null) {
                                str = null;
                                i3 = 2131742306;
                            } else {
                                i3 = 2131742561;
                                str = null;
                            }
                            F3.addView(uc5.b(context, fj6.M0(i3, str), fj6.V(str, str, 2131742301, uc5.C(sc5Var.a)), uc5.a(-sc5Var.e), sc5Var.d, uleVar), euh.o(-1, -2));
                        }
                        linearLayout4.addView(F3, euh.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        cm3 cm3Var = new cm3(context, (byte) 2);
                        cm3Var.setFillViewport(false);
                        cm3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(cm3Var, euh.o(-1, -2));
                        ss7 ss7Var2 = new ss7(context);
                        ss7Var2.getContent().addView(linearLayout5, euh.c(-2.0f, -1));
                        ts7Var.z0(ss7Var2);
                        LinearLayout j4 = y69.j(context, 1);
                        TextView v2 = uc5.v(context, null, 14, uleVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new xh6(nm.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(fj6.V(null, null, 2131742527, spannableStringBuilder));
                        v2.setVisibility(equals ? 8 : 0);
                        ane.X(v2, yle.t6, uleVar);
                        j4.addView(v2, euh.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(16.0f));
                        w61 w61Var = new w61(uleVar, context, true);
                        w61Var.setRoundRadius(24);
                        w61Var.e();
                        w61Var.setText(fj6.M0(2131742551, null));
                        linearLayout6.addView(w61Var, euh.m(1.0f, 0, 44, 0, 6, 0));
                        w61 h = mob.h(24, uleVar, context, true);
                        h.setText(fj6.M0(equals ? 2131742399 : 2131742576, null));
                        h.setEnabled(false);
                        linearLayout6.addView(h, euh.m(1.0f, 0, 44, 6, 0, 0));
                        j4.addView(linearLayout6);
                        ts7Var.B0(j4);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final rc5 rc5Var3 = rc5Var;
                        final uc5 uc5Var3 = uc5Var;
                        final cc5 cc5Var = new cc5(rc5Var3, zArr2, h, w61Var, uc5Var3, ts7Var, zArr, uleVar);
                        h.setOnClickListener(new View.OnClickListener() { // from class: dc5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                cc5 cc5Var2 = cc5Var;
                                switch (b7) {
                                    case 0:
                                        cc5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        cc5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        w61Var.setOnClickListener(new View.OnClickListener() { // from class: dc5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                cc5 cc5Var2 = cc5Var;
                                switch (b7) {
                                    case 0:
                                        cc5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        cc5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final pc5 pc5Var = new pc5(zArr, rc5Var3, ts7Var, b5);
                        long j5 = i9;
                        long j6 = tc5Var.a;
                        if (j6 == 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j5, j6) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        rc5Var3.r = new s45(ts7Var, (byte) 8);
                        final byte b7 = 0;
                        ts7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ec5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                xc6 xc6Var2 = xc6Var;
                                rc5 rc5Var4 = rc5Var3;
                                uc5 uc5Var4 = uc5Var3;
                                Runnable runnable = pc5Var;
                                boolean[] zArr3 = zArr;
                                pc5 pc5Var2 = (pc5) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        nm.r(pc5Var2);
                                        uc5Var4.u(rc5Var4);
                                        if (xc6Var2 != null) {
                                            xc6Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        nm.r(pc5Var2);
                                        uc5Var4.u(rc5Var4);
                                        if (xc6Var2 != null) {
                                            xc6Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ts7Var.show();
                        nm.i3(pc5Var, max);
                        z82 z82Var = new z82(zArr, rc5Var3, zArr2, h, equals, F, v2, ts7Var, uleVar);
                        WalletEngine2 walletEngine2 = uc5Var3.b.b;
                        if (!rc5Var3.n && !uc5Var3.i(rc5Var3) && uc5Var3.A(rc5Var3) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(tc5Var, new xi7(uc5Var3, rc5Var3, z82Var, (byte) 25));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(tc5Var, new p((Object) uc5Var3, (Object) rc5Var3, (Object) z82Var, (byte) 21));
                                break;
                            }
                        } else {
                            z82Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final uc5 uc5Var4 = c.F(i7).g;
                        try {
                            JSONObject c = j0i.c(rc5Var2.k);
                            boolean equals2 = "text".equals(c.optString(TeXSymbolParser.TYPE_ATTR));
                            ts7 ts7Var2 = new ts7(context, uleVar, new View[0]);
                            ts7Var2.A0(yle.u0(yle.U6, uleVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView l = sh4.l(context, R.drawable.ic_ab_close);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            ane.s(l, yle.A6, uleVar, PorterDuff.Mode.SRC_IN);
                            int i12 = yle.c6;
                            qw9 d02 = yle.d0(yle.u0(i12, uleVar), 1, -1);
                            wme M2 = ane.M(i12);
                            l.setBackground(d02);
                            ane.j(l, d02, null, M2, uleVar);
                            l.setContentDescription(fj6.M0(2131751964, null));
                            l.setOnClickListener(new vh3(rc5Var2, ts7Var2, (byte) 25));
                            linearLayout8.addView(l, euh.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            cg0 cg0Var3 = new cg0(context);
                            cg0Var3.setRoundRadius(nm.M(22.0f));
                            z4d z4dVar3 = lvcVar2.manifest.icon;
                            if (z4dVar3 != null) {
                                cg0Var3.q(au5.p(wyf.c(z4dVar3)), "44_44", null, lvcVar2.manifest);
                            }
                            linearLayout8.addView(cg0Var3, euh.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = uc5.v(context, fj6.M0(2131742398, null), 18, uleVar);
                            v3.setTypeface(nm.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, euh.o(-1, -2));
                            TextView v4 = uc5.v(context, nm.L0(lvcVar2.manifest.url, false), 14, uleVar);
                            int i13 = yle.t6;
                            ane.X(v4, i13, uleVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, euh.o(-1, -2));
                            linearLayout8.addView(linearLayout9, euh.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, euh.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(nm.M(20.0f), nm.M(16.0f), nm.M(20.0f), nm.M(16.0f));
                            int M3 = nm.M(16.0f);
                            int i14 = yle.X5;
                            ShapeDrawable Z = yle.Z(M3, yle.u0(i14, uleVar));
                            wme M4 = ane.M(i14);
                            linearLayout10.setBackground(Z);
                            ane.j(linearLayout10, Z, M4, null, uleVar);
                            if (equals2) {
                                M0 = c.optString("text");
                                i4 = 14;
                            } else {
                                M0 = fj6.M0(2131742592, null);
                                i4 = 16;
                            }
                            TextView v5 = uc5.v(context, M0, i4, uleVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = uc5.v(context, fj6.M0(2131742397, null), 14, uleVar);
                                v6.setGravity(3);
                                v6.setTypeface(nm.o());
                                ane.X(v6, yle.F6, uleVar);
                                linearLayout10.addView(v6, euh.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = uc5.v(context, "!", 12, uleVar);
                                v7.setTypeface(nm.o());
                                v7.setTextColor(-1);
                                int M5 = nm.M(8.0f);
                                int i15 = yle.k7;
                                ShapeDrawable Z2 = yle.Z(M5, yle.u0(i15, uleVar));
                                wme M6 = ane.M(i15);
                                v7.setBackground(Z2);
                                ane.j(v7, Z2, M6, null, uleVar);
                                linearLayout11.addView(v7, euh.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = uc5.v(context, fj6.M0(2131742593, null), 14, uleVar);
                                v8.setGravity(3);
                                v8.setTypeface(nm.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, euh.o(-1, -2));
                                linearLayout10.addView(linearLayout11, euh.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, euh.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new l35(c, ts7Var2, uleVar, (byte) 3));
                            }
                            cm3 cm3Var2 = new cm3(context, (byte) 1);
                            cm3Var2.addView(linearLayout10);
                            linearLayout7.addView(cm3Var2, euh.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            ss7 ss7Var3 = new ss7(context);
                            ss7Var3.getContent().addView(linearLayout7, euh.c(-2.0f, -1));
                            ts7Var2.z0(ss7Var3);
                            LinearLayout j7 = y69.j(context, 1);
                            if (equals2) {
                                TextView v9 = uc5.v(context, fj6.M0(2131742416, null), 14, uleVar);
                                v9.setGravity(3);
                                ane.X(v9, i13, uleVar);
                                j7.addView(v9, euh.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
                            w61 w61Var2 = new w61(uleVar, context, true);
                            w61Var2.setRoundRadius(24);
                            w61Var2.e();
                            w61Var2.setText(fj6.M0(2131752532, null));
                            w61 h2 = mob.h(24, uleVar, context, true);
                            h2.setText(fj6.M0(2131742399, null));
                            h2.setEnabled(false);
                            linearLayout12.addView(w61Var2, euh.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(h2, euh.m(1.0f, 0, 44, 6, 0, 0));
                            j7.addView(linearLayout12);
                            ts7Var2.B0(j7);
                            byte b8 = 1;
                            ts7Var2.A0 = new cv(rc5Var2, b8);
                            oj4 oj4Var = new oj4((Object) cm3Var2, (Object) rc5Var2, (Object) h2, (byte) 17);
                            cm3Var2.getViewTreeObserver().addOnScrollChangedListener(new le(oj4Var, b8));
                            final byte b9 = 0;
                            cm3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new fc5(oj4Var, b9));
                            final gc5 gc5Var = new gc5(h2, w61Var2, uc5Var4, rc5Var2, ts7Var2, uleVar, oj4Var);
                            h2.setOnClickListener(new View.OnClickListener() { // from class: hc5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    gc5 gc5Var2 = gc5Var;
                                    switch (b10) {
                                        case 0:
                                            gc5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            gc5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            w61Var2.setOnClickListener(new View.OnClickListener() { // from class: hc5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    gc5 gc5Var2 = gc5Var;
                                    switch (b102) {
                                        case 0:
                                            gc5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            gc5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final pc5 pc5Var2 = new pc5(zArr3, rc5Var2, ts7Var2, b9);
                            rc5Var2.r = new s45(ts7Var2, (byte) 8);
                            final byte b11 = 1;
                            ts7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ec5
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    xc6 xc6Var2 = xc6Var;
                                    rc5 rc5Var4 = rc5Var2;
                                    uc5 uc5Var42 = uc5Var4;
                                    Runnable runnable = pc5Var2;
                                    boolean[] zArr32 = zArr3;
                                    pc5 pc5Var22 = (pc5) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            nm.r(pc5Var22);
                                            uc5Var42.u(rc5Var4);
                                            if (xc6Var2 != null) {
                                                xc6Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            nm.r(pc5Var22);
                                            uc5Var42.u(rc5Var4);
                                            if (xc6Var2 != null) {
                                                xc6Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            ts7Var2.show();
                            nm.i3(pc5Var2, Math.max(0L, i9 - uc5Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            uc5Var4.u(rc5Var2);
                            v41.c0(uc5.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    v41.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                e21 e21Var = (e21) obj5;
                mk7 mk7Var = (mk7) obj4;
                k2d k2dVar = (k2d) obj3;
                k2d k2dVar2 = (k2d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.I1;
                if (e21Var != null) {
                    e21Var.b();
                }
                if (k2dVar2 != null) {
                    mk7Var.n4(k2dVar2, false, false);
                    mk7Var.i3(k2dVar2, 0, true, null);
                }
                launchActivity.n0(i7, k2dVar.id, tL_error);
                break;
            case 2:
                dd6 dd6Var = (dd6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                dmd dmdVar = (dmd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = dd6Var.a;
                dd6Var.h = -1;
                if (!dd6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        dd6Var.c();
                        if (dd6Var.a()) {
                            dd6.d().g0(tL_error2, false);
                            break;
                        }
                    } else {
                        if (dmdVar != null && (lvcVar = dmdVar.session) != null && !lvcVar.closed && !lvcVar.closing && !lvcVar.pending && str5.equals(lvcVar.dapp_client_id)) {
                            ArrayList<kvc> arrayList = dmdVar.requests;
                            int size = arrayList.size();
                            while (true) {
                                if (i8 < size) {
                                    kvc kvcVar = arrayList.get(i8);
                                    i8++;
                                    kvc kvcVar2 = kvcVar;
                                    if (str6.equals(kvcVar2.trace_id) && kvcVar2.session_id == dmdVar.session.id && kvcVar2.expires > ConnectionsManager.getInstance(dd6Var.b).getCurrentTime()) {
                                        if (dd6Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                            dd6Var.c();
                                            uc5.q(dd6Var.a, dd6Var.b, kvcVar2.session_id, kvcVar2.msg_id, T.getResourceProvider(), new xc6(dd6Var, str7, (byte) 3));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i16 = this.b;
                        if (i16 < 10) {
                            xe7 xe7Var = new xe7((Object) dd6Var, (Object) str5, (Object) str6, (Object) str7, i16, (byte) 20);
                            dd6Var.j = xe7Var;
                            nm.i3(xe7Var, 500L);
                            break;
                        } else {
                            dd6Var.c();
                            if (dd6Var.a()) {
                                v41.c0(fj6.M0(2131742318, null));
                                break;
                            }
                        }
                    }
                } else {
                    dd6Var.c();
                    break;
                }
                break;
            case 3:
                nbf nbfVar = (nbf) obj4;
                e43 e43Var = (e43) obj3;
                Context context2 = (Context) obj6;
                h6d h6dVar = (h6d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ze) obj5).dismiss();
                if (tL_error3 != null) {
                    nbfVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            e43Var.b(context2, new p33(new JSONObject(h6dVar.options.data).getJSONObject("publicKey").toString()), new ba8(new ap1(nbfVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                            nm.h3(new t95(nbfVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        ug4.g(e3, true);
                        nbfVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                w61 w61Var3 = (w61) obj6;
                dz0 dz0Var = (dz0) obj5;
                View view = (View) obj4;
                vn2 vn2Var = (vn2) obj3;
                g2d g2dVar = (g2d) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                w61Var3.setLoading(false);
                if (!(g2dVar instanceof h2d)) {
                    FrameLayout frameLayout = dz0Var.H;
                    if (tL_error4 != null) {
                        nu8.v(frameLayout, dz0Var.K0, tL_error4, false);
                        break;
                    } else {
                        new v41(frameLayout, dz0Var.K0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((h2d) g2dVar).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new v41(dz0Var.H, dz0Var.K0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder p = eu2.p("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        p.append(isTestBackend);
                        ug4.b(p.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = zxf.a(vn2Var, queryParameter, currentDatacenterId, isTestBackend);
                            if4 if4Var = new if4(applicationContext, t75.c);
                            String str8 = (String) vn2Var.e;
                            b8g b8gVar = if4Var.i;
                            o6h o6hVar = new o6h(b8gVar, str8, "/tg-wear-auth/token", a);
                            b8gVar.b.d(0, o6hVar);
                            iig.a(o6hVar, ach.e).addOnSuccessListener(new wkf(vn2Var, w61Var3, (byte) 5)).addOnFailureListener(new xxf(w61Var3, b3));
                            dz0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            ug4.g(e4, true);
                            new v41(dz0Var.H, dz0Var.K0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ ac5(w61 w61Var, dz0 dz0Var, int i, View view, vn2 vn2Var) {
        this.c = w61Var;
        this.d = dz0Var;
        this.b = i;
        this.e = view;
        this.f = vn2Var;
    }

    public /* synthetic */ ac5(dd6 dd6Var, String str, String str2, String str3, int i) {
        this.c = dd6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ ac5(Context context, int i, c cVar, ule uleVar, xc6 xc6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = uleVar;
        this.f = xc6Var;
    }

    public /* synthetic */ ac5(LaunchActivity launchActivity, e21 e21Var, mk7 mk7Var, int i, k2d k2dVar) {
        this.c = launchActivity;
        this.d = e21Var;
        this.e = mk7Var;
        this.b = i;
        this.f = k2dVar;
    }
}
