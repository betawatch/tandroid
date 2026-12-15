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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class av4 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, ayb aybVar) {
        int i2;
        int i3;
        String a0;
        String f;
        String str2;
        if (i == 0) {
            vy0 vy0Var = new vy0(1, aybVar, (Context) activity, false);
            vy0Var.I(eyb.b5);
            vy0Var.t0 = false;
            LinearLayout k = zu2.k(activity, 1);
            String o = e37.o(mj7.s1(glc.t0).P2, "/", str, new StringBuilder());
            zu4 zu4Var = new zu4(activity, str);
            k.addView(zu4Var, j3f.o(-1, sv7.b3));
            ImageView imageView = new ImageView(activity);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.ic_ab_other);
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            imageView.setBackground(eyb.c0(553648127, 1, -1));
            imageView.setContentDescription(ii6.M0(2131754834, null));
            imageView.setOnClickListener(new hi(vy0Var, imageView, aybVar, activity, tL_collectibleInfo, (byte) 8));
            zu4Var.addView(imageView, j3f.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
            mj0 h = mj0.h();
            long j = tL_collectibleInfo.amount;
            String str3 = tL_collectibleInfo.currency;
            String f2 = mj0.f(str3, h.g(str3), j, true);
            boolean z = "TON".equals(tL_collectibleInfo.crypto_currency) || "GRAM".equals(tL_collectibleInfo.crypto_currency);
            long j2 = tL_collectibleInfo.crypto_amount;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z ? o5d.f(o5d.d(j2), false) : h.e(j2, tL_collectibleInfo.crypto_currency));
            if (!TextUtils.isEmpty(f2)) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) " ≈").append((CharSequence) f2);
                spannableStringBuilder.setSpan(new fs4(eyb.t6, aybVar), length, spannableStringBuilder.length(), 33);
            }
            mtb mtbVar = new mtb(activity, aybVar);
            ltb[] ltbVarArr = new ltb[1];
            mtbVar.g(ii6.M0(2131750465, null), ii6.f0(tL_collectibleInfo.purchase_date), ltbVarArr, null);
            ltbVarArr[0].setMinWidth(bm.M(102.33f));
            mtbVar.g(ii6.M0(2131750470, null), spannableStringBuilder, null, null);
            k.addView(mtbVar, j3f.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
            o61 o61Var = new o61(aybVar, activity, true);
            o61Var.setRoundRadius(24);
            o61Var.i(ii6.M0(2131750468, null), false, true);
            o61Var.setOnClickListener(new c0(o, vy0Var, aybVar, (byte) 29));
            k.addView(o61Var, j3f.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
            vy0Var.N = k;
            vy0Var.show();
            return;
        }
        vy0 vy0Var2 = new vy0(1, aybVar, (Context) activity, false);
        vy0Var2.I(eyb.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(80.0f);
        int i4 = eyb.xi;
        ShapeDrawable H = eyb.H(M, eyb.u0(i4, aybVar));
        czb M2 = gzb.M(i4);
        frameLayout.setBackground(H);
        gzb.j(frameLayout, H, M2, null, aybVar);
        linearLayout.addView(frameLayout, j3f.t(80, 80, 1, 0, 16, 0, 16));
        hb9 hb9Var = new hb9(activity);
        hb9Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        hb9Var.f(i3, i2, i2, null);
        hb9Var.d();
        hb9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            hb9Var.setScaleX(0.86f);
            hb9Var.setScaleY(0.86f);
        } else {
            hb9Var.setTranslationY(bm.M(2.0f));
        }
        frameLayout.addView(hb9Var, j3f.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? tlc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e = mj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String e2 = mj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a02 = ii6.a0(null, null, 2131750464, o40.j("@", str));
            a0 = ii6.a0(null, null, 2131750467, ii6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : jo4.x("(", e, ")"));
            f = e37.o(mj7.s1(glc.t0).P2, "/", str, new StringBuilder());
            str2 = a02;
        } else {
            if (i != 1) {
                return;
            }
            String a03 = ii6.a0(null, null, 2131750471, wf8.g().f("+" + str));
            a0 = ii6.a0(null, null, 2131750472, ii6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : jo4.x("(", e, ")"));
            f = wf8.g().f("+" + str);
            str2 = a03;
        }
        fh fhVar = f != null ? new fh(f, i, vy0Var2, aybVar) : null;
        SpannableStringBuilder Q2 = bm.Q2(str2, -1, 0, fhVar, null);
        SpannableString spannableString = new SpannableString("TON");
        ip2 ip2Var = new ip2(R.drawable.mini_gram_16, 0);
        ip2Var.d = false;
        ip2Var.F = bm.M(13.0f);
        spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder J2 = bm.J2(bm.V2(a0), spannableString, "TON");
        gd6 gd6Var = new gd6(activity, null);
        gd6Var.setTypeface(bm.o());
        gd6Var.setGravity(17);
        int i5 = eyb.d5;
        gzb.X(gd6Var, i5, aybVar);
        gzb.G(gd6Var, eyb.i6, aybVar);
        gd6Var.setTextSize(1, 16.0f);
        gd6Var.setText(Q2);
        linearLayout.addView(gd6Var, j3f.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = bm.M(28.0f);
        int M4 = bm.M(28.0f);
        int i6 = eyb.Li;
        ShapeDrawable Z = eyb.Z(M3, M4, eyb.u0(i6, aybVar));
        czb M5 = gzb.M(i6);
        frameLayout2.setBackground(Z);
        gzb.j(frameLayout2, Z, M5, null, aybVar);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.k(tLObject);
        mf0Var.g(tLObject, ad0Var);
        frameLayout2.addView(mf0Var, j3f.e(28, 28, 51));
        TextView textView = new TextView(activity);
        gzb.X(textView, i5, aybVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(ry3.m(r, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, j3f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, j3f.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        gzb.X(textView2, i5, aybVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(J2);
        linearLayout.addView(textView2, j3f.t(-1, -2, 1, 32, 0, 32, 19));
        o61 o61Var2 = new o61(aybVar, activity, true);
        o61Var2.setRoundRadius(24);
        o61Var2.i(ii6.M0(2131750466, null), false, true);
        o61Var2.setOnClickListener(new eh3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(o61Var2, j3f.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (fhVar != null) {
            o61 o61Var3 = new o61(aybVar, activity, true);
            o61Var3.setRoundRadius(24);
            o61Var3.e();
            o61Var3.i(ii6.M0(i == 0 ? 2131750468 : 2131750473, null), false, true);
            o61Var3.setOnClickListener(new eh3(fhVar, vy0Var2, (byte) 17));
            linearLayout.addView(o61Var3, j3f.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        vy0Var2.N = linearLayout;
        vy0Var2.show();
    }
}
