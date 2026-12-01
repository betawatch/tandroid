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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c52 extends x12 implements jr7 {
    public final o51 A0;
    public boolean B0;
    public final SpannableString C0;
    public final SpannableString D0;
    public String E0;
    public boolean F0;
    public boolean G0;
    public int H0;
    public DecimalFormat I0;
    public final int J;
    public final int[] J0;
    public final TLRPC.User K;
    public boolean K0;
    public final FrameLayout L;
    public float L0;
    public final vyc M;
    public boolean M0;
    public final r7 N;
    public boolean N0;
    public final r7 O;
    public boolean O0;
    public final ShapeDrawable P;
    public float P0;
    public final z67 Q;
    public float Q0;
    public zn2 R;
    public float R0;
    public String S;
    public float S0;
    public byte[] T;
    public float T0;
    public boolean U;
    public float U0;
    public boolean V;
    public boolean V0;
    public boolean W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public ht Z0;
    public Activity a0;
    public TL_wallet.walletTransaction a1;
    public int b0;
    public wwc b1;
    public final y42 c0;
    public a0d c1;
    public final LinearLayout d0;
    public boolean d1;
    public final FrameLayout e0;
    public hd e1;
    public final TextView f0;
    public boolean f1;
    public final mzc g0;
    public DecimalFormat g1;
    public final EditTextBoldCursor h0;
    public boolean h1;
    public final hn i0;
    public boolean i1;
    public final TextView j0;
    public float j1;
    public final t96 k0;
    public float k1;
    public final TextView l0;
    public float l1;
    public final TextView m0;
    public int m1;
    public final SpannableString n0;
    public float n1;
    public boolean o0;
    public boolean p0;
    public float q0;
    public ValueAnimator r0;
    public long s0;
    public boolean t0;
    public ql4 u0;
    public final FrameLayout v0;
    public final FrameLayout w0;
    public tua x0;
    public float y0;
    public float z0;

    public c52(j22 j22Var, Context context, int i, TLRPC.User user, ysb ysbVar) {
        super(j22Var, ysbVar, context);
        this.s0 = -1L;
        this.y0 = 1.0f;
        this.z0 = 1.0f;
        final byte b = 1;
        this.F0 = true;
        this.H0 = 6;
        this.J0 = new int[2];
        this.m1 = -1;
        this.J = i;
        this.K = user;
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, uxe.e(-1, -1, 55));
        r7 a = this.d.g2.x().a(31, R.drawable.ic_ab_other);
        this.N = a;
        a.setContentDescription(ve6.M0(2131754834, null));
        a.e(2, R.drawable.msg_addbot, ve6.M0(2131742780, null));
        a.e(3, R.drawable.menu_comments, ve6.M0(2131742848, null));
        a.setVisibility(8);
        r7 r7Var = new r7(context, null, 0, ctb.v0(ctb.G6, this.c), false, ysbVar);
        this.O = r7Var;
        r7Var.setIcon(R.drawable.ic_ab_other);
        r7Var.setContentDescription(ve6.M0(2131754834, null));
        int i2 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i2, this.c), 1, -1);
        wtb M = aub.M(i2);
        r7Var.setBackground(f0);
        aub.j(r7Var, f0, null, M, ysbVar);
        final byte b2 = 5;
        r7Var.setOnClickListener(new zd(this, ysbVar, i, b2));
        vyc vycVar = new vyc(ysbVar, context, new sy1(this, user, (byte) 16), new sy1(this, ysbVar, (byte) 17));
        this.M = vycVar;
        vycVar.a(this.S, user);
        addView(vycVar, uxe.d(-2, 64.0f, 49, 6.0f, 0.0f, 6.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout.addView(frameLayout2, uxe.e(-1, -1, 55));
        y42 y42Var = new y42(context);
        this.c0 = y42Var;
        y42Var.setOrientation(1);
        y42Var.setClipChildren(false);
        y42Var.setClipToPadding(false);
        final byte b3 = 3;
        y42Var.setOnClickListener(new View.OnClickListener(this) { // from class: s42
            public final /* synthetic */ c52 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                c52 c52Var = this.b;
                switch (b4) {
                    case 0:
                        c52Var.q0();
                        break;
                    case 1:
                        c52Var.n0();
                        break;
                    case 2:
                        c52Var.r0();
                        break;
                    case 3:
                        c52Var.q0();
                        break;
                    case 4:
                        c52Var.q0();
                        break;
                    case 5:
                        c52Var.q0();
                        break;
                    default:
                        c52Var.v0();
                        break;
                }
            }
        });
        frameLayout2.addView(y42Var, uxe.e(-1, -2, 17));
        mzc mzcVar = new mzc(0, ysbVar, context);
        this.g0 = mzcVar;
        final byte b4 = 4;
        mzcVar.setOnClickListener(new View.OnClickListener(this) { // from class: s42
            public final /* synthetic */ c52 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                c52 c52Var = this.b;
                switch (b42) {
                    case 0:
                        c52Var.q0();
                        break;
                    case 1:
                        c52Var.n0();
                        break;
                    case 2:
                        c52Var.r0();
                        break;
                    case 3:
                        c52Var.q0();
                        break;
                    case 4:
                        c52Var.q0();
                        break;
                    case 5:
                        c52Var.q0();
                        break;
                    default:
                        c52Var.v0();
                        break;
                }
            }
        });
        y42Var.addView(mzcVar, uxe.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = mzcVar.getEditText();
        this.h0 = editText;
        editText.setFilters(new InputFilter[]{new t42(this, (byte) 0)});
        editText.setImeOptions(33554438);
        editText.setOnTouchListener(new a7(this, (byte) 2));
        editText.setOnClickListener(new View.OnClickListener(this) { // from class: s42
            public final /* synthetic */ c52 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b2;
                c52 c52Var = this.b;
                switch (b42) {
                    case 0:
                        c52Var.q0();
                        break;
                    case 1:
                        c52Var.n0();
                        break;
                    case 2:
                        c52Var.r0();
                        break;
                    case 3:
                        c52Var.q0();
                        break;
                    case 4:
                        c52Var.q0();
                        break;
                    case 5:
                        c52Var.q0();
                        break;
                    default:
                        c52Var.v0();
                        break;
                }
            }
        });
        editText.setOnEditorActionListener(new j(this, (byte) 6));
        editText.addTextChangedListener(new z42(this));
        SpannableString spannableString = new SpannableString("⇅");
        this.C0 = spannableString;
        zn2 zn2Var = new zn2(R.drawable.wallet_currency_exchange, 0);
        zn2Var.x = 0.72f;
        spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("G");
        this.D0 = spannableString2;
        zn2 zn2Var2 = new zn2(R.drawable.wallet_gram_small, 0);
        zn2Var2.d = false;
        spannableString2.setSpan(zn2Var2, 0, spannableString2.length(), 33);
        hn hnVar = new hn(context, false, true, true, true, true);
        this.i0 = hnVar;
        hnVar.c.m(0.35f, 320L, 3.5f, q53.h);
        hnVar.setScaleProperty(0.35f);
        hnVar.setText(g0(c.D(i), 0L));
        int i3 = ctb.d6;
        int i4 = ctb.z6;
        wtb p = aub.p(i3, i4);
        aub.m(hnVar, p.a, p.b, 4, 0.0f, ysbVar);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o1("fonts/gram.ttf"));
        hnVar.setGravity(17);
        hnVar.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        hnVar.setAllowCancel(true);
        ShapeDrawable b0 = ctb.b0(gl.M(14.0f), ctb.p1(0.08f, ctb.v0(i4, this.c)));
        this.P = b0;
        hnVar.setSizeableBackground(b0);
        y42Var.addView(hnVar, uxe.t(-2, 28, 49, 0, 8, 0, 0));
        f4f.a(hnVar);
        final byte b5 = 6;
        hnVar.setOnClickListener(new View.OnClickListener(this) { // from class: s42
            public final /* synthetic */ c52 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b5;
                c52 c52Var = this.b;
                switch (b42) {
                    case 0:
                        c52Var.q0();
                        break;
                    case 1:
                        c52Var.n0();
                        break;
                    case 2:
                        c52Var.r0();
                        break;
                    case 3:
                        c52Var.q0();
                        break;
                    case 4:
                        c52Var.q0();
                        break;
                    case 5:
                        c52Var.q0();
                        break;
                    default:
                        c52Var.v0();
                        break;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        y42Var.addView(frameLayout3, uxe.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d0 = linearLayout;
        linearLayout.setOrientation(1);
        frameLayout3.addView(linearLayout, uxe.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.f0 = textView;
        textView.setTextSize(1, 14.0f);
        aub.X(textView, i4, ysbVar);
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        mm9.p(textView, 17, null, 2131742571);
        frameLayout3.addView(textView, uxe.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        f4f.a(textView);
        final byte b6 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: s42
            public final /* synthetic */ c52 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                c52 c52Var = this.b;
                switch (b42) {
                    case 0:
                        c52Var.q0();
                        break;
                    case 1:
                        c52Var.n0();
                        break;
                    case 2:
                        c52Var.r0();
                        break;
                    case 3:
                        c52Var.q0();
                        break;
                    case 4:
                        c52Var.q0();
                        break;
                    case 5:
                        c52Var.q0();
                        break;
                    default:
                        c52Var.v0();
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
        this.f1 = false;
        TextView textView2 = new TextView(context);
        this.j0 = textView2;
        z67 z67Var = new z67(0, true, false, null);
        this.Q = z67Var;
        z67Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = z67Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, gl.O(0.5f)));
        int i5 = ctb.bm;
        paint.setColor(ctb.v0(i5, this.c));
        z67Var.w = Integer.valueOf(ctb.v0(i5, this.c));
        textView2.setPadding(gl.M(15.0f), gl.M(7.0f), gl.M(19.0f), gl.M(8.0f));
        textView2.setBackground(z67Var);
        textView2.setTextSize(1, 14.0f);
        aub.X(textView2, i4, ysbVar);
        textView2.setTypeface(gl.o());
        textView2.setVisibility(8);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setMaxLines(4);
        linearLayout.addView(textView2, uxe.t(-2, -2, 49, 32, 12, 32, 0));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: s42
            public final /* synthetic */ c52 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b;
                c52 c52Var = this.b;
                switch (b42) {
                    case 0:
                        c52Var.q0();
                        break;
                    case 1:
                        c52Var.n0();
                        break;
                    case 2:
                        c52Var.r0();
                        break;
                    case 3:
                        c52Var.q0();
                        break;
                    case 4:
                        c52Var.q0();
                        break;
                    case 5:
                        c52Var.q0();
                        break;
                    default:
                        c52Var.v0();
                        break;
                }
            }
        });
        f4f.b(textView2, 0.02f, 1.2f);
        t96 t96Var = new t96(context, ysbVar);
        this.k0 = t96Var;
        aub.X(t96Var, ctb.q7, ysbVar);
        aub.G(t96Var, ctb.Fi, ysbVar);
        t96Var.setTextSize(1, 14.0f);
        t96Var.setGravity(17);
        t96Var.setTypeface(gl.o());
        t96Var.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        t0(false);
        linearLayout.addView(t96Var, uxe.t(-2, -2, 49, 0, 10, 0, 0));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.v0 = frameLayout4;
        frameLayout4.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f));
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.w0 = frameLayout5;
        frameLayout4.setClipChildren(false);
        frameLayout4.setClipToPadding(false);
        frameLayout5.setClipChildren(false);
        frameLayout5.setClipToPadding(false);
        frameLayout4.addView(frameLayout5, uxe.c(-1.0f, -1));
        TextView textView3 = new TextView(context);
        this.l0 = textView3;
        aub.X(textView3, i4, ysbVar);
        textView3.setTextSize(1, 14.0f);
        textView3.setGravity(17);
        frameLayout5.addView(textView3, uxe.e(-1, 20, 55));
        TextView textView4 = new TextView(context);
        this.m0 = textView4;
        aub.X(textView4, i4, ysbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        textView4.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        textView4.setVisibility(8);
        frameLayout5.addView(textView4, uxe.d(-1, -2.0f, 55, 0.0f, 24.0f, 0.0f, 0.0f));
        SpannableString spannableString3 = new SpannableString(ve6.M0(2131748525, null));
        this.n0 = spannableString3;
        spannableString3.setSpan(new ee6(gl.M(80.0f), textView4), 0, spannableString3.length(), 33);
        o51 i6 = nsb.i(24, ysbVar, context, true);
        this.A0 = i6;
        i6.setText(ve6.M0(2131742643, null));
        i6.setEnabled(false);
        final byte b7 = 2;
        i6.setOnClickListener(new View.OnClickListener(this) { // from class: s42
            public final /* synthetic */ c52 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b7;
                c52 c52Var = this.b;
                switch (b42) {
                    case 0:
                        c52Var.q0();
                        break;
                    case 1:
                        c52Var.n0();
                        break;
                    case 2:
                        c52Var.r0();
                        break;
                    case 3:
                        c52Var.q0();
                        break;
                    case 4:
                        c52Var.q0();
                        break;
                    case 5:
                        c52Var.q0();
                        break;
                    default:
                        c52Var.v0();
                        break;
                }
            }
        });
        frameLayout5.addView(i6, uxe.e(-1, 48, 87));
        frameLayout.addView(frameLayout4, uxe.d(-1, 92.0f, 87, 0.0f, 0.0f, 0.0f, 70.0f));
        C0(false, false);
        nr7.f(i).b(this, nr7.c4);
        x0();
        this.U = true;
        c.D(i).n0(user, new v42(this, (byte) 0));
    }

    public static int f0(BigDecimal bigDecimal) {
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
        return i0(this.v0);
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
        return selectedCurrencyRate != null ? selectedCurrencyRate.exp : TextUtils.equals(c.D(this.J).h.g(), "USD") ? 2 : 0;
    }

    private BigDecimal getCurrencyPerGram() {
        c D = c.D(this.J);
        D.h.f();
        double h = D.h.h();
        double d = fg7.s1(this.J).l4.k.i;
        return (h <= 0.0d || d <= 0.0d || Double.isNaN(h) || Double.isInfinite(h) || Double.isNaN(d) || Double.isInfinite(d)) ? BigDecimal.ZERO : BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
    }

    private long getGramNanoAmount() {
        BigDecimal o0 = o0(this.h0.getText().toString());
        if (this.G0) {
            BigDecimal currencyPerGram = getCurrencyPerGram();
            if (currencyPerGram.signum() <= 0) {
                return 0L;
            }
            o0 = o0.divide(currencyPerGram, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
        }
        BigInteger bigInteger = o0.movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    private String getGramsText() {
        long gramNanoAmount = getGramNanoAmount();
        DecimalFormat decimalFormat = this.g1;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.g1 = decimalFormat;
        }
        return gramNanoAmount > 0 ? decimalFormat.format(BigDecimal.valueOf(gramNanoAmount, 9)) : "";
    }

    private TL_wallet.currencyRate getSelectedCurrencyRate() {
        y53 y53Var = c.D(this.J).h;
        TL_wallet.currencyRates f = y53Var.f();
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
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, y53Var.g())) {
                return currencyrate2;
            }
        }
        return null;
    }

    public static String h0(long j) {
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public static BigDecimal o0(String str) {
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

    public static void s0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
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

    private void setFeeVisibilityProgress(float f) {
        this.q0 = f;
        TextView textView = this.m0;
        textView.setAlpha(f);
        textView.setVisibility(f > 0.0f ? 0 : 8);
        requestLayout();
    }

    public final void A0() {
        float max = Math.max(this.z0, Math.max(0.0f, Math.min(1.0f, this.y0)));
        this.z0 = max;
        float f = 1.0f - max;
        float f2 = this.y0;
        boolean z = this.x0 == null && f2 == 1.0f;
        mzc mzcVar = this.g0;
        mzcVar.e(f2, max, z);
        mzcVar.setTranslationY((1.0f - this.y0) * (((this.c0.getHeight() / 2.0f) - mzcVar.getTop()) - (mzcVar.getHeight() / 2.0f)));
        float f3 = this.z0;
        hn hnVar = this.i0;
        hnVar.setAlpha(f3);
        hnVar.setTranslationY(gl.M(16.0f) * f);
        float f4 = this.z0;
        FrameLayout frameLayout = this.e0;
        frameLayout.setAlpha(f4);
        frameLayout.setTranslationY(gl.M(16.0f) * f);
        float f5 = this.z0;
        FrameLayout frameLayout2 = this.w0;
        frameLayout2.setAlpha(f5);
        frameLayout2.setTranslationY(gl.M(24.0f) * f);
    }

    public final void B0() {
        c0();
        if (!this.M0 || this.c0.getHeight() <= 0) {
            return;
        }
        FrameLayout frameLayout = this.v0;
        if (frameLayout.getHeight() > 0) {
            boolean z = this.N0;
            float f = this.L0;
            if (!z) {
                f = 1.0f - f;
            }
            float f2 = this.T0;
            float A = of4.A(this.U0, f2, f, f2);
            float f3 = this.R0;
            float A2 = of4.A(this.S0, f3, f, f3);
            frameLayout.setTranslationY(A - (getBottomYOnScreen() - frameLayout.getTranslationY()));
            vyc vycVar = this.M;
            vycVar.setTranslationY(A2 - (i0(vycVar) - vycVar.getTranslationY()));
            z0();
        }
    }

    @Override // x12
    public final void C() {
        d0();
        Activity activity = this.a0;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.b0);
            } catch (Exception e) {
                ae4.g(e, true);
            }
            this.a0 = null;
        }
        j22 j22Var = this.d;
        j22Var.g2.setDrawGlassTitle(true);
        this.W0 = false;
        this.X0 = false;
        ht htVar = this.Z0;
        if (htVar != null) {
            removeCallbacks(htVar);
            this.Z0 = null;
        }
        hd hdVar = this.e1;
        if (hdVar != null) {
            hdVar.dismiss();
        }
        this.N.setVisibility(8);
        EditTextBoldCursor editTextBoldCursor = this.h0;
        j22Var.j(editTextBoldCursor);
        editTextBoldCursor.clearFocus();
    }

    public final void C0(boolean z, boolean z2) {
        float f;
        float f2;
        if (z2 && this.B0 == z) {
            return;
        }
        this.B0 = z;
        o51 o51Var = this.A0;
        o51Var.animate().cancel();
        TextView textView = this.l0;
        textView.animate().cancel();
        TextView textView2 = this.m0;
        textView2.animate().cancel();
        float f3 = 0.0f;
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.8f;
            f2 = 0.0f;
            f3 = gl.M(60.0f);
        }
        if (z2) {
            o51Var.setVisibility(0);
            ViewPropertyAnimator duration = o51Var.animate().alpha(f2).scaleX(f).scaleY(f).setDuration(320L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).withEndAction(new r42(this, r6)).start();
            textView.animate().translationY(f3).setDuration(320L).setInterpolator(q53Var).start();
            textView2.animate().translationY(f3).setDuration(320L).setInterpolator(q53Var).start();
            return;
        }
        o51Var.setVisibility(z ? (byte) 0 : (byte) 4);
        o51Var.setAlpha(f2);
        o51Var.setScaleX(f);
        o51Var.setScaleY(f);
        textView.setTranslationY(f3);
        textView2.setTranslationY(f3);
    }

    @Override // x12
    public final void G(float f, float f2) {
        this.L0 = f;
        B0();
        this.j1 = getBottomYOnScreen();
        this.k1 = i0(this.M);
        this.l1 = this.L.getTranslationY() + r1.getTop();
        this.i1 = true;
    }

    @Override // x12
    public final void H() {
        if (this.M0) {
            boolean z = this.N0;
            float f = this.L0;
            if (!z) {
                f = 1.0f - f;
            }
            boolean z2 = f < 0.999f && this.i1;
            this.h1 = z2;
            if (z2) {
                post(new r42(this, (byte) 5));
            }
            this.M0 = false;
            c0();
            float bottomYOnScreen = getBottomYOnScreen();
            FrameLayout frameLayout = this.v0;
            frameLayout.setTranslationY(this.U0 - (bottomYOnScreen - frameLayout.getTranslationY()));
            vyc vycVar = this.M;
            vycVar.setTranslationY(this.S0 - (i0(vycVar) - vycVar.getTranslationY()));
            this.V0 = true;
            requestLayout();
        }
    }

    @Override // x12
    public final void I(boolean z) {
        this.M0 = true;
        this.V0 = false;
        this.N0 = z;
        this.L0 = z ? 0.0f : 1.0f;
        this.i1 = false;
        boolean z2 = this.h1;
        FrameLayout frameLayout = this.L;
        vyc vycVar = this.M;
        if (z2) {
            this.h1 = false;
            this.T0 = this.j1;
            this.R0 = this.k1;
            this.n1 = this.l1 - frameLayout.getTop();
        } else {
            this.T0 = this.O0 ? this.P0 : getBottomYOnScreen();
            this.R0 = this.O0 ? this.Q0 : i0(vycVar);
            this.n1 = this.m1 >= 0 ? r5 - frameLayout.getTop() : 0.0f;
        }
        this.U0 = getBottomYOnScreen() - this.v0.getTranslationY();
        this.S0 = i0(vycVar) - vycVar.getTranslationY();
        B0();
    }

    @Override // x12
    public final void J(int i) {
        if (i == 2) {
            cwc.N0(this.J, this.c, getContext());
        } else if (i == 3) {
            n0();
        }
    }

    @Override // x12
    public final void M() {
        d0();
        u0();
    }

    @Override // x12
    public final void N(int i, int i2) {
        int i3;
        j22 j22Var = this.d;
        boolean z = j22Var.y2.Q() > gl.M(20.0f);
        this.K0 = z;
        this.n = z;
        int M = z ? 0 : gl.M(70.0f);
        int round = Math.round(gl.M(32.0f) * this.q0) + gl.M(92.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.v0.getLayoutParams();
        layoutParams.height = round;
        layoutParams.bottomMargin = M;
        if (this.K0) {
            i3 = gl.M(56.0f);
            j22Var.J = false;
        } else if (j22Var.l()) {
            i3 = (int) (i2 / 3.5f);
            j22Var.J = true;
        } else {
            i3 = (i2 / 5) << 1;
            j22Var.J = true;
        }
        int d = m00.d(1.0f, i3, 0) + j22Var.T.c;
        FrameLayout frameLayout = this.L;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
        if (layoutParams2.topMargin != d) {
            layoutParams2.topMargin = d;
            frameLayout.setLayoutParams(layoutParams2);
        }
        int e = sw6.e(4.0f, d - j22Var.T.c, 0);
        vyc vycVar = this.M;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) vycVar.getLayoutParams();
        int max = Math.max(0, this.K0 ? gl.M(4.0f) + a.getCurrentActionBarHeight() : e - gl.M(4.0f));
        if (layoutParams3.topMargin != max) {
            layoutParams3.topMargin = max;
            vycVar.setLayoutParams(layoutParams3);
        }
        y0();
    }

    @Override // x12
    public final void T(x12 x12Var) {
        Activity X;
        d0();
        Activity activity = this.a0;
        j22 j22Var = this.d;
        if (activity == null && !j22Var.m() && Math.min(j22Var.g0, j22Var.h0) < gl.M(700.0f) && (X = gl.X(getContext())) != null) {
            try {
                this.b0 = X.getRequestedOrientation();
                X.setRequestedOrientation(1);
                this.a0 = X;
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        this.W0 = false;
        this.Y0 = false;
        EditTextBoldCursor editTextBoldCursor = this.h0;
        editTextBoldCursor.setFocusableInTouchMode(true);
        editTextBoldCursor.setShowSoftInputOnFocus(true);
        this.X0 = false;
        this.M0 = false;
        this.h1 = false;
        this.i1 = false;
        this.V0 = false;
        this.c0.setTranslationY(0.0f);
        this.v0.setTranslationY(0.0f);
        vyc vycVar = this.M;
        vycVar.setTranslationY(0.0f);
        vycVar.setAlpha(1.0f);
        this.O0 = false;
        j22Var.g2.setTitle(ve6.M0(2131742639, null));
        j22Var.g2.setDrawGlassTitle(false);
        this.N.setVisibility(0);
        editTextBoldCursor.clearFocus();
        m0();
        mzc mzcVar = this.g0;
        float f = mzcVar.getDiamondView().f == null ? 1.0f : 0.0f;
        this.z0 = f;
        this.y0 = f;
        A0();
        if (this.y0 < 1.0f) {
            mzcVar.getDiamondView().l(new r42(this, (byte) 4));
        }
    }

    @Override // x12
    public final void U() {
        this.W0 = true;
        post(new r42(this, (byte) 6));
    }

    @Override // x12
    public final boolean Y() {
        return !this.Y0;
    }

    public final void c0() {
        float f;
        boolean z = this.N0;
        float f2 = this.L0;
        if (!z) {
            f2 = 1.0f - f2;
        }
        if (this.M0) {
            f = (1.0f - f2) * this.n1;
        } else {
            f = 0.0f;
        }
        FrameLayout frameLayout = this.L;
        if (frameLayout.getTranslationY() != f) {
            frameLayout.setTranslationY(f);
            this.d.q1(this, 0);
        }
    }

    public final void d0() {
        this.g0.getDiamondView().l(null);
        tua tuaVar = this.x0;
        if (tuaVar != null) {
            tuaVar.d();
        }
        this.y0 = 1.0f;
        A0();
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.c4) {
            boolean z = this.t0;
            w0();
            if (z != this.t0) {
                m0();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        d52 d52Var = this.d.i2;
        z0();
        if (this.x0 != null || this.y0 < 1.0f) {
            A0();
        }
        super.dispatchDraw(canvas);
        p0();
    }

    public final String e0(long j, BigDecimal bigDecimal) {
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        int max = Math.max(0, Math.min(getCurrencyFractionDigits(), 20));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal scale = movePointLeft.setScale(max, roundingMode);
        if (scale.signum() == 0 && movePointLeft.signum() != 0) {
            scale = movePointLeft.setScale(Math.min(20, Math.max(max, movePointLeft.scale())), roundingMode);
        }
        int f0 = f0(bigDecimal);
        if (scale.scale() > f0) {
            scale = scale.setScale(f0, RoundingMode.DOWN);
        }
        BigDecimal multiply = BigDecimal.valueOf(Long.MAX_VALUE, 9).multiply(bigDecimal);
        if (scale.compareTo(multiply) > 0) {
            scale = multiply.setScale(scale.scale(), RoundingMode.DOWN);
        }
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public final SpannableStringBuilder g0(c cVar, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.q(j, false));
        s0(spannableStringBuilder, length, spannableStringBuilder.length(), getCurrencyDecimalSeparator());
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.C0);
    }

    @Override // x12
    public int getButtonsHideOffset() {
        return gl.M(62.0f);
    }

    @Override // x12
    public int getCurrentItemTop() {
        FrameLayout frameLayout = this.L;
        int top = frameLayout.getTop() + ((int) frameLayout.getTranslationY());
        if (top <= 0) {
            top = getListTopPadding();
        }
        return gl.M(13.0f) + Math.max(0, top - (gl.M(12.0f) + this.d.T.c));
    }

    @Override // x12
    public int getCustomBackground() {
        return ctb.v0(ctb.d6, this.c);
    }

    @Override // x12
    public int getFirstOffset() {
        return gl.M(5.0f) + getListTopPadding();
    }

    @Override // x12
    public int getImeMode() {
        return 1;
    }

    @Override // x12
    public int getListTopPadding() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L.getLayoutParams();
        if (layoutParams == null) {
            return 0;
        }
        return layoutParams.topMargin;
    }

    public byte[] getPublicKey() {
        if (this.T == null) {
            return null;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.T;
            if (i >= bArr.length) {
                return null;
            }
            if (bArr[i] != 0) {
                return bArr;
            }
            i++;
        }
    }

    @Override // x12
    public final void i() {
        try {
            r7 r7Var = this.O;
            ysb ysbVar = this.c;
            if (r7Var != null) {
                r7Var.setIconColor(ctb.v0(ctb.G6, ysbVar));
            }
            ShapeDrawable shapeDrawable = this.P;
            if (shapeDrawable != null) {
                ctb.A1(ctb.p1(0.08f, ctb.v0(ctb.z6, ysbVar)), shapeDrawable);
                hn hnVar = this.i0;
                if (hnVar != null) {
                    hnVar.invalidate();
                }
            }
            z67 z67Var = this.Q;
            if (z67Var != null) {
                int v0 = ctb.v0(ctb.bm, ysbVar);
                z67Var.c.setColor(v0);
                z67Var.w = Integer.valueOf(v0);
                TextView textView = this.j0;
                if (textView != null) {
                    textView.invalidate();
                }
            }
            zn2 zn2Var = this.R;
            if (zn2Var != null) {
                zn2Var.y = ctb.v0(ctb.Fi, ysbVar);
                t96 t96Var = this.k0;
                if (t96Var != null) {
                    t96Var.invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final float i0(View view) {
        float f = 0.0f;
        while (view.getParent() instanceof View) {
            View view2 = (View) view.getParent();
            f += view.getY() - view2.getScrollY();
            view = view2;
        }
        view.getLocationOnScreen(this.J0);
        return (f + r1[1]) - this.d.E1;
    }

    @Override // x12
    public final void j(ArrayList arrayList) {
        arrayList.add(this.L);
        arrayList.add(this.M);
    }

    public final float j0(View view) {
        if (view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return Float.POSITIVE_INFINITY;
        }
        return ((1.0f - view.getScaleY()) * view.getPivotY()) + (i0(view) - this.w0.getTranslationY());
    }

    public final /* synthetic */ CharSequence k0(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        StringBuilder sb = new StringBuilder();
        sb.append(spanned.subSequence(0, i3).toString());
        sb.append((Object) charSequence.subSequence(i, i2));
        sb.append((Object) spanned.subSequence(i4, spanned.length()));
        String sb2 = sb.toString();
        int i5 = 9;
        BigDecimal valueOf = BigDecimal.valueOf(Long.MAX_VALUE, 9);
        if (this.G0) {
            BigDecimal currencyPerGram = getCurrencyPerGram();
            valueOf = valueOf.multiply(currencyPerGram);
            i5 = f0(currencyPerGram);
        }
        int max = Math.max(sb2.indexOf(46), sb2.indexOf(44));
        if (max >= 0 && (sb2.length() - max) - 1 > i5) {
            return spanned.subSequence(i3, i4);
        }
        if (o0(sb2).compareTo(valueOf) > 0) {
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

    public final /* synthetic */ void l0(ValueAnimator valueAnimator) {
        setFeeVisibilityProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void m0() {
        if (this.W || TextUtils.isEmpty(this.S)) {
            return;
        }
        ql4 ql4Var = this.u0;
        if (ql4Var != null) {
            ql4Var.run();
            this.u0 = null;
        }
        this.s0 = -1L;
        x0();
        c D = c.D(this.J);
        if (this.t0) {
            this.u0 = D.l(this.S, Math.max(100000000L, getGramNanoAmount()), this.E0, this.F0 ? getPublicKey() : null, new v42(this, (byte) 1));
        }
    }

    public final void n0() {
        if (this.W || this.Y0 || this.Z0 != null || this.e1 != null) {
            return;
        }
        q0();
        ht htVar = new ht((Object) this, SystemClock.uptimeMillis() + 1500, (byte) 7);
        this.Z0 = htVar;
        post(htVar);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.V0) {
            this.V0 = false;
            this.c0.setTranslationY(0.0f);
            this.v0.setTranslationY(0.0f);
            this.M.setTranslationY(0.0f);
            p0();
        } else if (this.M0) {
            B0();
        }
        z0();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        if (!z) {
            u0();
        }
        super.onWindowFocusChanged(z);
    }

    public final void p0() {
        if (!this.W0 || this.M0 || this.V0 || !isAttachedToWindow() || Math.abs(getTranslationY()) >= 0.5f || this.c0.getHeight() <= 0 || this.v0.getHeight() <= 0) {
            return;
        }
        this.P0 = getBottomYOnScreen();
        this.Q0 = i0(this.M);
        this.m1 = this.L.getTop();
        this.O0 = true;
    }

    @Override // x12
    public final int q() {
        return 1;
    }

    public final void q0() {
        if (this.W || this.Y0) {
            return;
        }
        j22 j22Var = this.d;
        if (j22Var.N) {
            return;
        }
        if (!this.W0) {
            this.X0 = true;
            return;
        }
        this.X0 = false;
        EditTextBoldCursor editTextBoldCursor = this.h0;
        editTextBoldCursor.setFocusableInTouchMode(true);
        editTextBoldCursor.setShowSoftInputOnFocus(true);
        j22Var.A0(editTextBoldCursor, true);
        editTextBoldCursor.requestFocus();
        j22Var.w(editTextBoldCursor);
        editTextBoldCursor.postDelayed(new r42(this, (byte) 2), 220L);
    }

    @Override // x12
    public final boolean r() {
        j22 j22Var = this.d;
        if (j22Var.y2.Q() <= gl.M(20.0f)) {
            return false;
        }
        this.X0 = false;
        ht htVar = this.Z0;
        if (htVar != null) {
            removeCallbacks(htVar);
            this.Z0 = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.h0;
        editTextBoldCursor.clearFocus();
        j22Var.j(editTextBoldCursor);
        return true;
    }

    public final void r0() {
        o51 o51Var = this.A0;
        if (!o51Var.e0 || o51Var.R) {
            return;
        }
        c D = c.D(this.J);
        long gramNanoAmount = getGramNanoAmount();
        long A = D.A();
        if (!WalletEngine2.isValidAddress(this.S) || gramNanoAmount <= 0) {
            return;
        }
        long f = fg7.s1(this.J).l4.x0.f();
        if (gramNanoAmount < f) {
            String e0 = this.G0 ? e0(f, getCurrencyPerGram()) : h0(f);
            this.h0.setText(e0);
            this.h0.setSelection(e0.length());
            EditTextBoldCursor editTextBoldCursor = this.h0;
            int i = -this.H0;
            this.H0 = i;
            gl.B3(i, editTextBoldCursor, null);
            return;
        }
        if (gramNanoAmount > A) {
            jx0.E.a();
            t96 t96Var = this.k0;
            int i2 = -this.H0;
            this.H0 = i2;
            gl.B3(i2, t96Var, null);
            return;
        }
        fg7 s1 = fg7.s1(this.J);
        long M1 = s1.M1(this.K.id);
        final byte b = 0;
        final byte b2 = 1;
        this.d1 = s1.l4.w0.f && M1 > 0 && (((double) gramNanoAmount) / 1.0E9d) * s1.l4.k.i < (((double) M1) / 1000.0d) * s1.l4.B3.i;
        this.A0.setLoading(true);
        this.Y0 = true;
        this.X0 = false;
        ht htVar = this.Z0;
        if (htVar != null) {
            removeCallbacks(htVar);
            this.Z0 = null;
        }
        this.a1 = null;
        D.q0(this.K, this.S, gramNanoAmount, this.E0, this.F0 ? getPublicKey() : null, null, null, new shc(this) { // from class: w42
            public final /* synthetic */ c52 b;

            {
                this.b = this;
            }

            @Override // shc
            public final void a(Object obj) {
                byte b3 = b;
                c52 c52Var = this.b;
                switch (b3) {
                    case 0:
                        String str = (String) obj;
                        o51 o51Var2 = c52Var.A0;
                        j22 j22Var = c52Var.d;
                        if (!c52Var.W && !j22Var.N) {
                            if (!c.N(str)) {
                                if (!TextUtils.isEmpty(str)) {
                                    o51Var2.setLoading(false);
                                    c52Var.Y0 = false;
                                    p31.Y().f0(str, false);
                                    break;
                                } else {
                                    j22Var.dismiss();
                                    break;
                                }
                            } else {
                                o51Var2.setLoading(false);
                                c52Var.Y0 = false;
                                break;
                            }
                        }
                        break;
                    default:
                        c52Var.a1 = (TL_wallet.walletTransaction) obj;
                        break;
                }
            }
        }, new shc(this) { // from class: w42
            public final /* synthetic */ c52 b;

            {
                this.b = this;
            }

            @Override // shc
            public final void a(Object obj) {
                byte b3 = b2;
                c52 c52Var = this.b;
                switch (b3) {
                    case 0:
                        String str = (String) obj;
                        o51 o51Var2 = c52Var.A0;
                        j22 j22Var = c52Var.d;
                        if (!c52Var.W && !j22Var.N) {
                            if (!c.N(str)) {
                                if (!TextUtils.isEmpty(str)) {
                                    o51Var2.setLoading(false);
                                    c52Var.Y0 = false;
                                    p31.Y().f0(str, false);
                                    break;
                                } else {
                                    j22Var.dismiss();
                                    break;
                                }
                            } else {
                                o51Var2.setLoading(false);
                                c52Var.Y0 = false;
                                break;
                            }
                        }
                        break;
                    default:
                        c52Var.a1 = (TL_wallet.walletTransaction) obj;
                        break;
                }
            }
        });
    }

    public void setSendTransitionProgress(float f) {
        this.M.setAlpha(1.0f - f);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0(boolean z) {
        t96 t96Var = this.k0;
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ve6.M0(2131742726, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) ve6.M0(2131742780, null));
            spannableStringBuilder.append((CharSequence) " >");
            zn2 zn2Var = new zn2(R.drawable.settings_arrow, 0);
            zn2Var.y = ctb.v0(ctb.Fi, this.c);
            float O = gl.O(0.66f);
            zn2Var.r = 0.0f;
            zn2Var.s = O;
            this.R = zn2Var;
            spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new m31(this, (byte) 4), length, spannableStringBuilder.length(), 33);
            t96Var.setText(spannableStringBuilder);
        }
        t96Var.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setDuration(320L).setInterpolator(q53.h).start();
    }

    public final void u0() {
        if (!this.Y0 || this.W) {
            return;
        }
        this.X0 = false;
        EditTextBoldCursor editTextBoldCursor = this.h0;
        editTextBoldCursor.setShowSoftInputOnFocus(false);
        editTextBoldCursor.setFocusable(false);
        editTextBoldCursor.clearFocus();
        setFocusableInTouchMode(true);
        requestFocus();
    }

    public final void v0() {
        BigDecimal currencyPerGram = getCurrencyPerGram();
        if (this.G0 || currencyPerGram.signum() > 0) {
            long gramNanoAmount = getGramNanoAmount();
            this.G0 = !this.G0;
            this.g0.d(c.D(this.J), this.G0);
            String e0 = gramNanoAmount <= 0 ? "" : this.G0 ? e0(gramNanoAmount, currencyPerGram) : h0(gramNanoAmount);
            EditTextBoldCursor editTextBoldCursor = this.h0;
            editTextBoldCursor.setText(e0);
            editTextBoldCursor.setSelection(e0.length());
        }
    }

    @Override // x12
    public final void w() {
        if (this.W) {
            return;
        }
        this.W = true;
        d0();
        wwc wwcVar = this.b1;
        if (wwcVar != null) {
            AnimatorSet animatorSet = wwcVar.m;
            if (!wwcVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    wwcVar.a(false);
                }
            }
            this.b1 = null;
        }
        a0d a0dVar = this.c1;
        if (a0dVar != null) {
            AnimatorSet animatorSet2 = a0dVar.m;
            if (!a0dVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    a0dVar.b();
                }
            }
            this.c1 = null;
        }
        ValueAnimator valueAnimator = this.r0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r0 = null;
        }
        Activity activity = this.a0;
        if (activity != null) {
            try {
                activity.setRequestedOrientation(this.b0);
            } catch (Exception e) {
                ae4.g(e, true);
            }
            this.a0 = null;
        }
        this.d0.animate().cancel();
        this.f0.animate().cancel();
        this.k0.animate().cancel();
        this.A0.animate().cancel();
        this.l0.animate().cancel();
        this.m0.animate().cancel();
        ht htVar = this.Z0;
        if (htVar != null) {
            removeCallbacks(htVar);
            this.Z0 = null;
        }
        hd hdVar = this.e1;
        if (hdVar != null) {
            hdVar.dismiss();
        }
        ql4 ql4Var = this.u0;
        if (ql4Var != null) {
            ql4Var.run();
            this.u0 = null;
        }
        nr7.f(this.J).n(this, nr7.c4);
        j22 j22Var = this.d;
        j22Var.g2.x().removeView(this.N);
        j22Var.j(this.h0);
    }

    public final void w0() {
        SpannableStringBuilder g0;
        y0();
        int i = this.J;
        c D = c.D(i);
        long A = D.A();
        long gramNanoAmount = getGramNanoAmount();
        long f = fg7.s1(i).l4.x0.f();
        EditTextBoldCursor editTextBoldCursor = this.h0;
        if (gramNanoAmount > 0 && gramNanoAmount < f) {
            String e0 = this.G0 ? e0(f, getCurrencyPerGram()) : h0(f);
            editTextBoldCursor.setText(e0);
            editTextBoldCursor.setSelection(e0.length());
            int i2 = -this.H0;
            this.H0 = i2;
            gl.B3(i2, editTextBoldCursor, null);
            return;
        }
        boolean z = false;
        boolean z2 = WalletEngine2.isValidAddress(this.S) && gramNanoAmount <= A;
        t0(!TextUtils.isEmpty(editTextBoldCursor.getText()) && gramNanoAmount > A);
        String gramsText = getGramsText();
        boolean z3 = this.S == null && this.U;
        o51 o51Var = this.A0;
        o51Var.setLoading(z3);
        o51Var.i(TextUtils.isEmpty(gramsText) ? ve6.M0(2131742643, null) : ve6.V(null, null, 2131742644, c.x(gramsText)), true, true);
        boolean isEmpty = TextUtils.isEmpty(editTextBoldCursor.getText());
        boolean z4 = !isEmpty;
        if (!isEmpty && z2 && !this.V) {
            z = true;
        }
        o51Var.setEnabled(z);
        C0(z4, this.W0);
        x0();
        this.g0.d(c.D(i), this.G0);
        if (this.G0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.D0).append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            if (this.I0 == null) {
                DecimalFormat decimalFormat = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
                this.I0 = decimalFormat;
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            }
            spannableStringBuilder.append((CharSequence) this.I0.format(BigDecimal.valueOf(gramNanoAmount).movePointLeft(9)));
            s0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
            spannableStringBuilder.append((CharSequence) " ");
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) ve6.M0(2131749279, null));
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
            g0 = spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.C0);
        } else {
            g0 = g0(D, gramNanoAmount);
        }
        this.i0.setText(g0);
    }

    public final void x0() {
        int i = this.J;
        c D = c.D(i);
        this.l0.setText(ve6.V(null, null, 2131742828, c.x(c.t(D.A(), true))));
        this.t0 = !D.O() && D.A() >= fg7.s1(i).l4.x0.f();
        boolean z = this.p0 | (!TextUtils.isEmpty(this.h0.getText()));
        this.p0 = z;
        boolean z2 = this.t0 && z;
        if (this.o0 != z2) {
            this.o0 = z2;
            ValueAnimator valueAnimator = this.r0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.r0 = null;
            }
            float f = z2 ? 1.0f : 0.0f;
            if (this.W0 && isAttachedToWindow()) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.q0, f);
                this.r0 = ofFloat;
                ofFloat.setDuration(320L);
                this.r0.setInterpolator(q53.h);
                this.r0.addUpdateListener(new ts1(this, (byte) 5));
                this.r0.start();
            } else {
                setFeeVisibilityProgress(f);
            }
        }
        long j = this.s0;
        TextView textView = this.m0;
        if (j >= 0) {
            textView.setText(ve6.V(null, null, 2131742714, c.w(j, false)));
        } else {
            textView.setText(ve6.V(null, null, 2131742714, this.n0));
        }
    }

    public final void y0() {
        TextView textView;
        LinearLayout linearLayout = this.d0;
        if (linearLayout == null || (textView = this.f0) == null) {
            return;
        }
        final byte b = 1;
        final byte b2 = 0;
        final boolean z = getGramNanoAmount() > 0 || this.j0.getVisibility() == 0 || this.K0;
        if (z != this.f1) {
            this.f1 = z;
            linearLayout.setVisibility(0);
            textView.setVisibility(0);
            ViewPropertyAnimator duration = linearLayout.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.8f).scaleY(z ? 1.0f : 0.8f).withEndAction(new Runnable(this) { // from class: x42
                public final /* synthetic */ c52 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    c52 c52Var = this.b;
                    switch (b3) {
                        case 0:
                            c52Var.d0.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            c52Var.f0.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).start();
            textView.animate().alpha(z ? 0.0f : 1.0f).scaleX(!z ? 1.0f : 0.8f).scaleY(z ? 0.8f : 1.0f).withEndAction(new Runnable(this) { // from class: x42
                public final /* synthetic */ c52 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    c52 c52Var = this.b;
                    switch (b3) {
                        case 0:
                            c52Var.d0.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            c52Var.f0.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L).setInterpolator(q53Var).start();
        }
    }

    public final void z0() {
        float f;
        View view = this.c0;
        if (view.getHeight() > 0) {
            if (this.v0.getHeight() > 0) {
                float i0 = i0(this.L);
                vyc vycVar = this.M;
                if (vycVar.getVisibility() == 0) {
                    f = Math.max(i0, (vycVar.getScaleY() * (vycVar.getContentBottom() - vycVar.getPivotY())) + vycVar.getPivotY() + i0(vycVar));
                } else {
                    f = i0;
                }
                float max = Math.max(0.0f, Math.min(Math.min(Math.min((i0 + r2.getHeight()) - ((FrameLayout.LayoutParams) r1.getLayoutParams()).bottomMargin, j0(this.l0)), j0(this.m0)), j0(this.A0)) - f);
                float min = Math.min(1.0f, Math.max(0.0f, max - (Math.min(gl.M(12.0f), max / 4.0f) * 2.0f)) / view.getHeight());
                view.setPivotX(view.getWidth() / 2.0f);
                view.setPivotY(view.getHeight() / 2.0f);
                view.setScaleX(min);
                view.setScaleY(min);
                view.setTranslationY(((max / 2.0f) + f) - ((view.getHeight() / 2.0f) + (i0(view) - view.getTranslationY())));
            }
        }
    }
}
