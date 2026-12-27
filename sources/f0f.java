// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class f0f {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, bqd bqdVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = fqd.A6;
        hrd.s(imageView, i2, bqdVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, hyg.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, hyg.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        g09.w(textView, 1, 15.0f);
        hrd.X(textView, i2, bqdVar);
        textView.setText(str);
        TextView l = dd9.l(linearLayout, textView, hyg.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        l.setTextSize(1, 14.0f);
        hrd.X(l, fqd.s6, bqdVar);
        l.setText(str2);
        linearLayout.addView(l, hyg.o(-1, -2));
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
        return j >= 1000000000 ? c.r("Grams", oo6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749149) : c.y(j, false);
    }

    public static String d(long j) {
        if (b == null) {
            DecimalFormat decimalFormat = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
            b = decimalFormat;
            decimalFormat.setRoundingMode(RoundingMode.DOWN);
        }
        return b.format(BigDecimal.valueOf(j, 9));
    }

    public static String e(long j, boolean z) {
        long abs = Math.abs(j);
        String d = abs >= 10000000 ? d(abs) : c.u(abs, false);
        return j < 0 ? w50.i("−", d) : (!z || j <= 0) ? d : w50.i("+", d);
    }

    public static SpannableStringBuilder f(String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        gr2 gr2Var = new gr2(z ? R.drawable.mini_gram_16 : R.drawable.wallet_gram_small, 2);
        gr2Var.d = z;
        gr2Var.c(an.M(16.0f));
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView g(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_gram_earnings);
        imageView.setColorFilter(-1);
        imageView.setBackground(fqd.J(an.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout h(int i, bqd bqdVar, Context context) {
        LinearLayout j = dd9.j(context, 1);
        j.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        j.addView(new gxe(q28.u1, context, false), hyg.t(q28.u1, q28.u1, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        rw2.t(textView, 1, 24.0f);
        g09.y(textView, fqd.A6, bqdVar, null, i);
        j.addView(textView, hyg.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return j;
    }

    public static void i(Context context, int i, bqd bqdVar, Runnable runnable) {
        d01 h = dd9.h(1, bqdVar, context, false);
        TL_wallet.walletStakingInfo d = bf5.e(i).d();
        LinearLayout h2 = h(2131742377, bqdVar, context);
        if (d != null) {
            h2.addView(a(context, R.drawable.outline_gram_24, oo6.M0(2131742402, null), oo6.a0(null, null, 2131742401, b(d.apr)), bqdVar), hyg.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        }
        h2.addView(a(context, R.drawable.menu_feature_withdrawals, oo6.M0(2131742400, null), oo6.M0(2131742399, null), bqdVar), hyg.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        y71 g = uwb.g(24, bqdVar, context, true);
        g.i(runnable != null ? oo6.M0(2131742403, null) : hdb.k2(oo6.M0(2131743337, null)), false, true);
        g.setOnClickListener(new nw9(h, runnable, (byte) 2));
        h2.addView(g, hyg.t(-1, 48, 55, 8, 24, 8, 12));
        h.Q = h2;
        h.show();
    }

    public static SpannableStringBuilder j(int i, SpannableStringBuilder spannableStringBuilder, long j, boolean z, bqd bqdVar) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        CharSequence s = c.F(i).s(Math.abs(j), z);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append(s);
            spannableStringBuilder2.setSpan(new yw4(fqd.t6, bqdVar), length, spannableStringBuilder2.length(), 33);
        }
        return spannableStringBuilder2;
    }

    public static SpannableStringBuilder k(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        gr2 gr2Var = new gr2(2, new e0f(i, z));
        gr2Var.d = false;
        gr2Var.c(an.M(18.0f));
        gr2Var.I = an.M(23.67f);
        spannableStringBuilder.setSpan(gr2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static long l(double d, long j) {
        if (j <= 0 || d <= 0.0d || Double.isInfinite(d)) {
            return 0L;
        }
        return BigDecimal.valueOf(j).multiply(BigDecimal.valueOf(d)).setScale(0, RoundingMode.HALF_UP).longValue();
    }
}
