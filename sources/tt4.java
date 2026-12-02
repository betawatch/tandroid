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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class tt4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, stb stbVar) {
        int i2;
        int i3;
        String e;
        String str2;
        String str3;
        ky0 ky0Var = new ky0(1, stbVar, (Context) activity, false);
        ky0Var.I(xtb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = ol.M(80.0f);
        int i4 = xtb.Fi;
        ShapeDrawable K = xtb.K(M, xtb.v0(i4, stbVar));
        rub M2 = vub.M(i4);
        frameLayout.setBackground(K);
        vub.j(frameLayout, K, M2, null, stbVar);
        linearLayout.addView(frameLayout, tye.t(80, 80, 1, 0, 16, 0, 16));
        o79 o79Var = new o79(activity);
        o79Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        o79Var.f(i3, i2, i2, null);
        o79Var.d();
        o79Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            o79Var.setScaleX(0.86f);
            o79Var.setScaleY(0.86f);
        } else {
            o79Var.setTranslationY(ol.M(2.0f));
        }
        frameLayout.addView(o79Var, tye.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? mhc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e2 = aj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str4 = r;
        String e3 = aj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = pf6.a0(null, null, 2131750465, z00.i("@", str));
            str2 = pf6.a0(null, null, 2131750467, pf6.Q(tL_collectibleInfo.purchase_date), e3, TextUtils.isEmpty(e2) ? "" : jg4.y("(", e2, ")"));
            e = ny6.o(zg7.s1(ygc.t0).N2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = pf6.a0(null, null, 2131750469, fc8.f().e("+" + str));
            String a03 = pf6.a0(null, null, 2131750470, pf6.Q(tL_collectibleInfo.purchase_date), e3, TextUtils.isEmpty(e2) ? "" : jg4.y("(", e2, ")"));
            e = fc8.f().e("+" + str);
            str2 = a03;
            str3 = a02;
        }
        sg sgVar = e != null ? new sg(e, i, ky0Var, stbVar) : null;
        SpannableStringBuilder O2 = ol.O2(str3, -1, 0, sgVar, null);
        SpannableString spannableString = new SpannableString("TON");
        mo2 mo2Var = new mo2(R.drawable.mini_gram_16, 0);
        mo2Var.d = false;
        mo2Var.F = ol.M(13.0f);
        spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder H2 = ol.H2(ol.T2(str2), spannableString, "TON");
        na6 na6Var = new na6(activity, null);
        na6Var.setTypeface(ol.o());
        na6Var.setGravity(17);
        int i5 = xtb.j5;
        vub.X(na6Var, i5, stbVar);
        vub.G(na6Var, xtb.o6, stbVar);
        na6Var.setTextSize(1, 16.0f);
        na6Var.setText(O2);
        linearLayout.addView(na6Var, tye.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = ol.M(28.0f);
        int M4 = ol.M(28.0f);
        int i6 = xtb.Ti;
        ShapeDrawable c0 = xtb.c0(M3, M4, xtb.v0(i6, stbVar));
        rub M5 = vub.M(i6);
        frameLayout2.setBackground(c0);
        vub.j(frameLayout2, c0, M5, null, stbVar);
        af0 af0Var = new af0(activity);
        af0Var.setRoundRadius(ol.M(28.0f));
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.k(tLObject);
        af0Var.g(tLObject, oc0Var);
        frameLayout2.addView(af0Var, tye.e(28, 28, 51));
        TextView textView = new TextView(activity);
        vub.X(textView, i5, stbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(sx3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, tye.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, tye.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        vub.X(textView2, i5, stbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(H2);
        linearLayout.addView(textView2, tye.t(-1, -2, 1, 32, 0, 32, 19));
        a61 a61Var = new a61(stbVar, activity, true);
        a61Var.setRoundRadius(24);
        a61Var.i(pf6.M0(2131750466, null), false, true);
        a61Var.setOnClickListener(new ig3(activity, tL_collectibleInfo, (byte) 15));
        linearLayout.addView(a61Var, tye.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (sgVar != null) {
            a61 a61Var2 = new a61(stbVar, activity, true);
            a61Var2.setRoundRadius(24);
            a61Var2.e();
            a61Var2.i(pf6.M0(i == 0 ? 2131750468 : 2131750471, null), false, true);
            a61Var2.setOnClickListener(new ig3(sgVar, ky0Var, (byte) 16));
            linearLayout.addView(a61Var2, tye.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        ky0Var.N = linearLayout;
        ky0Var.show();
    }
}
