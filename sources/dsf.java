// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class dsf extends q4f implements uv7 {
    public kd6 H;
    public LinearLayout I;
    public TextView J;
    public TextView K;
    public TextView L;
    public v61 M;
    public boolean N;
    public String O;
    public boolean P;
    public boolean Q;
    public int S;
    public int T;
    public int U;
    public long V;
    public boolean X;
    public DecimalFormat a0;
    public boolean b0;
    public final boolean e;
    public mrf f;
    public EditTextBoldCursor h;
    public oje n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int R = 6;
    public final ec W = new ec(this, 16);
    public final ehf Y = new ehf(this, 22);
    public final crf Z = new crf(this, 1);

    public dsf(boolean z) {
        this.e = z;
    }

    public static void n0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new rgf(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String q0(long j) {
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(2, RoundingMode.DOWN);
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

    public final void A0() {
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            int M = nm.M(8.0f) + a.getCurrentActionBarHeight() + getSimpleGlassTopInset();
            if (layoutParams.topMargin != M) {
                layoutParams.topMargin = M;
                this.r.setLayoutParams(layoutParams);
            }
        }
    }

    public final SpannableStringBuilder B0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ki6.M0(2131742580, null));
        spannableStringBuilder.append((CharSequence) " >");
        so2 so2Var = new so2(R.drawable.settings_arrow, 0);
        float O = nm.O(0.66f);
        so2Var.r = 0.0f;
        so2Var.s = O;
        spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new r41(this, (byte) 15), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // q4f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.fragmentView = createView;
        final byte b = 1;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = aje.X5;
        cke.h(i, getResourceProvider(), view);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = nm.M(22.0f);
        int i2 = aje.U6;
        ShapeDrawable Z = aje.Z(M, getThemedColor(i2));
        yje M2 = cke.M(i2);
        wie resourceProvider = getResourceProvider();
        frameLayout2.setBackground(Z);
        cke.j(frameLayout2, Z, M2, null, resourceProvider);
        frameLayout.addView(this.r, nqh.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        A0();
        ImageView g = gsf.g(context, 40);
        this.s = g;
        this.r.addView(g, nqh.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, nqh.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(nm.o());
        cke.X(this.w, aje.A6, getResourceProvider());
        linearLayout.addView(this.w, nqh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i3 = aje.t6;
        cke.X(textView3, i3, getResourceProvider());
        linearLayout.addView(this.x, nqh.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_help);
        cke.s(imageView, i3, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i4 = aje.c6;
        wu9 d0 = aje.d0(getThemedColor(i4), 1, -1);
        yje M3 = cke.M(i4);
        wie resourceProvider2 = getResourceProvider();
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new lde(this, context, (byte) 22));
        this.r.addView(imageView, nqh.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        oje ojeVar = new oje((byte) 24, context, this);
        this.n = ojeVar;
        ojeVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, nqh.e(-1, -2, 17));
        mrf mrfVar = new mrf(0, getResourceProvider(), context);
        this.f = mrfVar;
        this.n.addView(mrfVar, nqh.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.F(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new cx1(b)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new o2f(this, (byte) 4));
        this.h.addTextChangedListener(new e2f(this, (byte) 7));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(nm.r1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        cke.Y(this.y, cke.p(i, i3), getResourceProvider());
        this.y.setBackground(aje.Z(nm.M(14.0f), aje.q1(0.08f, getThemedColor(i3))));
        this.n.addView(this.y, nqh.t(-2, 28, 49, 0, 8, 0, 0));
        kd6 kd6Var = new kd6(context, getResourceProvider());
        this.H = kd6Var;
        cke.X(kd6Var, aje.k7, getResourceProvider());
        kd6 kd6Var2 = this.H;
        int i5 = aje.xi;
        cke.G(kd6Var2, i5, getResourceProvider());
        this.H.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        this.H.setTypeface(nm.o());
        this.H.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
        this.H.setAlpha(0.0f);
        this.n.addView(this.H, nqh.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(1);
        this.I.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f));
        this.I.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView5 = new TextView(context);
        this.J = textView5;
        textView5.setTextSize(1, 15.0f);
        this.J.setGravity(17);
        this.J.setPadding(nm.M(10.0f), nm.M(4.0f), nm.M(10.0f), nm.M(4.0f));
        cke.X(this.J, i5, getResourceProvider());
        this.J.setText(ki6.M0(this.e ? 2131742329 : 2131742430, null));
        cxh.a(this.J);
        final byte b2 = 0;
        this.J.setOnClickListener(new View.OnClickListener(this) { // from class: csf
            public final /* synthetic */ dsf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                dsf dsfVar = this.b;
                switch (b3) {
                    case 0:
                        dsfVar.o0();
                        break;
                    default:
                        dsfVar.w0();
                        break;
                }
            }
        });
        TextView l = g59.l(this.I, this.J, nqh.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.K = l;
        l.setTextSize(1, 14.0f);
        this.K.setGravity(17);
        cke.X(this.K, i3, getResourceProvider());
        TextView l2 = g59.l(this.I, this.K, nqh.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.L = l2;
        l2.setTextSize(1, 13.0f);
        this.L.setGravity(17);
        cke.X(this.L, i3, getResourceProvider());
        this.L.setText(ki6.M0(2131742373, null));
        this.L.setVisibility(8);
        this.I.addView(this.L, nqh.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        v61 v61Var = new v61(getResourceProvider(), context, true);
        v61Var.setRoundRadius(24);
        this.M = v61Var;
        v61Var.setOnClickListener(new View.OnClickListener(this) { // from class: csf
            public final /* synthetic */ dsf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                dsf dsfVar = this.b;
                switch (b3) {
                    case 0:
                        dsfVar.o0();
                        break;
                    default:
                        dsfVar.w0();
                        break;
                }
            }
        });
        this.I.addView(this.M, nqh.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.I, nqh.e(-1, -2, 87));
        z0();
        di0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new ci0(this, frameLayout, (byte) 12);
        this.simpleActionBar.setButtonsGlassColorProvider(ksg.l(i, 808661811, getResourceProvider()));
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.i4 || i == yv7.k4) {
            if (!this.N || this.P || this.h == null || t0() <= 0 || TextUtils.equals(this.O, q0(t0()))) {
                z0();
            } else {
                o0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getSimpleGlassBackgroundColorKey() {
        return aje.X5;
    }

    @Override // q4f
    public final CharSequence i0() {
        return ki6.M0(this.e ? 2131742320 : 2131742422, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // q4f
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final long m0() {
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigInteger bigInteger = u0(editTextBoldCursor.getText().toString()).movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    public final void o0() {
        long t0 = t0();
        if (t0 <= 0) {
            oy0.H.a();
            return;
        }
        String q0 = q0(t0);
        this.O = q0;
        this.f.setAmountText(q0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.N = true;
        z0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, yv7.i4);
        getNotificationCenter().a(this, yv7.k4);
        this.V = SystemClock.elapsedRealtime();
        za5.e(this.currentAccount).k(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.i4);
        getNotificationCenter().n(this, yv7.k4);
        if (this.P) {
            za5.e(this.currentAccount).a();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        A0();
        if (this.I != null) {
            int max = Math.max(0, this.T - this.S);
            this.I.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f) + this.S);
            if (this.U != max) {
                this.I.animate().cancel();
                this.I.animate().translationY(-max).setDuration(320L).setInterpolator(h63.h).start();
                this.U = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final g0g onInsetsInternal(View view, g0g g0gVar) {
        this.T = g0gVar.a.f(8).d;
        return super.onInsetsInternal(view, g0gVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        if (this.P && za5.e(this.currentAccount).a()) {
            this.P = false;
            z0();
        }
        p0();
        super.onPause();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || z2 || (editTextBoldCursor = this.h) == null) {
            return;
        }
        editTextBoldCursor.requestFocus();
        this.X = true;
        EditTextBoldCursor editTextBoldCursor2 = this.h;
        if (editTextBoldCursor2 != null) {
            ehf ehfVar = this.Y;
            editTextBoldCursor2.removeCallbacks(ehfVar);
            this.h.post(ehfVar);
        }
    }

    public final void p0() {
        this.X = false;
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return;
        }
        editTextBoldCursor.removeCallbacks(this.Y);
        this.fragmentView.requestFocus();
        nm.x1(this.h);
    }

    public final /* synthetic */ void r0(Context context) {
        p0();
        gsf.i(context, this.currentAccount, getResourceProvider(), null);
    }

    public final void s0(long j, String str, boolean z) {
        CharSequence V;
        String M0;
        if (c.P(str)) {
            this.P = false;
            z0();
            return;
        }
        if (str == null) {
            if (this.e) {
                V = z ? ki6.M0(2131742318, null) : ki6.V(null, null, 2131742316, c.y(j, false));
            } else {
                if (z) {
                    j = t0();
                }
                V = ki6.V(null, null, 2131742383, c.y(j, false));
            }
            finishFragment();
            u41.Y().Q(R.raw.contact_check, 36, V).j();
            return;
        }
        this.P = false;
        z0();
        switch (str) {
            case "WALLET_STAKING_DEPOSITS_CLOSED":
                M0 = ki6.M0(2131742414, null);
                break;
            case "WALLET_STAKING_BUSY":
                M0 = ki6.M0(2131742373, null);
                break;
            case "WALLET_STAKING_PREPARED_MISMATCH":
                M0 = ki6.M0(2131742411, null);
                break;
            case "WALLET_UNSTAKE_AMOUNT_TOO_SMALL":
                M0 = ki6.M0(2131742317, null);
                break;
            case "WALLET_CREATING":
                M0 = ki6.M0(2131749487, null);
                break;
            case "WALLET_STAKING_BALANCE_LOW":
                M0 = ki6.M0(2131742415, null);
                break;
            case "WALLET_STAKING_POOL_UNREACHABLE":
                M0 = ki6.M0(2131742408, null);
                break;
            case "WALLET_STAKE_AMOUNT_TOO_SMALL":
                M0 = ki6.M0(2131742409, null);
                break;
            case "WALLET_STAKING_TRANSFER_PENDING":
                M0 = ki6.M0(2131742372, null);
                break;
            case "WALLET_STAKING_DISABLED":
                M0 = ki6.M0(2131742413, null);
                break;
            case "WALLET_STAKING_NOTHING":
                M0 = ki6.M0(2131742410, null);
                break;
            case "WALLET_STAKING_POOL_HALTED":
                M0 = ki6.M0(2131742412, null);
                break;
            case "WALLET_UNAVAILABLE":
                M0 = ki6.M0(2131742407, null);
                break;
            default:
                M0 = null;
                break;
        }
        if (M0 != null) {
            u41.b0(this).t(M0, null).j();
        } else {
            u41.b0(this).f0(str, false);
        }
        za5.e(this.currentAccount).k(true);
    }

    public final long t0() {
        int i = this.currentAccount;
        if (!this.e) {
            return Math.max(0L, c.F(i).C() - 1060000000);
        }
        TL_wallet.walletStakingInfo d = za5.e(i).d();
        if (d != null) {
            return d.staked;
        }
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final CharSequence v0(long j) {
        TL_wallet.walletStakingInfo d = za5.e(this.currentAccount).d();
        if (d == null) {
            return "";
        }
        za5 e = za5.e(this.currentAccount);
        long j2 = this.V;
        if (e.b == null) {
            return "";
        }
        long j3 = e.c;
        if (j3 <= 0 || j3 < j2) {
            return "";
        }
        c F = c.F(this.currentAccount);
        if (F.K() && !F.L()) {
            return ki6.M0(2131742372, null);
        }
        if (d.halted) {
            return ki6.M0(2131742412, null);
        }
        boolean z = this.e;
        if (z) {
            if (d.staked <= 0) {
                return ki6.M0(2131742410, null);
            }
            if (c.F(this.currentAccount).C() < 1055000000) {
                return B0(ki6.V(null, null, 2131742325, c.y(1050000000L, false)));
            }
        } else if (d.deposits_closed) {
            return ki6.M0(2131742414, null);
        }
        if (j <= 0) {
            return "";
        }
        if (z) {
            if (j < 100000000 && !x0(j)) {
                return ki6.V(null, null, 2131742424, c.y(100000000L, false));
            }
            long j4 = d.staked;
            if (j > j4 && !this.N) {
                return ki6.V(null, null, 2131742421, c.z(c.v(j4, false)));
            }
        } else {
            if (j < 1000000000) {
                return ki6.V(null, null, 2131742424, c.y(1000000000L, false));
            }
            if (!this.N && j > t0()) {
                return j <= c.F(this.currentAccount).C() ? B0(ki6.V(null, null, 2131742423, c.y(((((1060000000 + j) - c.F(this.currentAccount).C()) + 9999999) / 10000000) * 10000000, false))) : B0(ki6.M0(2131742526, null));
            }
        }
        return null;
    }

    public final void w0() {
        if (this.P || this.M == null) {
            return;
        }
        long m0 = m0();
        CharSequence v0 = v0(m0);
        if (v0 == null) {
            if (m0 > 0 && !za5.e(this.currentAccount).j()) {
                final boolean x0 = x0(m0);
                p0();
                byte b = 1;
                this.P = true;
                z0();
                bsf bsfVar = new bsf(this, x0, m0);
                za5 e = za5.e(this.currentAccount);
                if (this.e) {
                    qce qceVar = new qce();
                    qceVar.withdraw_all = x0;
                    if (x0) {
                        m0 = 0;
                    }
                    qceVar.amount = m0;
                    e.n(qceVar, true, new ua5(b), new ua5((byte) 2), new ua5((byte) 3), bsfVar);
                    return;
                }
                long min = x0 ? 0L : Math.min(m0, t0());
                final hce hceVar = new hce();
                hceVar.stake_all = x0;
                hceVar.amount = x0 ? 0L : 1000000000 + min;
                final long C = c.F(e.a).C();
                e.n(hceVar, true, new xa5() { // from class: wa5
                    @Override // xa5
                    public final String a(hjd hjdVar) {
                        long j = hjdVar.value;
                        if (!x0) {
                            if (j != hceVar.amount) {
                                return "WALLET_STAKING_PREPARED_MISMATCH";
                            }
                            return null;
                        }
                        if (j > C || j <= 1000000000) {
                            return "WALLET_STAKING_PREPARED_MISMATCH";
                        }
                        return null;
                    }
                }, new ua5((byte) 4), new ua5((byte) 0), bsfVar);
                return;
            }
        }
        oy0.H.a();
        View view = TextUtils.isEmpty(v0) ? this.h : this.H;
        int i = -this.R;
        this.R = i;
        nm.F3(i, view, null);
    }

    public final boolean x0(long j) {
        if (this.N) {
            return true;
        }
        if (!this.e) {
            return false;
        }
        long t0 = t0();
        return j >= t0 || t0 - j < 100000000;
    }

    public final void y0(boolean z) {
        if (this.b0 == z) {
            return;
        }
        this.b0 = z;
        this.s.setImageResource(z ? R.drawable.msg_recent : R.drawable.filled_gram_earnings);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [int] */
    /* JADX WARN: Type inference failed for: r8v21 */
    public final void z0() {
        long j;
        boolean z;
        boolean z2;
        CharSequence V;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        ?? r16;
        if (this.M == null) {
            return;
        }
        c F = c.F(this.currentAccount);
        za5 e = za5.e(this.currentAccount);
        TL_wallet.walletStakingInfo d = za5.e(this.currentAccount).d();
        long m0 = m0();
        String b = gsf.b(d != null ? d.apr : 0.0d);
        boolean z3 = this.e;
        if (z3) {
            if (d != null) {
                j4 = d.staked;
                j2 = 0;
                j3 = Math.min(d.available, j4);
            } else {
                j2 = 0;
                j3 = 0;
                j4 = 0;
            }
            if (m0 > j2) {
                j5 = j4;
                j6 = Math.min(m0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int o = e.o();
            if (j7 <= j2) {
                y0(false);
                this.w.setText(ki6.M0(2131742326, null));
                this.x.setText(ki6.M0(2131742327, null));
                j = j2;
                str = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z4 = false;
                if (min <= j2) {
                    y0(true);
                    str = null;
                    this.w.setText(ki6.M0(2131742321, null));
                    this.x.setText(ki6.V(null, null, 2131742322, c.z(gsf.d(j7)), o <= 0 ? ki6.M0(2131742382, null) : ki6.a0(null, null, 2131742404, ki6.c0(Math.max(60, o)))));
                    r16 = z4;
                } else {
                    str = null;
                    y0(true);
                    this.w.setText(ki6.M0(2131742319, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    n0(spannableStringBuilder, 1, ki6.V(null, null, 2131742323, c.z(gsf.d(min))));
                    spannableStringBuilder.append('\n');
                    n0(spannableStringBuilder, 2, ki6.V(null, null, 2131742324, c.z(gsf.d(j7)), o <= 0 ? ki6.M0(2131742382, null) : ki6.a0(null, null, 2131742404, ki6.c0(Math.max(60, o)))));
                    this.x.setText(spannableStringBuilder);
                    r16 = z4;
                }
            }
            TextView textView = this.K;
            Object[] objArr = new Object[1];
            objArr[r16] = c.z(gsf.d(j5));
            textView.setText(ki6.V(str, str, 2131742421, objArr));
            z = r16;
        } else {
            j = 0;
            y0(false);
            this.r.setVisibility(d != null ? 0 : 4);
            if (m0 <= 0 || d == null) {
                this.w.setText(ki6.a0(null, null, 2131742427, b));
                this.x.setText(ki6.M0(2131742428, null));
            } else {
                this.w.setText(ki6.V(null, null, 2131742425, gsf.c(gsf.l(d.apr, m0))));
                this.x.setText(ki6.a0(null, null, 2131742426, b));
            }
            z = false;
            this.K.setText(ki6.V(null, null, 2131742629, c.z(gsf.d(c.F(this.currentAccount).C()))));
        }
        this.y.setText("≈ " + ((Object) F.s(m0, z)));
        CharSequence v0 = v0(m0);
        boolean isEmpty = TextUtils.isEmpty(v0);
        boolean z5 = !isEmpty;
        if (!isEmpty) {
            this.H.setText(v0);
        }
        if (z5 != this.Q) {
            this.Q = z5;
            this.H.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.6f).scaleY(isEmpty ? 0.6f : 1.0f).setDuration(320L).setInterpolator(h63.h).start();
        }
        DecimalFormat decimalFormat = this.a0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.a0 = decimalFormat;
        }
        String format = m0 > j ? decimalFormat.format(BigDecimal.valueOf(m0, 9)) : "";
        int i = z3 ? 2131742328 : 2131742429;
        v61 v61Var = this.M;
        if (TextUtils.isEmpty(format)) {
            V = ki6.M0(z3 ? 2131742320 : 2131742422, null);
            z2 = false;
        } else {
            z2 = false;
            V = ki6.V(null, null, i, gsf.f(format, true));
        }
        v61Var.i(V, true, true);
        boolean j8 = e.j();
        this.M.setEnabled((v0 != null || m0 <= j || j8) ? z2 : true);
        this.M.setLoading(this.P);
        this.J.setEnabled(t0() <= j ? z2 : true);
        this.J.setAlpha(t0() <= j ? 0.5f : 1.0f);
        this.L.setVisibility((!j8 || this.P || d == null) ? 8 : z2);
    }

    @Override // q4f
    public final void h0(ArrayList arrayList, o4f o4fVar) {
    }

    @Override // q4f
    public final void j0(d3f d3fVar, View view) {
    }
}
