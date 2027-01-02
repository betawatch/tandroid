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
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class epe extends i45 implements fq7 {
    public FrameLayout V;
    public x0g W;
    public nxa X;
    public ria Y;
    public zf8 Z;
    public View a0;
    public wn0 b0;
    public wn0 c0;
    public wn0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public zf8 k0;
    public final boolean l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public xo o0;
    public xo p0;
    public LinearLayout q0;
    public e61 r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int e0 = -1;
    public final x7b j0 = new x7b(this, 9);

    public epe() {
        boolean z;
        a.t();
        if (i21.a()) {
            z = true;
        } else {
            a.q();
            z = false;
        }
        this.l0 = z;
        this.Q = true;
    }

    @Override // i45
    public final void A0(boolean z) {
        wn0 wn0Var = this.d0;
        if (wn0Var == null || wn0Var.f == z) {
            return;
        }
        wn0Var.a(z, true);
    }

    @Override // i45
    public final void B0(float f) {
        x0g x0gVar = this.W;
        if (x0gVar != null) {
            x0gVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override // i45
    public final void C0() {
        super.C0();
        ria riaVar = this.Y;
        this.i0 = riaVar != null && riaVar.i0;
        a89 a89Var = this.c;
        if (a89Var == null || this.T < 0) {
            return;
        }
        this.U -= a89Var.getPaddingTop();
    }

    @Override // i45
    public final boolean H0() {
        return true;
    }

    public final void K0() {
        O0();
        a89 a89Var = this.c;
        if (a89Var == null || this.Y == null || a89Var.getLayoutParams() == null) {
            return;
        }
        int z = b50.z(48.0f, this.f0, -pm.M(8.0f));
        int z2 = b50.z(48.0f, this.g0, -pm.M(8.0f));
        pm.A3(this.c, 0, z, 0, z2);
        a89 a89Var2 = this.c;
        int i = -z;
        a89Var2.setPadding(a89Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void L0(ArrayList arrayList, jgf jgfVar) {
        a89 a89Var;
        ria riaVar = this.Y;
        boolean z = riaVar != null && riaVar.i0;
        this.e0 = -1;
        if (getParentActivity() != null) {
            nva v = nva.v(this.currentAccount, true);
            wb wbVar = (wb) super.w0(getParentActivity());
            zef zefVar = new zef(-2);
            zefVar.c = wbVar;
            arrayList.add(zefVar);
            arrayList.add(zef.k(this.m0));
            boolean z2 = this.l0;
            if (z2 && !u45.c(this.currentAccount)) {
                arrayList.add(zef.E(md6.M0(2131749173, null)));
            }
            boolean K = v.K(0);
            this.s0 = K;
            if (!K) {
                arrayList.add(zef.m(this.k0));
                return;
            }
            if (!z2 || u45.c(this.currentAccount)) {
                arrayList.add(zef.E(null));
            }
            this.e0 = arrayList.size();
            arrayList.add(zef.n(this.Z, -2));
            if (!z || (a89Var = this.c) == null) {
                return;
            }
            x7b x7bVar = this.j0;
            a89Var.removeCallbacks(x7bVar);
            this.c.post(x7bVar);
        }
    }

    public final void M0(int i) {
        zef G;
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
            nva.v(this.currentAccount, true).r();
            mz4.c1(true, el0.a(this.currentAccount).b());
        } else if (i2 == -3) {
            nva.v(this.currentAccount, true).V();
            this.v0.O(true);
        } else if (i2 == -4) {
            if (rd7.w1(this.currentAccount).B2()) {
                kzg.b(this.currentAccount);
            } else {
                presentFragment(new gh1(getUserConfig().e()));
            }
        }
    }

    public final void N0() {
        hyc hycVar;
        nva v = nva.v(this.currentAccount, true);
        double d = getMessagesController().r4.k.i;
        ayc m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) oxa.P0(m, 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        xo xoVar = this.p0;
        if (i > 0) {
            xoVar.setText("≈" + vj0.h().e(i, "USD"));
        } else {
            xoVar.setText(md6.M0(2131742036, null));
        }
        wrd j = nu0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (this.u0) {
            return;
        }
        boolean z = (j == null || (hycVar = j.status) == null || !xci.c(hycVar.overall_revenue)) ? false : true;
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
        int M = pm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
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
        wn0 wn0Var = this.b0;
        float f = wn0Var == null ? 0.0f : wn0Var.e;
        wn0 wn0Var2 = this.c0;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (wn0Var2 != null ? wn0Var2.e : 0.0f)) * pm.M(44.0f)));
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.K = false;
        this.I = pm.M(238.0f);
        ria riaVar = new ria(context);
        this.Y = riaVar;
        final byte b2 = 1;
        riaVar.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            hm5 hm5Var = this.parentLayout;
            this.f0 = (hm5Var == null || !((ActionBarLayout) hm5Var).W0) ? pm.m : 0;
            this.g0 = pm.n;
        }
        this.Y.setGeometry(new pcb(this, b2));
        this.Y.A(-b50.z(48.0f, this.f0, -pm.M(8.0f)), -b50.z(48.0f, this.g0, -pm.M(8.0f)));
        ria riaVar2 = this.Y;
        riaVar2.getClass();
        this.Z = new zf8((byte) 13, context, riaVar2);
        this.X = new nxa(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new zf8((byte) 18, context, this);
        super.createView(context);
        h45 h45Var = this.s;
        getBaseSimpleGlass().j(h45Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        byte b3 = 10;
        getBaseSimpleGlass().p = new vh0(this, new nwa(h45Var, b2), b3);
        View tabsContainer = this.X.getTabsContainer();
        View view = new View(getParentActivity());
        this.a0 = view;
        view.setAlpha(0.0f);
        ria riaVar3 = this.Y;
        riaVar3.addView(this.a0, riaVar3.indexOfChild(tabsContainer), f2i.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        ape apeVar = new ape(this, b2);
        q33 q33Var = q33.h;
        wn0 wn0Var = new wn0(0, apeVar, q33Var, 380L, false);
        this.b0 = wn0Var;
        this.c0 = new wn0(1, new ape(this, (byte) 2), q33Var, 380L, false);
        this.d0 = new wn0(2, new ape(this, (byte) 3), q33Var, 380L, false);
        wn0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.N(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new uha(this, b3));
        O0();
        zm0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(n3h.m(this.resourceProvider));
        c.r(pm.M(9.66f));
        c.s(pm.M(18.0f));
        tabsContainer.setBackground(c);
        hm5 hm5Var2 = this.parentLayout;
        if (hm5Var2 != null && ((ActionBarLayout) hm5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        x0g x0gVar = new x0g(jq7.z2, context, false);
        this.W = x0gVar;
        x0gVar.setStarParticlesView(this.e);
        this.V.addView(this.W, f2i.d(jq7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        r0(md6.M0(2131749170, null), pm.I2(pm.S2(md6.M0(u45.c(this.currentAccount) ? 2131749171 : 2131749172, null), -1, 0, new wg1(context, (byte) 24), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33Var);
        wb3Var.n(350L);
        this.c.setItemAnimator(wb3Var);
        this.c.setOnItemClickListener(new k09(this, (byte) 21));
        this.s.addView(new gk4(getParentActivity()), f2i.c(-1.0f, -1));
        nva.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, pm.M(20.0f), 0, pm.M(10.0f));
        xo xoVar = new xo(getParentActivity(), false, true, false);
        this.o0 = xoVar;
        xoVar.setTypeface(pm.o());
        this.o0.setTextSize(pm.M(32.0f));
        this.o0.setGravity(17);
        fwe.U(this.o0, eve.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        jm2 jm2Var = new jm2(R.drawable.mini_gram_72, 0);
        jm2Var.d = false;
        jm2Var.L = 0.5f;
        jm2Var.M = 0.5f;
        jm2Var.r = -pm.M(3.0f);
        jm2Var.s = 0.0f;
        this.n0.setSpan(jm2Var, 0, 1, 33);
        this.m0.addView(this.o0, f2i.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        xo xoVar2 = new xo(getParentActivity(), false, false, false);
        this.p0 = xoVar2;
        xoVar2.setTextSize(pm.M(14.0f));
        this.p0.setGravity(17);
        this.p0.setText(md6.M0(2131742036, null));
        fwe.U(this.p0, eve.t6, this.resourceProvider);
        this.m0.addView(this.p0, f2i.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.q0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = u45.c(this.currentAccount);
        this.u0 = c2;
        if (c2) {
            this.t0 = true;
            e61 e61Var = new e61(this.resourceProvider, getParentActivity(), true);
            e61Var.setRoundRadius(24);
            this.r0 = e61Var;
            e61Var.i(md6.M0(2131749164, null), false, true);
            this.r0.setOnClickListener(new View.OnClickListener(this) { // from class: bpe
                public final /* synthetic */ epe b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    epe epeVar = this.b;
                    switch (b4) {
                        case 0:
                            e61 e61Var2 = epeVar.r0;
                            if (e61Var2 != null && !e61Var2.U) {
                                e61Var2.setLoading(true);
                                int currentAccount = epeVar.getCurrentAccount();
                                de2 de2Var = new de2(e61Var2, epeVar, (byte) 16);
                                oie oieVar = new oie();
                                oieVar.ton = true;
                                oieVar.peer = new a3c();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(oieVar, new l45(de2Var, (byte) 0));
                                break;
                            }
                            break;
                        default:
                            epeVar.presentFragment(new du0(1, epeVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.q0.addView(this.r0, f2i.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            e61 e61Var2 = new e61(this.resourceProvider, getParentActivity(), true);
            e61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new jm2(R.drawable.mini_stats, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) md6.M0(2131743393, null));
            e61Var2.i(spannableStringBuilder, false, true);
            e61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: bpe
                public final /* synthetic */ epe b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    epe epeVar = this.b;
                    switch (b4) {
                        case 0:
                            e61 e61Var22 = epeVar.r0;
                            if (e61Var22 != null && !e61Var22.U) {
                                e61Var22.setLoading(true);
                                int currentAccount = epeVar.getCurrentAccount();
                                de2 de2Var = new de2(e61Var22, epeVar, (byte) 16);
                                oie oieVar = new oie();
                                oieVar.ton = true;
                                oieVar.peer = new a3c();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(oieVar, new l45(de2Var, (byte) 0));
                                break;
                            }
                            break;
                        default:
                            epeVar.presentFragment(new du0(1, epeVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.q0.addView(e61Var2, f2i.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.m0.addView(this.q0, f2i.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        this.q0.setAlpha(this.t0 ? 1.0f : 0.0f);
        this.q0.setVisibility(this.t0 ? 0 : 8);
        N0();
        zb zbVar = this.v0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.B3) {
            C0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            n0();
            return;
        }
        if (i == jq7.F3) {
            nva v = nva.v(this.currentAccount, true);
            if (this.s0 != v.K(0)) {
                this.s0 = v.K(0);
                C0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                n0();
                return;
            }
            return;
        }
        if (i == jq7.G3) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
                return;
            }
            return;
        }
        if (i == jq7.E3) {
            N0();
        } else if (i == jq7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            N0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return eve.v0(null, eve.c5, false);
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ria riaVar = this.Y;
        return riaVar == null || motionEvent == null || riaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.getViewPager().b == 0;
    }

    @Override // i45
    public final void n0() {
        ria riaVar;
        super.n0();
        if (this.i0 && (riaVar = this.Y) != null && this.e0 != -1) {
            riaVar.a();
        }
        this.i0 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.B3);
        jq7.f(this.currentAccount).b(this, jq7.E3);
        jq7.f(this.currentAccount).b(this, jq7.F3);
        jq7.f(this.currentAccount).b(this, jq7.G3);
        jq7.f(this.currentAccount).b(this, jq7.I3);
        nva.v(this.currentAccount, true).Q(true);
        nva.v(this.currentAccount, true).P();
        nu0.g(this.currentAccount).j(getUserConfig().e(), true);
        nva.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        a89 a89Var = this.c;
        if (a89Var != null) {
            a89Var.removeCallbacks(this.j0);
        }
        jq7.f(this.currentAccount).n(this, jq7.B3);
        jq7.f(this.currentAccount).n(this, jq7.E3);
        jq7.f(this.currentAccount).n(this, jq7.F3);
        jq7.f(this.currentAccount).n(this, jq7.G3);
        jq7.f(this.currentAccount).n(this, jq7.I3);
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        K0();
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        x0g x0gVar = this.W;
        if (x0gVar != null) {
            x0gVar.setPaused(true);
        }
    }

    @Override // i45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        x0g x0gVar = this.W;
        if (x0gVar != null) {
            x0gVar.setPaused(false);
        }
    }

    @Override // i45
    public final void p0() {
        this.s.addView(this.Y, f2i.c(-1.0f, -1));
        this.Y.v(this.c, new ape(this, (byte) 0));
        ria riaVar = this.Y;
        nxa nxaVar = this.X;
        srf viewPager = nxaVar.getViewPager();
        nxa nxaVar2 = this.X;
        Objects.requireNonNull(nxaVar2);
        riaVar.y(nxaVar, viewPager, new d4b((Object) nxaVar2, (byte) 6));
        this.Y.z(this.X.getTabsContainer());
        this.X.getTabsContainer().setLayoutParams(f2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        K0();
    }

    @Override // i45
    public final d89 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new kxa(this, (byte) 5), getResourceProvider(), (byte) 6);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // i45
    public final h66 t0(Context context) {
        ria riaVar = this.Y;
        riaVar.getClass();
        return new bf2((Object) riaVar, (byte) 5);
    }

    @Override // i45
    public final ita u0() {
        return new cpe(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // i45
    public final boolean v0() {
        return false;
    }

    @Override // i45
    public final View w0(Context context) {
        throw null;
    }

    @Override // i45
    public final float y0() {
        a89 a89Var = this.c;
        if (a89Var == null) {
            return 0.0f;
        }
        return a89Var.getY();
    }

    @Override // i45
    public final View z0() {
        return this.Y;
    }
}
