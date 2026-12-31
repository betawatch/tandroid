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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class g95 implements rjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g95(bf bfVar, rjf rjfVar, wk0 wk0Var, Context context, int i) {
        this.d = bfVar;
        this.e = rjfVar;
        this.f = wk0Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v53 */
    @Override // rjf
    public final void a(Object obj, Object obj2) {
        aa5 aa5Var;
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
        u1d u1dVar;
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
                wue wueVar = (wue) obj4;
                final j96 j96Var = (j96) obj3;
                final x95 x95Var = (x95) obj;
                String str2 = (String) obj2;
                if (x95Var != null) {
                    int i9 = x95Var.c;
                    u1d u1dVar2 = x95Var.a;
                    String str3 = x95Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.M1 || oia.v || oia.A || zhf.w0 != i7) {
                            cVar.g.u(x95Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c F = c.F(i7);
                        aa5 aa5Var2 = F.g;
                        z95 z95Var = x95Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final no7 no7Var = new no7(context, wueVar, new View[0]);
                        no7Var.z0(ave.u0(ave.U6, wueVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        wf0 wf0Var = new wf0(context);
                        wf0Var.setRoundRadius(pm.M(38.0f));
                        ocd ocdVar = u1dVar2.manifest.icon;
                        if (ocdVar != null) {
                            aa5Var = aa5Var2;
                            i = i7;
                            z = equals;
                            wf0Var.q(tq5.p(o6g.c(ocdVar)), "76_76", null, u1dVar2.manifest);
                        } else {
                            aa5Var = aa5Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(wf0Var, g2i.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = aa5.v(context, rf6.V(null, null, z ? 2131742603 : 2131742602, u1dVar2.manifest.name), 20, wueVar);
                        v.setTypeface(pm.o());
                        linearLayout2.addView(v, g2i.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String L0 = pm.L0(u1dVar2.manifest.url, false);
                        if (!TextUtils.isEmpty(L0)) {
                            linearLayout2.addView(aa5.g(context, L0, wueVar), g2i.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        i0g i0gVar = new i0g(context, R.drawable.wallet_card_info, 24);
                        i0gVar.getCardHolderView().setMaxLines(2);
                        i0gVar.getCardHolderView().setSingleLine(false);
                        List<y95> list = z95Var.b;
                        long j = z95Var.c;
                        i0gVar.setCardHolder(c2g.f0(((y95) list.get(0)).a));
                        i0gVar.getBalanceView().setText(aa5.j(j));
                        i0gVar.getUsdBalanceView().setText(F.s(j, false));
                        linearLayout2.addView(i0gVar, g2i.o(-1, -2));
                        final byte b4 = 0;
                        i0gVar.setCardOnClickListener(new View.OnClickListener() { // from class: h95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                no7 no7Var2 = no7Var;
                                switch (b5) {
                                    case 0:
                                        tr1 tr1Var = no7Var2.k1;
                                        if (1 < no7Var2.l1.size() && 1 != tr1Var.getCurrentPosition()) {
                                            for (View view2 : tr1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    pm.x1(view2);
                                                }
                                            }
                                            tr1Var.C(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        tr1 tr1Var2 = no7Var2.k1;
                                        if (no7Var2.l1.size() > 0 && tr1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : tr1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    pm.x1(view3);
                                                }
                                            }
                                            tr1Var2.C(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        mo7 mo7Var = new mo7(context);
                        mo7Var.getContent().addView(linearLayout2, g2i.c(-2.0f, -1));
                        no7Var.y0(mo7Var);
                        LinearLayout j2 = dd8.j(context, 1);
                        LinearLayout j3 = dd8.j(context, 0);
                        j2.addView(j3, g2i.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i10 = ave.c6;
                        rq9 d0 = ave.d0(ave.u0(i10, wueVar), 1, -1);
                        xve M = bwe.M(i10);
                        imageView.setBackground(d0);
                        bwe.j(imageView, d0, null, M, wueVar);
                        int i11 = ave.A6;
                        bwe.s(imageView, i11, wueVar, PorterDuff.Mode.SRC_IN);
                        u8i.a(imageView);
                        j3.addView(imageView, g2i.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        wf0 wf0Var2 = new wf0(context);
                        wf0Var2.setRoundRadius(pm.M(22.0f));
                        ocd ocdVar2 = u1dVar2.manifest.icon;
                        if (ocdVar2 != null) {
                            linearLayout = j2;
                            wf0Var2.q(tq5.p(o6g.c(ocdVar2)), "44_44", null, u1dVar2.manifest);
                        } else {
                            linearLayout = j2;
                        }
                        j3.addView(wf0Var2, g2i.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        j3.addView(linearLayout3, g2i.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(pm.o());
                        bwe.X(textView, i11, wueVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, g2i.o(-1, -2));
                        textView.setText(rf6.M0(2131742573, null));
                        if (TextUtils.isEmpty(L0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            bwe.X(textView2, ave.t6, wueVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, g2i.o(-1, -2));
                            textView2.setText(L0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: h95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                no7 no7Var2 = no7Var;
                                switch (b5) {
                                    case 0:
                                        tr1 tr1Var = no7Var2.k1;
                                        if (1 < no7Var2.l1.size() && 1 != tr1Var.getCurrentPosition()) {
                                            for (View view2 : tr1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    pm.x1(view2);
                                                }
                                            }
                                            tr1Var.C(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        tr1 tr1Var2 = no7Var2.k1;
                                        if (no7Var2.l1.size() > 0 && tr1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : tr1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    pm.x1(view3);
                                                }
                                            }
                                            tr1Var2.C(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F2 = aa5.F(context, rf6.M0(2131742437, null), wueVar);
                        String C = aa5.C(((y95) list.get(0)).a);
                        SpannableStringBuilder y = c.y(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = rf6.V(null, null, 2131742298, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = rf6.V(null, null, 2131742299, objArr2);
                        }
                        F2.addView(aa5.b(context, y, V, null, null, wueVar), g2i.o(-1, -2));
                        linearLayout4.addView(F2, g2i.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F3 = aa5.F(context, rf6.M0(2131742614, null), wueVar);
                        for (y95 y95Var : list) {
                            if (y95Var.b == null || y95Var.d != null) {
                                str = null;
                                i3 = 2131742304;
                            } else {
                                i3 = 2131742559;
                                str = null;
                            }
                            F3.addView(aa5.b(context, rf6.M0(i3, str), rf6.V(str, str, 2131742299, aa5.C(y95Var.a)), aa5.a(-y95Var.e), y95Var.d, wueVar), g2i.o(-1, -2));
                        }
                        linearLayout4.addView(F3, g2i.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        mk3 mk3Var = new mk3(context, (byte) 2);
                        mk3Var.setFillViewport(false);
                        mk3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(mk3Var, g2i.o(-1, -2));
                        mo7 mo7Var2 = new mo7(context);
                        mo7Var2.getContent().addView(linearLayout5, g2i.c(-2.0f, -1));
                        no7Var.y0(mo7Var2);
                        LinearLayout j4 = dd8.j(context, 1);
                        TextView v2 = aa5.v(context, null, 14, wueVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new je6(pm.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(rf6.V(null, null, 2131742525, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        bwe.X(v2, ave.t6, wueVar);
                        j4.addView(v2, g2i.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(16.0f));
                        k61 k61Var = new k61(wueVar, context, true);
                        k61Var.setRoundRadius(24);
                        k61Var.e();
                        k61Var.setText(rf6.M0(2131742549, null));
                        linearLayout6.addView(k61Var, g2i.m(1.0f, 0, 44, 0, 6, 0));
                        k61 i12 = loa.i(24, wueVar, context, true);
                        i12.setText(rf6.M0(z ? 2131742397 : 2131742574, null));
                        i12.setEnabled(false);
                        linearLayout6.addView(i12, g2i.m(1.0f, 0, 44, 6, 0, 0));
                        j4.addView(linearLayout6);
                        no7Var.A0(j4);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final aa5 aa5Var3 = aa5Var;
                        final i95 i95Var = new i95(x95Var, zArr2, i12, k61Var, aa5Var3, no7Var, zArr, wueVar);
                        i12.setOnClickListener(new View.OnClickListener() { // from class: j95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                i95 i95Var2 = i95Var;
                                switch (b7) {
                                    case 0:
                                        i95Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        i95Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        k61Var.setOnClickListener(new View.OnClickListener() { // from class: j95
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                i95 i95Var2 = i95Var;
                                switch (b7) {
                                    case 0:
                                        i95Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        i95Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final v95 v95Var = new v95(zArr, x95Var, no7Var, b5);
                        long j5 = i9;
                        long j6 = z95Var.a;
                        if (j6 == 0) {
                            j6 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j5, j6) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        x95Var.r = new u65(no7Var, (byte) 5);
                        final byte b7 = 0;
                        no7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: k95
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                j96 j96Var2 = j96Var;
                                x95 x95Var2 = x95Var;
                                aa5 aa5Var4 = aa5Var3;
                                Runnable runnable = v95Var;
                                boolean[] zArr3 = zArr;
                                v95 v95Var2 = (v95) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        pm.r(v95Var2);
                                        aa5Var4.u(x95Var2);
                                        if (j96Var2 != null) {
                                            j96Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        pm.r(v95Var2);
                                        aa5Var4.u(x95Var2);
                                        if (j96Var2 != null) {
                                            j96Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        no7Var.show();
                        pm.i3(v95Var, max);
                        s72 s72Var = new s72(zArr, x95Var, zArr2, i12, z, F, v2, no7Var, wueVar);
                        WalletEngine2 walletEngine2 = aa5Var3.b.b;
                        if (!x95Var.n && !aa5Var3.i(x95Var) && aa5Var3.A(x95Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(z95Var, new se7(aa5Var3, x95Var, s72Var, (byte) 25));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(z95Var, new p((Object) aa5Var3, (Object) x95Var, (Object) s72Var, (byte) 21));
                                break;
                            }
                        } else {
                            s72Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final aa5 aa5Var4 = c.F(i7).g;
                        try {
                            JSONObject c = l8i.c(x95Var.k);
                            boolean equals2 = "text".equals(c.optString(TeXSymbolParser.TYPE_ATTR));
                            no7 no7Var2 = new no7(context, wueVar, new View[0]);
                            no7Var2.z0(ave.u0(ave.U6, wueVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView m = of4.m(context, R.drawable.ic_ab_close);
                            m.setScaleType(ImageView.ScaleType.CENTER);
                            bwe.s(m, ave.A6, wueVar, PorterDuff.Mode.SRC_IN);
                            int i13 = ave.c6;
                            rq9 d02 = ave.d0(ave.u0(i13, wueVar), 1, -1);
                            xve M2 = bwe.M(i13);
                            m.setBackground(d02);
                            bwe.j(m, d02, null, M2, wueVar);
                            m.setContentDescription(rf6.M0(2131751964, null));
                            m.setOnClickListener(new ug3(x95Var, no7Var2, (byte) 24));
                            linearLayout8.addView(m, g2i.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            wf0 wf0Var3 = new wf0(context);
                            wf0Var3.setRoundRadius(pm.M(22.0f));
                            ocd ocdVar3 = u1dVar2.manifest.icon;
                            if (ocdVar3 != null) {
                                wf0Var3.q(tq5.p(o6g.c(ocdVar3)), "44_44", null, u1dVar2.manifest);
                            }
                            linearLayout8.addView(wf0Var3, g2i.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = aa5.v(context, rf6.M0(2131742396, null), 18, wueVar);
                            v3.setTypeface(pm.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, g2i.o(-1, -2));
                            TextView v4 = aa5.v(context, pm.L0(u1dVar2.manifest.url, false), 14, wueVar);
                            int i14 = ave.t6;
                            bwe.X(v4, i14, wueVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, g2i.o(-1, -2));
                            linearLayout8.addView(linearLayout9, g2i.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, g2i.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(pm.M(20.0f), pm.M(16.0f), pm.M(20.0f), pm.M(16.0f));
                            int M3 = pm.M(16.0f);
                            int i15 = ave.X5;
                            ShapeDrawable Z = ave.Z(M3, ave.u0(i15, wueVar));
                            xve M4 = bwe.M(i15);
                            linearLayout10.setBackground(Z);
                            bwe.j(linearLayout10, Z, M4, null, wueVar);
                            if (equals2) {
                                M0 = c.optString("text");
                                i4 = 14;
                            } else {
                                M0 = rf6.M0(2131742590, null);
                                i4 = 16;
                            }
                            TextView v5 = aa5.v(context, M0, i4, wueVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = aa5.v(context, rf6.M0(2131742395, null), 14, wueVar);
                                v6.setGravity(3);
                                v6.setTypeface(pm.o());
                                bwe.X(v6, ave.F6, wueVar);
                                linearLayout10.addView(v6, g2i.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = aa5.v(context, "!", 12, wueVar);
                                v7.setTypeface(pm.o());
                                v7.setTextColor(-1);
                                int M5 = pm.M(8.0f);
                                int i16 = ave.k7;
                                ShapeDrawable Z2 = ave.Z(M5, ave.u0(i16, wueVar));
                                xve M6 = bwe.M(i16);
                                v7.setBackground(Z2);
                                bwe.j(v7, Z2, M6, null, wueVar);
                                linearLayout11.addView(v7, g2i.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = aa5.v(context, rf6.M0(2131742591, null), 14, wueVar);
                                v8.setGravity(3);
                                v8.setTypeface(pm.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, g2i.o(-1, -2));
                                linearLayout10.addView(linearLayout11, g2i.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, g2i.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new v05(c, no7Var2, wueVar, (byte) 3));
                            }
                            mk3 mk3Var2 = new mk3(context, (byte) 1);
                            mk3Var2.addView(linearLayout10);
                            linearLayout7.addView(mk3Var2, g2i.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            mo7 mo7Var3 = new mo7(context);
                            mo7Var3.getContent().addView(linearLayout7, g2i.c(-2.0f, -1));
                            no7Var2.y0(mo7Var3);
                            LinearLayout j7 = dd8.j(context, 1);
                            if (equals2) {
                                TextView v9 = aa5.v(context, rf6.M0(2131742414, null), 14, wueVar);
                                v9.setGravity(3);
                                bwe.X(v9, i14, wueVar);
                                j7.addView(v9, g2i.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                            k61 k61Var2 = new k61(wueVar, context, true);
                            k61Var2.setRoundRadius(24);
                            k61Var2.e();
                            k61Var2.setText(rf6.M0(2131752532, null));
                            k61 i17 = loa.i(24, wueVar, context, true);
                            i17.setText(rf6.M0(2131742397, null));
                            i17.setEnabled(false);
                            linearLayout12.addView(k61Var2, g2i.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i17, g2i.m(1.0f, 0, 44, 6, 0, 0));
                            j7.addView(linearLayout12);
                            no7Var2.A0(j7);
                            byte b8 = 1;
                            no7Var2.A0 = new dv(x95Var, b8);
                            ih4 ih4Var = new ih4((Object) mk3Var2, (Object) x95Var, (Object) i17, (byte) 17);
                            mk3Var2.getViewTreeObserver().addOnScrollChangedListener(new ne(ih4Var, b8));
                            final byte b9 = 0;
                            mk3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new l95(ih4Var, b9));
                            final m95 m95Var = new m95(i17, k61Var2, aa5Var4, x95Var, no7Var2, wueVar, ih4Var);
                            i17.setOnClickListener(new View.OnClickListener() { // from class: n95
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    m95 m95Var2 = m95Var;
                                    switch (b10) {
                                        case 0:
                                            m95Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            m95Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            k61Var2.setOnClickListener(new View.OnClickListener() { // from class: n95
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    m95 m95Var2 = m95Var;
                                    switch (b102) {
                                        case 0:
                                            m95Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            m95Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final v95 v95Var2 = new v95(zArr3, x95Var, no7Var2, b9);
                            x95Var.r = new u65(no7Var2, (byte) 5);
                            final byte b11 = 1;
                            no7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: k95
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    j96 j96Var2 = j96Var;
                                    x95 x95Var2 = x95Var;
                                    aa5 aa5Var42 = aa5Var4;
                                    Runnable runnable = v95Var2;
                                    boolean[] zArr32 = zArr3;
                                    v95 v95Var22 = (v95) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            pm.r(v95Var22);
                                            aa5Var42.u(x95Var2);
                                            if (j96Var2 != null) {
                                                j96Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            pm.r(v95Var22);
                                            aa5Var42.u(x95Var2);
                                            if (j96Var2 != null) {
                                                j96Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            no7Var2.show();
                            pm.i3(v95Var2, Math.max(0L, i9 - aa5Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            aa5Var4.u(x95Var);
                            j41.d0(aa5.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    j41.d0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                t11 t11Var = (t11) obj5;
                gg7 gg7Var = (gg7) obj4;
                s8d s8dVar = (s8d) obj3;
                s8d s8dVar2 = (s8d) obj;
                jxb jxbVar = (jxb) obj2;
                String str4 = LaunchActivity.I1;
                if (t11Var != null) {
                    t11Var.b();
                }
                if (s8dVar2 != null) {
                    gg7Var.n4(s8dVar2, false, false);
                    gg7Var.i3(s8dVar2, 0, true, null);
                }
                launchActivity.n0(i7, s8dVar.id, jxbVar);
                break;
            case 2:
                p96 p96Var = (p96) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                fvd fvdVar = (fvd) obj;
                jxb jxbVar2 = (jxb) obj2;
                LaunchActivity launchActivity2 = p96Var.a;
                p96Var.h = -1;
                if (!p96Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (jxbVar2 != null) {
                        p96Var.c();
                        if (p96Var.a()) {
                            p96.d().f0(jxbVar2, false);
                            break;
                        }
                    } else {
                        if (fvdVar != null && (u1dVar = fvdVar.session) != null && !u1dVar.closed && !u1dVar.closing && !u1dVar.pending && str5.equals(u1dVar.dapp_client_id)) {
                            ArrayList<t1d> arrayList = fvdVar.requests;
                            int size = arrayList.size();
                            while (true) {
                                if (i8 < size) {
                                    t1d t1dVar = arrayList.get(i8);
                                    i8++;
                                    t1d t1dVar2 = t1dVar;
                                    if (str6.equals(t1dVar2.trace_id) && t1dVar2.session_id == fvdVar.session.id && t1dVar2.expires > ConnectionsManager.getInstance(p96Var.b).getCurrentTime()) {
                                        if (p96Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                            p96Var.c();
                                            aa5.q(p96Var.a, p96Var.b, t1dVar2.session_id, t1dVar2.msg_id, T.getResourceProvider(), new j96(p96Var, str7, (byte) 1));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i18 = this.b;
                        if (i18 < 10) {
                            ua7 ua7Var = new ua7((Object) p96Var, (Object) str5, (Object) str6, (Object) str7, i18, (byte) 20);
                            p96Var.j = ua7Var;
                            pm.i3(ua7Var, 500L);
                            break;
                        } else {
                            p96Var.c();
                            if (p96Var.a()) {
                                j41.d0(rf6.M0(2131742316, null));
                                break;
                            }
                        }
                    }
                } else {
                    p96Var.c();
                    break;
                }
                break;
            case 3:
                rjf rjfVar = (rjf) obj4;
                wk0 wk0Var = (wk0) obj3;
                Context context2 = (Context) obj6;
                jed jedVar = (jed) obj;
                jxb jxbVar3 = (jxb) obj2;
                ((bf) obj5).dismiss();
                if (jxbVar3 != null) {
                    rjfVar.a(null, jxbVar3.text);
                    break;
                } else {
                    try {
                        try {
                            wk0Var.b(context2, new b23(new JSONObject(jedVar.options.data).getJSONObject("publicKey").toString()), new p58(new jo1(rjfVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            qe4.g(e2, true);
                            pm.h3(new z65(rjfVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        qe4.g(e3, true);
                        rjfVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                k61 k61Var3 = (k61) obj6;
                sy0 sy0Var = (sy0) obj5;
                View view = (View) obj4;
                hm2 hm2Var = (hm2) obj3;
                o8d o8dVar = (o8d) obj;
                jxb jxbVar4 = (jxb) obj2;
                k61Var3.setLoading(false);
                if (!(o8dVar instanceof p8d)) {
                    FrameLayout frameLayout = sy0Var.H;
                    if (jxbVar4 != null) {
                        qp8.v(frameLayout, sy0Var.K0, jxbVar4, false);
                        break;
                    } else {
                        new j41(frameLayout, sy0Var.K0).g0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((p8d) o8dVar).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new j41(sy0Var.H, sy0Var.K0).g0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder p = os2.p("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        p.append(isTestBackend);
                        qe4.b(p.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = s5g.a(hm2Var, queryParameter, currentDatacenterId, isTestBackend);
                            fd4 fd4Var = new fd4(applicationContext, y45.c);
                            String str8 = (String) hm2Var.e;
                            rfg rfgVar = fd4Var.i;
                            ceh cehVar = new ceh(rfgVar, str8, "/tg-wear-auth/token", a);
                            rfgVar.b.d(0, cehVar);
                            zpg.a(cehVar, ojh.f).addOnSuccessListener(new vtf(hm2Var, k61Var3, (byte) 4)).addOnFailureListener(new q5g(k61Var3, b3));
                            sy0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            qe4.g(e4, true);
                            new j41(sy0Var.H, sy0Var.K0).g0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ g95(k61 k61Var, sy0 sy0Var, int i, View view, hm2 hm2Var) {
        this.c = k61Var;
        this.d = sy0Var;
        this.b = i;
        this.e = view;
        this.f = hm2Var;
    }

    public /* synthetic */ g95(p96 p96Var, String str, String str2, String str3, int i) {
        this.c = p96Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ g95(Context context, int i, c cVar, wue wueVar, j96 j96Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = wueVar;
        this.f = j96Var;
    }

    public /* synthetic */ g95(LaunchActivity launchActivity, t11 t11Var, gg7 gg7Var, int i, s8d s8dVar) {
        this.c = launchActivity;
        this.d = t11Var;
        this.e = gg7Var;
        this.b = i;
        this.f = s8dVar;
    }
}
