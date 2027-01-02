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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class q3g extends lgf implements fq7 {
    public x76 H;
    public LinearLayout I;
    public TextView J;
    public TextView K;
    public TextView L;
    public e61 M;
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
    public a3g f;
    public EditTextBoldCursor h;
    public rve n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int R = 6;
    public final gc W = new gc(this, 17);
    public final fpf Y = new fpf(this, 26);
    public final q2g Z = new q2g(this, 1);

    public q3g(boolean z) {
        this.e = z;
    }

    public static void l0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new rsf(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String p0(long j) {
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
            int M = pm.M(8.0f) + a.getCurrentActionBarHeight() + getSimpleGlassTopInset();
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
        spannableStringBuilder.append((CharSequence) md6.M0(2131742481, null));
        spannableStringBuilder.append((CharSequence) " >");
        jm2 jm2Var = new jm2(R.drawable.settings_arrow, 0);
        float O = pm.O(0.66f);
        jm2Var.r = 0.0f;
        jm2Var.s = O;
        spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new a41(this, (byte) 16), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.fragmentView = createView;
        final byte b = 1;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = eve.X5;
        fwe.h(i, getResourceProvider(), view);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = pm.M(22.0f);
        int i2 = eve.U6;
        ShapeDrawable Z = eve.Z(M, getThemedColor(i2));
        bwe M2 = fwe.M(i2);
        ave resourceProvider = getResourceProvider();
        frameLayout2.setBackground(Z);
        fwe.j(frameLayout2, Z, M2, null, resourceProvider);
        frameLayout.addView(this.r, f2i.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        A0();
        ImageView g = mfi.g(context, 40);
        this.s = g;
        this.r.addView(g, f2i.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, f2i.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(pm.o());
        fwe.X(this.w, eve.A6, getResourceProvider());
        linearLayout.addView(this.w, f2i.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i3 = eve.t6;
        fwe.X(textView3, i3, getResourceProvider());
        linearLayout.addView(this.x, f2i.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_help);
        fwe.s(imageView, i3, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i4 = eve.c6;
        km9 d0 = eve.d0(getThemedColor(i4), 1, -1);
        bwe M3 = fwe.M(i4);
        ave resourceProvider2 = getResourceProvider();
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new ppe(this, context, (byte) 22));
        this.r.addView(imageView, f2i.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        rve rveVar = new rve((byte) 24, context, this);
        this.n = rveVar;
        rveVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, f2i.e(-1, -2, 17));
        a3g a3gVar = new a3g(0, getResourceProvider(), context);
        this.f = a3gVar;
        this.n.addView(a3gVar, f2i.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.F(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new ov1(b)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new kef(this, (byte) 4));
        this.h.addTextChangedListener(new qcb(this, (byte) 12));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(pm.r1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        fwe.Y(this.y, fwe.p(i, i3), getResourceProvider());
        this.y.setBackground(eve.Z(pm.M(14.0f), eve.q1(0.08f, getThemedColor(i3))));
        this.n.addView(this.y, f2i.t(-2, 28, 49, 0, 8, 0, 0));
        x76 x76Var = new x76(context, getResourceProvider());
        this.H = x76Var;
        fwe.X(x76Var, eve.k7, getResourceProvider());
        x76 x76Var2 = this.H;
        int i5 = eve.xi;
        fwe.G(x76Var2, i5, getResourceProvider());
        this.H.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        this.H.setTypeface(pm.o());
        this.H.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        this.H.setAlpha(0.0f);
        this.n.addView(this.H, f2i.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.I = linearLayout2;
        linearLayout2.setOrientation(1);
        this.I.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f));
        this.I.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView5 = new TextView(context);
        this.J = textView5;
        textView5.setTextSize(1, 15.0f);
        this.J.setGravity(17);
        this.J.setPadding(pm.M(10.0f), pm.M(4.0f), pm.M(10.0f), pm.M(4.0f));
        fwe.X(this.J, i5, getResourceProvider());
        this.J.setText(md6.M0(this.e ? 2131742230 : 2131742331, null));
        bai.a(this.J);
        final byte b2 = 0;
        this.J.setOnClickListener(new View.OnClickListener(this) { // from class: p3g
            public final /* synthetic */ q3g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                q3g q3gVar = this.b;
                switch (b3) {
                    case 0:
                        q3gVar.m0();
                        break;
                    default:
                        q3gVar.w0();
                        break;
                }
            }
        });
        TextView i6 = dja.i(this.I, this.J, f2i.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.K = i6;
        i6.setTextSize(1, 14.0f);
        this.K.setGravity(17);
        fwe.X(this.K, i3, getResourceProvider());
        TextView i7 = dja.i(this.I, this.K, f2i.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.L = i7;
        i7.setTextSize(1, 13.0f);
        this.L.setGravity(17);
        fwe.X(this.L, i3, getResourceProvider());
        this.L.setText(md6.M0(2131742274, null));
        this.L.setVisibility(8);
        this.I.addView(this.L, f2i.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        e61 e61Var = new e61(getResourceProvider(), context, true);
        e61Var.setRoundRadius(24);
        this.M = e61Var;
        e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: p3g
            public final /* synthetic */ q3g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                q3g q3gVar = this.b;
                switch (b3) {
                    case 0:
                        q3gVar.m0();
                        break;
                    default:
                        q3gVar.w0();
                        break;
                }
            }
        });
        this.I.addView(this.M, f2i.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.I, f2i.e(-1, -2, 87));
        z0();
        wh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new vh0(this, frameLayout, (byte) 12);
        this.simpleActionBar.setButtonsGlassColorProvider(n3h.l(i, 808661811, getResourceProvider()));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.i4 || i == jq7.k4) {
            if (!this.N || this.P || this.h == null || t0() <= 0 || TextUtils.equals(this.O, p0(t0()))) {
                z0();
            } else {
                m0();
            }
        }
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(this.e ? 2131742221 : 2131742323, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getSimpleGlassBackgroundColorKey() {
        return eve.X5;
    }

    @Override // lgf
    public final boolean i0(zef zefVar, View view) {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final long k0() {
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

    public final void m0() {
        long t0 = t0();
        if (t0 <= 0) {
            yx0.H.a();
            return;
        }
        String p0 = p0(t0);
        this.O = p0;
        this.f.setAmountText(p0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.N = true;
        z0();
    }

    public final void n0() {
        this.X = false;
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return;
        }
        editTextBoldCursor.removeCallbacks(this.Y);
        this.fragmentView.requestFocus();
        pm.x1(this.h);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, jq7.i4);
        getNotificationCenter().a(this, jq7.k4);
        this.V = SystemClock.elapsedRealtime();
        l65.e(this.currentAccount).k(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.i4);
        getNotificationCenter().n(this, jq7.k4);
        if (this.P) {
            l65.e(this.currentAccount).a();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        A0();
        if (this.I != null) {
            int max = Math.max(0, this.T - this.S);
            this.I.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f) + this.S);
            if (this.U != max) {
                this.I.animate().cancel();
                this.I.animate().translationY(-max).setDuration(320L).setInterpolator(q33.h).start();
                this.U = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mbg onInsetsInternal(View view, mbg mbgVar) {
        this.T = mbgVar.a.f(8).d;
        return super.onInsetsInternal(view, mbgVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        if (this.P && l65.e(this.currentAccount).a()) {
            this.P = false;
            z0();
        }
        n0();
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
            fpf fpfVar = this.Y;
            editTextBoldCursor2.removeCallbacks(fpfVar);
            this.h.post(fpfVar);
        }
    }

    public final /* synthetic */ void r0(Context context) {
        n0();
        mfi.i(context, this.currentAccount, getResourceProvider(), null);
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
                V = z ? md6.M0(2131742219, null) : md6.V(null, null, 2131742217, c.y(j, false));
            } else {
                if (z) {
                    j = t0();
                }
                V = md6.V(null, null, 2131742284, c.y(j, false));
            }
            finishFragment();
            d41.Y().Q(R.raw.contact_check, 36, V).j();
            return;
        }
        this.P = false;
        z0();
        switch (str) {
            case "WALLET_STAKING_DEPOSITS_CLOSED":
                M0 = md6.M0(2131742315, null);
                break;
            case "WALLET_STAKING_BUSY":
                M0 = md6.M0(2131742274, null);
                break;
            case "WALLET_STAKING_PREPARED_MISMATCH":
                M0 = md6.M0(2131742312, null);
                break;
            case "WALLET_UNSTAKE_AMOUNT_TOO_SMALL":
                M0 = md6.M0(2131742218, null);
                break;
            case "WALLET_CREATING":
                M0 = md6.M0(2131749487, null);
                break;
            case "WALLET_STAKING_BALANCE_LOW":
                M0 = md6.M0(2131742316, null);
                break;
            case "WALLET_STAKING_POOL_UNREACHABLE":
                M0 = md6.M0(2131742309, null);
                break;
            case "WALLET_STAKE_AMOUNT_TOO_SMALL":
                M0 = md6.M0(2131742310, null);
                break;
            case "WALLET_STAKING_TRANSFER_PENDING":
                M0 = md6.M0(2131742273, null);
                break;
            case "WALLET_STAKING_DISABLED":
                M0 = md6.M0(2131742314, null);
                break;
            case "WALLET_STAKING_NOTHING":
                M0 = md6.M0(2131742311, null);
                break;
            case "WALLET_STAKING_POOL_HALTED":
                M0 = md6.M0(2131742313, null);
                break;
            case "WALLET_UNAVAILABLE":
                M0 = md6.M0(2131742308, null);
                break;
            default:
                M0 = null;
                break;
        }
        if (M0 != null) {
            d41.b0(this).t(M0, null).j();
        } else {
            d41.b0(this).g0(str, false);
        }
        l65.e(this.currentAccount).k(true);
    }

    public final long t0() {
        int i = this.currentAccount;
        if (!this.e) {
            return Math.max(0L, c.F(i).C() - 1060000000);
        }
        fvd d = l65.e(i).d();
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
        fvd d = l65.e(this.currentAccount).d();
        if (d == null) {
            return "";
        }
        l65 e = l65.e(this.currentAccount);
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
            return md6.M0(2131742273, null);
        }
        if (d.halted) {
            return md6.M0(2131742313, null);
        }
        boolean z = this.e;
        if (z) {
            if (d.staked <= 0) {
                return md6.M0(2131742311, null);
            }
            if (c.F(this.currentAccount).C() < 1055000000) {
                return B0(md6.V(null, null, 2131742226, c.y(1050000000L, false)));
            }
        } else if (d.deposits_closed) {
            return md6.M0(2131742315, null);
        }
        if (j <= 0) {
            return "";
        }
        if (z) {
            if (j < 100000000 && !x0(j)) {
                return md6.V(null, null, 2131742325, c.y(100000000L, false));
            }
            long j4 = d.staked;
            if (j > j4 && !this.N) {
                return md6.V(null, null, 2131742322, c.z(c.v(j4, false)));
            }
        } else {
            if (j < 1000000000) {
                return md6.V(null, null, 2131742325, c.y(1000000000L, false));
            }
            if (!this.N && j > t0()) {
                return j <= c.F(this.currentAccount).C() ? B0(md6.V(null, null, 2131742324, c.y(((((1060000000 + j) - c.F(this.currentAccount).C()) + 9999999) / 10000000) * 10000000, false))) : B0(md6.M0(2131742427, null));
            }
        }
        return null;
    }

    public final void w0() {
        if (this.P || this.M == null) {
            return;
        }
        long k0 = k0();
        CharSequence v0 = v0(k0);
        if (v0 == null) {
            if (k0 > 0 && !l65.e(this.currentAccount).j()) {
                final boolean x0 = x0(k0);
                n0();
                byte b = 1;
                this.P = true;
                z0();
                o3g o3gVar = new o3g(this, x0, k0);
                l65 e = l65.e(this.currentAccount);
                if (this.e) {
                    uoe uoeVar = new uoe();
                    uoeVar.withdraw_all = x0;
                    if (x0) {
                        k0 = 0;
                    }
                    uoeVar.amount = k0;
                    e.n(uoeVar, true, new g65((byte) 0), new g65(b), new g65((byte) 2), o3gVar);
                    return;
                }
                long min = x0 ? 0L : Math.min(k0, t0());
                final loe loeVar = new loe();
                loeVar.stake_all = x0;
                loeVar.amount = x0 ? 0L : 1000000000 + min;
                final long C = c.F(e.a).C();
                e.n(loeVar, true, new j65() { // from class: h65
                    @Override // j65
                    public final String a(ivd ivdVar) {
                        long j = ivdVar.value;
                        if (!x0) {
                            if (j != loeVar.amount) {
                                return "WALLET_STAKING_PREPARED_MISMATCH";
                            }
                            return null;
                        }
                        if (j > C || j <= 1000000000) {
                            return "WALLET_STAKING_PREPARED_MISMATCH";
                        }
                        return null;
                    }
                }, new g65((byte) 3), new zi4((byte) 29), o3gVar);
                return;
            }
        }
        yx0.H.a();
        View view = TextUtils.isEmpty(v0) ? this.h : this.H;
        int i = -this.R;
        this.R = i;
        pm.F3(i, view, null);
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
        l65 e = l65.e(this.currentAccount);
        fvd d = l65.e(this.currentAccount).d();
        long k0 = k0();
        String b = mfi.b(d != null ? d.apr : 0.0d);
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
            if (k0 > j2) {
                j5 = j4;
                j6 = Math.min(k0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int o = e.o();
            if (j7 <= j2) {
                y0(false);
                this.w.setText(md6.M0(2131742227, null));
                this.x.setText(md6.M0(2131742228, null));
                j = j2;
                str = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z4 = false;
                if (min <= j2) {
                    y0(true);
                    str = null;
                    this.w.setText(md6.M0(2131742222, null));
                    this.x.setText(md6.V(null, null, 2131742223, c.z(mfi.d(j7)), o <= 0 ? md6.M0(2131742283, null) : md6.a0(null, null, 2131742305, md6.c0(Math.max(60, o)))));
                    r16 = z4;
                } else {
                    str = null;
                    y0(true);
                    this.w.setText(md6.M0(2131742220, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    l0(spannableStringBuilder, 1, md6.V(null, null, 2131742224, c.z(mfi.d(min))));
                    spannableStringBuilder.append('\n');
                    l0(spannableStringBuilder, 2, md6.V(null, null, 2131742225, c.z(mfi.d(j7)), o <= 0 ? md6.M0(2131742283, null) : md6.a0(null, null, 2131742305, md6.c0(Math.max(60, o)))));
                    this.x.setText(spannableStringBuilder);
                    r16 = z4;
                }
            }
            TextView textView = this.K;
            Object[] objArr = new Object[1];
            objArr[r16] = c.z(mfi.d(j5));
            textView.setText(md6.V(str, str, 2131742322, objArr));
            z = r16;
        } else {
            j = 0;
            y0(false);
            this.r.setVisibility(d != null ? 0 : 4);
            if (k0 <= 0 || d == null) {
                this.w.setText(md6.a0(null, null, 2131742328, b));
                this.x.setText(md6.M0(2131742329, null));
            } else {
                this.w.setText(md6.V(null, null, 2131742326, mfi.c(mfi.l(d.apr, k0))));
                this.x.setText(md6.a0(null, null, 2131742327, b));
            }
            z = false;
            this.K.setText(md6.V(null, null, 2131742530, c.z(mfi.d(c.F(this.currentAccount).C()))));
        }
        this.y.setText("≈ " + ((Object) F.s(k0, z)));
        CharSequence v0 = v0(k0);
        boolean isEmpty = TextUtils.isEmpty(v0);
        boolean z5 = !isEmpty;
        if (!isEmpty) {
            this.H.setText(v0);
        }
        if (z5 != this.Q) {
            this.Q = z5;
            this.H.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.6f).scaleY(isEmpty ? 0.6f : 1.0f).setDuration(320L).setInterpolator(q33.h).start();
        }
        DecimalFormat decimalFormat = this.a0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.a0 = decimalFormat;
        }
        String format = k0 > j ? decimalFormat.format(BigDecimal.valueOf(k0, 9)) : "";
        int i = z3 ? 2131742229 : 2131742330;
        e61 e61Var = this.M;
        if (TextUtils.isEmpty(format)) {
            V = md6.M0(z3 ? 2131742221 : 2131742323, null);
            z2 = false;
        } else {
            z2 = false;
            V = md6.V(null, null, i, mfi.f(format, true));
        }
        e61Var.i(V, true, true);
        boolean j8 = e.j();
        this.M.setEnabled((v0 != null || k0 <= j || j8) ? z2 : true);
        this.M.setLoading(this.P);
        this.J.setEnabled(t0() <= j ? z2 : true);
        this.J.setAlpha(t0() <= j ? 0.5f : 1.0f);
        this.L.setVisibility((!j8 || this.P || d == null) ? 8 : z2);
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
    }

    @Override // lgf
    public final void h0(zef zefVar, View view) {
    }
}
