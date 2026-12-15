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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia5 implements jmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ia5(de deVar, jmc jmcVar, b53 b53Var, Context context, int i) {
        this.d = deVar;
        this.e = jmcVar;
        this.f = b53Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v52 */
    @Override // jmc
    public final void a(Object obj, Object obj2) {
        cb5 cb5Var;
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
                rxb rxbVar = (rxb) obj4;
                final lc6 lc6Var = (lc6) obj3;
                final ya5 ya5Var = (ya5) obj;
                String str2 = (String) obj2;
                if (ya5Var != null) {
                    int i9 = ya5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = ya5Var.a;
                    String str3 = ya5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.H1 || doa.w || doa.B || wkc.t0 != i7) {
                            cVar.g.u(ya5Var);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i7);
                        cb5 cb5Var2 = D.g;
                        bb5 bb5Var = ya5Var.f;
                        boolean equals = "signMessage".equals(str3);
                        final dr7 dr7Var = new dr7(context, rxbVar, new View[0]);
                        dr7Var.z0(vxb.u0(vxb.U6, rxbVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        mf0 mf0Var = new mf0(context);
                        mf0Var.setRoundRadius(bm.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            cb5Var = cb5Var2;
                            i = i7;
                            z = equals;
                            mf0Var.q(qt5.p(b8d.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            cb5Var = cb5Var2;
                            i = i7;
                            z = equals;
                        }
                        linearLayout2.addView(mf0Var, x2f.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = cb5.v(context, fi6.V(null, null, z ? 2131742749 : 2131742748, tonconnectsession2.manifest.name), 20, rxbVar);
                        v.setTypeface(bm.o());
                        linearLayout2.addView(v, x2f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = bm.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout2.addView(cb5.g(context, K0, rxbVar), x2f.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        l1d l1dVar = new l1d(context, R.drawable.wallet_card_info, 24);
                        l1dVar.getCardHolderView().setMaxLines(2);
                        l1dVar.getCardHolderView().setSingleLine(false);
                        List<ab5> list = bb5Var.b;
                        long j = bb5Var.c;
                        l1dVar.setCardHolder(h3d.b0(((ab5) list.get(0)).a));
                        l1dVar.getBalanceView().setText(cb5.j(j));
                        l1dVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout2.addView(l1dVar, x2f.o(-1, -2));
                        final byte b4 = 0;
                        l1dVar.setCardOnClickListener(new View.OnClickListener() { // from class: ja5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = b4;
                                dr7 dr7Var2 = dr7Var;
                                switch (b5) {
                                    case 0:
                                        rs1 rs1Var = dr7Var2.h1;
                                        if (1 < dr7Var2.i1.size() && 1 != rs1Var.getCurrentPosition()) {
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
                                        rs1 rs1Var2 = dr7Var2.h1;
                                        if (dr7Var2.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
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
                        cr7 cr7Var = new cr7(context);
                        cr7Var.getContent().addView(linearLayout2, x2f.c(-2.0f, -1));
                        dr7Var.y0(cr7Var);
                        LinearLayout i10 = ms9.i(context, 1);
                        LinearLayout i11 = ms9.i(context, 0);
                        i10.addView(i11, x2f.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = vxb.c6;
                        tv9 c0 = vxb.c0(vxb.u0(i12, rxbVar), 1, -1);
                        tyb M = xyb.M(i12);
                        imageView.setBackground(c0);
                        xyb.j(imageView, c0, null, M, rxbVar);
                        int i13 = vxb.A6;
                        xyb.s(imageView, i13, rxbVar, PorterDuff.Mode.SRC_IN);
                        h9f.a(imageView);
                        i11.addView(imageView, x2f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        mf0 mf0Var2 = new mf0(context);
                        mf0Var2.setRoundRadius(bm.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = i10;
                            mf0Var2.q(qt5.p(b8d.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = i10;
                        }
                        i11.addView(mf0Var2, x2f.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        i11.addView(linearLayout3, x2f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(bm.o());
                        xyb.X(textView, i13, rxbVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, x2f.o(-1, -2));
                        textView.setText(fi6.M0(2131742720, null));
                        if (TextUtils.isEmpty(K0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            xyb.X(textView2, vxb.t6, rxbVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, x2f.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: ja5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b5 = i2;
                                dr7 dr7Var2 = dr7Var;
                                switch (b5) {
                                    case 0:
                                        rs1 rs1Var = dr7Var2.h1;
                                        if (1 < dr7Var2.i1.size() && 1 != rs1Var.getCurrentPosition()) {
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
                                        rs1 rs1Var2 = dr7Var2.h1;
                                        if (dr7Var2.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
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
                        LinearLayout F = cb5.F(context, fi6.M0(2131742584, null), rxbVar);
                        String C = cb5.C(((ab5) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = fi6.V(null, null, 2131742446, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = fi6.V(null, null, 2131742447, objArr2);
                        }
                        F.addView(cb5.b(context, w, V, null, null, rxbVar), x2f.o(-1, -2));
                        linearLayout4.addView(F, x2f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = cb5.F(context, fi6.M0(2131742760, null), rxbVar);
                        for (ab5 ab5Var : list) {
                            if (ab5Var.b == null || ab5Var.d != null) {
                                str = null;
                                i3 = 2131742452;
                            } else {
                                i3 = 2131742706;
                                str = null;
                            }
                            F2.addView(cb5.b(context, fi6.M0(i3, str), fi6.V(str, str, 2131742447, cb5.C(ab5Var.a)), cb5.a(-ab5Var.e), ab5Var.d, rxbVar), x2f.o(-1, -2));
                        }
                        linearLayout4.addView(F2, x2f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        nl3 nl3Var = new nl3(context, (byte) 2);
                        nl3Var.setFillViewport(false);
                        nl3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(nl3Var, x2f.o(-1, -2));
                        cr7 cr7Var2 = new cr7(context);
                        cr7Var2.getContent().addView(linearLayout5, x2f.c(-2.0f, -1));
                        dr7Var.y0(cr7Var2);
                        LinearLayout i14 = ms9.i(context, 1);
                        TextView v2 = cb5.v(context, null, 14, rxbVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new oh6(bm.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(fi6.V(null, null, 2131742672, spannableStringBuilder));
                        v2.setVisibility(z ? 8 : 0);
                        xyb.X(v2, vxb.t6, rxbVar);
                        i14.addView(v2, x2f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
                        o61 o61Var = new o61(rxbVar, context, true);
                        o61Var.setRoundRadius(24);
                        o61Var.e();
                        o61Var.setText(fi6.M0(2131742696, null));
                        linearLayout6.addView(o61Var, x2f.m(1.0f, 0, 44, 0, 6, 0));
                        o61 i15 = c4c.i(24, rxbVar, context, true);
                        i15.setText(fi6.M0(z ? 2131742545 : 2131742721, null));
                        i15.setEnabled(false);
                        linearLayout6.addView(i15, x2f.m(1.0f, 0, 44, 6, 0, 0));
                        i14.addView(linearLayout6);
                        dr7Var.A0(i14);
                        final byte b5 = 1;
                        final byte b6 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final cb5 cb5Var3 = cb5Var;
                        final ka5 ka5Var = new ka5(ya5Var, zArr2, i15, o61Var, cb5Var3, dr7Var, zArr, rxbVar);
                        i15.setOnClickListener(new View.OnClickListener() { // from class: la5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b6;
                                ka5 ka5Var2 = ka5Var;
                                switch (b7) {
                                    case 0:
                                        ka5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        ka5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        o61Var.setOnClickListener(new View.OnClickListener() { // from class: la5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b7 = b5;
                                ka5 ka5Var2 = ka5Var;
                                switch (b7) {
                                    case 0:
                                        ka5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        ka5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final wa5 wa5Var = new wa5(zArr, ya5Var, dr7Var, b5);
                        long j2 = i9;
                        long j3 = bb5Var.a;
                        if (j3 == 0) {
                            j3 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        ya5Var.r = new il4(dr7Var, (byte) 29);
                        final byte b7 = 0;
                        dr7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ma5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b8 = b7;
                                lc6 lc6Var2 = lc6Var;
                                ya5 ya5Var2 = ya5Var;
                                cb5 cb5Var4 = cb5Var3;
                                Runnable runnable = wa5Var;
                                boolean[] zArr3 = zArr;
                                wa5 wa5Var2 = (wa5) runnable;
                                switch (b8) {
                                    case 0:
                                        zArr3[0] = true;
                                        bm.r(wa5Var2);
                                        cb5Var4.u(ya5Var2);
                                        if (lc6Var2 != null) {
                                            lc6Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        bm.r(wa5Var2);
                                        cb5Var4.u(ya5Var2);
                                        if (lc6Var2 != null) {
                                            lc6Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        dr7Var.show();
                        bm.g3(wa5Var, max);
                        f92 f92Var = new f92(zArr, ya5Var, zArr2, i15, z, D, v2, dr7Var, rxbVar);
                        WalletEngine2 walletEngine2 = cb5Var3.b.b;
                        if (!ya5Var.n && !cb5Var3.i(ya5Var) && cb5Var3.A(ya5Var) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(bb5Var, new rd(cb5Var3, ya5Var, f92Var, (byte) 23));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(bb5Var, new p((Object) cb5Var3, (Object) ya5Var, (Object) f92Var, (byte) 21));
                                break;
                            }
                        } else {
                            f92Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final cb5 cb5Var4 = c.D(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(ya5Var.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            dr7 dr7Var2 = new dr7(context, rxbVar, new View[0]);
                            dr7Var2.z0(vxb.u0(vxb.U6, rxbVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView k = go4.k(context, R.drawable.ic_ab_close);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            xyb.s(k, vxb.A6, rxbVar, PorterDuff.Mode.SRC_IN);
                            int i16 = vxb.c6;
                            tv9 c02 = vxb.c0(vxb.u0(i16, rxbVar), 1, -1);
                            tyb M2 = xyb.M(i16);
                            k.setBackground(c02);
                            xyb.j(k, c02, null, M2, rxbVar);
                            k.setContentDescription(fi6.M0(2131752000, null));
                            k.setOnClickListener(new eh3(ya5Var, dr7Var2, (byte) 25));
                            linearLayout8.addView(k, x2f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            mf0 mf0Var3 = new mf0(context);
                            mf0Var3.setRoundRadius(bm.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                mf0Var3.q(qt5.p(b8d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(mf0Var3, x2f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = cb5.v(context, fi6.M0(2131742544, null), 18, rxbVar);
                            v3.setTypeface(bm.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, x2f.o(-1, -2));
                            TextView v4 = cb5.v(context, bm.K0(tonconnectsession2.manifest.url, false), 14, rxbVar);
                            int i17 = vxb.t6;
                            xyb.X(v4, i17, rxbVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, x2f.o(-1, -2));
                            linearLayout8.addView(linearLayout9, x2f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, x2f.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
                            int M3 = bm.M(16.0f);
                            int i18 = vxb.X5;
                            ShapeDrawable Y = vxb.Y(M3, vxb.u0(i18, rxbVar));
                            tyb M4 = xyb.M(i18);
                            linearLayout10.setBackground(Y);
                            xyb.j(linearLayout10, Y, M4, null, rxbVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = fi6.M0(2131742736, null);
                                i4 = 16;
                            }
                            TextView v5 = cb5.v(context, M0, i4, rxbVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = cb5.v(context, fi6.M0(2131742543, null), 14, rxbVar);
                                v6.setGravity(3);
                                v6.setTypeface(bm.o());
                                xyb.X(v6, vxb.F6, rxbVar);
                                linearLayout10.addView(v6, x2f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = cb5.v(context, "!", 12, rxbVar);
                                v7.setTypeface(bm.o());
                                v7.setTextColor(-1);
                                int M5 = bm.M(8.0f);
                                int i19 = vxb.k7;
                                ShapeDrawable Y2 = vxb.Y(M5, vxb.u0(i19, rxbVar));
                                tyb M6 = xyb.M(i19);
                                v7.setBackground(Y2);
                                xyb.j(v7, Y2, M6, null, rxbVar);
                                linearLayout11.addView(v7, x2f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = cb5.v(context, fi6.M0(2131742737, null), 14, rxbVar);
                                v8.setGravity(3);
                                v8.setTypeface(bm.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, x2f.o(-1, -2));
                                linearLayout10.addView(linearLayout11, x2f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, x2f.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new rx4(jSONObject, dr7Var2, rxbVar, (byte) 4));
                            }
                            nl3 nl3Var2 = new nl3(context, (byte) 1);
                            nl3Var2.addView(linearLayout10);
                            linearLayout7.addView(nl3Var2, x2f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            cr7 cr7Var3 = new cr7(context);
                            cr7Var3.getContent().addView(linearLayout7, x2f.c(-2.0f, -1));
                            dr7Var2.y0(cr7Var3);
                            LinearLayout i20 = ms9.i(context, 1);
                            if (equals2) {
                                TextView v9 = cb5.v(context, fi6.M0(2131742562, null), 14, rxbVar);
                                v9.setGravity(3);
                                xyb.X(v9, i17, rxbVar);
                                i20.addView(v9, x2f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                            o61 o61Var2 = new o61(rxbVar, context, true);
                            o61Var2.setRoundRadius(24);
                            o61Var2.e();
                            o61Var2.setText(fi6.M0(2131752564, null));
                            o61 i21 = c4c.i(24, rxbVar, context, true);
                            i21.setText(fi6.M0(2131742545, null));
                            i21.setEnabled(false);
                            linearLayout12.addView(o61Var2, x2f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(i21, x2f.m(1.0f, 0, 44, 6, 0, 0));
                            i20.addView(linearLayout12);
                            dr7Var2.A0(i20);
                            byte b8 = 1;
                            dr7Var2.x0 = new qu(ya5Var, b8);
                            mj4 mj4Var = new mj4((Object) nl3Var2, (Object) ya5Var, (Object) i21, (byte) 14);
                            nl3Var2.getViewTreeObserver().addOnScrollChangedListener(new od(mj4Var, b8));
                            final byte b9 = 0;
                            nl3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new na5(mj4Var, b9));
                            final oa5 oa5Var = new oa5(i21, o61Var2, cb5Var4, ya5Var, dr7Var2, rxbVar, mj4Var);
                            i21.setOnClickListener(new View.OnClickListener() { // from class: pa5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b10 = b9;
                                    oa5 oa5Var2 = oa5Var;
                                    switch (b10) {
                                        case 0:
                                            oa5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            oa5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b10 = 1;
                            o61Var2.setOnClickListener(new View.OnClickListener() { // from class: pa5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b102 = b10;
                                    oa5 oa5Var2 = oa5Var;
                                    switch (b102) {
                                        case 0:
                                            oa5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            oa5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final wa5 wa5Var2 = new wa5(zArr3, ya5Var, dr7Var2, b9);
                            ya5Var.r = new il4(dr7Var2, (byte) 29);
                            final byte b11 = 1;
                            dr7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ma5
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b82 = b11;
                                    lc6 lc6Var2 = lc6Var;
                                    ya5 ya5Var2 = ya5Var;
                                    cb5 cb5Var42 = cb5Var4;
                                    Runnable runnable = wa5Var2;
                                    boolean[] zArr32 = zArr3;
                                    wa5 wa5Var22 = (wa5) runnable;
                                    switch (b82) {
                                        case 0:
                                            zArr32[0] = true;
                                            bm.r(wa5Var22);
                                            cb5Var42.u(ya5Var2);
                                            if (lc6Var2 != null) {
                                                lc6Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            bm.r(wa5Var22);
                                            cb5Var42.u(ya5Var2);
                                            if (lc6Var2 != null) {
                                                lc6Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            dr7Var2.show();
                            bm.g3(wa5Var2, Math.max(0L, i9 - cb5Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            cb5Var4.u(ya5Var);
                            m41.c0(cb5.h("display signing data", e));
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
                ij7 ij7Var = (ij7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if (user2 != null) {
                    ij7Var.j4(user2, false, false);
                    ij7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i7, user.id, tL_error);
                break;
            case 2:
                sc6 sc6Var = (sc6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = sc6Var.a;
                sc6Var.h = -1;
                if (!sc6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        sc6Var.c();
                        if (sc6Var.a()) {
                            sc6.d().g0(tL_error2, false);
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
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(sc6Var.b).getCurrentTime()) {
                                        if (sc6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            sc6Var.c();
                                            cb5.q(sc6Var.a, sc6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new lc6(sc6Var, str7, (byte) 1));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i22 = this.b;
                        if (i22 < 10) {
                            xd7 xd7Var = new xd7((Object) sc6Var, (Object) str5, (Object) str6, (Object) str7, i22, (byte) 20);
                            sc6Var.j = xd7Var;
                            bm.g3(xd7Var, 500L);
                            break;
                        } else {
                            sc6Var.c();
                            if (sc6Var.a()) {
                                m41.c0(fi6.M0(2131742464, null));
                                break;
                            }
                        }
                    }
                } else {
                    sc6Var.c();
                    break;
                }
                break;
            case 3:
                jmc jmcVar = (jmc) obj4;
                b53 b53Var = (b53) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((de) obj5).dismiss();
                if (tL_error3 != null) {
                    jmcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            b53Var.c(context2, new m43(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new a88(new yo1(jmcVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            zf4.g(e2, true);
                            bm.f3(new a85(jmcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        zf4.g(e3, true);
                        jmcVar.a(null, e3.getMessage());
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
                        zs8.v(frameLayout, vy0Var.H0, tL_error4, false);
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
                        zf4.b(n.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = c7d.a(mo2Var, queryParameter, currentDatacenterId, isTestBackend);
                            ne4 ne4Var = new ne4(applicationContext, z55.c);
                            String str8 = (String) mo2Var.e;
                            ehd ehdVar = ne4Var.i;
                            xfe xfeVar = new xfe(ehdVar, str8, "/tg-wear-auth/token", a);
                            ehdVar.b.d(0, xfeVar);
                            krd.a(xfeVar, xl5.f).addOnSuccessListener(new a7d(mo2Var, o61Var3)).addOnFailureListener(new z6d(o61Var3, b3));
                            vy0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            zf4.g(e4, true);
                            new m41(vy0Var.E, vy0Var.H0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ ia5(o61 o61Var, vy0 vy0Var, int i, View view, mo2 mo2Var) {
        this.c = o61Var;
        this.d = vy0Var;
        this.b = i;
        this.e = view;
        this.f = mo2Var;
    }

    public /* synthetic */ ia5(sc6 sc6Var, String str, String str2, String str3, int i) {
        this.c = sc6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ ia5(Context context, int i, c cVar, rxb rxbVar, lc6 lc6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = rxbVar;
        this.f = lc6Var;
    }

    public /* synthetic */ ia5(LaunchActivity launchActivity, u11 u11Var, ij7 ij7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = u11Var;
        this.e = ij7Var;
        this.b = i;
        this.f = user;
    }
}
