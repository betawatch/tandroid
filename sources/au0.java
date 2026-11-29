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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class au0 extends e implements kp7 {
    public final gk1 E;
    public final gk1 F;
    public final gk1 G;
    public final gk1 H;
    public final gk1 I;
    public final gk1 J;
    public final SpannableStringBuilder K;
    public g2b L;
    public FrameLayout M;
    public FrameLayout N;
    public xlc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public jo U;
    public jo V;
    public xt0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public wc a0;
    public final long b;
    public ub b0;
    public final boolean c;
    public c61 c0;
    public i92 d;
    public final do2[] d0;
    public scc e;
    public u1 e0;
    public rna f;
    public RelativeSizeSpan f0;
    public jo g0;
    public fi9 h;
    public jo h0;
    public c61 i0;
    public double j0;
    public v31 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public c4b p0;
    public c4b q0;
    public View r;
    public DecimalFormat r0;
    public fn0 s;
    public SpannableStringBuilder s0;
    public final nt0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public c4b y;

    /* JADX WARN: Multi-variable type inference failed */
    public au0(int i, long j) {
        super(null);
        this.n = -1;
        this.E = gk1.a("XTR", nd6.M0(2131752910, null));
        this.F = gk1.a("XTR", nd6.M0(2131752908, null));
        this.G = gk1.a("XTR", nd6.M0(2131752907, null));
        this.H = gk1.a("TON", nd6.M0(2131752985, null));
        this.I = gk1.a("TON", nd6.M0(2131752984, null));
        this.J = gk1.a("TON", nd6.M0(2131752983, null));
        this.X = false;
        this.Y = true;
        this.d0 = new do2[1];
        this.t0 = new nt0(this, (byte) 0);
        this.u0 = -1;
        this.a = i;
        this.b = j;
        boolean z = j == getUserConfig().e();
        this.c = z;
        if (i == 0) {
            ku0.g(this.currentAccount).r(j);
            if (!z) {
                ku0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            ku0 g = ku0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            g.j(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
        }
        this.K = hm.D2(hm.N2(z ? nd6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().m4.y2.f()) : nd6.M0(2131752906, null), -1, 0, new nt0(this, (byte) 2), null), true);
    }

    public static String x0(int i) {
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
        return nd6.a0(null, null, 2131747017, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v131, types: [android.widget.FrameLayout] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        rna rnaVar;
        byte b = 1;
        if (this.a || !this.c) {
            rna rnaVar2 = new rna(context);
            this.f = rnaVar2;
            rnaVar2.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new p15(this));
            rna rnaVar3 = this.f;
            rnaVar3.getClass();
            this.h = new fi9((byte) 7, context, rnaVar3);
            rnaVar = this.f;
        } else {
            this.f = null;
            this.h = null;
            rnaVar = new FrameLayout(context);
        }
        FrameLayout frameLayout = rnaVar;
        frameLayout.setBackgroundColor(getThemedColor(brb.a7));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        this.d = new i92(context, null, false, getResourceProvider());
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.b));
        this.d.k(Y1, true);
        this.simpleActionBar.setTitle(nec.r(Y1));
        boolean z6 = this.a;
        eoa eoaVar = this.simpleActionBar;
        if (z6) {
            eoaVar.setSubtitle(nd6.M0(2131752897, null));
        } else {
            eoaVar.setSubtitle(nd6.M0(2131752898, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 10));
        this.simpleActionBar.setBackground(null);
        g2b g2bVar = (this.a || this.f == null) ? null : new g2b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        this.L = g2bVar;
        if (this.a) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.M = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.M.setClipToPadding(false);
            y99 y99Var = new y99(context, this.resourceProvider, this.f);
            this.O = y99Var;
            y99Var.setAdapter(new yt0(this, context, y99Var));
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.N = frameLayout3;
            frameLayout3.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
            this.N.addView(y99Var.l(-2, true), dve.e(-1, 48, 48));
            this.M.addView(y99Var, dve.c(-1.0f, -1));
        } else if (g2bVar != null) {
            this.O = g2bVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1(b, context, z);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i = brb.d6;
        asb.h(i, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, hm.L(17.0f));
        jo joVar = new jo(context, false, true, true);
        this.U = joVar;
        joVar.setTypeface(hm.o());
        jo joVar2 = this.U;
        int i2 = brb.G6;
        asb.U(joVar2, i2, getResourceProvider());
        this.U.setTextSize(hm.L(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, dve.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar3 = new jo(context, true, true, true);
        this.V = joVar3;
        joVar3.setGravity(17);
        jo joVar4 = this.V;
        int i3 = brb.y6;
        asb.U(joVar4, i3, getResourceProvider());
        this.V.setTextSize(hm.L(14.0f));
        this.R.addView(this.V, dve.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        xt0 xt0Var = new xt0(z5 ? 1 : 0, context, this);
        this.W = xt0Var;
        xt0Var.setText(nd6.M0(2131752902, null));
        this.W.setLeftPadding(hm.L(36.0f));
        wc wcVar = new wc(context, b);
        this.a0 = wcVar;
        wcVar.setFocusable(false);
        asb.X(this.a0, i2, getResourceProvider());
        this.a0.setCursorSize(hm.L(20.0f));
        this.a0.setCursorWidth(1.5f);
        this.a0.setBackground(null);
        this.a0.setTextSize(1, 18.0f);
        this.a0.setMaxLines(1);
        int L = hm.L(16.0f);
        this.a0.setPadding(hm.L(6.0f), L, L, L);
        this.a0.setInputType(2);
        this.a0.setTypeface(Typeface.DEFAULT);
        asb.C(this.a0, brb.lg, getResourceProvider());
        asb.y(this.a0, brb.mg, getResourceProvider());
        byte b2 = 3;
        this.a0.setGravity(nd6.a0 ? 5 : 3);
        this.a0.setOnFocusChangeListener(new ut0(this, z4 ? 1 : 0));
        this.a0.addTextChangedListener(new b7(this, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, dve.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, dve.p(-1, -2, 1.0f, op7.D1));
        this.W.e(this.a0);
        this.W.addView(linearLayout, dve.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new j(this, (byte) 4));
        this.R.addView(this.W, dve.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        ub ubVar = new ub(context, true, getResourceProvider(), b2);
        ubVar.setRoundRadius(24);
        this.b0 = ubVar;
        ubVar.setEnabled(ye7.t1(this.currentAccount).m4.b3.f);
        this.b0.i(nd6.M0(2131752918, null), false, true);
        ub ubVar2 = this.b0;
        final boolean z7 = z3 ? 1 : 0;
        ubVar2.setOnClickListener(new View.OnClickListener(this) { // from class: wt0
            public final /* synthetic */ au0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = z7;
                au0 au0Var = this.b;
                switch (b3) {
                    case 0:
                        au0Var.z0();
                        break;
                    default:
                        au0Var.q0(view);
                        break;
                }
            }
        });
        c61 c61Var = new c61(getResourceProvider(), context, true);
        c61Var.setRoundRadius(24);
        this.c0 = c61Var;
        c61Var.setEnabled(true);
        this.c0.i(nd6.M0(2131748096, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, dve.p(-1, 48, 1.0f, op7.D1));
        if (!this.c) {
            this.S.addView(new Space(context), dve.p(8, 48, 0.0f, op7.D1));
            this.S.addView(this.c0, dve.p(-1, 48, 1.0f, op7.D1));
        }
        this.R.addView(this.S, dve.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, z2 ? 1 : 0);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        asb.h(i, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, hm.L(17.0f));
        jo joVar5 = new jo(context, false, true, true);
        this.g0 = joVar5;
        joVar5.setTypeface(hm.o());
        asb.U(this.g0, i2, this.resourceProvider);
        this.g0.setTextSize(hm.L(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, dve.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar6 = new jo(context, true, true, true);
        this.h0 = joVar6;
        joVar6.setGravity(17);
        asb.U(this.h0, i3, this.resourceProvider);
        this.h0.setTextSize(hm.L(14.0f));
        this.e0.addView(this.h0, dve.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        c61 c61Var2 = new c61(this.resourceProvider, context, true);
        c61Var2.setRoundRadius(24);
        this.i0 = c61Var2;
        c61Var2.setEnabled(ye7.t1(this.currentAccount).m4.b3.f);
        final byte b3 = 1;
        this.i0.i(nd6.M0(this.c ? 2131748097 : 2131748073, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: wt0
            public final /* synthetic */ au0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                au0 au0Var = this.b;
                switch (b32) {
                    case 0:
                        au0Var.z0();
                        break;
                    default:
                        au0Var.q0(view);
                        break;
                }
            }
        });
        this.e0.addView(this.i0, dve.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        scc sccVar = new scc(this, new rt0(this, (byte) 1), new ot0(this), new rn0(this, (byte) 5));
        this.e = sccVar;
        sccVar.t1();
        scc sccVar2 = this.e;
        sccVar2.g3.r = false;
        sccVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        rna rnaVar4 = this.f;
        scc sccVar3 = this.e;
        if (rnaVar4 != null) {
            getParentActivity();
            ug2 ug2Var = new ug2((Object) rnaVar4, (byte) 5);
            sccVar3.f3 = ug2Var;
            sccVar3.setLayoutManager(ug2Var);
            this.f.v(this.e, new ot0(this));
            this.f.y(this.a ? this.M : this.L, this.O, new ot0(this));
            FrameLayout frameLayout4 = this.N;
            this.f.z(frameLayout4);
            frameLayout4.setLayoutParams(dve.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout.addView(sccVar3, dve.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout;
        getBaseSimpleGlass().h(frameLayout, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        frameLayout.addView(this.r, frameLayout.indexOfChild(this.f != null ? this.N : this.simpleActionBar), dve.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().a(this.r));
        fn0 fn0Var = new fn0(0, new ot0(this), r53.h, 380L, false);
        this.s = fn0Var;
        rna rnaVar5 = this.f;
        fn0Var.a(rnaVar5 != null && rnaVar5.f0, false);
        if (this.f != null) {
            getBaseSimpleGlass().n = this.f;
            g2b g2bVar2 = this.L;
            o05 o05Var = this.glassEngine;
            if (g2bVar2 != null) {
                g2bVar2.setGlassEngine(o05Var);
            } else {
                o05Var.c(this.O);
            }
            getBaseSimpleGlass().o = new eh0(this, new ke(frameLayout, (byte) 1), (byte) 2);
            View view = this.N;
            jm0 c = getBaseSimpleGlass().c.c(view, null, false);
            c.q(swd.l(this.resourceProvider));
            c.r(hm.L(9.66f));
            c.s(hm.L(18.0f));
            view.setBackground(c);
        }
        hm.B2(this.d.e);
        frameLayout.addView(this.d.e, dve.e(42, 42, 53));
        m0();
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.D3 && ((Long) objArr[0]).longValue() == this.b) {
            n0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hm.B(brb.w0(null, brb.d6, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        xlc xlcVar = this.O;
        if (xlcVar == null || !xlcVar.canScrollHorizontally(-1)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void m0() {
        if (this.e != null) {
            hm.v3(this.d.e, 0, ((a.getCurrentActionBarHeight() - hm.L(42.0f)) / 2) + this.mSystemInsets.b, hm.L(6.0f), 0);
            scc sccVar = this.e;
            gs5 gs5Var = this.mSystemInsets;
            fh0.g(sccVar, gs5Var.b, gs5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                rna rnaVar = this.f;
                rnaVar.C();
                rnaVar.requestLayout();
                rnaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b + (this.f != null ? hm.L(44.0f) : 0);
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != currentActionBarHeight) {
                    layoutParams.height = currentActionBarHeight;
                    this.r.setLayoutParams(layoutParams);
                }
                y0();
            }
        }
    }

    public final void n0() {
        ol1 ol1Var;
        ArrayList arrayList;
        TLRPC.TL_payments_starsRevenueStats h = ku0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if ((h == null ? null : h.status) == this.x) {
                return;
            }
        }
        this.w = h;
        this.x = h == null ? null : h.status;
        if (h != null) {
            this.j0 = h.usd_rate;
            c4b g0 = q4b.g0(h.revenue_graph, nd6.M0(2131752912, null), 2, false);
            this.y = g0;
            if (g0 != null && (ol1Var = g0.d) != null && (arrayList = ol1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                c4b c4bVar = this.y;
                c4bVar.h = true;
                ((nl1) c4bVar.d.d.get(0)).g = brb.pk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = h.status;
            w0(tL_starsRevenueStatus.available_balance, tL_starsRevenueStatus.next_withdrawal_at);
            scc sccVar = this.e;
            if (sccVar != null) {
                rna rnaVar = this.f;
                boolean z = rnaVar != null && rnaVar.f0;
                sccVar.g3.O(rnaVar == null);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    public final void o0(ArrayList arrayList) {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        this.n = -1;
        ku0 g = ku0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(ebc.h(2, this.u0, this.y));
            arrayList.add(ebc.B(-1, null));
            arrayList.add(ebc.b(nd6.M0(2131752911, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                gk1 gk1Var = this.E;
                gk1Var.a = false;
                gk1Var.g = true;
                TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus2.available_balance;
                gk1Var.i = starsAmount;
                gk1Var.h = "XTR";
                gk1Var.f = "USD";
                double d = starsAmount.amount;
                double d2 = this.j0;
                gk1Var.j = (long) (d * d2 * 100.0d);
                gk1 gk1Var2 = this.F;
                gk1Var2.a = false;
                gk1Var2.g = true;
                gk1Var2.i = tL_starsRevenueStatus2.current_balance;
                gk1Var2.h = "XTR";
                gk1Var2.j = (long) (r5.amount * d2 * 100.0d);
                gk1Var2.f = "USD";
                gk1 gk1Var3 = this.G;
                gk1Var3.a = false;
                gk1Var3.g = true;
                gk1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                gk1Var3.h = "XTR";
                gk1Var3.j = (long) (r5.amount * d2 * 100.0d);
                gk1Var3.f = "USD";
                w0(starsAmount, tL_starsRevenueStatus2.next_withdrawal_at);
                this.S.setVisibility(h.status.withdrawal_enabled ? 0 : 8);
            }
            arrayList.add(ebc.v(this.E));
            arrayList.add(ebc.v(this.F));
            arrayList.add(ebc.v(this.G));
            arrayList.add(ebc.B(-2, nd6.M0(this.c ? 2131745341 : 2131752909, null)));
            arrayList.add(ebc.b(nd6.M0(2131752921, null)));
            arrayList.add(ebc.j(1, this.R));
            arrayList.add(ebc.B(-3, this.K));
            if (this.c) {
                return;
            }
            if (getMessagesController().m4.K2.f) {
                arrayList.add(yb.i(2, brb.v0(brb.lk, this.resourceProvider), ja2.b0(nd6.M0(2131753106, null)), nd6.M0(2131753107, null)));
                arrayList.add(ebc.B(-4, null));
            }
            this.n = arrayList.size();
            arrayList.add(ebc.n(this.h, -2));
            return;
        }
        if (z) {
            TLRPC.TL_payments_starsRevenueStats j = g.j(this.b, true);
            byte b = 3;
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = hm.D2(hm.N2(nd6.a0(null, null, 2131752997, 50), -1, 3, new nt0(this, b), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(ebc.g(spannableStringBuilder));
            }
            c4b c4bVar = this.p0;
            if (c4bVar == null && j != null) {
                c4bVar = q4b.g0(j.top_hours_graph, nd6.M0(2131752999, null), 0, false);
                this.p0 = c4bVar;
                if (c4bVar != null) {
                    c4bVar.n = true;
                }
            }
            if (c4bVar != null && !c4bVar.l) {
                arrayList.add(ebc.h(5, this.u0, c4bVar));
                arrayList.add(ebc.B(-1, null));
            }
            c4b c4bVar2 = this.q0;
            if (c4bVar2 != null || j == null) {
                i = 2;
            } else {
                TL_stats.StatsGraph statsGraph = j.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j.usd_rate);
                }
                i = 2;
                c4bVar2 = q4b.g0(statsGraph, nd6.M0(2131752998, null), 2, false);
                this.q0 = c4bVar2;
            }
            if (c4bVar2 != null && !c4bVar2.l) {
                arrayList.add(ebc.h(i, this.u0, c4bVar2));
                arrayList.add(ebc.B(-2, null));
            }
            if (!this.o0 && j != null && (tL_starsRevenueStatus = j.status) != null) {
                double d3 = j.usd_rate;
                gk1 gk1Var4 = this.H;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                gk1Var4.d = j2;
                double d4 = j2 / 1.0E9d;
                long j3 = (long) (d4 * d3 * 100.0d);
                gk1Var4.e = j3;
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
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jk1.L("TON " + this.r0.format(d4), this.g0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.f0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.g0.setText(spannableStringBuilder2);
                this.h0.setText("≈" + dj0.h().e(j3, "USD"));
                this.H.f = "USD";
                gk1 gk1Var5 = this.I;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                gk1Var5.d = j4;
                gk1Var5.e = (long) ((j4 / 1.0E9d) * d3 * 100.0d);
                gk1Var5.f = "USD";
                gk1 gk1Var6 = this.J;
                gk1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                gk1Var6.d = j5;
                gk1Var6.e = (long) ((j5 / 1.0E9d) * d3 * 100.0d);
                gk1Var6.f = "USD";
                this.o0 = true;
                this.i0.setVisibility((tL_starsRevenueStatus3.available_balance.amount <= 0 || !tL_starsRevenueStatus3.withdrawal_enabled) ? 8 : 0);
            }
            if (this.o0) {
                arrayList.add(ebc.b(nd6.M0(2131752986, null)));
                arrayList.add(ebc.v(this.H));
                arrayList.add(ebc.v(this.I));
                arrayList.add(ebc.v(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = hm.D2(hm.N2(nd6.M0(2131752982, null), -1, 3, new nt0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(ebc.B(-4, spannableStringBuilder3));
            }
            arrayList.add(ebc.b(nd6.M0(2131753003, null)));
            arrayList.add(ebc.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = hm.D2(hm.N2(nd6.M0(ye7.t1(this.currentAccount).m4.b3.f ? 2131753002 : 2131753000, null), -1, 3, new nt0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(ebc.B(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(ebc.n(this.h, -2));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.D3);
        n0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.P = true;
        op7.f(this.currentAccount).n(this, op7.D3);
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
            i92 i92Var = this.d;
            if (i92Var != null) {
                i92Var.i(brb.w0(null, brb.Fj, false), brb.w0(null, brb.Gj, false));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void p0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = aec.h(this.currentAccount).f();
        if (parentActivity == null || f == null) {
            return;
        }
        long j2 = this.b;
        if (z) {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = ye7.t1(this.currentAccount).k1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
            tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
        } else {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = ye7.t1(this.currentAccount).k1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new st0(this, twoStepVerificationActivity, parentActivity, z, j));
    }

    public final void q0(View view) {
        if (!view.isEnabled() || this.i0.R) {
            return;
        }
        if (this.c && r35.c(this.currentAccount)) {
            r35.g(this, this.H.d, new rt0(this, (byte) 0));
            return;
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
        twoStepVerificationActivity.a0 = (byte) 1;
        twoStepVerificationActivity.c0 = oVar;
        this.i0.setLoading(true);
        twoStepVerificationActivity.x0(new pt0(this, twoStepVerificationActivity, (byte) 0));
    }

    public final void r0(Context context, View view) {
        if (view.isEnabled()) {
            c61 c61Var = this.c0;
            if (c61Var.R) {
                return;
            }
            c61Var.setLoading(true);
            TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
            tL_payments_getStarsRevenueAdsAccountUrl.peer = ye7.t1(this.currentAccount).k1(this.b);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new qm(this, context, (byte) 5));
        }
    }

    public final void s0() {
        showDialog(jk1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void t0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        if (tL_error == null) {
            twoStepVerificationActivity.t0();
            twoStepVerificationActivity.finishFragment();
            if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
                m11.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
                return;
            } else {
                if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                    this.Y = true;
                    m11.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
                    return;
                }
                return;
            }
        }
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ha7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            d41.e0(tL_error);
            return;
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.t0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = nd6.M0(2131751230, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(hm.L(24.0f), hm.L(2.0f), hm.L(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(activity);
        int i2 = brb.j5;
        asb.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((nd6.a0 ? 5 : 3) | 48);
        textView.setText(hm.S2(nd6.M0(2131742463, null)));
        linearLayout.addView(textView, dve.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(nd6.a0 ? hm.L(11.0f) : 0, hm.L(9.0f), nd6.a0 ? 0 : hm.L(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(activity);
        asb.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((nd6.a0 ? 5 : 3) | 48);
        textView2.setText(hm.S2(nd6.M0(2131751233, null)));
        if (nd6.a0) {
            linearLayout2.addView(textView2, dve.o(-1, -2));
            linearLayout2.addView(imageView, dve.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, dve.o(-2, -2));
            linearLayout2.addView(textView2, dve.o(-1, -2));
        }
        LinearLayout m = ht2.m(activity, 0);
        linearLayout.addView(m, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(nd6.a0 ? hm.L(11.0f) : 0, hm.L(9.0f), nd6.a0 ? 0 : hm.L(11.0f), 0);
        asb.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(activity);
        asb.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((nd6.a0 ? 5 : 3) | 48);
        textView3.setText(hm.S2(nd6.M0(2131751232, null)));
        if (nd6.a0) {
            m.addView(textView3, dve.o(-1, -2));
            i = 5;
            m.addView(imageView2, dve.r(-2, -2, 5));
        } else {
            i = 5;
            m.addView(imageView2, dve.o(-2, -2));
            m.addView(textView3, dve.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(nd6.M0(2131751224, null), new ot0(this));
            alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        } else {
            TextView textView4 = new TextView(activity);
            asb.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            mk9.q(textView4, (nd6.a0 ? i : 3) | 48, null, 2131751231);
            linearLayout.addView(textView4, dve.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(nd6.M0(2131747526, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(ieVar);
        } else {
            showDialog(ieVar);
        }
    }

    public final void u0() {
        v31.e();
        TLRPC.TL_payments_starsRevenueStats h = ku0.g(this.currentAccount).h(this.b, false);
        long j = h == null ? 0L : h.status.available_balance.amount;
        if (j < getMessagesController().m4.y2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().m4.y2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        wc wcVar = this.a0;
        wcVar.setSelection(wcVar.getText().length());
        this.X = false;
        nt0 nt0Var = this.t0;
        hm.r(nt0Var);
        nt0Var.run();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(ebc ebcVar) {
        boolean H = ebcVar.H(b2b.class);
        Object obj = ebcVar.H;
        if (H) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            wqb resourceProvider = getResourceProvider();
            h2b.l1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
            return;
        }
        if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            jk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) ebcVar.H, this.b, this.resourceProvider);
        } else if (ebcVar.d == 2) {
            presentFragment(new nh1(this.b));
        }
    }

    public final void w0(TL_stars.StarsAmount starsAmount, int i) {
        if (this.U == null || this.V == null) {
            return;
        }
        long j = (long) (this.j0 * starsAmount.amount * 100.0d);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h2b.b1(false, TextUtils.concat("XTR ", h2b.H0(starsAmount, 0.8f, ' ')), 1.0f, null));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
        }
        this.U.setText(spannableStringBuilder);
        this.V.setText("≈" + dj0.h().e(j, "USD"));
        this.W.setVisibility(j > 0 ? 0 : 8);
        if (this.Y) {
            this.X = true;
            wc wcVar = this.a0;
            long j2 = starsAmount.amount;
            this.Z = j2;
            wcVar.setText(Long.toString(j2));
            wc wcVar2 = this.a0;
            wcVar2.setSelection(wcVar2.getText().length());
            this.X = false;
            this.b0.setEnabled(this.Z > 0);
        }
        this.Q = i;
        nt0 nt0Var = this.t0;
        hm.r(nt0Var);
        nt0Var.run();
    }

    public final void y0() {
        View view = this.r;
        if (view == null) {
            return;
        }
        fn0 fn0Var = this.s;
        view.setTranslationY(this.f != null ? (-(1.0f - (fn0Var == null ? 0.0f : fn0Var.e))) * hm.L(44.0f) : 0.0f);
    }

    public final void z0() {
        ub ubVar = this.b0;
        if (!ubVar.e0 || ubVar.R) {
            return;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 1;
        if (this.Q > currentTime) {
            this.k0 = d41.b0(this).Q(R.raw.timer_3, 36, hm.S2(nd6.a0(null, null, 2131752901, x0(this.Q - currentTime)))).j();
            return;
        }
        if (this.Z < getMessagesController().m4.y2.f()) {
            d41.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate(), hm.N2(nd6.G((int) getMessagesController().m4.y2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new nt0(this, b), null)).j();
            return;
        }
        long j = this.Z;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        qt0 qt0Var = new qt0((Object) this, j, (Object) twoStepVerificationActivity, (byte) 0);
        twoStepVerificationActivity.a0 = (byte) 1;
        twoStepVerificationActivity.c0 = qt0Var;
        this.b0.setLoading(true);
        twoStepVerificationActivity.x0(new pt0(this, twoStepVerificationActivity, b));
    }
}
