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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class pnb extends w45 implements as7 {
    public FrameLayout S;
    public fyc T;
    public e5b U;
    public nqa V;
    public yv8 W;
    public View X;
    public cn0 Y;
    public cn0 Z;
    public cn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public yv8 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public un l0;
    public un m0;
    public LinearLayout n0;
    public a61 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public wb s0;
    public int b0 = -1;
    public final ocb g0 = new ocb(this, 16);

    public pnb() {
        boolean z;
        a.t();
        if (d21.a()) {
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
        mc9 mc9Var = this.c;
        if (mc9Var == null || this.V == null || mc9Var.getLayoutParams() == null) {
            return;
        }
        int y = z00.y(48.0f, this.c0, -ol.M(8.0f));
        int y2 = z00.y(48.0f, this.d0, -ol.M(8.0f));
        ol.w3(this.c, 0, y, 0, y2);
        mc9 mc9Var2 = this.c;
        int i = -y;
        mc9Var2.setPadding(mc9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void D0(ArrayList arrayList, lfc lfcVar) {
        mc9 mc9Var;
        nqa nqaVar = this.V;
        boolean z = nqaVar != null && nqaVar.f0;
        this.b0 = -1;
        if (getParentActivity() != null) {
            c3b v = c3b.v(this.currentAccount, true);
            tb tbVar = (tb) super.o0(getParentActivity());
            cec cecVar = new cec(-2);
            cecVar.c = tbVar;
            arrayList.add(cecVar);
            arrayList.add(cec.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !j55.c(this.currentAccount)) {
                arrayList.add(cec.D(pf6.M0(2131749277, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (!K) {
                arrayList.add(cec.m(this.h0));
                return;
            }
            if (!z2 || j55.c(this.currentAccount)) {
                arrayList.add(cec.D(null));
            }
            this.b0 = arrayList.size();
            arrayList.add(cec.n(this.W, -2));
            if (!z || (mc9Var = this.c) == null) {
                return;
            }
            ocb ocbVar = this.g0;
            mc9Var.removeCallbacks(ocbVar);
            this.c.post(ocbVar);
        }
    }

    public final void E0(int i) {
        cec G;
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
            c3b.v(this.currentAccount, true).r();
            k05.a1(true, nk0.a(this.currentAccount).b());
        } else if (i2 == -3) {
            c3b.v(this.currentAccount, true).V();
            this.s0.O(true);
        } else if (i2 == -4) {
            if (zg7.s1(this.currentAccount).w2()) {
                i5.b(this.currentAccount);
            } else {
                presentFragment(new oh1(getUserConfig().e()));
            }
        }
    }

    public final void F0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        c3b v = c3b.v(this.currentAccount, true);
        double d = getMessagesController().l4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) f5b.H0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        un unVar = this.m0;
        if (i > 0) {
            unVar.setText("≈" + aj0.h().e(i, "USD"));
        } else {
            unVar.setText(pf6.M0(2131742333, null));
        }
        TLRPC.TL_payments_starsRevenueStats j = iu0.g(this.currentAccount).j(getUserConfig().e(), false);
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
        int M = ol.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        H0();
    }

    public final void H0() {
        View view = this.X;
        if (view == null) {
            return;
        }
        cn0 cn0Var = this.Y;
        float f = cn0Var == null ? 0.0f : cn0Var.e;
        cn0 cn0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (cn0Var2 != null ? cn0Var2.e : 0.0f)) * ol.M(44.0f)));
    }

    @Override // w45, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.H = false;
        this.F = ol.M(238.0f);
        nqa nqaVar = new nqa(context);
        this.V = nqaVar;
        final byte b2 = 1;
        nqaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            ro5 ro5Var = this.parentLayout;
            this.c0 = (ro5Var == null || !((ActionBarLayout) ro5Var).T0) ? ol.m : 0;
            this.d0 = ol.n;
        }
        this.V.setGeometry(new yt8(this, (byte) 22));
        this.V.A(-z00.y(48.0f, this.c0, -ol.M(8.0f)), -z00.y(48.0f, this.d0, -ol.M(8.0f)));
        nqa nqaVar2 = this.V;
        nqaVar2.getClass();
        this.W = new yv8((byte) 8, context, nqaVar2);
        this.U = new e5b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new yv8((byte) 13, context, this);
        super.createView(context);
        v45 v45Var = this.s;
        getBaseSimpleGlass().j(v45Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new bh0(this, new c4b(v45Var, b2), (byte) 10);
        View tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        nqa nqaVar3 = this.V;
        nqaVar3.addView(this.X, nqaVar3.indexOfChild(tabsContainer), tye.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        lnb lnbVar = new lnb(this, b2);
        j63 j63Var = j63.h;
        cn0 cn0Var = new cn0(0, lnbVar, j63Var, 380L, false);
        this.Y = cn0Var;
        byte b3 = 2;
        this.Z = new cn0(1, new lnb(this, b3), j63Var, 380L, false);
        this.a0 = new cn0(2, new lnb(this, (byte) 3), j63Var, 380L, false);
        cn0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.N(), false);
        this.Z.a(this.V.f0, false);
        this.c.j(new q6b(this, b3));
        G0();
        gm0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(i0e.l(this.resourceProvider));
        c.r(ol.M(9.66f));
        c.s(ol.M(18.0f));
        tabsContainer.setBackground(c);
        ro5 ro5Var2 = this.parentLayout;
        if (ro5Var2 != null && ((ActionBarLayout) ro5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        fyc fycVar = new fyc(es7.z2, context, false);
        this.T = fycVar;
        fycVar.setStarParticlesView(this.e);
        this.S.addView(this.T, tye.d(es7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(pf6.M0(2131749274, null), ol.E2(ol.O2(pf6.M0(j55.c(this.currentAccount) ? 2131749275 : 2131749276, null), -1, 0, new yg1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63Var);
        yd3Var.n(350L);
        this.c.setItemAnimator(yd3Var);
        this.c.setOnItemClickListener(new d99(this, (byte) 19));
        this.s.addView(new mm4(getParentActivity()), tye.c(-1.0f, -1));
        c3b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, ol.M(20.0f), 0, ol.M(10.0f));
        un unVar = new un(getParentActivity(), false, true, false);
        this.l0 = unVar;
        unVar.setTypeface(ol.o());
        this.l0.setTextSize(ol.M(32.0f));
        this.l0.setGravity(17);
        vub.U(this.l0, xtb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        mo2 mo2Var = new mo2(R.drawable.mini_gram_72, 0);
        mo2Var.d = false;
        mo2Var.I = 0.5f;
        mo2Var.J = 0.5f;
        mo2Var.r = -ol.M(3.0f);
        mo2Var.s = 0.0f;
        this.k0.setSpan(mo2Var, 0, 1, 33);
        this.j0.addView(this.l0, tye.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        un unVar2 = new un(getParentActivity(), false, false, false);
        this.m0 = unVar2;
        unVar2.setTextSize(ol.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(pf6.M0(2131742333, null));
        vub.U(this.m0, xtb.z6, this.resourceProvider);
        this.j0.addView(this.m0, tye.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = j55.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            a61 a61Var = new a61(this.resourceProvider, getParentActivity(), true);
            a61Var.setRoundRadius(24);
            this.o0 = a61Var;
            a61Var.i(pf6.M0(2131749268, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) { // from class: mnb
                public final /* synthetic */ pnb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    pnb pnbVar = this.b;
                    switch (b4) {
                        case 0:
                            a61 a61Var2 = pnbVar.o0;
                            if (a61Var2 != null && !a61Var2.R) {
                                a61Var2.setLoading(true);
                                int currentAccount = pnbVar.getCurrentAccount();
                                gg2 gg2Var = new gg2(a61Var2, pnbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new ff(gg2Var, (byte) 29));
                                break;
                            }
                            break;
                        default:
                            pnbVar.presentFragment(new yt0(1, pnbVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.n0.addView(this.o0, tye.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            a61 a61Var2 = new a61(this.resourceProvider, getParentActivity(), true);
            a61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new mo2(R.drawable.mini_stats, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) pf6.M0(2131743683, null));
            a61Var2.i(spannableStringBuilder, false, true);
            a61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: mnb
                public final /* synthetic */ pnb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    pnb pnbVar = this.b;
                    switch (b4) {
                        case 0:
                            a61 a61Var22 = pnbVar.o0;
                            if (a61Var22 != null && !a61Var22.R) {
                                a61Var22.setLoading(true);
                                int currentAccount = pnbVar.getCurrentAccount();
                                gg2 gg2Var = new gg2(a61Var22, pnbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new ff(gg2Var, (byte) 29));
                                break;
                            }
                            break;
                        default:
                            pnbVar.presentFragment(new yt0(1, pnbVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.n0.addView(a61Var2, tye.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, tye.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        this.n0.setAlpha(this.q0 ? 1.0f : 0.0f);
        this.n0.setVisibility(this.q0 ? (byte) 0 : (byte) 8);
        F0();
        wb wbVar = this.s0;
        if (wbVar != null) {
            wbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.w3) {
            u0();
            wb wbVar = this.s0;
            if (wbVar != null) {
                wbVar.O(true);
            }
            h0();
            return;
        }
        if (i == es7.A3) {
            c3b v = c3b.v(this.currentAccount, true);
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
        if (i == es7.B3) {
            wb wbVar3 = this.s0;
            if (wbVar3 != null) {
                wbVar3.O(true);
                return;
            }
            return;
        }
        if (i == es7.z3) {
            F0();
        } else if (i == es7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            F0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return xtb.w0(null, xtb.i5, false);
    }

    @Override // w45
    public final void h0() {
        nqa nqaVar;
        super.h0();
        if (this.f0 && (nqaVar = this.V) != null && this.b0 != -1) {
            nqaVar.a();
        }
        this.f0 = false;
    }

    @Override // w45
    public final void i0() {
        this.s.addView(this.V, tye.c(-1.0f, -1));
        this.V.v(this.c, new lnb(this, (byte) 0));
        nqa nqaVar = this.V;
        e5b e5bVar = this.U;
        woc viewPager = e5bVar.getViewPager();
        e5b e5bVar2 = this.U;
        Objects.requireNonNull(e5bVar2);
        nqaVar.y(e5bVar, viewPager, new xoa(e5bVar2, (byte) 26));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(tye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        C0();
    }

    @Override // w45, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        nqa nqaVar = this.V;
        return nqaVar == null || motionEvent == null || nqaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0;
    }

    @Override // w45
    public final sc9 k0() {
        wb wbVar = new wb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new aab(this, (byte) 4), getResourceProvider(), (byte) 5);
        this.s0 = wbVar;
        wbVar.r = false;
        return wbVar;
    }

    @Override // w45
    public final v86 l0(Context context) {
        nqa nqaVar = this.V;
        nqaVar.getClass();
        return new eh2((Object) nqaVar, (byte) 5);
    }

    @Override // w45
    public final x0b m0() {
        return new nnb(getParentActivity(), 75, 1);
    }

    @Override // w45
    public final boolean n0() {
        return false;
    }

    @Override // w45
    public final View o0(Context context) {
        throw null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.w3);
        es7.f(this.currentAccount).b(this, es7.z3);
        es7.f(this.currentAccount).b(this, es7.A3);
        es7.f(this.currentAccount).b(this, es7.B3);
        es7.f(this.currentAccount).b(this, es7.D3);
        c3b.v(this.currentAccount, true).Q(true);
        c3b.v(this.currentAccount, true).P();
        iu0.g(this.currentAccount).j(getUserConfig().e(), true);
        c3b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        mc9 mc9Var = this.c;
        if (mc9Var != null) {
            mc9Var.removeCallbacks(this.g0);
        }
        es7.f(this.currentAccount).n(this, es7.w3);
        es7.f(this.currentAccount).n(this, es7.z3);
        es7.f(this.currentAccount).n(this, es7.A3);
        es7.f(this.currentAccount).n(this, es7.B3);
        es7.f(this.currentAccount).n(this, es7.D3);
    }

    @Override // w45, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        C0();
    }

    @Override // w45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        fyc fycVar = this.T;
        if (fycVar != null) {
            fycVar.setPaused(true);
        }
    }

    @Override // w45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        fyc fycVar = this.T;
        if (fycVar != null) {
            fycVar.setPaused(false);
        }
    }

    @Override // w45
    public final float q0() {
        mc9 mc9Var = this.c;
        if (mc9Var == null) {
            return 0.0f;
        }
        return mc9Var.getY();
    }

    @Override // w45
    public final View r0() {
        return this.V;
    }

    @Override // w45
    public final void s0(boolean z) {
        cn0 cn0Var = this.a0;
        if (cn0Var == null || cn0Var.f == z) {
            return;
        }
        cn0Var.a(z, true);
    }

    @Override // w45
    public final void t0(float f) {
        fyc fycVar = this.T;
        if (fycVar != null) {
            fycVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override // w45
    public final void u0() {
        super.u0();
        nqa nqaVar = this.V;
        this.f0 = nqaVar != null && nqaVar.f0;
        mc9 mc9Var = this.c;
        if (mc9Var == null || this.Q < 0) {
            return;
        }
        this.R -= mc9Var.getPaddingTop();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // w45
    public final boolean z0() {
        return true;
    }
}
