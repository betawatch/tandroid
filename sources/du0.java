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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class du0 extends e implements fq7 {
    public final xj1 H;
    public final xj1 I;
    public final xj1 J;
    public final xj1 K;
    public final xj1 L;
    public final xj1 M;
    public final SpannableStringBuilder N;
    public nxa O;
    public FrameLayout P;
    public FrameLayout Q;
    public srf R;
    public boolean S;
    public int T;
    public t1 U;
    public LinearLayout V;
    public RelativeSizeSpan W;
    public xo X;
    public xo Y;
    public au0 Z;
    public final boolean a;
    public boolean a0;
    public final long b;
    public boolean b0;
    public final boolean c;
    public long c0;
    public x72 d;
    public yc d0;
    public ogf e;
    public xb e0;
    public ria f;
    public e61 f0;
    public final jm2[] g0;
    public zf8 h;
    public t1 h0;
    public RelativeSizeSpan i0;
    public xo j0;
    public xo k0;
    public e61 l0;
    public double m0;
    public int n;
    public w31 n0;
    public SpannableStringBuilder o0;
    public SpannableStringBuilder p0;
    public SpannableStringBuilder q0;
    public View r;
    public boolean r0;
    public wn0 s;
    public hza s0;
    public hza t0;
    public DecimalFormat u0;
    public SpannableStringBuilder v0;
    public wrd w;
    public final qt0 w0;
    public hyc x;
    public final int x0;
    public hza y;

    /* JADX WARN: Multi-variable type inference failed */
    public du0(int i, long j) {
        super(null);
        this.n = -1;
        this.H = xj1.a("XTR", md6.M0(2131752904, null));
        this.I = xj1.a("XTR", md6.M0(2131752902, null));
        this.J = xj1.a("XTR", md6.M0(2131752901, null));
        this.K = xj1.a("TON", md6.M0(2131752979, null));
        this.L = xj1.a("TON", md6.M0(2131752978, null));
        this.M = xj1.a("TON", md6.M0(2131752977, null));
        this.a0 = false;
        this.b0 = true;
        this.g0 = new jm2[1];
        this.w0 = new qt0(this, (byte) 0);
        this.x0 = -1;
        this.a = i;
        this.b = j;
        boolean z = j == getUserConfig().e();
        this.c = z;
        if (i == 0) {
            nu0.g(this.currentAccount).r(j);
            if (!z) {
                nu0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            nu0 g = nu0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            g.j(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
        }
        this.N = pm.I2(pm.S2(z ? md6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().r4.I2.f()) : md6.M0(2131752900, null), -1, 0, new qt0(this, (byte) 2), null), true);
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
        return md6.a0(null, null, 2131746854, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public final void A0() {
        showDialog(zj1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void B0(bvb bvbVar, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        if (bvbVar == null) {
            twoStepVerificationActivity.B0();
            twoStepVerificationActivity.finishFragment();
            if (tLObject instanceof xrd) {
                this.b0 = true;
                i4h.w(getParentActivity(), ((xrd) tLObject).url, false);
                return;
            }
            return;
        }
        if (!"PASSWORD_MISSING".equals(bvbVar.text) && !bvbVar.text.startsWith("PASSWORD_TOO_FRESH_") && !bvbVar.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(bvbVar.text)) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new x87((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            d41.c0(bvbVar);
            return;
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = md6.M0(2131751220, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(activity);
        int i2 = eve.d5;
        fwe.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((md6.a0 ? 5 : 3) | 48);
        textView.setText(pm.X2(md6.M0(2131742111, null)));
        linearLayout.addView(textView, f2i.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        fwe.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(activity);
        fwe.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((md6.a0 ? 5 : 3) | 48);
        textView2.setText(pm.X2(md6.M0(2131751223, null)));
        if (md6.a0) {
            linearLayout2.addView(textView2, f2i.o(-1, -2));
            linearLayout2.addView(imageView, f2i.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, f2i.o(-2, -2));
            linearLayout2.addView(textView2, f2i.o(-1, -2));
        }
        LinearLayout n = vd4.n(activity, 0);
        linearLayout.addView(n, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(md6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), md6.a0 ? 0 : pm.M(11.0f), 0);
        fwe.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(activity);
        fwe.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((md6.a0 ? 5 : 3) | 48);
        textView3.setText(pm.X2(md6.M0(2131751222, null)));
        if (md6.a0) {
            n.addView(textView3, f2i.o(-1, -2));
            i = 5;
            n.addView(imageView2, f2i.r(-2, -2, 5));
        } else {
            i = 5;
            n.addView(imageView2, f2i.o(-2, -2));
            n.addView(textView3, f2i.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(bvbVar.text)) {
            alertDialog$Builder.j(md6.M0(2131751214, null), new rt0(this));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
        } else {
            TextView textView4 = new TextView(activity);
            fwe.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            s98.o(textView4, (md6.a0 ? i : 3) | 48, null, 2131751221);
            linearLayout.addView(textView4, f2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(md6.M0(2131747363, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(bfVar);
        } else {
            showDialog(bfVar);
        }
    }

    public final void C0() {
        w31.e();
        wrd h = nu0.g(this.currentAccount).h(this.b, false);
        long j = h == null ? 0L : h.status.available_balance.amount;
        if (j < getMessagesController().r4.I2.f()) {
            this.b0 = true;
            this.c0 = j;
        } else {
            this.b0 = false;
            j = getMessagesController().r4.I2.f();
            this.c0 = j;
        }
        this.a0 = true;
        this.d0.setText(Long.toString(j));
        yc ycVar = this.d0;
        ycVar.setSelection(ycVar.getText().length());
        this.a0 = false;
        qt0 qt0Var = this.w0;
        pm.r(qt0Var);
        qt0Var.run();
    }

    public final void D0(zef zefVar) {
        if (!zefVar.J(hxa.class)) {
            if (zefVar.d == 2) {
                presentFragment(new gh1(this.b));
            }
        } else {
            nyc nycVar = (nyc) zefVar.H;
            oxa.t1(getParentActivity(), true, this.b, this.currentAccount, nycVar, getResourceProvider());
        }
    }

    public final void E0(ayc aycVar, int i) {
        if (this.X == null || this.Y == null) {
            return;
        }
        long j = (long) (this.m0 * aycVar.amount * 100.0d);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oxa.j1(false, TextUtils.concat("XTR ", oxa.P0(aycVar, 0.8f, ' ')), 1.0f, null));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(this.W, indexOf, spannableStringBuilder.length(), 33);
        }
        this.X.setText(spannableStringBuilder);
        this.Y.setText("≈" + vj0.h().e(j, "USD"));
        this.Z.setVisibility(j > 0 ? 0 : 8);
        if (this.b0) {
            this.a0 = true;
            yc ycVar = this.d0;
            long j2 = aycVar.amount;
            this.c0 = j2;
            ycVar.setText(Long.toString(j2));
            yc ycVar2 = this.d0;
            ycVar2.setSelection(ycVar2.getText().length());
            this.a0 = false;
            this.e0.setEnabled(this.c0 > 0);
        }
        this.T = i;
        qt0 qt0Var = this.w0;
        pm.r(qt0Var);
        qt0Var.run();
    }

    public final void G0() {
        View view = this.r;
        if (view == null) {
            return;
        }
        wn0 wn0Var = this.s;
        view.setTranslationY(this.f != null ? (-(1.0f - (wn0Var == null ? 0.0f : wn0Var.e))) * pm.M(44.0f) : 0.0f);
    }

    public final void H0() {
        xb xbVar = this.e0;
        if (!xbVar.h0 || xbVar.U) {
            return;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 1;
        if (this.T > currentTime) {
            this.n0 = d41.b0(this).Q(R.raw.timer_3, 36, pm.X2(md6.a0(null, null, 2131752895, F0(this.T - currentTime)))).j();
            return;
        }
        if (this.c0 < getMessagesController().r4.I2.f()) {
            d41.b0(this).N(getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate(), pm.S2(md6.G((int) getMessagesController().r4.I2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new qt0(this, b), null)).j();
            return;
        }
        long j = this.c0;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        tt0 tt0Var = new tt0((Object) this, j, (Object) twoStepVerificationActivity, (byte) 0);
        twoStepVerificationActivity.c0 = (byte) 1;
        twoStepVerificationActivity.e0 = tt0Var;
        this.e0.setLoading(true);
        twoStepVerificationActivity.F0(new st0(this, twoStepVerificationActivity, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v131, types: [android.widget.FrameLayout] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ria riaVar;
        byte b = 1;
        if (this.a || !this.c) {
            ria riaVar2 = new ria(context);
            this.f = riaVar2;
            riaVar2.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new yhg(this, (byte) 10));
            ria riaVar3 = this.f;
            riaVar3.getClass();
            this.h = new zf8((byte) 13, context, riaVar3);
            riaVar = this.f;
        } else {
            this.f = null;
            this.h = null;
            riaVar = new FrameLayout(context);
        }
        FrameLayout frameLayout = riaVar;
        frameLayout.setBackgroundColor(getThemedColor(eve.U6));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        this.d = new x72(context, null, false, getResourceProvider());
        w8d b2 = getMessagesController().b2(Long.valueOf(this.b));
        this.d.k(b2, true);
        this.simpleActionBar.setTitle(hif.r(b2));
        boolean z6 = this.a;
        sja sjaVar = this.simpleActionBar;
        if (z6) {
            sjaVar.setSubtitle(md6.M0(2131752891, null));
        } else {
            sjaVar.setSubtitle(md6.M0(2131752892, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new ye0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        nxa nxaVar = (this.a || this.f == null) ? null : new nxa(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        this.O = nxaVar;
        if (this.a) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.P = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.P.setClipToPadding(false);
            b89 b89Var = new b89(context, this.resourceProvider, this.f);
            this.R = b89Var;
            b89Var.setAdapter(new bu0(this, context, b89Var));
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.Q = frameLayout3;
            frameLayout3.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            this.Q.addView(b89Var.m(-2, true), f2i.e(-1, 48, 48));
            this.P.addView(b89Var, f2i.c(-1.0f, -1));
        } else if (nxaVar != null) {
            this.R = nxaVar.getViewPager();
            this.Q = this.O.getTabsContainer();
        }
        t1 t1Var = new t1(b, context, z);
        this.U = t1Var;
        t1Var.setOrientation(1);
        t1 t1Var2 = this.U;
        int i = eve.X5;
        fwe.h(i, getResourceProvider(), t1Var2);
        this.U.setPadding(0, 0, 0, pm.M(17.0f));
        xo xoVar = new xo(context, false, true, true);
        this.X = xoVar;
        xoVar.setTypeface(pm.o());
        xo xoVar2 = this.X;
        int i2 = eve.A6;
        fwe.U(xoVar2, i2, getResourceProvider());
        this.X.setTextSize(pm.M(32.0f));
        this.X.setGravity(17);
        this.W = new RelativeSizeSpan(0.6770833f);
        this.U.addView(this.X, f2i.t(-1, 38, 49, 22, 15, 22, 0));
        xo xoVar3 = new xo(context, true, true, true);
        this.Y = xoVar3;
        xoVar3.setGravity(17);
        xo xoVar4 = this.Y;
        int i3 = eve.s6;
        fwe.U(xoVar4, i3, getResourceProvider());
        this.Y.setTextSize(pm.M(14.0f));
        this.U.addView(this.Y, f2i.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        au0 au0Var = new au0(z5 ? 1 : 0, context, this);
        this.Z = au0Var;
        au0Var.setText(md6.M0(2131752896, null));
        this.Z.setLeftPadding(pm.M(36.0f));
        yc ycVar = new yc(context, (byte) 1);
        this.d0 = ycVar;
        ycVar.setFocusable(false);
        fwe.X(this.d0, i2, getResourceProvider());
        this.d0.setCursorSize(pm.M(20.0f));
        this.d0.setCursorWidth(1.5f);
        this.d0.setBackground(null);
        this.d0.setTextSize(1, 18.0f);
        this.d0.setMaxLines(1);
        int M = pm.M(16.0f);
        this.d0.setPadding(pm.M(6.0f), M, M, M);
        this.d0.setInputType(2);
        this.d0.setTypeface(Typeface.DEFAULT);
        fwe.C(this.d0, eve.fg, getResourceProvider());
        fwe.y(this.d0, eve.gg, getResourceProvider());
        byte b3 = 3;
        byte b4 = 5;
        this.d0.setGravity(md6.a0 ? 5 : 3);
        this.d0.setOnFocusChangeListener(new xt0(this, z4 ? 1 : 0));
        this.d0.addTextChangedListener(new u(this, b4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, f2i.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.d0, f2i.p(-1, -2, 1.0f, jq7.D1));
        this.Z.e(this.d0);
        this.Z.addView(linearLayout, f2i.e(-1, -2, 48));
        this.d0.setOnEditorActionListener(new u6(this, b3));
        this.U.addView(this.Z, f2i.t(-1, -2, 1, 18, 14, 18, 2));
        this.Z.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.V = linearLayout2;
        linearLayout2.setOrientation(0);
        xb xbVar = new xb(context, true, getResourceProvider(), b3);
        xbVar.setRoundRadius(24);
        this.e0 = xbVar;
        xbVar.setEnabled(rd7.w1(this.currentAccount).r4.l3.f);
        this.e0.i(md6.M0(2131752912, null), false, true);
        xb xbVar2 = this.e0;
        final boolean z7 = z3 ? 1 : 0;
        xbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: zt0
            public final /* synthetic */ du0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = z7;
                du0 du0Var = this.b;
                switch (b5) {
                    case 0:
                        du0Var.H0();
                        break;
                    default:
                        du0Var.y0(view);
                        break;
                }
            }
        });
        e61 e61Var = new e61(getResourceProvider(), context, true);
        e61Var.setRoundRadius(24);
        this.f0 = e61Var;
        e61Var.setEnabled(true);
        this.f0.i(md6.M0(2131747975, null), false, true);
        this.f0.setOnClickListener(new s(this, context, (byte) 24));
        this.V.addView(this.e0, f2i.p(-1, 48, 1.0f, jq7.D1));
        if (!this.c) {
            this.V.addView(new Space(context), f2i.p(8, 48, 0.0f, jq7.D1));
            this.V.addView(this.f0, f2i.p(-1, 48, 1.0f, jq7.D1));
        }
        this.U.addView(this.V, f2i.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var3 = new t1((byte) 2, context, z2 ? 1 : 0);
        this.h0 = t1Var3;
        t1Var3.setOrientation(1);
        fwe.h(i, this.resourceProvider, this.h0);
        this.h0.setPadding(0, 0, 0, pm.M(17.0f));
        xo xoVar5 = new xo(context, false, true, true);
        this.j0 = xoVar5;
        xoVar5.setTypeface(pm.o());
        fwe.U(this.j0, i2, this.resourceProvider);
        this.j0.setTextSize(pm.M(32.0f));
        this.j0.setGravity(17);
        this.i0 = new RelativeSizeSpan(0.6770833f);
        this.h0.addView(this.j0, f2i.t(-1, 38, 49, 22, 15, 22, 0));
        xo xoVar6 = new xo(context, true, true, true);
        this.k0 = xoVar6;
        xoVar6.setGravity(17);
        fwe.U(this.k0, i3, this.resourceProvider);
        this.k0.setTextSize(pm.M(14.0f));
        this.h0.addView(this.k0, f2i.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        e61 e61Var2 = new e61(this.resourceProvider, context, true);
        e61Var2.setRoundRadius(24);
        this.l0 = e61Var2;
        e61Var2.setEnabled(rd7.w1(this.currentAccount).r4.l3.f);
        final byte b5 = 1;
        this.l0.i(md6.M0(this.c ? 2131747976 : 2131747952, null), false, true);
        this.l0.setVisibility(8);
        this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: zt0
            public final /* synthetic */ du0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b5;
                du0 du0Var = this.b;
                switch (b52) {
                    case 0:
                        du0Var.H0();
                        break;
                    default:
                        du0Var.y0(view);
                        break;
                }
            }
        });
        this.h0.addView(this.l0, f2i.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        ogf ogfVar = new ogf(this, new ut0(this, (byte) 1), new rt0(this), new gn0(this, (byte) 7));
        this.e = ogfVar;
        ogfVar.z1();
        ogf ogfVar2 = this.e;
        ogfVar2.j3.r = false;
        ogfVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        ria riaVar4 = this.f;
        ogf ogfVar3 = this.e;
        if (riaVar4 != null) {
            getParentActivity();
            bf2 bf2Var = new bf2((Object) riaVar4, (byte) 5);
            ogfVar3.i3 = bf2Var;
            ogfVar3.setLayoutManager(bf2Var);
            this.f.v(this.e, new rt0(this));
            this.f.y(this.a ? this.P : this.O, this.R, new rt0(this));
            FrameLayout frameLayout4 = this.Q;
            this.f.z(frameLayout4);
            frameLayout4.setLayoutParams(f2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout.addView(ogfVar3, f2i.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout;
        getBaseSimpleGlass().j(frameLayout, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        frameLayout.addView(this.r, frameLayout.indexOfChild(this.f != null ? this.Q : this.simpleActionBar), f2i.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        wn0 wn0Var = new wn0(0, new rt0(this), q33.h, 380L, false);
        this.s = wn0Var;
        ria riaVar5 = this.f;
        wn0Var.a(riaVar5 != null && riaVar5.i0, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            nxa nxaVar2 = this.O;
            n15 n15Var = this.glassEngine;
            if (nxaVar2 != null) {
                nxaVar2.setGlassEngine(n15Var);
            } else {
                n15Var.c(this.R);
            }
            getBaseSimpleGlass().p = new vh0(this, new df(frameLayout, (byte) 1), (byte) 2);
            View view = this.Q;
            zm0 c = getBaseSimpleGlass().c.c(view, null, false);
            c.q(n3h.m(this.resourceProvider));
            c.r(pm.M(9.66f));
            c.s(pm.M(18.0f));
            view.setBackground(c);
        }
        pm.F2(this.d.e);
        frameLayout.addView(this.d.e, f2i.e(42, 42, 53));
        u0();
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.I3 && ((Long) objArr[0]).longValue() == this.b) {
            v0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return pm.B(eve.v0(null, eve.X5, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        srf srfVar = this.R;
        if (srfVar == null || !srfVar.canScrollHorizontally(-1)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.I3);
        v0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.S = true;
        jq7.f(this.currentAccount).n(this, jq7.I3);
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
            x72 x72Var = this.d;
            if (x72Var != null) {
                x72Var.i(eve.v0(null, eve.xj, false), eve.v0(null, eve.yj, false));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void u0() {
        if (this.e != null) {
            pm.A3(this.d.e, 0, ((a.getCurrentActionBarHeight() - pm.M(42.0f)) / 2) + this.mSystemInsets.b, pm.M(6.0f), 0);
            ogf ogfVar = this.e;
            wr5 wr5Var = this.mSystemInsets;
            wh0.i(ogfVar, wr5Var.b, wr5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                ria riaVar = this.f;
                riaVar.C();
                riaVar.requestLayout();
                riaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b + (this.f != null ? pm.M(44.0f) : 0);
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
        el1 el1Var;
        ArrayList arrayList;
        wrd h = nu0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if ((h == null ? null : h.status) == this.x) {
                return;
            }
        }
        this.w = h;
        this.x = h == null ? null : h.status;
        if (h != null) {
            this.m0 = h.usd_rate;
            hza m0 = tza.m0(h.revenue_graph, md6.M0(2131752906, null), 2, false);
            this.y = m0;
            if (m0 != null && (el1Var = m0.d) != null && (arrayList = el1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                hza hzaVar = this.y;
                hzaVar.h = true;
                ((dl1) hzaVar.d.d.get(0)).g = eve.hk;
                this.y.d.h = (float) ((1.0d / this.m0) / 100.0d);
            }
            hyc hycVar = h.status;
            E0(hycVar.available_balance, hycVar.next_withdrawal_at);
            ogf ogfVar = this.e;
            if (ogfVar != null) {
                ria riaVar = this.f;
                boolean z = riaVar != null && riaVar.i0;
                ogfVar.j3.O(riaVar == null);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    public final void w0(ArrayList arrayList) {
        int i;
        hyc hycVar;
        int i2;
        hyc hycVar2;
        this.n = -1;
        nu0 g = nu0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(zef.h(2, this.x0, this.y));
            arrayList.add(zef.D(-1, null));
            arrayList.add(zef.b(md6.M0(2131752905, null)));
            wrd h = g.h(this.b, false);
            if (h != null && (hycVar2 = h.status) != null) {
                xj1 xj1Var = this.H;
                xj1Var.a = false;
                xj1Var.g = true;
                ayc aycVar = hycVar2.available_balance;
                xj1Var.i = aycVar;
                xj1Var.h = "XTR";
                xj1Var.f = "USD";
                double d = aycVar.amount;
                double d2 = this.m0;
                xj1Var.j = (long) (d * d2 * 100.0d);
                xj1 xj1Var2 = this.I;
                xj1Var2.a = false;
                xj1Var2.g = true;
                xj1Var2.i = hycVar2.current_balance;
                xj1Var2.h = "XTR";
                xj1Var2.j = (long) (r5.amount * d2 * 100.0d);
                xj1Var2.f = "USD";
                xj1 xj1Var3 = this.J;
                xj1Var3.a = false;
                xj1Var3.g = true;
                xj1Var3.i = hycVar2.overall_revenue;
                xj1Var3.h = "XTR";
                xj1Var3.j = (long) (r5.amount * d2 * 100.0d);
                xj1Var3.f = "USD";
                E0(aycVar, hycVar2.next_withdrawal_at);
                this.V.setVisibility(h.status.withdrawal_enabled ? 0 : 8);
            }
            arrayList.add(zef.w(this.H));
            arrayList.add(zef.w(this.I));
            arrayList.add(zef.w(this.J));
            arrayList.add(zef.D(-2, md6.M0(this.c ? 2131745168 : 2131752903, null)));
            arrayList.add(zef.b(md6.M0(2131752915, null)));
            arrayList.add(zef.j(1, this.U));
            arrayList.add(zef.D(-3, this.N));
            if (this.c) {
                return;
            }
            if (getMessagesController().r4.U2.f) {
                arrayList.add(bc.i(2, eve.u0(eve.dk, this.resourceProvider), b92.h0(md6.M0(2131753100, null)), md6.M0(2131753101, null)));
                arrayList.add(zef.D(-4, null));
            }
            this.n = arrayList.size();
            arrayList.add(zef.n(this.h, -2));
            return;
        }
        if (z) {
            wrd j = g.j(this.b, true);
            byte b = 3;
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.o0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = pm.I2(pm.S2(md6.a0(null, null, 2131752991, 50), -1, 3, new qt0(this, b), this.resourceProvider), true);
                    this.o0 = spannableStringBuilder;
                }
                arrayList.add(zef.g(spannableStringBuilder));
            }
            hza hzaVar = this.s0;
            if (hzaVar == null && j != null) {
                hzaVar = tza.m0(j.top_hours_graph, md6.M0(2131752993, null), 0, false);
                this.s0 = hzaVar;
                if (hzaVar != null) {
                    hzaVar.n = true;
                }
            }
            if (hzaVar != null && !hzaVar.l) {
                arrayList.add(zef.h(5, this.x0, hzaVar));
                arrayList.add(zef.D(-1, null));
            }
            hza hzaVar2 = this.t0;
            if (hzaVar2 != null || j == null) {
                i = 2;
            } else {
                jzc jzcVar = j.revenue_graph;
                if (jzcVar != null) {
                    jzcVar.rate = (float) (1.0E7d / j.usd_rate);
                }
                i = 2;
                hzaVar2 = tza.m0(jzcVar, md6.M0(2131752992, null), 2, false);
                this.t0 = hzaVar2;
            }
            if (hzaVar2 != null && !hzaVar2.l) {
                arrayList.add(zef.h(i, this.x0, hzaVar2));
                arrayList.add(zef.D(-2, null));
            }
            if (!this.r0 && j != null && (hycVar = j.status) != null) {
                double d3 = j.usd_rate;
                xj1 xj1Var4 = this.K;
                long j2 = hycVar.available_balance.amount;
                xj1Var4.d = j2;
                double d4 = j2 / 1.0E9d;
                long j3 = (long) (d4 * d3 * 100.0d);
                xj1Var4.e = j3;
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
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(zj1.L("TON " + this.u0.format(d4), this.j0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.i0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.j0.setText(spannableStringBuilder2);
                this.k0.setText("≈" + vj0.h().e(j3, "USD"));
                this.K.f = "USD";
                xj1 xj1Var5 = this.L;
                hyc hycVar3 = j.status;
                long j4 = hycVar3.current_balance.amount;
                xj1Var5.d = j4;
                xj1Var5.e = (long) ((j4 / 1.0E9d) * d3 * 100.0d);
                xj1Var5.f = "USD";
                xj1 xj1Var6 = this.M;
                xj1Var6.a = true;
                long j5 = hycVar3.overall_revenue.amount;
                xj1Var6.d = j5;
                xj1Var6.e = (long) ((j5 / 1.0E9d) * d3 * 100.0d);
                xj1Var6.f = "USD";
                this.r0 = true;
                this.l0.setVisibility((hycVar3.available_balance.amount <= 0 || !hycVar3.withdrawal_enabled) ? 8 : 0);
            }
            if (this.r0) {
                arrayList.add(zef.b(md6.M0(2131752980, null)));
                arrayList.add(zef.w(this.K));
                arrayList.add(zef.w(this.L));
                arrayList.add(zef.w(this.M));
                SpannableStringBuilder spannableStringBuilder3 = this.p0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = pm.I2(pm.S2(md6.M0(2131752976, null), -1, 3, new qt0(this, (byte) 4), this.resourceProvider), true);
                    this.p0 = spannableStringBuilder3;
                }
                arrayList.add(zef.D(-4, spannableStringBuilder3));
            }
            arrayList.add(zef.b(md6.M0(2131752997, null)));
            arrayList.add(zef.k(this.h0));
            SpannableStringBuilder spannableStringBuilder4 = this.q0;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = pm.I2(pm.S2(md6.M0(rd7.w1(this.currentAccount).r4.l3.f ? 2131752996 : 2131752994, null), -1, 3, new qt0(this, (byte) 5), null), true);
                this.q0 = spannableStringBuilder4;
            }
            arrayList.add(zef.D(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(zef.n(this.h, -2));
        }
    }

    public final void x0(boolean z, long j, wyb wybVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        pie pieVar;
        Activity parentActivity = getParentActivity();
        w8d f = yhf.h(this.currentAccount).f();
        if (parentActivity == null || f == null) {
            return;
        }
        long j2 = this.b;
        if (z) {
            pieVar = new pie();
            pieVar.ton = false;
            pieVar.peer = rd7.w1(this.currentAccount).n1(j2);
            if (wybVar == null) {
                wybVar = new xyb();
            }
            pieVar.password = wybVar;
            pieVar.flags |= 2;
            pieVar.amount = j;
        } else {
            pieVar = new pie();
            pieVar.ton = true;
            pieVar.peer = rd7.w1(this.currentAccount).n1(j2);
            if (wybVar == null) {
                wybVar = new xyb();
            }
            pieVar.password = wybVar;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(pieVar, new vt0(this, twoStepVerificationActivity, parentActivity, z, j));
    }

    public final void y0(View view) {
        if (!view.isEnabled() || this.l0.U) {
            return;
        }
        if (this.c && u45.c(this.currentAccount)) {
            u45.g(this, this.K.d, new ut0(this, (byte) 0));
            return;
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        n nVar = new n(this, twoStepVerificationActivity, (byte) 24);
        twoStepVerificationActivity.c0 = (byte) 1;
        twoStepVerificationActivity.e0 = nVar;
        this.l0.setLoading(true);
        twoStepVerificationActivity.F0(new st0(this, twoStepVerificationActivity, (byte) 0));
    }

    public final void z0(Context context, View view) {
        if (view.isEnabled()) {
            e61 e61Var = this.f0;
            if (e61Var.U) {
                return;
            }
            e61Var.setLoading(true);
            nie nieVar = new nie();
            nieVar.peer = rd7.w1(this.currentAccount).n1(this.b);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(nieVar, new ym(this, context, (byte) 5));
        }
    }
}
