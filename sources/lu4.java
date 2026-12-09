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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class lu4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, iwb iwbVar) {
        int i2;
        int i3;
        String f;
        String str2;
        String str3;
        vy0 vy0Var = new vy0(1, iwbVar, (Context) activity, false);
        vy0Var.I(nwb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(80.0f);
        int i4 = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.w0(i4, iwbVar));
        hxb M2 = lxb.M(i4);
        frameLayout.setBackground(K);
        lxb.j(frameLayout, K, M2, null, iwbVar);
        linearLayout.addView(frameLayout, k1f.t(80, 80, 1, 0, 16, 0, 16));
        la9 la9Var = new la9(activity);
        la9Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        la9Var.f(i3, i2, i2, null);
        la9Var.d();
        la9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            la9Var.setScaleX(0.86f);
            la9Var.setScaleY(0.86f);
        } else {
            la9Var.setTranslationY(bm.M(2.0f));
        }
        frameLayout.addView(la9Var, k1f.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? bkc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e = lj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str4 = r;
        String e2 = lj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = kh6.a0(null, null, 2131750466, k10.i("@", str));
            str2 = kh6.a0(null, null, 2131750468, kh6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : bh4.y("(", e, ")"));
            f = j07.o(xi7.s1(njc.t0).P2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = kh6.a0(null, null, 2131750470, ze8.g().f("+" + str));
            String a03 = kh6.a0(null, null, 2131750471, kh6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : bh4.y("(", e, ")"));
            f = ze8.g().f("+" + str);
            str2 = a03;
            str3 = a02;
        }
        fh fhVar = f != null ? new fh(f, i, vy0Var, iwbVar) : null;
        SpannableStringBuilder Q2 = bm.Q2(str3, -1, 0, fhVar, null);
        SpannableString spannableString = new SpannableString("TON");
        wo2 wo2Var = new wo2(R.drawable.mini_gram_16, 0);
        wo2Var.d = false;
        wo2Var.F = bm.M(13.0f);
        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder J2 = bm.J2(bm.V2(str2), spannableString, "TON");
        ic6 ic6Var = new ic6(activity, null);
        ic6Var.setTypeface(bm.o());
        ic6Var.setGravity(17);
        int i5 = nwb.j5;
        lxb.X(ic6Var, i5, iwbVar);
        lxb.G(ic6Var, nwb.o6, iwbVar);
        ic6Var.setTextSize(1, 16.0f);
        ic6Var.setText(Q2);
        linearLayout.addView(ic6Var, k1f.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = bm.M(28.0f);
        int M4 = bm.M(28.0f);
        int i6 = nwb.Ri;
        ShapeDrawable c0 = nwb.c0(M3, M4, nwb.w0(i6, iwbVar));
        hxb M5 = lxb.M(i6);
        frameLayout2.setBackground(c0);
        lxb.j(frameLayout2, c0, M5, null, iwbVar);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setRoundRadius(bm.M(28.0f));
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.k(tLObject);
        lf0Var.g(tLObject, zc0Var);
        frameLayout2.addView(lf0Var, k1f.e(28, 28, 51));
        TextView textView = new TextView(activity);
        lxb.X(textView, i5, iwbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(dy3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, k1f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, k1f.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        lxb.X(textView2, i5, iwbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(J2);
        linearLayout.addView(textView2, k1f.t(-1, -2, 1, 32, 0, 32, 19));
        l61 l61Var = new l61(iwbVar, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(kh6.M0(2131750467, null), false, true);
        l61Var.setOnClickListener(new tg3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(l61Var, k1f.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (fhVar != null) {
            l61 l61Var2 = new l61(iwbVar, activity, true);
            l61Var2.setRoundRadius(24);
            l61Var2.e();
            l61Var2.i(kh6.M0(i == 0 ? 2131750469 : 2131750472, null), false, true);
            l61Var2.setOnClickListener(new tg3(fhVar, vy0Var, (byte) 17));
            linearLayout.addView(l61Var2, k1f.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        vy0Var.N = linearLayout;
        vy0Var.show();
    }
}
