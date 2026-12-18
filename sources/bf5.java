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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bf5 implements rvc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bf5(ee eeVar, rvc rvcVar, f63 f63Var, Context context, int i) {
        this.d = eeVar;
        this.e = rvcVar;
        this.f = f63Var;
        this.c = context;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v43 */
    @Override // rvc
    public final void a(Object obj, Object obj2) {
        sf5 sf5Var;
        int i;
        wf5 wf5Var;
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
        byte b3 = 2;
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
                f6c f6cVar = (f6c) obj4;
                final uh6 uh6Var = (uh6) obj3;
                final sf5 sf5Var2 = (sf5) obj;
                String str2 = (String) obj2;
                if (sf5Var2 != null) {
                    int i9 = sf5Var2.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = sf5Var2.a;
                    String str3 = sf5Var2.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.K1 || hwa.w || hwa.B || ztc.w0 != i7) {
                            cVar.g.u(sf5Var2);
                            break;
                        }
                    }
                    if (!"signData".equals(str3)) {
                        c D = c.D(i7);
                        wf5 wf5Var2 = D.g;
                        vf5 vf5Var = sf5Var2.f;
                        boolean equals = "signMessage".equals(str3);
                        final mx7 mx7Var = new mx7(context, f6cVar, new View[0]);
                        mx7Var.y0(j6c.u0(j6c.U6, f6cVar));
                        LinearLayout linearLayout2 = new LinearLayout(context);
                        linearLayout2.setOrientation(1);
                        xf0 xf0Var = new xf0(context);
                        xf0Var.setRoundRadius(cm.M(38.0f));
                        TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                        if (webDocument != null) {
                            sf5Var = sf5Var2;
                            i = i7;
                            wf5Var = wf5Var2;
                            xf0Var.q(qy5.p(vid.c(webDocument)), "76_76", null, tonconnectsession2.manifest);
                        } else {
                            sf5Var = sf5Var2;
                            i = i7;
                            wf5Var = wf5Var2;
                        }
                        linearLayout2.addView(xf0Var, zdf.t(76, 76, 1, 0, 24, 0, 0));
                        TextView v = wf5.v(context, on6.V(null, null, equals ? 2131742713 : 2131742712, tonconnectsession2.manifest.name), 20, f6cVar);
                        v.setTypeface(cm.o());
                        linearLayout2.addView(v, zdf.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                        String K0 = cm.K0(tonconnectsession2.manifest.url, false);
                        if (!TextUtils.isEmpty(K0)) {
                            linearLayout2.addView(wf5.g(context, K0, f6cVar), zdf.t(-2, -2, 1, 36, 6, 36, 12));
                        }
                        hcd hcdVar = new hcd(context, R.drawable.wallet_card_info, 24);
                        hcdVar.getCardHolderView().setMaxLines(2);
                        hcdVar.getCardHolderView().setSingleLine(false);
                        List<uf5> list = vf5Var.b;
                        long j = vf5Var.c;
                        hcdVar.setCardHolder(ced.h0(((uf5) list.get(0)).a));
                        hcdVar.getBalanceView().setText(wf5.j(j));
                        hcdVar.getUsdBalanceView().setText(D.q(j, false));
                        linearLayout2.addView(hcdVar, zdf.o(-1, -2));
                        final byte b5 = 0;
                        hcdVar.setCardOnClickListener(new View.OnClickListener() { // from class: cf5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b6 = b5;
                                mx7 mx7Var2 = mx7Var;
                                switch (b6) {
                                    case 0:
                                        jt1 jt1Var = mx7Var2.k1;
                                        if (1 < mx7Var2.l1.size() && 1 != jt1Var.getCurrentPosition()) {
                                            for (View view2 : jt1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    cm.w1(view2);
                                                }
                                            }
                                            jt1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        jt1 jt1Var2 = mx7Var2.k1;
                                        if (mx7Var2.l1.size() > 0 && jt1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : jt1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    cm.w1(view3);
                                                }
                                            }
                                            jt1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        lx7 lx7Var = new lx7(context);
                        lx7Var.getContent().addView(linearLayout2, zdf.c(-2.0f, -1));
                        mx7Var.x0(lx7Var);
                        LinearLayout k = le9.k(context, 1);
                        LinearLayout k2 = le9.k(context, 0);
                        k.addView(k2, zdf.o(-1, 56));
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.ic_ab_back);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i10 = j6c.c6;
                        w2a c0 = j6c.c0(j6c.u0(i10, f6cVar), 1, -1);
                        i7c M = m7c.M(i10);
                        imageView.setBackground(c0);
                        m7c.j(imageView, c0, null, M, f6cVar);
                        int i11 = j6c.A6;
                        m7c.s(imageView, i11, f6cVar, PorterDuff.Mode.SRC_IN);
                        nkf.a(imageView);
                        k2.addView(imageView, zdf.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                        xf0 xf0Var2 = new xf0(context);
                        xf0Var2.setRoundRadius(cm.M(22.0f));
                        TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                        if (webDocument2 != null) {
                            linearLayout = k;
                            xf0Var2.q(qy5.p(vid.c(webDocument2)), "44_44", null, tonconnectsession2.manifest);
                        } else {
                            linearLayout = k;
                        }
                        k2.addView(xf0Var2, zdf.t(44, 44, 19, 12, 0, 11, 0));
                        LinearLayout linearLayout3 = new LinearLayout(context);
                        linearLayout3.setOrientation(1);
                        k2.addView(linearLayout3, zdf.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                        TextView textView = new TextView(context);
                        textView.setTypeface(cm.o());
                        m7c.X(textView, i11, f6cVar);
                        textView.setTextSize(1, 18.0f);
                        linearLayout3.addView(textView, zdf.o(-1, -2));
                        textView.setText(on6.M0(2131742683, null));
                        if (TextUtils.isEmpty(K0)) {
                            i2 = 1;
                        } else {
                            TextView textView2 = new TextView(context);
                            m7c.X(textView2, j6c.t6, f6cVar);
                            i2 = 1;
                            textView2.setTextSize(1, 14.0f);
                            linearLayout3.addView(textView2, zdf.o(-1, -2));
                            textView2.setText(K0);
                        }
                        imageView.setOnClickListener(new View.OnClickListener() { // from class: cf5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b6 = i2;
                                mx7 mx7Var2 = mx7Var;
                                switch (b6) {
                                    case 0:
                                        jt1 jt1Var = mx7Var2.k1;
                                        if (1 < mx7Var2.l1.size() && 1 != jt1Var.getCurrentPosition()) {
                                            for (View view2 : jt1Var.getViewPages()) {
                                                if (view2 != null) {
                                                    cm.w1(view2);
                                                }
                                            }
                                            jt1Var.E(1);
                                            break;
                                        }
                                        break;
                                    default:
                                        jt1 jt1Var2 = mx7Var2.k1;
                                        if (mx7Var2.l1.size() > 0 && jt1Var2.getCurrentPosition() != 0) {
                                            for (View view3 : jt1Var2.getViewPages()) {
                                                if (view3 != null) {
                                                    cm.w1(view3);
                                                }
                                            }
                                            jt1Var2.E(0);
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        linearLayout4.setOrientation(i2);
                        LinearLayout F = wf5.F(context, on6.M0(2131742547, null), f6cVar);
                        String C = wf5.C(((uf5) list.get(0)).a);
                        SpannableStringBuilder w = c.w(j, i2);
                        if (list.size() > i2) {
                            Integer valueOf = Integer.valueOf(list.size() - i2);
                            Object[] objArr = new Object[2];
                            objArr[0] = C;
                            objArr[i2] = valueOf;
                            V = on6.V(null, null, 2131742408, objArr);
                        } else {
                            Object[] objArr2 = new Object[i2];
                            objArr2[0] = C;
                            V = on6.V(null, null, 2131742409, objArr2);
                        }
                        F.addView(wf5.b(context, w, V, null, null, f6cVar), zdf.o(-1, -2));
                        linearLayout4.addView(F, zdf.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                        LinearLayout F2 = wf5.F(context, on6.M0(2131742724, null), f6cVar);
                        for (uf5 uf5Var : list) {
                            if (uf5Var.b == null || uf5Var.d != null) {
                                str = null;
                                i3 = 2131742414;
                            } else {
                                i3 = 2131742669;
                                str = null;
                            }
                            F2.addView(wf5.b(context, on6.M0(i3, str), on6.V(str, str, 2131742409, wf5.C(uf5Var.a)), wf5.a(-uf5Var.e), uf5Var.d, f6cVar), zdf.o(-1, -2));
                        }
                        linearLayout4.addView(F2, zdf.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                        bo3 bo3Var = new bo3(context, (byte) 2);
                        bo3Var.setFillViewport(false);
                        bo3Var.addView(linearLayout4);
                        LinearLayout linearLayout5 = linearLayout;
                        linearLayout5.addView(bo3Var, zdf.o(-1, -2));
                        lx7 lx7Var2 = new lx7(context);
                        lx7Var2.getContent().addView(linearLayout5, zdf.c(-2.0f, -1));
                        mx7Var.x0(lx7Var2);
                        LinearLayout k3 = le9.k(context, 1);
                        TextView v2 = wf5.v(context, null, 14, f6cVar);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new xm6(cm.M(80.0f), v2), 0, spannableStringBuilder.length(), 33);
                        v2.setText(on6.V(null, null, 2131742635, spannableStringBuilder));
                        v2.setVisibility(equals ? 8 : 0);
                        m7c.X(v2, j6c.t6, f6cVar);
                        k3.addView(v2, zdf.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                        LinearLayout linearLayout6 = new LinearLayout(context);
                        linearLayout6.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(16.0f));
                        f71 f71Var = new f71(f6cVar, context, true);
                        f71Var.setRoundRadius(24);
                        f71Var.e();
                        f71Var.setText(on6.M0(2131742659, null));
                        linearLayout6.addView(f71Var, zdf.m(1.0f, 0, 44, 0, 6, 0));
                        f71 f = cyb.f(24, f6cVar, context, true);
                        f.setText(on6.M0(equals ? 2131742507 : 2131742684, null));
                        f.setEnabled(false);
                        linearLayout6.addView(f, zdf.m(1.0f, 0, 44, 6, 0, 0));
                        k3.addView(linearLayout6);
                        mx7Var.A0(k3);
                        final byte b6 = 1;
                        final byte b7 = 0;
                        final boolean[] zArr = {false};
                        boolean[] zArr2 = {false};
                        final sf5 sf5Var3 = sf5Var;
                        final wf5 wf5Var3 = wf5Var;
                        final df5 df5Var = new df5(sf5Var3, zArr2, f, f71Var, wf5Var3, mx7Var, zArr, f6cVar);
                        f.setOnClickListener(new View.OnClickListener() { // from class: ef5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b8 = b7;
                                df5 df5Var2 = df5Var;
                                switch (b8) {
                                    case 0:
                                        df5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        df5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        f71Var.setOnClickListener(new View.OnClickListener() { // from class: ef5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                byte b8 = b6;
                                df5 df5Var2 = df5Var;
                                switch (b8) {
                                    case 0:
                                        df5Var2.a(Boolean.FALSE);
                                        break;
                                    default:
                                        df5Var2.a(Boolean.TRUE);
                                        break;
                                }
                            }
                        });
                        final qf5 qf5Var = new qf5(zArr, sf5Var3, mx7Var, b6);
                        long j2 = i9;
                        long j3 = vf5Var.a;
                        if (j3 == 0) {
                            j3 = Long.MAX_VALUE;
                        }
                        long max = Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000;
                        sf5Var3.r = new ff5(mx7Var, (byte) 0);
                        final byte b8 = 0;
                        mx7Var.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: gf5
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                byte b9 = b8;
                                uh6 uh6Var2 = uh6Var;
                                sf5 sf5Var4 = sf5Var3;
                                wf5 wf5Var4 = wf5Var3;
                                Runnable runnable = qf5Var;
                                boolean[] zArr3 = zArr;
                                qf5 qf5Var2 = (qf5) runnable;
                                switch (b9) {
                                    case 0:
                                        zArr3[0] = true;
                                        cm.r(qf5Var2);
                                        wf5Var4.u(sf5Var4);
                                        if (uh6Var2 != null) {
                                            uh6Var2.run();
                                            break;
                                        }
                                        break;
                                    default:
                                        zArr3[0] = true;
                                        cm.r(qf5Var2);
                                        wf5Var4.u(sf5Var4);
                                        if (uh6Var2 != null) {
                                            uh6Var2.run();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        mx7Var.show();
                        cm.g3(qf5Var, max);
                        ia2 ia2Var = new ia2(zArr, sf5Var3, zArr2, f, equals, D, v2, mx7Var, f6cVar);
                        WalletEngine2 walletEngine2 = wf5Var3.b.b;
                        if (!sf5Var3.n && !wf5Var3.i(sf5Var3) && wf5Var3.A(sf5Var3) && walletEngine2 != null) {
                            if ("signMessage".equals(str3)) {
                                walletEngine2.previewSignMessage(vf5Var, new sd(wf5Var3, sf5Var3, ia2Var, (byte) 23));
                                break;
                            } else {
                                walletEngine2.previewTonConnect(vf5Var, new o((Object) wf5Var3, (Object) sf5Var3, (Object) ia2Var, (byte) 21));
                                break;
                            }
                        } else {
                            ia2Var.a(null, "Request expired, was processed, or the wallet changed");
                            break;
                        }
                    } else {
                        final wf5 wf5Var4 = c.D(i7).g;
                        try {
                            JSONObject jSONObject = new JSONObject(sf5Var2.k);
                            boolean equals2 = "text".equals(jSONObject.optString(TeXSymbolParser.TYPE_ATTR));
                            mx7 mx7Var2 = new mx7(context, f6cVar, new View[0]);
                            mx7Var2.y0(j6c.u0(j6c.U6, f6cVar));
                            LinearLayout linearLayout7 = new LinearLayout(context);
                            linearLayout7.setOrientation(1);
                            LinearLayout linearLayout8 = new LinearLayout(context);
                            linearLayout8.setGravity(16);
                            ImageView l = nk4.l(context, R.drawable.ic_ab_close);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            m7c.s(l, j6c.A6, f6cVar, PorterDuff.Mode.SRC_IN);
                            int i12 = j6c.c6;
                            w2a c02 = j6c.c0(j6c.u0(i12, f6cVar), 1, -1);
                            i7c M2 = m7c.M(i12);
                            l.setBackground(c02);
                            m7c.j(l, c02, null, M2, f6cVar);
                            l.setContentDescription(on6.M0(2131752000, null));
                            l.setOnClickListener(new tj3(sf5Var2, mx7Var2, (byte) 25));
                            linearLayout8.addView(l, zdf.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            xf0 xf0Var3 = new xf0(context);
                            xf0Var3.setRoundRadius(cm.M(22.0f));
                            TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                            if (webDocument3 != null) {
                                xf0Var3.q(qy5.p(vid.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout8.addView(xf0Var3, zdf.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout9 = new LinearLayout(context);
                            linearLayout9.setOrientation(1);
                            TextView v3 = wf5.v(context, on6.M0(2131742506, null), 18, f6cVar);
                            v3.setTypeface(cm.o());
                            v3.setGravity(3);
                            linearLayout9.addView(v3, zdf.o(-1, -2));
                            TextView v4 = wf5.v(context, cm.K0(tonconnectsession2.manifest.url, false), 14, f6cVar);
                            int i13 = j6c.t6;
                            m7c.X(v4, i13, f6cVar);
                            v4.setGravity(3);
                            v4.setSingleLine(true);
                            v4.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout9.addView(v4, zdf.o(-1, -2));
                            linearLayout8.addView(linearLayout9, zdf.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout7.addView(linearLayout8, zdf.o(-1, 56));
                            LinearLayout linearLayout10 = new LinearLayout(context);
                            linearLayout10.setOrientation(1);
                            linearLayout10.setPadding(cm.M(20.0f), cm.M(16.0f), cm.M(20.0f), cm.M(16.0f));
                            int M3 = cm.M(16.0f);
                            int i14 = j6c.X5;
                            ShapeDrawable Y = j6c.Y(M3, j6c.u0(i14, f6cVar));
                            i7c M4 = m7c.M(i14);
                            linearLayout10.setBackground(Y);
                            m7c.j(linearLayout10, Y, M4, null, f6cVar);
                            if (equals2) {
                                M0 = jSONObject.optString("text");
                                i4 = 14;
                            } else {
                                M0 = on6.M0(2131742700, null);
                                i4 = 16;
                            }
                            TextView v5 = wf5.v(context, M0, i4, f6cVar);
                            v5.setGravity(3);
                            v5.setTextIsSelectable(equals2);
                            if (equals2) {
                                TextView v6 = wf5.v(context, on6.M0(2131742505, null), 14, f6cVar);
                                v6.setGravity(3);
                                v6.setTypeface(cm.o());
                                m7c.X(v6, j6c.F6, f6cVar);
                                linearLayout10.addView(v6, zdf.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v5.setTypeface(Typeface.MONOSPACE);
                                i5 = -1;
                                i6 = -2;
                            } else {
                                LinearLayout linearLayout11 = new LinearLayout(context);
                                linearLayout11.setGravity(16);
                                TextView v7 = wf5.v(context, "!", 12, f6cVar);
                                v7.setTypeface(cm.o());
                                v7.setTextColor(-1);
                                int M5 = cm.M(8.0f);
                                int i15 = j6c.k7;
                                ShapeDrawable Y2 = j6c.Y(M5, j6c.u0(i15, f6cVar));
                                i7c M6 = m7c.M(i15);
                                v7.setBackground(Y2);
                                m7c.j(v7, Y2, M6, null, f6cVar);
                                linearLayout11.addView(v7, zdf.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v8 = wf5.v(context, on6.M0(2131742701, null), 14, f6cVar);
                                v8.setGravity(3);
                                v8.setTypeface(cm.o());
                                i5 = -1;
                                i6 = -2;
                                linearLayout11.addView(v8, zdf.o(-1, -2));
                                linearLayout10.addView(linearLayout11, zdf.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout10.addView(v5, zdf.o(i5, i6));
                            if (equals2) {
                                v5.setOnClickListener(new i65(jSONObject, mx7Var2, f6cVar, (byte) 3));
                            }
                            bo3 bo3Var2 = new bo3(context, (byte) 1);
                            bo3Var2.addView(linearLayout10);
                            linearLayout7.addView(bo3Var2, zdf.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            lx7 lx7Var3 = new lx7(context);
                            lx7Var3.getContent().addView(linearLayout7, zdf.c(-2.0f, -1));
                            mx7Var2.x0(lx7Var3);
                            LinearLayout k4 = le9.k(context, 1);
                            if (equals2) {
                                TextView v9 = wf5.v(context, on6.M0(2131742524, null), 14, f6cVar);
                                v9.setGravity(3);
                                m7c.X(v9, i13, f6cVar);
                                k4.addView(v9, zdf.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout12 = new LinearLayout(context);
                            linearLayout12.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
                            f71 f71Var2 = new f71(f6cVar, context, true);
                            f71Var2.setRoundRadius(24);
                            f71Var2.e();
                            f71Var2.setText(on6.M0(2131752564, null));
                            f71 f2 = cyb.f(24, f6cVar, context, true);
                            f2.setText(on6.M0(2131742507, null));
                            f2.setEnabled(false);
                            linearLayout12.addView(f71Var2, zdf.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout12.addView(f2, zdf.m(1.0f, 0, 44, 6, 0, 0));
                            k4.addView(linearLayout12);
                            mx7Var2.A0(k4);
                            byte b9 = 1;
                            mx7Var2.A0 = new su(sf5Var2, b9);
                            dn4 dn4Var = new dn4((Object) bo3Var2, (Object) sf5Var2, (Object) f2, (byte) 14);
                            bo3Var2.getViewTreeObserver().addOnScrollChangedListener(new pd(dn4Var, b9));
                            final byte b10 = 0;
                            bo3Var2.getViewTreeObserver().addOnGlobalLayoutListener(new hf5(dn4Var, b10));
                            final if5 if5Var = new if5(f2, f71Var2, wf5Var4, sf5Var2, mx7Var2, f6cVar, dn4Var);
                            f2.setOnClickListener(new View.OnClickListener() { // from class: jf5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b11 = b10;
                                    if5 if5Var2 = if5Var;
                                    switch (b11) {
                                        case 0:
                                            if5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            if5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final byte b11 = 1;
                            f71Var2.setOnClickListener(new View.OnClickListener() { // from class: jf5
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b112 = b11;
                                    if5 if5Var2 = if5Var;
                                    switch (b112) {
                                        case 0:
                                            if5Var2.a(Boolean.FALSE);
                                            break;
                                        default:
                                            if5Var2.a(Boolean.TRUE);
                                            break;
                                    }
                                }
                            });
                            final boolean[] zArr3 = {false};
                            final qf5 qf5Var2 = new qf5(zArr3, sf5Var2, mx7Var2, b10);
                            sf5Var2.r = new ff5(mx7Var2, b10);
                            final byte b12 = 1;
                            mx7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: gf5
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b92 = b12;
                                    uh6 uh6Var2 = uh6Var;
                                    sf5 sf5Var4 = sf5Var2;
                                    wf5 wf5Var42 = wf5Var4;
                                    Runnable runnable = qf5Var2;
                                    boolean[] zArr32 = zArr3;
                                    qf5 qf5Var22 = (qf5) runnable;
                                    switch (b92) {
                                        case 0:
                                            zArr32[0] = true;
                                            cm.r(qf5Var22);
                                            wf5Var42.u(sf5Var4);
                                            if (uh6Var2 != null) {
                                                uh6Var2.run();
                                                break;
                                            }
                                            break;
                                        default:
                                            zArr32[0] = true;
                                            cm.r(qf5Var22);
                                            wf5Var42.u(sf5Var4);
                                            if (uh6Var2 != null) {
                                                uh6Var2.run();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            });
                            mx7Var2.show();
                            cm.g3(qf5Var2, Math.max(0L, i9 - wf5Var4.f.getCurrentTime()) * 1000);
                            break;
                        } catch (JSONException e) {
                            wf5Var4.u(sf5Var2);
                            d51.c0(wf5.h("display signing data", e));
                            return;
                        }
                    }
                } else if (str2 != null) {
                    d51.c0(str2);
                    break;
                }
                break;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                k21 k21Var = (k21) obj5;
                ep7 ep7Var = (ep7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.G1;
                if (k21Var != null) {
                    k21Var.b();
                }
                if (user2 != null) {
                    ep7Var.j4(user2, false, false);
                    ep7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i7, user.id, tL_error);
                break;
            case 2:
                bi6 bi6Var = (bi6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = bi6Var.a;
                bi6Var.h = -1;
                if (!bi6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        bi6Var.c();
                        if (bi6Var.a()) {
                            bi6.d().g0(tL_error2, false);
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
                                    if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(bi6Var.b).getCurrentTime()) {
                                        if (bi6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                            bi6Var.c();
                                            wf5.q(bi6Var.a, bi6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new uh6(bi6Var, str7, (byte) 1));
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        int i16 = this.b;
                        if (i16 < 10) {
                            tj7 tj7Var = new tj7((Object) bi6Var, (Object) str5, (Object) str6, (Object) str7, i16, (byte) 20);
                            bi6Var.j = tj7Var;
                            cm.g3(tj7Var, 500L);
                            break;
                        } else {
                            bi6Var.c();
                            if (bi6Var.a()) {
                                d51.c0(on6.M0(2131742426, null));
                                break;
                            }
                        }
                    }
                } else {
                    bi6Var.c();
                    break;
                }
                break;
            case 3:
                rvc rvcVar = (rvc) obj4;
                f63 f63Var = (f63) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ee) obj5).dismiss();
                if (tL_error3 != null) {
                    rvcVar.a(null, tL_error3.text);
                    break;
                } else {
                    try {
                        try {
                            f63Var.c(context2, new q53(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new ve8(new pp1(rvcVar, context2, i7, b2)));
                            break;
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                            cm.f3(new tc5(rvcVar, e2, (byte) 2));
                            return;
                        }
                    } catch (Exception e3) {
                        pj4.g(e3, true);
                        rvcVar.a(null, e3.getMessage());
                        return;
                    }
                }
            default:
                f71 f71Var3 = (f71) obj6;
                jz0 jz0Var = (jz0) obj5;
                View view = (View) obj4;
                pp2 pp2Var = (pp2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                f71Var3.setLoading(false);
                if (!(urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted)) {
                    FrameLayout frameLayout = jz0Var.H;
                    if (tL_error4 != null) {
                        wz8.v(frameLayout, jz0Var.K0, tL_error4, false);
                        break;
                    } else {
                        new d51(frameLayout, jz0Var.K0).f0("NO_TOKEN", false);
                        break;
                    }
                } else {
                    String queryParameter = Uri.parse("?" + Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url).getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new d51(jz0Var.H, jz0Var.K0).f0("NO_TOKEN", false);
                        break;
                    } else {
                        int currentDatacenterId = ConnectionsManager.getInstance(i7).getCurrentDatacenterId();
                        boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                        StringBuilder p = xv2.p("wear-auth: sending /token account=", i7, " dcId=", currentDatacenterId, " isTest=");
                        p.append(isTestBackend);
                        pj4.b(p.toString());
                        Context applicationContext = view.getContext().getApplicationContext();
                        try {
                            byte[] a = xhd.a(pp2Var, queryParameter, currentDatacenterId, isTestBackend);
                            di4 di4Var = new di4(applicationContext, sa5.c);
                            String str8 = (String) pp2Var.e;
                            esd esdVar = di4Var.i;
                            rqe rqeVar = new rqe(esdVar, str8, "/tg-wear-auth/token", a);
                            esdVar.b.d(0, rqeVar);
                            g2e.a(rqeVar, ewe.e).addOnSuccessListener(new fed(pp2Var, f71Var3, b3)).addOnFailureListener(new vhd(f71Var3, b4));
                            jz0Var.dismiss();
                            break;
                        } catch (Exception e4) {
                            pj4.g(e4, true);
                            new d51(jz0Var.H, jz0Var.K0).f0(e4.getMessage(), false);
                            return;
                        }
                    }
                }
        }
    }

    public /* synthetic */ bf5(f71 f71Var, jz0 jz0Var, int i, View view, pp2 pp2Var) {
        this.c = f71Var;
        this.d = jz0Var;
        this.b = i;
        this.e = view;
        this.f = pp2Var;
    }

    public /* synthetic */ bf5(bi6 bi6Var, String str, String str2, String str3, int i) {
        this.c = bi6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public /* synthetic */ bf5(Context context, int i, c cVar, f6c f6cVar, uh6 uh6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = f6cVar;
        this.f = uh6Var;
    }

    public /* synthetic */ bf5(LaunchActivity launchActivity, k21 k21Var, ep7 ep7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = k21Var;
        this.e = ep7Var;
        this.b = i;
        this.f = user;
    }
}
