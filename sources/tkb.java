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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class tkb extends e35 implements kp7 {
    public FrameLayout S;
    public evc T;
    public g2b U;
    public rna V;
    public fi9 W;
    public View X;
    public fn0 Y;
    public fn0 Z;
    public fn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public fi9 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public jo l0;
    public jo m0;
    public LinearLayout n0;
    public c61 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public wb s0;
    public int b0 = -1;
    public final bab g0 = new bab(this, 15);

    public tkb() {
        boolean z;
        a.t();
        if (f21.a()) {
            z = true;
        } else {
            a.q();
            z = false;
        }
        this.i0 = z;
        this.N = true;
    }

    public final void C0() {
        G0();
        u99 u99Var = this.c;
        if (u99Var == null || this.V == null || u99Var.getLayoutParams() == null) {
            return;
        }
        int y = b10.y(48.0f, this.c0, -hm.L(8.0f));
        int y2 = b10.y(48.0f, this.d0, -hm.L(8.0f));
        hm.v3(this.c, 0, y, 0, y2);
        u99 u99Var2 = this.c;
        int i = -y;
        u99Var2.setPadding(u99Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void D0(ArrayList arrayList, ncc nccVar) {
        u99 u99Var;
        rna rnaVar = this.V;
        boolean z = rnaVar != null && rnaVar.f0;
        this.b0 = -1;
        if (getParentActivity() != null) {
            e0b v = e0b.v(this.currentAccount, true);
            tb tbVar = (tb) super.o0(getParentActivity());
            ebc ebcVar = new ebc(-2);
            ebcVar.c = tbVar;
            arrayList.add(ebcVar);
            arrayList.add(ebc.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !r35.c(this.currentAccount)) {
                arrayList.add(ebc.C(nd6.M0(2131749253, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (!K) {
                arrayList.add(ebc.m(this.h0));
                return;
            }
            if (!z2 || r35.c(this.currentAccount)) {
                arrayList.add(ebc.C(null));
            }
            this.b0 = arrayList.size();
            arrayList.add(ebc.n(this.W, -2));
            if (!z || (u99Var = this.c) == null) {
                return;
            }
            bab babVar = this.g0;
            u99Var.removeCallbacks(babVar);
            this.c.post(babVar);
        }
    }

    public final void E0(int i) {
        ebc G;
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
            e0b.v(this.currentAccount, true).r();
            uy4.g1(true, pk0.a(this.currentAccount).b());
        } else if (i2 == -3) {
            e0b.v(this.currentAccount, true).V();
            this.s0.O(true);
        } else if (i2 == -4) {
            if (ye7.t1(this.currentAccount).y2()) {
                i5.b(this.currentAccount);
            } else {
                presentFragment(new nh1(getUserConfig().e()));
            }
        }
    }

    public final void F0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        e0b v = e0b.v(this.currentAccount, true);
        double d = getMessagesController().m4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) h2b.H0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        jo joVar = this.m0;
        if (i > 0) {
            joVar.setText("≈" + dj0.h().e(i, "USD"));
        } else {
            joVar.setText(nd6.M0(2131742388, null));
        }
        TLRPC.TL_payments_starsRevenueStats j = ku0.g(this.currentAccount).j(getUserConfig().e(), false);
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

    public final void G0() {
        if (this.X == null) {
            return;
        }
        int L = hm.L(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != L) {
            layoutParams.height = L;
            this.X.setLayoutParams(layoutParams);
        }
        H0();
    }

    public final void H0() {
        View view = this.X;
        if (view == null) {
            return;
        }
        fn0 fn0Var = this.Y;
        float f = fn0Var == null ? 0.0f : fn0Var.e;
        fn0 fn0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (fn0Var2 != null ? fn0Var2.e : 0.0f)) * hm.L(44.0f)));
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.H = false;
        this.F = hm.L(238.0f);
        rna rnaVar = new rna(context);
        this.V = rnaVar;
        final byte b2 = 1;
        rnaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            qm5 qm5Var = this.parentLayout;
            this.c0 = (qm5Var == null || !((ActionBarLayout) qm5Var).T0) ? hm.m : 0;
            this.d0 = hm.n;
        }
        this.V.setGeometry(new dr8(this, (byte) 22));
        this.V.A(-b10.y(48.0f, this.c0, -hm.L(8.0f)), -b10.y(48.0f, this.d0, -hm.L(8.0f)));
        rna rnaVar2 = this.V;
        rnaVar2.getClass();
        this.W = new fi9((byte) 7, context, rnaVar2);
        this.U = new g2b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new fi9((byte) 13, context, this);
        super.createView(context);
        d35 d35Var = this.s;
        getBaseSimpleGlass().h(d35Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new eh0(this, new e1b(d35Var, b2), (byte) 10);
        View tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        rna rnaVar3 = this.V;
        rnaVar3.addView(this.X, rnaVar3.indexOfChild(tabsContainer), dve.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().a(this.X));
        pkb pkbVar = new pkb(this, b2);
        r53 r53Var = r53.h;
        fn0 fn0Var = new fn0(0, pkbVar, r53Var, 380L, false);
        this.Y = fn0Var;
        this.Z = new fn0(1, new pkb(this, (byte) 2), r53Var, 380L, false);
        this.a0 = new fn0(2, new pkb(this, (byte) 3), r53Var, 380L, false);
        fn0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.z(), false);
        this.Z.a(this.V.f0, false);
        this.c.j(new c7b(this, b2));
        G0();
        jm0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(swd.l(this.resourceProvider));
        c.r(hm.L(9.66f));
        c.s(hm.L(18.0f));
        tabsContainer.setBackground(c);
        qm5 qm5Var2 = this.parentLayout;
        if (qm5Var2 != null && ((ActionBarLayout) qm5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        evc evcVar = new evc(op7.z2, context, false);
        this.T = evcVar;
        evcVar.setStarParticlesView(this.e);
        this.S.addView(this.T, dve.d(op7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(nd6.M0(2131749250, null), hm.D2(hm.N2(nd6.M0(r35.c(this.currentAccount) ? 2131749251 : 2131749252, null), -1, 0, new xg1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53Var);
        hd3Var.n(350L);
        this.c.setItemAnimator(hd3Var);
        this.c.setOnItemClickListener(new u59(this, (byte) 20));
        this.s.addView(new xk4(getParentActivity()), dve.c(-1.0f, -1));
        e0b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, hm.L(20.0f), 0, hm.L(10.0f));
        jo joVar = new jo(getParentActivity(), false, true, false);
        this.l0 = joVar;
        joVar.setTypeface(hm.o());
        this.l0.setTextSize(hm.L(32.0f));
        this.l0.setGravity(17);
        asb.U(this.l0, brb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        do2 do2Var = new do2(R.drawable.mini_gram_72, 0);
        do2Var.d = false;
        do2Var.I = 0.5f;
        do2Var.J = 0.5f;
        do2Var.r = -hm.L(3.0f);
        do2Var.s = 0.0f;
        this.k0.setSpan(do2Var, 0, 1, 33);
        this.j0.addView(this.l0, dve.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        jo joVar2 = new jo(getParentActivity(), false, false, false);
        this.m0 = joVar2;
        joVar2.setTextSize(hm.L(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(nd6.M0(2131742388, null));
        asb.U(this.m0, brb.z6, this.resourceProvider);
        this.j0.addView(this.m0, dve.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = r35.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            c61 c61Var = new c61(this.resourceProvider, getParentActivity(), true);
            c61Var.setRoundRadius(24);
            this.o0 = c61Var;
            c61Var.i(nd6.M0(2131749244, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) { // from class: qkb
                public final /* synthetic */ tkb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    tkb tkbVar = this.b;
                    switch (b3) {
                        case 0:
                            c61 c61Var2 = tkbVar.o0;
                            if (c61Var2 != null && !c61Var2.R) {
                                c61Var2.setLoading(true);
                                int currentAccount = tkbVar.getCurrentAccount();
                                wf2 wf2Var = new wf2(c61Var2, tkbVar, (byte) 17);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new zf(wf2Var, (byte) 29));
                                break;
                            }
                            break;
                        default:
                            tkbVar.presentFragment(new au0(1, tkbVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.n0.addView(this.o0, dve.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            c61 c61Var2 = new c61(this.resourceProvider, getParentActivity(), true);
            c61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new do2(R.drawable.mini_stats, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) nd6.M0(2131743665, null));
            c61Var2.i(spannableStringBuilder, false, true);
            c61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: qkb
                public final /* synthetic */ tkb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    tkb tkbVar = this.b;
                    switch (b3) {
                        case 0:
                            c61 c61Var22 = tkbVar.o0;
                            if (c61Var22 != null && !c61Var22.R) {
                                c61Var22.setLoading(true);
                                int currentAccount = tkbVar.getCurrentAccount();
                                wf2 wf2Var = new wf2(c61Var22, tkbVar, (byte) 17);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new zf(wf2Var, (byte) 29));
                                break;
                            }
                            break;
                        default:
                            tkbVar.presentFragment(new au0(1, tkbVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.n0.addView(c61Var2, dve.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, dve.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        this.n0.setAlpha(this.q0 ? 1.0f : 0.0f);
        this.n0.setVisibility(this.q0 ? 0 : 8);
        F0();
        wb wbVar = this.s0;
        if (wbVar != null) {
            wbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.w3) {
            u0();
            wb wbVar = this.s0;
            if (wbVar != null) {
                wbVar.O(true);
            }
            h0();
            return;
        }
        if (i == op7.A3) {
            e0b v = e0b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                u0();
                wb wbVar2 = this.s0;
                if (wbVar2 != null) {
                    wbVar2.O(false);
                }
                h0();
                return;
            }
            return;
        }
        if (i == op7.B3) {
            wb wbVar3 = this.s0;
            if (wbVar3 != null) {
                wbVar3.O(true);
                return;
            }
            return;
        }
        if (i == op7.z3) {
            F0();
        } else if (i == op7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            F0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return brb.w0(null, brb.i5, false);
    }

    @Override // e35
    public final void h0() {
        rna rnaVar;
        super.h0();
        if (this.f0 && (rnaVar = this.V) != null && this.b0 != -1) {
            rnaVar.a();
        }
        this.f0 = false;
    }

    @Override // e35
    public final void i0() {
        this.s.addView(this.V, dve.c(-1.0f, -1));
        this.V.v(this.c, new pkb(this, (byte) 0));
        rna rnaVar = this.V;
        g2b g2bVar = this.U;
        xlc viewPager = g2bVar.getViewPager();
        g2b g2bVar2 = this.U;
        Objects.requireNonNull(g2bVar2);
        rnaVar.y(g2bVar, viewPager, new eha(g2bVar2, (byte) 29));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(dve.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        C0();
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        rna rnaVar = this.V;
        return rnaVar == null || motionEvent == null || rnaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0;
    }

    @Override // e35
    public final aa9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new jbb(this, (byte) 3), getResourceProvider(), (byte) 5);
        this.s0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override // e35
    public final v66 l0(Context context) {
        rna rnaVar = this.V;
        rnaVar.getClass();
        return new ug2((Object) rnaVar, (byte) 5);
    }

    @Override // e35
    public final zxa m0() {
        return new rkb(getParentActivity(), 75, 1);
    }

    @Override // e35
    public final boolean n0() {
        return false;
    }

    @Override // e35
    public final View o0(Context context) {
        throw null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.w3);
        op7.f(this.currentAccount).b(this, op7.z3);
        op7.f(this.currentAccount).b(this, op7.A3);
        op7.f(this.currentAccount).b(this, op7.B3);
        op7.f(this.currentAccount).b(this, op7.D3);
        e0b.v(this.currentAccount, true).Q(true);
        e0b.v(this.currentAccount, true).P();
        ku0.g(this.currentAccount).j(getUserConfig().e(), true);
        e0b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        u99 u99Var = this.c;
        if (u99Var != null) {
            u99Var.removeCallbacks(this.g0);
        }
        op7.f(this.currentAccount).n(this, op7.w3);
        op7.f(this.currentAccount).n(this, op7.z3);
        op7.f(this.currentAccount).n(this, op7.A3);
        op7.f(this.currentAccount).n(this, op7.B3);
        op7.f(this.currentAccount).n(this, op7.D3);
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        C0();
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        evc evcVar = this.T;
        if (evcVar != null) {
            evcVar.setPaused(true);
        }
    }

    @Override // e35, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        evc evcVar = this.T;
        if (evcVar != null) {
            evcVar.setPaused(false);
        }
    }

    @Override // e35
    public final float q0() {
        u99 u99Var = this.c;
        if (u99Var == null) {
            return 0.0f;
        }
        return u99Var.getY();
    }

    @Override // e35
    public final View r0() {
        return this.V;
    }

    @Override // e35
    public final void s0(boolean z) {
        fn0 fn0Var = this.a0;
        if (fn0Var == null || fn0Var.f == z) {
            return;
        }
        fn0Var.a(z, true);
    }

    @Override // e35
    public final void t0(float f) {
        evc evcVar = this.T;
        if (evcVar != null) {
            evcVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override // e35
    public final void u0() {
        super.u0();
        rna rnaVar = this.V;
        this.f0 = rnaVar != null && rnaVar.f0;
        u99 u99Var = this.c;
        if (u99Var == null || this.Q < 0) {
            return;
        }
        this.R -= u99Var.getPaddingTop();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // e35
    public final boolean z0() {
        return true;
    }
}
