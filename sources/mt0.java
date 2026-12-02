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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class mt0 extends e implements kr7 {
    public final tj1 E;
    public final tj1 F;
    public final tj1 G;
    public final tj1 H;
    public final tj1 I;
    public final tj1 J;
    public final SpannableStringBuilder K;
    public l4b L;
    public FrameLayout M;
    public FrameLayout N;
    public boc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public hn U;
    public hn V;
    public it0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public jt0 a0;
    public final long b;
    public tb b0;
    public final boolean c;
    public o51 c0;
    public g92 d;
    public final zn2[] d0;
    public vec e;
    public u1 e0;
    public xpa f;
    public RelativeSizeSpan f0;
    public hn g0;
    public iv8 h;
    public hn h0;
    public o51 i0;
    public double j0;
    public h31 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public i6b p0;
    public i6b q0;
    public View r;
    public DecimalFormat r0;
    public qm0 s;
    public SpannableStringBuilder s0;
    public final ys0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public i6b y;

    /* JADX WARN: Multi-variable type inference failed */
    public mt0(int i, long j) {
        super(null);
        this.n = -1;
        this.E = tj1.a("XTR", ue6.M0(2131752934, null));
        this.F = tj1.a("XTR", ue6.M0(2131752932, null));
        this.G = tj1.a("XTR", ue6.M0(2131752931, null));
        this.H = tj1.a("TON", ue6.M0(2131753009, null));
        this.I = tj1.a("TON", ue6.M0(2131753008, null));
        this.J = tj1.a("TON", ue6.M0(2131753007, null));
        this.X = false;
        this.Y = true;
        this.d0 = new zn2[1];
        this.t0 = new ys0(this, (byte) 0);
        this.u0 = -1;
        this.a = i;
        this.b = j;
        boolean z = j == getUserConfig().e();
        this.c = z;
        if (i == 0) {
            wt0.g(this.currentAccount).r(j);
            if (!z) {
                wt0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            wt0 g = wt0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            g.j(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
        }
        this.K = gl.E2(gl.O2(z ? ue6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().l4.z2.f()) : ue6.M0(2131752930, null), -1, 0, new ys0(this, (byte) 2), null), true);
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
        return ue6.a0(null, null, 2131747036, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v131, types: [android.widget.FrameLayout] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        xpa xpaVar;
        byte b = 8;
        byte b2 = 1;
        if (this.a || !this.c) {
            xpa xpaVar2 = new xpa(context);
            this.f = xpaVar2;
            xpaVar2.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new l25(this));
            xpa xpaVar3 = this.f;
            xpaVar3.getClass();
            this.h = new iv8(b, context, xpaVar3);
            xpaVar = this.f;
        } else {
            this.f = null;
            this.h = null;
            xpaVar = new FrameLayout(context);
        }
        FrameLayout frameLayout = xpaVar;
        frameLayout.setBackgroundColor(getThemedColor(etb.a7));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        this.d = new g92(context, null, false, getResourceProvider());
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.b));
        this.d.k(X1, true);
        this.simpleActionBar.setTitle(rgc.r(X1));
        boolean z7 = this.a;
        lqa lqaVar = this.simpleActionBar;
        if (z7) {
            lqaVar.setSubtitle(ue6.M0(2131752921, null));
        } else {
            lqaVar.setSubtitle(ue6.M0(2131752922, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 10));
        this.simpleActionBar.setBackground(null);
        l4b l4bVar = (this.a || this.f == null) ? null : new l4b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        this.L = l4bVar;
        if (this.a) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.M = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.M.setClipToPadding(false);
            zb9 zb9Var = new zb9(context, this.resourceProvider, this.f);
            this.O = zb9Var;
            zb9Var.setAdapter(new kt0(this, context, zb9Var));
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.N = frameLayout3;
            frameLayout3.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            this.N.addView(zb9Var.k(-2, true), vxe.e(-1, 48, 48));
            this.M.addView(zb9Var, vxe.c(-1.0f, -1));
        } else if (l4bVar != null) {
            this.O = l4bVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1(b2, context, z);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i = etb.d6;
        cub.h(i, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, gl.M(17.0f));
        hn hnVar = new hn(context, false, true, true);
        this.U = hnVar;
        hnVar.setTypeface(gl.o());
        hn hnVar2 = this.U;
        int i2 = etb.G6;
        cub.U(hnVar2, i2, getResourceProvider());
        this.U.setTextSize(gl.M(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, vxe.t(-1, 38, 49, 22, 15, 22, 0));
        hn hnVar3 = new hn(context, true, true, true);
        this.V = hnVar3;
        hnVar3.setGravity(17);
        hn hnVar4 = this.V;
        int i3 = etb.y6;
        cub.U(hnVar4, i3, getResourceProvider());
        this.V.setTextSize(gl.M(14.0f));
        this.R.addView(this.V, vxe.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        it0 it0Var = new it0(z6 ? 1 : 0, context, this);
        this.W = it0Var;
        it0Var.setText(ue6.M0(2131752926, null));
        this.W.setLeftPadding(gl.M(36.0f));
        jt0 jt0Var = new jt0(context, (byte) (z5 ? 1 : 0));
        this.a0 = jt0Var;
        jt0Var.setFocusable(false);
        cub.X(this.a0, i2, getResourceProvider());
        this.a0.setCursorSize(gl.M(20.0f));
        this.a0.setCursorWidth(1.5f);
        this.a0.setBackground(null);
        this.a0.setTextSize(1, 18.0f);
        this.a0.setMaxLines(1);
        int M = gl.M(16.0f);
        this.a0.setPadding(gl.M(6.0f), M, M, M);
        byte b3 = 2;
        this.a0.setInputType(2);
        this.a0.setTypeface(Typeface.DEFAULT);
        cub.C(this.a0, etb.lg, getResourceProvider());
        cub.y(this.a0, etb.mg, getResourceProvider());
        byte b4 = 3;
        this.a0.setGravity(ue6.a0 ? 5 : 3);
        this.a0.setOnFocusChangeListener(new ft0(this, z4 ? 1 : 0));
        this.a0.addTextChangedListener(new b7(this, b3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, vxe.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, vxe.p(-1, -2, 1.0f, or7.D1));
        this.W.e(this.a0);
        this.W.addView(linearLayout, vxe.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new j(this, b4));
        this.R.addView(this.W, vxe.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        tb tbVar = new tb(context, true, getResourceProvider(), b4);
        tbVar.setRoundRadius(24);
        this.b0 = tbVar;
        tbVar.setEnabled(fg7.s1(this.currentAccount).l4.c3.f);
        this.b0.i(ue6.M0(2131752942, null), false, true);
        tb tbVar2 = this.b0;
        final boolean z8 = z3 ? 1 : 0;
        tbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: ht0
            public final /* synthetic */ mt0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = z8;
                mt0 mt0Var = this.b;
                switch (b5) {
                    case 0:
                        mt0Var.z0();
                        break;
                    default:
                        mt0Var.q0(view);
                        break;
                }
            }
        });
        o51 o51Var = new o51(getResourceProvider(), context, true);
        o51Var.setRoundRadius(24);
        this.c0 = o51Var;
        o51Var.setEnabled(true);
        this.c0.i(ue6.M0(2131748117, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, vxe.p(-1, 48, 1.0f, or7.D1));
        if (!this.c) {
            this.S.addView(new Space(context), vxe.p(8, 48, 0.0f, or7.D1));
            this.S.addView(this.c0, vxe.p(-1, 48, 1.0f, or7.D1));
        }
        this.R.addView(this.S, vxe.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, z2 ? 1 : 0);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        cub.h(i, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, gl.M(17.0f));
        hn hnVar5 = new hn(context, false, true, true);
        this.g0 = hnVar5;
        hnVar5.setTypeface(gl.o());
        cub.U(this.g0, i2, this.resourceProvider);
        this.g0.setTextSize(gl.M(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, vxe.t(-1, 38, 49, 22, 15, 22, 0));
        hn hnVar6 = new hn(context, true, true, true);
        this.h0 = hnVar6;
        hnVar6.setGravity(17);
        cub.U(this.h0, i3, this.resourceProvider);
        this.h0.setTextSize(gl.M(14.0f));
        this.e0.addView(this.h0, vxe.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        o51 o51Var2 = new o51(this.resourceProvider, context, true);
        o51Var2.setRoundRadius(24);
        this.i0 = o51Var2;
        o51Var2.setEnabled(fg7.s1(this.currentAccount).l4.c3.f);
        final byte b5 = 1;
        this.i0.i(ue6.M0(this.c ? 2131748118 : 2131748094, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: ht0
            public final /* synthetic */ mt0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b5;
                mt0 mt0Var = this.b;
                switch (b52) {
                    case 0:
                        mt0Var.z0();
                        break;
                    default:
                        mt0Var.q0(view);
                        break;
                }
            }
        });
        this.e0.addView(this.i0, vxe.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        vec vecVar = new vec(this, new ct0(this, (byte) 1), new zs0(this), new cn0(this, (byte) 5));
        this.e = vecVar;
        vecVar.x1();
        vec vecVar2 = this.e;
        vecVar2.g3.r = false;
        vecVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        xpa xpaVar4 = this.f;
        vec vecVar3 = this.e;
        if (xpaVar4 != null) {
            getParentActivity();
            rg2 rg2Var = new rg2((Object) xpaVar4, (byte) 5);
            vecVar3.f3 = rg2Var;
            vecVar3.setLayoutManager(rg2Var);
            this.f.v(this.e, new zs0(this));
            this.f.y(this.a ? this.M : this.L, this.O, new zs0(this));
            FrameLayout frameLayout4 = this.N;
            this.f.z(frameLayout4);
            frameLayout4.setLayoutParams(vxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout.addView(vecVar3, vxe.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout;
        getBaseSimpleGlass().j(frameLayout, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        frameLayout.addView(this.r, frameLayout.indexOfChild(this.f != null ? this.N : this.simpleActionBar), vxe.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        qm0 qm0Var = new qm0(0, new zs0(this), q53.h, 380L, false);
        this.s = qm0Var;
        xpa xpaVar5 = this.f;
        qm0Var.a(xpaVar5 != null && xpaVar5.f0, false);
        if (this.f != null) {
            getBaseSimpleGlass().n = this.f;
            l4b l4bVar2 = this.L;
            j15 j15Var = this.glassEngine;
            if (l4bVar2 != null) {
                l4bVar2.setGlassEngine(j15Var);
            } else {
                j15Var.c(this.O);
            }
            getBaseSimpleGlass().o = new og0(this, new jd(frameLayout, (byte) 1), (byte) 2);
            View view = this.N;
            ul0 c = getBaseSimpleGlass().c.c(view, null, false);
            c.q(izd.l(this.resourceProvider));
            c.r(gl.M(9.66f));
            c.s(gl.M(18.0f));
            view.setBackground(c);
        }
        gl.C2(this.d.e);
        frameLayout.addView(this.d.e, vxe.e(42, 42, 53));
        m0();
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.D3 && ((Long) objArr[0]).longValue() == this.b) {
            n0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return gl.B(etb.w0(null, etb.d6, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        boc bocVar = this.O;
        if (bocVar == null || !bocVar.canScrollHorizontally(-1)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void m0() {
        if (this.e != null) {
            gl.w3(this.d.e, 0, ((a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
            vec vecVar = this.e;
            kt5 kt5Var = this.mSystemInsets;
            pg0.i(vecVar, kt5Var.b, kt5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                xpa xpaVar = this.f;
                xpaVar.C();
                xpaVar.requestLayout();
                xpaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b + (this.f != null ? gl.M(44.0f) : 0);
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
        cl1 cl1Var;
        ArrayList arrayList;
        TLRPC.TL_payments_starsRevenueStats h = wt0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if ((h == null ? null : h.status) == this.x) {
                return;
            }
        }
        this.w = h;
        this.x = h == null ? null : h.status;
        if (h != null) {
            this.j0 = h.usd_rate;
            i6b g0 = w6b.g0(h.revenue_graph, ue6.M0(2131752936, null), 2, false);
            this.y = g0;
            if (g0 != null && (cl1Var = g0.d) != null && (arrayList = cl1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                i6b i6bVar = this.y;
                i6bVar.h = true;
                ((bl1) i6bVar.d.d.get(0)).g = etb.pk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = h.status;
            w0(tL_starsRevenueStatus.available_balance, tL_starsRevenueStatus.next_withdrawal_at);
            vec vecVar = this.e;
            if (vecVar != null) {
                xpa xpaVar = this.f;
                boolean z = xpaVar != null && xpaVar.f0;
                vecVar.g3.O(xpaVar == null);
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
        wt0 g = wt0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(hdc.h(2, this.u0, this.y));
            arrayList.add(hdc.C(-1, null));
            arrayList.add(hdc.b(ue6.M0(2131752935, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                tj1 tj1Var = this.E;
                tj1Var.a = false;
                tj1Var.g = true;
                TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus2.available_balance;
                tj1Var.i = starsAmount;
                tj1Var.h = "XTR";
                tj1Var.f = "USD";
                double d = starsAmount.amount;
                double d2 = this.j0;
                tj1Var.j = (long) (d * d2 * 100.0d);
                tj1 tj1Var2 = this.F;
                tj1Var2.a = false;
                tj1Var2.g = true;
                tj1Var2.i = tL_starsRevenueStatus2.current_balance;
                tj1Var2.h = "XTR";
                tj1Var2.j = (long) (r5.amount * d2 * 100.0d);
                tj1Var2.f = "USD";
                tj1 tj1Var3 = this.G;
                tj1Var3.a = false;
                tj1Var3.g = true;
                tj1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                tj1Var3.h = "XTR";
                tj1Var3.j = (long) (r5.amount * d2 * 100.0d);
                tj1Var3.f = "USD";
                w0(starsAmount, tL_starsRevenueStatus2.next_withdrawal_at);
                this.S.setVisibility(h.status.withdrawal_enabled ? 0 : 8);
            }
            arrayList.add(hdc.w(this.E));
            arrayList.add(hdc.w(this.F));
            arrayList.add(hdc.w(this.G));
            arrayList.add(hdc.C(-2, ue6.M0(this.c ? 2131745360 : 2131752933, null)));
            arrayList.add(hdc.b(ue6.M0(2131752945, null)));
            arrayList.add(hdc.j(1, this.R));
            arrayList.add(hdc.C(-3, this.K));
            if (this.c) {
                return;
            }
            if (getMessagesController().l4.L2.f) {
                arrayList.add(xb.i(2, etb.v0(etb.lk, this.resourceProvider), ha2.b0(ue6.M0(2131753130, null)), ue6.M0(2131753131, null)));
                arrayList.add(hdc.C(-4, null));
            }
            this.n = arrayList.size();
            arrayList.add(hdc.n(this.h, -2));
            return;
        }
        if (z) {
            TLRPC.TL_payments_starsRevenueStats j = g.j(this.b, true);
            byte b = 3;
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = gl.E2(gl.O2(ue6.a0(null, null, 2131753021, 50), -1, 3, new ys0(this, b), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(hdc.g(spannableStringBuilder));
            }
            i6b i6bVar = this.p0;
            if (i6bVar == null && j != null) {
                i6bVar = w6b.g0(j.top_hours_graph, ue6.M0(2131753023, null), 0, false);
                this.p0 = i6bVar;
                if (i6bVar != null) {
                    i6bVar.n = true;
                }
            }
            if (i6bVar != null && !i6bVar.l) {
                arrayList.add(hdc.h(5, this.u0, i6bVar));
                arrayList.add(hdc.C(-1, null));
            }
            i6b i6bVar2 = this.q0;
            if (i6bVar2 != null || j == null) {
                i = 2;
            } else {
                TL_stats.StatsGraph statsGraph = j.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j.usd_rate);
                }
                i = 2;
                i6bVar2 = w6b.g0(statsGraph, ue6.M0(2131753022, null), 2, false);
                this.q0 = i6bVar2;
            }
            if (i6bVar2 != null && !i6bVar2.l) {
                arrayList.add(hdc.h(i, this.u0, i6bVar2));
                arrayList.add(hdc.C(-2, null));
            }
            if (!this.o0 && j != null && (tL_starsRevenueStatus = j.status) != null) {
                double d3 = j.usd_rate;
                tj1 tj1Var4 = this.H;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                tj1Var4.d = j2;
                double d4 = j2 / 1.0E9d;
                long j3 = (long) (d4 * d3 * 100.0d);
                tj1Var4.e = j3;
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
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(wj1.L("TON " + this.r0.format(d4), this.g0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.f0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.g0.setText(spannableStringBuilder2);
                this.h0.setText("≈" + ni0.h().e(j3, "USD"));
                this.H.f = "USD";
                tj1 tj1Var5 = this.I;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                tj1Var5.d = j4;
                tj1Var5.e = (long) ((j4 / 1.0E9d) * d3 * 100.0d);
                tj1Var5.f = "USD";
                tj1 tj1Var6 = this.J;
                tj1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                tj1Var6.d = j5;
                tj1Var6.e = (long) ((j5 / 1.0E9d) * d3 * 100.0d);
                tj1Var6.f = "USD";
                this.o0 = true;
                this.i0.setVisibility((tL_starsRevenueStatus3.available_balance.amount <= 0 || !tL_starsRevenueStatus3.withdrawal_enabled) ? 8 : 0);
            }
            if (this.o0) {
                arrayList.add(hdc.b(ue6.M0(2131753010, null)));
                arrayList.add(hdc.w(this.H));
                arrayList.add(hdc.w(this.I));
                arrayList.add(hdc.w(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = gl.E2(gl.O2(ue6.M0(2131753006, null), -1, 3, new ys0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(hdc.C(-4, spannableStringBuilder3));
            }
            arrayList.add(hdc.b(ue6.M0(2131753027, null)));
            arrayList.add(hdc.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = gl.E2(gl.O2(ue6.M0(fg7.s1(this.currentAccount).l4.c3.f ? 2131753026 : 2131753024, null), -1, 3, new ys0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(hdc.C(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(hdc.n(this.h, -2));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.D3);
        n0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.P = true;
        or7.f(this.currentAccount).n(this, or7.D3);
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
            g92 g92Var = this.d;
            if (g92Var != null) {
                g92Var.i(etb.w0(null, etb.Fj, false), etb.w0(null, etb.Gj, false));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void p0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = dgc.h(this.currentAccount).f();
        if (parentActivity == null || f == null) {
            return;
        }
        long j2 = this.b;
        if (z) {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = fg7.s1(this.currentAccount).j1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
            tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
        } else {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = fg7.s1(this.currentAccount).j1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new dt0(this, twoStepVerificationActivity, parentActivity, z, j));
    }

    public final void q0(View view) {
        if (!view.isEnabled() || this.i0.R) {
            return;
        }
        if (this.c && o45.c(this.currentAccount)) {
            o45.g(this, this.H.d, new ct0(this, (byte) 0));
            return;
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
        twoStepVerificationActivity.a0 = (byte) 1;
        twoStepVerificationActivity.c0 = oVar;
        this.i0.setLoading(true);
        twoStepVerificationActivity.x0(new at0(this, twoStepVerificationActivity, (byte) 0));
    }

    public final void r0(Context context, View view) {
        if (view.isEnabled()) {
            o51 o51Var = this.c0;
            if (o51Var.R) {
                return;
            }
            o51Var.setLoading(true);
            TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
            tL_payments_getStarsRevenueAdsAccountUrl.peer = fg7.s1(this.currentAccount).j1(this.b);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new pl(this, context, (byte) 5));
        }
    }

    public final void s0() {
        showDialog(wj1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void t0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        if (tL_error == null) {
            twoStepVerificationActivity.t0();
            twoStepVerificationActivity.finishFragment();
            if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
                y01.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
                return;
            } else {
                if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                    this.Y = true;
                    y01.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
                    return;
                }
                return;
            }
        }
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ob7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            p31.e0(tL_error);
            return;
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.t0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = ue6.M0(2131751254, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(activity);
        int i2 = etb.j5;
        cub.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((ue6.a0 ? 5 : 3) | 48);
        textView.setText(gl.T2(ue6.M0(2131742409, null)));
        linearLayout.addView(textView, vxe.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, vxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(ue6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), ue6.a0 ? 0 : gl.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(activity);
        cub.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((ue6.a0 ? 5 : 3) | 48);
        textView2.setText(gl.T2(ue6.M0(2131751257, null)));
        if (ue6.a0) {
            linearLayout2.addView(textView2, vxe.o(-1, -2));
            linearLayout2.addView(imageView, vxe.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, vxe.o(-2, -2));
            linearLayout2.addView(textView2, vxe.o(-1, -2));
        }
        LinearLayout l = nf4.l(activity, 0);
        linearLayout.addView(l, vxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(ue6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), ue6.a0 ? 0 : gl.M(11.0f), 0);
        cub.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(activity);
        cub.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((ue6.a0 ? 5 : 3) | 48);
        textView3.setText(gl.T2(ue6.M0(2131751256, null)));
        if (ue6.a0) {
            l.addView(textView3, vxe.o(-1, -2));
            i = 5;
            l.addView(imageView2, vxe.r(-2, -2, 5));
        } else {
            i = 5;
            l.addView(imageView2, vxe.o(-2, -2));
            l.addView(textView3, vxe.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(ue6.M0(2131751248, null), new zs0(this));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        } else {
            TextView textView4 = new TextView(activity);
            cub.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            nm9.p(textView4, (ue6.a0 ? i : 3) | 48, null, 2131751255);
            linearLayout.addView(textView4, vxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(ue6.M0(2131747545, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(hdVar);
        } else {
            showDialog(hdVar);
        }
    }

    public final void u0() {
        h31.e();
        TLRPC.TL_payments_starsRevenueStats h = wt0.g(this.currentAccount).h(this.b, false);
        long j = h == null ? 0L : h.status.available_balance.amount;
        if (j < getMessagesController().l4.z2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().l4.z2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        jt0 jt0Var = this.a0;
        jt0Var.setSelection(jt0Var.getText().length());
        this.X = false;
        ys0 ys0Var = this.t0;
        gl.r(ys0Var);
        ys0Var.run();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(hdc hdcVar) {
        boolean I = hdcVar.I(g4b.class);
        Object obj = hdcVar.H;
        if (I) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            atb resourceProvider = getResourceProvider();
            m4b.l1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
            return;
        }
        if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            wj1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) hdcVar.H, this.b, this.resourceProvider);
        } else if (hdcVar.d == 2) {
            presentFragment(new bh1(this.b));
        }
    }

    public final void w0(TL_stars.StarsAmount starsAmount, int i) {
        if (this.U == null || this.V == null) {
            return;
        }
        long j = (long) (this.j0 * starsAmount.amount * 100.0d);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m4b.b1(false, TextUtils.concat("XTR ", m4b.H0(starsAmount, 0.8f, ' ')), 1.0f, null));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
        }
        this.U.setText(spannableStringBuilder);
        this.V.setText("≈" + ni0.h().e(j, "USD"));
        this.W.setVisibility(j > 0 ? 0 : 8);
        if (this.Y) {
            this.X = true;
            jt0 jt0Var = this.a0;
            long j2 = starsAmount.amount;
            this.Z = j2;
            jt0Var.setText(Long.toString(j2));
            jt0 jt0Var2 = this.a0;
            jt0Var2.setSelection(jt0Var2.getText().length());
            this.X = false;
            this.b0.setEnabled(this.Z > 0);
        }
        this.Q = i;
        ys0 ys0Var = this.t0;
        gl.r(ys0Var);
        ys0Var.run();
    }

    public final void y0() {
        View view = this.r;
        if (view == null) {
            return;
        }
        qm0 qm0Var = this.s;
        view.setTranslationY(this.f != null ? (-(1.0f - (qm0Var == null ? 0.0f : qm0Var.e))) * gl.M(44.0f) : 0.0f);
    }

    public final void z0() {
        tb tbVar = this.b0;
        if (!tbVar.e0 || tbVar.R) {
            return;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 1;
        if (this.Q > currentTime) {
            this.k0 = p31.b0(this).Q(R.raw.timer_3, 36, gl.T2(ue6.a0(null, null, 2131752925, x0(this.Q - currentTime)))).j();
            return;
        }
        if (this.Z < getMessagesController().l4.z2.f()) {
            p31.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate(), gl.O2(ue6.G((int) getMessagesController().l4.z2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ys0(this, b), null)).j();
            return;
        }
        long j = this.Z;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        bt0 bt0Var = new bt0((Object) this, j, (Object) twoStepVerificationActivity, (byte) 0);
        twoStepVerificationActivity.a0 = (byte) 1;
        twoStepVerificationActivity.c0 = bt0Var;
        this.b0.setLoading(true);
        twoStepVerificationActivity.x0(new at0(this, twoStepVerificationActivity, b));
    }
}
