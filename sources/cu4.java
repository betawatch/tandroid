// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class cu4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, hvb hvbVar) {
        int i2;
        int i3;
        String f;
        String str2;
        String str3;
        ly0 ly0Var = new ly0(1, hvbVar, (Context) activity, false);
        ly0Var.H(lvb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pl.M(80.0f);
        int i4 = lvb.Fi;
        ShapeDrawable K = lvb.K(M, lvb.v0(i4, hvbVar));
        fwb M2 = jwb.M(i4);
        frameLayout.setBackground(K);
        jwb.j(frameLayout, K, M2, null, hvbVar);
        linearLayout.addView(frameLayout, j0f.t(80, 80, 1, 0, 16, 0, 16));
        x89 x89Var = new x89(activity);
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        x89Var.f(i3, i2, i2, null);
        x89Var.d();
        x89Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            x89Var.setScaleX(0.86f);
            x89Var.setScaleY(0.86f);
        } else {
            x89Var.setTranslationY(pl.M(2.0f));
        }
        frameLayout.addView(x89Var, j0f.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? bjc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e = bj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str4 = r;
        String e2 = bj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = ag6.a0(null, null, 2131750465, a10.i("@", str));
            str2 = ag6.a0(null, null, 2131750467, ag6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : wx6.o("(", e, ")"));
            f = wx6.p(kh7.s1(nic.t0).P2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = ag6.a0(null, null, 2131750469, nd8.g().f("+" + str));
            String a03 = ag6.a0(null, null, 2131750470, ag6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : wx6.o("(", e, ")"));
            f = nd8.g().f("+" + str);
            str2 = a03;
            str3 = a02;
        }
        tg tgVar = f != null ? new tg(f, i, ly0Var, hvbVar) : null;
        SpannableStringBuilder P2 = pl.P2(str3, -1, 0, tgVar, null);
        SpannableString spannableString = new SpannableString("TON");
        no2 no2Var = new no2(R.drawable.mini_gram_16, 0);
        no2Var.d = false;
        no2Var.F = pl.M(13.0f);
        spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder I2 = pl.I2(pl.U2(str2), spannableString, "TON");
        ya6 ya6Var = new ya6(activity, null);
        ya6Var.setTypeface(pl.o());
        ya6Var.setGravity(17);
        int i5 = lvb.j5;
        jwb.X(ya6Var, i5, hvbVar);
        jwb.G(ya6Var, lvb.o6, hvbVar);
        ya6Var.setTextSize(1, 16.0f);
        ya6Var.setText(P2);
        linearLayout.addView(ya6Var, j0f.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = pl.M(28.0f);
        int M4 = pl.M(28.0f);
        int i6 = lvb.Ti;
        ShapeDrawable c0 = lvb.c0(M3, M4, lvb.v0(i6, hvbVar));
        fwb M5 = jwb.M(i6);
        frameLayout2.setBackground(c0);
        jwb.j(frameLayout2, c0, M5, null, hvbVar);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setRoundRadius(pl.M(28.0f));
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(tLObject);
        bf0Var.g(tLObject, pc0Var);
        frameLayout2.addView(bf0Var, j0f.e(28, 28, 51));
        TextView textView = new TextView(activity);
        jwb.X(textView, i5, hvbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(ux3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, j0f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, j0f.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        jwb.X(textView2, i5, hvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(I2);
        linearLayout.addView(textView2, j0f.t(-1, -2, 1, 32, 0, 32, 19));
        b61 b61Var = new b61(hvbVar, activity, true);
        b61Var.setRoundRadius(24);
        b61Var.i(ag6.M0(2131750466, null), false, true);
        b61Var.setOnClickListener(new ig3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(b61Var, j0f.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (tgVar != null) {
            b61 b61Var2 = new b61(hvbVar, activity, true);
            b61Var2.setRoundRadius(24);
            b61Var2.e();
            b61Var2.i(ag6.M0(i == 0 ? 2131750468 : 2131750471, null), false, true);
            b61Var2.setOnClickListener(new ig3(tgVar, ly0Var, (byte) 17));
            linearLayout.addView(b61Var2, j0f.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        ly0Var.N = linearLayout;
        ly0Var.show();
    }
}
