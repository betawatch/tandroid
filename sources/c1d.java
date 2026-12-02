// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class c1d {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, stb stbVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = xtb.G6;
        vub.s(imageView, i2, stbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, tye.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, tye.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        op8.v(textView, 1, 15.0f);
        vub.X(textView, i2, stbVar);
        textView.setText(str);
        TextView m = op8.m(linearLayout, textView, tye.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        m.setTextSize(1, 14.0f);
        vub.X(m, xtb.y6, stbVar);
        m.setText(str2);
        linearLayout.addView(m, tye.o(-1, -2));
        return frameLayout;
    }

    public static String b(double d) {
        if (a == null) {
            DecimalFormat decimalFormat = new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US));
            a = decimalFormat;
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        }
        return a.format(Math.max(0.0d, d) * 100.0d) + "%";
    }

    public static SpannableStringBuilder c(long j) {
        return j >= 1000000000 ? c.p("Grams", pf6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749253) : c.w(j, false);
    }

    public static String d(long j) {
        if (b == null) {
            DecimalFormat decimalFormat = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
            b = decimalFormat;
            decimalFormat.setRoundingMode(RoundingMode.DOWN);
        }
        return b.format(BigDecimal.valueOf(j, 9));
    }

    public static SpannableStringBuilder e(String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        mo2 mo2Var = new mo2(z ? R.drawable.mini_gram_16 : R.drawable.wallet_gram_small, 2);
        mo2Var.d = z;
        mo2Var.c(ol.M(16.0f));
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView f(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_gram_earnings);
        imageView.setColorFilter(-1);
        imageView.setBackground(xtb.L(ol.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout g(int i, stb stbVar, Context context) {
        LinearLayout j = dn9.j(context, 1);
        j.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        j.addView(new fyc(es7.u1, context, false), tye.t(es7.u1, es7.u1, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        wt2.t(textView, 1, 24.0f);
        op8.x(textView, xtb.G6, stbVar, null, i);
        j.addView(textView, tye.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return j;
    }

    public static void h(Context context, int i, stb stbVar, gvc gvcVar) {
        ky0 h = dn9.h(1, stbVar, context, false);
        TL_wallet.walletStakingInfo b2 = z65.c(i).b();
        String b3 = b(b2 != null ? b2.apr : 0.0d);
        LinearLayout g = g(2131742575, stbVar, context);
        g.addView(a(context, R.drawable.outline_gram_24, pf6.M0(2131742597, null), pf6.a0(null, null, 2131742596, b3), stbVar), tye.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        g.addView(a(context, R.drawable.menu_feature_withdrawals, pf6.M0(2131742595, null), pf6.M0(2131742594, null), stbVar), tye.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        a61 i2 = utb.i(24, stbVar, context, true);
        i2.i(gvcVar != null ? pf6.M0(2131742598, null) : q0b.f2(pf6.M0(2131743529, null)), false, true);
        i2.setOnClickListener(new aob(h, gvcVar, (byte) 24));
        g.addView(i2, tye.t(-1, 48, 55, 8, 24, 8, 12));
        h.N = g;
        h.show();
    }

    public static SpannableStringBuilder i(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        mo2 mo2Var = new mo2(2, new b1d(i, z));
        mo2Var.d = false;
        mo2Var.c(ol.M(18.0f));
        mo2Var.F = ol.M(23.67f);
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static long j(double d, long j) {
        if (j <= 0 || d <= 0.0d || Double.isInfinite(d)) {
            return 0L;
        }
        return BigDecimal.valueOf(j).multiply(BigDecimal.valueOf(d)).setScale(0, RoundingMode.HALF_UP).longValue();
    }
}
