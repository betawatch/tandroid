// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rv0 extends e implements m28 {
    public final fm1 H;
    public final fm1 I;
    public final fm1 J;
    public final fm1 K;
    public final fm1 L;
    public final fm1 M;
    public final SpannableStringBuilder N;
    public whb O;
    public FrameLayout P;
    public FrameLayout Q;
    public qne R;
    public boolean S;
    public int T;
    public t1 U;
    public LinearLayout V;
    public RelativeSizeSpan W;
    public ip X;
    public ip Y;
    public ov0 Z;
    public final boolean a;
    public boolean a0;
    public final long b;
    public boolean b0;
    public final boolean c;
    public long c0;
    public vb2 d;
    public ad d0;
    public qce e;
    public xb e0;
    public l2b f;
    public y71 f0;
    public final gr2[] g0;
    public v69 h;
    public t1 h0;
    public RelativeSizeSpan i0;
    public ip j0;
    public ip k0;
    public y71 l0;
    public double m0;
    public int n;
    public p51 n0;
    public SpannableStringBuilder o0;
    public SpannableStringBuilder p0;
    public SpannableStringBuilder q0;
    public View r;
    public boolean r0;
    public bp0 s;
    public sjb s0;
    public sjb t0;
    public DecimalFormat u0;
    public SpannableStringBuilder v0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public final ev0 w0;
    public TLRPC.TL_starsRevenueStatus x;
    public final int x0;
    public sjb y;

    /* JADX WARN: Multi-variable type inference failed */
    public rv0(int i, long j) {
        super(null);
        this.n = -1;
        this.H = fm1.a("XTR", oo6.M0(2131752904, null));
        this.I = fm1.a("XTR", oo6.M0(2131752902, null));
        this.J = fm1.a("XTR", oo6.M0(2131752901, null));
        this.K = fm1.a("TON", oo6.M0(2131752979, null));
        this.L = fm1.a("TON", oo6.M0(2131752978, null));
        this.M = fm1.a("TON", oo6.M0(2131752977, null));
        this.a0 = false;
        this.b0 = true;
        this.g0 = new gr2[1];
        this.w0 = new ev0(this, (byte) 0);
        this.x0 = -1;
        this.a = i;
        this.b = j;
        boolean z = j == getUserConfig().e();
        this.c = z;
        if (i == 0) {
            bw0.g(this.currentAccount).r(j);
            if (!z) {
                bw0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            bw0 g = bw0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            g.j(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
        }
        this.N = an.I2(an.S2(z ? oo6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().r4.G2.f()) : oo6.M0(2131752900, null), -1, 0, new ev0(this, (byte) 2), null), true);
    }

    public static String F0(int i) {
        int i2 = i / 86400;
        int i3 = i - (86400 * i2);
        int i4 = i3 / 3600;
        int i5 = i3 - (i4 * 3600);
        int i6 = i5 / 60;
        int i7 = i5 - (i6 * 60);
        if (i2 == 0) {
            return i4 == 0 ? String.format(Locale.ENGLISH, "%02d:%02d", Integer.valueOf(i6), Integer.valueOf(i7)) : String.format(Locale.ENGLISH, "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i6), Integer.valueOf(i7));
        }
        Locale locale = Locale.ENGLISH;
        return oo6.a0(null, null, 2131746887, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public final void A0() {
        showDialog(im1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void B0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        if (tL_error == null) {
            twoStepVerificationActivity.B0();
            twoStepVerificationActivity.finishFragment();
            if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
                f31.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
                return;
            } else {
                if (tLObject instanceof unc) {
                    this.b0 = true;
                    f31.w(getParentActivity(), ((unc) tLObject).url, false);
                    return;
                }
                return;
            }
        }
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hrc(), new xk7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            w51.e0(tL_error);
            return;
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = oo6.M0(2131751220, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(activity);
        int i2 = fqd.d5;
        hrd.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((oo6.a0 ? 5 : 3) | 48);
        textView.setText(an.X2(oo6.M0(2131742210, null)));
        linearLayout.addView(textView, hyg.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(oo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), oo6.a0 ? 0 : an.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(activity);
        hrd.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((oo6.a0 ? 5 : 3) | 48);
        textView2.setText(an.X2(oo6.M0(2131751223, null)));
        if (oo6.a0) {
            linearLayout2.addView(textView2, hyg.o(-1, -2));
            linearLayout2.addView(imageView, hyg.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, hyg.o(-2, -2));
            linearLayout2.addView(textView2, hyg.o(-1, -2));
        }
        LinearLayout m = jl4.m(activity, 0);
        linearLayout.addView(m, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(oo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), oo6.a0 ? 0 : an.M(11.0f), 0);
        hrd.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(activity);
        hrd.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((oo6.a0 ? 5 : 3) | 48);
        textView3.setText(an.X2(oo6.M0(2131751222, null)));
        if (oo6.a0) {
            m.addView(textView3, hyg.o(-1, -2));
            i = 5;
            m.addView(imageView2, hyg.r(-2, -2, 5));
        } else {
            i = 5;
            m.addView(imageView2, hyg.o(-2, -2));
            m.addView(textView3, hyg.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(oo6.M0(2131751214, null), new fv0(this));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        } else {
            TextView textView4 = new TextView(activity);
            hrd.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            dd9.p(textView4, (oo6.a0 ? i : 3) | 48, null, 2131751221);
            linearLayout.addView(textView4, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(oo6.M0(2131747396, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(dfVar);
        } else {
            showDialog(dfVar);
        }
    }

    public final void C0() {
        p51.e();
        TLRPC.TL_payments_starsRevenueStats h = bw0.g(this.currentAccount).h(this.b, false);
        long j = h == null ? 0L : h.status.available_balance.amount;
        if (j < getMessagesController().r4.G2.f()) {
            this.b0 = true;
            this.c0 = j;
        } else {
            this.b0 = false;
            j = getMessagesController().r4.G2.f();
            this.c0 = j;
        }
        this.a0 = true;
        this.d0.setText(Long.toString(j));
        ad adVar = this.d0;
        adVar.setSelection(adVar.getText().length());
        this.a0 = false;
        ev0 ev0Var = this.w0;
        an.r(ev0Var);
        ev0Var.run();
    }

    public final void D0(zae zaeVar) {
        boolean J = zaeVar.J(qhb.class);
        Object obj = zaeVar.H;
        if (J) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            bqd resourceProvider = getResourceProvider();
            xhb.t1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
            return;
        }
        if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            im1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) zaeVar.H, this.b, this.resourceProvider);
        } else if (zaeVar.d == 2) {
            presentFragment(new kj1(this.b));
        }
    }

    public final void E0(TL_stars.StarsAmount starsAmount, int i) {
        if (this.X == null || this.Y == null) {
            return;
        }
        long j = (long) (this.m0 * starsAmount.amount * 100.0d);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xhb.j1(false, TextUtils.concat("XTR ", xhb.P0(starsAmount, 0.8f, ' ')), 1.0f, null));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(this.W, indexOf, spannableStringBuilder.length(), 33);
        }
        this.X.setText(spannableStringBuilder);
        this.Y.setText("≈" + vk0.h().e(j, "USD"));
        this.Z.setVisibility(j > 0 ? 0 : 8);
        if (this.b0) {
            this.a0 = true;
            ad adVar = this.d0;
            long j2 = starsAmount.amount;
            this.c0 = j2;
            adVar.setText(Long.toString(j2));
            ad adVar2 = this.d0;
            adVar2.setSelection(adVar2.getText().length());
            this.a0 = false;
            this.e0.setEnabled(this.c0 > 0);
        }
        this.T = i;
        ev0 ev0Var = this.w0;
        an.r(ev0Var);
        ev0Var.run();
    }

    public final void G0() {
        View view = this.r;
        if (view == null) {
            return;
        }
        bp0 bp0Var = this.s;
        view.setTranslationY(this.f != null ? (-(1.0f - (bp0Var == null ? 0.0f : bp0Var.e))) * an.M(44.0f) : 0.0f);
    }

    public final void H0() {
        xb xbVar = this.e0;
        if (!xbVar.h0 || xbVar.U) {
            return;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 1;
        if (this.T > currentTime) {
            this.n0 = w51.b0(this).Q(R.raw.timer_3, 36, an.X2(oo6.a0(null, null, 2131752895, F0(this.T - currentTime)))).j();
            return;
        }
        if (this.c0 < getMessagesController().r4.G2.f()) {
            w51.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate(), an.S2(oo6.G((int) getMessagesController().r4.G2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ev0(this, b), null)).j();
            return;
        }
        long j = this.c0;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        hv0 hv0Var = new hv0((Object) this, j, (Object) twoStepVerificationActivity, (byte) 0);
        twoStepVerificationActivity.c0 = (byte) 1;
        twoStepVerificationActivity.e0 = hv0Var;
        this.e0.setLoading(true);
        twoStepVerificationActivity.F0(new gv0(this, twoStepVerificationActivity, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v131, types: [android.widget.FrameLayout] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        l2b l2bVar;
        byte b = 1;
        if (this.a || !this.c) {
            l2b l2bVar2 = new l2b(context);
            this.f = l2bVar2;
            l2bVar2.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new jb5(this));
            l2b l2bVar3 = this.f;
            l2bVar3.getClass();
            this.h = new v69((byte) 9, context, l2bVar3);
            l2bVar = this.f;
        } else {
            this.f = null;
            this.h = null;
            l2bVar = new FrameLayout(context);
        }
        FrameLayout frameLayout = l2bVar;
        frameLayout.setBackgroundColor(getThemedColor(fqd.U6));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        this.d = new vb2(context, null, false, getResourceProvider());
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.b));
        this.d.k(b2, true);
        this.simpleActionBar.setTitle(nee.r(b2));
        boolean z6 = this.a;
        o3b o3bVar = this.simpleActionBar;
        if (z6) {
            o3bVar.setSubtitle(oo6.M0(2131752891, null));
        } else {
            o3bVar.setSubtitle(oo6.M0(2131752892, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        whb whbVar = (this.a || this.f == null) ? null : new whb(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        this.O = whbVar;
        if (this.a) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.P = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.P.setClipToPadding(false);
            sn9 sn9Var = new sn9(context, this.resourceProvider, this.f);
            this.R = sn9Var;
            sn9Var.setAdapter(new pv0(this, context, sn9Var));
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.Q = frameLayout3;
            frameLayout3.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
            this.Q.addView(sn9Var.k(-2, true), hyg.e(-1, 48, 48));
            this.P.addView(sn9Var, hyg.c(-1.0f, -1));
        } else if (whbVar != null) {
            this.R = whbVar.getViewPager();
            this.Q = this.O.getTabsContainer();
        }
        t1 t1Var = new t1(b, context, z);
        this.U = t1Var;
        t1Var.setOrientation(1);
        t1 t1Var2 = this.U;
        int i = fqd.X5;
        hrd.h(i, getResourceProvider(), t1Var2);
        this.U.setPadding(0, 0, 0, an.M(17.0f));
        ip ipVar = new ip(context, false, true, true);
        this.X = ipVar;
        ipVar.setTypeface(an.o());
        ip ipVar2 = this.X;
        int i2 = fqd.A6;
        hrd.U(ipVar2, i2, getResourceProvider());
        this.X.setTextSize(an.M(32.0f));
        this.X.setGravity(17);
        this.W = new RelativeSizeSpan(0.6770833f);
        this.U.addView(this.X, hyg.t(-1, 38, 49, 22, 15, 22, 0));
        ip ipVar3 = new ip(context, true, true, true);
        this.Y = ipVar3;
        ipVar3.setGravity(17);
        ip ipVar4 = this.Y;
        int i3 = fqd.s6;
        hrd.U(ipVar4, i3, getResourceProvider());
        this.Y.setTextSize(an.M(14.0f));
        this.U.addView(this.Y, hyg.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ov0 ov0Var = new ov0(z5 ? 1 : 0, context, this);
        this.Z = ov0Var;
        ov0Var.setText(oo6.M0(2131752896, null));
        this.Z.setLeftPadding(an.M(36.0f));
        ad adVar = new ad(context, b);
        this.d0 = adVar;
        adVar.setFocusable(false);
        hrd.X(this.d0, i2, getResourceProvider());
        this.d0.setCursorSize(an.M(20.0f));
        this.d0.setCursorWidth(1.5f);
        this.d0.setBackground(null);
        this.d0.setTextSize(1, 18.0f);
        this.d0.setMaxLines(1);
        int M = an.M(16.0f);
        this.d0.setPadding(an.M(6.0f), M, M, M);
        this.d0.setInputType(2);
        this.d0.setTypeface(Typeface.DEFAULT);
        hrd.C(this.d0, fqd.fg, getResourceProvider());
        hrd.y(this.d0, fqd.gg, getResourceProvider());
        byte b3 = 3;
        this.d0.setGravity(oo6.a0 ? 5 : 3);
        this.d0.setOnFocusChangeListener(new lv0(this, z4 ? 1 : 0));
        this.d0.addTextChangedListener(new d7(this, b3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, hyg.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.d0, hyg.p(-1, -2, 1.0f, q28.D1));
        this.Z.e(this.d0);
        this.Z.addView(linearLayout, hyg.e(-1, -2, 48));
        this.d0.setOnEditorActionListener(new t6(this, b3));
        this.U.addView(this.Z, hyg.t(-1, -2, 1, 18, 14, 18, 2));
        this.Z.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.V = linearLayout2;
        linearLayout2.setOrientation(0);
        xb xbVar = new xb(context, true, getResourceProvider(), b3);
        xbVar.setRoundRadius(24);
        this.e0 = xbVar;
        xbVar.setEnabled(wp7.w1(this.currentAccount).r4.j3.f);
        this.e0.i(oo6.M0(2131752912, null), false, true);
        xb xbVar2 = this.e0;
        final boolean z7 = z3 ? 1 : 0;
        xbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: nv0
            public final /* synthetic */ rv0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = z7;
                rv0 rv0Var = this.b;
                switch (b4) {
                    case 0:
                        rv0Var.H0();
                        break;
                    default:
                        rv0Var.y0(view);
                        break;
                }
            }
        });
        y71 y71Var = new y71(getResourceProvider(), context, true);
        y71Var.setRoundRadius(24);
        this.f0 = y71Var;
        y71Var.setEnabled(true);
        this.f0.i(oo6.M0(2131748008, null), false, true);
        this.f0.setOnClickListener(new s(this, context, (byte) 24));
        this.V.addView(this.e0, hyg.p(-1, 48, 1.0f, q28.D1));
        if (!this.c) {
            this.V.addView(new Space(context), hyg.p(8, 48, 0.0f, q28.D1));
            this.V.addView(this.f0, hyg.p(-1, 48, 1.0f, q28.D1));
        }
        this.U.addView(this.V, hyg.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var3 = new t1((byte) 2, context, z2 ? 1 : 0);
        this.h0 = t1Var3;
        t1Var3.setOrientation(1);
        hrd.h(i, this.resourceProvider, this.h0);
        this.h0.setPadding(0, 0, 0, an.M(17.0f));
        ip ipVar5 = new ip(context, false, true, true);
        this.j0 = ipVar5;
        ipVar5.setTypeface(an.o());
        hrd.U(this.j0, i2, this.resourceProvider);
        this.j0.setTextSize(an.M(32.0f));
        this.j0.setGravity(17);
        this.i0 = new RelativeSizeSpan(0.6770833f);
        this.h0.addView(this.j0, hyg.t(-1, 38, 49, 22, 15, 22, 0));
        ip ipVar6 = new ip(context, true, true, true);
        this.k0 = ipVar6;
        ipVar6.setGravity(17);
        hrd.U(this.k0, i3, this.resourceProvider);
        this.k0.setTextSize(an.M(14.0f));
        this.h0.addView(this.k0, hyg.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        y71 y71Var2 = new y71(this.resourceProvider, context, true);
        y71Var2.setRoundRadius(24);
        this.l0 = y71Var2;
        y71Var2.setEnabled(wp7.w1(this.currentAccount).r4.j3.f);
        final byte b4 = 1;
        this.l0.i(oo6.M0(this.c ? 2131748009 : 2131747985, null), false, true);
        this.l0.setVisibility(8);
        this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: nv0
            public final /* synthetic */ rv0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                rv0 rv0Var = this.b;
                switch (b42) {
                    case 0:
                        rv0Var.H0();
                        break;
                    default:
                        rv0Var.y0(view);
                        break;
                }
            }
        });
        this.h0.addView(this.l0, hyg.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        qce qceVar = new qce(this, new iv0(this, (byte) 1), new fv0(this), new lo0(this, (byte) 7));
        this.e = qceVar;
        qceVar.z1();
        qce qceVar2 = this.e;
        qceVar2.j3.r = false;
        qceVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        l2b l2bVar4 = this.f;
        qce qceVar3 = this.e;
        if (l2bVar4 != null) {
            getParentActivity();
            tj2 tj2Var = new tj2((Object) l2bVar4, (byte) 5);
            qceVar3.i3 = tj2Var;
            qceVar3.setLayoutManager(tj2Var);
            this.f.v(this.e, new fv0(this));
            this.f.y(this.a ? this.P : this.O, this.R, new fv0(this));
            FrameLayout frameLayout4 = this.Q;
            this.f.z(frameLayout4);
            frameLayout4.setLayoutParams(hyg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout.addView(qceVar3, hyg.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout;
        getBaseSimpleGlass().j(frameLayout, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        frameLayout.addView(this.r, frameLayout.indexOfChild(this.f != null ? this.Q : this.simpleActionBar), hyg.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        bp0 bp0Var = new bp0(0, new fv0(this), c93.h, 380L, false);
        this.s = bp0Var;
        l2b l2bVar5 = this.f;
        bp0Var.a(l2bVar5 != null && l2bVar5.i0, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            whb whbVar2 = this.O;
            da5 da5Var = this.glassEngine;
            if (whbVar2 != null) {
                whbVar2.setGlassEngine(da5Var);
            } else {
                da5Var.c(this.R);
            }
            getBaseSimpleGlass().p = new vi0(this, new ff(frameLayout, (byte) 1), (byte) 2);
            View view = this.Q;
            eo0 c = getBaseSimpleGlass().c.c(view, null, false);
            c.q(d0g.m(this.resourceProvider));
            c.r(an.M(9.66f));
            c.s(an.M(18.0f));
            view.setBackground(c);
        }
        an.F2(this.d.e);
        frameLayout.addView(this.d.e, hyg.e(42, 42, 53));
        u0();
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.I3 && ((Long) objArr[0]).longValue() == this.b) {
            v0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return an.B(fqd.v0(null, fqd.X5, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        qne qneVar = this.R;
        if (qneVar == null || !qneVar.canScrollHorizontally(-1)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        q28.f(this.currentAccount).b(this, q28.I3);
        v0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.S = true;
        q28.f(this.currentAccount).n(this, q28.I3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        u0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            vb2 vb2Var = this.d;
            if (vb2Var != null) {
                vb2Var.i(fqd.v0(null, fqd.xj, false), fqd.v0(null, fqd.yj, false));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void u0() {
        if (this.e != null) {
            an.A3(this.d.e, 0, ((a.getCurrentActionBarHeight() - an.M(42.0f)) / 2) + this.mSystemInsets.b, an.M(6.0f), 0);
            qce qceVar = this.e;
            r26 r26Var = this.mSystemInsets;
            wi0.i(qceVar, r26Var.b, r26Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                l2b l2bVar = this.f;
                l2bVar.C();
                l2bVar.requestLayout();
                l2bVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b + (this.f != null ? an.M(44.0f) : 0);
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != currentActionBarHeight) {
                    layoutParams.height = currentActionBarHeight;
                    this.r.setLayoutParams(layoutParams);
                }
                G0();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        nn1 nn1Var;
        ArrayList arrayList;
        TLRPC.TL_payments_starsRevenueStats h = bw0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if ((h == null ? null : h.status) == this.x) {
                return;
            }
        }
        this.w = h;
        this.x = h == null ? null : h.status;
        if (h != null) {
            this.m0 = h.usd_rate;
            sjb o0 = fkb.o0(h.revenue_graph, oo6.M0(2131752906, null), 2, false);
            this.y = o0;
            if (o0 != null && (nn1Var = o0.d) != null && (arrayList = nn1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                sjb sjbVar = this.y;
                sjbVar.h = true;
                ((mn1) sjbVar.d.d.get(0)).g = fqd.hk;
                this.y.d.h = (float) ((1.0d / this.m0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = h.status;
            E0(tL_starsRevenueStatus.available_balance, tL_starsRevenueStatus.next_withdrawal_at);
            qce qceVar = this.e;
            if (qceVar != null) {
                l2b l2bVar = this.f;
                boolean z = l2bVar != null && l2bVar.i0;
                qceVar.j3.O(l2bVar == null);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    public final void w0(ArrayList arrayList) {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        this.n = -1;
        bw0 g = bw0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(zae.h(2, this.x0, this.y));
            arrayList.add(zae.D(-1, null));
            arrayList.add(zae.b(oo6.M0(2131752905, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                fm1 fm1Var = this.H;
                fm1Var.a = false;
                fm1Var.g = true;
                TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus2.available_balance;
                fm1Var.i = starsAmount;
                fm1Var.h = "XTR";
                fm1Var.f = "USD";
                double d = starsAmount.amount;
                double d2 = this.m0;
                fm1Var.j = (long) (d * d2 * 100.0d);
                fm1 fm1Var2 = this.I;
                fm1Var2.a = false;
                fm1Var2.g = true;
                fm1Var2.i = tL_starsRevenueStatus2.current_balance;
                fm1Var2.h = "XTR";
                fm1Var2.j = (long) (r5.amount * d2 * 100.0d);
                fm1Var2.f = "USD";
                fm1 fm1Var3 = this.J;
                fm1Var3.a = false;
                fm1Var3.g = true;
                fm1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                fm1Var3.h = "XTR";
                fm1Var3.j = (long) (r5.amount * d2 * 100.0d);
                fm1Var3.f = "USD";
                E0(starsAmount, tL_starsRevenueStatus2.next_withdrawal_at);
                this.V.setVisibility(h.status.withdrawal_enabled ? 0 : 8);
            }
            arrayList.add(zae.w(this.H));
            arrayList.add(zae.w(this.I));
            arrayList.add(zae.w(this.J));
            arrayList.add(zae.D(-2, oo6.M0(this.c ? 2131745201 : 2131752903, null)));
            arrayList.add(zae.b(oo6.M0(2131752915, null)));
            arrayList.add(zae.j(1, this.U));
            arrayList.add(zae.D(-3, this.N));
            if (this.c) {
                return;
            }
            if (getMessagesController().r4.S2.f) {
                arrayList.add(bc.i(2, fqd.u0(fqd.dk, this.resourceProvider), bd2.j0(oo6.M0(2131753100, null)), oo6.M0(2131753101, null)));
                arrayList.add(zae.D(-4, null));
            }
            this.n = arrayList.size();
            arrayList.add(zae.n(this.h, -2));
            return;
        }
        if (z) {
            TLRPC.TL_payments_starsRevenueStats j = g.j(this.b, true);
            byte b = 3;
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.o0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = an.I2(an.S2(oo6.a0(null, null, 2131752991, 50), -1, 3, new ev0(this, b), this.resourceProvider), true);
                    this.o0 = spannableStringBuilder;
                }
                arrayList.add(zae.g(spannableStringBuilder));
            }
            sjb sjbVar = this.s0;
            if (sjbVar == null && j != null) {
                sjbVar = fkb.o0(j.top_hours_graph, oo6.M0(2131752993, null), 0, false);
                this.s0 = sjbVar;
                if (sjbVar != null) {
                    sjbVar.n = true;
                }
            }
            if (sjbVar != null && !sjbVar.l) {
                arrayList.add(zae.h(5, this.x0, sjbVar));
                arrayList.add(zae.D(-1, null));
            }
            sjb sjbVar2 = this.t0;
            if (sjbVar2 != null || j == null) {
                i = 2;
            } else {
                TL_stats.StatsGraph statsGraph = j.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j.usd_rate);
                }
                i = 2;
                sjbVar2 = fkb.o0(statsGraph, oo6.M0(2131752992, null), 2, false);
                this.t0 = sjbVar2;
            }
            if (sjbVar2 != null && !sjbVar2.l) {
                arrayList.add(zae.h(i, this.x0, sjbVar2));
                arrayList.add(zae.D(-2, null));
            }
            if (!this.r0 && j != null && (tL_starsRevenueStatus = j.status) != null) {
                double d3 = j.usd_rate;
                fm1 fm1Var4 = this.K;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                fm1Var4.d = j2;
                double d4 = j2 / 1.0E9d;
                long j3 = (long) (d4 * d3 * 100.0d);
                fm1Var4.e = j3;
                if (this.u0 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    this.u0 = decimalFormat;
                    i2 = 2;
                    decimalFormat.setMinimumFractionDigits(2);
                    this.u0.setMaximumFractionDigits(6);
                    this.u0.setGroupingUsed(false);
                } else {
                    i2 = 2;
                }
                DecimalFormat decimalFormat2 = this.u0;
                if (d4 <= 1.5d) {
                    i2 = 6;
                }
                decimalFormat2.setMaximumFractionDigits(i2);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(im1.L("TON " + this.u0.format(d4), this.j0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.i0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.j0.setText(spannableStringBuilder2);
                this.k0.setText("≈" + vk0.h().e(j3, "USD"));
                this.K.f = "USD";
                fm1 fm1Var5 = this.L;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                fm1Var5.d = j4;
                fm1Var5.e = (long) ((j4 / 1.0E9d) * d3 * 100.0d);
                fm1Var5.f = "USD";
                fm1 fm1Var6 = this.M;
                fm1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                fm1Var6.d = j5;
                fm1Var6.e = (long) ((j5 / 1.0E9d) * d3 * 100.0d);
                fm1Var6.f = "USD";
                this.r0 = true;
                this.l0.setVisibility((tL_starsRevenueStatus3.available_balance.amount <= 0 || !tL_starsRevenueStatus3.withdrawal_enabled) ? 8 : 0);
            }
            if (this.r0) {
                arrayList.add(zae.b(oo6.M0(2131752980, null)));
                arrayList.add(zae.w(this.K));
                arrayList.add(zae.w(this.L));
                arrayList.add(zae.w(this.M));
                SpannableStringBuilder spannableStringBuilder3 = this.p0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = an.I2(an.S2(oo6.M0(2131752976, null), -1, 3, new ev0(this, (byte) 4), this.resourceProvider), true);
                    this.p0 = spannableStringBuilder3;
                }
                arrayList.add(zae.D(-4, spannableStringBuilder3));
            }
            arrayList.add(zae.b(oo6.M0(2131752997, null)));
            arrayList.add(zae.k(this.h0));
            SpannableStringBuilder spannableStringBuilder4 = this.q0;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = an.I2(an.S2(oo6.M0(wp7.w1(this.currentAccount).r4.j3.f ? 2131752996 : 2131752994, null), -1, 3, new ev0(this, (byte) 5), null), true);
                this.q0 = spannableStringBuilder4;
            }
            arrayList.add(zae.D(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(zae.n(this.h, -2));
        }
    }

    public final void x0(boolean z, long j, u2c u2cVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        bdd bddVar;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = aee.h(this.currentAccount).f();
        if (parentActivity == null || f == null) {
            return;
        }
        long j2 = this.b;
        if (z) {
            bddVar = new bdd();
            bddVar.ton = false;
            bddVar.peer = wp7.w1(this.currentAccount).n1(j2);
            if (u2cVar == null) {
                u2cVar = new v2c();
            }
            bddVar.password = u2cVar;
            bddVar.flags |= 2;
            bddVar.amount = j;
        } else {
            bddVar = new bdd();
            bddVar.ton = true;
            bddVar.peer = wp7.w1(this.currentAccount).n1(j2);
            if (u2cVar == null) {
                u2cVar = new v2c();
            }
            bddVar.password = u2cVar;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(bddVar, new jv0(this, twoStepVerificationActivity, parentActivity, z, j));
    }

    public final void y0(View view) {
        if (!view.isEnabled() || this.l0.U) {
            return;
        }
        if (this.c && md5.c(this.currentAccount)) {
            md5.g(this, this.K.d, new iv0(this, (byte) 0));
            return;
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        n nVar = new n(this, twoStepVerificationActivity, (byte) 24);
        twoStepVerificationActivity.c0 = (byte) 1;
        twoStepVerificationActivity.e0 = nVar;
        this.l0.setLoading(true);
        twoStepVerificationActivity.F0(new gv0(this, twoStepVerificationActivity, (byte) 0));
    }

    public final void z0(Context context, View view) {
        if (view.isEnabled()) {
            y71 y71Var = this.f0;
            if (y71Var.U) {
                return;
            }
            y71Var.setLoading(true);
            zcd zcdVar = new zcd();
            zcdVar.peer = wp7.w1(this.currentAccount).n1(this.b);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(zcdVar, new jn(this, context, (byte) 5));
        }
    }
}
