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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class n2d extends chc implements nt7 {
    public ya6 E;
    public LinearLayout F;
    public TextView G;
    public TextView H;
    public TextView I;
    public b61 J;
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
    public w1d f;
    public EditTextBoldCursor h;
    public zvb n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int O = 6;
    public final et1 T = new et1(this, 12);

    public n2d(boolean z) {
        this.e = z;
    }

    public static void f0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new jrc(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String h0(long j) {
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(2, RoundingMode.DOWN);
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public static BigDecimal l0(String str) {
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

    @Override // chc
    public final CharSequence a0() {
        return ag6.M0(this.e ? 2131742473 : 2131742572, null);
    }

    @Override // chc
    public final boolean c0(rfc rfcVar, View view) {
        return false;
    }

    @Override // chc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.fragmentView = createView;
        final byte b = 1;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = lvb.d6;
        jwb.h(i, getResourceProvider(), view);
        jwb.h(i, getResourceProvider(), this.actionBar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = pl.M(22.0f);
        int i2 = lvb.a7;
        ShapeDrawable b0 = lvb.b0(M, getThemedColor(i2));
        fwb M2 = jwb.M(i2);
        hvb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(b0);
        jwb.j(frameLayout2, b0, M2, null, resourceProvider);
        frameLayout.addView(this.r, j0f.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        ImageView f = r2d.f(context, 40);
        this.s = f;
        this.r.addView(f, j0f.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, j0f.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(pl.o());
        jwb.X(this.w, lvb.G6, getResourceProvider());
        linearLayout.addView(this.w, j0f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i3 = lvb.z6;
        jwb.X(textView3, i3, getResourceProvider());
        linearLayout.addView(this.x, j0f.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_help);
        jwb.s(imageView, i3, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i4 = lvb.i6;
        fg0 f0 = lvb.f0(getThemedColor(i4), 1, -1);
        fwb M3 = jwb.M(i4);
        hvb resourceProvider2 = getResourceProvider();
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new npb(this, context, (byte) 22));
        this.r.addView(imageView, j0f.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        zvb zvbVar = new zvb((byte) 25, context, this);
        this.n = zvbVar;
        zvbVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, j0f.e(-1, -2, 17));
        w1d w1dVar = new w1d(0, getResourceProvider(), context);
        this.f = w1dVar;
        this.n.addView(w1dVar, j0f.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.D(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new bx1(b)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new k2d(this, b2));
        this.h.addTextChangedListener(new am6(this, (byte) 28));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(pl.p1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        jwb.Y(this.y, jwb.p(i, i3), getResourceProvider());
        this.y.setBackground(lvb.b0(pl.M(14.0f), lvb.p1(0.08f, getThemedColor(i3))));
        this.n.addView(this.y, j0f.t(-2, 28, 49, 0, 8, 0, 0));
        ya6 ya6Var = new ya6(context, getResourceProvider());
        this.E = ya6Var;
        jwb.X(ya6Var, lvb.q7, getResourceProvider());
        ya6 ya6Var2 = this.E;
        int i5 = lvb.Fi;
        jwb.G(ya6Var2, i5, getResourceProvider());
        this.E.setTextSize(1, 14.0f);
        this.E.setGravity(17);
        this.E.setTypeface(pl.o());
        this.E.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
        this.E.setAlpha(0.0f);
        this.n.addView(this.E, j0f.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.F = linearLayout2;
        linearLayout2.setOrientation(1);
        this.F.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(12.0f));
        this.F.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lvb.p1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView5 = new TextView(context);
        this.G = textView5;
        textView5.setTextSize(1, 15.0f);
        this.G.setGravity(17);
        this.G.setPadding(pl.M(10.0f), pl.M(4.0f), pl.M(10.0f), pl.M(4.0f));
        jwb.X(this.G, i5, getResourceProvider());
        this.G.setText(ag6.M0(this.e ? 2131742482 : 2131742580, null));
        x6f.a(this.G);
        this.G.setOnClickListener(new View.OnClickListener(this) { // from class: l2d
            public final /* synthetic */ n2d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                n2d n2dVar = this.b;
                switch (b3) {
                    case 0:
                        n2dVar.g0();
                        break;
                    default:
                        n2dVar.n0();
                        break;
                }
            }
        });
        TextView m = xq8.m(this.F, this.G, j0f.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.H = m;
        m.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        jwb.X(this.H, i3, getResourceProvider());
        TextView m2 = xq8.m(this.F, this.H, j0f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.I = m2;
        m2.setTextSize(1, 13.0f);
        this.I.setGravity(17);
        jwb.X(this.I, i3, getResourceProvider());
        this.I.setText(ag6.M0(2131742526, null));
        this.I.setVisibility(8);
        this.F.addView(this.I, j0f.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        b61 b61Var = new b61(getResourceProvider(), context, true);
        b61Var.setRoundRadius(24);
        this.J = b61Var;
        b61Var.setOnClickListener(new View.OnClickListener(this) { // from class: l2d
            public final /* synthetic */ n2d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                n2d n2dVar = this.b;
                switch (b3) {
                    case 0:
                        n2dVar.g0();
                        break;
                    default:
                        n2dVar.n0();
                        break;
                }
            }
        });
        this.F.addView(this.J, j0f.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.F, j0f.e(-1, -2, 87));
        q0();
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.e4 || i == rt7.g4) {
            if (!this.K || this.M || this.h == null || k0() <= 0 || TextUtils.equals(this.L, h0(k0()))) {
                q0();
            } else {
                g0();
            }
        }
    }

    public final long e0() {
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigInteger bigInteger = l0(editTextBoldCursor.getText().toString()).movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    public final void g0() {
        long k0 = k0();
        if (k0 <= 0) {
            wx0.E.a();
            return;
        }
        String h0 = h0(k0);
        this.L = h0;
        this.f.setAmountText(h0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.K = true;
        q0();
    }

    public final void i0(Context context) {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            pl.v1(this.h);
        }
        r2d.h(context, this.currentAccount, getResourceProvider(), null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j, String str, boolean z) {
        CharSequence V;
        String M0;
        if (c.N(str)) {
            this.M = false;
            q0();
            return;
        }
        if (str == null) {
            if (this.e) {
                V = z ? ag6.M0(2131742471, null) : ag6.V(null, null, 2131742469, c.w(j, false));
            } else {
                if (z) {
                    j = k0();
                }
                V = ag6.V(null, null, 2131742536, c.w(j, false));
            }
            finishFragment();
            c41.Y().Q(R.raw.contact_check, 36, V).j();
            return;
        }
        this.M = false;
        q0();
        switch (str) {
            case "WALLET_STAKING_DEPOSITS_CLOSED":
                M0 = ag6.M0(2131742564, null);
                break;
            case "WALLET_STAKING_BUSY":
                M0 = ag6.M0(2131742526, null);
                break;
            case "WALLET_STAKING_PREPARED_MISMATCH":
                M0 = ag6.M0(2131742561, null);
                break;
            case "WALLET_UNSTAKE_AMOUNT_TOO_SMALL":
                M0 = ag6.M0(2131742470, null);
                break;
            case "WALLET_CREATING":
                M0 = ag6.M0(2131749576, null);
                break;
            case "WALLET_STAKING_BALANCE_LOW":
                M0 = ag6.M0(2131742565, null);
                break;
            case "WALLET_STAKING_POOL_UNREACHABLE":
                M0 = ag6.M0(2131742558, null);
                break;
            case "WALLET_STAKE_AMOUNT_TOO_SMALL":
                M0 = ag6.M0(2131742559, null);
                break;
            case "WALLET_STAKING_TRANSFER_PENDING":
                M0 = ag6.M0(2131742525, null);
                break;
            case "WALLET_STAKING_DISABLED":
                M0 = ag6.M0(2131742563, null);
                break;
            case "WALLET_STAKING_NOTHING":
                M0 = ag6.M0(2131742560, null);
                break;
            case "WALLET_STAKING_POOL_HALTED":
                M0 = ag6.M0(2131742562, null);
                break;
            case "WALLET_UNAVAILABLE":
                M0 = ag6.M0(2131742557, null);
                break;
            default:
                M0 = null;
                break;
        }
        if (M0 != null) {
            c41.b0(this).t(M0, null).j();
        } else {
            c41.b0(this).f0(str, false);
        }
        i75.c(this.currentAccount).g(true);
    }

    public final long k0() {
        int i = this.currentAccount;
        if (!this.e) {
            return Math.max(0L, c.D(i).A() - 1060000000);
        }
        TL_wallet.walletStakingInfo b = i75.c(i).b();
        if (b != null) {
            return b.staked;
        }
        return 0L;
    }

    public final CharSequence m0(long j) {
        TL_wallet.walletStakingInfo b = i75.c(this.currentAccount).b();
        if (b == null) {
            return "";
        }
        i75 c = i75.c(this.currentAccount);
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
            return ag6.M0(2131742525, null);
        }
        if (b.halted) {
            return ag6.M0(2131742562, null);
        }
        boolean z = this.e;
        if (z) {
            if (b.staked <= 0) {
                return ag6.M0(2131742560, null);
            }
            if (c.D(this.currentAccount).A() < 1055000000) {
                return r0(ag6.V(null, null, 2131742478, c.w(1050000000L, false)));
            }
        } else if (b.deposits_closed) {
            return ag6.M0(2131742564, null);
        }
        if (j <= 0) {
            return "";
        }
        if (z) {
            if (j < 100000000 && !o0(j)) {
                return ag6.V(null, null, 2131742574, c.w(100000000L, false));
            }
            long j4 = b.staked;
            if (j > j4 && !this.K) {
                return ag6.V(null, null, 2131742571, c.x(c.t(j4, false)));
            }
        } else {
            if (j < 1000000000) {
                return ag6.V(null, null, 2131742574, c.w(1000000000L, false));
            }
            if (!this.K && j > k0()) {
                return j <= c.D(this.currentAccount).A() ? r0(ag6.V(null, null, 2131742573, c.w(((((1060000000 + j) - c.D(this.currentAccount).A()) + 9999999) / 10000000) * 10000000, false))) : r0(ag6.M0(2131742675, null));
            }
        }
        return null;
    }

    public final void n0() {
        if (this.M || this.J == null) {
            return;
        }
        long e0 = e0();
        CharSequence m0 = m0(e0);
        if (m0 == null) {
            if (e0 > 0 && !i75.c(this.currentAccount).f()) {
                final boolean o0 = o0(e0);
                if (this.h != null) {
                    this.fragmentView.requestFocus();
                    pl.v1(this.h);
                }
                this.M = true;
                q0();
                m2d m2dVar = new m2d(this, o0, e0);
                i75 c = i75.c(this.currentAccount);
                if (this.e) {
                    TL_wallet.unstake unstakeVar = new TL_wallet.unstake();
                    unstakeVar.withdraw_all = o0;
                    if (o0) {
                        e0 = 0;
                    }
                    unstakeVar.amount = e0;
                    c.j(unstakeVar, true, new ol4((byte) 25), new ol4((byte) 26), new ol4((byte) 27), m2dVar);
                    return;
                }
                long min = o0 ? 0L : Math.min(e0, k0());
                final TL_wallet.stake stakeVar = new TL_wallet.stake();
                stakeVar.stake_all = o0;
                stakeVar.amount = o0 ? 0L : 1000000000 + min;
                final long A = c.D(c.a).A();
                c.j(stakeVar, true, new g75() { // from class: c75
                    @Override // g75
                    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
                        long j = walletstakingprepared.value;
                        if (!o0) {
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
                }, new ol4((byte) 28), new ol4((byte) 29), m2dVar);
                return;
            }
        }
        wx0.E.a();
        View view = TextUtils.isEmpty(m0) ? this.h : this.E;
        int i = -this.O;
        this.O = i;
        pl.C3(i, view, null);
    }

    public final boolean o0(long j) {
        if (this.K) {
            return true;
        }
        if (!this.e) {
            return false;
        }
        long k0 = k0();
        return j >= k0 || k0 - j < 100000000;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, rt7.e4);
        getNotificationCenter().a(this, rt7.g4);
        this.S = SystemClock.elapsedRealtime();
        i75.c(this.currentAccount).g(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rt7.e4);
        getNotificationCenter().n(this, rt7.g4);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.P = i4;
        if (this.F != null) {
            int max = Math.max(0, this.Q - i4);
            this.F.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(12.0f) + this.P);
            if (this.R != max) {
                this.F.animate().cancel();
                this.F.animate().translationY(-max).setDuration(320L).setInterpolator(j63.h).start();
                this.R = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final tad onInsetsInternal(View view, tad tadVar) {
        this.Q = tadVar.a.f(8).d;
        return super.onInsetsInternal(view, tadVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            pl.v1(this.h);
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
        pl.G3(this.h);
    }

    public final void p0(boolean z) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        this.s.setImageResource(z ? R.drawable.msg_recent : R.drawable.filled_gram_earnings);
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
    public final void q0() {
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
        i75 c = i75.c(this.currentAccount);
        TL_wallet.walletStakingInfo b = i75.c(this.currentAccount).b();
        long e0 = e0();
        String b2 = r2d.b(b != null ? b.apr : 0.0d);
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
            if (e0 > j2) {
                j5 = j4;
                j6 = Math.min(e0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int k = c.k();
            if (j7 <= j2) {
                p0(false);
                this.w.setText(ag6.M0(2131742479, null));
                this.x.setText(ag6.M0(2131742480, null));
                j = j2;
                str = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z4 = false;
                if (min <= j2) {
                    p0(true);
                    str = null;
                    this.w.setText(ag6.M0(2131742474, null));
                    this.x.setText(ag6.V(null, null, 2131742475, c.x(r2d.d(j7)), k <= 0 ? ag6.M0(2131742535, null) : ag6.a0(null, null, 2131742554, ag6.c0(Math.max(60, k)))));
                    r16 = z4;
                } else {
                    str = null;
                    p0(true);
                    this.w.setText(ag6.M0(2131742472, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    f0(spannableStringBuilder, 1, ag6.V(null, null, 2131742476, c.x(r2d.d(min))));
                    spannableStringBuilder.append('\n');
                    f0(spannableStringBuilder, 2, ag6.V(null, null, 2131742477, c.x(r2d.d(j7)), k <= 0 ? ag6.M0(2131742535, null) : ag6.a0(null, null, 2131742554, ag6.c0(Math.max(60, k)))));
                    this.x.setText(spannableStringBuilder);
                    r16 = z4;
                }
            }
            TextView textView = this.H;
            Object[] objArr = new Object[1];
            objArr[r16] = c.x(r2d.d(j5));
            textView.setText(ag6.V(str, str, 2131742571, objArr));
            z = r16;
        } else {
            j = 0;
            p0(false);
            if (e0 <= 0 || b == null) {
                this.w.setText(ag6.a0(null, null, 2131742577, b2));
                this.x.setText(ag6.M0(2131742578, null));
            } else {
                this.w.setText(ag6.V(null, null, 2131742575, r2d.c(r2d.j(b.apr, e0))));
                this.x.setText(ag6.a0(null, null, 2131742576, b2));
            }
            z = false;
            this.H.setText(ag6.V(null, null, 2131742777, c.x(r2d.d(c.D(this.currentAccount).A()))));
        }
        this.y.setText("≈ " + ((Object) D.q(e0, z)));
        CharSequence m0 = m0(e0);
        boolean isEmpty = TextUtils.isEmpty(m0);
        boolean z5 = !isEmpty;
        if (!isEmpty) {
            this.E.setText(m0);
        }
        if (z5 != this.N) {
            this.N = z5;
            this.E.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.6f).scaleY(isEmpty ? 0.6f : 1.0f).setDuration(320L).setInterpolator(j63.h).start();
        }
        DecimalFormat decimalFormat = this.U;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.U = decimalFormat;
        }
        String format = e0 > j ? decimalFormat.format(BigDecimal.valueOf(e0, 9)) : "";
        int i = z3 ? 2131742481 : 2131742579;
        b61 b61Var = this.J;
        if (TextUtils.isEmpty(format)) {
            V = ag6.M0(z3 ? 2131742473 : 2131742572, null);
            z2 = false;
        } else {
            z2 = false;
            V = ag6.V(null, null, i, r2d.e(format, true));
        }
        b61Var.i(V, true, true);
        boolean f = c.f();
        this.J.setEnabled((m0 != null || e0 <= j || f) ? z2 : true);
        this.J.setLoading(this.M);
        this.G.setEnabled(k0() <= j ? z2 : true);
        this.G.setAlpha(k0() <= j ? 0.5f : 1.0f);
        this.I.setVisibility((!f || this.M || b == null) ? 8 : z2);
    }

    public final SpannableStringBuilder r0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ag6.M0(2131742729, null));
        spannableStringBuilder.append((CharSequence) " >");
        no2 no2Var = new no2(R.drawable.settings_arrow, 0);
        float O = pl.O(0.66f);
        no2Var.r = 0.0f;
        no2Var.s = O;
        spannableStringBuilder.setSpan(no2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new z31(this, (byte) 13), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // chc
    public final void Z(ArrayList arrayList, ahc ahcVar) {
    }

    @Override // chc
    public final void b0(rfc rfcVar, View view) {
    }
}
