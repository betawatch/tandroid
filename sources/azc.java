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
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class azc extends ldc implements hq7 {
    public v86 E;
    public LinearLayout F;
    public TextView G;
    public TextView H;
    public TextView I;
    public d51 J;
    public boolean K;
    public String L;
    public boolean M;
    public boolean N;
    public int P;
    public int Q;
    public int R;
    public long S;
    public DecimalFormat U;
    public boolean V;
    public final boolean e;
    public jyc f;
    public EditTextBoldCursor h;
    public lsb n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int O = 6;
    public final gs1 T = new gs1(this, 11);

    public azc(boolean z) {
        this.e = z;
    }

    public static void e0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new snc(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String g0(long j) {
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(2, RoundingMode.DOWN);
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public static BigDecimal k0(String str) {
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

    @Override // ldc
    public final CharSequence Z() {
        return xd6.M0(this.e ? 2131742524 : 2131742623, null);
    }

    @Override // ldc
    public final boolean b0(acc accVar, View view) {
        return false;
    }

    @Override // ldc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.fragmentView = createView;
        final byte b = 1;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = xrb.d6;
        vsb.h(i, getResourceProvider(), view);
        vsb.h(i, getResourceProvider(), this.actionBar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = hl.M(22.0f);
        int i2 = xrb.a7;
        ShapeDrawable b0 = xrb.b0(M, getThemedColor(i2));
        rsb M2 = vsb.M(i2);
        trb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(b0);
        vsb.j(frameLayout2, b0, M2, null, resourceProvider);
        frameLayout.addView(this.r, rwe.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        ImageView f = dzc.f(context, 40);
        this.s = f;
        this.r.addView(f, rwe.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, rwe.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(hl.o());
        vsb.X(this.w, xrb.G6, getResourceProvider());
        linearLayout.addView(this.w, rwe.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i3 = xrb.z6;
        vsb.X(textView3, i3, getResourceProvider());
        linearLayout.addView(this.x, rwe.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_help);
        vsb.s(imageView, i3, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i4 = xrb.i6;
        hf0 f0 = xrb.f0(getThemedColor(i4), 1, -1);
        rsb M3 = vsb.M(i4);
        trb resourceProvider2 = getResourceProvider();
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new anb(this, context, (byte) 20));
        this.r.addView(imageView, rwe.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        lsb lsbVar = new lsb((byte) 25, context, this);
        this.n = lsbVar;
        lsbVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, rwe.e(-1, -2, 17));
        jyc jycVar = new jyc(0, getResourceProvider(), context);
        this.f = jycVar;
        this.n.addView(jycVar, rwe.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.D(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new cw1(b)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new dyc(this, b));
        this.h.addTextChangedListener(new xj6(this, (byte) 28));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(hl.o1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        vsb.Y(this.y, vsb.p(i, i3), getResourceProvider());
        this.y.setBackground(xrb.b0(hl.M(14.0f), xrb.p1(0.08f, getThemedColor(i3))));
        this.n.addView(this.y, rwe.t(-2, 28, 49, 0, 8, 0, 0));
        v86 v86Var = new v86(context, getResourceProvider());
        this.E = v86Var;
        vsb.X(v86Var, xrb.q7, getResourceProvider());
        v86 v86Var2 = this.E;
        int i5 = xrb.Fi;
        vsb.G(v86Var2, i5, getResourceProvider());
        this.E.setTextSize(1, 14.0f);
        this.E.setGravity(17);
        this.E.setTypeface(hl.o());
        this.E.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
        this.E.setAlpha(0.0f);
        this.n.addView(this.E, rwe.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.F = linearLayout2;
        linearLayout2.setOrientation(1);
        this.F.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(12.0f));
        this.F.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{xrb.p1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView5 = new TextView(context);
        this.G = textView5;
        textView5.setTextSize(1, 15.0f);
        this.G.setGravity(17);
        this.G.setPadding(hl.M(10.0f), hl.M(4.0f), hl.M(10.0f), hl.M(4.0f));
        vsb.X(this.G, i5, getResourceProvider());
        this.G.setText(xd6.M0(this.e ? 2131742533 : 2131742631, null));
        c3f.a(this.G);
        this.G.setOnClickListener(new View.OnClickListener(this) { // from class: yyc
            public final /* synthetic */ azc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                azc azcVar = this.b;
                switch (b3) {
                    case 0:
                        azcVar.f0();
                        break;
                    default:
                        azcVar.m0();
                        break;
                }
            }
        });
        TextView m = tn8.m(this.F, this.G, rwe.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.H = m;
        m.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        vsb.X(this.H, i3, getResourceProvider());
        TextView m2 = tn8.m(this.F, this.H, rwe.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.I = m2;
        m2.setTextSize(1, 13.0f);
        this.I.setGravity(17);
        vsb.X(this.I, i3, getResourceProvider());
        this.I.setText(xd6.M0(2131742577, null));
        this.I.setVisibility(8);
        this.F.addView(this.I, rwe.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        d51 d51Var = new d51(getResourceProvider(), context, true);
        d51Var.setRoundRadius(24);
        this.J = d51Var;
        d51Var.setOnClickListener(new View.OnClickListener(this) { // from class: yyc
            public final /* synthetic */ azc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                azc azcVar = this.b;
                switch (b3) {
                    case 0:
                        azcVar.f0();
                        break;
                    default:
                        azcVar.m0();
                        break;
                }
            }
        });
        this.F.addView(this.J, rwe.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.F, rwe.e(-1, -2, 87));
        p0();
        return this.fragmentView;
    }

    public final long d0() {
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigInteger bigInteger = k0(editTextBoldCursor.getText().toString()).movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.c4 || i == lq7.e4) {
            if (!this.K || this.M || this.h == null || j0() <= 0 || TextUtils.equals(this.L, g0(j0()))) {
                p0();
            } else {
                f0();
            }
        }
    }

    public final void f0() {
        long j0 = j0();
        if (j0 <= 0) {
            yw0.E.a();
            return;
        }
        String g0 = g0(j0);
        this.L = g0;
        this.f.setAmountText(g0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.K = true;
        p0();
    }

    public final void h0(Context context) {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            hl.u1(this.h);
        }
        dzc.h(context, this.currentAccount, getResourceProvider(), null);
    }

    public final void i0(long j, String str, boolean z) {
        CharSequence V;
        String M0;
        if (c.N(str)) {
            this.M = false;
            p0();
            return;
        }
        if (str == null) {
            if (this.e) {
                V = z ? xd6.M0(2131742522, null) : xd6.V(null, null, 2131742520, c.w(j, false));
            } else {
                if (z) {
                    j = j0();
                }
                V = xd6.V(null, null, 2131742587, c.w(j, false));
            }
            finishFragment();
            e31.Y().Q(R.raw.contact_check, 36, V).j();
            return;
        }
        this.M = false;
        p0();
        switch (str) {
            case "WALLET_STAKING_DEPOSITS_CLOSED":
                M0 = xd6.M0(2131742615, null);
                break;
            case "WALLET_STAKING_BUSY":
                M0 = xd6.M0(2131742577, null);
                break;
            case "WALLET_STAKING_PREPARED_MISMATCH":
                M0 = xd6.M0(2131742612, null);
                break;
            case "WALLET_UNSTAKE_AMOUNT_TOO_SMALL":
                M0 = xd6.M0(2131742521, null);
                break;
            case "WALLET_CREATING":
                M0 = xd6.M0(2131749576, null);
                break;
            case "WALLET_STAKING_BALANCE_LOW":
                M0 = xd6.M0(2131742616, null);
                break;
            case "WALLET_STAKING_POOL_UNREACHABLE":
                M0 = xd6.M0(2131742609, null);
                break;
            case "WALLET_STAKE_AMOUNT_TOO_SMALL":
                M0 = xd6.M0(2131742610, null);
                break;
            case "WALLET_STAKING_TRANSFER_PENDING":
                M0 = xd6.M0(2131742576, null);
                break;
            case "WALLET_STAKING_DISABLED":
                M0 = xd6.M0(2131742614, null);
                break;
            case "WALLET_STAKING_NOTHING":
                M0 = xd6.M0(2131742611, null);
                break;
            case "WALLET_STAKING_POOL_HALTED":
                M0 = xd6.M0(2131742613, null);
                break;
            case "WALLET_UNAVAILABLE":
                M0 = xd6.M0(2131742608, null);
                break;
            default:
                M0 = null;
                break;
        }
        if (M0 != null) {
            e31.b0(this).t(M0, null).j();
        } else {
            e31.b0(this).f0(str, false);
        }
        h55.c(this.currentAccount).g(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final long j0() {
        int i = this.currentAccount;
        if (!this.e) {
            return Math.max(0L, c.D(i).A() - 1060000000);
        }
        TL_wallet.walletStakingInfo b = h55.c(i).b();
        if (b != null) {
            return b.staked;
        }
        return 0L;
    }

    public final CharSequence l0(long j) {
        TL_wallet.walletStakingInfo b = h55.c(this.currentAccount).b();
        if (b == null) {
            return "";
        }
        h55 c = h55.c(this.currentAccount);
        long j2 = this.S;
        if (c.b == null) {
            return "";
        }
        long j3 = c.c;
        if (j3 <= 0 || j3 < j2) {
            return "";
        }
        c D = c.D(this.currentAccount);
        if (D.I() && !D.J()) {
            return xd6.M0(2131742576, null);
        }
        if (b.halted) {
            return xd6.M0(2131742613, null);
        }
        boolean z = this.e;
        if (z) {
            if (b.staked <= 0) {
                return xd6.M0(2131742611, null);
            }
            if (c.D(this.currentAccount).A() < 1055000000) {
                return q0(xd6.V(null, null, 2131742529, c.w(1050000000L, false)));
            }
        } else if (b.deposits_closed) {
            return xd6.M0(2131742615, null);
        }
        if (j <= 0) {
            return "";
        }
        if (z) {
            if (j < 100000000 && !n0(j)) {
                return xd6.V(null, null, 2131742625, c.w(100000000L, false));
            }
            long j4 = b.staked;
            if (j > j4 && !this.K) {
                return xd6.V(null, null, 2131742622, c.x(c.t(j4, false)));
            }
        } else {
            if (j < 1000000000) {
                return xd6.V(null, null, 2131742625, c.w(1000000000L, false));
            }
            if (!this.K && j > j0()) {
                return j <= c.D(this.currentAccount).A() ? q0(xd6.V(null, null, 2131742624, c.w(((((1060000000 + j) - c.D(this.currentAccount).A()) + 9999999) / 10000000) * 10000000, false))) : q0(xd6.M0(2131742726, null));
            }
        }
        return null;
    }

    public final void m0() {
        if (this.M || this.J == null) {
            return;
        }
        long d0 = d0();
        CharSequence l0 = l0(d0);
        if (l0 == null) {
            if (d0 > 0 && !h55.c(this.currentAccount).f()) {
                final boolean n0 = n0(d0);
                if (this.h != null) {
                    this.fragmentView.requestFocus();
                    hl.u1(this.h);
                }
                this.M = true;
                p0();
                zyc zycVar = new zyc(this, n0, d0);
                h55 c = h55.c(this.currentAccount);
                if (this.e) {
                    TL_wallet.unstake unstakeVar = new TL_wallet.unstake();
                    unstakeVar.withdraw_all = n0;
                    if (n0) {
                        d0 = 0;
                    }
                    unstakeVar.amount = d0;
                    c.j(unstakeVar, true, new oj4((byte) 25), new oj4((byte) 26), new oj4((byte) 27), zycVar);
                    return;
                }
                long min = n0 ? 0L : Math.min(d0, j0());
                final TL_wallet.stake stakeVar = new TL_wallet.stake();
                stakeVar.stake_all = n0;
                stakeVar.amount = n0 ? 0L : 1000000000 + min;
                final long A = c.D(c.a).A();
                c.j(stakeVar, true, new f55() { // from class: b55
                    @Override // f55
                    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
                        long j = walletstakingprepared.value;
                        if (!n0) {
                            if (j != stakeVar.amount) {
                                return "WALLET_STAKING_PREPARED_MISMATCH";
                            }
                            return null;
                        }
                        if (j > A || j <= 1000000000) {
                            return "WALLET_STAKING_PREPARED_MISMATCH";
                        }
                        return null;
                    }
                }, new oj4((byte) 28), new oj4((byte) 29), zycVar);
                return;
            }
        }
        yw0.E.a();
        View view = TextUtils.isEmpty(l0) ? this.h : this.E;
        int i = -this.O;
        this.O = i;
        hl.B3(i, view, null);
    }

    public final boolean n0(long j) {
        if (this.K) {
            return true;
        }
        if (!this.e) {
            return false;
        }
        long j0 = j0();
        return j >= j0 || j0 - j < 100000000;
    }

    public final void o0(boolean z) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        this.s.setImageResource(z ? R.drawable.msg_recent : R.drawable.filled_gram_earnings);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, lq7.c4);
        getNotificationCenter().a(this, lq7.e4);
        this.S = SystemClock.elapsedRealtime();
        h55.c(this.currentAccount).g(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, lq7.c4);
        getNotificationCenter().n(this, lq7.e4);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.P = i4;
        if (this.F != null) {
            int max = Math.max(0, this.Q - i4);
            this.F.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(12.0f) + this.P);
            if (this.R != max) {
                this.F.animate().cancel();
                this.F.animate().translationY(-max).setDuration(320L).setInterpolator(v43.h).start();
                this.R = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a7d onInsetsInternal(View view, a7d a7dVar) {
        this.Q = a7dVar.a.f(8).d;
        return super.onInsetsInternal(view, a7dVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            hl.u1(this.h);
        }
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
        hl.F3(this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16 */
    public final void p0() {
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
        if (this.J == null) {
            return;
        }
        c D = c.D(this.currentAccount);
        h55 c = h55.c(this.currentAccount);
        TL_wallet.walletStakingInfo b = h55.c(this.currentAccount).b();
        long d0 = d0();
        String b2 = dzc.b(b != null ? b.apr : 0.0d);
        boolean z3 = this.e;
        if (z3) {
            if (b != null) {
                j4 = b.staked;
                j2 = 0;
                j3 = Math.min(b.available, j4);
            } else {
                j2 = 0;
                j3 = 0;
                j4 = 0;
            }
            if (d0 > j2) {
                j5 = j4;
                j6 = Math.min(d0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int k = c.k();
            if (j7 <= j2) {
                o0(false);
                this.w.setText(xd6.M0(2131742530, null));
                this.x.setText(xd6.M0(2131742531, null));
                j = j2;
                str = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z4 = false;
                if (min <= j2) {
                    o0(true);
                    str = null;
                    this.w.setText(xd6.M0(2131742525, null));
                    this.x.setText(xd6.V(null, null, 2131742526, c.x(dzc.d(j7)), k <= 0 ? xd6.M0(2131742586, null) : xd6.a0(null, null, 2131742605, xd6.c0(Math.max(60, k)))));
                    r16 = z4;
                } else {
                    str = null;
                    o0(true);
                    this.w.setText(xd6.M0(2131742523, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    e0(spannableStringBuilder, 1, xd6.V(null, null, 2131742527, c.x(dzc.d(min))));
                    spannableStringBuilder.append('\n');
                    e0(spannableStringBuilder, 2, xd6.V(null, null, 2131742528, c.x(dzc.d(j7)), k <= 0 ? xd6.M0(2131742586, null) : xd6.a0(null, null, 2131742605, xd6.c0(Math.max(60, k)))));
                    this.x.setText(spannableStringBuilder);
                    r16 = z4;
                }
            }
            TextView textView = this.H;
            Object[] objArr = new Object[1];
            objArr[r16] = c.x(dzc.d(j5));
            textView.setText(xd6.V(str, str, 2131742622, objArr));
            z = r16;
        } else {
            j = 0;
            o0(false);
            if (d0 <= 0 || b == null) {
                this.w.setText(xd6.a0(null, null, 2131742628, b2));
                this.x.setText(xd6.M0(2131742629, null));
            } else {
                this.w.setText(xd6.V(null, null, 2131742626, dzc.c(dzc.j(b.apr, d0))));
                this.x.setText(xd6.a0(null, null, 2131742627, b2));
            }
            z = false;
            this.H.setText(xd6.V(null, null, 2131742828, c.x(dzc.d(c.D(this.currentAccount).A()))));
        }
        this.y.setText("≈ " + ((Object) D.q(d0, z)));
        CharSequence l0 = l0(d0);
        boolean isEmpty = TextUtils.isEmpty(l0);
        boolean z5 = !isEmpty;
        if (!isEmpty) {
            this.E.setText(l0);
        }
        if (z5 != this.N) {
            this.N = z5;
            this.E.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.6f).scaleY(isEmpty ? 0.6f : 1.0f).setDuration(320L).setInterpolator(v43.h).start();
        }
        DecimalFormat decimalFormat = this.U;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.U = decimalFormat;
        }
        String format = d0 > j ? decimalFormat.format(BigDecimal.valueOf(d0, 9)) : "";
        int i = z3 ? 2131742532 : 2131742630;
        d51 d51Var = this.J;
        if (TextUtils.isEmpty(format)) {
            V = xd6.M0(z3 ? 2131742524 : 2131742623, null);
            z2 = false;
        } else {
            z2 = false;
            V = xd6.V(null, null, i, dzc.e(format, true));
        }
        d51Var.i(V, true, true);
        boolean f = c.f();
        this.J.setEnabled((l0 != null || d0 <= j || f) ? z2 : true);
        this.J.setLoading(this.M);
        this.G.setEnabled(j0() <= j ? z2 : true);
        this.G.setAlpha(j0() <= j ? 0.5f : 1.0f);
        this.I.setVisibility((!f || this.M || b == null) ? 8 : z2);
    }

    public final SpannableStringBuilder q0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) xd6.M0(2131742780, null));
        spannableStringBuilder.append((CharSequence) " >");
        gn2 gn2Var = new gn2(R.drawable.settings_arrow, 0);
        float O = hl.O(0.66f);
        gn2Var.r = 0.0f;
        gn2Var.s = O;
        spannableStringBuilder.setSpan(gn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new b31(this, (byte) 12), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // ldc
    public final void Y(ArrayList arrayList, jdc jdcVar) {
    }

    @Override // ldc
    public final void a0(acc accVar, View view) {
    }
}
