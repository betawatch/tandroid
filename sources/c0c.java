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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class c0c extends yb5 implements r18 {
    public FrameLayout V;
    public add W;
    public ehb X;
    public e2b Y;
    public l69 Z;
    public View a0;
    public fo0 b0;
    public fo0 c0;
    public fo0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public l69 k0;
    public final boolean l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public ko o0;
    public ko p0;
    public LinearLayout q0;
    public f71 r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int e0 = -1;
    public final stb j0 = new stb(this, 5);

    public c0c() {
        boolean z;
        a.t();
        if (g31.a()) {
            z = true;
        } else {
            a.q();
            z = false;
        }
        this.l0 = z;
        this.Q = true;
    }

    @Override // yb5
    public final void A0(boolean z) {
        fo0 fo0Var = this.d0;
        if (fo0Var == null || fo0Var.f == z) {
            return;
        }
        fo0Var.a(z, true);
    }

    @Override // yb5
    public final void B0(float f) {
        add addVar = this.W;
        if (addVar != null) {
            addVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override // yb5
    public final void C0() {
        super.C0();
        e2b e2bVar = this.Y;
        this.i0 = e2bVar != null && e2bVar.i0;
        bn9 bn9Var = this.c;
        if (bn9Var == null || this.T < 0) {
            return;
        }
        this.U -= bn9Var.getPaddingTop();
    }

    @Override // yb5
    public final boolean H0() {
        return true;
    }

    public final void K0() {
        O0();
        bn9 bn9Var = this.c;
        if (bn9Var == null || this.Y == null || bn9Var.getLayoutParams() == null) {
            return;
        }
        int z = y40.z(48.0f, this.f0, -cm.M(8.0f));
        int z2 = y40.z(48.0f, this.g0, -cm.M(8.0f));
        cm.y3(this.c, 0, z, 0, z2);
        bn9 bn9Var2 = this.c;
        int i = -z;
        bn9Var2.setPadding(bn9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void L0(ArrayList arrayList, ksc kscVar) {
        bn9 bn9Var;
        e2b e2bVar = this.Y;
        boolean z = e2bVar != null && e2bVar.i0;
        this.e0 = -1;
        if (getParentActivity() != null) {
            afb v = afb.v(this.currentAccount, true);
            wb wbVar = (wb) super.v0(getParentActivity());
            zqc zqcVar = new zqc(-2);
            zqcVar.c = wbVar;
            arrayList.add(zqcVar);
            arrayList.add(zqc.k(this.m0));
            boolean z2 = this.l0;
            if (z2 && !lc5.c(this.currentAccount)) {
                arrayList.add(zqc.E(on6.M0(2131749216, null)));
            }
            boolean K = v.K(0);
            this.s0 = K;
            if (!K) {
                arrayList.add(zqc.m(this.k0));
                return;
            }
            if (!z2 || lc5.c(this.currentAccount)) {
                arrayList.add(zqc.E(null));
            }
            this.e0 = arrayList.size();
            arrayList.add(zqc.n(this.Z, -2));
            if (!z || (bn9Var = this.c) == null) {
                return;
            }
            stb stbVar = this.j0;
            bn9Var.removeCallbacks(stbVar);
            this.c.post(stbVar);
        }
    }

    public final void M0(int i) {
        zqc G;
        zb zbVar = this.v0;
        if (zbVar == null || (G = zbVar.G(i)) == null) {
            return;
        }
        int i2 = G.d;
        if (i2 == -1) {
            this.v0.O(true);
            return;
        }
        if (i2 == -2) {
            afb.v(this.currentAccount, true).r();
            y65.b1(true, kl0.a(this.currentAccount).b());
        } else if (i2 == -3) {
            afb.v(this.currentAccount, true).V();
            this.v0.O(true);
        } else if (i2 == -4) {
            if (ep7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
            } else {
                presentFragment(new ti1(getUserConfig().e()));
            }
        }
    }

    public final void N0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        afb v = afb.v(this.currentAccount, true);
        double d = getMessagesController().q4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) fhb.P0(m, 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        ko koVar = this.p0;
        if (i > 0) {
            koVar.setText("≈" + yj0.h().e(i, "USD"));
        } else {
            koVar.setText(on6.M0(2131742208, null));
        }
        TLRPC.TL_payments_starsRevenueStats j = hv0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (this.u0) {
            return;
        }
        boolean z = (j == null || (tL_starsRevenueStatus = j.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) ? false : true;
        if (this.t0 == z) {
            return;
        }
        this.t0 = z;
        this.q0.animate().cancel();
        this.q0.setVisibility(z ? 0 : 8);
        LinearLayout linearLayout = this.q0;
        if (!z) {
            linearLayout.setAlpha(z ? 1.0f : 0.0f);
        } else {
            linearLayout.setAlpha(0.0f);
            this.q0.animate().alpha(1.0f).start();
        }
    }

    public final void O0() {
        if (this.a0 == null) {
            return;
        }
        int M = cm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        P0();
    }

    public final void P0() {
        View view = this.a0;
        if (view == null) {
            return;
        }
        fo0 fo0Var = this.b0;
        float f = fo0Var == null ? 0.0f : fo0Var.e;
        fo0 fo0Var2 = this.c0;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (fo0Var2 != null ? fo0Var2.e : 0.0f)) * cm.M(44.0f)));
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.K = false;
        this.I = cm.M(238.0f);
        e2b e2bVar = new e2b(context);
        this.Y = e2bVar;
        final byte b2 = 1;
        e2bVar.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            aw5 aw5Var = this.parentLayout;
            this.f0 = (aw5Var == null || !((ActionBarLayout) aw5Var).W0) ? cm.m : 0;
            this.g0 = cm.n;
        }
        this.Y.setGeometry(new zzb(this, b));
        this.Y.A(-y40.z(48.0f, this.f0, -cm.M(8.0f)), -y40.z(48.0f, this.g0, -cm.M(8.0f)));
        e2b e2bVar2 = this.Y;
        e2bVar2.getClass();
        this.Z = new l69((byte) 9, context, e2bVar2);
        this.X = new ehb(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new l69((byte) 14, context, this);
        super.createView(context);
        xb5 xb5Var = this.s;
        getBaseSimpleGlass().j(xb5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new yh0(this, new agb(xb5Var, b2), (byte) 10);
        View tabsContainer = this.X.getTabsContainer();
        View view = new View(getParentActivity());
        this.a0 = view;
        view.setAlpha(0.0f);
        e2b e2bVar3 = this.Y;
        e2bVar3.addView(this.a0, e2bVar3.indexOfChild(tabsContainer), zdf.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        xzb xzbVar = new xzb(this, b2);
        i83 i83Var = i83.h;
        fo0 fo0Var = new fo0(0, xzbVar, i83Var, 380L, false);
        this.b0 = fo0Var;
        this.c0 = new fo0(1, new xzb(this, (byte) 2), i83Var, 380L, false);
        this.d0 = new fo0(2, new xzb(this, (byte) 3), i83Var, 380L, false);
        fo0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.K(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new kgb(this, (byte) 4));
        O0();
        hn0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(pfe.l(this.resourceProvider));
        c.r(cm.M(9.66f));
        c.s(cm.M(18.0f));
        tabsContainer.setBackground(c);
        aw5 aw5Var2 = this.parentLayout;
        if (aw5Var2 != null && ((ActionBarLayout) aw5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        add addVar = new add(v18.z2, context, false);
        this.W = addVar;
        addVar.setStarParticlesView(this.e);
        this.V.addView(this.W, zdf.d(v18.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        q0(on6.M0(2131749213, null), cm.G2(cm.Q2(on6.M0(lc5.c(this.currentAccount) ? 2131749214 : 2131749215, null), -1, 0, new di1(context, (byte) 24), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83Var);
        pg3Var.n(350L);
        this.c.setItemAnimator(pg3Var);
        this.c.setOnItemClickListener(new fj9(this, (byte) 20));
        this.s.addView(new jr4(getParentActivity()), zdf.c(-1.0f, -1));
        afb.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, cm.M(20.0f), 0, cm.M(10.0f));
        ko koVar = new ko(getParentActivity(), false, true, false);
        this.o0 = koVar;
        koVar.setTypeface(cm.o());
        this.o0.setTextSize(cm.M(32.0f));
        this.o0.setGravity(17);
        m7c.U(this.o0, j6c.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        mq2 mq2Var = new mq2(R.drawable.mini_gram_72, 0);
        mq2Var.d = false;
        mq2Var.L = 0.5f;
        mq2Var.M = 0.5f;
        mq2Var.r = -cm.M(3.0f);
        mq2Var.s = 0.0f;
        this.n0.setSpan(mq2Var, 0, 1, 33);
        this.m0.addView(this.o0, zdf.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        ko koVar2 = new ko(getParentActivity(), false, false, false);
        this.p0 = koVar2;
        koVar2.setTextSize(cm.M(14.0f));
        this.p0.setGravity(17);
        this.p0.setText(on6.M0(2131742208, null));
        m7c.U(this.p0, j6c.t6, this.resourceProvider);
        this.m0.addView(this.p0, zdf.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.q0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = lc5.c(this.currentAccount);
        this.u0 = c2;
        if (c2) {
            this.t0 = true;
            f71 f71Var = new f71(this.resourceProvider, getParentActivity(), true);
            f71Var.setRoundRadius(24);
            this.r0 = f71Var;
            f71Var.i(on6.M0(2131749207, null), false, true);
            this.r0.setOnClickListener(new View.OnClickListener(this) { // from class: yzb
                public final /* synthetic */ c0c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    c0c c0cVar = this.b;
                    switch (b3) {
                        case 0:
                            f71 f71Var2 = c0cVar.r0;
                            if (f71Var2 != null && !f71Var2.U) {
                                f71Var2.setLoading(true);
                                int currentAccount = c0cVar.getCurrentAccount();
                                ai2 ai2Var = new ai2(f71Var2, c0cVar, (byte) 14);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new uf(ai2Var, (byte) 29));
                                break;
                            }
                            break;
                        default:
                            c0cVar.presentFragment(new xu0(1, c0cVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.q0.addView(this.r0, zdf.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            f71 f71Var2 = new f71(this.resourceProvider, getParentActivity(), true);
            f71Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new mq2(R.drawable.mini_stats, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) on6.M0(2131743564, null));
            f71Var2.i(spannableStringBuilder, false, true);
            f71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: yzb
                public final /* synthetic */ c0c b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    c0c c0cVar = this.b;
                    switch (b3) {
                        case 0:
                            f71 f71Var22 = c0cVar.r0;
                            if (f71Var22 != null && !f71Var22.U) {
                                f71Var22.setLoading(true);
                                int currentAccount = c0cVar.getCurrentAccount();
                                ai2 ai2Var = new ai2(f71Var22, c0cVar, (byte) 14);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new uf(ai2Var, (byte) 29));
                                break;
                            }
                            break;
                        default:
                            c0cVar.presentFragment(new xu0(1, c0cVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.q0.addView(f71Var2, zdf.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.m0.addView(this.q0, zdf.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        this.q0.setAlpha(this.t0 ? 1.0f : 0.0f);
        this.q0.setVisibility(this.t0 ? 0 : 8);
        N0();
        zb zbVar = this.v0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.y3) {
            C0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            o0();
            return;
        }
        if (i == v18.C3) {
            afb v = afb.v(this.currentAccount, true);
            if (this.s0 != v.K(0)) {
                this.s0 = v.K(0);
                C0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                o0();
                return;
            }
            return;
        }
        if (i == v18.D3) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
                return;
            }
            return;
        }
        if (i == v18.B3) {
            N0();
        } else if (i == v18.F3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            N0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return j6c.v0(null, j6c.c5, false);
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        e2b e2bVar = this.Y;
        return e2bVar == null || motionEvent == null || e2bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.getViewPager().b == 0;
    }

    @Override // yb5
    public final void o0() {
        e2b e2bVar;
        super.o0();
        if (this.i0 && (e2bVar = this.Y) != null && this.e0 != -1) {
            e2bVar.a();
        }
        this.i0 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.y3);
        v18.f(this.currentAccount).b(this, v18.B3);
        v18.f(this.currentAccount).b(this, v18.C3);
        v18.f(this.currentAccount).b(this, v18.D3);
        v18.f(this.currentAccount).b(this, v18.F3);
        afb.v(this.currentAccount, true).Q(true);
        afb.v(this.currentAccount, true).P();
        hv0.g(this.currentAccount).j(getUserConfig().e(), true);
        afb.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        bn9 bn9Var = this.c;
        if (bn9Var != null) {
            bn9Var.removeCallbacks(this.j0);
        }
        v18.f(this.currentAccount).n(this, v18.y3);
        v18.f(this.currentAccount).n(this, v18.B3);
        v18.f(this.currentAccount).n(this, v18.C3);
        v18.f(this.currentAccount).n(this, v18.D3);
        v18.f(this.currentAccount).n(this, v18.F3);
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        K0();
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        add addVar = this.W;
        if (addVar != null) {
            addVar.setPaused(true);
        }
    }

    @Override // yb5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        add addVar = this.W;
        if (addVar != null) {
            addVar.setPaused(false);
        }
    }

    @Override // yb5
    public final void p0() {
        this.s.addView(this.Y, zdf.c(-1.0f, -1));
        this.Y.v(this.c, new xzb(this, (byte) 0));
        e2b e2bVar = this.Y;
        ehb ehbVar = this.X;
        p3d viewPager = ehbVar.getViewPager();
        ehb ehbVar2 = this.X;
        Objects.requireNonNull(ehbVar2);
        e2bVar.y(ehbVar, viewPager, new uva(ehbVar2, (byte) 29));
        this.Y.z(this.X.getTabsContainer());
        this.X.getTabsContainer().setLayoutParams(zdf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        K0();
    }

    @Override // yb5
    public final gn9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new bhb(this, (byte) 5), getResourceProvider(), (byte) 5);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // yb5
    public final ug6 s0(Context context) {
        e2b e2bVar = this.Y;
        e2bVar.getClass();
        return new zi2((Object) e2bVar, (byte) 5);
    }

    @Override // yb5
    public final wcb t0() {
        return new a0c(getParentActivity(), 75, 1);
    }

    @Override // yb5
    public final boolean u0() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // yb5
    public final View v0(Context context) {
        throw null;
    }

    @Override // yb5
    public final float x0() {
        bn9 bn9Var = this.c;
        if (bn9Var == null) {
            return 0.0f;
        }
        return bn9Var.getY();
    }

    @Override // yb5
    public final View y0() {
        return this.Y;
    }
}
