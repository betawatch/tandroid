// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class pzc extends sec implements kr7 {
    public LinearLayout E;
    public ozc F;
    public ShapeDrawable G;
    public y67 H;
    public EditTextBoldCursor I;
    public boolean J;
    public final Runnable K;
    public final ViewTreeObserver.OnWindowFocusChangeListener L;
    public SpannableString M;
    public SpannableString N;
    public hn O;
    public TextView P;
    public TextView Q;
    public t96 R;
    public TextView S;
    public SpannableString T;
    public qx0 U;
    public SpannableString V;
    public boolean W;
    public boolean X;
    public float Y;
    public ValueAnimator Z;
    public LinearLayout a0;
    public uua b0;
    public float c0;
    public float d0;
    public TL_wallet.walletUserAddress e;
    public o51 e0;
    public TLRPC.User f;
    public long f0;
    public boolean g0;
    public String h;
    public String h0;
    public boolean i0;
    public int j0;
    public int k0;
    public boolean l0;
    public boolean m0;
    public String n;
    public DecimalFormat n0;
    public DecimalFormat o0;
    public int p0;
    public boolean q0;
    public boolean r;
    public TL_wallet.walletTransaction r0;
    public long s;
    public dwc s0;
    public b0d t0;
    public ov1 u0;
    public xwc v0;
    public xyc w;
    public int w0;
    public f7 x;
    public int x0;
    public FrameLayout y;

    public pzc(int i, String str) {
        this.s = 0L;
        byte b = 0;
        this.K = new czc(this, b);
        this.L = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: dzc
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                pzc pzcVar = pzc.this;
                Runnable runnable = pzcVar.K;
                if (z && pzcVar.J && (editTextBoldCursor = pzcVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    pzcVar.I.post(runnable);
                }
            }
        };
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        setCurrentAccount(i);
        this.f = null;
        this.h = str;
        s0();
        this.r = true;
        c.D(this.currentAccount).m0(new ezc(this, b), str);
    }

    public static int i0(BigDecimal bigDecimal) {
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

    public static String m0(long j) {
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public static BigDecimal u0(String str) {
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

    public static void z0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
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

    public final void A0(String str) {
        this.n = str;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setTitle(ue6.M0(2131742637, null));
        }
    }

    public final void B0(boolean z) {
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) ue6.M0(2131742724, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) ue6.M0(2131742778, null));
            spannableStringBuilder.append((CharSequence) " >");
            zn2 zn2Var = new zn2(R.drawable.settings_arrow, 0);
            float O = gl.O(0.66f);
            zn2Var.r = 0.0f;
            zn2Var.s = O;
            spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new m31(this, (byte) 11), length, spannableStringBuilder.length(), 33);
            this.R.setText(spannableStringBuilder);
        }
        this.R.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setDuration(320L).setInterpolator(q53.h).start();
    }

    public final void C0() {
        E0();
        if (this.I == null || this.e0 == null) {
            return;
        }
        c D = c.D(this.currentAccount);
        long A = D.A();
        long l0 = l0();
        long f = fg7.s1(this.currentAccount).l4.x0.f();
        if (l0 > 0 && l0 < f) {
            String h0 = this.l0 ? h0(f, j0()) : m0(f);
            this.F.setAmountText(h0);
            this.I.setSelection(h0.length());
            EditTextBoldCursor editTextBoldCursor = this.I;
            int i = -this.p0;
            this.p0 = i;
            gl.B3(i, editTextBoldCursor, null);
            return;
        }
        boolean z = WalletEngine2.isValidRecipientAddress(this.h) && !this.r && l0 > 0 && l0 <= A;
        B0(!TextUtils.isEmpty(this.I.getText()) && l0 > A);
        long l02 = l0();
        DecimalFormat decimalFormat = this.n0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.n0 = decimalFormat;
        }
        String format = l02 > 0 ? decimalFormat.format(BigDecimal.valueOf(l02, 9)) : "";
        this.e0.setLoading(this.r || this.q0);
        this.e0.i(TextUtils.isEmpty(format) ? ue6.M0(2131742641, null) : ue6.V(null, null, 2131742642, c.x(format)), true, true);
        this.e0.setEnabled(z);
        D0();
        F0();
        boolean z2 = this.l0;
        hn hnVar = this.O;
        if (!z2) {
            hnVar.setText(k0(D, l0));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.N).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        if (this.o0 == null) {
            DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
            this.o0 = decimalFormat2;
            decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
        }
        spannableStringBuilder.append((CharSequence) this.o0.format(BigDecimal.valueOf(l0).movePointLeft(9)));
        z0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ue6.M0(2131749279, null));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
        hnVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.M));
    }

    public final void D0() {
        if (this.S != null) {
            c D = c.D(this.currentAccount);
            this.S.setText(ue6.V(null, null, 2131742826, c.x(c.t(D.A(), false))));
            boolean z = this.X;
            EditTextBoldCursor editTextBoldCursor = this.I;
            this.X = z | ((editTextBoldCursor == null || TextUtils.isEmpty(editTextBoldCursor.getText())) ? false : true);
            boolean z2 = (!D.O() || c.b(D.y(), this.h)) && this.X;
            if (z2) {
                long j = this.f0;
                qx0 qx0Var = this.U;
                if (j >= 0) {
                    qx0Var.setText(ue6.V(null, null, 2131742712, c.w(j, false)));
                } else {
                    qx0Var.setText(ue6.V(null, null, 2131742712, this.V));
                }
            }
            if (this.W == z2) {
                return;
            }
            this.W = z2;
            ValueAnimator valueAnimator = this.Z;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Z = null;
            }
            float f = z2 ? 1.0f : 0.0f;
            if (!this.U.isAttachedToWindow()) {
                y0(f);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y, f);
            this.Z = ofFloat;
            ofFloat.setDuration(320L);
            this.Z.setInterpolator(q53.h);
            this.Z.addUpdateListener(new a2c(this, (byte) 21));
            this.Z.start();
        }
    }

    public final void E0() {
        if (this.E == null || this.P == null) {
            return;
        }
        final boolean z = l0() > 0 || this.Q.getVisibility() == 0;
        if (z != this.m0) {
            this.m0 = z;
            this.E.setVisibility(0);
            this.P.setVisibility(0);
            final byte b = 0;
            ViewPropertyAnimator duration = this.E.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.8f).scaleY(z ? 1.0f : 0.8f).withEndAction(new Runnable(this) { // from class: hzc
                public final /* synthetic */ pzc b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    pzc pzcVar = this.b;
                    switch (b2) {
                        case 0:
                            pzcVar.E.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            pzcVar.P.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L);
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).start();
            final byte b2 = 1;
            this.P.animate().alpha(z ? 0.0f : 1.0f).scaleX(!z ? 1.0f : 0.8f).scaleY(z ? 0.8f : 1.0f).withEndAction(new Runnable(this) { // from class: hzc
                public final /* synthetic */ pzc b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    pzc pzcVar = this.b;
                    switch (b22) {
                        case 0:
                            pzcVar.E.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            pzcVar.P.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L).setInterpolator(q53Var).start();
        }
    }

    public final void F0() {
        this.F.d(c.D(this.currentAccount), this.l0);
    }

    public final void G0() {
        float f = this.c0;
        float f2 = 1.0f - f;
        float max = Math.max(this.d0, Math.max(0.0f, Math.min(1.0f, f)));
        this.d0 = max;
        float f3 = 1.0f - max;
        ozc ozcVar = this.F;
        float f4 = this.c0;
        ozcVar.e(f4, max, this.b0 == null && f4 == 1.0f);
        this.F.setTranslationY((((this.x.getHeight() / 2.0f) - this.F.getTop()) - (this.F.getHeight() / 2.0f)) * f2);
        this.O.setAlpha(this.d0);
        this.O.setTranslationY(gl.M(16.0f) * f3);
        this.y.setAlpha(this.d0);
        this.y.setTranslationY(gl.M(16.0f) * f3);
        this.a0.setAlpha(this.d0);
        for (int i = 0; i < this.a0.getChildCount(); i++) {
            this.a0.getChildAt(i).setTranslationY(gl.M(24.0f) * f3);
        }
    }

    @Override // sec
    public final CharSequence a0() {
        return ue6.M0(2131742637, null);
    }

    @Override // sec
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override // sec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.fragmentView = createView;
        final byte b = 1;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = etb.d6;
        cub.h(i, getResourceProvider(), view);
        cub.h(i, getResourceProvider(), this.actionBar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        r7 a = this.actionBar.x().a(1, R.drawable.ic_ab_other);
        a.setContentDescription(ue6.M0(2131754834, null));
        final byte b3 = 2;
        a.e(2, R.drawable.msg_addbot, ue6.M0(2131742778, null));
        byte b4 = 3;
        a.e(3, R.drawable.menu_comments, ue6.M0(2131742846, null));
        this.actionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 27));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        xyc xycVar = new xyc(this.resourceProvider, context, new czc(this, (byte) 5), new czc(this, (byte) 6));
        this.w = xycVar;
        frameLayout.addView(xycVar, vxe.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        xyc xycVar2 = this.w;
        if (xycVar2 != null) {
            xycVar2.a(this.h, this.f);
        }
        f7 f7Var = new f7(this, context);
        this.x = f7Var;
        f7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, vxe.e(-1, -2, 17));
        ozc ozcVar = new ozc(0, getResourceProvider(), context);
        this.F = ozcVar;
        if (ozcVar.getDiamondView().f == null) {
            this.d0 = 1.0f;
            this.c0 = 1.0f;
        }
        this.x.addView(this.F, vxe.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.F.getEditText();
        this.I = editText;
        editText.setFilters(new InputFilter[]{new t42(this, b4)});
        this.I.setImeOptions(33554438);
        this.I.setOnEditorActionListener(new jzc(this, b2));
        this.I.addTextChangedListener(new uk6(this, (byte) 26));
        long j = this.s;
        if (j > 0) {
            ozc ozcVar2 = this.F;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            ozcVar2.setAmountText((valueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : valueOf.stripTrailingZeros()).toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.I;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.M = new SpannableString("⇅");
        zn2 zn2Var = new zn2(R.drawable.wallet_currency_exchange, 0);
        zn2Var.x = 0.72f;
        SpannableString spannableString = this.M;
        spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
        this.N = new SpannableString("G");
        zn2 zn2Var2 = new zn2(R.drawable.wallet_gram_small, 0);
        zn2Var2.d = false;
        SpannableString spannableString2 = this.N;
        spannableString2.setSpan(zn2Var2, 0, spannableString2.length(), 33);
        hn hnVar = new hn(context, false, true, true, true, true);
        this.O = hnVar;
        hnVar.c.m(0.35f, 320L, 3.5f, q53.h);
        this.O.setScaleProperty(0.25f);
        this.O.setText(k0(c.D(this.currentAccount), 0L));
        hn hnVar2 = this.O;
        int i2 = etb.z6;
        ytb p = cub.p(i, i2);
        cub.m(hnVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.O.setTextSize(gl.M(14.0f));
        this.O.setTypeface(gl.o1("fonts/gram.ttf"));
        this.O.setGravity(17);
        this.O.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        this.O.setAllowCancel(true);
        int p1 = etb.p1(0.08f, getThemedColor(i2));
        hn hnVar3 = this.O;
        ShapeDrawable b0 = etb.b0(gl.M(14.0f), p1);
        this.G = b0;
        hnVar3.setSizeableBackground(b0);
        this.x.addView(this.O, vxe.t(-2, 28, 49, 0, 8, 0, 0));
        g4f.a(this.O);
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: bzc
            public final /* synthetic */ pzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b3;
                pzc pzcVar = this.b;
                switch (b5) {
                    case 0:
                        pzcVar.t0();
                        break;
                    case 1:
                        pzcVar.w0();
                        break;
                    case 2:
                        BigDecimal j0 = pzcVar.j0();
                        if (pzcVar.l0 || j0.signum() > 0) {
                            long l0 = pzcVar.l0();
                            pzcVar.l0 = !pzcVar.l0;
                            pzcVar.F0();
                            String h0 = l0 <= 0 ? "" : pzcVar.l0 ? pzcVar.h0(l0, j0) : pzc.m0(l0);
                            pzcVar.F.setAmountText(h0);
                            pzcVar.I.setSelection(h0.length());
                            break;
                        }
                        break;
                    default:
                        pzcVar.p0();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, vxe.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.E = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.E, vxe.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.P;
        int i3 = etb.Fi;
        cub.X(textView2, i3, getResourceProvider());
        cub.R(this.P, etb.Z(etb.p1(0.1f, getThemedColor(i3)), etb.p1(0.25f, getThemedColor(i3)), 14, 14), cub.K(0.1f, i3), cub.K(0.25f, i3), getResourceProvider());
        this.P.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        this.P.setGravity(17);
        this.P.setTypeface(gl.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131742778, null));
        spannableStringBuilder.append((CharSequence) " >");
        zn2 zn2Var3 = new zn2(R.drawable.settings_arrow, 0);
        float O = gl.O(0.66f);
        zn2Var3.r = 0.0f;
        zn2Var3.s = O;
        spannableStringBuilder.setSpan(zn2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.P.setText(spannableStringBuilder);
        this.y.addView(this.P, vxe.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        g4f.a(this.P);
        final byte b5 = 3;
        this.P.setOnClickListener(new View.OnClickListener(this) { // from class: bzc
            public final /* synthetic */ pzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b5;
                pzc pzcVar = this.b;
                switch (b52) {
                    case 0:
                        pzcVar.t0();
                        break;
                    case 1:
                        pzcVar.w0();
                        break;
                    case 2:
                        BigDecimal j0 = pzcVar.j0();
                        if (pzcVar.l0 || j0.signum() > 0) {
                            long l0 = pzcVar.l0();
                            pzcVar.l0 = !pzcVar.l0;
                            pzcVar.F0();
                            String h0 = l0 <= 0 ? "" : pzcVar.l0 ? pzcVar.h0(l0, j0) : pzc.m0(l0);
                            pzcVar.F.setAmountText(h0);
                            pzcVar.I.setSelection(h0.length());
                            break;
                        }
                        break;
                    default:
                        pzcVar.p0();
                        break;
                }
            }
        });
        this.E.setVisibility(4);
        this.E.setAlpha(0.0f);
        this.E.setScaleX(0.8f);
        this.E.setScaleY(0.8f);
        this.P.setVisibility(0);
        this.P.setAlpha(1.0f);
        this.P.setScaleX(1.0f);
        this.P.setScaleY(1.0f);
        this.m0 = false;
        this.Q = new TextView(context);
        y67 y67Var = new y67(0, true, false, null);
        y67Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = y67Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, gl.O(0.5f)));
        int i4 = etb.bm;
        paint.setColor(getThemedColor(i4));
        y67Var.w = Integer.valueOf(getThemedColor(i4));
        this.Q.setPadding(gl.M(15.0f), gl.M(7.0f), gl.M(19.0f), gl.M(8.0f));
        this.Q.setBackground(y67Var);
        this.H = y67Var;
        this.Q.setTextSize(1, 14.0f);
        cub.X(this.Q, i2, getResourceProvider());
        this.Q.setTypeface(gl.o());
        this.Q.setEllipsize(TextUtils.TruncateAt.END);
        this.Q.setMaxLines(4);
        boolean isEmpty = TextUtils.isEmpty(this.h0);
        TextView textView3 = this.Q;
        if (isEmpty) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(this.h0);
            this.Q.setVisibility(0);
        }
        this.E.addView(this.Q, vxe.t(-2, -2, 49, 32, 12, 32, 0));
        this.Q.setOnClickListener(new View.OnClickListener(this) { // from class: bzc
            public final /* synthetic */ pzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b2;
                pzc pzcVar = this.b;
                switch (b52) {
                    case 0:
                        pzcVar.t0();
                        break;
                    case 1:
                        pzcVar.w0();
                        break;
                    case 2:
                        BigDecimal j0 = pzcVar.j0();
                        if (pzcVar.l0 || j0.signum() > 0) {
                            long l0 = pzcVar.l0();
                            pzcVar.l0 = !pzcVar.l0;
                            pzcVar.F0();
                            String h0 = l0 <= 0 ? "" : pzcVar.l0 ? pzcVar.h0(l0, j0) : pzc.m0(l0);
                            pzcVar.F.setAmountText(h0);
                            pzcVar.I.setSelection(h0.length());
                            break;
                        }
                        break;
                    default:
                        pzcVar.p0();
                        break;
                }
            }
        });
        g4f.b(this.Q, 0.02f, 1.2f);
        E0();
        t96 t96Var = new t96(context, this.resourceProvider);
        this.R = t96Var;
        cub.X(t96Var, etb.q7, getResourceProvider());
        cub.G(this.R, i3, getResourceProvider());
        this.R.setTextSize(1, 14.0f);
        this.R.setGravity(17);
        this.R.setTypeface(gl.o());
        this.R.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        B0(false);
        this.E.addView(this.R, vxe.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.a0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.a0.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f));
        this.a0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{etb.p1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.S = textView4;
        cub.X(textView4, i2, getResourceProvider());
        this.S.setTextSize(1, 14.0f);
        this.S.setGravity(17);
        this.a0.addView(this.S, vxe.t(-1, -2, 55, 16, 0, 16, 0));
        this.T = new SpannableString(">");
        zn2 zn2Var4 = new zn2(R.drawable.settings_arrow, 0);
        float M = gl.M(1.0f);
        zn2Var4.r = 0.0f;
        zn2Var4.s = M;
        SpannableString spannableString3 = this.T;
        spannableString3.setSpan(zn2Var4, 0, spannableString3.length(), 33);
        qx0 qx0Var = new qx0((byte) 11, context, this);
        this.U = qx0Var;
        cub.X(qx0Var, i2, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        this.U.setVisibility(8);
        this.a0.addView(this.U, vxe.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(ue6.M0(2131748525, null));
        this.V = spannableString4;
        spannableString4.setSpan(new de6(gl.M(80.0f), this.U), 0, this.V.length(), 33);
        o51 o51Var = new o51(getResourceProvider(), context, true);
        o51Var.setRoundRadius(24);
        this.e0 = o51Var;
        o51Var.setText(ue6.M0(2131742641, null));
        this.e0.setEnabled(false);
        this.e0.setOnClickListener(new View.OnClickListener(this) { // from class: bzc
            public final /* synthetic */ pzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b;
                pzc pzcVar = this.b;
                switch (b52) {
                    case 0:
                        pzcVar.t0();
                        break;
                    case 1:
                        pzcVar.w0();
                        break;
                    case 2:
                        BigDecimal j0 = pzcVar.j0();
                        if (pzcVar.l0 || j0.signum() > 0) {
                            long l0 = pzcVar.l0();
                            pzcVar.l0 = !pzcVar.l0;
                            pzcVar.F0();
                            String h0 = l0 <= 0 ? "" : pzcVar.l0 ? pzcVar.h0(l0, j0) : pzc.m0(l0);
                            pzcVar.F.setAmountText(h0);
                            pzcVar.I.setSelection(h0.length());
                            break;
                        }
                        break;
                    default:
                        pzcVar.p0();
                        break;
                }
            }
        });
        this.a0.addView(this.e0, vxe.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.a0, vxe.e(-1, -2, 87));
        C0();
        G0();
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.c4) {
            D0();
            C0();
        }
    }

    public final void f0() {
        try {
            ShapeDrawable shapeDrawable = this.G;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(etb.p1(0.08f, getThemedColor(etb.z6)));
                this.G.invalidateSelf();
                hn hnVar = this.O;
                if (hnVar != null) {
                    hnVar.invalidate();
                }
            }
            if (this.H != null) {
                int themedColor = getThemedColor(etb.bm);
                this.H.c.setColor(themedColor);
                this.H.w = Integer.valueOf(themedColor);
                this.H.invalidateSelf();
                TextView textView = this.Q;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void g0() {
        ozc ozcVar = this.F;
        if (ozcVar != null) {
            ozcVar.getDiamondView().l(null);
        }
        uua uuaVar = this.b0;
        if (uuaVar != null) {
            uuaVar.d();
        }
        this.c0 = 1.0f;
        if (this.F != null) {
            G0();
        }
    }

    public final String h0(long j, BigDecimal bigDecimal) {
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        TL_wallet.currencyRate o0 = o0();
        int max = Math.max(0, Math.min(o0 != null ? o0.exp : TextUtils.equals(c.D(this.currentAccount).h.g(), "USD") ? 2 : 0, 20));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal scale = movePointLeft.setScale(max, roundingMode);
        if (scale.signum() == 0 && movePointLeft.signum() != 0) {
            scale = movePointLeft.setScale(Math.min(20, Math.max(max, movePointLeft.scale())), roundingMode);
        }
        int i0 = i0(bigDecimal);
        if (scale.scale() > i0) {
            scale = scale.setScale(i0, RoundingMode.DOWN);
        }
        BigDecimal multiply = BigDecimal.valueOf(Long.MAX_VALUE, 9).multiply(bigDecimal);
        if (scale.compareTo(multiply) > 0) {
            scale = multiply.setScale(scale.scale(), RoundingMode.DOWN);
        }
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final BigDecimal j0() {
        c D = c.D(this.currentAccount);
        D.h.f();
        double h = D.h.h();
        double d = fg7.s1(this.currentAccount).l4.k.i;
        return (h <= 0.0d || d <= 0.0d || Double.isNaN(h) || Double.isInfinite(h) || Double.isNaN(d) || Double.isInfinite(d)) ? BigDecimal.ZERO : BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
    }

    public final SpannableStringBuilder k0(c cVar, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.q(j, false));
        int length2 = spannableStringBuilder.length();
        TL_wallet.currencyRate o0 = o0();
        z0(spannableStringBuilder, length, length2, (o0 == null || TextUtils.isEmpty(o0.decimalSeparator)) ? '.' : o0.decimalSeparator.charAt(0));
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.M);
    }

    public final long l0() {
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigDecimal u0 = u0(editTextBoldCursor.getText().toString());
        if (this.l0) {
            BigDecimal j0 = j0();
            if (j0.signum() <= 0) {
                return 0L;
            }
            u0 = u0.divide(j0, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
        }
        BigInteger bigInteger = u0.movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    public final byte[] n0() {
        TL_wallet.walletUserAddress walletuseraddress = this.e;
        if (walletuseraddress == null || walletuseraddress.public_key == null) {
            return null;
        }
        int i = 0;
        while (true) {
            byte[] bArr = this.e.public_key;
            if (i >= bArr.length) {
                return null;
            }
            if (bArr[i] != 0) {
                return bArr;
            }
            i++;
        }
    }

    public final TL_wallet.currencyRate o0() {
        y53 y53Var = c.D(this.currentAccount).h;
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

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        View view;
        TL_wallet.walletTransaction wallettransaction;
        ozc ozcVar;
        View view2;
        if (!z && this.u0 != null && (wallettransaction = this.r0) != null && wallettransaction.localMessageId != 0 && (ozcVar = this.F) != null) {
            jxc diamondView = ozcVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                xwc xwcVar = new xwc(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.u0, this.r0, runnable, null);
                this.v0 = xwcVar;
                return xwcVar.m;
            }
        }
        if (z || this.s0 == null || this.r0 == null || this.F == null || (view = this.fragmentView) == null || !(view.getParent() instanceof View) || getParentLayout() == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        b0d b0dVar = new b0d(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.F.getDiamondView(), this.s0, this.r0, runnable, null);
        this.t0 = b0dVar;
        return b0dVar.m;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, or7.c4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.J = false;
        g0();
        xwc xwcVar = this.v0;
        if (xwcVar != null) {
            AnimatorSet animatorSet = xwcVar.m;
            if (!xwcVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    xwcVar.a(false);
                }
            }
            this.v0 = null;
        }
        b0d b0dVar = this.t0;
        if (b0dVar != null) {
            AnimatorSet animatorSet2 = b0dVar.m;
            if (!b0dVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    b0dVar.b();
                }
            }
            this.t0 = null;
        }
        ValueAnimator valueAnimator = this.Z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.Z = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.K);
        }
        getNotificationCenter().n(this, or7.c4);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.j0 = i4;
        if (this.a0 != null) {
            int max = Math.max(0, this.k0 - i4);
            this.a0.setPadding(gl.M(16.0f), 0, gl.M(16.0f), gl.M(12.0f) + this.j0);
            if (this.w0 != max) {
                this.a0.animate().cancel();
                this.a0.animate().translationY(-max).setDuration(320L).setInterpolator(q53.h).start();
                this.w0 = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final f8d onInsetsInternal(View view, f8d f8dVar) {
        this.k0 = f8dVar.a.f(8).d;
        return super.onInsetsInternal(view, f8dVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        g0();
        this.J = false;
        EditTextBoldCursor editTextBoldCursor = this.I;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.K);
            this.fragmentView.requestFocus();
            gl.u1(this.I);
        }
        super.onPause();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        s0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
            int themedColor = getThemedColor(etb.d6);
            LinearLayout linearLayout = this.a0;
            if (linearLayout == null || themedColor == this.x0 || !(linearLayout.getBackground() instanceof GradientDrawable)) {
                return;
            }
            this.x0 = themedColor;
            ((GradientDrawable) this.a0.getBackground()).setColors(new int[]{etb.p1(0.0f, themedColor), themedColor, themedColor});
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || z2 || !this.J || (editTextBoldCursor = this.I) == null) {
            return;
        }
        Runnable runnable = this.K;
        editTextBoldCursor.removeCallbacks(runnable);
        this.I.post(runnable);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        ozc ozcVar;
        super.onTransitionAnimationStart(z, z2);
        byte b = 1;
        if (z && !z2 && (ozcVar = this.F) != null && this.c0 < 1.0f) {
            ozcVar.getDiamondView().l(new czc(this, b));
        }
        if (!z || z2 || (editTextBoldCursor = this.I) == null) {
            return;
        }
        Runnable runnable = this.K;
        editTextBoldCursor.removeCallbacks(runnable);
        if (this.s > 0) {
            EditTextBoldCursor editTextBoldCursor2 = this.I;
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
        } else {
            this.J = true;
            this.I.requestFocus();
            this.I.post(runnable);
        }
    }

    public final void p0() {
        dwc.O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void q0(TL_wallet.walletUserAddress walletuseraddress) {
        this.r = false;
        this.e = walletuseraddress;
        if (walletuseraddress != null && walletuseraddress.user_id != 0) {
            this.f = fg7.s1(this.currentAccount).X1(Long.valueOf(walletuseraddress.user_id));
        }
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.g3.O(true);
        }
        C0();
        xyc xycVar = this.w;
        if (xycVar != null) {
            xycVar.a(this.h, this.f);
        }
    }

    public final void r0(String str) {
        if (c.N(str)) {
            this.q0 = false;
            this.e0.setLoading(false);
            return;
        }
        if (str != null) {
            this.q0 = false;
            this.e0.setLoading(false);
            p31.b0(this).f0(str, false);
            return;
        }
        if (!this.g0) {
            v0();
            return;
        }
        wn5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        long j = this.f.id;
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (arrayList.isEmpty() || m00.g(1, arrayList) != this) {
            return;
        }
        int size = arrayList.size() - 2;
        while (true) {
            if (size < 0) {
                break;
            }
            e eVar = (e) arrayList.get(size);
            if ((eVar instanceof ov1) && eVar.getCurrentAccount() == this.currentAccount) {
                ov1 ov1Var = (ov1) eVar;
                if (ov1Var.a() == j && ov1Var.g4 == 0) {
                    this.u0 = ov1Var;
                    for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                        ((ActionBarLayout) parentLayout).c0((e) arrayList.get(size2), false);
                    }
                }
            }
            size--;
        }
        if (this.u0 == null) {
            getNotificationCenter().k(or7.u, Long.valueOf(j), Boolean.FALSE);
            ov1 ga = ov1.ga(j);
            ga.setCurrentAccount(this.currentAccount);
            if (!((ActionBarLayout) parentLayout).b(parentLayout.getFragmentStack().size() - 1, ga)) {
                finishFragment();
                return;
            }
            this.u0 = ga;
        }
        finishFragment();
    }

    public final void s0() {
        if (WalletEngine2.isValidRecipientAddress(this.h)) {
            this.f0 = -1L;
            D0();
            c D = c.D(this.currentAccount);
            if (!D.O() || c.b(D.y(), this.h) || this.f == null || !TextUtils.isEmpty(this.n)) {
                D.l(this.h, 0L, this.h0, this.i0 ? n0() : null, new ezc(this, (byte) 1));
            }
        }
    }

    public final void t0() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            boolean z = this.k0 - this.j0 > gl.M(20.0f);
            AlertDialog$Builder mdVar = z ? new md(0, getResourceProvider(), parentActivity) : new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            String M0 = ue6.M0(2131742846, null);
            hd hdVar = mdVar.a;
            hdVar.S = M0;
            a52 a52Var = new a52(this, parentActivity);
            a52Var.setTextSize(1, 18.0f);
            cub.X(a52Var, etb.j5, getResourceProvider());
            cub.D(a52Var, etb.t5, getResourceProvider());
            a52Var.setHint(ue6.M0(2131742810, null));
            a52Var.setText(this.h0);
            a52Var.setSelection(a52Var.length());
            a52Var.setInputType(147457);
            byte b = 5;
            a52Var.setMaxLines(5);
            byte b2 = 6;
            a52Var.setImeOptions(6);
            cub.F(a52Var, etb.k6, etb.l6, etb.p7, getResourceProvider());
            a52Var.setBackground(null);
            a52Var.setPadding(0, gl.M(10.0f), gl.M(48.0f), gl.M(10.0f));
            vh2 vh2Var = new vh2(1, getResourceProvider(), parentActivity);
            int i = etb.i6;
            rf0 f0 = etb.f0(etb.v0(i, this.resourceProvider), 7, gl.M(12.0f));
            ytb M = cub.M(i);
            atb atbVar = this.resourceProvider;
            vh2Var.setBackground(f0);
            cub.j(vh2Var, f0, null, M, atbVar);
            vh2Var.e(ue6.M0(2131742717, null), "", !this.i0 || n0() == null, false, false);
            vh2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vh2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            layoutParams.gravity = (ue6.a0 ? 5 : 3) | 16;
            vh2Var.getCheckBoxView().setLayoutParams(layoutParams);
            vh2Var.setPadding(ue6.a0 ? gl.M(4.0f) : 0, gl.M(12.0f), ue6.a0 ? 0 : gl.M(4.0f), gl.M(12.0f));
            vh2Var.setEnabled(n0() != null);
            vh2Var.setOnClickListener(new pd(vh2Var, b));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(a52Var, vxe.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(vh2Var, vxe.t(-1, -2, 83, 8, 0, 8, 0));
            hdVar.H = (byte) 6;
            mdVar.n(linearLayout);
            hdVar.a = gl.M(292.0f);
            mdVar.g(ue6.M0(2131752562, null), new nic(b));
            mdVar.j(ue6.M0(2131754479, null), new y88((Object) this, (Object) a52Var, (Object) vh2Var, (byte) 24));
            hdVar.setOnShowListener(new hg(a52Var, b2));
            hdVar.setOnDismissListener(new te8(this, (byte) 18));
            if (z) {
                hdVar.q(250L);
            } else {
                hdVar.show();
            }
            hdVar.k0 = false;
            View c = hdVar.c(-1);
            if (!(c instanceof TextView) || TextUtils.isEmpty(this.h0)) {
                return;
            }
            a52Var.addTextChangedListener(new b52(a52Var, (TextView) c, (byte) 0));
        }
    }

    public final void v0() {
        wn5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (arrayList.isEmpty() || m00.g(1, arrayList) != this) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e eVar = (e) obj;
            if (eVar instanceof xzc) {
                ((ActionBarLayout) parentLayout).c0(eVar, false);
            }
        }
        List fragmentStack = parentLayout.getFragmentStack();
        if (fragmentStack.size() >= 2 && (pp1.m(2, fragmentStack) instanceof dwc) && ((e) pp1.m(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
            this.s0 = (dwc) pp1.m(2, fragmentStack);
        } else {
            dwc dwcVar = new dwc();
            dwcVar.setCurrentAccount(this.currentAccount);
            if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, dwcVar)) {
                this.s0 = dwcVar;
            }
        }
        finishFragment();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0() {
        o51 o51Var = this.e0;
        if (!o51Var.e0 || o51Var.R) {
            return;
        }
        c D = c.D(this.currentAccount);
        long l0 = l0();
        long A = D.A();
        if (this.r || !WalletEngine2.isValidRecipientAddress(this.h) || l0 <= 0) {
            return;
        }
        long f = fg7.s1(this.currentAccount).l4.x0.f();
        if (l0 < f) {
            String h0 = this.l0 ? h0(f, j0()) : m0(f);
            this.F.setAmountText(h0);
            this.I.setSelection(h0.length());
            EditTextBoldCursor editTextBoldCursor = this.I;
            int i = -this.p0;
            this.p0 = i;
            gl.B3(i, editTextBoldCursor, null);
            return;
        }
        if (l0 > A) {
            jx0.E.a();
            t96 t96Var = this.R;
            int i2 = -this.p0;
            this.p0 = i2;
            gl.B3(i2, t96Var, null);
            return;
        }
        long j = this.f0;
        if (j >= 0 && l0 + j > A) {
            l0 -= j;
        }
        Object[] objArr = 0;
        this.J = false;
        EditTextBoldCursor editTextBoldCursor2 = this.I;
        if (editTextBoldCursor2 != null) {
            editTextBoldCursor2.removeCallbacks(this.K);
            this.fragmentView.requestFocus();
            gl.u1(this.I);
        }
        byte b = 1;
        this.e0.setLoading(true);
        this.r0 = null;
        if (this.f != null && TextUtils.isEmpty(this.n)) {
            this.q0 = true;
            D.q0(this.f, this.h, l0, this.h0, this.i0 ? n0() : null, null, null, new fzc(this, objArr == true ? 1 : 0), new fzc(this, b));
            return;
        }
        String str = this.h0;
        byte[] n0 = this.i0 ? n0() : null;
        boolean z = n0 != null;
        if (!D.O()) {
            long j2 = l0;
            D.l(this.h, j2, str, n0, new fe7(this, str, z, D, j2));
            return;
        }
        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
        wallettransaction.peer = c.h(this.f, this.h, this.n);
        wallettransaction.comment = str;
        wallettransaction.comment_encrypted = z;
        wallettransaction.date = getConnectionsManager().getCurrentTime();
        wallettransaction.fee = Math.max(0L, this.f0);
        wallettransaction.gasless = true;
        wallettransaction.amount = l0;
        gl.u1(this.I);
        dwc.L0(getParentActivity(), getCurrentAccount(), wallettransaction, new gzc(this, D, l0, (byte) 0), new ezc(this, (byte) 3), n0(), null, getResourceProvider());
        gl.e3(new czc(this, (byte) 2), 1000L);
    }

    public final void x0() {
        this.g0 = true;
    }

    public final void y0(float f) {
        this.Y = f;
        this.U.setAlpha(f);
        this.U.setVisibility(f > 0.0f ? 0 : 8);
        ((LinearLayout.LayoutParams) this.U.getLayoutParams()).topMargin = Math.round(gl.M(4.0f) * f);
        this.U.requestLayout();
    }

    public pzc(String str) {
        this(dgc.t0, str);
    }

    public pzc(TLRPC.User user) {
        this.s = 0L;
        this.K = new czc(this, (byte) 0);
        this.L = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: dzc
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                EditTextBoldCursor editTextBoldCursor;
                pzc pzcVar = pzc.this;
                Runnable runnable = pzcVar.K;
                if (z && pzcVar.J && (editTextBoldCursor = pzcVar.I) != null) {
                    editTextBoldCursor.removeCallbacks(runnable);
                    pzcVar.I.post(runnable);
                }
            }
        };
        this.f0 = -1L;
        this.i0 = true;
        this.p0 = 6;
        this.f = user;
        this.h = null;
        this.r = true;
        c.D(this.currentAccount).n0(user, new ezc(this, (byte) 2));
    }

    @Override // sec
    public final void Z(ArrayList arrayList, qec qecVar) {
    }

    @Override // sec
    public final void b0(hdc hdcVar, View view) {
    }
}
