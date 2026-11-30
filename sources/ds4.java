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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class ds4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, trb trbVar) {
        int i2;
        int i3;
        String e;
        String str2;
        String str3;
        nx0 nx0Var = new nx0(1, trbVar, (Context) activity, false);
        nx0Var.L(xrb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = hl.M(80.0f);
        int i4 = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.v0(i4, trbVar));
        rsb M2 = vsb.M(i4);
        frameLayout.setBackground(K);
        vsb.j(frameLayout, K, M2, null, trbVar);
        linearLayout.addView(frameLayout, rwe.t(80, 80, 1, 0, 16, 0, 16));
        s59 s59Var = new s59(activity);
        s59Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        s59Var.f(i3, i2, i2, null);
        s59Var.d();
        s59Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            s59Var.setScaleX(0.86f);
            s59Var.setScaleY(0.86f);
        } else {
            s59Var.setTranslationY(hl.M(2.0f));
        }
        frameLayout.addView(s59Var, rwe.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? jfc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e2 = di0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str4 = r;
        String e3 = di0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = xd6.a0(null, null, 2131750465, b00.i("@", str));
            str2 = xd6.a0(null, null, 2131750467, xd6.Q(tL_collectibleInfo.purchase_date), e3, TextUtils.isEmpty(e2) ? "" : uv6.o("(", e2, ")"));
            e = uv6.p(ef7.s1(wec.t0).N2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = xd6.a0(null, null, 2131750469, ka8.f().e("+" + str));
            String a03 = xd6.a0(null, null, 2131750470, xd6.Q(tL_collectibleInfo.purchase_date), e3, TextUtils.isEmpty(e2) ? "" : uv6.o("(", e2, ")"));
            e = ka8.f().e("+" + str);
            str2 = a03;
            str3 = a02;
        }
        lg lgVar = e != null ? new lg(e, i, nx0Var, trbVar) : null;
        SpannableStringBuilder O2 = hl.O2(str3, -1, 0, lgVar, null);
        SpannableString spannableString = new SpannableString("TON");
        gn2 gn2Var = new gn2(R.drawable.mini_gram_16, 0);
        gn2Var.d = false;
        gn2Var.F = hl.M(13.0f);
        spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder H2 = hl.H2(hl.T2(str2), spannableString, "TON");
        v86 v86Var = new v86(activity, null);
        v86Var.setTypeface(hl.o());
        v86Var.setGravity(17);
        int i5 = xrb.j5;
        vsb.X(v86Var, i5, trbVar);
        vsb.G(v86Var, xrb.o6, trbVar);
        v86Var.setTextSize(1, 16.0f);
        v86Var.setText(O2);
        linearLayout.addView(v86Var, rwe.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = hl.M(28.0f);
        int M4 = hl.M(28.0f);
        int i6 = xrb.Ti;
        ShapeDrawable c0 = xrb.c0(M3, M4, xrb.v0(i6, trbVar));
        rsb M5 = vsb.M(i6);
        frameLayout2.setBackground(c0);
        vsb.j(frameLayout2, c0, M5, null, trbVar);
        de0 de0Var = new de0(activity);
        de0Var.setRoundRadius(hl.M(28.0f));
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.k(tLObject);
        de0Var.g(tLObject, rb0Var);
        frameLayout2.addView(de0Var, rwe.e(28, 28, 51));
        TextView textView = new TextView(activity);
        vsb.X(textView, i5, trbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(bw3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, rwe.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, rwe.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        vsb.X(textView2, i5, trbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(H2);
        linearLayout.addView(textView2, rwe.t(-1, -2, 1, 32, 0, 32, 19));
        d51 d51Var = new d51(trbVar, activity, true);
        d51Var.setRoundRadius(24);
        d51Var.i(xd6.M0(2131750466, null), false, true);
        d51Var.setOnClickListener(new ve3(activity, tL_collectibleInfo, (byte) 15));
        linearLayout.addView(d51Var, rwe.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (lgVar != null) {
            d51 d51Var2 = new d51(trbVar, activity, true);
            d51Var2.setRoundRadius(24);
            d51Var2.e();
            d51Var2.i(xd6.M0(i == 0 ? 2131750468 : 2131750471, null), false, true);
            d51Var2.setOnClickListener(new ve3(lgVar, nx0Var, (byte) 16));
            linearLayout.addView(d51Var2, rwe.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        nx0Var.O = linearLayout;
        nx0Var.show();
    }
}
