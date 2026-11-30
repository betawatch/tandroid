// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class qlb extends e35 implements hq7 {
    public FrameLayout S;
    public ewc T;
    public g3b U;
    public poa V;
    public eu8 W;
    public View X;
    public fm0 Y;
    public fm0 Z;
    public fm0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public eu8 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public in l0;
    public in m0;
    public LinearLayout n0;
    public d51 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public wb s0;
    public int b0 = -1;
    public final qbb g0 = new qbb(this, 14);

    public qlb() {
        boolean z;
        a.t();
        if (g11.a()) {
            z = true;
        } else {
            a.q();
            z = false;
        }
        this.i0 = z;
        this.N = true;
    }

    public final void B0() {
        F0();
        ra9 ra9Var = this.c;
        if (ra9Var == null || this.V == null || ra9Var.getLayoutParams() == null) {
            return;
        }
        int y = b00.y(48.0f, this.c0, -hl.M(8.0f));
        int y2 = b00.y(48.0f, this.d0, -hl.M(8.0f));
        hl.w3(this.c, 0, y, 0, y2);
        ra9 ra9Var2 = this.c;
        int i = -y;
        ra9Var2.setPadding(ra9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void C0(ArrayList arrayList, jdc jdcVar) {
        ra9 ra9Var;
        poa poaVar = this.V;
        boolean z = poaVar != null && poaVar.f0;
        this.b0 = -1;
        if (getParentActivity() != null) {
            e1b v = e1b.v(this.currentAccount, true);
            tb tbVar = (tb) super.n0(getParentActivity());
            acc accVar = new acc(-2);
            accVar.c = tbVar;
            arrayList.add(accVar);
            arrayList.add(acc.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !r35.c(this.currentAccount)) {
                arrayList.add(acc.C(xd6.M0(2131749277, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (!K) {
                arrayList.add(acc.m(this.h0));
                return;
            }
            if (!z2 || r35.c(this.currentAccount)) {
                arrayList.add(acc.C(null));
            }
            this.b0 = arrayList.size();
            arrayList.add(acc.n(this.W, -2));
            if (!z || (ra9Var = this.c) == null) {
                return;
            }
            qbb qbbVar = this.g0;
            ra9Var.removeCallbacks(qbbVar);
            this.c.post(qbbVar);
        }
    }

    public final void D0(int i) {
        acc G;
        wb wbVar = this.s0;
        if (wbVar == null || (G = wbVar.G(i)) == null) {
            return;
        }
        int i2 = G.d;
        if (i2 == -1) {
            this.s0.O(true);
            return;
        }
        if (i2 == -2) {
            e1b.v(this.currentAccount, true).r();
            ty4.g1(true, pj0.a(this.currentAccount).b());
        } else if (i2 == -3) {
            e1b.v(this.currentAccount, true).V();
            this.s0.O(true);
        } else if (i2 == -4) {
            if (ef7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
            } else {
                presentFragment(new pg1(getUserConfig().e()));
            }
        }
    }

    public final void E0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        e1b v = e1b.v(this.currentAccount, true);
        double d = getMessagesController().l4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) h3b.G0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        in inVar = this.m0;
        if (i > 0) {
            inVar.setText("≈" + di0.h().e(i, "USD"));
        } else {
            inVar.setText(xd6.M0(2131742339, null));
        }
        TLRPC.TL_payments_starsRevenueStats j = kt0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (this.r0) {
            return;
        }
        boolean z = (j == null || (tL_starsRevenueStatus = j.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) ? false : true;
        if (this.q0 == z) {
            return;
        }
        this.q0 = z;
        this.n0.animate().cancel();
        this.n0.setVisibility(z ? 0 : 8);
        LinearLayout linearLayout = this.n0;
        if (!z) {
            linearLayout.setAlpha(z ? 1.0f : 0.0f);
        } else {
            linearLayout.setAlpha(0.0f);
            this.n0.animate().alpha(1.0f).start();
        }
    }

    public final void F0() {
        if (this.X == null) {
            return;
        }
        int M = hl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        G0();
    }

    public final void G0() {
        View view = this.X;
        if (view == null) {
            return;
        }
        fm0 fm0Var = this.Y;
        float f = fm0Var == null ? 0.0f : fm0Var.e;
        fm0 fm0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (fm0Var2 != null ? fm0Var2.e : 0.0f)) * hl.M(44.0f)));
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.H = false;
        this.F = hl.M(238.0f);
        poa poaVar = new poa(context);
        this.V = poaVar;
        final byte b2 = 1;
        poaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            zm5 zm5Var = this.parentLayout;
            this.c0 = (zm5Var == null || !((ActionBarLayout) zm5Var).T0) ? hl.m : 0;
            this.d0 = hl.n;
        }
        this.V.setGeometry(new es8(this, (byte) 22));
        this.V.A(-b00.y(48.0f, this.c0, -hl.M(8.0f)), -b00.y(48.0f, this.d0, -hl.M(8.0f)));
        poa poaVar2 = this.V;
        poaVar2.getClass();
        this.W = new eu8((byte) 8, context, poaVar2);
        this.U = new g3b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new eu8((byte) 14, context, this);
        super.createView(context);
        d35 d35Var = this.s;
        getBaseSimpleGlass().h(d35Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new dg0(this, new e2b(d35Var, b2), (byte) 10);
        View tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        poa poaVar3 = this.V;
        poaVar3.addView(this.X, poaVar3.indexOfChild(tabsContainer), rwe.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().a(this.X));
        mlb mlbVar = new mlb(this, b2);
        v43 v43Var = v43.h;
        fm0 fm0Var = new fm0(0, mlbVar, v43Var, 380L, false);
        this.Y = fm0Var;
        this.Z = new fm0(1, new mlb(this, (byte) 2), v43Var, 380L, false);
        this.a0 = new fm0(2, new mlb(this, (byte) 3), v43Var, 380L, false);
        fm0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.y(), false);
        this.Z.a(this.V.f0, false);
        this.c.j(new c8b(this, b2));
        F0();
        jl0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(cyd.l(this.resourceProvider));
        c.r(hl.M(9.66f));
        c.s(hl.M(18.0f));
        tabsContainer.setBackground(c);
        zm5 zm5Var2 = this.parentLayout;
        if (zm5Var2 != null && ((ActionBarLayout) zm5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        ewc ewcVar = new ewc(lq7.z2, context, false);
        this.T = ewcVar;
        ewcVar.setStarParticlesView(this.e);
        this.S.addView(this.T, rwe.d(lq7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        i0(xd6.M0(2131749274, null), hl.E2(hl.O2(xd6.M0(r35.c(this.currentAccount) ? 2131749275 : 2131749276, null), -1, 0, new zf1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43Var);
        lc3Var.n(350L);
        this.c.setItemAnimator(lc3Var);
        this.c.setOnItemClickListener(new h79(this, (byte) 19));
        this.s.addView(new uk4(getParentActivity()), rwe.c(-1.0f, -1));
        e1b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, hl.M(20.0f), 0, hl.M(10.0f));
        in inVar = new in(getParentActivity(), false, true, false);
        this.l0 = inVar;
        inVar.setTypeface(hl.o());
        this.l0.setTextSize(hl.M(32.0f));
        this.l0.setGravity(17);
        vsb.U(this.l0, xrb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        gn2 gn2Var = new gn2(R.drawable.mini_gram_72, 0);
        gn2Var.d = false;
        gn2Var.I = 0.5f;
        gn2Var.J = 0.5f;
        gn2Var.r = -hl.M(3.0f);
        gn2Var.s = 0.0f;
        this.k0.setSpan(gn2Var, 0, 1, 33);
        this.j0.addView(this.l0, rwe.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        in inVar2 = new in(getParentActivity(), false, false, false);
        this.m0 = inVar2;
        inVar2.setTextSize(hl.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(xd6.M0(2131742339, null));
        vsb.U(this.m0, xrb.z6, this.resourceProvider);
        this.j0.addView(this.m0, rwe.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = r35.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            d51 d51Var = new d51(this.resourceProvider, getParentActivity(), true);
            d51Var.setRoundRadius(24);
            this.o0 = d51Var;
            d51Var.i(xd6.M0(2131749268, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) { // from class: nlb
                public final /* synthetic */ qlb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    qlb qlbVar = this.b;
                    switch (b3) {
                        case 0:
                            d51 d51Var2 = qlbVar.o0;
                            if (d51Var2 != null && !d51Var2.R) {
                                d51Var2.setLoading(true);
                                int currentAccount = qlbVar.getCurrentAccount();
                                af2 af2Var = new af2(d51Var2, qlbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new ye(af2Var, (byte) 29));
                                break;
                            }
                            break;
                        default:
                            qlbVar.presentFragment(new at0(1, qlbVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.n0.addView(this.o0, rwe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            d51 d51Var2 = new d51(this.resourceProvider, getParentActivity(), true);
            d51Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new gn2(R.drawable.mini_stats, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) xd6.M0(2131743689, null));
            d51Var2.i(spannableStringBuilder, false, true);
            d51Var2.setOnClickListener(new View.OnClickListener(this) { // from class: nlb
                public final /* synthetic */ qlb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    qlb qlbVar = this.b;
                    switch (b3) {
                        case 0:
                            d51 d51Var22 = qlbVar.o0;
                            if (d51Var22 != null && !d51Var22.R) {
                                d51Var22.setLoading(true);
                                int currentAccount = qlbVar.getCurrentAccount();
                                af2 af2Var = new af2(d51Var22, qlbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new ye(af2Var, (byte) 29));
                                break;
                            }
                            break;
                        default:
                            qlbVar.presentFragment(new at0(1, qlbVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.n0.addView(d51Var2, rwe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, rwe.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        this.n0.setAlpha(this.q0 ? 1.0f : 0.0f);
        this.n0.setVisibility(this.q0 ? (byte) 0 : (byte) 8);
        E0();
        wb wbVar = this.s0;
        if (wbVar != null) {
            wbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.w3) {
            t0();
            wb wbVar = this.s0;
            if (wbVar != null) {
                wbVar.O(true);
            }
            g0();
            return;
        }
        if (i == lq7.A3) {
            e1b v = e1b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                t0();
                wb wbVar2 = this.s0;
                if (wbVar2 != null) {
                    wbVar2.O(false);
                }
                g0();
                return;
            }
            return;
        }
        if (i == lq7.B3) {
            wb wbVar3 = this.s0;
            if (wbVar3 != null) {
                wbVar3.O(true);
                return;
            }
            return;
        }
        if (i == lq7.z3) {
            E0();
        } else if (i == lq7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            E0();
        }
    }

    @Override // e35
    public final void g0() {
        poa poaVar;
        super.g0();
        if (this.f0 && (poaVar = this.V) != null && this.b0 != -1) {
            poaVar.a();
        }
        this.f0 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return xrb.w0(null, xrb.i5, false);
    }

    @Override // e35
    public final void h0() {
        this.s.addView(this.V, rwe.c(-1.0f, -1));
        this.V.v(this.c, new mlb(this, (byte) 0));
        poa poaVar = this.V;
        g3b g3bVar = this.U;
        umc viewPager = g3bVar.getViewPager();
        g3b g3bVar2 = this.U;
        Objects.requireNonNull(g3bVar2);
        poaVar.y(g3bVar, viewPager, new bna(g3bVar2, (byte) 26));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(rwe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        B0();
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        poa poaVar = this.V;
        return poaVar == null || motionEvent == null || poaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0;
    }

    @Override // e35
    public final xa9 j0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new b8b(this, (byte) 4), getResourceProvider(), (byte) 5);
        this.s0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override // e35
    public final e76 k0(Context context) {
        poa poaVar = this.V;
        poaVar.getClass();
        return new yf2((Object) poaVar, (byte) 5);
    }

    @Override // e35
    public final zya l0() {
        return new olb(getParentActivity(), 75, 1);
    }

    @Override // e35
    public final boolean m0() {
        return false;
    }

    @Override // e35
    public final View n0(Context context) {
        throw null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.w3);
        lq7.f(this.currentAccount).b(this, lq7.z3);
        lq7.f(this.currentAccount).b(this, lq7.A3);
        lq7.f(this.currentAccount).b(this, lq7.B3);
        lq7.f(this.currentAccount).b(this, lq7.D3);
        e1b.v(this.currentAccount, true).Q(true);
        e1b.v(this.currentAccount, true).P();
        kt0.g(this.currentAccount).j(getUserConfig().e(), true);
        e1b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ra9 ra9Var = this.c;
        if (ra9Var != null) {
            ra9Var.removeCallbacks(this.g0);
        }
        lq7.f(this.currentAccount).n(this, lq7.w3);
        lq7.f(this.currentAccount).n(this, lq7.z3);
        lq7.f(this.currentAccount).n(this, lq7.A3);
        lq7.f(this.currentAccount).n(this, lq7.B3);
        lq7.f(this.currentAccount).n(this, lq7.D3);
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        B0();
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ewc ewcVar = this.T;
        if (ewcVar != null) {
            ewcVar.setPaused(true);
        }
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ewc ewcVar = this.T;
        if (ewcVar != null) {
            ewcVar.setPaused(false);
        }
    }

    @Override // e35
    public final float p0() {
        ra9 ra9Var = this.c;
        if (ra9Var == null) {
            return 0.0f;
        }
        return ra9Var.getY();
    }

    @Override // e35
    public final View q0() {
        return this.V;
    }

    @Override // e35
    public final void r0(boolean z) {
        fm0 fm0Var = this.a0;
        if (fm0Var == null || fm0Var.f == z) {
            return;
        }
        fm0Var.a(z, true);
    }

    @Override // e35
    public final void s0(float f) {
        ewc ewcVar = this.T;
        if (ewcVar != null) {
            ewcVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override // e35
    public final void t0() {
        super.t0();
        poa poaVar = this.V;
        this.f0 = poaVar != null && poaVar.f0;
        ra9 ra9Var = this.c;
        if (ra9Var == null || this.Q < 0) {
            return;
        }
        this.R -= ra9Var.getPaddingTop();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // e35
    public final boolean y0() {
        return true;
    }
}
