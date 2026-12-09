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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class gqb extends p65 implements zu7 {
    public FrameLayout S;
    public v0d T;
    public x7b U;
    public cta V;
    public uy8 W;
    public View X;
    public nn0 Y;
    public nn0 Z;
    public nn0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public uy8 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public io l0;
    public io m0;
    public LinearLayout n0;
    public l61 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public zb s0;
    public int b0 = -1;
    public final n7b g0 = new n7b((Object) this, (byte) 28);

    public gqb() {
        boolean z;
        a.t();
        if (o21.a()) {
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
        hf9 hf9Var = this.c;
        if (hf9Var == null || this.V == null || hf9Var.getLayoutParams() == null) {
            return;
        }
        int y = k10.y(48.0f, this.c0, -bm.M(8.0f));
        int y2 = k10.y(48.0f, this.d0, -bm.M(8.0f));
        bm.y3(this.c, 0, y, 0, y2);
        hf9 hf9Var2 = this.c;
        int i = -y;
        hf9Var2.setPadding(hf9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void D0(ArrayList arrayList, bic bicVar) {
        hf9 hf9Var;
        cta ctaVar = this.V;
        boolean z = ctaVar != null && ctaVar.f0;
        this.b0 = -1;
        if (getParentActivity() != null) {
            s5b v = s5b.v(this.currentAccount, true);
            wb wbVar = (wb) super.o0(getParentActivity());
            sgc sgcVar = new sgc(-2);
            sgcVar.c = wbVar;
            arrayList.add(sgcVar);
            arrayList.add(sgc.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !c75.c(this.currentAccount)) {
                arrayList.add(sgc.D(kh6.M0(2131749269, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (!K) {
                arrayList.add(sgc.m(this.h0));
                return;
            }
            if (!z2 || c75.c(this.currentAccount)) {
                arrayList.add(sgc.D(null));
            }
            this.b0 = arrayList.size();
            arrayList.add(sgc.n(this.W, -2));
            if (!z || (hf9Var = this.c) == null) {
                return;
            }
            n7b n7bVar = this.g0;
            hf9Var.removeCallbacks(n7bVar);
            this.c.post(n7bVar);
        }
    }

    public final void E0(int i) {
        sgc G;
        zb zbVar = this.s0;
        if (zbVar == null || (G = zbVar.G(i)) == null) {
            return;
        }
        int i2 = G.d;
        if (i2 == -1) {
            this.s0.O(true);
            return;
        }
        if (i2 == -2) {
            s5b.v(this.currentAccount, true).r();
            d25.a1(true, yk0.a(this.currentAccount).b());
        } else if (i2 == -3) {
            s5b.v(this.currentAccount, true).V();
            this.s0.O(true);
        } else if (i2 == -4) {
            if (xi7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
            } else {
                presentFragment(new yh1(getUserConfig().e()));
            }
        }
    }

    public final void F0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        s5b v = s5b.v(this.currentAccount, true);
        double d = getMessagesController().n4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) y7b.H0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        io ioVar = this.m0;
        if (i > 0) {
            ioVar.setText("≈" + lj0.h().e(i, "USD"));
        } else {
            ioVar.setText(kh6.M0(2131742280, null));
        }
        TLRPC.TL_payments_starsRevenueStats j = tu0.g(this.currentAccount).j(getUserConfig().e(), false);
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
        int M = bm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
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
        nn0 nn0Var = this.Y;
        float f = nn0Var == null ? 0.0f : nn0Var.e;
        nn0 nn0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (nn0Var2 != null ? nn0Var2.e : 0.0f)) * bm.M(44.0f)));
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.H = false;
        this.F = bm.M(238.0f);
        cta ctaVar = new cta(context);
        this.V = ctaVar;
        final byte b2 = 1;
        ctaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            jq5 jq5Var = this.parentLayout;
            this.c0 = (jq5Var == null || !((ActionBarLayout) jq5Var).T0) ? bm.m : 0;
            this.d0 = bm.n;
        }
        this.V.setGeometry(new sm9((Object) this, (byte) 15));
        this.V.A(-k10.y(48.0f, this.c0, -bm.M(8.0f)), -k10.y(48.0f, this.d0, -bm.M(8.0f)));
        cta ctaVar2 = this.V;
        ctaVar2.getClass();
        this.W = new uy8((byte) 9, context, ctaVar2);
        this.U = new x7b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new uy8((byte) 14, context, this);
        super.createView(context);
        o65 o65Var = this.s;
        getBaseSimpleGlass().j(o65Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new mh0(this, new s6b(o65Var, b2), (byte) 10);
        View tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        cta ctaVar3 = this.V;
        ctaVar3.addView(this.X, ctaVar3.indexOfChild(tabsContainer), k1f.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        cqb cqbVar = new cqb(this, b2);
        t63 t63Var = t63.h;
        nn0 nn0Var = new nn0(0, cqbVar, t63Var, 380L, false);
        this.Y = nn0Var;
        this.Z = new nn0(1, new cqb(this, (byte) 2), t63Var, 380L, false);
        this.a0 = new nn0(2, new cqb(this, (byte) 3), t63Var, 380L, false);
        nn0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.M(), false);
        this.Z.a(this.V.f0, false);
        this.c.j(new c7b(this, (byte) 4));
        G0();
        qm0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(v2e.l(this.resourceProvider));
        c.r(bm.M(9.66f));
        c.s(bm.M(18.0f));
        tabsContainer.setBackground(c);
        jq5 jq5Var2 = this.parentLayout;
        if (jq5Var2 != null && ((ActionBarLayout) jq5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        v0d v0dVar = new v0d(dv7.z2, context, false);
        this.T = v0dVar;
        v0dVar.setStarParticlesView(this.e);
        this.S.addView(this.T, k1f.d(dv7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(kh6.M0(2131749266, null), bm.G2(bm.Q2(kh6.M0(c75.c(this.currentAccount) ? 2131749267 : 2131749268, null), -1, 0, new ih1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63Var);
        je3Var.n(350L);
        this.c.setItemAnimator(je3Var);
        this.c.setOnItemClickListener(new lb9(this, (byte) 20));
        this.s.addView(new bn4(getParentActivity()), k1f.c(-1.0f, -1));
        s5b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, bm.M(20.0f), 0, bm.M(10.0f));
        io ioVar = new io(getParentActivity(), false, true, false);
        this.l0 = ioVar;
        ioVar.setTypeface(bm.o());
        this.l0.setTextSize(bm.M(32.0f));
        this.l0.setGravity(17);
        lxb.U(this.l0, nwb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        wo2 wo2Var = new wo2(R.drawable.mini_gram_72, 0);
        wo2Var.d = false;
        wo2Var.I = 0.5f;
        wo2Var.J = 0.5f;
        wo2Var.r = -bm.M(3.0f);
        wo2Var.s = 0.0f;
        this.k0.setSpan(wo2Var, 0, 1, 33);
        this.j0.addView(this.l0, k1f.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        io ioVar2 = new io(getParentActivity(), false, false, false);
        this.m0 = ioVar2;
        ioVar2.setTextSize(bm.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(kh6.M0(2131742280, null));
        lxb.U(this.m0, nwb.z6, this.resourceProvider);
        this.j0.addView(this.m0, k1f.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = c75.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            l61 l61Var = new l61(this.resourceProvider, getParentActivity(), true);
            l61Var.setRoundRadius(24);
            this.o0 = l61Var;
            l61Var.i(kh6.M0(2131749260, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) { // from class: dqb
                public final /* synthetic */ gqb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    gqb gqbVar = this.b;
                    switch (b3) {
                        case 0:
                            l61 l61Var2 = gqbVar.o0;
                            if (l61Var2 != null && !l61Var2.R) {
                                l61Var2.setLoading(true);
                                int currentAccount = gqbVar.getCurrentAccount();
                                pg2 pg2Var = new pg2(l61Var2, gqbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new tf(pg2Var, (byte) 29));
                                break;
                            }
                            break;
                        default:
                            gqbVar.presentFragment(new ju0(1, gqbVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.n0.addView(this.o0, k1f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            l61 l61Var2 = new l61(this.resourceProvider, getParentActivity(), true);
            l61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new wo2(R.drawable.mini_stats, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) kh6.M0(2131743630, null));
            l61Var2.i(spannableStringBuilder, false, true);
            l61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: dqb
                public final /* synthetic */ gqb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    gqb gqbVar = this.b;
                    switch (b3) {
                        case 0:
                            l61 l61Var22 = gqbVar.o0;
                            if (l61Var22 != null && !l61Var22.R) {
                                l61Var22.setLoading(true);
                                int currentAccount = gqbVar.getCurrentAccount();
                                pg2 pg2Var = new pg2(l61Var22, gqbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new tf(pg2Var, (byte) 29));
                                break;
                            }
                            break;
                        default:
                            gqbVar.presentFragment(new ju0(1, gqbVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.n0.addView(l61Var2, k1f.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, k1f.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        this.n0.setAlpha(this.q0 ? 1.0f : 0.0f);
        this.n0.setVisibility(this.q0 ? 0 : 8);
        F0();
        zb zbVar = this.s0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.y3) {
            u0();
            zb zbVar = this.s0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            h0();
            return;
        }
        if (i == dv7.C3) {
            s5b v = s5b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                u0();
                zb zbVar2 = this.s0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                h0();
                return;
            }
            return;
        }
        if (i == dv7.D3) {
            zb zbVar3 = this.s0;
            if (zbVar3 != null) {
                zbVar3.O(true);
                return;
            }
            return;
        }
        if (i == dv7.B3) {
            F0();
        } else if (i == dv7.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            F0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return nwb.x0(null, nwb.i5, false);
    }

    @Override // p65
    public final void h0() {
        cta ctaVar;
        super.h0();
        if (this.f0 && (ctaVar = this.V) != null && this.b0 != -1) {
            ctaVar.a();
        }
        this.f0 = false;
    }

    @Override // p65
    public final void i0() {
        this.s.addView(this.V, k1f.c(-1.0f, -1));
        this.V.v(this.c, new cqb(this, (byte) 0));
        cta ctaVar = this.V;
        x7b x7bVar = this.U;
        mrc viewPager = x7bVar.getViewPager();
        x7b x7bVar2 = this.U;
        Objects.requireNonNull(x7bVar2);
        ctaVar.y(x7bVar, viewPager, new hoa(x7bVar2, (byte) 27));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(k1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        C0();
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        cta ctaVar = this.V;
        return ctaVar == null || motionEvent == null || ctaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0;
    }

    @Override // p65
    public final mf9 k0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new u7b(this, (byte) 5), getResourceProvider(), (byte) 5);
        this.s0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // p65
    public final ra6 l0(Context context) {
        cta ctaVar = this.V;
        ctaVar.getClass();
        return new nh2((Object) ctaVar, (byte) 5);
    }

    @Override // p65
    public final o3b m0() {
        return new eqb(getParentActivity(), 75, 1);
    }

    @Override // p65
    public final boolean n0() {
        return false;
    }

    @Override // p65
    public final View o0(Context context) {
        throw null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.y3);
        dv7.f(this.currentAccount).b(this, dv7.B3);
        dv7.f(this.currentAccount).b(this, dv7.C3);
        dv7.f(this.currentAccount).b(this, dv7.D3);
        dv7.f(this.currentAccount).b(this, dv7.F3);
        s5b.v(this.currentAccount, true).Q(true);
        s5b.v(this.currentAccount, true).P();
        tu0.g(this.currentAccount).j(getUserConfig().e(), true);
        s5b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hf9 hf9Var = this.c;
        if (hf9Var != null) {
            hf9Var.removeCallbacks(this.g0);
        }
        dv7.f(this.currentAccount).n(this, dv7.y3);
        dv7.f(this.currentAccount).n(this, dv7.B3);
        dv7.f(this.currentAccount).n(this, dv7.C3);
        dv7.f(this.currentAccount).n(this, dv7.D3);
        dv7.f(this.currentAccount).n(this, dv7.F3);
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        C0();
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        v0d v0dVar = this.T;
        if (v0dVar != null) {
            v0dVar.setPaused(true);
        }
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        v0d v0dVar = this.T;
        if (v0dVar != null) {
            v0dVar.setPaused(false);
        }
    }

    @Override // p65
    public final float q0() {
        hf9 hf9Var = this.c;
        if (hf9Var == null) {
            return 0.0f;
        }
        return hf9Var.getY();
    }

    @Override // p65
    public final View r0() {
        return this.V;
    }

    @Override // p65
    public final void s0(boolean z) {
        nn0 nn0Var = this.a0;
        if (nn0Var == null || nn0Var.f == z) {
            return;
        }
        nn0Var.a(z, true);
    }

    @Override // p65
    public final void t0(float f) {
        v0d v0dVar = this.T;
        if (v0dVar != null) {
            v0dVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override // p65
    public final void u0() {
        super.u0();
        cta ctaVar = this.V;
        this.f0 = ctaVar != null && ctaVar.f0;
        hf9 hf9Var = this.c;
        if (hf9Var == null || this.Q < 0) {
            return;
        }
        this.R -= hf9Var.getPaddingTop();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // p65
    public final boolean z0() {
        return true;
    }
}
