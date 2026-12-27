// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m72 extends h42 implements a38 {
    public z8b A0;
    public float B0;
    public float C0;
    public final z71 D0;
    public boolean E0;
    public final SpannableString F0;
    public final SpannableString G0;
    public String H0;
    public boolean I0;
    public boolean J0;
    public int K0;
    public DecimalFormat L0;
    public final int M;
    public final int[] M0;
    public final TLRPC.User N;
    public boolean N0;
    public final FrameLayout O;
    public float O0;
    public final j0f P;
    public boolean P0;
    public final t7 Q;
    public boolean Q0;
    public final t7 R;
    public boolean R0;
    public final ShapeDrawable S;
    public float S0;
    public final vg7 T;
    public float T0;
    public hr2 U;
    public float U0;
    public String V;
    public float V0;
    public byte[] W;
    public float W0;
    public float X0;
    public boolean Y0;
    public boolean Z0;
    public boolean a0;
    public boolean a1;
    public boolean b0;
    public boolean b1;
    public boolean c0;
    public hv c1;
    public Activity d0;
    public TL_wallet.walletTransaction d1;
    public int e0;
    public kye e1;
    public final i72 f0;
    public o1f f1;
    public final LinearLayout g0;
    public boolean g1;
    public final FrameLayout h0;
    public df h1;
    public final TextView i0;
    public boolean i1;
    public final b1f j0;
    public DecimalFormat j1;
    public final EditTextBoldCursor k0;
    public boolean k1;
    public final ip l0;
    public boolean l1;
    public final TextView m0;
    public float m1;
    public final pj6 n0;
    public float n1;
    public final TextView o0;
    public float o1;
    public final TextView p0;
    public int p1;
    public final SpannableString q0;
    public float q1;
    public boolean r0;
    public boolean s0;
    public float t0;
    public ValueAnimator u0;
    public long v0;
    public boolean w0;
    public lb5 x0;
    public final FrameLayout y0;
    public final FrameLayout z0;

    public m72(t42 t42Var, Context context, int i, TLRPC.User user, krd krdVar) {
        super(t42Var, krdVar, context);
        this.v0 = -1L;
        this.B0 = 1.0f;
        this.C0 = 1.0f;
        final byte b = 1;
        this.I0 = true;
        this.K0 = 6;
        this.M0 = new int[2];
        this.p1 = -1;
        this.M = i;
        this.N = user;
        FrameLayout frameLayout = new FrameLayout(context);
        this.O = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, tzg.e(-1, -1, 55));
        t7 a = this.d.j2.y().a(31, R.drawable.ic_ab_other);
        this.Q = a;
        a.setContentDescription(qo6.M0(2131754834, null));
        a.e(2, R.drawable.msg_addbot, qo6.M0(2131742580, null));
        a.e(3, R.drawable.menu_comments, qo6.M0(2131742649, null));
        a.setVisibility(8);
        t7 t7Var = new t7(context, null, 0, ord.u0(ord.A6, this.c), false, krdVar);
        this.R = t7Var;
        t7Var.setIcon(R.drawable.ic_ab_other);
        t7Var.setContentDescription(qo6.M0(2131754834, null));
        int i2 = ord.c6;
        e4a d0 = ord.d0(ord.u0(i2, this.c), 1, -1);
        msd M = qsd.M(i2);
        t7Var.setBackground(d0);
        qsd.j(t7Var, d0, null, M, krdVar);
        final byte b2 = 5;
        t7Var.setOnClickListener(new vf(this, krdVar, i, b2));
        j0f j0fVar = new j0f(krdVar, context, new v02(this, user, (byte) 17), new v02(this, krdVar, (byte) 18));
        this.P = j0fVar;
        j0fVar.a(this.V, user);
        addView(j0fVar, tzg.d(-2, 64.0f, 49, 6.0f, 0.0f, 6.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout.addView(frameLayout2, tzg.e(-1, -1, 55));
        i72 i72Var = new i72(context);
        this.f0 = i72Var;
        i72Var.setOrientation(1);
        i72Var.setClipChildren(false);
        i72Var.setClipToPadding(false);
        final byte b3 = 3;
        i72Var.setOnClickListener(new View.OnClickListener(this) { // from class: c72
            public final /* synthetic */ m72 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                m72 m72Var = this.b;
                switch (b4) {
                    case 0:
                        m72Var.r0();
                        break;
                    case 1:
                        m72Var.o0();
                        break;
                    case 2:
                        m72Var.s0();
                        break;
                    case 3:
                        m72Var.r0();
                        break;
                    case 4:
                        m72Var.r0();
                        break;
                    case 5:
                        m72Var.r0();
                        break;
                    default:
                        m72Var.w0();
                        break;
                }
            }
        });
        frameLayout2.addView(i72Var, tzg.e(-1, -2, 17));
        b1f b1fVar = new b1f(0, krdVar, context);
        this.j0 = b1fVar;
        final byte b4 = 4;
        b1fVar.setOnClickListener(new View.OnClickListener(this) { // from class: c72
            public final /* synthetic */ m72 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                m72 m72Var = this.b;
                switch (b42) {
                    case 0:
                        m72Var.r0();
                        break;
                    case 1:
                        m72Var.o0();
                        break;
                    case 2:
                        m72Var.s0();
                        break;
                    case 3:
                        m72Var.r0();
                        break;
                    case 4:
                        m72Var.r0();
                        break;
                    case 5:
                        m72Var.r0();
                        break;
                    default:
                        m72Var.w0();
                        break;
                }
            }
        });
        i72Var.addView(b1fVar, tzg.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = b1fVar.getEditText();
        this.k0 = editText;
        editText.setFilters(new InputFilter[]{new d72(this, (byte) 0)});
        editText.setImeOptions(33554438);
        editText.setOnTouchListener(new c7(this, (byte) 2));
        editText.setOnClickListener(new View.OnClickListener(this) { // from class: c72
            public final /* synthetic */ m72 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b2;
                m72 m72Var = this.b;
                switch (b42) {
                    case 0:
                        m72Var.r0();
                        break;
                    case 1:
                        m72Var.o0();
                        break;
                    case 2:
                        m72Var.s0();
                        break;
                    case 3:
                        m72Var.r0();
                        break;
                    case 4:
                        m72Var.r0();
                        break;
                    case 5:
                        m72Var.r0();
                        break;
                    default:
                        m72Var.w0();
                        break;
                }
            }
        });
        editText.setOnEditorActionListener(new t6(this, (byte) 7));
        editText.addTextChangedListener(new j72(this));
        SpannableString spannableString = new SpannableString("⇅");
        this.F0 = spannableString;
        hr2 hr2Var = new hr2(R.drawable.wallet_currency_exchange, 0);
        hr2Var.x = 0.72f;
        spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("G");
        this.G0 = spannableString2;
        hr2 hr2Var2 = new hr2(R.drawable.wallet_gram_small, 0);
        hr2Var2.d = false;
        spannableString2.setSpan(hr2Var2, 0, spannableString2.length(), 33);
        ip ipVar = new ip(context, false, true, true, true, true);
        this.l0 = ipVar;
        ipVar.c.m(0.35f, 320L, 3.5f, d93.h);
        ipVar.setScaleProperty(0.35f);
        ipVar.setText(h0(c.F(i), 0L));
        int i3 = ord.X5;
        int i4 = ord.t6;
        msd p = qsd.p(i3, i4);
        qsd.m(ipVar, p.a, p.b, 4, 0.0f, krdVar);
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setTypeface(an.r1("fonts/gram.ttf"));
        ipVar.setGravity(17);
        ipVar.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        ipVar.setAllowCancel(true);
        ShapeDrawable Z = ord.Z(an.M(14.0f), ord.q1(0.08f, ord.u0(i4, this.c)));
        this.S = Z;
        ipVar.setSizeableBackground(Z);
        i72Var.addView(ipVar, tzg.t(-2, 28, 49, 0, 8, 0, 0));
        m6h.a(ipVar);
        final byte b5 = 6;
        ipVar.setOnClickListener(new View.OnClickListener(this) { // from class: c72
            public final /* synthetic */ m72 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b5;
                m72 m72Var = this.b;
                switch (b42) {
                    case 0:
                        m72Var.r0();
                        break;
                    case 1:
                        m72Var.o0();
                        break;
                    case 2:
                        m72Var.s0();
                        break;
                    case 3:
                        m72Var.r0();
                        break;
                    case 4:
                        m72Var.r0();
                        break;
                    case 5:
                        m72Var.r0();
                        break;
                    default:
                        m72Var.w0();
                        break;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.h0 = frameLayout3;
        i72Var.addView(frameLayout3, tzg.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.g0 = linearLayout;
        linearLayout.setOrientation(1);
        frameLayout3.addView(linearLayout, tzg.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.i0 = textView;
        textView.setTextSize(1, 14.0f);
        qsd.X(textView, i4, krdVar);
        textView.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        de9.p(textView, 17, null, 2131742367);
        frameLayout3.addView(textView, tzg.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        m6h.a(textView);
        final byte b6 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: c72
            public final /* synthetic */ m72 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                m72 m72Var = this.b;
                switch (b42) {
                    case 0:
                        m72Var.r0();
                        break;
                    case 1:
                        m72Var.o0();
                        break;
                    case 2:
                        m72Var.s0();
                        break;
                    case 3:
                        m72Var.r0();
                        break;
                    case 4:
                        m72Var.r0();
                        break;
                    case 5:
                        m72Var.r0();
                        break;
                    default:
                        m72Var.w0();
                        break;
                }
            }
        });
        linearLayout.setVisibility(4);
        linearLayout.setAlpha(0.0f);
        linearLayout.setScaleX(0.8f);
        linearLayout.setScaleY(0.8f);
        textView.setVisibility(0);
        textView.setAlpha(1.0f);
        textView.setScaleX(1.0f);
        textView.setScaleY(1.0f);
        this.i1 = false;
        TextView textView2 = new TextView(context);
        this.m0 = textView2;
        vg7 vg7Var = new vg7(0, true, false, null);
        this.T = vg7Var;
        vg7Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = vg7Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, an.O(0.5f)));
        int i5 = ord.Tl;
        paint.setColor(ord.u0(i5, this.c));
        vg7Var.w = Integer.valueOf(ord.u0(i5, this.c));
        textView2.setPadding(an.M(15.0f), an.M(7.0f), an.M(19.0f), an.M(8.0f));
        textView2.setBackground(vg7Var);
        textView2.setTextSize(1, 14.0f);
        qsd.X(textView2, i4, krdVar);
        textView2.setTypeface(an.o());
        textView2.setVisibility(8);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(4);
        linearLayout.addView(textView2, tzg.t(-2, -2, 49, 32, 12, 32, 0));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: c72
            public final /* synthetic */ m72 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b;
                m72 m72Var = this.b;
                switch (b42) {
                    case 0:
                        m72Var.r0();
                        break;
                    case 1:
                        m72Var.o0();
                        break;
                    case 2:
                        m72Var.s0();
                        break;
                    case 3:
                        m72Var.r0();
                        break;
                    case 4:
                        m72Var.r0();
                        break;
                    case 5:
                        m72Var.r0();
                        break;
                    default:
                        m72Var.w0();
                        break;
                }
            }
        });
        m6h.b(textView2, 0.02f, 1.2f);
        pj6 pj6Var = new pj6(context, krdVar);
        this.n0 = pj6Var;
        qsd.X(pj6Var, ord.k7, krdVar);
        qsd.G(pj6Var, ord.xi, krdVar);
        pj6Var.setTextSize(1, 14.0f);
        pj6Var.setGravity(17);
        pj6Var.setTypeface(an.o());
        pj6Var.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        u0(false);
        linearLayout.addView(pj6Var, tzg.t(-2, -2, 49, 0, 10, 0, 0));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.y0 = frameLayout4;
        frameLayout4.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(12.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.z0 = frameLayout5;
        frameLayout4.setClipChildren(false);
        frameLayout4.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        frameLayout5.setClipToPadding(false);
        frameLayout4.addView(frameLayout5, tzg.c(-1.0f, -1));
        TextView textView3 = new TextView(context);
        this.o0 = textView3;
        qsd.X(textView3, i4, krdVar);
        textView3.setTextSize(1, 14.0f);
        textView3.setGravity(17);
        frameLayout5.addView(textView3, tzg.e(-1, 20, 55));
        TextView textView4 = new TextView(context);
        this.p0 = textView4;
        qsd.X(textView4, i4, krdVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        textView4.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        textView4.setVisibility(8);
        frameLayout5.addView(textView4, tzg.d(-1, -2.0f, 55, 0.0f, 24.0f, 0.0f, 0.0f));
        SpannableString spannableString3 = new SpannableString(qo6.M0(2131748418, null));
        this.q0 = spannableString3;
        spannableString3.setSpan(new zn6(an.M(80.0f), textView4), 0, spannableString3.length(), 33);
        z71 g = ayb.g(24, krdVar, context, true);
        this.D0 = g;
        g.setText(qo6.M0(2131742442, null));
        g.setEnabled(false);
        final byte b7 = 2;
        g.setOnClickListener(new View.OnClickListener(this) { // from class: c72
            public final /* synthetic */ m72 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b7;
                m72 m72Var = this.b;
                switch (b42) {
                    case 0:
                        m72Var.r0();
                        break;
                    case 1:
                        m72Var.o0();
                        break;
                    case 2:
                        m72Var.s0();
                        break;
                    case 3:
                        m72Var.r0();
                        break;
                    case 4:
                        m72Var.r0();
                        break;
                    case 5:
                        m72Var.r0();
                        break;
                    default:
                        m72Var.w0();
                        break;
                }
            }
        });
        frameLayout5.addView(g, tzg.e(-1, 48, 87));
        frameLayout.addView(frameLayout4, tzg.d(-1, 92.0f, 87, 0.0f, 0.0f, 0.0f, 70.0f));
        D0(false, false);
        e38.f(i).b(this, e38.i4);
        y0();
        this.a0 = true;
        c.F(i).q0(user, new f72(this, (byte) 0));
    }

    public static int g0(BigDecimal bigDecimal) {
        if (bigDecimal.signum() <= 0) {
            return 9;
        }
        BigDecimal movePointLeft = bigDecimal.movePointLeft(9);
        int i = 0;
        for (BigDecimal movePointLeft2 = BigDecimal.ONE.movePointLeft(1); movePointLeft2.compareTo(movePointLeft) >= 0; movePointLeft2 = movePointLeft2.movePointLeft(1)) {
            i++;
        }
        return i;
    }

    private float getBottomYOnScreen() {
        return j0(this.y0);
    }

    private char getCurrencyDecimalSeparator() {
        TL_wallet.currencyRate selectedCurrencyRate = getSelectedCurrencyRate();
        if (selectedCurrencyRate == null || TextUtils.isEmpty(selectedCurrencyRate.decimalSeparator)) {
            return '.';
        }
        return selectedCurrencyRate.decimalSeparator.charAt(0);
    }

    private int getCurrencyFractionDigits() {
        TL_wallet.currencyRate selectedCurrencyRate = getSelectedCurrencyRate();
        return selectedCurrencyRate != null ? selectedCurrencyRate.exp : TextUtils.equals(c.F(this.M).h.g(), "USD") ? 2 : 0;
    }

    private BigDecimal getCurrencyPerGram() {
        c F = c.F(this.M);
        F.h.f();
        double h = F.h.h();
        double d = kq7.w1(this.M).r4.k.i;
        return (h <= 0.0d || d <= 0.0d || Double.isNaN(h) || Double.isInfinite(h) || Double.isNaN(d) || Double.isInfinite(d)) ? BigDecimal.ZERO : BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
    }

    private long getGramNanoAmount() {
        BigDecimal p0 = p0(this.k0.getText().toString());
        if (this.J0) {
            BigDecimal currencyPerGram = getCurrencyPerGram();
            if (currencyPerGram.signum() <= 0) {
                return 0L;
            }
            p0 = p0.divide(currencyPerGram, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
        }
        BigInteger bigInteger = p0.movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    private String getGramsText() {
        long gramNanoAmount = getGramNanoAmount();
        DecimalFormat decimalFormat = this.j1;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.j1 = decimalFormat;
        }
        return gramNanoAmount > 0 ? decimalFormat.format(BigDecimal.valueOf(gramNanoAmount, 9)) : "";
    }

    private TL_wallet.currencyRate getSelectedCurrencyRate() {
        l93 l93Var = c.F(this.M).h;
        coc f = l93Var.f();
        if (f == null) {
            return null;
        }
        ArrayList<TL_wallet.currencyRate> arrayList = f.rates;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_wallet.currencyRate currencyrate = arrayList.get(i);
            i++;
            TL_wallet.currencyRate currencyrate2 = currencyrate;
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, l93Var.g())) {
                return currencyrate2;
            }
        }
        return null;
    }

    public static String i0(long j) {
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public static BigDecimal p0(String str) {
        if (TextUtils.isEmpty(str)) {
            return BigDecimal.ZERO;
        }
        try {
            BigDecimal bigDecimal = new BigDecimal(str.replace(',', '.'));
            return bigDecimal.signum() < 0 ? BigDecimal.ZERO : bigDecimal;
        } catch (NumberFormatException unused) {
            return BigDecimal.ZERO;
        }
    }

    private void setFeeVisibilityProgress(float f) {
        this.t0 = f;
        TextView textView = this.p0;
        textView.setAlpha(f);
        textView.setVisibility(f > 0.0f ? 0 : 8);
        requestLayout();
    }

    public static void t0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
        int i3 = i + 1;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2) {
                return;
            }
            if (spannableStringBuilder.charAt(i3) == c && Character.isDigit(spannableStringBuilder.charAt(i3 - 1)) && Character.isDigit(spannableStringBuilder.charAt(i4))) {
                int i5 = i4;
                while (i5 < i2 && Character.isDigit(spannableStringBuilder.charAt(i5))) {
                    i5++;
                }
                spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), i4, i5, 33);
                return;
            }
            i3 = i4;
        }
    }

    public final void A0() {
        float f;
        View view = this.f0;
        if (view.getHeight() > 0) {
            if (this.y0.getHeight() > 0) {
                float j0 = j0(this.O);
                j0f j0fVar = this.P;
                if (j0fVar.getVisibility() == 0) {
                    f = Math.max(j0, (j0fVar.getScaleY() * (j0fVar.getContentBottom() - j0fVar.getPivotY())) + j0fVar.getPivotY() + j0(j0fVar));
                } else {
                    f = j0;
                }
                float max = Math.max(0.0f, Math.min(Math.min(Math.min((j0 + r2.getHeight()) - ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin, k0(this.o0)), k0(this.p0)), k0(this.D0)) - f);
                float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(an.M(12.0f), max / 4.0f) * 2.0f)) / view.getHeight());
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(view.getHeight() / 2.0f);
                view.setScaleX(min);
                view.setScaleY(min);
                view.setTranslationY(((max / 2.0f) + f) - ((view.getHeight() / 2.0f) + (j0(view) - view.getTranslationY())));
            }
        }
    }

    public final void B0() {
        float max = Math.max(this.C0, Math.max(0.0f, Math.min(1.0f, this.B0)));
        this.C0 = max;
        float f = 1.0f - max;
        float f2 = this.B0;
        boolean z = this.A0 == null && f2 == 1.0f;
        b1f b1fVar = this.j0;
        b1fVar.e(f2, max, z);
        b1fVar.setTranslationY((1.0f - this.B0) * (((this.f0.getHeight() / 2.0f) - b1fVar.getTop()) - (b1fVar.getHeight() / 2.0f)));
        float f3 = this.C0;
        ip ipVar = this.l0;
        ipVar.setAlpha(f3);
        ipVar.setTranslationY(an.M(16.0f) * f);
        float f4 = this.C0;
        FrameLayout frameLayout = this.h0;
        frameLayout.setAlpha(f4);
        frameLayout.setTranslationY(an.M(16.0f) * f);
        float f5 = this.C0;
        FrameLayout frameLayout2 = this.z0;
        frameLayout2.setAlpha(f5);
        frameLayout2.setTranslationY(an.M(24.0f) * f);
    }

    @Override // h42
    public final void C() {
        d0();
        Activity activity = this.d0;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.e0);
            } catch (Exception e) {
                mk4.g(e, true);
            }
            this.d0 = null;
        }
        t42 t42Var = this.d;
        t42Var.j2.setDrawGlassTitle(true);
        this.Z0 = false;
        this.a1 = false;
        hv hvVar = this.c1;
        if (hvVar != null) {
            removeCallbacks(hvVar);
            this.c1 = null;
        }
        df dfVar = this.h1;
        if (dfVar != null) {
            dfVar.dismiss();
        }
        this.Q.setVisibility(8);
        EditTextBoldCursor editTextBoldCursor = this.k0;
        t42Var.j(editTextBoldCursor);
        editTextBoldCursor.clearFocus();
    }

    public final void C0() {
        c0();
        if (!this.P0 || this.f0.getHeight() <= 0) {
            return;
        }
        FrameLayout frameLayout = this.y0;
        if (frameLayout.getHeight() > 0) {
            boolean z = this.Q0;
            float f = this.O0;
            if (!z) {
                f = 1.0f - f;
            }
            float f2 = this.W0;
            float z2 = kl4.z(this.X0, f2, f, f2);
            float f3 = this.U0;
            float z3 = kl4.z(this.V0, f3, f, f3);
            frameLayout.setTranslationY(z2 - (getBottomYOnScreen() - frameLayout.getTranslationY()));
            j0f j0fVar = this.P;
            j0fVar.setTranslationY(z3 - (j0(j0fVar) - j0fVar.getTranslationY()));
            A0();
        }
    }

    public final void D0(boolean z, boolean z2) {
        float f;
        float f2;
        if (z2 && this.E0 == z) {
            return;
        }
        this.E0 = z;
        z71 z71Var = this.D0;
        z71Var.animate().cancel();
        TextView textView = this.o0;
        textView.animate().cancel();
        TextView textView2 = this.p0;
        textView2.animate().cancel();
        float f3 = 0.0f;
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.8f;
            f2 = 0.0f;
            f3 = an.M(60.0f);
        }
        if (z2) {
            z71Var.setVisibility(0);
            ViewPropertyAnimator duration = z71Var.animate().alpha(f2).scaleX(f).scaleY(f).setDuration(320L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).withEndAction(new b72(this, r6)).start();
            textView.animate().translationY(f3).setDuration(320L).setInterpolator(d93Var).start();
            textView2.animate().translationY(f3).setDuration(320L).setInterpolator(d93Var).start();
            return;
        }
        z71Var.setVisibility(z ? (byte) 0 : (byte) 4);
        z71Var.setAlpha(f2);
        z71Var.setScaleX(f);
        z71Var.setScaleY(f);
        textView.setTranslationY(f3);
        textView2.setTranslationY(f3);
    }

    @Override // h42
    public final void F(float f, float f2) {
        this.O0 = f;
        C0();
        this.m1 = getBottomYOnScreen();
        this.n1 = j0(this.P);
        this.o1 = this.O.getTranslationY() + r1.getTop();
        this.l1 = true;
    }

    @Override // h42
    public final void G() {
        if (this.P0) {
            boolean z = this.Q0;
            float f = this.O0;
            if (!z) {
                f = 1.0f - f;
            }
            boolean z2 = f < 0.999f && this.l1;
            this.k1 = z2;
            if (z2) {
                post(new b72(this, (byte) 5));
            }
            this.P0 = false;
            c0();
            float bottomYOnScreen = getBottomYOnScreen();
            FrameLayout frameLayout = this.y0;
            frameLayout.setTranslationY(this.X0 - (bottomYOnScreen - frameLayout.getTranslationY()));
            j0f j0fVar = this.P;
            j0fVar.setTranslationY(this.V0 - (j0(j0fVar) - j0fVar.getTranslationY()));
            this.Y0 = true;
            requestLayout();
        }
    }

    @Override // h42
    public final void H(boolean z) {
        this.P0 = true;
        this.Y0 = false;
        this.Q0 = z;
        this.O0 = z ? 0.0f : 1.0f;
        this.l1 = false;
        boolean z2 = this.k1;
        FrameLayout frameLayout = this.O;
        j0f j0fVar = this.P;
        if (z2) {
            this.k1 = false;
            this.W0 = this.m1;
            this.U0 = this.n1;
            this.q1 = this.o1 - frameLayout.getTop();
        } else {
            this.W0 = this.R0 ? this.S0 : getBottomYOnScreen();
            this.U0 = this.R0 ? this.T0 : j0(j0fVar);
            this.q1 = this.p1 >= 0 ? r5 - frameLayout.getTop() : 0.0f;
        }
        this.X0 = getBottomYOnScreen() - this.y0.getTranslationY();
        this.V0 = j0(j0fVar) - j0fVar.getTranslationY();
        C0();
    }

    @Override // h42
    public final void I(int i) {
        if (i == 2) {
            pxe.Y0(this.M, this.c, getContext());
        } else if (i == 3) {
            o0();
        }
    }

    @Override // h42
    public final void K() {
        d0();
        v0();
    }

    @Override // h42
    public final void L(int i, int i2) {
        int i3;
        t42 t42Var = this.d;
        boolean z = t42Var.B2.J() > an.M(20.0f);
        this.N0 = z;
        this.n = z;
        int M = z ? 0 : an.M(70.0f);
        int round = Math.round(an.M(32.0f) * this.t0) + an.M(92.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.y0.getLayoutParams();
        layoutParams.height = round;
        layoutParams.bottomMargin = M;
        if (this.N0) {
            i3 = an.M(56.0f);
            t42Var.M = false;
        } else if (t42Var.l()) {
            i3 = (int) (i2 / 3.5f);
            t42Var.M = true;
        } else {
            i3 = (i2 / 5) << 1;
            t42Var.M = true;
        }
        int d = w50.d(1.0f, i3, 0) + t42Var.W.c;
        FrameLayout frameLayout = this.O;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams2.topMargin != d) {
            layoutParams2.topMargin = d;
            frameLayout.setLayoutParams(layoutParams2);
        }
        int d2 = qz6.d(4.0f, d - t42Var.W.c, 0);
        j0f j0fVar = this.P;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) j0fVar.getLayoutParams();
        int max = Math.max(0, this.N0 ? an.M(4.0f) + a.getCurrentActionBarHeight() : d2 - an.M(4.0f));
        if (layoutParams3.topMargin != max) {
            layoutParams3.topMargin = max;
            j0fVar.setLayoutParams(layoutParams3);
        }
        z0();
    }

    @Override // h42
    public final void T(h42 h42Var) {
        Activity X;
        d0();
        Activity activity = this.d0;
        t42 t42Var = this.d;
        if (activity == null && !t42Var.m() && Math.min(t42Var.j0, t42Var.k0) < an.M(700.0f) && (X = an.X(getContext())) != null) {
            try {
                this.e0 = X.getRequestedOrientation();
                X.setRequestedOrientation(1);
                this.d0 = X;
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        this.Z0 = false;
        this.b1 = false;
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.setFocusableInTouchMode(true);
        editTextBoldCursor.setShowSoftInputOnFocus(true);
        this.a1 = false;
        this.P0 = false;
        this.k1 = false;
        this.l1 = false;
        this.Y0 = false;
        this.f0.setTranslationY(0.0f);
        this.y0.setTranslationY(0.0f);
        j0f j0fVar = this.P;
        j0fVar.setTranslationY(0.0f);
        j0fVar.setAlpha(1.0f);
        this.R0 = false;
        t42Var.j2.setTitle(qo6.M0(2131742438, null));
        t42Var.j2.setDrawGlassTitle(false);
        this.Q.setVisibility(0);
        editTextBoldCursor.clearFocus();
        n0();
        b1f b1fVar = this.j0;
        float f = b1fVar.getDiamondView().f == null ? 1.0f : 0.0f;
        this.C0 = f;
        this.B0 = f;
        B0();
        if (this.B0 < 1.0f) {
            b1fVar.getDiamondView().l(new b72(this, (byte) 4));
        }
    }

    @Override // h42
    public final void U() {
        this.Z0 = true;
        post(new b72(this, (byte) 6));
    }

    @Override // h42
    public final boolean Y() {
        return !this.b1;
    }

    public final void c0() {
        float f;
        boolean z = this.Q0;
        float f2 = this.O0;
        if (!z) {
            f2 = 1.0f - f2;
        }
        if (this.P0) {
            f = (1.0f - f2) * this.q1;
        } else {
            f = 0.0f;
        }
        FrameLayout frameLayout = this.O;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            this.d.q1(this, 0);
        }
    }

    public final void d0() {
        this.j0.getDiamondView().l(null);
        z8b z8bVar = this.A0;
        if (z8bVar != null) {
            z8bVar.d();
        }
        this.B0 = 1.0f;
        B0();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.i4) {
            boolean z = this.w0;
            x0();
            if (z != this.w0) {
                n0();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        n72 n72Var = this.d.l2;
        A0();
        if (this.A0 != null || this.B0 < 1.0f) {
            B0();
        }
        super.dispatchDraw(canvas);
        q0();
    }

    public final String f0(long j, BigDecimal bigDecimal) {
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        int max = Math.max(0, Math.min(getCurrencyFractionDigits(), 20));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal scale = movePointLeft.setScale(max, roundingMode);
        if (scale.signum() == 0 && movePointLeft.signum() != 0) {
            scale = movePointLeft.setScale(Math.min(20, Math.max(max, movePointLeft.scale())), roundingMode);
        }
        int g0 = g0(bigDecimal);
        if (scale.scale() > g0) {
            scale = scale.setScale(g0, RoundingMode.DOWN);
        }
        BigDecimal multiply = BigDecimal.valueOf(Long.MAX_VALUE, 9).multiply(bigDecimal);
        if (scale.compareTo(multiply) > 0) {
            scale = multiply.setScale(scale.scale(), RoundingMode.DOWN);
        }
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    @Override // h42
    public int getButtonsHideOffset() {
        return an.M(62.0f);
    }

    @Override // h42
    public int getCurrentItemTop() {
        FrameLayout frameLayout = this.O;
        int top = frameLayout.getTop() + ((int) frameLayout.getTranslationY());
        if (top <= 0) {
            top = getListTopPadding();
        }
        return an.M(13.0f) + Math.max(0, top - (an.M(12.0f) + this.d.W.c));
    }

    @Override // h42
    public int getCustomBackground() {
        return ord.u0(ord.X5, this.c);
    }

    @Override // h42
    public int getFirstOffset() {
        return an.M(5.0f) + getListTopPadding();
    }

    @Override // h42
    public int getImeMode() {
        return 1;
    }

    @Override // h42
    public int getListTopPadding() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O.getLayoutParams();
        if (layoutParams == null) {
            return 0;
        }
        return layoutParams.topMargin;
    }

    public byte[] getPublicKey() {
        if (this.W == null) {
            return null;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.W;
            if (i >= bArr.length) {
                return null;
            }
            if (bArr[i] != 0) {
                return bArr;
            }
            i++;
        }
    }

    public final SpannableStringBuilder h0(c cVar, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.s(j, false));
        t0(spannableStringBuilder, length, spannableStringBuilder.length(), getCurrencyDecimalSeparator());
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.F0);
    }

    @Override // h42
    public final void i() {
        try {
            t7 t7Var = this.R;
            krd krdVar = this.c;
            if (t7Var != null) {
                t7Var.setIconColor(ord.u0(ord.A6, krdVar));
            }
            ShapeDrawable shapeDrawable = this.S;
            if (shapeDrawable != null) {
                ord.B1(ord.q1(0.08f, ord.u0(ord.t6, krdVar)), shapeDrawable);
                ip ipVar = this.l0;
                if (ipVar != null) {
                    ipVar.invalidate();
                }
            }
            vg7 vg7Var = this.T;
            if (vg7Var != null) {
                int u0 = ord.u0(ord.Tl, krdVar);
                vg7Var.c.setColor(u0);
                vg7Var.w = Integer.valueOf(u0);
                TextView textView = this.m0;
                if (textView != null) {
                    textView.invalidate();
                }
            }
            hr2 hr2Var = this.U;
            if (hr2Var != null) {
                hr2Var.y = ord.u0(ord.xi, krdVar);
                pj6 pj6Var = this.n0;
                if (pj6Var != null) {
                    pj6Var.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // h42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.O);
        arrayList.add(this.P);
    }

    public final float j0(View view) {
        float f = 0.0f;
        while (view.getParent() instanceof View) {
            View view2 = (View) view.getParent();
            f += view.getY() - view2.getScrollY();
            view = view2;
        }
        view.getLocationOnScreen(this.M0);
        return (f + r1[1]) - this.d.H1;
    }

    public final float k0(View view) {
        if (view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return Float.POSITIVE_INFINITY;
        }
        return ((1.0f - view.getScaleY()) * view.getPivotY()) + (j0(view) - this.z0.getTranslationY());
    }

    public final /* synthetic */ CharSequence l0(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append(spanned.subSequence(0, i3).toString());
        sb.append((Object) charSequence.subSequence(i, i2));
        sb.append((Object) spanned.subSequence(i4, spanned.length()));
        String sb2 = sb.toString();
        int i5 = 9;
        BigDecimal valueOf = BigDecimal.valueOf(Long.MAX_VALUE, 9);
        if (this.J0) {
            BigDecimal currencyPerGram = getCurrencyPerGram();
            valueOf = valueOf.multiply(currencyPerGram);
            i5 = g0(currencyPerGram);
        }
        int max = Math.max(sb2.indexOf(46), sb2.indexOf(44));
        if (max >= 0 && (sb2.length() - max) - 1 > i5) {
            return spanned.subSequence(i3, i4);
        }
        if (p0(sb2).compareTo(valueOf) > 0) {
            return spanned.subSequence(i3, i4);
        }
        if (i == i2) {
            return null;
        }
        boolean z = false;
        for (int i6 = 0; i6 < sb2.length(); i6++) {
            char charAt = sb2.charAt(i6);
            if (charAt == '.' || charAt == ',') {
                if (z) {
                    return spanned.subSequence(i3, i4);
                }
                z = true;
            }
        }
        if (i3 == 0 && (sb2.startsWith(".") || sb2.startsWith(","))) {
            return "0" + ((Object) charSequence.subSequence(i, i2));
        }
        if (sb2.startsWith("00")) {
            return spanned.subSequence(i3, i4);
        }
        return null;
    }

    public final /* synthetic */ void m0(ValueAnimator valueAnimator) {
        setFeeVisibilityProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void n0() {
        if (this.c0 || TextUtils.isEmpty(this.V)) {
            return;
        }
        lb5 lb5Var = this.x0;
        if (lb5Var != null) {
            lb5Var.run();
            this.x0 = null;
        }
        this.v0 = -1L;
        y0();
        c F = c.F(this.M);
        if (this.w0) {
            this.x0 = F.n(this.V, Math.max(100000000L, getGramNanoAmount()), this.H0, this.I0 ? getPublicKey() : null, new f72(this, (byte) 1));
        }
    }

    public final void o0() {
        if (this.c0 || this.b1 || this.c1 != null || this.h1 != null) {
            return;
        }
        r0();
        hv hvVar = new hv((Object) this, SystemClock.uptimeMillis() + 1500, (byte) 7);
        this.c1 = hvVar;
        post(hvVar);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.Y0) {
            this.Y0 = false;
            this.f0.setTranslationY(0.0f);
            this.y0.setTranslationY(0.0f);
            this.P.setTranslationY(0.0f);
            q0();
        } else if (this.P0) {
            C0();
        }
        A0();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        if (!z) {
            v0();
        }
        super.onWindowFocusChanged(z);
    }

    public final void q0() {
        if (!this.Z0 || this.P0 || this.Y0 || !isAttachedToWindow() || Math.abs(getTranslationY()) >= 0.5f || this.f0.getHeight() <= 0 || this.y0.getHeight() <= 0) {
            return;
        }
        this.S0 = getBottomYOnScreen();
        this.T0 = j0(this.P);
        this.p1 = this.O.getTop();
        this.R0 = true;
    }

    @Override // h42
    public final int r() {
        return 1;
    }

    public final void r0() {
        if (this.c0 || this.b1) {
            return;
        }
        t42 t42Var = this.d;
        if (t42Var.Q) {
            return;
        }
        if (!this.Z0) {
            this.a1 = true;
            return;
        }
        this.a1 = false;
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.setFocusableInTouchMode(true);
        editTextBoldCursor.setShowSoftInputOnFocus(true);
        t42Var.A0(editTextBoldCursor, true);
        editTextBoldCursor.requestFocus();
        t42Var.v(editTextBoldCursor);
        editTextBoldCursor.postDelayed(new b72(this, (byte) 2), 220L);
    }

    @Override // h42
    public final boolean s() {
        t42 t42Var = this.d;
        if (t42Var.B2.J() <= an.M(20.0f)) {
            return false;
        }
        this.a1 = false;
        hv hvVar = this.c1;
        if (hvVar != null) {
            removeCallbacks(hvVar);
            this.c1 = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.clearFocus();
        t42Var.j(editTextBoldCursor);
        return true;
    }

    public final void s0() {
        z71 z71Var = this.D0;
        if (!z71Var.h0 || z71Var.U) {
            return;
        }
        c F = c.F(this.M);
        long gramNanoAmount = getGramNanoAmount();
        long C = F.C();
        if (!WalletEngine2.isValidAddress(this.V) || gramNanoAmount <= 0) {
            return;
        }
        long f = kq7.w1(this.M).r4.F0.f();
        if (gramNanoAmount < f) {
            String f0 = this.J0 ? f0(f, getCurrencyPerGram()) : i0(f);
            this.k0.setText(f0);
            this.k0.setSelection(f0.length());
            EditTextBoldCursor editTextBoldCursor = this.k0;
            int i = -this.K0;
            this.K0 = i;
            an.F3(i, editTextBoldCursor, null);
            return;
        }
        if (gramNanoAmount > C) {
            oz0.H.a();
            pj6 pj6Var = this.n0;
            int i2 = -this.K0;
            this.K0 = i2;
            an.F3(i2, pj6Var, null);
            return;
        }
        kq7 w1 = kq7.w1(this.M);
        long Q1 = w1.Q1(this.N.id);
        final byte b = 0;
        final byte b2 = 1;
        this.g1 = w1.r4.E0.f && Q1 > 0 && (((double) gramNanoAmount) / 1.0E9d) * w1.r4.k.i < (((double) Q1) / 1000.0d) * w1.r4.J3.i;
        this.D0.setLoading(true);
        this.b1 = true;
        this.a1 = false;
        hv hvVar = this.c1;
        if (hvVar != null) {
            removeCallbacks(hvVar);
            this.c1 = null;
        }
        this.d1 = null;
        F.u0(this.N, this.V, gramNanoAmount, this.H0, this.I0 ? getPublicKey() : null, null, null, new qhe(this) { // from class: g72
            public final /* synthetic */ m72 b;

            {
                this.b = this;
            }

            @Override // qhe
            public final void a(Object obj) {
                byte b3 = b;
                m72 m72Var = this.b;
                switch (b3) {
                    case 0:
                        String str = (String) obj;
                        z71 z71Var2 = m72Var.D0;
                        t42 t42Var = m72Var.d;
                        if (!m72Var.c0 && !t42Var.Q) {
                            if (!c.P(str)) {
                                if (!TextUtils.isEmpty(str)) {
                                    z71Var2.setLoading(false);
                                    m72Var.b1 = false;
                                    x51.Y().f0(str, false);
                                    break;
                                } else {
                                    t42Var.dismiss();
                                    break;
                                }
                            } else {
                                z71Var2.setLoading(false);
                                m72Var.b1 = false;
                                break;
                            }
                        }
                        break;
                    default:
                        m72Var.d1 = (TL_wallet.walletTransaction) obj;
                        break;
                }
            }
        }, new qhe(this) { // from class: g72
            public final /* synthetic */ m72 b;

            {
                this.b = this;
            }

            @Override // qhe
            public final void a(Object obj) {
                byte b3 = b2;
                m72 m72Var = this.b;
                switch (b3) {
                    case 0:
                        String str = (String) obj;
                        z71 z71Var2 = m72Var.D0;
                        t42 t42Var = m72Var.d;
                        if (!m72Var.c0 && !t42Var.Q) {
                            if (!c.P(str)) {
                                if (!TextUtils.isEmpty(str)) {
                                    z71Var2.setLoading(false);
                                    m72Var.b1 = false;
                                    x51.Y().f0(str, false);
                                    break;
                                } else {
                                    t42Var.dismiss();
                                    break;
                                }
                            } else {
                                z71Var2.setLoading(false);
                                m72Var.b1 = false;
                                break;
                            }
                        }
                        break;
                    default:
                        m72Var.d1 = (TL_wallet.walletTransaction) obj;
                        break;
                }
            }
        });
    }

    public void setSendTransitionProgress(float f) {
        this.P.setAlpha(1.0f - f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void u0(boolean z) {
        pj6 pj6Var = this.n0;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) qo6.M0(2131742526, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) qo6.M0(2131742580, null));
            spannableStringBuilder.append((CharSequence) " >");
            hr2 hr2Var = new hr2(R.drawable.settings_arrow, 0);
            hr2Var.y = ord.u0(ord.xi, this.c);
            float O = an.O(0.66f);
            hr2Var.r = 0.0f;
            hr2Var.s = O;
            this.U = hr2Var;
            spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new u51(this, (byte) 4), length, spannableStringBuilder.length(), 33);
            pj6Var.setText(spannableStringBuilder);
        }
        pj6Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setDuration(320L).setInterpolator(d93.h).start();
    }

    public final void v0() {
        if (!this.b1 || this.c0) {
            return;
        }
        this.a1 = false;
        EditTextBoldCursor editTextBoldCursor = this.k0;
        editTextBoldCursor.setShowSoftInputOnFocus(false);
        editTextBoldCursor.setFocusable(false);
        editTextBoldCursor.clearFocus();
        setFocusableInTouchMode(true);
        requestFocus();
    }

    @Override // h42
    public final void w() {
        if (this.c0) {
            return;
        }
        this.c0 = true;
        d0();
        kye kyeVar = this.e1;
        if (kyeVar != null) {
            AnimatorSet animatorSet = kyeVar.m;
            if (!kyeVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    kyeVar.a(false);
                }
            }
            this.e1 = null;
        }
        o1f o1fVar = this.f1;
        if (o1fVar != null) {
            AnimatorSet animatorSet2 = o1fVar.m;
            if (!o1fVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    o1fVar.b();
                }
            }
            this.f1 = null;
        }
        ValueAnimator valueAnimator = this.u0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.u0 = null;
        }
        Activity activity = this.d0;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.e0);
            } catch (Exception e) {
                mk4.g(e, true);
            }
            this.d0 = null;
        }
        this.g0.animate().cancel();
        this.i0.animate().cancel();
        this.n0.animate().cancel();
        this.D0.animate().cancel();
        this.o0.animate().cancel();
        this.p0.animate().cancel();
        hv hvVar = this.c1;
        if (hvVar != null) {
            removeCallbacks(hvVar);
            this.c1 = null;
        }
        df dfVar = this.h1;
        if (dfVar != null) {
            dfVar.dismiss();
        }
        lb5 lb5Var = this.x0;
        if (lb5Var != null) {
            lb5Var.run();
            this.x0 = null;
        }
        e38.f(this.M).n(this, e38.i4);
        t42 t42Var = this.d;
        t42Var.j2.y().removeView(this.Q);
        t42Var.j(this.k0);
    }

    public final void w0() {
        BigDecimal currencyPerGram = getCurrencyPerGram();
        if (this.J0 || currencyPerGram.signum() > 0) {
            long gramNanoAmount = getGramNanoAmount();
            this.J0 = !this.J0;
            this.j0.d(c.F(this.M), this.J0);
            String f0 = gramNanoAmount <= 0 ? "" : this.J0 ? f0(gramNanoAmount, currencyPerGram) : i0(gramNanoAmount);
            EditTextBoldCursor editTextBoldCursor = this.k0;
            editTextBoldCursor.setText(f0);
            editTextBoldCursor.setSelection(f0.length());
        }
    }

    public final void x0() {
        SpannableStringBuilder h0;
        z0();
        int i = this.M;
        c F = c.F(i);
        long C = F.C();
        long gramNanoAmount = getGramNanoAmount();
        long f = kq7.w1(i).r4.F0.f();
        EditTextBoldCursor editTextBoldCursor = this.k0;
        if (gramNanoAmount > 0 && gramNanoAmount < f) {
            String f0 = this.J0 ? f0(f, getCurrencyPerGram()) : i0(f);
            editTextBoldCursor.setText(f0);
            editTextBoldCursor.setSelection(f0.length());
            int i2 = -this.K0;
            this.K0 = i2;
            an.F3(i2, editTextBoldCursor, null);
            return;
        }
        boolean z = false;
        boolean z2 = WalletEngine2.isValidAddress(this.V) && gramNanoAmount <= C;
        u0(!TextUtils.isEmpty(editTextBoldCursor.getText()) && gramNanoAmount > C);
        String gramsText = getGramsText();
        boolean z3 = this.V == null && this.a0;
        z71 z71Var = this.D0;
        z71Var.setLoading(z3);
        z71Var.i(TextUtils.isEmpty(gramsText) ? qo6.M0(2131742442, null) : qo6.V(null, null, 2131742443, c.z(gramsText)), true, true);
        boolean isEmpty = TextUtils.isEmpty(editTextBoldCursor.getText());
        boolean z4 = !isEmpty;
        if (!isEmpty && z2 && !this.b0) {
            z = true;
        }
        z71Var.setEnabled(z);
        D0(z4, this.Z0);
        y0();
        this.j0.d(c.F(i), this.J0);
        if (this.J0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.G0).append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            if (this.L0 == null) {
                DecimalFormat decimalFormat = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                this.L0 = decimalFormat;
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            }
            spannableStringBuilder.append((CharSequence) this.L0.format(BigDecimal.valueOf(gramNanoAmount).movePointLeft(9)));
            t0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
            spannableStringBuilder.append((CharSequence) " ");
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) qo6.M0(2131749175, null));
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
            h0 = spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.F0);
        } else {
            h0 = h0(F, gramNanoAmount);
        }
        this.l0.setText(h0);
    }

    public final void y0() {
        int i = this.M;
        c F = c.F(i);
        this.o0.setText(qo6.V(null, null, 2131742629, c.z(c.v(F.C(), true))));
        this.w0 = !F.Q() && F.C() >= kq7.w1(i).r4.F0.f();
        boolean z = this.s0 | (!TextUtils.isEmpty(this.k0.getText()));
        this.s0 = z;
        boolean z2 = this.w0 && z;
        if (this.r0 != z2) {
            this.r0 = z2;
            ValueAnimator valueAnimator = this.u0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.u0 = null;
            }
            float f = z2 ? 1.0f : 0.0f;
            if (this.Z0 && isAttachedToWindow()) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.t0, f);
                this.u0 = ofFloat;
                ofFloat.setDuration(320L);
                this.u0.setInterpolator(d93.h);
                this.u0.addUpdateListener(new vu1(this, (byte) 6));
                this.u0.start();
            } else {
                setFeeVisibilityProgress(f);
            }
        }
        long j = this.v0;
        TextView textView = this.p0;
        if (j >= 0) {
            textView.setText(qo6.V(null, null, 2131742514, c.y(j, false)));
        } else {
            textView.setText(qo6.V(null, null, 2131742514, this.q0));
        }
    }

    public final void z0() {
        TextView textView;
        LinearLayout linearLayout = this.g0;
        if (linearLayout == null || (textView = this.i0) == null) {
            return;
        }
        final byte b = 1;
        final byte b2 = 0;
        final boolean z = getGramNanoAmount() > 0 || this.m0.getVisibility() == 0 || this.N0;
        if (z != this.i1) {
            this.i1 = z;
            linearLayout.setVisibility(0);
            textView.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.8f).scaleY(z ? 1.0f : 0.8f).withEndAction(new Runnable(this) { // from class: h72
                public final /* synthetic */ m72 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    m72 m72Var = this.b;
                    switch (b3) {
                        case 0:
                            m72Var.g0.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            m72Var.i0.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).start();
            textView.animate().alpha(z ? 0.0f : 1.0f).scaleX(!z ? 1.0f : 0.8f).scaleY(z ? 0.8f : 1.0f).withEndAction(new Runnable(this) { // from class: h72
                public final /* synthetic */ m72 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    m72 m72Var = this.b;
                    switch (b3) {
                        case 0:
                            m72Var.g0.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            m72Var.i0.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L).setInterpolator(d93Var).start();
        }
    }
}
