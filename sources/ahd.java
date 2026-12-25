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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ahd extends ltc implements r28 {
    public tj6 H;
    public LinearLayout I;
    public TextView J;
    public TextView K;
    public TextView L;
    public d81 M;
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
    public jgd f;
    public EditTextBoldCursor h;
    public r7c n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int R = 6;
    public final gc W = new gc(this, 16);
    public final z5d Y = new z5d(this, 21);
    public final zfd Z = new zfd(this, 1);

    public ahd(boolean z) {
        this.e = z;
    }

    public static void m0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new l5d(), length, spannableStringBuilder.length(), 33);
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
        spannableStringBuilder.append((CharSequence) uo6.M0(2131742580, null));
        spannableStringBuilder.append((CharSequence) " >");
        nr2 nr2Var = new nr2(R.drawable.settings_arrow, 0);
        float O = cn.O(0.66f);
        nr2Var.r = 0.0f;
        nr2Var.s = O;
        spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new y51(this, (byte) 13), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // ltc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.fragmentView = createView;
        final byte b = 1;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = d7c.X5;
        f8c.h(i, getResourceProvider(), view);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = cn.M(22.0f);
        int i2 = d7c.U6;
        ShapeDrawable Z = d7c.Z(M, getThemedColor(i2));
        b8c M2 = f8c.M(i2);
        z6c resourceProvider = getResourceProvider();
        frameLayout2.setBackground(Z);
        f8c.j(frameLayout2, Z, M2, null, resourceProvider);
        frameLayout.addView(this.r, eff.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        A0();
        ImageView g = dhd.g(context, 40);
        this.s = g;
        this.r.addView(g, eff.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, eff.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(cn.o());
        f8c.X(this.w, d7c.A6, getResourceProvider());
        linearLayout.addView(this.w, eff.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i3 = d7c.t6;
        f8c.X(textView3, i3, getResourceProvider());
        linearLayout.addView(this.x, eff.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_help);
        f8c.s(imageView, i3, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i4 = d7c.c6;
        k3a d0 = d7c.d0(getThemedColor(i4), 1, -1);
        b8c M3 = f8c.M(i4);
        z6c resourceProvider2 = getResourceProvider();
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new i1c(this, context, (byte) 22));
        this.r.addView(imageView, eff.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        r7c r7cVar = new r7c((byte) 24, context, this);
        this.n = r7cVar;
        r7cVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, eff.e(-1, -2, 17));
        jgd jgdVar = new jgd(0, getResourceProvider(), context);
        this.f = jgdVar;
        this.n.addView(jgdVar, eff.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.F(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new bz1(b)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new irc(this, (byte) 4));
        this.h.addTextChangedListener(new sgd(this, b));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(cn.r1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        f8c.Y(this.y, f8c.p(i, i3), getResourceProvider());
        this.y.setBackground(d7c.Z(cn.M(14.0f), d7c.q1(0.08f, getThemedColor(i3))));
        this.n.addView(this.y, eff.t(-2, 28, 49, 0, 8, 0, 0));
        tj6 tj6Var = new tj6(context, getResourceProvider());
        this.H = tj6Var;
        f8c.X(tj6Var, d7c.k7, getResourceProvider());
        tj6 tj6Var2 = this.H;
        int i5 = d7c.xi;
        f8c.G(tj6Var2, i5, getResourceProvider());
        this.H.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        this.H.setTypeface(cn.o());
        this.H.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        this.H.setAlpha(0.0f);
        this.n.addView(this.H, eff.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(1);
        this.I.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(12.0f));
        this.I.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView5 = new TextView(context);
        this.J = textView5;
        textView5.setTextSize(1, 15.0f);
        this.J.setGravity(17);
        this.J.setPadding(cn.M(10.0f), cn.M(4.0f), cn.M(10.0f), cn.M(4.0f));
        f8c.X(this.J, i5, getResourceProvider());
        this.J.setText(uo6.M0(this.e ? 2131742329 : 2131742430, null));
        slf.a(this.J);
        final byte b2 = 0;
        this.J.setOnClickListener(new View.OnClickListener(this) { // from class: zgd
            public final /* synthetic */ ahd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                ahd ahdVar = this.b;
                switch (b3) {
                    case 0:
                        ahdVar.n0();
                        break;
                    default:
                        ahdVar.w0();
                        break;
                }
            }
        });
        TextView l = hd9.l(this.I, this.J, eff.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.K = l;
        l.setTextSize(1, 14.0f);
        this.K.setGravity(17);
        f8c.X(this.K, i3, getResourceProvider());
        TextView l2 = hd9.l(this.I, this.K, eff.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.L = l2;
        l2.setTextSize(1, 13.0f);
        this.L.setGravity(17);
        f8c.X(this.L, i3, getResourceProvider());
        this.L.setText(uo6.M0(2131742373, null));
        this.L.setVisibility(8);
        this.I.addView(this.L, eff.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        d81 d81Var = new d81(getResourceProvider(), context, true);
        d81Var.setRoundRadius(24);
        this.M = d81Var;
        d81Var.setOnClickListener(new View.OnClickListener(this) { // from class: zgd
            public final /* synthetic */ ahd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                ahd ahdVar = this.b;
                switch (b3) {
                    case 0:
                        ahdVar.n0();
                        break;
                    default:
                        ahdVar.w0();
                        break;
                }
            }
        });
        this.I.addView(this.M, eff.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.I, eff.e(-1, -2, 87));
        z0();
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new yi0(this, frameLayout, (byte) 12);
        this.simpleActionBar.setButtonsGlassColorProvider(che.l(i, 808661811, getResourceProvider()));
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.i4 || i == v28.k4) {
            if (!this.N || this.P || this.h == null || s0() <= 0 || TextUtils.equals(this.O, p0(s0()))) {
                z0();
            } else {
                n0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getSimpleGlassBackgroundColorKey() {
        return d7c.X5;
    }

    @Override // ltc
    public final CharSequence h0() {
        return uo6.M0(this.e ? 2131742320 : 2131742422, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ltc
    public final boolean j0(yrc yrcVar, View view) {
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
            sz0.H.a();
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
        getNotificationCenter().a(this, v28.i4);
        getNotificationCenter().a(this, v28.k4);
        this.V = SystemClock.elapsedRealtime();
        hf5.e(this.currentAccount).j(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.i4);
        getNotificationCenter().n(this, v28.k4);
        if (this.P) {
            hf5.e(this.currentAccount).a();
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
                this.I.animate().translationY(-max).setDuration(320L).setInterpolator(k93.h).start();
                this.U = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ipd onInsetsInternal(View view, ipd ipdVar) {
        this.T = ipdVar.a.f(8).d;
        return super.onInsetsInternal(view, ipdVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        if (this.P && hf5.e(this.currentAccount).a()) {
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
            z5d z5dVar = this.Y;
            editTextBoldCursor2.removeCallbacks(z5dVar);
            this.h.post(z5dVar);
        }
    }

    public final /* synthetic */ void q0(Context context) {
        o0();
        dhd.i(context, this.currentAccount, getResourceProvider(), null);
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
                V = z ? uo6.M0(2131742318, null) : uo6.V(null, null, 2131742316, c.y(j, false));
            } else {
                if (z) {
                    j = s0();
                }
                V = uo6.V(null, null, 2131742383, c.y(j, false));
            }
            finishFragment();
            b61.Y().Q(R.raw.contact_check, 36, V).j();
            return;
        }
        this.P = false;
        z0();
        switch (str) {
            case "WALLET_STAKING_DEPOSITS_CLOSED":
                M0 = uo6.M0(2131742414, null);
                break;
            case "WALLET_STAKING_BUSY":
                M0 = uo6.M0(2131742373, null);
                break;
            case "WALLET_STAKING_PREPARED_MISMATCH":
                M0 = uo6.M0(2131742411, null);
                break;
            case "WALLET_UNSTAKE_AMOUNT_TOO_SMALL":
                M0 = uo6.M0(2131742317, null);
                break;
            case "WALLET_CREATING":
                M0 = uo6.M0(2131749487, null);
                break;
            case "WALLET_STAKING_BALANCE_LOW":
                M0 = uo6.M0(2131742415, null);
                break;
            case "WALLET_STAKING_POOL_UNREACHABLE":
                M0 = uo6.M0(2131742408, null);
                break;
            case "WALLET_STAKE_AMOUNT_TOO_SMALL":
                M0 = uo6.M0(2131742409, null);
                break;
            case "WALLET_STAKING_TRANSFER_PENDING":
                M0 = uo6.M0(2131742372, null);
                break;
            case "WALLET_STAKING_DISABLED":
                M0 = uo6.M0(2131742413, null);
                break;
            case "WALLET_STAKING_NOTHING":
                M0 = uo6.M0(2131742410, null);
                break;
            case "WALLET_STAKING_POOL_HALTED":
                M0 = uo6.M0(2131742412, null);
                break;
            case "WALLET_UNAVAILABLE":
                M0 = uo6.M0(2131742407, null);
                break;
            default:
                M0 = null;
                break;
        }
        if (M0 != null) {
            b61.b0(this).t(M0, null).j();
        } else {
            b61.b0(this).f0(str, false);
        }
        hf5.e(this.currentAccount).j(true);
    }

    public final long s0() {
        int i = this.currentAccount;
        if (!this.e) {
            return Math.max(0L, c.F(i).C() - 1060000000);
        }
        TL_wallet.walletStakingInfo d = hf5.e(i).d();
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
        TL_wallet.walletStakingInfo d = hf5.e(this.currentAccount).d();
        if (d == null) {
            return "";
        }
        hf5 e = hf5.e(this.currentAccount);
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
            return uo6.M0(2131742372, null);
        }
        if (d.halted) {
            return uo6.M0(2131742412, null);
        }
        boolean z = this.e;
        if (z) {
            if (d.staked <= 0) {
                return uo6.M0(2131742410, null);
            }
            if (c.F(this.currentAccount).C() < 1055000000) {
                return B0(uo6.V(null, null, 2131742325, c.y(1050000000L, false)));
            }
        } else if (d.deposits_closed) {
            return uo6.M0(2131742414, null);
        }
        if (j <= 0) {
            return "";
        }
        if (z) {
            if (j < 100000000 && !x0(j)) {
                return uo6.V(null, null, 2131742424, c.y(100000000L, false));
            }
            long j4 = d.staked;
            if (j > j4 && !this.N) {
                return uo6.V(null, null, 2131742421, c.z(c.v(j4, false)));
            }
        } else {
            if (j < 1000000000) {
                return uo6.V(null, null, 2131742424, c.y(1000000000L, false));
            }
            if (!this.N && j > s0()) {
                return j <= c.F(this.currentAccount).C() ? B0(uo6.V(null, null, 2131742423, c.y(((((1060000000 + j) - c.F(this.currentAccount).C()) + 9999999) / 10000000) * 10000000, false))) : B0(uo6.M0(2131742526, null));
            }
        }
        return null;
    }

    public final void w0() {
        if (this.P || this.M == null) {
            return;
        }
        long l0 = l0();
        CharSequence v0 = v0(l0);
        if (v0 == null) {
            if (l0 > 0 && !hf5.e(this.currentAccount).i()) {
                final boolean x0 = x0(l0);
                o0();
                byte b = 1;
                this.P = true;
                z0();
                ygd ygdVar = new ygd(this, x0, l0);
                hf5 e = hf5.e(this.currentAccount);
                if (this.e) {
                    TLMethod_wallet_unstake tLMethod_wallet_unstake = new TLMethod_wallet_unstake();
                    tLMethod_wallet_unstake.withdraw_all = x0;
                    if (x0) {
                        l0 = 0;
                    }
                    tLMethod_wallet_unstake.amount = l0;
                    e.m(tLMethod_wallet_unstake, true, new bf5((byte) 0), new bf5(b), new bf5((byte) 2), ygdVar);
                    return;
                }
                long min = x0 ? 0L : Math.min(l0, s0());
                final TLMethod_wallet_stake tLMethod_wallet_stake = new TLMethod_wallet_stake();
                tLMethod_wallet_stake.stake_all = x0;
                tLMethod_wallet_stake.amount = x0 ? 0L : 1000000000 + min;
                final long C = c.F(e.a).C();
                e.m(tLMethod_wallet_stake, true, new ff5() { // from class: cf5
                    @Override // ff5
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
                }, new bf5((byte) 3), new bf5((byte) 4), ygdVar);
                return;
            }
        }
        sz0.H.a();
        View view = TextUtils.isEmpty(v0) ? this.h : this.H;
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
        hf5 e = hf5.e(this.currentAccount);
        TL_wallet.walletStakingInfo d = hf5.e(this.currentAccount).d();
        long l0 = l0();
        String b = dhd.b(d != null ? d.apr : 0.0d);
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
                this.w.setText(uo6.M0(2131742326, null));
                this.x.setText(uo6.M0(2131742327, null));
                j = j2;
                str = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z4 = false;
                if (min <= j2) {
                    y0(true);
                    str = null;
                    this.w.setText(uo6.M0(2131742321, null));
                    this.x.setText(uo6.V(null, null, 2131742322, c.z(dhd.d(j7)), n <= 0 ? uo6.M0(2131742382, null) : uo6.a0(null, null, 2131742404, uo6.c0(Math.max(60, n)))));
                    r16 = z4;
                } else {
                    str = null;
                    y0(true);
                    this.w.setText(uo6.M0(2131742319, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    m0(spannableStringBuilder, 1, uo6.V(null, null, 2131742323, c.z(dhd.d(min))));
                    spannableStringBuilder.append('\n');
                    m0(spannableStringBuilder, 2, uo6.V(null, null, 2131742324, c.z(dhd.d(j7)), n <= 0 ? uo6.M0(2131742382, null) : uo6.a0(null, null, 2131742404, uo6.c0(Math.max(60, n)))));
                    this.x.setText(spannableStringBuilder);
                    r16 = z4;
                }
            }
            TextView textView = this.K;
            Object[] objArr = new Object[1];
            objArr[r16] = c.z(dhd.d(j5));
            textView.setText(uo6.V(str, str, 2131742421, objArr));
            z = r16;
        } else {
            j = 0;
            y0(false);
            this.r.setVisibility(d != null ? 0 : 4);
            if (l0 <= 0 || d == null) {
                this.w.setText(uo6.a0(null, null, 2131742427, b));
                this.x.setText(uo6.M0(2131742428, null));
            } else {
                this.w.setText(uo6.V(null, null, 2131742425, dhd.c(dhd.l(d.apr, l0))));
                this.x.setText(uo6.a0(null, null, 2131742426, b));
            }
            z = false;
            this.K.setText(uo6.V(null, null, 2131742629, c.z(dhd.d(c.F(this.currentAccount).C()))));
        }
        this.y.setText("≈ " + ((Object) F.s(l0, z)));
        CharSequence v0 = v0(l0);
        boolean isEmpty = TextUtils.isEmpty(v0);
        boolean z5 = !isEmpty;
        if (!isEmpty) {
            this.H.setText(v0);
        }
        if (z5 != this.Q) {
            this.Q = z5;
            this.H.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.6f).scaleY(isEmpty ? 0.6f : 1.0f).setDuration(320L).setInterpolator(k93.h).start();
        }
        DecimalFormat decimalFormat = this.a0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.a0 = decimalFormat;
        }
        String format = l0 > j ? decimalFormat.format(BigDecimal.valueOf(l0, 9)) : "";
        int i = z3 ? 2131742328 : 2131742429;
        d81 d81Var = this.M;
        if (TextUtils.isEmpty(format)) {
            V = uo6.M0(z3 ? 2131742320 : 2131742422, null);
            z2 = false;
        } else {
            z2 = false;
            V = uo6.V(null, null, i, dhd.f(format, true));
        }
        d81Var.i(V, true, true);
        boolean i2 = e.i();
        this.M.setEnabled((v0 != null || l0 <= j || i2) ? z2 : true);
        this.M.setLoading(this.P);
        this.J.setEnabled(s0() <= j ? z2 : true);
        this.J.setAlpha(s0() <= j ? 0.5f : 1.0f);
        this.L.setVisibility((!i2 || this.P || d == null) ? 8 : z2);
    }

    @Override // ltc
    public final void g0(ArrayList arrayList, jtc jtcVar) {
    }

    @Override // ltc
    public final void i0(yrc yrcVar, View view) {
    }
}
