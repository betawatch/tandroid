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
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueAdsAccountUrl;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueWithdrawalUrl;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fu0 extends e implements tw7 {
    public final pk1 E;
    public final pk1 F;
    public final pk1 G;
    public final pk1 H;
    public final pk1 I;
    public final pk1 J;
    public final SpannableStringBuilder K;
    public ebb L;
    public FrameLayout M;
    public FrameLayout N;
    public owc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public jo U;
    public jo V;
    public bu0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public cu0 a0;
    public final long b;
    public xb b0;
    public final boolean c;
    public l61 c0;
    public z92 d;
    public final gp2[] d0;
    public pmc e;
    public u1 e0;
    public bwa f;
    public RelativeSizeSpan f0;
    public jo g0;
    public g19 h;
    public jo h0;
    public l61 i0;
    public double j0;
    public b41 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public bdb p0;
    public bdb q0;
    public View r;
    public DecimalFormat r0;
    public mn0 s;
    public SpannableStringBuilder s0;
    public final rt0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public bdb y;

    /* JADX WARN: Multi-variable type inference failed */
    public fu0(int i, long j) {
        super(null);
        this.n = -1;
        this.E = pk1.a("XTR", wi6.M0(2131752936, null));
        this.F = pk1.a("XTR", wi6.M0(2131752934, null));
        this.G = pk1.a("XTR", wi6.M0(2131752933, null));
        this.H = pk1.a("TON", wi6.M0(2131753011, null));
        this.I = pk1.a("TON", wi6.M0(2131753010, null));
        this.J = pk1.a("TON", wi6.M0(2131753009, null));
        this.X = false;
        this.Y = true;
        this.d0 = new gp2[1];
        this.t0 = new rt0(this, (byte) 0);
        this.u0 = -1;
        this.a = i;
        this.b = j;
        boolean z = j == getUserConfig().e();
        this.c = z;
        if (i == 0) {
            pu0.g(this.currentAccount).r(j);
            if (!z) {
                pu0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            pu0 g = pu0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            g.j(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
        }
        this.K = bm.H2(bm.R2(z ? wi6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().n4.F2.f()) : wi6.M0(2131752932, null), -1, 0, new rt0(this, (byte) 2), null), true);
    }

    public static String y0(int i) {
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
        return wi6.a0(null, null, 2131746915, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public final void A0() {
        xb xbVar = this.b0;
        if (!xbVar.e0 || xbVar.R) {
            return;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 1;
        if (this.Q > currentTime) {
            this.k0 = j41.b0(this).Q(R.raw.timer_3, 36, bm.W2(wi6.a0(null, null, 2131752927, y0(this.Q - currentTime)))).j();
            return;
        }
        if (this.Z < getMessagesController().n4.F2.f()) {
            j41.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate(), bm.R2(wi6.G((int) getMessagesController().n4.F2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new rt0(this, b), null)).j();
            return;
        }
        long j = this.Z;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        ut0 ut0Var = new ut0((Object) this, j, (Object) twoStepVerificationActivity, (byte) 0);
        twoStepVerificationActivity.Z = (byte) 1;
        twoStepVerificationActivity.b0 = ut0Var;
        this.b0.setLoading(true);
        twoStepVerificationActivity.y0(new tt0(this, twoStepVerificationActivity, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v131, types: [android.widget.FrameLayout] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        bwa bwaVar;
        byte b = 1;
        if (this.a || !this.c) {
            bwa bwaVar2 = new bwa(context);
            this.f = bwaVar2;
            bwaVar2.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new d65(this));
            bwa bwaVar3 = this.f;
            bwaVar3.getClass();
            this.h = new g19((byte) 9, context, bwaVar3);
            bwaVar = this.f;
        } else {
            this.f = null;
            this.h = null;
            bwaVar = new FrameLayout(context);
        }
        FrameLayout frameLayout = bwaVar;
        frameLayout.setBackgroundColor(getThemedColor(p0c.U6));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        this.d = new z92(context, null, false, getResourceProvider());
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.b));
        this.d.k(Z1, true);
        this.simpleActionBar.setTitle(moc.r(Z1));
        boolean z7 = this.a;
        dxa dxaVar = this.simpleActionBar;
        if (z7) {
            dxaVar.setSubtitle(wi6.M0(2131752923, null));
        } else {
            dxaVar.setSubtitle(wi6.M0(2131752924, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        ebb ebbVar = (this.a || this.f == null) ? null : new ebb(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        this.L = ebbVar;
        if (this.a) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.M = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.M.setClipToPadding(false);
            ei9 ei9Var = new ei9(context, this.resourceProvider, this.f);
            this.O = ei9Var;
            ei9Var.setAdapter(new du0(this, context, ei9Var));
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.N = frameLayout3;
            frameLayout3.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            this.N.addView(ei9Var.n(-2, true), n6f.e(-1, 48, 48));
            this.M.addView(ei9Var, n6f.c(-1.0f, -1));
        } else if (ebbVar != null) {
            this.O = ebbVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1(b, context, z);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i = p0c.X5;
        r1c.h(i, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, bm.M(17.0f));
        jo joVar = new jo(context, false, true, true);
        this.U = joVar;
        joVar.setTypeface(bm.o());
        jo joVar2 = this.U;
        int i2 = p0c.A6;
        r1c.U(joVar2, i2, getResourceProvider());
        this.U.setTextSize(bm.M(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, n6f.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar3 = new jo(context, true, true, true);
        this.V = joVar3;
        joVar3.setGravity(17);
        jo joVar4 = this.V;
        int i3 = p0c.s6;
        r1c.U(joVar4, i3, getResourceProvider());
        this.V.setTextSize(bm.M(14.0f));
        this.R.addView(this.V, n6f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        bu0 bu0Var = new bu0(z6 ? 1 : 0, context, this);
        this.W = bu0Var;
        bu0Var.setText(wi6.M0(2131752928, null));
        this.W.setLeftPadding(bm.M(36.0f));
        cu0 cu0Var = new cu0(context, (byte) (z5 ? 1 : 0));
        this.a0 = cu0Var;
        cu0Var.setFocusable(false);
        r1c.X(this.a0, i2, getResourceProvider());
        this.a0.setCursorSize(bm.M(20.0f));
        this.a0.setCursorWidth(1.5f);
        this.a0.setBackground(null);
        this.a0.setTextSize(1, 18.0f);
        this.a0.setMaxLines(1);
        int M = bm.M(16.0f);
        this.a0.setPadding(bm.M(6.0f), M, M, M);
        byte b2 = 2;
        this.a0.setInputType(2);
        this.a0.setTypeface(Typeface.DEFAULT);
        r1c.C(this.a0, p0c.fg, getResourceProvider());
        r1c.y(this.a0, p0c.gg, getResourceProvider());
        this.a0.setGravity(wi6.a0 ? 5 : 3);
        this.a0.setOnFocusChangeListener(new yt0(this, z4 ? 1 : 0));
        this.a0.addTextChangedListener(new d7(this, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, n6f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, n6f.p(-1, -2, 1.0f, xw7.D1));
        this.W.e(this.a0);
        this.W.addView(linearLayout, n6f.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new t6(this, b2));
        this.R.addView(this.W, n6f.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        xb xbVar = new xb(context, true, getResourceProvider(), (byte) 3);
        xbVar.setRoundRadius(24);
        this.b0 = xbVar;
        xbVar.setEnabled(pk7.u1(this.currentAccount).n4.i3.f);
        this.b0.i(wi6.M0(2131752944, null), false, true);
        xb xbVar2 = this.b0;
        final boolean z8 = z3 ? 1 : 0;
        xbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: au0
            public final /* synthetic */ fu0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = z8;
                fu0 fu0Var = this.b;
                switch (b3) {
                    case 0:
                        fu0Var.A0();
                        break;
                    default:
                        fu0Var.r0(view);
                        break;
                }
            }
        });
        l61 l61Var = new l61(getResourceProvider(), context, true);
        l61Var.setRoundRadius(24);
        this.c0 = l61Var;
        l61Var.setEnabled(true);
        this.c0.i(wi6.M0(2131748036, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, n6f.p(-1, 48, 1.0f, xw7.D1));
        if (!this.c) {
            this.S.addView(new Space(context), n6f.p(8, 48, 0.0f, xw7.D1));
            this.S.addView(this.c0, n6f.p(-1, 48, 1.0f, xw7.D1));
        }
        this.R.addView(this.S, n6f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, z2 ? 1 : 0);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        r1c.h(i, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, bm.M(17.0f));
        jo joVar5 = new jo(context, false, true, true);
        this.g0 = joVar5;
        joVar5.setTypeface(bm.o());
        r1c.U(this.g0, i2, this.resourceProvider);
        this.g0.setTextSize(bm.M(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, n6f.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar6 = new jo(context, true, true, true);
        this.h0 = joVar6;
        joVar6.setGravity(17);
        r1c.U(this.h0, i3, this.resourceProvider);
        this.h0.setTextSize(bm.M(14.0f));
        this.e0.addView(this.h0, n6f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        l61 l61Var2 = new l61(this.resourceProvider, context, true);
        l61Var2.setRoundRadius(24);
        this.i0 = l61Var2;
        l61Var2.setEnabled(pk7.u1(this.currentAccount).n4.i3.f);
        final byte b3 = 1;
        this.i0.i(wi6.M0(this.c ? 2131748037 : 2131748013, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: au0
            public final /* synthetic */ fu0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                fu0 fu0Var = this.b;
                switch (b32) {
                    case 0:
                        fu0Var.A0();
                        break;
                    default:
                        fu0Var.r0(view);
                        break;
                }
            }
        });
        this.e0.addView(this.i0, n6f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        pmc pmcVar = new pmc(this, new vt0(this, (byte) 1), new st0(this), new yn0(this, (byte) 5));
        this.e = pmcVar;
        pmcVar.z1();
        pmc pmcVar2 = this.e;
        pmcVar2.g3.r = false;
        pmcVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        bwa bwaVar4 = this.f;
        pmc pmcVar3 = this.e;
        if (bwaVar4 != null) {
            getParentActivity();
            wh2 wh2Var = new wh2((Object) bwaVar4, (byte) 5);
            pmcVar3.f3 = wh2Var;
            pmcVar3.setLayoutManager(wh2Var);
            this.f.v(this.e, new st0(this));
            this.f.y(this.a ? this.M : this.L, this.O, new st0(this));
            FrameLayout frameLayout4 = this.N;
            this.f.z(frameLayout4);
            frameLayout4.setLayoutParams(n6f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout.addView(pmcVar3, n6f.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout;
        getBaseSimpleGlass().j(frameLayout, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        frameLayout.addView(this.r, frameLayout.indexOfChild(this.f != null ? this.N : this.simpleActionBar), n6f.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        mn0 mn0Var = new mn0(0, new st0(this), a73.h, 380L, false);
        this.s = mn0Var;
        bwa bwaVar5 = this.f;
        mn0Var.a(bwaVar5 != null && bwaVar5.f0, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            ebb ebbVar2 = this.L;
            x45 x45Var = this.glassEngine;
            if (ebbVar2 != null) {
                ebbVar2.setGlassEngine(x45Var);
            } else {
                x45Var.c(this.O);
            }
            getBaseSimpleGlass().p = new nh0(this, new fe(frameLayout, (byte) 1), (byte) 2);
            View view = this.N;
            qm0 c = getBaseSimpleGlass().c.c(view, null, false);
            c.q(v7e.m(this.resourceProvider));
            c.r(bm.M(9.66f));
            c.s(bm.M(18.0f));
            view.setBackground(c);
        }
        bm.F2(this.d.e);
        frameLayout.addView(this.d.e, n6f.e(42, 42, 53));
        m0();
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.I3 && ((Long) objArr[0]).longValue() == this.b) {
            n0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return bm.B(p0c.v0(null, p0c.X5, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        owc owcVar = this.O;
        if (owcVar == null || !owcVar.canScrollHorizontally(-1)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void m0() {
        if (this.e != null) {
            bm.z3(this.d.e, 0, ((a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
            pmc pmcVar = this.e;
            hx5 hx5Var = this.mSystemInsets;
            oh0.i(pmcVar, hx5Var.b, hx5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                bwa bwaVar = this.f;
                bwaVar.C();
                bwaVar.requestLayout();
                bwaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b + (this.f != null ? bm.M(44.0f) : 0);
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != currentActionBarHeight) {
                    layoutParams.height = currentActionBarHeight;
                    this.r.setLayoutParams(layoutParams);
                }
                z0();
            }
        }
    }

    public final void n0() {
        xl1 xl1Var;
        ArrayList arrayList;
        TLRPC.TL_payments_starsRevenueStats h = pu0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if ((h == null ? null : h.status) == this.x) {
                return;
            }
        }
        this.w = h;
        this.x = h == null ? null : h.status;
        if (h != null) {
            this.j0 = h.usd_rate;
            bdb g0 = pdb.g0(h.revenue_graph, wi6.M0(2131752938, null), 2, false);
            this.y = g0;
            if (g0 != null && (xl1Var = g0.d) != null && (arrayList = xl1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                bdb bdbVar = this.y;
                bdbVar.h = true;
                ((wl1) bdbVar.d.d.get(0)).g = p0c.hk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = h.status;
            x0(tL_starsRevenueStatus.available_balance, tL_starsRevenueStatus.next_withdrawal_at);
            pmc pmcVar = this.e;
            if (pmcVar != null) {
                bwa bwaVar = this.f;
                boolean z = bwaVar != null && bwaVar.f0;
                pmcVar.g3.O(bwaVar == null);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.I3);
        n0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.P = true;
        xw7.f(this.currentAccount).n(this, xw7.I3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            z92 z92Var = this.d;
            if (z92Var != null) {
                z92Var.i(p0c.v0(null, p0c.xj, false), p0c.v0(null, p0c.yj, false));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0(ArrayList arrayList) {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        this.n = -1;
        pu0 g = pu0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(ykc.h(2, this.u0, this.y));
            arrayList.add(ykc.D(-1, null));
            arrayList.add(ykc.b(wi6.M0(2131752937, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                pk1 pk1Var = this.E;
                pk1Var.a = false;
                pk1Var.g = true;
                TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus2.available_balance;
                pk1Var.i = starsAmount;
                pk1Var.h = "XTR";
                pk1Var.f = "USD";
                double d = starsAmount.amount;
                double d2 = this.j0;
                pk1Var.j = (long) (d * d2 * 100.0d);
                pk1 pk1Var2 = this.F;
                pk1Var2.a = false;
                pk1Var2.g = true;
                pk1Var2.i = tL_starsRevenueStatus2.current_balance;
                pk1Var2.h = "XTR";
                pk1Var2.j = (long) (r5.amount * d2 * 100.0d);
                pk1Var2.f = "USD";
                pk1 pk1Var3 = this.G;
                pk1Var3.a = false;
                pk1Var3.g = true;
                pk1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                pk1Var3.h = "XTR";
                pk1Var3.j = (long) (r5.amount * d2 * 100.0d);
                pk1Var3.f = "USD";
                x0(starsAmount, tL_starsRevenueStatus2.next_withdrawal_at);
                this.S.setVisibility(h.status.withdrawal_enabled ? 0 : 8);
            }
            arrayList.add(ykc.w(this.E));
            arrayList.add(ykc.w(this.F));
            arrayList.add(ykc.w(this.G));
            arrayList.add(ykc.D(-2, wi6.M0(this.c ? 2131745229 : 2131752935, null)));
            arrayList.add(ykc.b(wi6.M0(2131752947, null)));
            arrayList.add(ykc.j(1, this.R));
            arrayList.add(ykc.D(-3, this.K));
            if (this.c) {
                return;
            }
            if (getMessagesController().n4.R2.f) {
                arrayList.add(bc.i(2, p0c.u0(p0c.dk, this.resourceProvider), eb2.b0(wi6.M0(2131753132, null)), wi6.M0(2131753133, null)));
                arrayList.add(ykc.D(-4, null));
            }
            this.n = arrayList.size();
            arrayList.add(ykc.n(this.h, -2));
            return;
        }
        if (z) {
            TLRPC.TL_payments_starsRevenueStats j = g.j(this.b, true);
            byte b = 3;
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = bm.H2(bm.R2(wi6.a0(null, null, 2131753023, 50), -1, 3, new rt0(this, b), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(ykc.g(spannableStringBuilder));
            }
            bdb bdbVar = this.p0;
            if (bdbVar == null && j != null) {
                bdbVar = pdb.g0(j.top_hours_graph, wi6.M0(2131753025, null), 0, false);
                this.p0 = bdbVar;
                if (bdbVar != null) {
                    bdbVar.n = true;
                }
            }
            if (bdbVar != null && !bdbVar.l) {
                arrayList.add(ykc.h(5, this.u0, bdbVar));
                arrayList.add(ykc.D(-1, null));
            }
            bdb bdbVar2 = this.q0;
            if (bdbVar2 != null || j == null) {
                i = 2;
            } else {
                TL_stats.StatsGraph statsGraph = j.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j.usd_rate);
                }
                i = 2;
                bdbVar2 = pdb.g0(statsGraph, wi6.M0(2131753024, null), 2, false);
                this.q0 = bdbVar2;
            }
            if (bdbVar2 != null && !bdbVar2.l) {
                arrayList.add(ykc.h(i, this.u0, bdbVar2));
                arrayList.add(ykc.D(-2, null));
            }
            if (!this.o0 && j != null && (tL_starsRevenueStatus = j.status) != null) {
                double d3 = j.usd_rate;
                pk1 pk1Var4 = this.H;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                pk1Var4.d = j2;
                double d4 = j2 / 1.0E9d;
                long j3 = (long) (d4 * d3 * 100.0d);
                pk1Var4.e = j3;
                if (this.r0 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    this.r0 = decimalFormat;
                    i2 = 2;
                    decimalFormat.setMinimumFractionDigits(2);
                    this.r0.setMaximumFractionDigits(6);
                    this.r0.setGroupingUsed(false);
                } else {
                    i2 = 2;
                }
                DecimalFormat decimalFormat2 = this.r0;
                if (d4 <= 1.5d) {
                    i2 = 6;
                }
                decimalFormat2.setMaximumFractionDigits(i2);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sk1.L("TON " + this.r0.format(d4), this.g0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.f0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.g0.setText(spannableStringBuilder2);
                this.h0.setText("≈" + mj0.h().e(j3, "USD"));
                this.H.f = "USD";
                pk1 pk1Var5 = this.I;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                pk1Var5.d = j4;
                pk1Var5.e = (long) ((j4 / 1.0E9d) * d3 * 100.0d);
                pk1Var5.f = "USD";
                pk1 pk1Var6 = this.J;
                pk1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                pk1Var6.d = j5;
                pk1Var6.e = (long) ((j5 / 1.0E9d) * d3 * 100.0d);
                pk1Var6.f = "USD";
                this.o0 = true;
                this.i0.setVisibility((tL_starsRevenueStatus3.available_balance.amount <= 0 || !tL_starsRevenueStatus3.withdrawal_enabled) ? 8 : 0);
            }
            if (this.o0) {
                arrayList.add(ykc.b(wi6.M0(2131753012, null)));
                arrayList.add(ykc.w(this.H));
                arrayList.add(ykc.w(this.I));
                arrayList.add(ykc.w(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = bm.H2(bm.R2(wi6.M0(2131753008, null), -1, 3, new rt0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(ykc.D(-4, spannableStringBuilder3));
            }
            arrayList.add(ykc.b(wi6.M0(2131753029, null)));
            arrayList.add(ykc.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = bm.H2(bm.R2(wi6.M0(pk7.u1(this.currentAccount).n4.i3.f ? 2131753028 : 2131753026, null), -1, 3, new rt0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(ykc.D(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(ykc.n(this.h, -2));
        }
    }

    public final void q0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod_payments_getStarsRevenueWithdrawalUrl tLMethod_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = znc.h(this.currentAccount).f();
        if (parentActivity == null || f == null) {
            return;
        }
        long j2 = this.b;
        if (z) {
            tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
            tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = false;
            tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = pk7.u1(this.currentAccount).l1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            tLMethod_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
            tLMethod_payments_getStarsRevenueWithdrawalUrl.amount = j;
        } else {
            tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
            tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = true;
            tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = pk7.u1(this.currentAccount).l1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_payments_getStarsRevenueWithdrawalUrl, new wt0(this, twoStepVerificationActivity, parentActivity, z, j));
    }

    public final void r0(View view) {
        if (!view.isEnabled() || this.i0.R) {
            return;
        }
        if (this.c && f85.c(this.currentAccount)) {
            f85.g(this, this.H.d, new vt0(this, (byte) 0));
            return;
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
        twoStepVerificationActivity.Z = (byte) 1;
        twoStepVerificationActivity.b0 = oVar;
        this.i0.setLoading(true);
        twoStepVerificationActivity.y0(new tt0(this, twoStepVerificationActivity, (byte) 0));
    }

    public final void s0(Context context, View view) {
        if (view.isEnabled()) {
            l61 l61Var = this.c0;
            if (l61Var.R) {
                return;
            }
            l61Var.setLoading(true);
            TLMethod_payments_getStarsRevenueAdsAccountUrl tLMethod_payments_getStarsRevenueAdsAccountUrl = new TLMethod_payments_getStarsRevenueAdsAccountUrl();
            tLMethod_payments_getStarsRevenueAdsAccountUrl.peer = pk7.u1(this.currentAccount).l1(this.b);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_payments_getStarsRevenueAdsAccountUrl, new km(this, context, (byte) 5));
        }
    }

    public final void t0() {
        showDialog(sk1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void u0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        if (tL_error == null) {
            twoStepVerificationActivity.u0();
            twoStepVerificationActivity.finishFragment();
            if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
                s11.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
                return;
            } else {
                if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                    this.Y = true;
                    s11.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
                    return;
                }
                return;
            }
        }
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new wf7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
                twoStepVerificationActivity.finishFragment();
            }
            j41.e0(tL_error);
            return;
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.u0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = wi6.M0(2131751253, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(activity);
        int i2 = p0c.d5;
        r1c.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((wi6.a0 ? 5 : 3) | 48);
        textView.setText(bm.W2(wi6.M0(2131742238, null)));
        linearLayout.addView(textView, n6f.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, n6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(wi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), wi6.a0 ? 0 : bm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(activity);
        r1c.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((wi6.a0 ? 5 : 3) | 48);
        textView2.setText(bm.W2(wi6.M0(2131751256, null)));
        if (wi6.a0) {
            linearLayout2.addView(textView2, n6f.o(-1, -2));
            linearLayout2.addView(imageView, n6f.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, n6f.o(-2, -2));
            linearLayout2.addView(textView2, n6f.o(-1, -2));
        }
        LinearLayout k = xu2.k(activity, 0);
        linearLayout.addView(k, n6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(wi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), wi6.a0 ? 0 : bm.M(11.0f), 0);
        r1c.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(activity);
        r1c.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((wi6.a0 ? 5 : 3) | 48);
        textView3.setText(bm.W2(wi6.M0(2131751255, null)));
        if (wi6.a0) {
            k.addView(textView3, n6f.o(-1, -2));
            i = 5;
            k.addView(imageView2, n6f.r(-2, -2, 5));
        } else {
            i = 5;
            k.addView(imageView2, n6f.o(-2, -2));
            k.addView(textView3, n6f.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(wi6.M0(2131751247, null), new st0(this));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        } else {
            TextView textView4 = new TextView(activity);
            r1c.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            nu9.q(textView4, (wi6.a0 ? i : 3) | 48, null, 2131751254);
            linearLayout.addView(textView4, n6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(wi6.M0(2131747424, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(deVar);
        } else {
            showDialog(deVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        b41.e();
        TLRPC.TL_payments_starsRevenueStats h = pu0.g(this.currentAccount).h(this.b, false);
        long j = h == null ? 0L : h.status.available_balance.amount;
        if (j < getMessagesController().n4.F2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().n4.F2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        cu0 cu0Var = this.a0;
        cu0Var.setSelection(cu0Var.getText().length());
        this.X = false;
        rt0 rt0Var = this.t0;
        bm.r(rt0Var);
        rt0Var.run();
    }

    public final void w0(ykc ykcVar) {
        boolean J = ykcVar.J(yab.class);
        Object obj = ykcVar.H;
        if (J) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            k0c resourceProvider = getResourceProvider();
            fbb.m1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
            return;
        }
        if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            sk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) ykcVar.H, this.b, this.resourceProvider);
        } else if (ykcVar.d == 2) {
            presentFragment(new wh1(this.b));
        }
    }

    public final void x0(TL_stars.StarsAmount starsAmount, int i) {
        if (this.U == null || this.V == null) {
            return;
        }
        long j = (long) (this.j0 * starsAmount.amount * 100.0d);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fbb.c1(false, TextUtils.concat("XTR ", fbb.I0(starsAmount, 0.8f, ' ')), 1.0f, null));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
        }
        this.U.setText(spannableStringBuilder);
        this.V.setText("≈" + mj0.h().e(j, "USD"));
        this.W.setVisibility(j > 0 ? 0 : 8);
        if (this.Y) {
            this.X = true;
            cu0 cu0Var = this.a0;
            long j2 = starsAmount.amount;
            this.Z = j2;
            cu0Var.setText(Long.toString(j2));
            cu0 cu0Var2 = this.a0;
            cu0Var2.setSelection(cu0Var2.getText().length());
            this.X = false;
            this.b0.setEnabled(this.Z > 0);
        }
        this.Q = i;
        rt0 rt0Var = this.t0;
        bm.r(rt0Var);
        rt0Var.run();
    }

    public final void z0() {
        View view = this.r;
        if (view == null) {
            return;
        }
        mn0 mn0Var = this.s;
        view.setTranslationY(this.f != null ? (-(1.0f - (mn0Var == null ? 0.0f : mn0Var.e))) * bm.M(44.0f) : 0.0f);
    }
}
