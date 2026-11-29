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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class ds4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, wqb wqbVar) {
        int i2;
        int i3;
        String e;
        String str2;
        String str3;
        my0 my0Var = new my0(1, wqbVar, (Context) activity, false);
        my0Var.L(brb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int L = hm.L(80.0f);
        int i4 = brb.Fi;
        ShapeDrawable K = brb.K(L, brb.v0(i4, wqbVar));
        wrb M = asb.M(i4);
        frameLayout.setBackground(K);
        asb.j(frameLayout, K, M, null, wqbVar);
        linearLayout.addView(frameLayout, dve.t(80, 80, 1, 0, 16, 0, 16));
        t49 t49Var = new t49(activity);
        t49Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        t49Var.f(i3, i2, i2, null);
        t49Var.d();
        t49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            t49Var.setScaleX(0.86f);
            t49Var.setScaleY(0.86f);
        } else {
            t49Var.setTranslationY(hm.L(2.0f));
        }
        frameLayout.addView(t49Var, dve.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? nec.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e2 = dj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str4 = r;
        String e3 = dj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = nd6.a0(null, null, 2131750441, b10.i("@", str));
            str2 = nd6.a0(null, null, 2131750443, nd6.Q(tL_collectibleInfo.purchase_date), e3, TextUtils.isEmpty(e2) ? "" : te4.y("(", e2, ")"));
            e = ow6.o(ye7.t1(aec.t0).N2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = nd6.a0(null, null, 2131750445, o98.f().e("+" + str));
            String a03 = nd6.a0(null, null, 2131750446, nd6.Q(tL_collectibleInfo.purchase_date), e3, TextUtils.isEmpty(e2) ? "" : te4.y("(", e2, ")"));
            e = o98.f().e("+" + str);
            str2 = a03;
            str3 = a02;
        }
        lh lhVar = e != null ? new lh(e, i, my0Var, wqbVar) : null;
        SpannableStringBuilder N2 = hm.N2(str3, -1, 0, lhVar, null);
        SpannableString spannableString = new SpannableString("TON");
        do2 do2Var = new do2(R.drawable.mini_gram_16, 0);
        do2Var.d = false;
        do2Var.F = hm.L(13.0f);
        spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder G2 = hm.G2(hm.S2(str2), spannableString, "TON");
        n86 n86Var = new n86(activity, null);
        n86Var.setTypeface(hm.o());
        n86Var.setGravity(17);
        int i5 = brb.j5;
        asb.X(n86Var, i5, wqbVar);
        asb.G(n86Var, brb.o6, wqbVar);
        n86Var.setTextSize(1, 16.0f);
        n86Var.setText(N2);
        linearLayout.addView(n86Var, dve.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int L2 = hm.L(28.0f);
        int L3 = hm.L(28.0f);
        int i6 = brb.Ti;
        ShapeDrawable c0 = brb.c0(L2, L3, brb.v0(i6, wqbVar));
        wrb M2 = asb.M(i6);
        frameLayout2.setBackground(c0);
        asb.j(frameLayout2, c0, M2, null, wqbVar);
        df0 df0Var = new df0(activity);
        df0Var.setRoundRadius(hm.L(28.0f));
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(tLObject);
        df0Var.g(tLObject, rc0Var);
        frameLayout2.addView(df0Var, dve.e(28, 28, 51));
        TextView textView = new TextView(activity);
        asb.X(textView, i5, wqbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(uw3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, dve.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, dve.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        asb.X(textView2, i5, wqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(G2);
        linearLayout.addView(textView2, dve.t(-1, -2, 1, 32, 0, 32, 19));
        c61 c61Var = new c61(wqbVar, activity, true);
        c61Var.setRoundRadius(24);
        c61Var.i(nd6.M0(2131750442, null), false, true);
        c61Var.setOnClickListener(new sf3(activity, tL_collectibleInfo, (byte) 15));
        linearLayout.addView(c61Var, dve.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (lhVar != null) {
            c61 c61Var2 = new c61(wqbVar, activity, true);
            c61Var2.setRoundRadius(24);
            c61Var2.e();
            c61Var2.i(nd6.M0(i == 0 ? 2131750444 : 2131750447, null), false, true);
            c61Var2.setOnClickListener(new sf3(lhVar, my0Var, (byte) 16));
            linearLayout.addView(c61Var2, dve.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        my0Var.O = linearLayout;
        my0Var.show();
    }
}
