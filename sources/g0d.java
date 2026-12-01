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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class g0d {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, ysb ysbVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = ctb.G6;
        aub.s(imageView, i2, ysbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, uxe.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, uxe.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        yo8.v(textView, 1, 15.0f);
        aub.X(textView, i2, ysbVar);
        textView.setText(str);
        TextView m = yo8.m(linearLayout, textView, uxe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        m.setTextSize(1, 14.0f);
        aub.X(m, ctb.y6, ysbVar);
        m.setText(str2);
        linearLayout.addView(m, uxe.o(-1, -2));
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
        return j >= 1000000000 ? c.p("Grams", ve6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749253) : c.w(j, false);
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
        zn2 zn2Var = new zn2(z ? R.drawable.mini_gram_16 : R.drawable.wallet_gram_small, 2);
        zn2Var.d = z;
        zn2Var.c(gl.M(16.0f));
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView f(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_gram_earnings);
        imageView.setColorFilter(-1);
        imageView.setBackground(ctb.L(gl.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout g(int i, ysb ysbVar, Context context) {
        LinearLayout i2 = mm9.i(context, 1);
        i2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        i2.addView(new ixc(nr7.u1, context, false), uxe.t(nr7.u1, nr7.u1, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        et2.s(textView, 1, 24.0f);
        yo8.x(textView, ctb.G6, ysbVar, null, i);
        i2.addView(textView, uxe.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return i2;
    }

    public static void h(Context context, int i, ysb ysbVar, juc jucVar) {
        yx0 h = mm9.h(1, ysbVar, context, false);
        TL_wallet.walletStakingInfo b2 = f65.c(i).b();
        String b3 = b(b2 != null ? b2.apr : 0.0d);
        LinearLayout g = g(2131742581, ysbVar, context);
        g.addView(a(context, R.drawable.outline_gram_24, ve6.M0(2131742603, null), ve6.a0(null, null, 2131742602, b3), ysbVar), uxe.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        g.addView(a(context, R.drawable.menu_feature_withdrawals, ve6.M0(2131742601, null), ve6.M0(2131742600, null), ysbVar), uxe.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        o51 i2 = nsb.i(24, ysbVar, context, true);
        i2.i(jucVar != null ? ve6.M0(2131742604, null) : wza.f2(ve6.M0(2131743535, null)), false, true);
        i2.setOnClickListener(new gnb(h, jucVar, (byte) 24));
        g.addView(i2, uxe.t(-1, 48, 55, 8, 24, 8, 12));
        h.N = g;
        h.show();
    }

    public static SpannableStringBuilder i(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        zn2 zn2Var = new zn2(2, new f0d(i, z));
        zn2Var.d = false;
        zn2Var.c(gl.M(18.0f));
        zn2Var.F = gl.M(23.67f);
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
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
