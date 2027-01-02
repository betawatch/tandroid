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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class b3g extends lgf implements fq7 {
    public int A0;
    public LinearLayout H;
    public a3g I;
    public ShapeDrawable J;
    public q47 K;
    public EditTextBoldCursor L;
    public boolean M;
    public final Runnable N;
    public final ViewTreeObserver.OnWindowFocusChangeListener O;
    public SpannableString P;
    public SpannableString Q;
    public xo R;
    public TextView S;
    public TextView T;
    public x76 U;
    public TextView V;
    public SpannableString W;
    public fy0 X;
    public SpannableString Y;
    public boolean Z;
    public boolean a0;
    public float b0;
    public ValueAnimator c0;
    public LinearLayout d0;
    public qcd e;
    public eoa e0;
    public w8d f;
    public float f0;
    public float g0;
    public String h;
    public e61 h0;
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
    public szf v0;
    public k2g w;
    public n3g w0;
    public h7 x;
    public ku1 x0;
    public FrameLayout y;
    public m0g y0;
    public int z0;

    public b3g(int i, String str) {
        this.s = 0L;
        byte b = 0;
        this.N = new p2g(this, b);
        this.O = new q2g(this, b);
        this.i0 = -1L;
        this.l0 = true;
        this.s0 = 6;
        setCurrentAccount(i);
        this.f = null;
        this.h = str;
        A0();
        this.r = true;
        c.F(this.currentAccount).q0(new r2g(this, b), str);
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

    public static String u0(long j) {
        BigDecimal scale = BigDecimal.valueOf(j).movePointLeft(9).setScale(2, RoundingMode.HALF_UP);
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public final void A0() {
        if (WalletEngine2.isValidRecipientAddress(this.h)) {
            this.i0 = -1L;
            L0();
            c F = c.F(this.currentAccount);
            if (!F.Q() || c.b(F.A(), this.h) || this.f == null || !TextUtils.isEmpty(this.n)) {
                F.n(this.h, 0L, this.k0, this.l0 ? v0() : null, new r2g(this, (byte) 1));
            }
        }
    }

    public final void B0() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            boolean z = this.n0 - this.m0 > pm.M(20.0f);
            AlertDialog$Builder gfVar = z ? new gf(0, getResourceProvider(), parentActivity) : new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            String M0 = md6.M0(2131742550, null);
            bf bfVar = gfVar.a;
            bfVar.V = M0;
            u32 u32Var = new u32(this, parentActivity);
            u32Var.setTextSize(1, 18.0f);
            fwe.X(u32Var, eve.d5, getResourceProvider());
            fwe.D(u32Var, eve.n5, getResourceProvider());
            u32Var.setHint(md6.M0(2131742513, null));
            u32Var.setText(this.k0);
            u32Var.setSelection(u32Var.length());
            u32Var.setInputType(147457);
            byte b = 5;
            u32Var.setMaxLines(5);
            u32Var.setImeOptions(6);
            fwe.F(u32Var, eve.e6, eve.f6, eve.j7, getResourceProvider());
            u32Var.setBackground(null);
            u32Var.setPadding(0, pm.M(10.0f), pm.M(48.0f), pm.M(10.0f));
            gg2 gg2Var = new gg2(1, getResourceProvider(), parentActivity);
            int i = eve.c6;
            km9 d0 = eve.d0(eve.u0(i, this.resourceProvider), 7, pm.M(12.0f));
            bwe M = fwe.M(i);
            ave aveVar = this.resourceProvider;
            gg2Var.setBackground(d0);
            fwe.j(gg2Var, d0, null, M, aveVar);
            gg2Var.e(md6.M0(2131742420, null), "", !this.l0 || v0() == null, false, false);
            gg2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gg2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            layoutParams.gravity = (md6.a0 ? 5 : 3) | 16;
            gg2Var.getCheckBoxView().setLayoutParams(layoutParams);
            gg2Var.setPadding(md6.a0 ? pm.M(4.0f) : 0, pm.M(12.0f), md6.a0 ? 0 : pm.M(4.0f), pm.M(12.0f));
            gg2Var.setEnabled(v0() != null);
            gg2Var.setOnClickListener(new cj(gg2Var, b));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(u32Var, f2i.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(gg2Var, f2i.t(-1, -2, 83, 8, 0, 8, 0));
            bfVar.K = (byte) 6;
            gfVar.n(linearLayout);
            bfVar.a = pm.M(292.0f);
            gfVar.g(md6.M0(2131752532, null), new o7f((byte) 26));
            gfVar.j(md6.M0(2131754479, null), new k78((Object) this, (Object) u32Var, (Object) gg2Var, (byte) 24));
            bfVar.setOnShowListener(new gi(u32Var, b));
            bfVar.setOnDismissListener(new vc8(this, (byte) 21));
            if (z) {
                bfVar.r(250L);
            } else {
                bfVar.show();
            }
            bfVar.n0 = false;
            View d = bfVar.d(-1);
            if (!(d instanceof TextView) || TextUtils.isEmpty(this.k0)) {
                return;
            }
            u32Var.addTextChangedListener(new v32(u32Var, (TextView) d, (byte) 0));
        }
    }

    public final void D0() {
        hm5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (arrayList.isEmpty() || b50.g(1, arrayList) != this) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e eVar = (e) obj;
            if (eVar instanceof j3g) {
                ((ActionBarLayout) parentLayout).c0(eVar, false);
            }
        }
        List fragmentStack = parentLayout.getFragmentStack();
        if (fragmentStack.size() >= 2 && (op1.n(2, fragmentStack) instanceof szf) && ((e) op1.n(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
            this.v0 = (szf) op1.n(2, fragmentStack);
        } else {
            szf szfVar = new szf();
            szfVar.setCurrentAccount(this.currentAccount);
            if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, szfVar)) {
                this.v0 = szfVar;
            }
        }
        finishFragment();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E0() {
        e61 e61Var = this.h0;
        if (!e61Var.h0 || e61Var.U) {
            return;
        }
        c F = c.F(this.currentAccount);
        long t0 = t0();
        long C = F.C();
        if (this.r || !WalletEngine2.isValidRecipientAddress(this.h) || t0 <= 0) {
            return;
        }
        long f = rd7.w1(this.currentAccount).r4.F0.f();
        if (t0 < f) {
            String n0 = this.o0 ? n0(f, r0()) : u0(f);
            this.I.setAmountText(n0);
            this.L.setSelection(n0.length());
            EditTextBoldCursor editTextBoldCursor = this.L;
            int i = -this.s0;
            this.s0 = i;
            pm.F3(i, editTextBoldCursor, null);
            return;
        }
        if (t0 > C) {
            yx0.H.a();
            x76 x76Var = this.U;
            int i2 = -this.s0;
            this.s0 = i2;
            pm.F3(i2, x76Var, null);
            return;
        }
        long j = this.i0;
        if (j >= 0 && t0 + j > C) {
            t0 -= j;
        }
        Object[] objArr = 0;
        this.M = false;
        EditTextBoldCursor editTextBoldCursor2 = this.L;
        if (editTextBoldCursor2 != null) {
            editTextBoldCursor2.removeCallbacks(this.N);
            this.fragmentView.requestFocus();
            pm.x1(this.L);
        }
        byte b = 1;
        this.h0.setLoading(true);
        this.u0 = null;
        if (this.f != null && TextUtils.isEmpty(this.n)) {
            this.t0 = true;
            F.u0(this.f, this.h, t0, this.k0, this.l0 ? v0() : null, null, null, new s2g(this, objArr == true ? 1 : 0), new s2g(this, b));
            return;
        }
        String str = this.k0;
        byte[] v0 = this.l0 ? v0() : null;
        boolean z = v0 != null;
        if (!F.Q()) {
            long j2 = t0;
            F.n(this.h, j2, str, v0, new ob7(this, str, z, F, j2));
            return;
        }
        TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
        wallettransaction.peer = c.i(this.f, this.h, this.n);
        wallettransaction.comment = str;
        wallettransaction.comment_encrypted = z;
        wallettransaction.date = getConnectionsManager().getCurrentTime();
        wallettransaction.fee = Math.max(0L, this.i0);
        wallettransaction.gasless = true;
        wallettransaction.amount = t0;
        pm.x1(this.L);
        szf.V0(getParentActivity(), getCurrentAccount(), wallettransaction, new t2g(this, F, t0, (byte) 0), new r2g(this, (byte) 3), v0(), null, getResourceProvider());
        pm.i3(new p2g(this, (byte) 2), 1000L);
    }

    public final void F0() {
        this.j0 = true;
    }

    public final void G0(float f) {
        this.b0 = f;
        this.X.setAlpha(f);
        this.X.setVisibility(f > 0.0f ? 0 : 8);
        ((LinearLayout.LayoutParams) this.X.getLayoutParams()).topMargin = Math.round(pm.M(4.0f) * f);
        this.X.requestLayout();
    }

    public final void I0(String str) {
        this.n = str;
        sja sjaVar = this.simpleActionBar;
        if (sjaVar != null) {
            sjaVar.setTitle(md6.M0(2131742339, null));
        }
    }

    public final void J0(boolean z) {
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) md6.M0(2131742427, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) md6.M0(2131742481, null));
            spannableStringBuilder.append((CharSequence) " >");
            jm2 jm2Var = new jm2(R.drawable.settings_arrow, 0);
            float O = pm.O(0.66f);
            jm2Var.r = 0.0f;
            jm2Var.s = O;
            spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new a41(this, (byte) 15), length, spannableStringBuilder.length(), 33);
            this.U.setText(spannableStringBuilder);
        }
        this.U.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setDuration(320L).setInterpolator(q33.h).start();
    }

    public final void K0() {
        M0();
        if (this.L == null || this.h0 == null) {
            return;
        }
        c F = c.F(this.currentAccount);
        long C = F.C();
        long t0 = t0();
        long f = rd7.w1(this.currentAccount).r4.F0.f();
        if (t0 > 0 && t0 < f) {
            String n0 = this.o0 ? n0(f, r0()) : u0(f);
            this.I.setAmountText(n0);
            this.L.setSelection(n0.length());
            EditTextBoldCursor editTextBoldCursor = this.L;
            int i = -this.s0;
            this.s0 = i;
            pm.F3(i, editTextBoldCursor, null);
            return;
        }
        boolean z = WalletEngine2.isValidRecipientAddress(this.h) && !this.r && t0 > 0 && t0 <= C;
        J0(!TextUtils.isEmpty(this.L.getText()) && t0 > C);
        long t02 = t0();
        DecimalFormat decimalFormat = this.q0;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.q0 = decimalFormat;
        }
        String format = t02 > 0 ? decimalFormat.format(BigDecimal.valueOf(t02, 9)) : "";
        this.h0.setLoading(this.r || this.t0);
        this.h0.i(TextUtils.isEmpty(format) ? md6.M0(2131742343, null) : md6.V(null, null, 2131742344, c.z(format)), true, true);
        this.h0.setEnabled(z);
        L0();
        N0();
        boolean z2 = this.o0;
        xo xoVar = this.R;
        if (!z2) {
            xoVar.setText(s0(F, t0));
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
        spannableStringBuilder.append((CharSequence) this.r0.format(BigDecimal.valueOf(t0).movePointLeft(9)));
        H0(spannableStringBuilder, length, spannableStringBuilder.length(), '.');
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) md6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
        xoVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.P));
    }

    public final void L0() {
        if (this.V != null) {
            c F = c.F(this.currentAccount);
            this.V.setText(md6.V(null, null, 2131742530, c.z(c.v(F.C(), false))));
            boolean z = this.a0;
            EditTextBoldCursor editTextBoldCursor = this.L;
            this.a0 = z | ((editTextBoldCursor == null || TextUtils.isEmpty(editTextBoldCursor.getText())) ? false : true);
            boolean z2 = (!F.Q() || c.b(F.A(), this.h)) && this.a0;
            if (z2) {
                long j = this.i0;
                fy0 fy0Var = this.X;
                if (j >= 0) {
                    fy0Var.setText(md6.V(null, null, 2131742415, c.y(j, false)));
                } else {
                    fy0Var.setText(md6.V(null, null, 2131742415, this.Y));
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
            this.c0.setInterpolator(q33.h);
            this.c0.addUpdateListener(new i1g(this, (byte) 3));
            this.c0.start();
        }
    }

    public final void M0() {
        if (this.H == null || this.S == null) {
            return;
        }
        final boolean z = t0() > 0 || this.T.getVisibility() == 0;
        if (z != this.p0) {
            this.p0 = z;
            this.H.setVisibility(0);
            this.S.setVisibility(0);
            final byte b = 0;
            ViewPropertyAnimator duration = this.H.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.8f).scaleY(z ? 1.0f : 0.8f).withEndAction(new Runnable(this) { // from class: u2g
                public final /* synthetic */ b3g b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    b3g b3gVar = this.b;
                    switch (b2) {
                        case 0:
                            b3gVar.H.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            b3gVar.S.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).start();
            final byte b2 = 1;
            this.S.animate().alpha(z ? 0.0f : 1.0f).scaleX(!z ? 1.0f : 0.8f).scaleY(z ? 0.8f : 1.0f).withEndAction(new Runnable(this) { // from class: u2g
                public final /* synthetic */ b3g b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    b3g b3gVar = this.b;
                    switch (b22) {
                        case 0:
                            b3gVar.H.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            b3gVar.S.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L).setInterpolator(q33Var).start();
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
        a3g a3gVar = this.I;
        float f4 = this.f0;
        a3gVar.e(f4, max, this.e0 == null && f4 == 1.0f);
        this.I.setTranslationY((((this.x.getHeight() / 2.0f) - this.I.getTop()) - (this.I.getHeight() / 2.0f)) * f2);
        this.R.setAlpha(this.g0);
        this.R.setTranslationY(pm.M(16.0f) * f3);
        this.y.setAlpha(this.g0);
        this.y.setTranslationY(pm.M(16.0f) * f3);
        this.d0.setAlpha(this.g0);
        for (int i = 0; i < this.d0.getChildCount(); i++) {
            this.d0.getChildAt(i).setTranslationY(pm.M(24.0f) * f3);
        }
    }

    public final void P0() {
        k2g k2gVar = this.w;
        if (k2gVar != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) k2gVar.getLayoutParams();
            int M = pm.M(5.0f) + a.getCurrentActionBarHeight() + getSimpleGlassTopInset();
            if (layoutParams.topMargin != M) {
                layoutParams.topMargin = M;
                this.w.setLayoutParams(layoutParams);
            }
        }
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
        zja a = this.simpleActionBar.E().a(1, R.drawable.ic_ab_other);
        a.setContentDescription(md6.M0(2131754834, null));
        final byte b2 = 2;
        a.e(2, R.drawable.msg_addbot, md6.M0(2131742481, null));
        byte b3 = 3;
        a.e(3, R.drawable.menu_comments, md6.M0(2131742550, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new d0f(this, (byte) 11));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        final byte b4 = 0;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        k2g k2gVar = new k2g(this.resourceProvider, context, new p2g(this, (byte) 5), new p2g(this, (byte) 6));
        this.w = k2gVar;
        frameLayout.addView(k2gVar, f2i.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        P0();
        k2g k2gVar2 = this.w;
        if (k2gVar2 != null) {
            k2gVar2.a(this.f, this.h);
        }
        h7 h7Var = new h7(this, context);
        this.x = h7Var;
        h7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, f2i.e(-1, -2, 17));
        a3g a3gVar = new a3g(0, getResourceProvider(), context);
        this.I = a3gVar;
        if (a3gVar.getDiamondView().f == null) {
            this.g0 = 1.0f;
            this.f0 = 1.0f;
        }
        this.x.addView(this.I, f2i.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.I.getEditText();
        this.L = editText;
        editText.setFilters(new InputFilter[]{new o32(this, b3)});
        this.L.setImeOptions(33554438);
        this.L.setOnEditorActionListener(new kef(this, b3));
        this.L.addTextChangedListener(new qcb(this, (byte) 10));
        long j = this.s;
        if (j > 0) {
            a3g a3gVar2 = this.I;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            a3gVar2.setAmountText((valueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : valueOf.stripTrailingZeros()).toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.L;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.P = new SpannableString("⇅");
        jm2 jm2Var = new jm2(R.drawable.wallet_currency_exchange, 0);
        jm2Var.x = 0.72f;
        SpannableString spannableString = this.P;
        spannableString.setSpan(jm2Var, 0, spannableString.length(), 33);
        this.Q = new SpannableString("G");
        jm2 jm2Var2 = new jm2(R.drawable.wallet_gram_small, 0);
        jm2Var2.d = false;
        SpannableString spannableString2 = this.Q;
        spannableString2.setSpan(jm2Var2, 0, spannableString2.length(), 33);
        xo xoVar = new xo(context, false, true, true, true, true);
        this.R = xoVar;
        xoVar.c.m(0.35f, 320L, 3.5f, q33.h);
        this.R.setScaleProperty(0.25f);
        this.R.setText(s0(c.F(this.currentAccount), 0L));
        xo xoVar2 = this.R;
        int i2 = eve.t6;
        bwe p = fwe.p(i, i2);
        fwe.m(xoVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.R.setTextSize(pm.M(14.0f));
        this.R.setTypeface(pm.r1("fonts/gram.ttf"));
        this.R.setGravity(17);
        this.R.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        this.R.setAllowCancel(true);
        int q1 = eve.q1(0.08f, getThemedColor(i2));
        xo xoVar3 = this.R;
        ShapeDrawable Z = eve.Z(pm.M(14.0f), q1);
        this.J = Z;
        xoVar3.setSizeableBackground(Z);
        this.x.addView(this.R, f2i.t(-2, 28, 49, 0, 8, 0, 0));
        bai.a(this.R);
        this.R.setOnClickListener(new View.OnClickListener(this) { // from class: o2g
            public final /* synthetic */ b3g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b2;
                b3g b3gVar = this.b;
                switch (b5) {
                    case 0:
                        b3gVar.B0();
                        break;
                    case 1:
                        b3gVar.E0();
                        break;
                    case 2:
                        BigDecimal r0 = b3gVar.r0();
                        if (b3gVar.o0 || r0.signum() > 0) {
                            long t0 = b3gVar.t0();
                            b3gVar.o0 = !b3gVar.o0;
                            b3gVar.N0();
                            String n0 = t0 <= 0 ? "" : b3gVar.o0 ? b3gVar.n0(t0, r0) : b3g.u0(t0);
                            b3gVar.I.setAmountText(n0);
                            b3gVar.L.setSelection(n0.length());
                            break;
                        }
                        break;
                    default:
                        b3gVar.x0();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, f2i.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.H = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.H, f2i.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.S;
        int i3 = eve.xi;
        fwe.X(textView2, i3, getResourceProvider());
        fwe.R(this.S, eve.X(eve.q1(0.1f, getThemedColor(i3)), eve.q1(0.25f, getThemedColor(i3)), 14, 14), fwe.K(0.1f, i3), fwe.K(0.25f, i3), getResourceProvider());
        this.S.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        this.S.setGravity(17);
        this.S.setTypeface(pm.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131742481, null));
        spannableStringBuilder.append((CharSequence) " >");
        jm2 jm2Var3 = new jm2(R.drawable.settings_arrow, 0);
        float O = pm.O(0.66f);
        jm2Var3.r = 0.0f;
        jm2Var3.s = O;
        spannableStringBuilder.setSpan(jm2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.S.setText(spannableStringBuilder);
        this.y.addView(this.S, f2i.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        bai.a(this.S);
        final byte b5 = 3;
        this.S.setOnClickListener(new View.OnClickListener(this) { // from class: o2g
            public final /* synthetic */ b3g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b5;
                b3g b3gVar = this.b;
                switch (b52) {
                    case 0:
                        b3gVar.B0();
                        break;
                    case 1:
                        b3gVar.E0();
                        break;
                    case 2:
                        BigDecimal r0 = b3gVar.r0();
                        if (b3gVar.o0 || r0.signum() > 0) {
                            long t0 = b3gVar.t0();
                            b3gVar.o0 = !b3gVar.o0;
                            b3gVar.N0();
                            String n0 = t0 <= 0 ? "" : b3gVar.o0 ? b3gVar.n0(t0, r0) : b3g.u0(t0);
                            b3gVar.I.setAmountText(n0);
                            b3gVar.L.setSelection(n0.length());
                            break;
                        }
                        break;
                    default:
                        b3gVar.x0();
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
        q47 q47Var = new q47(0, true, false, null);
        q47Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = q47Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, pm.O(0.5f)));
        int i4 = eve.Tl;
        paint.setColor(getThemedColor(i4));
        q47Var.w = Integer.valueOf(getThemedColor(i4));
        this.T.setPadding(pm.M(15.0f), pm.M(7.0f), pm.M(19.0f), pm.M(8.0f));
        this.T.setBackground(q47Var);
        this.K = q47Var;
        this.T.setTextSize(1, 14.0f);
        fwe.X(this.T, i2, getResourceProvider());
        this.T.setTypeface(pm.o());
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
        this.H.addView(this.T, f2i.t(-2, -2, 49, 32, 12, 32, 0));
        this.T.setOnClickListener(new View.OnClickListener(this) { // from class: o2g
            public final /* synthetic */ b3g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b4;
                b3g b3gVar = this.b;
                switch (b52) {
                    case 0:
                        b3gVar.B0();
                        break;
                    case 1:
                        b3gVar.E0();
                        break;
                    case 2:
                        BigDecimal r0 = b3gVar.r0();
                        if (b3gVar.o0 || r0.signum() > 0) {
                            long t0 = b3gVar.t0();
                            b3gVar.o0 = !b3gVar.o0;
                            b3gVar.N0();
                            String n0 = t0 <= 0 ? "" : b3gVar.o0 ? b3gVar.n0(t0, r0) : b3g.u0(t0);
                            b3gVar.I.setAmountText(n0);
                            b3gVar.L.setSelection(n0.length());
                            break;
                        }
                        break;
                    default:
                        b3gVar.x0();
                        break;
                }
            }
        });
        bai.b(this.T, 0.02f, 1.2f);
        M0();
        x76 x76Var = new x76(context, this.resourceProvider);
        this.U = x76Var;
        fwe.X(x76Var, eve.k7, getResourceProvider());
        fwe.G(this.U, i3, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setTypeface(pm.o());
        this.U.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
        J0(false);
        this.H.addView(this.U, f2i.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.d0.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f));
        this.d0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.V = textView4;
        fwe.X(textView4, i2, getResourceProvider());
        this.V.setTextSize(1, 14.0f);
        this.V.setGravity(17);
        this.d0.addView(this.V, f2i.t(-1, -2, 55, 16, 0, 16, 0));
        this.W = new SpannableString(">");
        jm2 jm2Var4 = new jm2(R.drawable.settings_arrow, 0);
        float M = pm.M(1.0f);
        jm2Var4.r = 0.0f;
        jm2Var4.s = M;
        SpannableString spannableString3 = this.W;
        spannableString3.setSpan(jm2Var4, 0, spannableString3.length(), 33);
        fy0 fy0Var = new fy0((byte) 11, context, this);
        this.X = fy0Var;
        fwe.X(fy0Var, i2, getResourceProvider());
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.X.setPadding(0, pm.M(4.0f), 0, pm.M(4.0f));
        this.X.setVisibility(8);
        this.d0.addView(this.X, f2i.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(md6.M0(2131748415, null));
        this.Y = spannableString4;
        spannableString4.setSpan(new hc6(pm.M(80.0f), this.X), 0, this.Y.length(), 33);
        e61 e61Var = new e61(getResourceProvider(), context, true);
        e61Var.setRoundRadius(24);
        this.h0 = e61Var;
        e61Var.setText(md6.M0(2131742343, null));
        this.h0.setEnabled(false);
        this.h0.setOnClickListener(new View.OnClickListener(this) { // from class: o2g
            public final /* synthetic */ b3g b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b;
                b3g b3gVar = this.b;
                switch (b52) {
                    case 0:
                        b3gVar.B0();
                        break;
                    case 1:
                        b3gVar.E0();
                        break;
                    case 2:
                        BigDecimal r0 = b3gVar.r0();
                        if (b3gVar.o0 || r0.signum() > 0) {
                            long t0 = b3gVar.t0();
                            b3gVar.o0 = !b3gVar.o0;
                            b3gVar.N0();
                            String n0 = t0 <= 0 ? "" : b3gVar.o0 ? b3gVar.n0(t0, r0) : b3g.u0(t0);
                            b3gVar.I.setAmountText(n0);
                            b3gVar.L.setSelection(n0.length());
                            break;
                        }
                        break;
                    default:
                        b3gVar.x0();
                        break;
                }
            }
        });
        this.d0.addView(this.h0, f2i.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.d0, f2i.e(-1, -2, 87));
        K0();
        O0();
        wh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        en0 l = n3h.l(i, 808661811, getResourceProvider());
        this.simpleActionBar.setButtonsGlassColorProvider(l);
        this.simpleActionBar.setMenuGlassColorProvider(l);
        baseSimpleGlass.p = new vh0(this, frameLayout, (byte) 11);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.i4) {
            L0();
            K0();
        }
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131742339, null);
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

    public final void l0() {
        try {
            ShapeDrawable shapeDrawable = this.J;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(eve.q1(0.08f, getThemedColor(eve.t6)));
                this.J.invalidateSelf();
                xo xoVar = this.R;
                if (xoVar != null) {
                    xoVar.invalidate();
                }
            }
            if (this.K != null) {
                int themedColor = getThemedColor(eve.Tl);
                this.K.c.setColor(themedColor);
                this.K.w = Integer.valueOf(themedColor);
                this.K.invalidateSelf();
                TextView textView = this.T;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void m0() {
        a3g a3gVar = this.I;
        if (a3gVar != null) {
            a3gVar.getDiamondView().l(null);
        }
        eoa eoaVar = this.e0;
        if (eoaVar != null) {
            eoaVar.d();
        }
        this.f0 = 1.0f;
        if (this.I != null) {
            O0();
        }
    }

    public final String n0(long j, BigDecimal bigDecimal) {
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        upb w0 = w0();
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
        a3g a3gVar;
        View view2;
        if (!z && this.x0 != null && (wallettransaction = this.u0) != null && wallettransaction.localMessageId != 0 && (a3gVar = this.I) != null) {
            x0g diamondView = a3gVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                m0g m0gVar = new m0g(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.I.getDiamondView(), this.x0, this.u0, runnable, null);
                this.y0 = m0gVar;
                return m0gVar.m;
            }
        }
        if (z || this.v0 == null || this.u0 == null || this.I == null || (view = this.fragmentView) == null || !(view.getParent() instanceof View) || getParentLayout() == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        n3g n3gVar = new n3g(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.I.getDiamondView(), this.v0, this.u0, runnable, null);
        this.w0 = n3gVar;
        return n3gVar.m;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.i4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.M = false;
        m0();
        m0g m0gVar = this.y0;
        if (m0gVar != null) {
            AnimatorSet animatorSet = m0gVar.m;
            if (!m0gVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    m0gVar.a(false);
                }
            }
            this.y0 = null;
        }
        n3g n3gVar = this.w0;
        if (n3gVar != null) {
            AnimatorSet animatorSet2 = n3gVar.m;
            if (!n3gVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    n3gVar.b();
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
        getNotificationCenter().n(this, jq7.i4);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.m0 = i4;
        P0();
        if (this.d0 != null) {
            int max = Math.max(0, this.n0 - this.m0);
            this.d0.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f) + this.m0);
            if (this.z0 != max) {
                this.d0.animate().cancel();
                this.d0.animate().translationY(-max).setDuration(320L).setInterpolator(q33.h).start();
                this.z0 = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mbg onInsetsInternal(View view, mbg mbgVar) {
        this.n0 = mbgVar.a.f(8).d;
        return super.onInsetsInternal(view, mbgVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        m0();
        this.M = false;
        EditTextBoldCursor editTextBoldCursor = this.L;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.N);
            this.fragmentView.requestFocus();
            pm.x1(this.L);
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
            l0();
            int themedColor = getThemedColor(eve.X5);
            LinearLayout linearLayout = this.d0;
            if (linearLayout == null || themedColor == this.A0 || !(linearLayout.getBackground() instanceof GradientDrawable)) {
                return;
            }
            this.A0 = themedColor;
            ((GradientDrawable) this.d0.getBackground()).setColors(new int[]{eve.q1(0.0f, themedColor), themedColor, themedColor});
        } catch (Exception e) {
            xc4.g(e, true);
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
        a3g a3gVar;
        super.onTransitionAnimationStart(z, z2);
        byte b = 1;
        if (z && !z2 && (a3gVar = this.I) != null && this.f0 < 1.0f) {
            a3gVar.getDiamondView().l(new p2g(this, b));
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

    public final BigDecimal r0() {
        c F = c.F(this.currentAccount);
        F.h.f();
        double h = F.h.h();
        double d = rd7.w1(this.currentAccount).r4.k.i;
        return (h <= 0.0d || d <= 0.0d || Double.isNaN(h) || Double.isInfinite(h) || Double.isNaN(d) || Double.isInfinite(d)) ? BigDecimal.ZERO : BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
    }

    public final SpannableStringBuilder s0(c cVar, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.s(j, false));
        int length2 = spannableStringBuilder.length();
        upb w0 = w0();
        H0(spannableStringBuilder, length, length2, (w0 == null || TextUtils.isEmpty(w0.decimalSeparator)) ? '.' : w0.decimalSeparator.charAt(0));
        return spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.P);
    }

    public final long t0() {
        EditTextBoldCursor editTextBoldCursor = this.L;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigDecimal C0 = C0(editTextBoldCursor.getText().toString());
        if (this.o0) {
            BigDecimal r0 = r0();
            if (r0.signum() <= 0) {
                return 0L;
            }
            C0 = C0.divide(r0, 9, RoundingMode.DOWN).setScale(2, RoundingMode.HALF_UP);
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
        qcd qcdVar = this.e;
        if (qcdVar == null || qcdVar.public_key == null) {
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

    public final upb w0() {
        y33 y33Var = c.F(this.currentAccount).h;
        iqd f = y33Var.f();
        if (f == null) {
            return null;
        }
        ArrayList<upb> arrayList = f.rates;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            upb upbVar = arrayList.get(i);
            i++;
            upb upbVar2 = upbVar;
            if (upbVar2 != null && TextUtils.equals(upbVar2.currency, y33Var.g())) {
                return upbVar2;
            }
        }
        return null;
    }

    public final void x0() {
        szf.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void y0(qcd qcdVar) {
        this.r = false;
        this.e = qcdVar;
        if (qcdVar != null && qcdVar.user_id != 0) {
            this.f = rd7.w1(this.currentAccount).b2(Long.valueOf(qcdVar.user_id));
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
        K0();
        k2g k2gVar = this.w;
        if (k2gVar != null) {
            k2gVar.a(this.f, this.h);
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
            d41.b0(this).g0(str, false);
            return;
        }
        if (!this.j0) {
            D0();
            return;
        }
        hm5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        long j = this.f.id;
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (arrayList.isEmpty() || b50.g(1, arrayList) != this) {
            return;
        }
        int size = arrayList.size() - 2;
        while (true) {
            if (size < 0) {
                break;
            }
            e eVar = (e) arrayList.get(size);
            if ((eVar instanceof ku1) && eVar.getCurrentAccount() == this.currentAccount) {
                ku1 ku1Var = (ku1) eVar;
                if (ku1Var.a() == j && ku1Var.k4 == 0) {
                    this.x0 = ku1Var;
                    for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                        ((ActionBarLayout) parentLayout).c0((e) arrayList.get(size2), false);
                    }
                }
            }
            size--;
        }
        if (this.x0 == null) {
            getNotificationCenter().k(jq7.u, Long.valueOf(j), Boolean.FALSE);
            ku1 ra = ku1.ra(j);
            ra.setCurrentAccount(this.currentAccount);
            if (!((ActionBarLayout) parentLayout).b(parentLayout.getFragmentStack().size() - 1, ra)) {
                finishFragment();
                return;
            }
            this.x0 = ra;
        }
        finishFragment();
    }

    public b3g(String str) {
        this(yhf.w0, str);
    }

    public b3g(w8d w8dVar) {
        this.s = 0L;
        byte b = 0;
        this.N = new p2g(this, b);
        this.O = new q2g(this, b);
        this.i0 = -1L;
        this.l0 = true;
        this.s0 = 6;
        this.f = w8dVar;
        this.h = null;
        this.r = true;
        c.F(this.currentAccount).p0(w8dVar, new r2g(this, (byte) 2));
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
    }
}
