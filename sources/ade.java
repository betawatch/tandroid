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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ade extends y85 implements uv7 {
    public FrameLayout V;
    public hpf W;
    public r7b X;
    public msa Y;
    public cu8 Z;
    public View a0;
    public fo0 b0;
    public fo0 c0;
    public fo0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public cu8 k0;
    public final boolean l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public vo o0;
    public vo p0;
    public LinearLayout q0;
    public v61 r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public xb v0;
    public int e0 = -1;
    public final ghb j0 = new ghb(this, 11);

    public ade() {
        boolean z;
        a.t();
        if (y21.a()) {
            z = true;
        } else {
            a.q();
            z = false;
        }
        this.l0 = z;
        this.Q = true;
    }

    @Override // y85
    public final void A0(boolean z) {
        fo0 fo0Var = this.d0;
        if (fo0Var == null || fo0Var.f == z) {
            return;
        }
        fo0Var.a(z, true);
    }

    @Override // y85
    public final void B0(float f) {
        hpf hpfVar = this.W;
        if (hpfVar != null) {
            hpfVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override // y85
    public final void C0() {
        super.C0();
        msa msaVar = this.Y;
        this.i0 = msaVar != null && msaVar.i0;
        kf9 kf9Var = this.c;
        if (kf9Var == null || this.T < 0) {
            return;
        }
        this.U -= kf9Var.getPaddingTop();
    }

    @Override // y85
    public final boolean H0() {
        return true;
    }

    public final void K0() {
        O0();
        kf9 kf9Var = this.c;
        if (kf9Var == null || this.Y == null || kf9Var.getLayoutParams() == null) {
            return;
        }
        int z = h50.z(48.0f, this.f0, -nm.M(8.0f));
        int z2 = h50.z(48.0f, this.g0, -nm.M(8.0f));
        nm.A3(this.c, 0, z, 0, z2);
        kf9 kf9Var2 = this.c;
        int i = -z;
        kf9Var2.setPadding(kf9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void L0(ArrayList arrayList, o4f o4fVar) {
        kf9 kf9Var;
        msa msaVar = this.Y;
        boolean z = msaVar != null && msaVar.i0;
        this.e0 = -1;
        if (getParentActivity() != null) {
            o5b v = o5b.v(this.currentAccount, true);
            ub ubVar = (ub) super.w0(getParentActivity());
            d3f d3fVar = new d3f(-2);
            d3fVar.c = ubVar;
            arrayList.add(d3fVar);
            arrayList.add(d3f.k(this.m0));
            boolean z2 = this.l0;
            if (z2 && !k95.c(this.currentAccount)) {
                arrayList.add(d3f.E(ki6.M0(2131749173, null)));
            }
            boolean K = v.K(0);
            this.s0 = K;
            if (!K) {
                arrayList.add(d3f.m(this.k0));
                return;
            }
            if (!z2 || k95.c(this.currentAccount)) {
                arrayList.add(d3f.E(null));
            }
            this.e0 = arrayList.size();
            arrayList.add(d3f.n(this.Z, -2));
            if (!z || (kf9Var = this.c) == null) {
                return;
            }
            ghb ghbVar = this.j0;
            kf9Var.removeCallbacks(ghbVar);
            this.c.post(ghbVar);
        }
    }

    public final void M0(int i) {
        d3f G;
        xb xbVar = this.v0;
        if (xbVar == null || (G = xbVar.G(i)) == null) {
            return;
        }
        int i2 = G.d;
        if (i2 == -1) {
            this.v0.O(true);
            return;
        }
        if (i2 == -2) {
            o5b.v(this.currentAccount, true).r();
            z35.c1(true, ml0.a(this.currentAccount).b());
        } else if (i2 == -3) {
            o5b.v(this.currentAccount, true).V();
            this.v0.O(true);
        } else if (i2 == -4) {
            if (gj7.w1(this.currentAccount).B2()) {
                jog.b(this.currentAccount);
            } else {
                presentFragment(new ai1(getUserConfig().e()));
            }
        }
    }

    public final void N0() {
        pqc pqcVar;
        o5b v = o5b.v(this.currentAccount, true);
        double d = getMessagesController().r4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) s7b.P0(m, 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        vo voVar = this.p0;
        if (i > 0) {
            voVar.setText("≈" + ck0.h().e(i, "USD"));
        } else {
            voVar.setText(ki6.M0(2131742135, null));
        }
        egd j = bv0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (this.u0) {
            return;
        }
        boolean z = (j == null || (pqcVar = j.status) == null || !pqcVar.overall_revenue.positive()) ? false : true;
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
        int M = nm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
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
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (fo0Var2 != null ? fo0Var2.e : 0.0f)) * nm.M(44.0f)));
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.K = false;
        this.I = nm.M(238.0f);
        msa msaVar = new msa(context);
        this.Y = msaVar;
        final byte b2 = 1;
        msaVar.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            jr5 jr5Var = this.parentLayout;
            this.f0 = (jr5Var == null || !((ActionBarLayout) jr5Var).W0) ? nm.m : 0;
            this.g0 = nm.n;
        }
        byte b3 = 3;
        this.Y.setGeometry(new x6b(this, b3));
        this.Y.A(-h50.z(48.0f, this.f0, -nm.M(8.0f)), -h50.z(48.0f, this.g0, -nm.M(8.0f)));
        msa msaVar2 = this.Y;
        msaVar2.getClass();
        byte b4 = 10;
        this.Z = new cu8(b4, context, msaVar2);
        this.X = new r7b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new cu8((byte) 15, context, this);
        super.createView(context);
        x85 x85Var = this.s;
        getBaseSimpleGlass().j(x85Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new ci0(this, new o6b(x85Var, b2), b4);
        View tabsContainer = this.X.getTabsContainer();
        View view = new View(getParentActivity());
        this.a0 = view;
        view.setAlpha(0.0f);
        msa msaVar3 = this.Y;
        msaVar3.addView(this.a0, msaVar3.indexOfChild(tabsContainer), nqh.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        wce wceVar = new wce(this, b2);
        h63 h63Var = h63.h;
        fo0 fo0Var = new fo0(0, wceVar, h63Var, 380L, false);
        this.b0 = fo0Var;
        this.c0 = new fo0(1, new wce(this, (byte) 2), h63Var, 380L, false);
        this.d0 = new fo0(2, new wce(this, b3), h63Var, 380L, false);
        fo0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.N(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new hsa(this, (byte) 9));
        O0();
        in0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(ksg.m(this.resourceProvider));
        c.r(nm.M(9.66f));
        c.s(nm.M(18.0f));
        tabsContainer.setBackground(c);
        jr5 jr5Var2 = this.parentLayout;
        if (jr5Var2 != null && ((ActionBarLayout) jr5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        hpf hpfVar = new hpf(yv7.z2, context, false);
        this.W = hpfVar;
        hpfVar.setStarParticlesView(this.e);
        this.V.addView(this.W, nqh.d(yv7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        r0(ki6.M0(2131749170, null), nm.I2(nm.S2(ki6.M0(k95.c(this.currentAccount) ? 2131749171 : 2131749172, null), -1, 0, new qh1(context, (byte) 24), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63Var);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        this.c.setOnItemClickListener(new i79(this, (byte) 21));
        this.s.addView(new lo4(getParentActivity()), nqh.c(-1.0f, -1));
        o5b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, nm.M(20.0f), 0, nm.M(10.0f));
        vo voVar = new vo(getParentActivity(), false, true, false);
        this.o0 = voVar;
        voVar.setTypeface(nm.o());
        this.o0.setTextSize(nm.M(32.0f));
        this.o0.setGravity(17);
        cke.U(this.o0, aje.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        so2 so2Var = new so2(R.drawable.mini_gram_72, 0);
        so2Var.d = false;
        so2Var.L = 0.5f;
        so2Var.M = 0.5f;
        so2Var.r = -nm.M(3.0f);
        so2Var.s = 0.0f;
        this.n0.setSpan(so2Var, 0, 1, 33);
        this.m0.addView(this.o0, nqh.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        vo voVar2 = new vo(getParentActivity(), false, false, false);
        this.p0 = voVar2;
        voVar2.setTextSize(nm.M(14.0f));
        this.p0.setGravity(17);
        this.p0.setText(ki6.M0(2131742135, null));
        cke.U(this.p0, aje.t6, this.resourceProvider);
        this.m0.addView(this.p0, nqh.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.q0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = k95.c(this.currentAccount);
        this.u0 = c2;
        if (c2) {
            this.t0 = true;
            v61 v61Var = new v61(this.resourceProvider, getParentActivity(), true);
            v61Var.setRoundRadius(24);
            this.r0 = v61Var;
            v61Var.i(ki6.M0(2131749164, null), false, true);
            this.r0.setOnClickListener(new View.OnClickListener(this) { // from class: xce
                public final /* synthetic */ ade b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b;
                    ade adeVar = this.b;
                    switch (b5) {
                        case 0:
                            v61 v61Var2 = adeVar.r0;
                            if (v61Var2 != null && !v61Var2.U) {
                                v61Var2.setLoading(true);
                                int currentAccount = adeVar.getCurrentAccount();
                                jg2 jg2Var = new jg2(v61Var2, adeVar, (byte) 16);
                                i6e i6eVar = new i6e();
                                i6eVar.ton = true;
                                i6eVar.peer = new y5c();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(i6eVar, new b95(jg2Var, (byte) 0));
                                break;
                            }
                            break;
                        default:
                            adeVar.presentFragment(new ru0(1, adeVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.q0.addView(this.r0, nqh.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            v61 v61Var2 = new v61(this.resourceProvider, getParentActivity(), true);
            v61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new so2(R.drawable.mini_stats, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ki6.M0(2131743491, null));
            v61Var2.i(spannableStringBuilder, false, true);
            v61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: xce
                public final /* synthetic */ ade b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b2;
                    ade adeVar = this.b;
                    switch (b5) {
                        case 0:
                            v61 v61Var22 = adeVar.r0;
                            if (v61Var22 != null && !v61Var22.U) {
                                v61Var22.setLoading(true);
                                int currentAccount = adeVar.getCurrentAccount();
                                jg2 jg2Var = new jg2(v61Var22, adeVar, (byte) 16);
                                i6e i6eVar = new i6e();
                                i6eVar.ton = true;
                                i6eVar.peer = new y5c();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(i6eVar, new b95(jg2Var, (byte) 0));
                                break;
                            }
                            break;
                        default:
                            adeVar.presentFragment(new ru0(1, adeVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.q0.addView(v61Var2, nqh.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.m0.addView(this.q0, nqh.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        this.q0.setAlpha(this.t0 ? 1.0f : 0.0f);
        this.q0.setVisibility(this.t0 ? 0 : 8);
        N0();
        xb xbVar = this.v0;
        if (xbVar != null) {
            xbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.B3) {
            C0();
            xb xbVar = this.v0;
            if (xbVar != null) {
                xbVar.O(true);
            }
            p0();
            return;
        }
        if (i == yv7.F3) {
            o5b v = o5b.v(this.currentAccount, true);
            if (this.s0 != v.K(0)) {
                this.s0 = v.K(0);
                C0();
                xb xbVar2 = this.v0;
                if (xbVar2 != null) {
                    xbVar2.O(false);
                }
                p0();
                return;
            }
            return;
        }
        if (i == yv7.G3) {
            xb xbVar3 = this.v0;
            if (xbVar3 != null) {
                xbVar3.O(true);
                return;
            }
            return;
        }
        if (i == yv7.E3) {
            N0();
        } else if (i == yv7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            N0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return aje.v0(null, aje.c5, false);
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        msa msaVar = this.Y;
        return msaVar == null || motionEvent == null || msaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.getViewPager().b == 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.B3);
        yv7.f(this.currentAccount).b(this, yv7.E3);
        yv7.f(this.currentAccount).b(this, yv7.F3);
        yv7.f(this.currentAccount).b(this, yv7.G3);
        yv7.f(this.currentAccount).b(this, yv7.I3);
        o5b.v(this.currentAccount, true).Q(true);
        o5b.v(this.currentAccount, true).P();
        bv0.g(this.currentAccount).j(getUserConfig().e(), true);
        o5b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        kf9 kf9Var = this.c;
        if (kf9Var != null) {
            kf9Var.removeCallbacks(this.j0);
        }
        yv7.f(this.currentAccount).n(this, yv7.B3);
        yv7.f(this.currentAccount).n(this, yv7.E3);
        yv7.f(this.currentAccount).n(this, yv7.F3);
        yv7.f(this.currentAccount).n(this, yv7.G3);
        yv7.f(this.currentAccount).n(this, yv7.I3);
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        K0();
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        hpf hpfVar = this.W;
        if (hpfVar != null) {
            hpfVar.setPaused(true);
        }
    }

    @Override // y85, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        hpf hpfVar = this.W;
        if (hpfVar != null) {
            hpfVar.setPaused(false);
        }
    }

    @Override // y85
    public final void p0() {
        msa msaVar;
        super.p0();
        if (this.i0 && (msaVar = this.Y) != null && this.e0 != -1) {
            msaVar.a();
        }
        this.i0 = false;
    }

    @Override // y85
    public final void q0() {
        this.s.addView(this.Y, nqh.c(-1.0f, -1));
        this.Y.v(this.c, new wce(this, (byte) 0));
        msa msaVar = this.Y;
        r7b r7bVar = this.X;
        tff viewPager = r7bVar.getViewPager();
        r7b r7bVar2 = this.X;
        Objects.requireNonNull(r7bVar2);
        msaVar.y(r7bVar, viewPager, new uce((Object) r7bVar2, (byte) 2));
        this.Y.z(this.X.getTabsContainer());
        this.X.getTabsContainer().setLayoutParams(nqh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        K0();
    }

    @Override // y85
    public final of9 s0() {
        xb xbVar = new xb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new o7b(this, (byte) 5), getResourceProvider(), (byte) 6);
        this.v0 = xbVar;
        xbVar.r = false;
        return xbVar;
    }

    @Override // y85
    public final tb6 t0(Context context) {
        msa msaVar = this.Y;
        msaVar.getClass();
        return new ih2((Object) msaVar, (byte) 5);
    }

    @Override // y85
    public final j3b u0() {
        return new yce(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // y85
    public final boolean v0() {
        return false;
    }

    @Override // y85
    public final View w0(Context context) {
        throw null;
    }

    @Override // y85
    public final float y0() {
        kf9 kf9Var = this.c;
        if (kf9Var == null) {
            return 0.0f;
        }
        return kf9Var.getY();
    }

    @Override // y85
    public final View z0() {
        return this.Y;
    }
}
