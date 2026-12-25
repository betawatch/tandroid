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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class kgd extends ltc implements r28 {
    public int A0;
    public LinearLayout H;
    public jgd I;
    public ShapeDrawable J;
    public qg7 K;
    public EditTextBoldCursor L;
    public boolean M;
    public final Runnable N;
    public final ViewTreeObserver.OnWindowFocusChangeListener O;
    public SpannableString P;
    public SpannableString Q;
    public kp R;
    public TextView S;
    public TextView T;
    public tj6 U;
    public TextView V;
    public SpannableString W;
    public zz0 X;
    public SpannableString Y;
    public boolean Z;
    public boolean a0;
    public float b0;
    public ValueAnimator c0;
    public LinearLayout d0;
    public TL_wallet.walletUserAddress e;
    public h8b e0;
    public TLRPC.User f;
    public float f0;
    public float g0;
    public String h;
    public d81 h0;
    public long i0;
    public boolean j0;
    public String k0;
    public boolean l0;
    public int m0;
    public String n;
    public int n0;
    public boolean o0;
    public boolean p0;
    public DecimalFormat q0;
    public boolean r;
    public DecimalFormat r0;
    public long s;
    public int s0;
    public boolean t0;
    public TL_wallet.walletTransaction u0;
    public ycd v0;
    public tfd w;
    public xgd w0;
    public h7 x;
    public wx1 x0;
    public FrameLayout y;
    public sdd y0;
    public int z0;

    public kgd(int i, String str) {
        this.s = 0L;
        byte b = 0;
        this.N = new yfd(this, b);
        this.O = new zfd(this, b);
        this.i0 = -1L;
        this.l0 = true;
        this.s0 = 6;
        setCurrentAccount(i);
        this.f = null;
        this.h = str;
        A0();
        this.r = true;
        c.F(this.currentAccount).p0(new agd(this, b), str);
    }

    public static BigDecimal C0(String str) {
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

    public static void H0(SpannableStringBuilder spannableStringBuilder, int i, int i2, char c) {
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

    public static int p0(BigDecimal bigDecimal) {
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

    public static String t0(long j) {
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public final void A0() {
        if (WalletEngine2.isValidRecipientAddress(this.h)) {
            this.i0 = -1L;
            L0();
            c F = c.F(this.currentAccount);
            if (!F.Q() || c.b(F.A(), this.h) || this.f == null || !TextUtils.isEmpty(this.n)) {
                F.n(this.h, 0L, this.k0, this.l0 ? v0() : null, new agd(this, (byte) 1));
            }
        }
    }

    public final void B0() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            boolean z = this.n0 - this.m0 > cn.M(20.0f);
            AlertDialog$Builder kfVar = z ? new kf(0, getResourceProvider(), parentActivity) : new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            String M0 = uo6.M0(2131742649, null);
            ef efVar = kfVar.a;
            efVar.V = M0;
            p72 p72Var = new p72(this, parentActivity);
            p72Var.setTextSize(1, 18.0f);
            f8c.X(p72Var, d7c.d5, getResourceProvider());
            f8c.D(p72Var, d7c.n5, getResourceProvider());
            p72Var.setHint(uo6.M0(2131742612, null));
            p72Var.setText(this.k0);
            p72Var.setSelection(p72Var.length());
            p72Var.setInputType(147457);
            byte b = 5;
            p72Var.setMaxLines(5);
            p72Var.setImeOptions(6);
            f8c.F(p72Var, d7c.e6, d7c.f6, d7c.j7, getResourceProvider());
            p72Var.setBackground(null);
            p72Var.setPadding(0, cn.M(10.0f), cn.M(48.0f), cn.M(10.0f));
            hl2 hl2Var = new hl2(1, getResourceProvider(), parentActivity);
            int i = d7c.c6;
            k3a d0 = d7c.d0(d7c.u0(i, this.resourceProvider), 7, cn.M(12.0f));
            b8c M = f8c.M(i);
            z6c z6cVar = this.resourceProvider;
            hl2Var.setBackground(d0);
            f8c.j(hl2Var, d0, null, M, z6cVar);
            hl2Var.e(uo6.M0(2131742519, null), "", !this.l0 || v0() == null, false, false);
            hl2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hl2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            layoutParams.gravity = (uo6.a0 ? 5 : 3) | 16;
            hl2Var.getCheckBoxView().setLayoutParams(layoutParams);
            hl2Var.setPadding(uo6.a0 ? cn.M(4.0f) : 0, cn.M(12.0f), uo6.a0 ? 0 : cn.M(4.0f), cn.M(12.0f));
            hl2Var.setEnabled(v0() != null);
            hl2Var.setOnClickListener(new nf(hl2Var, b));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(p72Var, eff.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(hl2Var, eff.t(-1, -2, 83, 8, 0, 8, 0));
            efVar.K = (byte) 6;
            kfVar.n(linearLayout);
            efVar.a = cn.M(292.0f);
            kfVar.g(uo6.M0(2131752532, null), new qac((byte) 26));
            kfVar.j(uo6.M0(2131754479, null), new jk8((Object) this, (Object) p72Var, (Object) hl2Var, (byte) 24));
            efVar.setOnShowListener(new di(p72Var, b));
            efVar.setOnDismissListener(new fq8(this, (byte) 19));
            if (z) {
                efVar.r(250L);
            } else {
                efVar.show();
            }
            efVar.n0 = false;
            View d = efVar.d(-1);
            if (!(d instanceof TextView) || TextUtils.isEmpty(this.k0)) {
                return;
            }
            p72Var.addTextChangedListener(new q72(p72Var, (TextView) d, (byte) 0));
        }
    }

    public final void D0() {
        dx5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (arrayList.isEmpty() || y50.g(1, arrayList) != this) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e eVar = (e) obj;
            if (eVar instanceof tgd) {
                ((ActionBarLayout) parentLayout).c0(eVar, false);
            }
        }
        List fragmentStack = parentLayout.getFragmentStack();
        if (fragmentStack.size() >= 2 && (bs1.n(2, fragmentStack) instanceof ycd) && ((e) bs1.n(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
            this.v0 = (ycd) bs1.n(2, fragmentStack);
        } else {
            ycd ycdVar = new ycd();
            ycdVar.setCurrentAccount(this.currentAccount);
            if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, ycdVar)) {
                this.v0 = ycdVar;
            }
        }
        finishFragment();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E0() {
        d81 d81Var = this.h0;
        if (!d81Var.h0 || d81Var.U) {
            return;
        }
        c F = c.F(this.currentAccount);
        long s0 = s0();
        long C = F.C();
        if (this.r || !WalletEngine2.isValidRecipientAddress(this.h) || s0 <= 0) {
            return;
        }
        long f = cq7.w1(this.currentAccount).r4.D0.f();
        if (s0 < f) {
            String o0 = this.o0 ? o0(f, q0()) : t0(f);
            this.I.setAmountText(o0);
            this.L.setSelection(o0.length());
            EditTextBoldCursor editTextBoldCursor = this.L;
            int i = -this.s0;
            this.s0 = i;
            cn.E3(i, editTextBoldCursor, null);
            return;
        }
        if (s0 > C) {
            sz0.H.a();
            tj6 tj6Var = this.U;
            int i2 = -this.s0;
            this.s0 = i2;
            cn.E3(i2, tj6Var, null);
            return;
        }
        long j = this.i0;
        if (j >= 0 && s0 + j > C) {
            s0 -= j;
        }
        Object[] objArr = 0;
        this.M = false;
        EditTextBoldCursor editTextBoldCursor2 = this.L;
        if (editTextBoldCursor2 != null) {
            editTextBoldCursor2.removeCallbacks(this.N);
            this.fragmentView.requestFocus();
            cn.x1(this.L);
        }
        byte b = 1;
        this.h0.setLoading(true);
        this.u0 = null;
        if (this.f != null && TextUtils.isEmpty(this.n)) {
            this.t0 = true;
            F.u0(this.f, this.h, s0, this.k0, this.l0 ? v0() : null, null, null, new bgd(this, objArr == true ? 1 : 0), new bgd(this, b));
            return;
        }
        String str = this.k0;
        byte[] v0 = this.l0 ? v0() : null;
        boolean z = v0 != null;
        if (!F.Q()) {
            long j2 = s0;
            F.n(this.h, j2, str, v0, new co7(this, str, z, F, j2));
            return;
        }
        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
        wallettransaction.peer = c.i(this.f, this.h, this.n);
        wallettransaction.comment = str;
        wallettransaction.comment_encrypted = z;
        wallettransaction.date = getConnectionsManager().getCurrentTime();
        wallettransaction.fee = Math.max(0L, this.i0);
        wallettransaction.gasless = true;
        wallettransaction.amount = s0;
        cn.x1(this.L);
        ycd.V0(getParentActivity(), getCurrentAccount(), wallettransaction, new cgd(this, F, s0, (byte) 0), new agd(this, (byte) 3), v0(), null, getResourceProvider());
        cn.h3(new yfd(this, (byte) 2), 1000L);
    }

    public final void F0() {
        this.j0 = true;
    }

    public final void G0(float f) {
        this.b0 = f;
        this.X.setAlpha(f);
        this.X.setVisibility(f > 0.0f ? 0 : 8);
        ((LinearLayout.LayoutParams) this.X.getLayoutParams()).topMargin = Math.round(cn.M(4.0f) * f);
        this.X.requestLayout();
    }

    public final void I0(String str) {
        this.n = str;
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            v3bVar.setTitle(uo6.M0(2131742438, null));
        }
    }

    public final void J0(boolean z) {
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) uo6.M0(2131742526, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) uo6.M0(2131742580, null));
            spannableStringBuilder.append((CharSequence) " >");
            nr2 nr2Var = new nr2(R.drawable.settings_arrow, 0);
            float O = cn.O(0.66f);
            nr2Var.r = 0.0f;
            nr2Var.s = O;
            spannableStringBuilder.setSpan(nr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new y51(this, (byte) 12), length, spannableStringBuilder.length(), 33);
            this.U.setText(spannableStringBuilder);
        }
        this.U.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setDuration(320L).setInterpolator(k93.h).start();
    }

    public final void K0() {
        M0();
        if (this.L == null || this.h0 == null) {
            return;
        }
        c F = c.F(this.currentAccount);
        long C = F.C();
        long s0 = s0();
        long f = cq7.w1(this.currentAccount).r4.D0.f();
        if (s0 > 0 && s0 < f) {
            String o0 = this.o0 ? o0(f, q0()) : t0(f);
            this.I.setAmountText(o0);
            this.L.setSelection(o0.length());
            EditTextBoldCursor editTextBoldCursor = this.L;
            int i = -this.s0;
            this.s0 = i;
            cn.E3(i, editTextBoldCursor, null);
            return;
        }
        boolean z = WalletEngine2.isValidRecipientAddress(this.h) && !this.r && s0 > 0 && s0 <= C;
        J0(!TextUtils.isEmpty(this.L.getText()) && s0 > C);
        long s02 = s0();
        DecimalFormat decimalFormat = this.q0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.q0 = decimalFormat;
        }
        String format = s02 > 0 ? decimalFormat.format(BigDecimal.valueOf(s02, 9)) : "";
        this.h0.setLoading(this.r || this.t0);
        this.h0.i(TextUtils.isEmpty(format) ? uo6.M0(2131742442, null) : uo6.V(null, null, 2131742443, c.z(format)), true, true);
        this.h0.setEnabled(z);
        L0();
        N0();
        boolean z2 = this.o0;
        kp kpVar = this.R;
        if (!z2) {
            kpVar.setText(r0(F, s0));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.Q).append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        if (this.r0 == null) {
            DecimalFormat decimalFormat2 = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
            this.r0 = decimalFormat2;
            decimalFormat2.setRoundingMode(RoundingMode.HALF_UP);
        }
        spannableStringBuilder.append((CharSequence) this.r0.format(BigDecimal.valueOf(s0).movePointLeft(9)));
        H0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) uo6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
        kpVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.P));
    }

    public final void L0() {
        if (this.V != null) {
            c F = c.F(this.currentAccount);
            this.V.setText(uo6.V(null, null, 2131742629, c.z(c.v(F.C(), false))));
            boolean z = this.a0;
            EditTextBoldCursor editTextBoldCursor = this.L;
            this.a0 = z | ((editTextBoldCursor == null || TextUtils.isEmpty(editTextBoldCursor.getText())) ? false : true);
            boolean z2 = (!F.Q() || c.b(F.A(), this.h)) && this.a0;
            if (z2) {
                long j = this.i0;
                zz0 zz0Var = this.X;
                if (j >= 0) {
                    zz0Var.setText(uo6.V(null, null, 2131742514, c.y(j, false)));
                } else {
                    zz0Var.setText(uo6.V(null, null, 2131742514, this.Y));
                }
            }
            if (this.Z == z2) {
                return;
            }
            this.Z = z2;
            ValueAnimator valueAnimator = this.c0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.c0 = null;
            }
            float f = z2 ? 1.0f : 0.0f;
            if (!this.X.isAttachedToWindow()) {
                G0(f);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b0, f);
            this.c0 = ofFloat;
            ofFloat.setDuration(320L);
            this.c0.setInterpolator(k93.h);
            this.c0.addUpdateListener(new oed(this, (byte) 3));
            this.c0.start();
        }
    }

    public final void M0() {
        if (this.H == null || this.S == null) {
            return;
        }
        final boolean z = s0() > 0 || this.T.getVisibility() == 0;
        if (z != this.p0) {
            this.p0 = z;
            this.H.setVisibility(0);
            this.S.setVisibility(0);
            final byte b = 0;
            ViewPropertyAnimator duration = this.H.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.8f).scaleY(z ? 1.0f : 0.8f).withEndAction(new Runnable(this) { // from class: dgd
                public final /* synthetic */ kgd b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    kgd kgdVar = this.b;
                    switch (b2) {
                        case 0:
                            kgdVar.H.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            kgdVar.S.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L);
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).start();
            final byte b2 = 1;
            this.S.animate().alpha(z ? 0.0f : 1.0f).scaleX(!z ? 1.0f : 0.8f).scaleY(z ? 0.8f : 1.0f).withEndAction(new Runnable(this) { // from class: dgd
                public final /* synthetic */ kgd b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    kgd kgdVar = this.b;
                    switch (b22) {
                        case 0:
                            kgdVar.H.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            kgdVar.S.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L).setInterpolator(k93Var).start();
        }
    }

    public final void N0() {
        this.I.d(c.F(this.currentAccount), this.o0);
    }

    public final void O0() {
        float f = this.f0;
        float f2 = 1.0f - f;
        float max = Math.max(this.g0, Math.max(0.0f, Math.min(1.0f, f)));
        this.g0 = max;
        float f3 = 1.0f - max;
        jgd jgdVar = this.I;
        float f4 = this.f0;
        jgdVar.e(f4, max, this.e0 == null && f4 == 1.0f);
        this.I.setTranslationY((((this.x.getHeight() / 2.0f) - this.I.getTop()) - (this.I.getHeight() / 2.0f)) * f2);
        this.R.setAlpha(this.g0);
        this.R.setTranslationY(cn.M(16.0f) * f3);
        this.y.setAlpha(this.g0);
        this.y.setTranslationY(cn.M(16.0f) * f3);
        this.d0.setAlpha(this.g0);
        for (int i = 0; i < this.d0.getChildCount(); i++) {
            this.d0.getChildAt(i).setTranslationY(cn.M(24.0f) * f3);
        }
    }

    public final void P0() {
        tfd tfdVar = this.w;
        if (tfdVar != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tfdVar.getLayoutParams();
            int M = cn.M(5.0f) + a.getCurrentActionBarHeight() + getSimpleGlassTopInset();
            if (layoutParams.topMargin != M) {
                layoutParams.topMargin = M;
                this.w.setLayoutParams(layoutParams);
            }
        }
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
        c4b a = this.simpleActionBar.F().a(1, R.drawable.ic_ab_other);
        a.setContentDescription(uo6.M0(2131754834, null));
        final byte b2 = 2;
        a.e(2, R.drawable.msg_addbot, uo6.M0(2131742580, null));
        byte b3 = 3;
        a.e(3, R.drawable.menu_comments, uo6.M0(2131742649, null));
        byte b4 = 29;
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, b4));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        final byte b5 = 0;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        tfd tfdVar = new tfd(this.resourceProvider, context, new yfd(this, (byte) 5), new yfd(this, (byte) 6));
        this.w = tfdVar;
        frameLayout.addView(tfdVar, eff.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        P0();
        tfd tfdVar2 = this.w;
        if (tfdVar2 != null) {
            tfdVar2.a(this.h, this.f);
        }
        h7 h7Var = new h7(this, context);
        this.x = h7Var;
        h7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, eff.e(-1, -2, 17));
        jgd jgdVar = new jgd(0, getResourceProvider(), context);
        this.I = jgdVar;
        if (jgdVar.getDiamondView().f == null) {
            this.g0 = 1.0f;
            this.f0 = 1.0f;
        }
        this.x.addView(this.I, eff.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.I.getEditText();
        this.L = editText;
        editText.setFilters(new InputFilter[]{new i72(this, b3)});
        this.L.setImeOptions(33554438);
        this.L.setOnEditorActionListener(new irc(this, b3));
        this.L.addTextChangedListener(new ms6(this, b4));
        long j = this.s;
        if (j > 0) {
            jgd jgdVar2 = this.I;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            jgdVar2.setAmountText((valueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : valueOf.stripTrailingZeros()).toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.L;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.P = new SpannableString("⇅");
        nr2 nr2Var = new nr2(R.drawable.wallet_currency_exchange, 0);
        nr2Var.x = 0.72f;
        SpannableString spannableString = this.P;
        spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
        this.Q = new SpannableString("G");
        nr2 nr2Var2 = new nr2(R.drawable.wallet_gram_small, 0);
        nr2Var2.d = false;
        SpannableString spannableString2 = this.Q;
        spannableString2.setSpan(nr2Var2, 0, spannableString2.length(), 33);
        kp kpVar = new kp(context, false, true, true, true, true);
        this.R = kpVar;
        kpVar.c.m(0.35f, 320L, 3.5f, k93.h);
        this.R.setScaleProperty(0.25f);
        this.R.setText(r0(c.F(this.currentAccount), 0L));
        kp kpVar2 = this.R;
        int i2 = d7c.t6;
        b8c p = f8c.p(i, i2);
        f8c.m(kpVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.R.setTextSize(cn.M(14.0f));
        this.R.setTypeface(cn.r1("fonts/gram.ttf"));
        this.R.setGravity(17);
        this.R.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        this.R.setAllowCancel(true);
        int q1 = d7c.q1(0.08f, getThemedColor(i2));
        kp kpVar3 = this.R;
        ShapeDrawable Z = d7c.Z(cn.M(14.0f), q1);
        this.J = Z;
        kpVar3.setSizeableBackground(Z);
        this.x.addView(this.R, eff.t(-2, 28, 49, 0, 8, 0, 0));
        slf.a(this.R);
        this.R.setOnClickListener(new View.OnClickListener(this) { // from class: xfd
            public final /* synthetic */ kgd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6 = b2;
                kgd kgdVar = this.b;
                switch (b6) {
                    case 0:
                        kgdVar.B0();
                        break;
                    case 1:
                        kgdVar.E0();
                        break;
                    case 2:
                        BigDecimal q0 = kgdVar.q0();
                        if (kgdVar.o0 || q0.signum() > 0) {
                            long s0 = kgdVar.s0();
                            kgdVar.o0 = !kgdVar.o0;
                            kgdVar.N0();
                            String o0 = s0 <= 0 ? "" : kgdVar.o0 ? kgdVar.o0(s0, q0) : kgd.t0(s0);
                            kgdVar.I.setAmountText(o0);
                            kgdVar.L.setSelection(o0.length());
                            break;
                        }
                        break;
                    default:
                        kgdVar.x0();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, eff.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.H = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.H, eff.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.S;
        int i3 = d7c.xi;
        f8c.X(textView2, i3, getResourceProvider());
        f8c.R(this.S, d7c.X(d7c.q1(0.1f, getThemedColor(i3)), d7c.q1(0.25f, getThemedColor(i3)), 14, 14), f8c.K(0.1f, i3), f8c.K(0.25f, i3), getResourceProvider());
        this.S.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        this.S.setGravity(17);
        this.S.setTypeface(cn.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131742580, null));
        spannableStringBuilder.append((CharSequence) " >");
        nr2 nr2Var3 = new nr2(R.drawable.settings_arrow, 0);
        float O = cn.O(0.66f);
        nr2Var3.r = 0.0f;
        nr2Var3.s = O;
        spannableStringBuilder.setSpan(nr2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.S.setText(spannableStringBuilder);
        this.y.addView(this.S, eff.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        slf.a(this.S);
        final byte b6 = 3;
        this.S.setOnClickListener(new View.OnClickListener(this) { // from class: xfd
            public final /* synthetic */ kgd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62 = b6;
                kgd kgdVar = this.b;
                switch (b62) {
                    case 0:
                        kgdVar.B0();
                        break;
                    case 1:
                        kgdVar.E0();
                        break;
                    case 2:
                        BigDecimal q0 = kgdVar.q0();
                        if (kgdVar.o0 || q0.signum() > 0) {
                            long s0 = kgdVar.s0();
                            kgdVar.o0 = !kgdVar.o0;
                            kgdVar.N0();
                            String o0 = s0 <= 0 ? "" : kgdVar.o0 ? kgdVar.o0(s0, q0) : kgd.t0(s0);
                            kgdVar.I.setAmountText(o0);
                            kgdVar.L.setSelection(o0.length());
                            break;
                        }
                        break;
                    default:
                        kgdVar.x0();
                        break;
                }
            }
        });
        this.H.setVisibility(4);
        this.H.setAlpha(0.0f);
        this.H.setScaleX(0.8f);
        this.H.setScaleY(0.8f);
        this.S.setVisibility(0);
        this.S.setAlpha(1.0f);
        this.S.setScaleX(1.0f);
        this.S.setScaleY(1.0f);
        this.p0 = false;
        this.T = new TextView(context);
        qg7 qg7Var = new qg7(0, true, false, null);
        qg7Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = qg7Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, cn.O(0.5f)));
        int i4 = d7c.Tl;
        paint.setColor(getThemedColor(i4));
        qg7Var.w = Integer.valueOf(getThemedColor(i4));
        this.T.setPadding(cn.M(15.0f), cn.M(7.0f), cn.M(19.0f), cn.M(8.0f));
        this.T.setBackground(qg7Var);
        this.K = qg7Var;
        this.T.setTextSize(1, 14.0f);
        f8c.X(this.T, i2, getResourceProvider());
        this.T.setTypeface(cn.o());
        this.T.setEllipsize(TextUtils.TruncateAt.END);
        this.T.setMaxLines(4);
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        TextView textView3 = this.T;
        if (isEmpty) {
            textView3.setVisibility(8);
        } else {
            textView3.setText(this.k0);
            this.T.setVisibility(0);
        }
        this.H.addView(this.T, eff.t(-2, -2, 49, 32, 12, 32, 0));
        this.T.setOnClickListener(new View.OnClickListener(this) { // from class: xfd
            public final /* synthetic */ kgd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62 = b5;
                kgd kgdVar = this.b;
                switch (b62) {
                    case 0:
                        kgdVar.B0();
                        break;
                    case 1:
                        kgdVar.E0();
                        break;
                    case 2:
                        BigDecimal q0 = kgdVar.q0();
                        if (kgdVar.o0 || q0.signum() > 0) {
                            long s0 = kgdVar.s0();
                            kgdVar.o0 = !kgdVar.o0;
                            kgdVar.N0();
                            String o0 = s0 <= 0 ? "" : kgdVar.o0 ? kgdVar.o0(s0, q0) : kgd.t0(s0);
                            kgdVar.I.setAmountText(o0);
                            kgdVar.L.setSelection(o0.length());
                            break;
                        }
                        break;
                    default:
                        kgdVar.x0();
                        break;
                }
            }
        });
        slf.b(this.T, 0.02f, 1.2f);
        M0();
        tj6 tj6Var = new tj6(context, this.resourceProvider);
        this.U = tj6Var;
        f8c.X(tj6Var, d7c.k7, getResourceProvider());
        f8c.G(this.U, i3, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setTypeface(cn.o());
        this.U.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        J0(false);
        this.H.addView(this.U, eff.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.d0.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(12.0f));
        this.d0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.V = textView4;
        f8c.X(textView4, i2, getResourceProvider());
        this.V.setTextSize(1, 14.0f);
        this.V.setGravity(17);
        this.d0.addView(this.V, eff.t(-1, -2, 55, 16, 0, 16, 0));
        this.W = new SpannableString(">");
        nr2 nr2Var4 = new nr2(R.drawable.settings_arrow, 0);
        float M = cn.M(1.0f);
        nr2Var4.r = 0.0f;
        nr2Var4.s = M;
        SpannableString spannableString3 = this.W;
        spannableString3.setSpan(nr2Var4, 0, spannableString3.length(), 33);
        byte b7 = 11;
        zz0 zz0Var = new zz0(b7, context, this);
        this.X = zz0Var;
        f8c.X(zz0Var, i2, getResourceProvider());
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.X.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
        this.X.setVisibility(8);
        this.d0.addView(this.X, eff.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(uo6.M0(2131748418, null));
        this.Y = spannableString4;
        spannableString4.setSpan(new do6(cn.M(80.0f), this.X), 0, this.Y.length(), 33);
        d81 d81Var = new d81(getResourceProvider(), context, true);
        d81Var.setRoundRadius(24);
        this.h0 = d81Var;
        d81Var.setText(uo6.M0(2131742442, null));
        this.h0.setEnabled(false);
        this.h0.setOnClickListener(new View.OnClickListener(this) { // from class: xfd
            public final /* synthetic */ kgd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62 = b;
                kgd kgdVar = this.b;
                switch (b62) {
                    case 0:
                        kgdVar.B0();
                        break;
                    case 1:
                        kgdVar.E0();
                        break;
                    case 2:
                        BigDecimal q0 = kgdVar.q0();
                        if (kgdVar.o0 || q0.signum() > 0) {
                            long s0 = kgdVar.s0();
                            kgdVar.o0 = !kgdVar.o0;
                            kgdVar.N0();
                            String o0 = s0 <= 0 ? "" : kgdVar.o0 ? kgdVar.o0(s0, q0) : kgd.t0(s0);
                            kgdVar.I.setAmountText(o0);
                            kgdVar.L.setSelection(o0.length());
                            break;
                        }
                        break;
                    default:
                        kgdVar.x0();
                        break;
                }
            }
        });
        this.d0.addView(this.h0, eff.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.d0, eff.e(-1, -2, 87));
        K0();
        O0();
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        mo0 l = che.l(i, 808661811, getResourceProvider());
        this.simpleActionBar.setButtonsGlassColorProvider(l);
        this.simpleActionBar.setMenuGlassColorProvider(l);
        baseSimpleGlass.p = new yi0(this, frameLayout, b7);
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.i4) {
            L0();
            K0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getSimpleGlassBackgroundColorKey() {
        return d7c.X5;
    }

    @Override // ltc
    public final CharSequence h0() {
        return uo6.M0(2131742438, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ltc
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    public final void m0() {
        try {
            ShapeDrawable shapeDrawable = this.J;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(d7c.q1(0.08f, getThemedColor(d7c.t6)));
                this.J.invalidateSelf();
                kp kpVar = this.R;
                if (kpVar != null) {
                    kpVar.invalidate();
                }
            }
            if (this.K != null) {
                int themedColor = getThemedColor(d7c.Tl);
                this.K.c.setColor(themedColor);
                this.K.w = Integer.valueOf(themedColor);
                this.K.invalidateSelf();
                TextView textView = this.T;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void n0() {
        jgd jgdVar = this.I;
        if (jgdVar != null) {
            jgdVar.getDiamondView().l(null);
        }
        h8b h8bVar = this.e0;
        if (h8bVar != null) {
            h8bVar.d();
        }
        this.f0 = 1.0f;
        if (this.I != null) {
            O0();
        }
    }

    public final String o0(long j, BigDecimal bigDecimal) {
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        TL_wallet.currencyRate w0 = w0();
        int max = Math.max(0, Math.min(w0 != null ? w0.exp : TextUtils.equals(c.F(this.currentAccount).h.g(), "USD") ? 2 : 0, 20));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal scale = movePointLeft.setScale(max, roundingMode);
        if (scale.signum() == 0 && movePointLeft.signum() != 0) {
            scale = movePointLeft.setScale(Math.min(20, Math.max(max, movePointLeft.scale())), roundingMode);
        }
        int p0 = p0(bigDecimal);
        if (scale.scale() > p0) {
            scale = scale.setScale(p0, RoundingMode.DOWN);
        }
        BigDecimal multiply = BigDecimal.valueOf(Long.MAX_VALUE, 9).multiply(bigDecimal);
        if (scale.compareTo(multiply) > 0) {
            scale = multiply.setScale(scale.scale(), RoundingMode.DOWN);
        }
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        View view;
        TL_wallet.walletTransaction wallettransaction;
        jgd jgdVar;
        View view2;
        if (!z && this.x0 != null && (wallettransaction = this.u0) != null && wallettransaction.localMessageId != 0 && (jgdVar = this.I) != null) {
            ded diamondView = jgdVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                sdd sddVar = new sdd(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.I.getDiamondView(), this.x0, this.u0, runnable, null);
                this.y0 = sddVar;
                return sddVar.m;
            }
        }
        if (z || this.v0 == null || this.u0 == null || this.I == null || (view = this.fragmentView) == null || !(view.getParent() instanceof View) || getParentLayout() == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        xgd xgdVar = new xgd(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.I.getDiamondView(), this.v0, this.u0, runnable, null);
        this.w0 = xgdVar;
        return xgdVar.m;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.i4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.M = false;
        n0();
        sdd sddVar = this.y0;
        if (sddVar != null) {
            AnimatorSet animatorSet = sddVar.m;
            if (!sddVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    sddVar.a(false);
                }
            }
            this.y0 = null;
        }
        xgd xgdVar = this.w0;
        if (xgdVar != null) {
            AnimatorSet animatorSet2 = xgdVar.m;
            if (!xgdVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    xgdVar.b();
                }
            }
            this.w0 = null;
        }
        ValueAnimator valueAnimator = this.c0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.c0 = null;
        }
        EditTextBoldCursor editTextBoldCursor = this.L;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.N);
        }
        getNotificationCenter().n(this, v28.i4);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.m0 = i4;
        P0();
        if (this.d0 != null) {
            int max = Math.max(0, this.n0 - this.m0);
            this.d0.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(12.0f) + this.m0);
            if (this.z0 != max) {
                this.d0.animate().cancel();
                this.d0.animate().translationY(-max).setDuration(320L).setInterpolator(k93.h).start();
                this.z0 = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ipd onInsetsInternal(View view, ipd ipdVar) {
        this.n0 = ipdVar.a.f(8).d;
        return super.onInsetsInternal(view, ipdVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        n0();
        this.M = false;
        EditTextBoldCursor editTextBoldCursor = this.L;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.N);
            this.fragmentView.requestFocus();
            cn.x1(this.L);
        }
        super.onPause();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        A0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
            int themedColor = getThemedColor(d7c.X5);
            LinearLayout linearLayout = this.d0;
            if (linearLayout == null || themedColor == this.A0 || !(linearLayout.getBackground() instanceof GradientDrawable)) {
                return;
            }
            this.A0 = themedColor;
            ((GradientDrawable) this.d0.getBackground()).setColors(new int[]{d7c.q1(0.0f, themedColor), themedColor, themedColor});
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || z2 || !this.M || (editTextBoldCursor = this.L) == null) {
            return;
        }
        Runnable runnable = this.N;
        editTextBoldCursor.removeCallbacks(runnable);
        this.L.post(runnable);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        jgd jgdVar;
        super.onTransitionAnimationStart(z, z2);
        byte b = 1;
        if (z && !z2 && (jgdVar = this.I) != null && this.f0 < 1.0f) {
            jgdVar.getDiamondView().l(new yfd(this, b));
        }
        if (!z || z2 || (editTextBoldCursor = this.L) == null) {
            return;
        }
        Runnable runnable = this.N;
        editTextBoldCursor.removeCallbacks(runnable);
        if (this.s > 0) {
            EditTextBoldCursor editTextBoldCursor2 = this.L;
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
        } else {
            this.M = true;
            this.L.requestFocus();
            this.L.post(runnable);
        }
    }

    public final BigDecimal q0() {
        c F = c.F(this.currentAccount);
        F.h.f();
        double h = F.h.h();
        double d = cq7.w1(this.currentAccount).r4.k.i;
        return (h <= 0.0d || d <= 0.0d || Double.isNaN(h) || Double.isInfinite(h) || Double.isNaN(d) || Double.isInfinite(d)) ? BigDecimal.ZERO : BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
    }

    public final SpannableStringBuilder r0(c cVar, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.s(j, false));
        int length2 = spannableStringBuilder.length();
        TL_wallet.currencyRate w0 = w0();
        H0(spannableStringBuilder, length, length2, (w0 == null || TextUtils.isEmpty(w0.decimalSeparator)) ? '.' : w0.decimalSeparator.charAt(0));
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.P);
    }

    public final long s0() {
        EditTextBoldCursor editTextBoldCursor = this.L;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigDecimal C0 = C0(editTextBoldCursor.getText().toString());
        if (this.o0) {
            BigDecimal q0 = q0();
            if (q0.signum() <= 0) {
                return 0L;
            }
            C0 = C0.divide(q0, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
        }
        BigInteger bigInteger = C0.movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final byte[] v0() {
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

    public final TL_wallet.currencyRate w0() {
        s93 s93Var = c.F(this.currentAccount).h;
        TL_wallet.currencyRates f = s93Var.f();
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
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, s93Var.g())) {
                return currencyrate2;
            }
        }
        return null;
    }

    public final void x0() {
        ycd.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void y0(TL_wallet.walletUserAddress walletuseraddress) {
        this.r = false;
        this.e = walletuseraddress;
        if (walletuseraddress != null && walletuseraddress.user_id != 0) {
            this.f = cq7.w1(this.currentAccount).b2(Long.valueOf(walletuseraddress.user_id));
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
        K0();
        tfd tfdVar = this.w;
        if (tfdVar != null) {
            tfdVar.a(this.h, this.f);
        }
    }

    public final void z0(String str) {
        if (c.P(str)) {
            this.t0 = false;
            this.h0.setLoading(false);
            return;
        }
        if (str != null) {
            this.t0 = false;
            this.h0.setLoading(false);
            b61.b0(this).f0(str, false);
            return;
        }
        if (!this.j0) {
            D0();
            return;
        }
        dx5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        long j = this.f.id;
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (arrayList.isEmpty() || y50.g(1, arrayList) != this) {
            return;
        }
        int size = arrayList.size() - 2;
        while (true) {
            if (size < 0) {
                break;
            }
            e eVar = (e) arrayList.get(size);
            if ((eVar instanceof wx1) && eVar.getCurrentAccount() == this.currentAccount) {
                wx1 wx1Var = (wx1) eVar;
                if (wx1Var.a() == j && wx1Var.k4 == 0) {
                    this.x0 = wx1Var;
                    for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                        ((ActionBarLayout) parentLayout).c0((e) arrayList.get(size2), false);
                    }
                }
            }
            size--;
        }
        if (this.x0 == null) {
            getNotificationCenter().k(v28.u, Long.valueOf(j), Boolean.FALSE);
            wx1 oa = wx1.oa(j);
            oa.setCurrentAccount(this.currentAccount);
            if (!((ActionBarLayout) parentLayout).b(parentLayout.getFragmentStack().size() - 1, oa)) {
                finishFragment();
                return;
            }
            this.x0 = oa;
        }
        finishFragment();
    }

    public kgd(String str) {
        this(yuc.w0, str);
    }

    public kgd(TLRPC.User user) {
        this.s = 0L;
        byte b = 0;
        this.N = new yfd(this, b);
        this.O = new zfd(this, b);
        this.i0 = -1L;
        this.l0 = true;
        this.s0 = 6;
        this.f = user;
        this.h = null;
        this.r = true;
        c.F(this.currentAccount).q0(user, new agd(this, (byte) 2));
    }

    @Override // ltc
    public final void g0(ArrayList arrayList, jtc jtcVar) {
    }

    @Override // ltc
    public final void i0(yrc yrcVar, View view) {
    }
}
