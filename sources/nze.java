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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class nze extends mce implements m28 {
    public int A0;
    public LinearLayout H;
    public mze I;
    public ShapeDrawable J;
    public hg7 K;
    public EditTextBoldCursor L;
    public boolean M;
    public final Runnable N;
    public final ViewTreeObserver.OnWindowFocusChangeListener O;
    public SpannableString P;
    public SpannableString Q;
    public ip R;
    public TextView S;
    public TextView T;
    public nj6 U;
    public TextView V;
    public SpannableString W;
    public vz0 X;
    public SpannableString Y;
    public boolean Z;
    public boolean a0;
    public float b0;
    public ValueAnimator c0;
    public LinearLayout d0;
    public TL_wallet.walletUserAddress e;
    public a8b e0;
    public TLRPC.User f;
    public float f0;
    public float g0;
    public String h;
    public y71 h0;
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
    public bwe v0;
    public vye w;
    public zze w0;
    public h7 x;
    public qx1 x0;
    public FrameLayout y;
    public vwe y0;
    public int z0;

    public nze(int i, String str) {
        this.s = 0L;
        byte b = 0;
        this.N = new aze(this, b);
        this.O = new bze(this, b);
        this.i0 = -1L;
        this.l0 = true;
        this.s0 = 6;
        setCurrentAccount(i);
        this.f = null;
        this.h = str;
        A0();
        this.r = true;
        c.F(this.currentAccount).p0(new cze(this, b), str);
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

    public static int q0(BigDecimal bigDecimal) {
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
                F.n(this.h, 0L, this.k0, this.l0 ? v0() : null, new cze(this, (byte) 1));
            }
        }
    }

    public final void B0() {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            boolean z = this.n0 - this.m0 > an.M(20.0f);
            AlertDialog$Builder jfVar = z ? new jf(0, getResourceProvider(), parentActivity) : new AlertDialog$Builder(0, getResourceProvider(), parentActivity);
            String M0 = oo6.M0(2131742649, null);
            df dfVar = jfVar.a;
            dfVar.V = M0;
            j72 j72Var = new j72(this, parentActivity);
            j72Var.setTextSize(1, 18.0f);
            hrd.X(j72Var, fqd.d5, getResourceProvider());
            hrd.D(j72Var, fqd.n5, getResourceProvider());
            j72Var.setHint(oo6.M0(2131742612, null));
            j72Var.setText(this.k0);
            j72Var.setSelection(j72Var.length());
            j72Var.setInputType(147457);
            byte b = 5;
            j72Var.setMaxLines(5);
            j72Var.setImeOptions(6);
            hrd.F(j72Var, fqd.e6, fqd.f6, fqd.j7, getResourceProvider());
            j72Var.setBackground(null);
            j72Var.setPadding(0, an.M(10.0f), an.M(48.0f), an.M(10.0f));
            zk2 zk2Var = new zk2(1, getResourceProvider(), parentActivity);
            int i = fqd.c6;
            f3a d0 = fqd.d0(fqd.u0(i, this.resourceProvider), 7, an.M(12.0f));
            drd M = hrd.M(i);
            bqd bqdVar = this.resourceProvider;
            zk2Var.setBackground(d0);
            hrd.j(zk2Var, d0, null, M, bqdVar);
            zk2Var.e(oo6.M0(2131742519, null), "", !this.l0 || v0() == null, false, false);
            zk2Var.setMultiline(true);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zk2Var.getCheckBoxView().getLayoutParams();
            layoutParams.topMargin = 0;
            layoutParams.gravity = (oo6.a0 ? 5 : 3) | 16;
            zk2Var.getCheckBoxView().setLayoutParams(layoutParams);
            zk2Var.setPadding(oo6.a0 ? an.M(4.0f) : 0, an.M(12.0f), oo6.a0 ? 0 : an.M(4.0f), an.M(12.0f));
            zk2Var.setEnabled(v0() != null);
            zk2Var.setOnClickListener(new mf(zk2Var, b));
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.addView(j72Var, hyg.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
            linearLayout.addView(zk2Var, hyg.t(-1, -2, 83, 8, 0, 8, 0));
            dfVar.K = (byte) 6;
            jfVar.n(linearLayout);
            dfVar.a = an.M(292.0f);
            byte b2 = 24;
            jfVar.g(oo6.M0(2131752532, null), new mvd(b2));
            jfVar.j(oo6.M0(2131754479, null), new ek8(this, j72Var, zk2Var, b2));
            dfVar.setOnShowListener(new ci(j72Var, b));
            dfVar.setOnDismissListener(new aq8(this, (byte) 19));
            if (z) {
                dfVar.r(250L);
            } else {
                dfVar.show();
            }
            dfVar.n0 = false;
            View d = dfVar.d(-1);
            if (!(d instanceof TextView) || TextUtils.isEmpty(this.k0)) {
                return;
            }
            j72Var.addTextChangedListener(new k72(j72Var, (TextView) d, (byte) 0));
        }
    }

    public final void D0() {
        ww5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (arrayList.isEmpty() || w50.g(1, arrayList) != this) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e eVar = (e) obj;
            if (eVar instanceof vze) {
                ((ActionBarLayout) parentLayout).c0(eVar, false);
            }
        }
        List fragmentStack = parentLayout.getFragmentStack();
        if (fragmentStack.size() >= 2 && (wr1.n(2, fragmentStack) instanceof bwe) && ((e) wr1.n(2, fragmentStack)).getCurrentAccount() == this.currentAccount) {
            this.v0 = (bwe) wr1.n(2, fragmentStack);
        } else {
            bwe bweVar = new bwe();
            bweVar.setCurrentAccount(this.currentAccount);
            if (((ActionBarLayout) parentLayout).b(fragmentStack.size() - 1, bweVar)) {
                this.v0 = bweVar;
            }
        }
        finishFragment();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E0() {
        y71 y71Var = this.h0;
        if (!y71Var.h0 || y71Var.U) {
            return;
        }
        c F = c.F(this.currentAccount);
        long t0 = t0();
        long C = F.C();
        if (this.r || !WalletEngine2.isValidRecipientAddress(this.h) || t0 <= 0) {
            return;
        }
        long f = wp7.w1(this.currentAccount).r4.E0.f();
        if (t0 < f) {
            String p0 = this.o0 ? p0(f, r0()) : u0(f);
            this.I.setAmountText(p0);
            this.L.setSelection(p0.length());
            EditTextBoldCursor editTextBoldCursor = this.L;
            int i = -this.s0;
            this.s0 = i;
            an.F3(i, editTextBoldCursor, null);
            return;
        }
        if (t0 > C) {
            oz0.H.a();
            nj6 nj6Var = this.U;
            int i2 = -this.s0;
            this.s0 = i2;
            an.F3(i2, nj6Var, null);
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
            an.x1(this.L);
        }
        byte b = 1;
        this.h0.setLoading(true);
        this.u0 = null;
        if (this.f != null && TextUtils.isEmpty(this.n)) {
            this.t0 = true;
            F.u0(this.f, this.h, t0, this.k0, this.l0 ? v0() : null, null, null, new dze(this, objArr == true ? 1 : 0), new dze(this, b));
            return;
        }
        String str = this.k0;
        byte[] v0 = this.l0 ? v0() : null;
        boolean z = v0 != null;
        if (!F.Q()) {
            long j2 = t0;
            F.n(this.h, j2, str, v0, new vn7(this, str, z, F, j2));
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
        an.x1(this.L);
        bwe.V0(getParentActivity(), getCurrentAccount(), wallettransaction, new eze(this, F, t0, (byte) 0), new cze(this, (byte) 3), v0(), null, getResourceProvider());
        an.i3(new aze(this, (byte) 2), 1000L);
    }

    public final void F0() {
        this.j0 = true;
    }

    public final void G0(float f) {
        this.b0 = f;
        this.X.setAlpha(f);
        this.X.setVisibility(f > 0.0f ? 0 : 8);
        ((LinearLayout.LayoutParams) this.X.getLayoutParams()).topMargin = Math.round(an.M(4.0f) * f);
        this.X.requestLayout();
    }

    public final void I0(String str) {
        this.n = str;
        o3b o3bVar = this.simpleActionBar;
        if (o3bVar != null) {
            o3bVar.setTitle(oo6.M0(2131742438, null));
        }
    }

    public final void J0(boolean z) {
        if (z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) oo6.M0(2131742526, null));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) oo6.M0(2131742580, null));
            spannableStringBuilder.append((CharSequence) " >");
            gr2 gr2Var = new gr2(R.drawable.settings_arrow, 0);
            float O = an.O(0.66f);
            gr2Var.r = 0.0f;
            gr2Var.s = O;
            spannableStringBuilder.setSpan(gr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new t51(this, (byte) 12), length, spannableStringBuilder.length(), 33);
            this.U.setText(spannableStringBuilder);
        }
        this.U.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setDuration(320L).setInterpolator(c93.h).start();
    }

    public final void K0() {
        M0();
        if (this.L == null || this.h0 == null) {
            return;
        }
        c F = c.F(this.currentAccount);
        long C = F.C();
        long t0 = t0();
        long f = wp7.w1(this.currentAccount).r4.E0.f();
        if (t0 > 0 && t0 < f) {
            String p0 = this.o0 ? p0(f, r0()) : u0(f);
            this.I.setAmountText(p0);
            this.L.setSelection(p0.length());
            EditTextBoldCursor editTextBoldCursor = this.L;
            int i = -this.s0;
            this.s0 = i;
            an.F3(i, editTextBoldCursor, null);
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
        this.h0.i(TextUtils.isEmpty(format) ? oo6.M0(2131742442, null) : oo6.V(null, null, 2131742443, c.z(format)), true, true);
        this.h0.setEnabled(z);
        L0();
        N0();
        boolean z2 = this.o0;
        ip ipVar = this.R;
        if (!z2) {
            ipVar.setText(s0(F, t0));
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
        spannableStringBuilder.append((CharSequence) oo6.M0(2131749175, null));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85714287f), length2, spannableStringBuilder.length(), 33);
        ipVar.setText(spannableStringBuilder.append((CharSequence) " ").append((CharSequence) this.P));
    }

    public final void L0() {
        if (this.V != null) {
            c F = c.F(this.currentAccount);
            this.V.setText(oo6.V(null, null, 2131742629, c.z(c.v(F.C(), false))));
            boolean z = this.a0;
            EditTextBoldCursor editTextBoldCursor = this.L;
            this.a0 = z | ((editTextBoldCursor == null || TextUtils.isEmpty(editTextBoldCursor.getText())) ? false : true);
            boolean z2 = (!F.Q() || c.b(F.A(), this.h)) && this.a0;
            if (z2) {
                long j = this.i0;
                vz0 vz0Var = this.X;
                if (j >= 0) {
                    vz0Var.setText(oo6.V(null, null, 2131742514, c.y(j, false)));
                } else {
                    vz0Var.setText(oo6.V(null, null, 2131742514, this.Y));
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
            this.c0.setInterpolator(c93.h);
            this.c0.addUpdateListener(new rxe(this, (byte) 3));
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
            ViewPropertyAnimator duration = this.H.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.8f).scaleY(z ? 1.0f : 0.8f).withEndAction(new Runnable(this) { // from class: fze
                public final /* synthetic */ nze b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    nze nzeVar = this.b;
                    switch (b2) {
                        case 0:
                            nzeVar.H.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            nzeVar.S.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L);
            c93 c93Var = c93.h;
            duration.setInterpolator(c93Var).start();
            final byte b2 = 1;
            this.S.animate().alpha(z ? 0.0f : 1.0f).scaleX(!z ? 1.0f : 0.8f).scaleY(z ? 0.8f : 1.0f).withEndAction(new Runnable(this) { // from class: fze
                public final /* synthetic */ nze b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    nze nzeVar = this.b;
                    switch (b22) {
                        case 0:
                            nzeVar.H.setVisibility(z2 ? 0 : 4);
                            break;
                        default:
                            nzeVar.S.setVisibility(z2 ? 4 : 0);
                            break;
                    }
                }
            }).setDuration(320L).setInterpolator(c93Var).start();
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
        mze mzeVar = this.I;
        float f4 = this.f0;
        mzeVar.e(f4, max, this.e0 == null && f4 == 1.0f);
        this.I.setTranslationY((((this.x.getHeight() / 2.0f) - this.I.getTop()) - (this.I.getHeight() / 2.0f)) * f2);
        this.R.setAlpha(this.g0);
        this.R.setTranslationY(an.M(16.0f) * f3);
        this.y.setAlpha(this.g0);
        this.y.setTranslationY(an.M(16.0f) * f3);
        this.d0.setAlpha(this.g0);
        for (int i = 0; i < this.d0.getChildCount(); i++) {
            this.d0.getChildAt(i).setTranslationY(an.M(24.0f) * f3);
        }
    }

    public final void P0() {
        vye vyeVar = this.w;
        if (vyeVar != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vyeVar.getLayoutParams();
            int M = an.M(5.0f) + a.getCurrentActionBarHeight() + getSimpleGlassTopInset();
            if (layoutParams.topMargin != M) {
                layoutParams.topMargin = M;
                this.w.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // mce, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.fragmentView = createView;
        final byte b = 1;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = fqd.X5;
        hrd.h(i, getResourceProvider(), view);
        v3b a = this.simpleActionBar.E().a(1, R.drawable.ic_ab_other);
        a.setContentDescription(oo6.M0(2131754834, null));
        final byte b2 = 2;
        a.e(2, R.drawable.msg_addbot, oo6.M0(2131742580, null));
        byte b3 = 3;
        a.e(3, R.drawable.menu_comments, oo6.M0(2131742649, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t39(this, (byte) 29));
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        final byte b4 = 0;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        vye vyeVar = new vye(this.resourceProvider, context, new aze(this, (byte) 5), new aze(this, (byte) 6));
        this.w = vyeVar;
        frameLayout.addView(vyeVar, hyg.d(-2, 64.0f, 49, 16.0f, 5.0f, 16.0f, 0.0f));
        P0();
        vye vyeVar2 = this.w;
        if (vyeVar2 != null) {
            vyeVar2.a(this.h, this.f);
        }
        h7 h7Var = new h7(this, context);
        this.x = h7Var;
        h7Var.setOrientation(1);
        this.x.setClipChildren(false);
        this.x.setClipToPadding(false);
        frameLayout.addView(this.x, hyg.e(-1, -2, 17));
        mze mzeVar = new mze(0, getResourceProvider(), context);
        this.I = mzeVar;
        if (mzeVar.getDiamondView().f == null) {
            this.g0 = 1.0f;
            this.f0 = 1.0f;
        }
        this.x.addView(this.I, hyg.t(-1, 64, 49, 16, 0, 16, 0));
        EditTextBoldCursor editText = this.I.getEditText();
        this.L = editText;
        editText.setFilters(new InputFilter[]{new c72(this, b3)});
        this.L.setImeOptions(33554438);
        this.L.setOnEditorActionListener(new jae(this, b3));
        this.L.addTextChangedListener(new hze(this, b4));
        long j = this.s;
        if (j > 0) {
            mze mzeVar2 = this.I;
            BigDecimal valueOf = BigDecimal.valueOf(j, 9);
            mzeVar2.setAmountText((valueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : valueOf.stripTrailingZeros()).toPlainString());
            EditTextBoldCursor editTextBoldCursor = this.L;
            editTextBoldCursor.setSelection(editTextBoldCursor.length());
        }
        this.P = new SpannableString("⇅");
        gr2 gr2Var = new gr2(R.drawable.wallet_currency_exchange, 0);
        gr2Var.x = 0.72f;
        SpannableString spannableString = this.P;
        spannableString.setSpan(gr2Var, 0, spannableString.length(), 33);
        this.Q = new SpannableString("G");
        gr2 gr2Var2 = new gr2(R.drawable.wallet_gram_small, 0);
        gr2Var2.d = false;
        SpannableString spannableString2 = this.Q;
        spannableString2.setSpan(gr2Var2, 0, spannableString2.length(), 33);
        ip ipVar = new ip(context, false, true, true, true, true);
        this.R = ipVar;
        ipVar.c.m(0.35f, 320L, 3.5f, c93.h);
        this.R.setScaleProperty(0.25f);
        this.R.setText(s0(c.F(this.currentAccount), 0L));
        ip ipVar2 = this.R;
        int i2 = fqd.t6;
        drd p = hrd.p(i, i2);
        hrd.m(ipVar2, p.a, p.b, 4, 0.0f, getResourceProvider());
        this.R.setTextSize(an.M(14.0f));
        this.R.setTypeface(an.r1("fonts/gram.ttf"));
        this.R.setGravity(17);
        this.R.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        this.R.setAllowCancel(true);
        int q1 = fqd.q1(0.08f, getThemedColor(i2));
        ip ipVar3 = this.R;
        ShapeDrawable Z = fqd.Z(an.M(14.0f), q1);
        this.J = Z;
        ipVar3.setSizeableBackground(Z);
        this.x.addView(this.R, hyg.t(-2, 28, 49, 0, 8, 0, 0));
        y4h.a(this.R);
        this.R.setOnClickListener(new View.OnClickListener(this) { // from class: zye
            public final /* synthetic */ nze b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b2;
                nze nzeVar = this.b;
                switch (b5) {
                    case 0:
                        nzeVar.B0();
                        break;
                    case 1:
                        nzeVar.E0();
                        break;
                    case 2:
                        BigDecimal r0 = nzeVar.r0();
                        if (nzeVar.o0 || r0.signum() > 0) {
                            long t0 = nzeVar.t0();
                            nzeVar.o0 = !nzeVar.o0;
                            nzeVar.N0();
                            String p0 = t0 <= 0 ? "" : nzeVar.o0 ? nzeVar.p0(t0, r0) : nze.u0(t0);
                            nzeVar.I.setAmountText(p0);
                            nzeVar.L.setSelection(p0.length());
                            break;
                        }
                        break;
                    default:
                        nzeVar.x0();
                        break;
                }
            }
        });
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        this.x.addView(frameLayout2, hyg.r(-2, -2, 49));
        LinearLayout linearLayout = new LinearLayout(context);
        this.H = linearLayout;
        linearLayout.setOrientation(1);
        this.y.addView(this.H, hyg.e(-2, -2, 49));
        TextView textView = new TextView(context);
        this.S = textView;
        textView.setTextSize(1, 14.0f);
        TextView textView2 = this.S;
        int i3 = fqd.xi;
        hrd.X(textView2, i3, getResourceProvider());
        hrd.R(this.S, fqd.X(fqd.q1(0.1f, getThemedColor(i3)), fqd.q1(0.25f, getThemedColor(i3)), 14, 14), hrd.K(0.1f, i3), hrd.K(0.25f, i3), getResourceProvider());
        this.S.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        this.S.setGravity(17);
        this.S.setTypeface(an.o());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131742580, null));
        spannableStringBuilder.append((CharSequence) " >");
        gr2 gr2Var3 = new gr2(R.drawable.settings_arrow, 0);
        float O = an.O(0.66f);
        gr2Var3.r = 0.0f;
        gr2Var3.s = O;
        spannableStringBuilder.setSpan(gr2Var3, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        this.S.setText(spannableStringBuilder);
        this.y.addView(this.S, hyg.d(-2, 28.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        y4h.a(this.S);
        final byte b5 = 3;
        this.S.setOnClickListener(new View.OnClickListener(this) { // from class: zye
            public final /* synthetic */ nze b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b5;
                nze nzeVar = this.b;
                switch (b52) {
                    case 0:
                        nzeVar.B0();
                        break;
                    case 1:
                        nzeVar.E0();
                        break;
                    case 2:
                        BigDecimal r0 = nzeVar.r0();
                        if (nzeVar.o0 || r0.signum() > 0) {
                            long t0 = nzeVar.t0();
                            nzeVar.o0 = !nzeVar.o0;
                            nzeVar.N0();
                            String p0 = t0 <= 0 ? "" : nzeVar.o0 ? nzeVar.p0(t0, r0) : nze.u0(t0);
                            nzeVar.I.setAmountText(p0);
                            nzeVar.L.setSelection(p0.length());
                            break;
                        }
                        break;
                    default:
                        nzeVar.x0();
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
        hg7 hg7Var = new hg7(0, true, false, null);
        hg7Var.x = false;
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = hg7Var.c;
        paint.setStyle(style);
        paint.setStrokeWidth(Math.max(1.0f, an.O(0.5f)));
        int i4 = fqd.Tl;
        paint.setColor(getThemedColor(i4));
        hg7Var.w = Integer.valueOf(getThemedColor(i4));
        this.T.setPadding(an.M(15.0f), an.M(7.0f), an.M(19.0f), an.M(8.0f));
        this.T.setBackground(hg7Var);
        this.K = hg7Var;
        this.T.setTextSize(1, 14.0f);
        hrd.X(this.T, i2, getResourceProvider());
        this.T.setTypeface(an.o());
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
        this.H.addView(this.T, hyg.t(-2, -2, 49, 32, 12, 32, 0));
        this.T.setOnClickListener(new View.OnClickListener(this) { // from class: zye
            public final /* synthetic */ nze b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b4;
                nze nzeVar = this.b;
                switch (b52) {
                    case 0:
                        nzeVar.B0();
                        break;
                    case 1:
                        nzeVar.E0();
                        break;
                    case 2:
                        BigDecimal r0 = nzeVar.r0();
                        if (nzeVar.o0 || r0.signum() > 0) {
                            long t0 = nzeVar.t0();
                            nzeVar.o0 = !nzeVar.o0;
                            nzeVar.N0();
                            String p0 = t0 <= 0 ? "" : nzeVar.o0 ? nzeVar.p0(t0, r0) : nze.u0(t0);
                            nzeVar.I.setAmountText(p0);
                            nzeVar.L.setSelection(p0.length());
                            break;
                        }
                        break;
                    default:
                        nzeVar.x0();
                        break;
                }
            }
        });
        y4h.b(this.T, 0.02f, 1.2f);
        M0();
        nj6 nj6Var = new nj6(context, this.resourceProvider);
        this.U = nj6Var;
        hrd.X(nj6Var, fqd.k7, getResourceProvider());
        hrd.G(this.U, i3, getResourceProvider());
        this.U.setTextSize(1, 14.0f);
        this.U.setGravity(17);
        this.U.setTypeface(an.o());
        this.U.setPadding(an.M(10.0f), 0, an.M(10.0f), 0);
        J0(false);
        this.H.addView(this.U, hyg.t(-2, -2, 49, 0, 10, 0, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d0 = linearLayout2;
        linearLayout2.setOrientation(1);
        this.d0.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(12.0f));
        this.d0.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.q1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView4 = new TextView(context);
        this.V = textView4;
        hrd.X(textView4, i2, getResourceProvider());
        this.V.setTextSize(1, 14.0f);
        this.V.setGravity(17);
        this.d0.addView(this.V, hyg.t(-1, -2, 55, 16, 0, 16, 0));
        this.W = new SpannableString(">");
        gr2 gr2Var4 = new gr2(R.drawable.settings_arrow, 0);
        float M = an.M(1.0f);
        gr2Var4.r = 0.0f;
        gr2Var4.s = M;
        SpannableString spannableString3 = this.W;
        spannableString3.setSpan(gr2Var4, 0, spannableString3.length(), 33);
        byte b6 = 11;
        vz0 vz0Var = new vz0(b6, context, this);
        this.X = vz0Var;
        hrd.X(vz0Var, i2, getResourceProvider());
        this.X.setTextSize(1, 14.0f);
        this.X.setGravity(17);
        this.X.setPadding(0, an.M(4.0f), 0, an.M(4.0f));
        this.X.setVisibility(8);
        this.d0.addView(this.X, hyg.t(-1, -2, 55, 16, 0, 16, 0));
        SpannableString spannableString4 = new SpannableString(oo6.M0(2131748418, null));
        this.Y = spannableString4;
        spannableString4.setSpan(new xn6(an.M(80.0f), this.X), 0, this.Y.length(), 33);
        y71 y71Var = new y71(getResourceProvider(), context, true);
        y71Var.setRoundRadius(24);
        this.h0 = y71Var;
        y71Var.setText(oo6.M0(2131742442, null));
        this.h0.setEnabled(false);
        this.h0.setOnClickListener(new View.OnClickListener(this) { // from class: zye
            public final /* synthetic */ nze b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b;
                nze nzeVar = this.b;
                switch (b52) {
                    case 0:
                        nzeVar.B0();
                        break;
                    case 1:
                        nzeVar.E0();
                        break;
                    case 2:
                        BigDecimal r0 = nzeVar.r0();
                        if (nzeVar.o0 || r0.signum() > 0) {
                            long t0 = nzeVar.t0();
                            nzeVar.o0 = !nzeVar.o0;
                            nzeVar.N0();
                            String p0 = t0 <= 0 ? "" : nzeVar.o0 ? nzeVar.p0(t0, r0) : nze.u0(t0);
                            nzeVar.I.setAmountText(p0);
                            nzeVar.L.setSelection(p0.length());
                            break;
                        }
                        break;
                    default:
                        nzeVar.x0();
                        break;
                }
            }
        });
        this.d0.addView(this.h0, hyg.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.d0, hyg.e(-1, -2, 87));
        K0();
        O0();
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(frameLayout, this.simpleActionBar, getResourceProvider());
        jo0 l = d0g.l(i, 808661811, getResourceProvider());
        this.simpleActionBar.setButtonsGlassColorProvider(l);
        this.simpleActionBar.setMenuGlassColorProvider(l);
        baseSimpleGlass.p = new vi0(this, frameLayout, b6);
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.i4) {
            L0();
            K0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getSimpleGlassBackgroundColorKey() {
        return fqd.X5;
    }

    @Override // mce
    public final CharSequence i0() {
        return oo6.M0(2131742438, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mce
    public final boolean k0(zae zaeVar, View view) {
        return false;
    }

    public final void n0() {
        try {
            ShapeDrawable shapeDrawable = this.J;
            if (shapeDrawable != null) {
                shapeDrawable.getPaint().setColor(fqd.q1(0.08f, getThemedColor(fqd.t6)));
                this.J.invalidateSelf();
                ip ipVar = this.R;
                if (ipVar != null) {
                    ipVar.invalidate();
                }
            }
            if (this.K != null) {
                int themedColor = getThemedColor(fqd.Tl);
                this.K.c.setColor(themedColor);
                this.K.w = Integer.valueOf(themedColor);
                this.K.invalidateSelf();
                TextView textView = this.T;
                if (textView != null) {
                    textView.invalidate();
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void o0() {
        mze mzeVar = this.I;
        if (mzeVar != null) {
            mzeVar.getDiamondView().l(null);
        }
        a8b a8bVar = this.e0;
        if (a8bVar != null) {
            a8bVar.d();
        }
        this.f0 = 1.0f;
        if (this.I != null) {
            O0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        View view;
        TL_wallet.walletTransaction wallettransaction;
        mze mzeVar;
        View view2;
        if (!z && this.x0 != null && (wallettransaction = this.u0) != null && wallettransaction.localMessageId != 0 && (mzeVar = this.I) != null) {
            gxe diamondView = mzeVar.getDiamondView();
            if (diamondView.f != null && diamondView.isShown() && diamondView.getAlpha() > 0.01f && (view2 = this.fragmentView) != null && (view2.getParent() instanceof View) && getParentLayout() != null) {
                vwe vweVar = new vwe(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.I.getDiamondView(), this.x0, this.u0, runnable, null);
                this.y0 = vweVar;
                return vweVar.m;
            }
        }
        if (z || this.v0 == null || this.u0 == null || this.I == null || (view = this.fragmentView) == null || !(view.getParent() instanceof View) || getParentLayout() == null) {
            return super.onCustomTransitionAnimation(z, runnable);
        }
        zze zzeVar = new zze(getParentLayout().getView(), (View) this.fragmentView.getParent(), this.I.getDiamondView(), this.v0, this.u0, runnable, null);
        this.w0 = zzeVar;
        return zzeVar.m;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, q28.i4);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.M = false;
        o0();
        vwe vweVar = this.y0;
        if (vweVar != null) {
            AnimatorSet animatorSet = vweVar.m;
            if (!vweVar.v) {
                if (animatorSet.isStarted()) {
                    animatorSet.cancel();
                } else {
                    vweVar.a(false);
                }
            }
            this.y0 = null;
        }
        zze zzeVar = this.w0;
        if (zzeVar != null) {
            AnimatorSet animatorSet2 = zzeVar.m;
            if (!zzeVar.s) {
                if (animatorSet2.isStarted()) {
                    animatorSet2.cancel();
                } else {
                    zzeVar.b();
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
        getNotificationCenter().n(this, q28.i4);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.m0 = i4;
        P0();
        if (this.d0 != null) {
            int max = Math.max(0, this.n0 - this.m0);
            this.d0.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(12.0f) + this.m0);
            if (this.z0 != max) {
                this.d0.animate().cancel();
                this.d0.animate().translationY(-max).setDuration(320L).setInterpolator(c93.h).start();
                this.z0 = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h8f onInsetsInternal(View view, h8f h8fVar) {
        this.n0 = h8fVar.a.f(8).d;
        return super.onInsetsInternal(view, h8fVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        o0();
        this.M = false;
        EditTextBoldCursor editTextBoldCursor = this.L;
        if (editTextBoldCursor != null) {
            editTextBoldCursor.removeCallbacks(this.N);
            this.fragmentView.requestFocus();
            an.x1(this.L);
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
            n0();
            int themedColor = getThemedColor(fqd.X5);
            LinearLayout linearLayout = this.d0;
            if (linearLayout == null || themedColor == this.A0 || !(linearLayout.getBackground() instanceof GradientDrawable)) {
                return;
            }
            this.A0 = themedColor;
            ((GradientDrawable) this.d0.getBackground()).setColors(new int[]{fqd.q1(0.0f, themedColor), themedColor, themedColor});
        } catch (Exception e) {
            lk4.g(e, true);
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
        mze mzeVar;
        super.onTransitionAnimationStart(z, z2);
        byte b = 1;
        if (z && !z2 && (mzeVar = this.I) != null && this.f0 < 1.0f) {
            mzeVar.getDiamondView().l(new aze(this, b));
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

    public final String p0(long j, BigDecimal bigDecimal) {
        BigDecimal movePointLeft = BigDecimal.valueOf(j).multiply(bigDecimal).movePointLeft(9);
        TL_wallet.currencyRate w0 = w0();
        int max = Math.max(0, Math.min(w0 != null ? w0.exp : TextUtils.equals(c.F(this.currentAccount).h.g(), "USD") ? 2 : 0, 20));
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        BigDecimal scale = movePointLeft.setScale(max, roundingMode);
        if (scale.signum() == 0 && movePointLeft.signum() != 0) {
            scale = movePointLeft.setScale(Math.min(20, Math.max(max, movePointLeft.scale())), roundingMode);
        }
        int q0 = q0(bigDecimal);
        if (scale.scale() > q0) {
            scale = scale.setScale(q0, RoundingMode.DOWN);
        }
        BigDecimal multiply = BigDecimal.valueOf(Long.MAX_VALUE, 9).multiply(bigDecimal);
        if (scale.compareTo(multiply) > 0) {
            scale = multiply.setScale(scale.scale(), RoundingMode.DOWN);
        }
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public final BigDecimal r0() {
        c F = c.F(this.currentAccount);
        F.h.f();
        double h = F.h.h();
        double d = wp7.w1(this.currentAccount).r4.k.i;
        return (h <= 0.0d || d <= 0.0d || Double.isNaN(h) || Double.isInfinite(h) || Double.isNaN(d) || Double.isInfinite(d)) ? BigDecimal.ZERO : BigDecimal.valueOf(h).multiply(BigDecimal.valueOf(d));
    }

    public final SpannableStringBuilder s0(c cVar, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("≈ ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append(cVar.s(j, false));
        int length2 = spannableStringBuilder.length();
        TL_wallet.currencyRate w0 = w0();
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
        k93 k93Var = c.F(this.currentAccount).h;
        umc f = k93Var.f();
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
            if (currencyrate2 != null && TextUtils.equals(currencyrate2.currency, k93Var.g())) {
                return currencyrate2;
            }
        }
        return null;
    }

    public final void x0() {
        bwe.Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void y0(TL_wallet.walletUserAddress walletuseraddress) {
        this.r = false;
        this.e = walletuseraddress;
        if (walletuseraddress != null && walletuseraddress.user_id != 0) {
            this.f = wp7.w1(this.currentAccount).b2(Long.valueOf(walletuseraddress.user_id));
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
        K0();
        vye vyeVar = this.w;
        if (vyeVar != null) {
            vyeVar.a(this.h, this.f);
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
            w51.b0(this).f0(str, false);
            return;
        }
        if (!this.j0) {
            D0();
            return;
        }
        ww5 parentLayout = getParentLayout();
        if (parentLayout == null) {
            finishFragment();
            return;
        }
        long j = this.f.id;
        ArrayList arrayList = new ArrayList(parentLayout.getFragmentStack());
        if (arrayList.isEmpty() || w50.g(1, arrayList) != this) {
            return;
        }
        int size = arrayList.size() - 2;
        while (true) {
            if (size < 0) {
                break;
            }
            e eVar = (e) arrayList.get(size);
            if ((eVar instanceof qx1) && eVar.getCurrentAccount() == this.currentAccount) {
                qx1 qx1Var = (qx1) eVar;
                if (qx1Var.a() == j && qx1Var.k4 == 0) {
                    this.x0 = qx1Var;
                    for (int size2 = arrayList.size() - 2; size2 > size; size2--) {
                        ((ActionBarLayout) parentLayout).c0((e) arrayList.get(size2), false);
                    }
                }
            }
            size--;
        }
        if (this.x0 == null) {
            getNotificationCenter().k(q28.u, Long.valueOf(j), Boolean.FALSE);
            qx1 ra = qx1.ra(j);
            ra.setCurrentAccount(this.currentAccount);
            if (!((ActionBarLayout) parentLayout).b(parentLayout.getFragmentStack().size() - 1, ra)) {
                finishFragment();
                return;
            }
            this.x0 = ra;
        }
        finishFragment();
    }

    public nze(String str) {
        this(aee.w0, str);
    }

    public nze(TLRPC.User user) {
        this.s = 0L;
        byte b = 0;
        this.N = new aze(this, b);
        this.O = new bze(this, b);
        this.i0 = -1L;
        this.l0 = true;
        this.s0 = 6;
        this.f = user;
        this.h = null;
        this.r = true;
        c.F(this.currentAccount).q0(user, new cze(this, (byte) 2));
    }

    @Override // mce
    public final void h0(ArrayList arrayList, kce kceVar) {
    }

    @Override // mce
    public final void j0(zae zaeVar, View view) {
    }
}
