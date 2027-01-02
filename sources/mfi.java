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
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class mfi {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, ave aveVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = eve.A6;
        fwe.s(imageView, i2, aveVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, f2i.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, f2i.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        qm8.w(textView, 1, 15.0f);
        fwe.X(textView, i2, aveVar);
        textView.setText(str);
        TextView i3 = dja.i(linearLayout, textView, f2i.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        i3.setTextSize(1, 14.0f);
        fwe.X(i3, eve.s6, aveVar);
        i3.setText(str2);
        linearLayout.addView(i3, f2i.o(-1, -2));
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
        return j >= 1000000000 ? c.r("Grams", md6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749149) : c.y(j, false);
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
        return j < 0 ? b50.i("−", d) : (!z || j <= 0) ? d : b50.i("+", d);
    }

    public static SpannableStringBuilder f(String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        jm2 jm2Var = new jm2(z ? R.drawable.mini_gram_16 : R.drawable.wallet_gram_small, 2);
        jm2Var.d = z;
        jm2Var.c(pm.M(16.0f));
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView g(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_gram_earnings);
        imageView.setColorFilter(-1);
        imageView.setBackground(eve.J(pm.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout h(int i, ave aveVar, Context context) {
        LinearLayout j = s98.j(context, 1);
        j.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        j.addView(new x0g(jq7.u1, context, false), f2i.t(jq7.u1, jq7.u1, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        sr2.s(textView, 1, 24.0f);
        qm8.y(textView, eve.A6, aveVar, null, i);
        j.addView(textView, f2i.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return j;
    }

    public static void i(Context context, int i, ave aveVar, Runnable runnable) {
        ny0 g = s98.g(1, aveVar, context, false);
        fvd d = l65.e(i).d();
        LinearLayout h = h(2131742278, aveVar, context);
        if (d != null) {
            h.addView(a(context, R.drawable.outline_gram_24, md6.M0(2131742303, null), md6.a0(null, null, 2131742302, b(d.apr)), aveVar), f2i.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        }
        h.addView(a(context, R.drawable.menu_feature_withdrawals, md6.M0(2131742301, null), md6.M0(2131742300, null), aveVar), f2i.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        e61 g2 = dja.g(24, aveVar, context, true);
        g2.i(runnable != null ? md6.M0(2131742304, null) : bta.l2(md6.M0(2131743239, null)), false, true);
        g2.setOnClickListener(new og9(g, runnable, (byte) 2));
        h.addView(g2, f2i.t(-1, 48, 55, 8, 24, 8, 12));
        g.Q = h;
        g.show();
    }

    public static SpannableStringBuilder j(int i, SpannableStringBuilder spannableStringBuilder, long j, boolean z, ave aveVar) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        CharSequence s = c.F(i).s(Math.abs(j), z);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append(s);
            spannableStringBuilder2.setSpan(new to4(eve.t6, aveVar), length, spannableStringBuilder2.length(), 33);
        }
        return spannableStringBuilder2;
    }

    public static SpannableStringBuilder k(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        jm2 jm2Var = new jm2(2, new r3g(i, z));
        jm2Var.d = false;
        jm2Var.c(pm.M(18.0f));
        jm2Var.I = pm.M(23.67f);
        spannableStringBuilder.setSpan(jm2Var, 0, 1, 33);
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
