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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract class c5d {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, rxb rxbVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = vxb.A6;
        xyb.s(imageView, i2, rxbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, x2f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, x2f.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        zs8.w(textView, 1, 15.0f);
        xyb.X(textView, i2, rxbVar);
        textView.setText(str);
        TextView m = zs8.m(linearLayout, textView, x2f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        m.setTextSize(1, 14.0f);
        xyb.X(m, vxb.s6, rxbVar);
        m.setText(str2);
        linearLayout.addView(m, x2f.o(-1, -2));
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
        return j >= 1000000000 ? c.p("Grams", fi6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749228) : c.w(j, false);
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
        String d = abs >= 10000000 ? d(abs) : c.s(abs, false);
        return j < 0 ? o40.j("−", d) : (!z || j <= 0) ? d : o40.j("+", d);
    }

    public static SpannableStringBuilder f(String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        ip2 ip2Var = new ip2(z ? R.drawable.mini_gram_16 : R.drawable.wallet_gram_small, 2);
        ip2Var.d = z;
        ip2Var.c(bm.M(16.0f));
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView g(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.filled_gram_earnings);
        imageView.setColorFilter(-1);
        imageView.setBackground(vxb.I(bm.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout h(int i, rxb rxbVar, Context context) {
        LinearLayout i2 = ms9.i(context, 1);
        i2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        i2.addView(new f2d(ov7.u1, context, false), x2f.t(ov7.u1, ov7.u1, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        zu2.r(textView, 1, 24.0f);
        zs8.y(textView, vxb.A6, rxbVar, null, i);
        i2.addView(textView, x2f.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return i2;
    }

    public static void i(Context context, int i, rxb rxbVar, Runnable runnable) {
        vy0 g = ms9.g(1, rxbVar, context, false);
        TL_wallet.walletStakingInfo b2 = j95.c(i).b();
        String b3 = b(b2 != null ? b2.apr : 0.0d);
        LinearLayout h = h(2131742488, rxbVar, context);
        h.addView(a(context, R.drawable.outline_gram_24, fi6.M0(2131742513, null), fi6.a0(null, null, 2131742512, b3), rxbVar), x2f.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        h.addView(a(context, R.drawable.menu_feature_withdrawals, fi6.M0(2131742511, null), fi6.M0(2131742510, null), rxbVar), x2f.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        o61 i2 = c4c.i(24, rxbVar, context, true);
        i2.i(runnable != null ? fi6.M0(2131742514, null) : p4b.g2(fi6.M0(2131743446, null)), false, true);
        i2.setOnClickListener(new zo9(g, runnable, (byte) 2));
        h.addView(i2, x2f.t(-1, 48, 55, 8, 24, 8, 12));
        g.N = h;
        g.show();
    }

    public static SpannableStringBuilder j(int i, SpannableStringBuilder spannableStringBuilder, long j, boolean z, rxb rxbVar) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        CharSequence q = c.D(i).q(Math.abs(j), z);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append(q);
            spannableStringBuilder2.setSpan(new cs4(vxb.t6, rxbVar), length, spannableStringBuilder2.length(), 33);
        }
        return spannableStringBuilder2;
    }

    public static SpannableStringBuilder k(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        ip2 ip2Var = new ip2(2, new b5d(i, z));
        ip2Var.d = false;
        ip2Var.c(bm.M(18.0f));
        ip2Var.F = bm.M(23.67f);
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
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
