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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class at0 extends e implements ap7 {
    public final hj1 E;
    public final hj1 F;
    public final hj1 G;
    public final hj1 H;
    public final hj1 I;
    public final hj1 J;
    public final SpannableStringBuilder K;
    public a2b L;
    public FrameLayout M;
    public FrameLayout N;
    public mlc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public hn U;
    public hn V;
    public ws0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public xs0 a0;
    public final long b;
    public tb b0;
    public final boolean c;
    public d51 c0;
    public l82 d;
    public final fn2[] d0;
    public hcc e;
    public u1 e0;
    public ina f;
    public RelativeSizeSpan f0;
    public hn g0;
    public vs8 h;
    public hn h0;
    public d51 i0;
    public double j0;
    public w21 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public w3b p0;
    public w3b q0;
    public View r;
    public DecimalFormat r0;
    public fm0 s;
    public SpannableStringBuilder s0;
    public final ms0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public w3b y;

    /* JADX WARN: Multi-variable type inference failed */
    public at0(int i, long j) {
        super(null);
        this.n = -1;
        this.E = hj1.a("XTR", sc6.M0(2131752934, null));
        this.F = hj1.a("XTR", sc6.M0(2131752932, null));
        this.G = hj1.a("XTR", sc6.M0(2131752931, null));
        this.H = hj1.a("TON", sc6.M0(2131753009, null));
        this.I = hj1.a("TON", sc6.M0(2131753008, null));
        this.J = hj1.a("TON", sc6.M0(2131753007, null));
        this.X = false;
        this.Y = true;
        this.d0 = new fn2[1];
        this.t0 = new ms0(this, (byte) 0);
        this.u0 = -1;
        this.a = i;
        this.b = j;
        boolean z = j == getUserConfig().e();
        this.c = z;
        if (i == 0) {
            kt0.g(this.currentAccount).r(j);
            if (!z) {
                kt0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            kt0 g = kt0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            g.j(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
        }
        this.K = gl.E2(gl.O2(z ? sc6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().l4.y2.f()) : sc6.M0(2131752930, null), -1, 0, new ms0(this, (byte) 2), null), true);
    }

    public static String w0(int i) {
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
        return sc6.a0(null, null, 2131747041, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v131, types: [android.widget.FrameLayout] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ina inaVar;
        byte b = 8;
        byte b2 = 1;
        if (this.a || !this.c) {
            ina inaVar2 = new ina(context);
            this.f = inaVar2;
            inaVar2.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new t05(this));
            ina inaVar3 = this.f;
            inaVar3.getClass();
            this.h = new vs8(b, context, inaVar3);
            inaVar = this.f;
        } else {
            this.f = null;
            this.h = null;
            inaVar = new FrameLayout(context);
        }
        FrameLayout frameLayout = inaVar;
        frameLayout.setBackgroundColor(getThemedColor(pqb.a7));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        this.d = new l82(context, null, false, getResourceProvider());
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.b));
        this.d.k(X1, true);
        this.simpleActionBar.setTitle(cec.r(X1));
        boolean z7 = this.a;
        vna vnaVar = this.simpleActionBar;
        if (z7) {
            vnaVar.setSubtitle(sc6.M0(2131752921, null));
        } else {
            vnaVar.setSubtitle(sc6.M0(2131752922, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 10));
        this.simpleActionBar.setBackground(null);
        a2b a2bVar = (this.a || this.f == null) ? null : new a2b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        this.L = a2bVar;
        if (this.a) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.M = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.M.setClipToPadding(false);
            p99 p99Var = new p99(context, this.resourceProvider, this.f);
            this.O = p99Var;
            p99Var.setAdapter(new ys0(this, context, p99Var));
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.N = frameLayout3;
            frameLayout3.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            this.N.addView(p99Var.l(-2, true), que.e(-1, 48, 48));
            this.M.addView(p99Var, que.c(-1.0f, -1));
        } else if (a2bVar != null) {
            this.O = a2bVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1(b2, context, z);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i = pqb.d6;
        nrb.h(i, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, gl.M(17.0f));
        hn hnVar = new hn(context, false, true, true);
        this.U = hnVar;
        hnVar.setTypeface(gl.o());
        hn hnVar2 = this.U;
        int i2 = pqb.G6;
        nrb.U(hnVar2, i2, getResourceProvider());
        this.U.setTextSize(gl.M(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, que.t(-1, 38, 49, 22, 15, 22, 0));
        hn hnVar3 = new hn(context, true, true, true);
        this.V = hnVar3;
        hnVar3.setGravity(17);
        hn hnVar4 = this.V;
        int i3 = pqb.y6;
        nrb.U(hnVar4, i3, getResourceProvider());
        this.V.setTextSize(gl.M(14.0f));
        this.R.addView(this.V, que.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ws0 ws0Var = new ws0(z6 ? 1 : 0, context, this);
        this.W = ws0Var;
        ws0Var.setText(sc6.M0(2131752926, null));
        this.W.setLeftPadding(gl.M(36.0f));
        xs0 xs0Var = new xs0(context, (byte) (z5 ? 1 : 0));
        this.a0 = xs0Var;
        xs0Var.setFocusable(false);
        nrb.X(this.a0, i2, getResourceProvider());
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
        nrb.C(this.a0, pqb.lg, getResourceProvider());
        nrb.y(this.a0, pqb.mg, getResourceProvider());
        byte b4 = 3;
        this.a0.setGravity(sc6.a0 ? 5 : 3);
        this.a0.setOnFocusChangeListener(new ts0(this, z4 ? 1 : 0));
        this.a0.addTextChangedListener(new b7(this, b3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, que.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, que.p(-1, -2, 1.0f, ep7.D1));
        this.W.e(this.a0);
        this.W.addView(linearLayout, que.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new j(this, b4));
        this.R.addView(this.W, que.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        tb tbVar = new tb(context, true, getResourceProvider(), b4);
        tbVar.setRoundRadius(24);
        this.b0 = tbVar;
        tbVar.setEnabled(ce7.s1(this.currentAccount).l4.b3.f);
        this.b0.i(sc6.M0(2131752942, null), false, true);
        tb tbVar2 = this.b0;
        final boolean z8 = z3 ? 1 : 0;
        tbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: vs0
            public final /* synthetic */ at0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = z8;
                at0 at0Var = this.b;
                switch (b5) {
                    case 0:
                        at0Var.y0();
                        break;
                    default:
                        at0Var.o0(view);
                        break;
                }
            }
        });
        d51 d51Var = new d51(getResourceProvider(), context, true);
        d51Var.setRoundRadius(24);
        this.c0 = d51Var;
        d51Var.setEnabled(true);
        this.c0.i(sc6.M0(2131748120, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, que.p(-1, 48, 1.0f, ep7.D1));
        if (!this.c) {
            this.S.addView(new Space(context), que.p(8, 48, 0.0f, ep7.D1));
            this.S.addView(this.c0, que.p(-1, 48, 1.0f, ep7.D1));
        }
        this.R.addView(this.S, que.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, z2 ? 1 : 0);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        nrb.h(i, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, gl.M(17.0f));
        hn hnVar5 = new hn(context, false, true, true);
        this.g0 = hnVar5;
        hnVar5.setTypeface(gl.o());
        nrb.U(this.g0, i2, this.resourceProvider);
        this.g0.setTextSize(gl.M(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, que.t(-1, 38, 49, 22, 15, 22, 0));
        hn hnVar6 = new hn(context, true, true, true);
        this.h0 = hnVar6;
        hnVar6.setGravity(17);
        nrb.U(this.h0, i3, this.resourceProvider);
        this.h0.setTextSize(gl.M(14.0f));
        this.e0.addView(this.h0, que.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        d51 d51Var2 = new d51(this.resourceProvider, context, true);
        d51Var2.setRoundRadius(24);
        this.i0 = d51Var2;
        d51Var2.setEnabled(ce7.s1(this.currentAccount).l4.b3.f);
        final byte b5 = 1;
        this.i0.i(sc6.M0(this.c ? 2131748121 : 2131748097, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: vs0
            public final /* synthetic */ at0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b5;
                at0 at0Var = this.b;
                switch (b52) {
                    case 0:
                        at0Var.y0();
                        break;
                    default:
                        at0Var.o0(view);
                        break;
                }
            }
        });
        this.e0.addView(this.i0, que.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        hcc hccVar = new hcc(this, new qs0(this, (byte) 1), new ns0(this), new rm0(this, (byte) 5));
        this.e = hccVar;
        hccVar.u1();
        hcc hccVar2 = this.e;
        hccVar2.g3.r = false;
        hccVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        ina inaVar4 = this.f;
        hcc hccVar3 = this.e;
        if (inaVar4 != null) {
            getParentActivity();
            xf2 xf2Var = new xf2((Object) inaVar4, (byte) 5);
            hccVar3.f3 = xf2Var;
            hccVar3.setLayoutManager(xf2Var);
            this.f.v(this.e, new ns0(this));
            this.f.y(this.a ? this.M : this.L, this.O, new ns0(this));
            FrameLayout frameLayout4 = this.N;
            this.f.z(frameLayout4);
            frameLayout4.setLayoutParams(que.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout.addView(hccVar3, que.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout;
        getBaseSimpleGlass().h(frameLayout, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        frameLayout.addView(this.r, frameLayout.indexOfChild(this.f != null ? this.N : this.simpleActionBar), que.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().a(this.r));
        fm0 fm0Var = new fm0(0, new ns0(this), t43.h, 380L, false);
        this.s = fm0Var;
        ina inaVar5 = this.f;
        fm0Var.a(inaVar5 != null && inaVar5.f0, false);
        if (this.f != null) {
            getBaseSimpleGlass().n = this.f;
            a2b a2bVar2 = this.L;
            sz4 sz4Var = this.glassEngine;
            if (a2bVar2 != null) {
                a2bVar2.setGlassEngine(sz4Var);
            } else {
                sz4Var.c(this.O);
            }
            getBaseSimpleGlass().o = new dg0(this, new jd(frameLayout, (byte) 1), (byte) 2);
            View view = this.N;
            jl0 c = getBaseSimpleGlass().c.c(view, null, false);
            c.q(awd.l(this.resourceProvider));
            c.r(gl.M(9.66f));
            c.s(gl.M(18.0f));
            view.setBackground(c);
        }
        gl.C2(this.d.e);
        frameLayout.addView(this.d.e, que.e(42, 42, 53));
        k0();
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.E3 && ((Long) objArr[0]).longValue() == this.b) {
            l0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return gl.B(pqb.w0(null, pqb.d6, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        mlc mlcVar = this.O;
        if (mlcVar == null || !mlcVar.canScrollHorizontally(-1)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void k0() {
        if (this.e != null) {
            gl.w3(this.d.e, 0, ((a.getCurrentActionBarHeight() - gl.M(42.0f)) / 2) + this.mSystemInsets.b, gl.M(6.0f), 0);
            hcc hccVar = this.e;
            lr5 lr5Var = this.mSystemInsets;
            eg0.g(hccVar, lr5Var.b, lr5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                ina inaVar = this.f;
                inaVar.C();
                inaVar.requestLayout();
                inaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b + (this.f != null ? gl.M(44.0f) : 0);
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != currentActionBarHeight) {
                    layoutParams.height = currentActionBarHeight;
                    this.r.setLayoutParams(layoutParams);
                }
                x0();
            }
        }
    }

    public final void l0() {
        qk1 qk1Var;
        ArrayList arrayList;
        TLRPC.TL_payments_starsRevenueStats h = kt0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if ((h == null ? null : h.status) == this.x) {
                return;
            }
        }
        this.w = h;
        this.x = h == null ? null : h.status;
        if (h != null) {
            this.j0 = h.usd_rate;
            w3b e0 = k4b.e0(h.revenue_graph, sc6.M0(2131752936, null), 2, false);
            this.y = e0;
            if (e0 != null && (qk1Var = e0.d) != null && (arrayList = qk1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                w3b w3bVar = this.y;
                w3bVar.h = true;
                ((pk1) w3bVar.d.d.get(0)).g = pqb.pk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = h.status;
            u0(tL_starsRevenueStatus.available_balance, tL_starsRevenueStatus.next_withdrawal_at);
            hcc hccVar = this.e;
            if (hccVar != null) {
                ina inaVar = this.f;
                boolean z = inaVar != null && inaVar.f0;
                hccVar.g3.O(inaVar == null);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    public final void m0(ArrayList arrayList) {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        this.n = -1;
        kt0 g = kt0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(tac.h(2, this.u0, this.y));
            arrayList.add(tac.B(-1, null));
            arrayList.add(tac.b(sc6.M0(2131752935, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                hj1 hj1Var = this.E;
                hj1Var.a = false;
                hj1Var.g = true;
                TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus2.available_balance;
                hj1Var.i = starsAmount;
                hj1Var.h = "XTR";
                hj1Var.f = "USD";
                double d = starsAmount.amount;
                double d2 = this.j0;
                hj1Var.j = (long) (d * d2 * 100.0d);
                hj1 hj1Var2 = this.F;
                hj1Var2.a = false;
                hj1Var2.g = true;
                hj1Var2.i = tL_starsRevenueStatus2.current_balance;
                hj1Var2.h = "XTR";
                hj1Var2.j = (long) (r5.amount * d2 * 100.0d);
                hj1Var2.f = "USD";
                hj1 hj1Var3 = this.G;
                hj1Var3.a = false;
                hj1Var3.g = true;
                hj1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                hj1Var3.h = "XTR";
                hj1Var3.j = (long) (r5.amount * d2 * 100.0d);
                hj1Var3.f = "USD";
                u0(starsAmount, tL_starsRevenueStatus2.next_withdrawal_at);
                this.S.setVisibility(h.status.withdrawal_enabled ? 0 : 8);
            }
            arrayList.add(tac.v(this.E));
            arrayList.add(tac.v(this.F));
            arrayList.add(tac.v(this.G));
            arrayList.add(tac.B(-2, sc6.M0(this.c ? 2131745365 : 2131752933, null)));
            arrayList.add(tac.b(sc6.M0(2131752945, null)));
            arrayList.add(tac.j(1, this.R));
            arrayList.add(tac.B(-3, this.K));
            if (this.c) {
                return;
            }
            if (getMessagesController().l4.K2.f) {
                arrayList.add(xb.i(2, pqb.v0(pqb.lk, this.resourceProvider), m92.Z(sc6.M0(2131753130, null)), sc6.M0(2131753131, null)));
                arrayList.add(tac.B(-4, null));
            }
            this.n = arrayList.size();
            arrayList.add(tac.n(this.h, -2));
            return;
        }
        if (z) {
            TLRPC.TL_payments_starsRevenueStats j = g.j(this.b, true);
            byte b = 3;
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = gl.E2(gl.O2(sc6.a0(null, null, 2131753021, 50), -1, 3, new ms0(this, b), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(tac.g(spannableStringBuilder));
            }
            w3b w3bVar = this.p0;
            if (w3bVar == null && j != null) {
                w3bVar = k4b.e0(j.top_hours_graph, sc6.M0(2131753023, null), 0, false);
                this.p0 = w3bVar;
                if (w3bVar != null) {
                    w3bVar.n = true;
                }
            }
            if (w3bVar != null && !w3bVar.l) {
                arrayList.add(tac.h(5, this.u0, w3bVar));
                arrayList.add(tac.B(-1, null));
            }
            w3b w3bVar2 = this.q0;
            if (w3bVar2 != null || j == null) {
                i = 2;
            } else {
                TL_stats.StatsGraph statsGraph = j.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j.usd_rate);
                }
                i = 2;
                w3bVar2 = k4b.e0(statsGraph, sc6.M0(2131753022, null), 2, false);
                this.q0 = w3bVar2;
            }
            if (w3bVar2 != null && !w3bVar2.l) {
                arrayList.add(tac.h(i, this.u0, w3bVar2));
                arrayList.add(tac.B(-2, null));
            }
            if (!this.o0 && j != null && (tL_starsRevenueStatus = j.status) != null) {
                double d3 = j.usd_rate;
                hj1 hj1Var4 = this.H;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                hj1Var4.d = j2;
                double d4 = j2 / 1.0E9d;
                long j3 = (long) (d4 * d3 * 100.0d);
                hj1Var4.e = j3;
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
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(kj1.L("TON " + this.r0.format(d4), this.g0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.f0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.g0.setText(spannableStringBuilder2);
                this.h0.setText("≈" + di0.h().e(j3, "USD"));
                this.H.f = "USD";
                hj1 hj1Var5 = this.I;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                hj1Var5.d = j4;
                hj1Var5.e = (long) ((j4 / 1.0E9d) * d3 * 100.0d);
                hj1Var5.f = "USD";
                hj1 hj1Var6 = this.J;
                hj1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                hj1Var6.d = j5;
                hj1Var6.e = (long) ((j5 / 1.0E9d) * d3 * 100.0d);
                hj1Var6.f = "USD";
                this.o0 = true;
                this.i0.setVisibility((tL_starsRevenueStatus3.available_balance.amount <= 0 || !tL_starsRevenueStatus3.withdrawal_enabled) ? 8 : 0);
            }
            if (this.o0) {
                arrayList.add(tac.b(sc6.M0(2131753010, null)));
                arrayList.add(tac.v(this.H));
                arrayList.add(tac.v(this.I));
                arrayList.add(tac.v(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = gl.E2(gl.O2(sc6.M0(2131753006, null), -1, 3, new ms0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(tac.B(-4, spannableStringBuilder3));
            }
            arrayList.add(tac.b(sc6.M0(2131753027, null)));
            arrayList.add(tac.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = gl.E2(gl.O2(sc6.M0(ce7.s1(this.currentAccount).l4.b3.f ? 2131753026 : 2131753024, null), -1, 3, new ms0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(tac.B(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(tac.n(this.h, -2));
        }
    }

    public final void n0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = pdc.h(this.currentAccount).f();
        if (parentActivity == null || f == null) {
            return;
        }
        long j2 = this.b;
        if (z) {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = ce7.s1(this.currentAccount).j1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
            tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
        } else {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = ce7.s1(this.currentAccount).j1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new rs0(this, twoStepVerificationActivity, parentActivity, z, j));
    }

    public final void o0(View view) {
        if (!view.isEnabled() || this.i0.R) {
            return;
        }
        if (this.c && w25.c(this.currentAccount)) {
            w25.g(this, this.H.d, new qs0(this, (byte) 0));
            return;
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
        twoStepVerificationActivity.a0 = (byte) 1;
        twoStepVerificationActivity.c0 = oVar;
        this.i0.setLoading(true);
        twoStepVerificationActivity.w0(new os0(this, twoStepVerificationActivity, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ep7.f(this.currentAccount).b(this, ep7.E3);
        l0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.P = true;
        ep7.f(this.currentAccount).n(this, ep7.E3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l82 l82Var = this.d;
            if (l82Var != null) {
                l82Var.i(pqb.w0(null, pqb.Fj, false), pqb.w0(null, pqb.Gj, false));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void p0(Context context, View view) {
        if (view.isEnabled()) {
            d51 d51Var = this.c0;
            if (d51Var.R) {
                return;
            }
            d51Var.setLoading(true);
            TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
            tL_payments_getStarsRevenueAdsAccountUrl.peer = ce7.s1(this.currentAccount).j1(this.b);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new pl(this, context, (byte) 5));
        }
    }

    public final void q0() {
        showDialog(kj1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void r0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        if (tL_error == null) {
            twoStepVerificationActivity.r0();
            twoStepVerificationActivity.finishFragment();
            if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
                n01.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
                return;
            } else {
                if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                    this.Y = true;
                    n01.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
                    return;
                }
                return;
            }
        }
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new l97((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.r0();
                twoStepVerificationActivity.finishFragment();
            }
            e31.e0(tL_error);
            return;
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.r0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = sc6.M0(2131751254, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(activity);
        int i2 = pqb.j5;
        nrb.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((sc6.a0 ? 5 : 3) | 48);
        textView.setText(gl.T2(sc6.M0(2131742487, null)));
        linearLayout.addView(textView, que.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(sc6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), sc6.a0 ? 0 : gl.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(activity);
        nrb.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((sc6.a0 ? 5 : 3) | 48);
        textView2.setText(gl.T2(sc6.M0(2131751257, null)));
        if (sc6.a0) {
            linearLayout2.addView(textView2, que.o(-1, -2));
            linearLayout2.addView(imageView, que.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, que.o(-2, -2));
            linearLayout2.addView(textView2, que.o(-1, -2));
        }
        LinearLayout m = ks2.m(activity, 0);
        linearLayout.addView(m, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(sc6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), sc6.a0 ? 0 : gl.M(11.0f), 0);
        nrb.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(activity);
        nrb.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((sc6.a0 ? 5 : 3) | 48);
        textView3.setText(gl.T2(sc6.M0(2131751256, null)));
        if (sc6.a0) {
            m.addView(textView3, que.o(-1, -2));
            i = 5;
            m.addView(imageView2, que.r(-2, -2, 5));
        } else {
            i = 5;
            m.addView(imageView2, que.o(-2, -2));
            m.addView(textView3, que.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(sc6.M0(2131751248, null), new ns0(this));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        } else {
            TextView textView4 = new TextView(activity);
            nrb.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            ck9.q(textView4, (sc6.a0 ? i : 3) | 48, null, 2131751255);
            linearLayout.addView(textView4, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(sc6.M0(2131747550, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(hdVar);
        } else {
            showDialog(hdVar);
        }
    }

    public final void s0() {
        w21.e();
        TLRPC.TL_payments_starsRevenueStats h = kt0.g(this.currentAccount).h(this.b, false);
        long j = h == null ? 0L : h.status.available_balance.amount;
        if (j < getMessagesController().l4.y2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().l4.y2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        xs0 xs0Var = this.a0;
        xs0Var.setSelection(xs0Var.getText().length());
        this.X = false;
        ms0 ms0Var = this.t0;
        gl.r(ms0Var);
        ms0Var.run();
    }

    public final void t0(tac tacVar) {
        boolean H = tacVar.H(v1b.class);
        Object obj = tacVar.H;
        if (H) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            kqb resourceProvider = getResourceProvider();
            b2b.k1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
            return;
        }
        if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            kj1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) tacVar.H, this.b, this.resourceProvider);
        } else if (tacVar.d == 2) {
            presentFragment(new pg1(this.b));
        }
    }

    public final void u0(TL_stars.StarsAmount starsAmount, int i) {
        if (this.U == null || this.V == null) {
            return;
        }
        long j = (long) (this.j0 * starsAmount.amount * 100.0d);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b2b.a1(false, TextUtils.concat("XTR ", b2b.G0(starsAmount, 0.8f, ' ')), 1.0f, null));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
        }
        this.U.setText(spannableStringBuilder);
        this.V.setText("≈" + di0.h().e(j, "USD"));
        this.W.setVisibility(j > 0 ? 0 : 8);
        if (this.Y) {
            this.X = true;
            xs0 xs0Var = this.a0;
            long j2 = starsAmount.amount;
            this.Z = j2;
            xs0Var.setText(Long.toString(j2));
            xs0 xs0Var2 = this.a0;
            xs0Var2.setSelection(xs0Var2.getText().length());
            this.X = false;
            this.b0.setEnabled(this.Z > 0);
        }
        this.Q = i;
        ms0 ms0Var = this.t0;
        gl.r(ms0Var);
        ms0Var.run();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void x0() {
        View view = this.r;
        if (view == null) {
            return;
        }
        fm0 fm0Var = this.s;
        view.setTranslationY(this.f != null ? (-(1.0f - (fm0Var == null ? 0.0f : fm0Var.e))) * gl.M(44.0f) : 0.0f);
    }

    public final void y0() {
        tb tbVar = this.b0;
        if (!tbVar.e0 || tbVar.R) {
            return;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 1;
        if (this.Q > currentTime) {
            this.k0 = e31.b0(this).Q(R.raw.timer_3, 36, gl.T2(sc6.a0(null, null, 2131752925, w0(this.Q - currentTime)))).j();
            return;
        }
        if (this.Z < getMessagesController().l4.y2.f()) {
            e31.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate(), gl.O2(sc6.G((int) getMessagesController().l4.y2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ms0(this, b), null)).j();
            return;
        }
        long j = this.Z;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        ps0 ps0Var = new ps0((Object) this, j, (Object) twoStepVerificationActivity, (byte) 0);
        twoStepVerificationActivity.a0 = (byte) 1;
        twoStepVerificationActivity.c0 = ps0Var;
        this.b0.setLoading(true);
        twoStepVerificationActivity.w0(new os0(this, twoStepVerificationActivity, b));
    }
}
