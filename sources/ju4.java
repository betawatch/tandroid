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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class ju4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, ewb ewbVar) {
        int i2;
        int i3;
        String f;
        String str2;
        String str3;
        vy0 vy0Var = new vy0(1, ewbVar, (Context) activity, false);
        vy0Var.H(jwb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = am.M(80.0f);
        int i4 = jwb.Di;
        ShapeDrawable K = jwb.K(M, jwb.w0(i4, ewbVar));
        dxb M2 = hxb.M(i4);
        frameLayout.setBackground(K);
        hxb.j(frameLayout, K, M2, null, ewbVar);
        linearLayout.addView(frameLayout, b1f.t(80, 80, 1, 0, 16, 0, 16));
        ca9 ca9Var = new ca9(activity);
        ca9Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        ca9Var.f(i3, i2, i2, null);
        ca9Var.d();
        ca9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            ca9Var.setScaleX(0.86f);
            ca9Var.setScaleY(0.86f);
        } else {
            ca9Var.setTranslationY(am.M(2.0f));
        }
        frameLayout.addView(ca9Var, b1f.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? rjc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e = mj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str4 = r;
        String e2 = mj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = jh6.a0(null, null, 2131750467, j10.i("@", str));
            str2 = jh6.a0(null, null, 2131750469, jh6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : ah4.y("(", e, ")"));
            f = xz6.o(li7.s1(djc.t0).P2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = jh6.a0(null, null, 2131750471, qe8.g().f("+" + str));
            String a03 = jh6.a0(null, null, 2131750472, jh6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : ah4.y("(", e, ")"));
            f = qe8.g().f("+" + str);
            str2 = a03;
            str3 = a02;
        }
        eh ehVar = f != null ? new eh(f, i, vy0Var, ewbVar) : null;
        SpannableStringBuilder Q2 = am.Q2(str3, -1, 0, ehVar, null);
        SpannableString spannableString = new SpannableString("TON");
        wo2 wo2Var = new wo2(R.drawable.mini_gram_16, 0);
        wo2Var.d = false;
        wo2Var.F = am.M(13.0f);
        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder J2 = am.J2(am.V2(str2), spannableString, "TON");
        hc6 hc6Var = new hc6(activity, null);
        hc6Var.setTypeface(am.o());
        hc6Var.setGravity(17);
        int i5 = jwb.j5;
        hxb.X(hc6Var, i5, ewbVar);
        hxb.G(hc6Var, jwb.o6, ewbVar);
        hc6Var.setTextSize(1, 16.0f);
        hc6Var.setText(Q2);
        linearLayout.addView(hc6Var, b1f.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = am.M(28.0f);
        int M4 = am.M(28.0f);
        int i6 = jwb.Ri;
        ShapeDrawable c0 = jwb.c0(M3, M4, jwb.w0(i6, ewbVar));
        dxb M5 = hxb.M(i6);
        frameLayout2.setBackground(c0);
        hxb.j(frameLayout2, c0, M5, null, ewbVar);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setRoundRadius(am.M(28.0f));
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.k(tLObject);
        lf0Var.g(tLObject, zc0Var);
        frameLayout2.addView(lf0Var, b1f.e(28, 28, 51));
        TextView textView = new TextView(activity);
        hxb.X(textView, i5, ewbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(ay3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, b1f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, b1f.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        hxb.X(textView2, i5, ewbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(J2);
        linearLayout.addView(textView2, b1f.t(-1, -2, 1, 32, 0, 32, 19));
        l61 l61Var = new l61(ewbVar, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(jh6.M0(2131750468, null), false, true);
        l61Var.setOnClickListener(new sg3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(l61Var, b1f.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (ehVar != null) {
            l61 l61Var2 = new l61(ewbVar, activity, true);
            l61Var2.setRoundRadius(24);
            l61Var2.e();
            l61Var2.i(jh6.M0(i == 0 ? 2131750470 : 2131750473, null), false, true);
            l61Var2.setOnClickListener(new sg3(ehVar, vy0Var, (byte) 17));
            linearLayout.addView(l61Var2, b1f.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        vy0Var.N = linearLayout;
        vy0Var.show();
    }
}
