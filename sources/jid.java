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
import org.telegram.tlgen.TLMethod_wallet_stake;
import org.telegram.tlgen.TLMethod_wallet_unstake;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jid extends uuc implements f38 {
    public vj6 H;
    public LinearLayout I;
    public TextView J;
    public TextView K;
    public TextView L;
    public f81 M;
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
    public shd f;
    public EditTextBoldCursor h;
    public z8c n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int R = 6;
    public final gc W = new gc(this, 16);
    public final g8d Y = new g8d(this, 18);
    public final hhd Z = new hhd(this, 1);

    public jid(boolean z) {
        this.e = z;
    }

    public static void m0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new w6d(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String p0(long j) {
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(2, RoundingMode.DOWN);
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public static BigDecimal t0(String str) {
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
            int M = cn.M(8.0f) + a.getCurrentActionBarHeight() + getSimpleGlassTopInset();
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
        spannableStringBuilder.append((CharSequence) xo6.M0(2131742577, null));
        spannableStringBuilder.append((CharSequence) " >");
        pr2 pr2Var = new pr2(R.drawable.settings_arrow, 0);
        float O = cn.O(0.66f);
        pr2Var.r = 0.0f;
        pr2Var.s = O;
        spannableStringBuilder.setSpan(pr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new a61(this, (byte) 13), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // uuc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.fragmentView = createView;
        final byte b = 1;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = l8c.X5;
        n9c.h(i, getResourceProvider(), view);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = cn.M(22.0f);
        int i2 = l8c.U6;
        ShapeDrawable Z = l8c.Z(M, getThemedColor(i2));
        j9c M2 = n9c.M(i2);
        h8c resourceProvider = getResourceProvider();
        frameLayout2.setBackground(Z);
        n9c.j(frameLayout2, Z, M2, null, resourceProvider);
        frameLayout.addView(this.r, mgf.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        A0();
        ImageView g = mid.g(context, 40);
        this.s = g;
        this.r.addView(g, mgf.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, mgf.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(cn.o());
        n9c.X(this.w, l8c.A6, getResourceProvider());
        linearLayout.addView(this.w, mgf.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i3 = l8c.t6;
        n9c.X(textView3, i3, getResourceProvider());
        linearLayout.addView(this.x, mgf.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_help);
        n9c.s(imageView, i3, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i4 = l8c.c6;
        l4a d0 = l8c.d0(getThemedColor(i4), 1, -1);
        j9c M3 = n9c.M(i4);
        h8c resourceProvider2 = getResourceProvider();
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new o2c(this, context, (byte) 22));
        this.r.addView(imageView, mgf.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        z8c z8cVar = new z8c((byte) 24, context, this);
        this.n = z8cVar;
        z8cVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, mgf.e(-1, -2, 17));
        shd shdVar = new shd(0, getResourceProvider(), context);
        this.f = shdVar;
        this.n.addView(shdVar, mgf.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.F(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new dz1(b)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new rsc(this, (byte) 4));
        this.h.addTextChangedListener(new bid(this, b));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(cn.r1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        n9c.Y(this.y, n9c.p(i, i3), getResourceProvider());
        this.y.setBackground(l8c.Z(cn.M(14.0f), l8c.q1(0.08f, getThemedColor(i3))));
        this.n.addView(this.y, mgf.t(-2, 28, 49, 0, 8, 0, 0));
        vj6 vj6Var = new vj6(context, getResourceProvider());
        this.H = vj6Var;
        n9c.X(vj6Var, l8c.k7, getResourceProvider());
        vj6 vj6Var2 = this.H;
        int i5 = l8c.xi;
        n9c.G(vj6Var2, i5, getResourceProvider());
        this.H.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        this.H.setTypeface(cn.o());
        this.H.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        this.H.setAlpha(0.0f);
        this.n.addView(this.H, mgf.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(1);
        this.I.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(12.0f));
        this.I.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.q1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView5 = new TextView(context);
        this.J = textView5;
        textView5.setTextSize(1, 15.0f);
        this.J.setGravity(17);
        this.J.setPadding(cn.M(10.0f), cn.M(4.0f), cn.M(10.0f), cn.M(4.0f));
        n9c.X(this.J, i5, getResourceProvider());
        this.J.setText(xo6.M0(this.e ? 2131742326 : 2131742427, null));
        anf.a(this.J);
        final byte b2 = 0;
        this.J.setOnClickListener(new View.OnClickListener(this) { // from class: iid
            public final /* synthetic */ jid b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                jid jidVar = this.b;
                switch (b3) {
                    case 0:
                        jidVar.n0();
                        break;
                    default:
                        jidVar.w0();
                        break;
                }
            }
        });
        TextView l = dg9.l(this.I, this.J, mgf.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.K = l;
        l.setTextSize(1, 14.0f);
        this.K.setGravity(17);
        n9c.X(this.K, i3, getResourceProvider());
        TextView l2 = dg9.l(this.I, this.K, mgf.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.L = l2;
        l2.setTextSize(1, 13.0f);
        this.L.setGravity(17);
        n9c.X(this.L, i3, getResourceProvider());
        this.L.setText(xo6.M0(2131742370, null));
        this.L.setVisibility(8);
        this.I.addView(this.L, mgf.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        f81 f81Var = new f81(getResourceProvider(), context, true);
        f81Var.setRoundRadius(24);
        this.M = f81Var;
        f81Var.setOnClickListener(new View.OnClickListener(this) { // from class: iid
            public final /* synthetic */ jid b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                jid jidVar = this.b;
                switch (b3) {
                    case 0:
                        jidVar.n0();
                        break;
                    default:
                        jidVar.w0();
                        break;
                }
            }
        });
        this.I.addView(this.M, mgf.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.I, mgf.e(-1, -2, 87));
        z0();
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new yi0(this, frameLayout, (byte) 12);
        this.simpleActionBar.setButtonsGlassColorProvider(fie.l(i, 808661811, getResourceProvider()));
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.i4 || i == j38.k4) {
            if (!this.N || this.P || this.h == null || s0() <= 0 || TextUtils.equals(this.O, p0(s0()))) {
                z0();
            } else {
                n0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getSimpleGlassBackgroundColorKey() {
        return l8c.X5;
    }

    @Override // uuc
    public final CharSequence h0() {
        return xo6.M0(this.e ? 2131742317 : 2131742419, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // uuc
    public final boolean j0(htc htcVar, View view) {
        return false;
    }

    public final long l0() {
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigInteger bigInteger = t0(editTextBoldCursor.getText().toString()).movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    public final void n0() {
        long s0 = s0();
        if (s0 <= 0) {
            tz0.H.a();
            return;
        }
        String p0 = p0(s0);
        this.O = p0;
        this.f.setAmountText(p0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.N = true;
        z0();
    }

    public final void o0() {
        this.X = false;
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return;
        }
        editTextBoldCursor.removeCallbacks(this.Y);
        this.fragmentView.requestFocus();
        cn.x1(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, j38.i4);
        getNotificationCenter().a(this, j38.k4);
        this.V = SystemClock.elapsedRealtime();
        lf5.e(this.currentAccount).j(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.i4);
        getNotificationCenter().n(this, j38.k4);
        if (this.P) {
            lf5.e(this.currentAccount).a();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        A0();
        if (this.I != null) {
            int max = Math.max(0, this.T - this.S);
            this.I.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(12.0f) + this.S);
            if (this.U != max) {
                this.I.animate().cancel();
                this.I.animate().translationY(-max).setDuration(320L).setInterpolator(m93.h).start();
                this.U = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rqd onInsetsInternal(View view, rqd rqdVar) {
        this.T = rqdVar.a.f(8).d;
        return super.onInsetsInternal(view, rqdVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        if (this.P && lf5.e(this.currentAccount).a()) {
            this.P = false;
            z0();
        }
        o0();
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
            g8d g8dVar = this.Y;
            editTextBoldCursor2.removeCallbacks(g8dVar);
            this.h.post(g8dVar);
        }
    }

    public final /* synthetic */ void q0(Context context) {
        o0();
        mid.i(context, this.currentAccount, getResourceProvider(), null);
    }

    public final void r0(long j, String str, boolean z) {
        CharSequence V;
        String M0;
        if (c.P(str)) {
            this.P = false;
            z0();
            return;
        }
        if (str == null) {
            if (this.e) {
                V = z ? xo6.M0(2131742315, null) : xo6.V(null, null, 2131742313, c.y(j, false));
            } else {
                if (z) {
                    j = s0();
                }
                V = xo6.V(null, null, 2131742380, c.y(j, false));
            }
            finishFragment();
            d61.Y().Q(R.raw.contact_check, 36, V).j();
            return;
        }
        this.P = false;
        z0();
        switch (str) {
            case "WALLET_STAKING_DEPOSITS_CLOSED":
                M0 = xo6.M0(2131742411, null);
                break;
            case "WALLET_STAKING_BUSY":
                M0 = xo6.M0(2131742370, null);
                break;
            case "WALLET_STAKING_PREPARED_MISMATCH":
                M0 = xo6.M0(2131742408, null);
                break;
            case "WALLET_UNSTAKE_AMOUNT_TOO_SMALL":
                M0 = xo6.M0(2131742314, null);
                break;
            case "WALLET_CREATING":
                M0 = xo6.M0(2131749484, null);
                break;
            case "WALLET_STAKING_BALANCE_LOW":
                M0 = xo6.M0(2131742412, null);
                break;
            case "WALLET_STAKING_POOL_UNREACHABLE":
                M0 = xo6.M0(2131742405, null);
                break;
            case "WALLET_STAKE_AMOUNT_TOO_SMALL":
                M0 = xo6.M0(2131742406, null);
                break;
            case "WALLET_STAKING_TRANSFER_PENDING":
                M0 = xo6.M0(2131742369, null);
                break;
            case "WALLET_STAKING_DISABLED":
                M0 = xo6.M0(2131742410, null);
                break;
            case "WALLET_STAKING_NOTHING":
                M0 = xo6.M0(2131742407, null);
                break;
            case "WALLET_STAKING_POOL_HALTED":
                M0 = xo6.M0(2131742409, null);
                break;
            case "WALLET_UNAVAILABLE":
                M0 = xo6.M0(2131742404, null);
                break;
            default:
                M0 = null;
                break;
        }
        if (M0 != null) {
            d61.b0(this).t(M0, null).j();
        } else {
            d61.b0(this).f0(str, false);
        }
        lf5.e(this.currentAccount).j(true);
    }

    public final long s0() {
        int i = this.currentAccount;
        if (!this.e) {
            return Math.max(0L, c.F(i).C() - 1060000000);
        }
        TL_wallet.walletStakingInfo d = lf5.e(i).d();
        if (d != null) {
            return d.staked;
        }
        return 0L;
    }

    public final CharSequence u0(long j) {
        TL_wallet.walletStakingInfo d = lf5.e(this.currentAccount).d();
        if (d == null) {
            return "";
        }
        lf5 e = lf5.e(this.currentAccount);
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
            return xo6.M0(2131742369, null);
        }
        if (d.halted) {
            return xo6.M0(2131742409, null);
        }
        boolean z = this.e;
        if (z) {
            if (d.staked <= 0) {
                return xo6.M0(2131742407, null);
            }
            if (c.F(this.currentAccount).C() < 1055000000) {
                return B0(xo6.V(null, null, 2131742322, c.y(1050000000L, false)));
            }
        } else if (d.deposits_closed) {
            return xo6.M0(2131742411, null);
        }
        if (j <= 0) {
            return "";
        }
        if (z) {
            if (j < 100000000 && !x0(j)) {
                return xo6.V(null, null, 2131742421, c.y(100000000L, false));
            }
            long j4 = d.staked;
            if (j > j4 && !this.N) {
                return xo6.V(null, null, 2131742418, c.z(c.v(j4, false)));
            }
        } else {
            if (j < 1000000000) {
                return xo6.V(null, null, 2131742421, c.y(1000000000L, false));
            }
            if (!this.N && j > s0()) {
                return j <= c.F(this.currentAccount).C() ? B0(xo6.V(null, null, 2131742420, c.y(((((1060000000 + j) - c.F(this.currentAccount).C()) + 9999999) / 10000000) * 10000000, false))) : B0(xo6.M0(2131742523, null));
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0() {
        if (this.P || this.M == null) {
            return;
        }
        long l0 = l0();
        CharSequence u0 = u0(l0);
        if (u0 == null) {
            if (l0 > 0 && !lf5.e(this.currentAccount).i()) {
                final boolean x0 = x0(l0);
                o0();
                byte b = 1;
                this.P = true;
                z0();
                hid hidVar = new hid(this, x0, l0);
                lf5 e = lf5.e(this.currentAccount);
                if (this.e) {
                    TLMethod_wallet_unstake tLMethod_wallet_unstake = new TLMethod_wallet_unstake();
                    tLMethod_wallet_unstake.withdraw_all = x0;
                    if (x0) {
                        l0 = 0;
                    }
                    tLMethod_wallet_unstake.amount = l0;
                    e.m(tLMethod_wallet_unstake, true, new jr4((byte) 29), new ff5((byte) 0), new ff5(b), hidVar);
                    return;
                }
                long min = x0 ? 0L : Math.min(l0, s0());
                final TLMethod_wallet_stake tLMethod_wallet_stake = new TLMethod_wallet_stake();
                tLMethod_wallet_stake.stake_all = x0;
                tLMethod_wallet_stake.amount = x0 ? 0L : 1000000000 + min;
                final long C = c.F(e.a).C();
                e.m(tLMethod_wallet_stake, true, new jf5() { // from class: gf5
                    @Override // jf5
                    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
                        long j = walletstakingprepared.value;
                        if (!x0) {
                            if (j != tLMethod_wallet_stake.amount) {
                                return "WALLET_STAKING_PREPARED_MISMATCH";
                            }
                            return null;
                        }
                        if (j > C || j <= 1000000000) {
                            return "WALLET_STAKING_PREPARED_MISMATCH";
                        }
                        return null;
                    }
                }, new ff5((byte) 2), new ff5((byte) 3), hidVar);
                return;
            }
        }
        tz0.H.a();
        View view = TextUtils.isEmpty(u0) ? this.h : this.H;
        int i = -this.R;
        this.R = i;
        cn.E3(i, view, null);
    }

    public final boolean x0(long j) {
        if (this.N) {
            return true;
        }
        if (!this.e) {
            return false;
        }
        long s0 = s0();
        return j >= s0 || s0 - j < 100000000;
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
        lf5 e = lf5.e(this.currentAccount);
        TL_wallet.walletStakingInfo d = lf5.e(this.currentAccount).d();
        long l0 = l0();
        String b = mid.b(d != null ? d.apr : 0.0d);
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
            if (l0 > j2) {
                j5 = j4;
                j6 = Math.min(l0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int n = e.n();
            if (j7 <= j2) {
                y0(false);
                this.w.setText(xo6.M0(2131742323, null));
                this.x.setText(xo6.M0(2131742324, null));
                j = j2;
                str = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z4 = false;
                if (min <= j2) {
                    y0(true);
                    str = null;
                    this.w.setText(xo6.M0(2131742318, null));
                    this.x.setText(xo6.V(null, null, 2131742319, c.z(mid.d(j7)), n <= 0 ? xo6.M0(2131742379, null) : xo6.a0(null, null, 2131742401, xo6.c0(Math.max(60, n)))));
                    r16 = z4;
                } else {
                    str = null;
                    y0(true);
                    this.w.setText(xo6.M0(2131742316, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    m0(spannableStringBuilder, 1, xo6.V(null, null, 2131742320, c.z(mid.d(min))));
                    spannableStringBuilder.append('\n');
                    m0(spannableStringBuilder, 2, xo6.V(null, null, 2131742321, c.z(mid.d(j7)), n <= 0 ? xo6.M0(2131742379, null) : xo6.a0(null, null, 2131742401, xo6.c0(Math.max(60, n)))));
                    this.x.setText(spannableStringBuilder);
                    r16 = z4;
                }
            }
            TextView textView = this.K;
            Object[] objArr = new Object[1];
            objArr[r16] = c.z(mid.d(j5));
            textView.setText(xo6.V(str, str, 2131742418, objArr));
            z = r16;
        } else {
            j = 0;
            y0(false);
            this.r.setVisibility(d != null ? 0 : 4);
            if (l0 <= 0 || d == null) {
                this.w.setText(xo6.a0(null, null, 2131742424, b));
                this.x.setText(xo6.M0(2131742425, null));
            } else {
                this.w.setText(xo6.V(null, null, 2131742422, mid.c(mid.l(d.apr, l0))));
                this.x.setText(xo6.a0(null, null, 2131742423, b));
            }
            z = false;
            this.K.setText(xo6.V(null, null, 2131742626, c.z(mid.d(c.F(this.currentAccount).C()))));
        }
        this.y.setText("≈ " + ((Object) F.s(l0, z)));
        CharSequence u0 = u0(l0);
        boolean isEmpty = TextUtils.isEmpty(u0);
        boolean z5 = !isEmpty;
        if (!isEmpty) {
            this.H.setText(u0);
        }
        if (z5 != this.Q) {
            this.Q = z5;
            this.H.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.6f).scaleY(isEmpty ? 0.6f : 1.0f).setDuration(320L).setInterpolator(m93.h).start();
        }
        DecimalFormat decimalFormat = this.a0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.a0 = decimalFormat;
        }
        String format = l0 > j ? decimalFormat.format(BigDecimal.valueOf(l0, 9)) : "";
        int i = z3 ? 2131742325 : 2131742426;
        f81 f81Var = this.M;
        if (TextUtils.isEmpty(format)) {
            V = xo6.M0(z3 ? 2131742317 : 2131742419, null);
            z2 = false;
        } else {
            z2 = false;
            V = xo6.V(null, null, i, mid.f(format, true));
        }
        f81Var.i(V, true, true);
        boolean i2 = e.i();
        this.M.setEnabled((u0 != null || l0 <= j || i2) ? z2 : true);
        this.M.setLoading(this.P);
        this.J.setEnabled(s0() <= j ? z2 : true);
        this.J.setAlpha(s0() <= j ? 0.5f : 1.0f);
        this.L.setVisibility((!i2 || this.P || d == null) ? 8 : z2);
    }

    @Override // uuc
    public final void g0(ArrayList arrayList, suc sucVar) {
    }

    @Override // uuc
    public final void i0(htc htcVar, View view) {
    }
}
