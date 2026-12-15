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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ju0 extends e implements nv7 {
    public final sk1 E;
    public final sk1 F;
    public final sk1 G;
    public final sk1 H;
    public final sk1 I;
    public final sk1 J;
    public final SpannableStringBuilder K;
    public i9b L;
    public FrameLayout M;
    public FrameLayout N;
    public dtc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public jo U;
    public jo V;
    public fu0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public gu0 a0;
    public final long b;
    public xb b0;
    public final boolean c;
    public o61 c0;
    public aa2 d;
    public final ip2[] d0;
    public wjc e;
    public u1 e0;
    public hua f;
    public RelativeSizeSpan f0;
    public jo g0;
    public pz8 h;
    public jo h0;
    public o61 i0;
    public double j0;
    public e41 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public ebb p0;
    public ebb q0;
    public View r;
    public DecimalFormat r0;
    public on0 s;
    public SpannableStringBuilder s0;
    public final vt0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public ebb y;

    /* JADX WARN: Multi-variable type inference failed */
    public ju0(int i, long j) {
        super(null);
        this.n = -1;
        this.E = sk1.a("XTR", hi6.M0(2131752936, null));
        this.F = sk1.a("XTR", hi6.M0(2131752934, null));
        this.G = sk1.a("XTR", hi6.M0(2131752933, null));
        this.H = sk1.a("TON", hi6.M0(2131753011, null));
        this.I = sk1.a("TON", hi6.M0(2131753010, null));
        this.J = sk1.a("TON", hi6.M0(2131753009, null));
        this.X = false;
        this.Y = true;
        this.d0 = new ip2[1];
        this.t0 = new vt0(this, (byte) 0);
        this.u0 = -1;
        this.a = i;
        this.b = j;
        boolean z = j == getUserConfig().e();
        this.c = z;
        if (i == 0) {
            tu0.g(this.currentAccount).r(j);
            if (!z) {
                tu0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            tu0 g = tu0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            g.j(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
        }
        this.K = bm.G2(bm.Q2(z ? hi6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().n4.z2.f()) : hi6.M0(2131752932, null), -1, 0, new vt0(this, (byte) 2), null), true);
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
        return hi6.a0(null, null, 2131746964, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public final void A0() {
        xb xbVar = this.b0;
        if (!xbVar.e0 || xbVar.R) {
            return;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 1;
        if (this.Q > currentTime) {
            this.k0 = m41.b0(this).Q(R.raw.timer_3, 36, bm.V2(hi6.a0(null, null, 2131752927, y0(this.Q - currentTime)))).j();
            return;
        }
        if (this.Z < getMessagesController().n4.z2.f()) {
            m41.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate(), bm.Q2(hi6.G((int) getMessagesController().n4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new vt0(this, b), null)).j();
            return;
        }
        long j = this.Z;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        yt0 yt0Var = new yt0((Object) this, j, (Object) twoStepVerificationActivity, (byte) 0);
        twoStepVerificationActivity.Z = (byte) 1;
        twoStepVerificationActivity.b0 = yt0Var;
        this.b0.setLoading(true);
        twoStepVerificationActivity.y0(new xt0(this, twoStepVerificationActivity, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v131, types: [android.widget.FrameLayout] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        hua huaVar;
        byte b = 1;
        if (this.a || !this.c) {
            hua huaVar2 = new hua(context);
            this.f = huaVar2;
            huaVar2.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new pv2(this));
            hua huaVar3 = this.f;
            huaVar3.getClass();
            this.h = new pz8((byte) 9, context, huaVar3);
            huaVar = this.f;
        } else {
            this.f = null;
            this.h = null;
            huaVar = new FrameLayout(context);
        }
        FrameLayout frameLayout = huaVar;
        frameLayout.setBackgroundColor(getThemedColor(cyb.U6));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        this.d = new aa2(context, null, false, getResourceProvider());
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.b));
        this.d.k(X1, true);
        this.simpleActionBar.setTitle(rlc.r(X1));
        boolean z7 = this.a;
        bva bvaVar = this.simpleActionBar;
        if (z7) {
            bvaVar.setSubtitle(hi6.M0(2131752923, null));
        } else {
            bvaVar.setSubtitle(hi6.M0(2131752924, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        i9b i9bVar = (this.a || this.f == null) ? null : new i9b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        this.L = i9bVar;
        if (this.a) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.M = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.M.setClipToPadding(false);
            gg9 gg9Var = new gg9(context, this.resourceProvider, this.f);
            this.O = gg9Var;
            gg9Var.setAdapter(new hu0(this, context, gg9Var));
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.N = frameLayout3;
            frameLayout3.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            this.N.addView(gg9Var.l(-2, true), h3f.e(-1, 48, 48));
            this.M.addView(gg9Var, h3f.c(-1.0f, -1));
        } else if (i9bVar != null) {
            this.O = i9bVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1(b, context, z);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i = cyb.X5;
        ezb.h(i, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, bm.M(17.0f));
        jo joVar = new jo(context, false, true, true);
        this.U = joVar;
        joVar.setTypeface(bm.o());
        jo joVar2 = this.U;
        int i2 = cyb.A6;
        ezb.U(joVar2, i2, getResourceProvider());
        this.U.setTextSize(bm.M(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, h3f.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar3 = new jo(context, true, true, true);
        this.V = joVar3;
        joVar3.setGravity(17);
        jo joVar4 = this.V;
        int i3 = cyb.s6;
        ezb.U(joVar4, i3, getResourceProvider());
        this.V.setTextSize(bm.M(14.0f));
        this.R.addView(this.V, h3f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        fu0 fu0Var = new fu0(z6 ? 1 : 0, context, this);
        this.W = fu0Var;
        fu0Var.setText(hi6.M0(2131752928, null));
        this.W.setLeftPadding(bm.M(36.0f));
        gu0 gu0Var = new gu0(context, (byte) (z5 ? 1 : 0));
        this.a0 = gu0Var;
        gu0Var.setFocusable(false);
        ezb.X(this.a0, i2, getResourceProvider());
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
        ezb.C(this.a0, cyb.fg, getResourceProvider());
        ezb.y(this.a0, cyb.gg, getResourceProvider());
        this.a0.setGravity(hi6.a0 ? 5 : 3);
        this.a0.setOnFocusChangeListener(new cu0(this, z4 ? 1 : 0));
        this.a0.addTextChangedListener(new d7(this, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, h3f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, h3f.p(-1, -2, 1.0f, rv7.D1));
        this.W.e(this.a0);
        this.W.addView(linearLayout, h3f.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new t6(this, b2));
        this.R.addView(this.W, h3f.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        xb xbVar = new xb(context, true, getResourceProvider(), (byte) 3);
        xbVar.setRoundRadius(24);
        this.b0 = xbVar;
        xbVar.setEnabled(lj7.s1(this.currentAccount).n4.c3.f);
        this.b0.i(hi6.M0(2131752944, null), false, true);
        xb xbVar2 = this.b0;
        final boolean z8 = z3 ? 1 : 0;
        xbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: eu0
            public final /* synthetic */ ju0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = z8;
                ju0 ju0Var = this.b;
                switch (b3) {
                    case 0:
                        ju0Var.A0();
                        break;
                    default:
                        ju0Var.r0(view);
                        break;
                }
            }
        });
        o61 o61Var = new o61(getResourceProvider(), context, true);
        o61Var.setRoundRadius(24);
        this.c0 = o61Var;
        o61Var.setEnabled(true);
        this.c0.i(hi6.M0(2131748085, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, h3f.p(-1, 48, 1.0f, rv7.D1));
        if (!this.c) {
            this.S.addView(new Space(context), h3f.p(8, 48, 0.0f, rv7.D1));
            this.S.addView(this.c0, h3f.p(-1, 48, 1.0f, rv7.D1));
        }
        this.R.addView(this.S, h3f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, z2 ? 1 : 0);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        ezb.h(i, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, bm.M(17.0f));
        jo joVar5 = new jo(context, false, true, true);
        this.g0 = joVar5;
        joVar5.setTypeface(bm.o());
        ezb.U(this.g0, i2, this.resourceProvider);
        this.g0.setTextSize(bm.M(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, h3f.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar6 = new jo(context, true, true, true);
        this.h0 = joVar6;
        joVar6.setGravity(17);
        ezb.U(this.h0, i3, this.resourceProvider);
        this.h0.setTextSize(bm.M(14.0f));
        this.e0.addView(this.h0, h3f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        o61 o61Var2 = new o61(this.resourceProvider, context, true);
        o61Var2.setRoundRadius(24);
        this.i0 = o61Var2;
        o61Var2.setEnabled(lj7.s1(this.currentAccount).n4.c3.f);
        final byte b3 = 1;
        this.i0.i(hi6.M0(this.c ? 2131748086 : 2131748062, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: eu0
            public final /* synthetic */ ju0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                ju0 ju0Var = this.b;
                switch (b32) {
                    case 0:
                        ju0Var.A0();
                        break;
                    default:
                        ju0Var.r0(view);
                        break;
                }
            }
        });
        this.e0.addView(this.i0, h3f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        wjc wjcVar = new wjc(this, new zt0(this, (byte) 1), new wt0(this), new ao0(this, (byte) 5));
        this.e = wjcVar;
        wjcVar.y1();
        wjc wjcVar2 = this.e;
        wjcVar2.h3.r = false;
        wjcVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        hua huaVar4 = this.f;
        wjc wjcVar3 = this.e;
        if (huaVar4 != null) {
            getParentActivity();
            wh2 wh2Var = new wh2((Object) huaVar4, (byte) 5);
            wjcVar3.g3 = wh2Var;
            wjcVar3.setLayoutManager(wh2Var);
            this.f.v(this.e, new wt0(this));
            this.f.y(this.a ? this.M : this.L, this.O, new wt0(this));
            FrameLayout frameLayout4 = this.N;
            this.f.z(frameLayout4);
            frameLayout4.setLayoutParams(h3f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout.addView(wjcVar3, h3f.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout;
        getBaseSimpleGlass().j(frameLayout, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        frameLayout.addView(this.r, frameLayout.indexOfChild(this.f != null ? this.N : this.simpleActionBar), h3f.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        on0 on0Var = new on0(0, new wt0(this), f73.h, 380L, false);
        this.s = on0Var;
        hua huaVar5 = this.f;
        on0Var.a(huaVar5 != null && huaVar5.f0, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            i9b i9bVar2 = this.L;
            l45 l45Var = this.glassEngine;
            if (i9bVar2 != null) {
                i9bVar2.setGlassEngine(l45Var);
            } else {
                l45Var.c(this.O);
            }
            getBaseSimpleGlass().p = new nh0(this, new fe(frameLayout, (byte) 1), (byte) 2);
            View view = this.N;
            rm0 c = getBaseSimpleGlass().c.c(view, null, false);
            c.q(q4e.l(this.resourceProvider));
            c.r(bm.M(9.66f));
            c.s(bm.M(18.0f));
            view.setBackground(c);
        }
        bm.E2(this.d.e);
        frameLayout.addView(this.d.e, h3f.e(42, 42, 53));
        n0();
        return this.fragmentView;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.F3 && ((Long) objArr[0]).longValue() == this.b) {
            o0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return bm.B(cyb.v0(null, cyb.X5, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        dtc dtcVar = this.O;
        if (dtcVar == null || !dtcVar.canScrollHorizontally(-1)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void n0() {
        if (this.e != null) {
            bm.y3(this.d.e, 0, ((a.getCurrentActionBarHeight() - bm.M(42.0f)) / 2) + this.mSystemInsets.b, bm.M(6.0f), 0);
            wjc wjcVar = this.e;
            uw5 uw5Var = this.mSystemInsets;
            oh0.i(wjcVar, uw5Var.b, uw5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                hua huaVar = this.f;
                huaVar.C();
                huaVar.requestLayout();
                huaVar.invalidate();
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

    public final void o0() {
        am1 am1Var;
        ArrayList arrayList;
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if ((h == null ? null : h.status) == this.x) {
                return;
            }
        }
        this.w = h;
        this.x = h == null ? null : h.status;
        if (h != null) {
            this.j0 = h.usd_rate;
            ebb h0 = sbb.h0(h.revenue_graph, hi6.M0(2131752938, null), 2, false);
            this.y = h0;
            if (h0 != null && (am1Var = h0.d) != null && (arrayList = am1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                ebb ebbVar = this.y;
                ebbVar.h = true;
                ((zl1) ebbVar.d.d.get(0)).g = cyb.hk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = h.status;
            x0(tL_starsRevenueStatus.available_balance, tL_starsRevenueStatus.next_withdrawal_at);
            wjc wjcVar = this.e;
            if (wjcVar != null) {
                hua huaVar = this.f;
                boolean z = huaVar != null && huaVar.f0;
                wjcVar.h3.O(huaVar == null);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rv7.f(this.currentAccount).b(this, rv7.F3);
        o0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.P = true;
        rv7.f(this.currentAccount).n(this, rv7.F3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        n0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            aa2 aa2Var = this.d;
            if (aa2Var != null) {
                aa2Var.i(cyb.v0(null, cyb.xj, false), cyb.v0(null, cyb.yj, false));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void p0(ArrayList arrayList) {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        this.n = -1;
        tu0 g = tu0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(gic.h(2, this.u0, this.y));
            arrayList.add(gic.D(-1, null));
            arrayList.add(gic.b(hi6.M0(2131752937, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                sk1 sk1Var = this.E;
                sk1Var.a = false;
                sk1Var.g = true;
                TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus2.available_balance;
                sk1Var.i = starsAmount;
                sk1Var.h = "XTR";
                sk1Var.f = "USD";
                double d = starsAmount.amount;
                double d2 = this.j0;
                sk1Var.j = (long) (d * d2 * 100.0d);
                sk1 sk1Var2 = this.F;
                sk1Var2.a = false;
                sk1Var2.g = true;
                sk1Var2.i = tL_starsRevenueStatus2.current_balance;
                sk1Var2.h = "XTR";
                sk1Var2.j = (long) (r5.amount * d2 * 100.0d);
                sk1Var2.f = "USD";
                sk1 sk1Var3 = this.G;
                sk1Var3.a = false;
                sk1Var3.g = true;
                sk1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                sk1Var3.h = "XTR";
                sk1Var3.j = (long) (r5.amount * d2 * 100.0d);
                sk1Var3.f = "USD";
                x0(starsAmount, tL_starsRevenueStatus2.next_withdrawal_at);
                this.S.setVisibility(h.status.withdrawal_enabled ? 0 : 8);
            }
            arrayList.add(gic.w(this.E));
            arrayList.add(gic.w(this.F));
            arrayList.add(gic.w(this.G));
            arrayList.add(gic.D(-2, hi6.M0(this.c ? 2131745279 : 2131752935, null)));
            arrayList.add(gic.b(hi6.M0(2131752947, null)));
            arrayList.add(gic.j(1, this.R));
            arrayList.add(gic.D(-3, this.K));
            if (this.c) {
                return;
            }
            if (getMessagesController().n4.L2.f) {
                arrayList.add(bc.i(2, cyb.u0(cyb.dk, this.resourceProvider), fb2.c0(hi6.M0(2131753132, null)), hi6.M0(2131753133, null)));
                arrayList.add(gic.D(-4, null));
            }
            this.n = arrayList.size();
            arrayList.add(gic.n(this.h, -2));
            return;
        }
        if (z) {
            TLRPC.TL_payments_starsRevenueStats j = g.j(this.b, true);
            byte b = 3;
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = bm.G2(bm.Q2(hi6.a0(null, null, 2131753023, 50), -1, 3, new vt0(this, b), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(gic.g(spannableStringBuilder));
            }
            ebb ebbVar = this.p0;
            if (ebbVar == null && j != null) {
                ebbVar = sbb.h0(j.top_hours_graph, hi6.M0(2131753025, null), 0, false);
                this.p0 = ebbVar;
                if (ebbVar != null) {
                    ebbVar.n = true;
                }
            }
            if (ebbVar != null && !ebbVar.l) {
                arrayList.add(gic.h(5, this.u0, ebbVar));
                arrayList.add(gic.D(-1, null));
            }
            ebb ebbVar2 = this.q0;
            if (ebbVar2 != null || j == null) {
                i = 2;
            } else {
                TL_stats.StatsGraph statsGraph = j.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j.usd_rate);
                }
                i = 2;
                ebbVar2 = sbb.h0(statsGraph, hi6.M0(2131753024, null), 2, false);
                this.q0 = ebbVar2;
            }
            if (ebbVar2 != null && !ebbVar2.l) {
                arrayList.add(gic.h(i, this.u0, ebbVar2));
                arrayList.add(gic.D(-2, null));
            }
            if (!this.o0 && j != null && (tL_starsRevenueStatus = j.status) != null) {
                double d3 = j.usd_rate;
                sk1 sk1Var4 = this.H;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                sk1Var4.d = j2;
                double d4 = j2 / 1.0E9d;
                long j3 = (long) (d4 * d3 * 100.0d);
                sk1Var4.e = j3;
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
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(vk1.L("TON " + this.r0.format(d4), this.g0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.f0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.g0.setText(spannableStringBuilder2);
                this.h0.setText("≈" + mj0.h().e(j3, "USD"));
                this.H.f = "USD";
                sk1 sk1Var5 = this.I;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                sk1Var5.d = j4;
                sk1Var5.e = (long) ((j4 / 1.0E9d) * d3 * 100.0d);
                sk1Var5.f = "USD";
                sk1 sk1Var6 = this.J;
                sk1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                sk1Var6.d = j5;
                sk1Var6.e = (long) ((j5 / 1.0E9d) * d3 * 100.0d);
                sk1Var6.f = "USD";
                this.o0 = true;
                this.i0.setVisibility((tL_starsRevenueStatus3.available_balance.amount <= 0 || !tL_starsRevenueStatus3.withdrawal_enabled) ? 8 : 0);
            }
            if (this.o0) {
                arrayList.add(gic.b(hi6.M0(2131753012, null)));
                arrayList.add(gic.w(this.H));
                arrayList.add(gic.w(this.I));
                arrayList.add(gic.w(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = bm.G2(bm.Q2(hi6.M0(2131753008, null), -1, 3, new vt0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(gic.D(-4, spannableStringBuilder3));
            }
            arrayList.add(gic.b(hi6.M0(2131753029, null)));
            arrayList.add(gic.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = bm.G2(bm.Q2(hi6.M0(lj7.s1(this.currentAccount).n4.c3.f ? 2131753028 : 2131753026, null), -1, 3, new vt0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(gic.D(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(gic.n(this.h, -2));
        }
    }

    public final void q0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = dlc.h(this.currentAccount).f();
        if (parentActivity == null || f == null) {
            return;
        }
        long j2 = this.b;
        if (z) {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = lj7.s1(this.currentAccount).j1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
            tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
        } else {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = lj7.s1(this.currentAccount).j1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new au0(this, twoStepVerificationActivity, parentActivity, z, j));
    }

    public final void r0(View view) {
        if (!view.isEnabled() || this.i0.R) {
            return;
        }
        if (this.c && u75.c(this.currentAccount)) {
            u75.g(this, this.H.d, new zt0(this, (byte) 0));
            return;
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
        twoStepVerificationActivity.Z = (byte) 1;
        twoStepVerificationActivity.b0 = oVar;
        this.i0.setLoading(true);
        twoStepVerificationActivity.y0(new xt0(this, twoStepVerificationActivity, (byte) 0));
    }

    public final void s0(Context context, View view) {
        if (view.isEnabled()) {
            o61 o61Var = this.c0;
            if (o61Var.R) {
                return;
            }
            o61Var.setLoading(true);
            TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
            tL_payments_getStarsRevenueAdsAccountUrl.peer = lj7.s1(this.currentAccount).j1(this.b);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new km(this, context, (byte) 5));
        }
    }

    public final void t0() {
        showDialog(vk1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void u0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        if (tL_error == null) {
            twoStepVerificationActivity.u0();
            twoStepVerificationActivity.finishFragment();
            if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
                v11.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
                return;
            } else {
                if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                    this.Y = true;
                    v11.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
                    return;
                }
                return;
            }
        }
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new qe7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
                twoStepVerificationActivity.finishFragment();
            }
            m41.e0(tL_error);
            return;
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.u0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = hi6.M0(2131751256, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(activity);
        int i2 = cyb.d5;
        ezb.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((hi6.a0 ? 5 : 3) | 48);
        textView.setText(bm.V2(hi6.M0(2131742321, null)));
        linearLayout.addView(textView, h3f.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, h3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(hi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), hi6.a0 ? 0 : bm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ezb.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(activity);
        ezb.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((hi6.a0 ? 5 : 3) | 48);
        textView2.setText(bm.V2(hi6.M0(2131751259, null)));
        if (hi6.a0) {
            linearLayout2.addView(textView2, h3f.o(-1, -2));
            linearLayout2.addView(imageView, h3f.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, h3f.o(-2, -2));
            linearLayout2.addView(textView2, h3f.o(-1, -2));
        }
        LinearLayout k = zu2.k(activity, 0);
        linearLayout.addView(k, h3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(hi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), hi6.a0 ? 0 : bm.M(11.0f), 0);
        ezb.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(activity);
        ezb.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((hi6.a0 ? 5 : 3) | 48);
        textView3.setText(bm.V2(hi6.M0(2131751258, null)));
        if (hi6.a0) {
            k.addView(textView3, h3f.o(-1, -2));
            i = 5;
            k.addView(imageView2, h3f.r(-2, -2, 5));
        } else {
            i = 5;
            k.addView(imageView2, h3f.o(-2, -2));
            k.addView(textView3, h3f.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(hi6.M0(2131751250, null), new wt0(this));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
        } else {
            TextView textView4 = new TextView(activity);
            ezb.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            ps9.p(textView4, (hi6.a0 ? i : 3) | 48, null, 2131751257);
            linearLayout.addView(textView4, h3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(hi6.M0(2131747473, null), null);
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
        e41.e();
        TLRPC.TL_payments_starsRevenueStats h = tu0.g(this.currentAccount).h(this.b, false);
        long j = h == null ? 0L : h.status.available_balance.amount;
        if (j < getMessagesController().n4.z2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().n4.z2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        gu0 gu0Var = this.a0;
        gu0Var.setSelection(gu0Var.getText().length());
        this.X = false;
        vt0 vt0Var = this.t0;
        bm.r(vt0Var);
        vt0Var.run();
    }

    public final void w0(gic gicVar) {
        boolean J = gicVar.J(c9b.class);
        Object obj = gicVar.H;
        if (J) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            yxb resourceProvider = getResourceProvider();
            j9b.m1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
            return;
        }
        if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            vk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) gicVar.H, this.b, this.resourceProvider);
        } else if (gicVar.d == 2) {
            presentFragment(new zh1(this.b));
        }
    }

    public final void x0(TL_stars.StarsAmount starsAmount, int i) {
        if (this.U == null || this.V == null) {
            return;
        }
        long j = (long) (this.j0 * starsAmount.amount * 100.0d);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j9b.c1(false, TextUtils.concat("XTR ", j9b.I0(starsAmount, 0.8f, ' ')), 1.0f, null));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
        }
        this.U.setText(spannableStringBuilder);
        this.V.setText("≈" + mj0.h().e(j, "USD"));
        this.W.setVisibility(j > 0 ? 0 : 8);
        if (this.Y) {
            this.X = true;
            gu0 gu0Var = this.a0;
            long j2 = starsAmount.amount;
            this.Z = j2;
            gu0Var.setText(Long.toString(j2));
            gu0 gu0Var2 = this.a0;
            gu0Var2.setSelection(gu0Var2.getText().length());
            this.X = false;
            this.b0.setEnabled(this.Z > 0);
        }
        this.Q = i;
        vt0 vt0Var = this.t0;
        bm.r(vt0Var);
        vt0Var.run();
    }

    public final void z0() {
        View view = this.r;
        if (view == null) {
            return;
        }
        on0 on0Var = this.s;
        view.setTranslationY(this.f != null ? (-(1.0f - (on0Var == null ? 0.0f : on0Var.e))) * bm.M(44.0f) : 0.0f);
    }
}
