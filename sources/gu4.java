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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class gu4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, nvb nvbVar) {
        int i2;
        int i3;
        String f;
        String str2;
        String str3;
        qy0 qy0Var = new qy0(1, nvbVar, (Context) activity, false);
        qy0Var.H(svb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = ul.M(80.0f);
        int i4 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i4, nvbVar));
        mwb M2 = qwb.M(i4);
        frameLayout.setBackground(K);
        qwb.j(frameLayout, K, M2, null, nvbVar);
        linearLayout.addView(frameLayout, n0f.t(80, 80, 1, 0, 16, 0, 16));
        g99 g99Var = new g99(activity);
        g99Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        g99Var.f(i3, i2, i2, null);
        g99Var.d();
        g99Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            g99Var.setScaleX(0.86f);
            g99Var.setScaleY(0.86f);
        } else {
            g99Var.setTranslationY(ul.M(2.0f));
        }
        frameLayout.addView(g99Var, n0f.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? ijc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e = gj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str4 = r;
        String e2 = gj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = fg6.a0(null, null, 2131750466, f10.i("@", str));
            str2 = fg6.a0(null, null, 2131750468, fg6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : xg4.y("(", e, ")"));
            f = ez6.o(qh7.s1(uic.t0).P2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = fg6.a0(null, null, 2131750470, ud8.g().f("+" + str));
            String a03 = fg6.a0(null, null, 2131750471, fg6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : xg4.y("(", e, ")"));
            f = ud8.g().f("+" + str);
            str2 = a03;
            str3 = a02;
        }
        zg zgVar = f != null ? new zg(f, i, qy0Var, nvbVar) : null;
        SpannableStringBuilder P2 = ul.P2(str3, -1, 0, zgVar, null);
        SpannableString spannableString = new SpannableString("TON");
        ro2 ro2Var = new ro2(R.drawable.mini_gram_16, 0);
        ro2Var.d = false;
        ro2Var.F = ul.M(13.0f);
        spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder I2 = ul.I2(ul.U2(str2), spannableString, "TON");
        db6 db6Var = new db6(activity, null);
        db6Var.setTypeface(ul.o());
        db6Var.setGravity(17);
        int i5 = svb.j5;
        qwb.X(db6Var, i5, nvbVar);
        qwb.G(db6Var, svb.o6, nvbVar);
        db6Var.setTextSize(1, 16.0f);
        db6Var.setText(P2);
        linearLayout.addView(db6Var, n0f.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = ul.M(28.0f);
        int M4 = ul.M(28.0f);
        int i6 = svb.Ri;
        ShapeDrawable c0 = svb.c0(M3, M4, svb.w0(i6, nvbVar));
        mwb M5 = qwb.M(i6);
        frameLayout2.setBackground(c0);
        qwb.j(frameLayout2, c0, M5, null, nvbVar);
        gf0 gf0Var = new gf0(activity);
        gf0Var.setRoundRadius(ul.M(28.0f));
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.k(tLObject);
        gf0Var.g(tLObject, uc0Var);
        frameLayout2.addView(gf0Var, n0f.e(28, 28, 51));
        TextView textView = new TextView(activity);
        qwb.X(textView, i5, nvbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(yx3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, n0f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, n0f.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        qwb.X(textView2, i5, nvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(I2);
        linearLayout.addView(textView2, n0f.t(-1, -2, 1, 32, 0, 32, 19));
        g61 g61Var = new g61(nvbVar, activity, true);
        g61Var.setRoundRadius(24);
        g61Var.i(fg6.M0(2131750467, null), false, true);
        g61Var.setOnClickListener(new og3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(g61Var, n0f.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (zgVar != null) {
            g61 g61Var2 = new g61(nvbVar, activity, true);
            g61Var2.setRoundRadius(24);
            g61Var2.e();
            g61Var2.i(fg6.M0(i == 0 ? 2131750469 : 2131750472, null), false, true);
            g61Var2.setOnClickListener(new og3(zgVar, qy0Var, (byte) 17));
            linearLayout.addView(g61Var2, n0f.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        qy0Var.N = linearLayout;
        qy0Var.show();
    }
}
