// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ch5 extends e implements ss7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public woa P;
    public boolean Q;
    public final boolean R;
    public ah5 S;
    public FrameLayout a;
    public r5b b;
    public zm4 c;
    public rb9 d;
    public st e;
    public bh5 f;
    public l86 h;
    public int n;
    public dpd r;
    public boolean s;
    public lqb w;
    public final long x;
    public int y;

    public ch5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.R = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.Di));
        hashSet.add(Integer.valueOf(ave.Ei));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.C6));
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(rf6.M0(this.R ? 2131749085 : 2131749039, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 27));
        woa a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        this.P = a;
        a.O();
        a.H0 = new n30(this, (byte) 12);
        this.P.setSearchFieldHint(rf6.M0(2131745365, null));
        this.e = new st((byte) 11, context, (Object) this);
        this.f = new bh5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.d = rb9Var;
        rb9Var.z1();
        this.d.setSectionsDrawBackground(true);
        ad3 ad3Var = new ad3();
        ad3Var.n(200L);
        ad3Var.m = true;
        this.d.setItemAnimator(ad3Var);
        l86 l86Var = new l86();
        this.h = l86Var;
        l86Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        bwe.h(ave.X5, null, frameLayout2);
        zm4 zm4Var = new zm4(context, getResourceProvider());
        this.c = zm4Var;
        zm4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(pm.q.y / pm.O(58.0f)));
        this.a.addView(this.c, g2i.c(-1.0f, -1));
        r5b r5bVar = new r5b(context, this.c, 1, null);
        this.b = r5bVar;
        c27.r(r5bVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, g2i.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new si4(this, (byte) 6));
        this.d.setOnScrollListener(new qo2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.z0) {
            if (((Integer) objArr[0]).intValue() == l0()) {
                s0(true);
                return;
            }
            return;
        }
        if (i != ws7.V) {
            if (i == ws7.D0) {
                long longValue = ((Long) objArr[0]).longValue();
                if (k0(this.w) == null || k0(this.w).id != longValue) {
                    return;
                }
                s0(true);
                return;
            }
            return;
        }
        lqb lqbVar = (lqb) objArr[0];
        if (lqbVar.id == this.x) {
            if (this.w == null && k0(lqbVar) != null) {
                this.r = cw6.e0(this.currentAccount).b0(k0(lqbVar));
            }
            this.w = lqbVar;
            s0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final rzc k0(lqb lqbVar) {
        if (lqbVar == null) {
            return null;
        }
        return this.R ? lqbVar.emojiset : lqbVar.stickerset;
    }

    public final int l0() {
        return this.R ? 5 : 0;
    }

    public final /* synthetic */ void m0(int i, View view) {
        if (getParentActivity() != null) {
            if (!this.Q) {
                if (i >= this.I && i < this.J) {
                    o0((dpd) cw6.e0(this.currentAccount).u0(l0()).get(i - this.I), ((j6b) view).a(), false);
                }
                if (i == this.N) {
                    o0(this.r, true, false);
                    return;
                }
                return;
            }
            if (i > this.f.d.size()) {
                boolean a = ((j6b) view).a();
                bh5 bh5Var = this.f;
                o0((dpd) bh5Var.e.get((i - bh5Var.d.size()) - 1), a, false);
            } else if (i != this.f.d.size()) {
                o0((dpd) this.f.d.get(i), ((j6b) view).a(), true);
            }
        }
    }

    public final void n0(jxb jxbVar) {
        if (jxbVar != null) {
            if (getParentActivity() != null) {
                Toast.makeText(getParentActivity(), rf6.M0(2131751028, null) + "\n" + jxbVar.text, 0).show();
                return;
            }
            return;
        }
        dpd dpdVar = this.r;
        boolean z = this.R;
        if (dpdVar == null) {
            lqb lqbVar = this.w;
            if (z) {
                lqbVar.emojiset = null;
            } else {
                lqbVar.stickerset = null;
            }
        } else {
            rzc rzcVar = dpdVar.set;
            lqb lqbVar2 = this.w;
            if (z) {
                lqbVar2.emojiset = rzcVar;
            } else {
                lqbVar2.stickerset = rzcVar;
            }
            cw6 e0 = cw6.e0(this.currentAccount);
            dpd dpdVar2 = this.r;
            e0.Q.k(dpdVar2.set.id, dpdVar2);
        }
        t0();
        lqb lqbVar3 = this.w;
        if (z) {
            rzc rzcVar2 = lqbVar3.emojiset;
            int i = lqbVar3.flags2;
            if (rzcVar2 != null) {
                lqbVar3.flags2 = i | 1024;
            } else {
                lqbVar3.flags2 = i & (-1025);
            }
        } else {
            rzc rzcVar3 = lqbVar3.stickerset;
            int i2 = lqbVar3.flags;
            if (rzcVar3 == null) {
                lqbVar3.flags = i2 | 256;
            } else {
                lqbVar3.flags = i2 & (-257);
            }
        }
        wi7.c0(this.currentAccount).U1(this.w, false);
        ws7.f(this.currentAccount).k(ws7.V, this.w, 0, Boolean.TRUE, Boolean.FALSE);
        ws7.f(this.currentAccount).k(ws7.w3, Long.valueOf(this.w.id), Boolean.valueOf(z));
        finishFragment();
    }

    public final void o0(dpd dpdVar, boolean z, boolean z2) {
        c7c c7cVar;
        if (z2) {
            c7c c7cVar2 = new c7c();
            c7cVar2.short_name = dpdVar.set.short_name;
            c7cVar = c7cVar2;
        } else {
            c7cVar = null;
        }
        l7b l7bVar = new l7b(getParentActivity(), this, c7cVar, !z2 ? dpdVar : null, null, null);
        l7bVar.W1 = new yy(this, z, dpdVar);
        l7bVar.P0();
        pm.x1(getParentActivity().getCurrentFocus());
        l7bVar.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        cw6.e0(this.currentAccount).E(l0());
        ws7.f(this.currentAccount).b(this, ws7.z0);
        ws7.f(this.currentAccount).b(this, ws7.V);
        ws7.f(this.currentAccount).b(this, ws7.D0);
        s0(true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        lqb lqbVar;
        m3e m3eVar;
        dpd dpdVar;
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.z0);
        ws7.f(this.currentAccount).n(this, ws7.V);
        ws7.f(this.currentAccount).n(this, ws7.D0);
        if ((this.r != null || this.s) && (lqbVar = this.w) != null) {
            if (k0(lqbVar) == null || (dpdVar = this.r) == null || dpdVar.set.id != k0(this.w).id) {
                if (k0(this.w) == null && this.r == null) {
                    return;
                }
                boolean z = this.R;
                long j = this.x;
                if (z) {
                    k3e k3eVar = new k3e();
                    k3eVar.channel = gg7.w1(this.currentAccount).j1(j);
                    if (this.s) {
                        k3eVar.stickerset = new z6c();
                        m3eVar = k3eVar;
                    } else {
                        a7c a7cVar = new a7c();
                        k3eVar.stickerset = a7cVar;
                        rzc rzcVar = this.r.set;
                        a7cVar.id = rzcVar.id;
                        a7cVar.access_hash = rzcVar.access_hash;
                        m3eVar = k3eVar;
                    }
                } else {
                    m3e m3eVar2 = new m3e();
                    m3eVar2.channel = gg7.w1(this.currentAccount).j1(j);
                    if (this.s) {
                        m3eVar2.stickerset = new z6c();
                        m3eVar = m3eVar2;
                    } else {
                        gg7.w1(this.currentAccount).e4.edit().remove("group_hide_stickers_" + this.w.id).apply();
                        a7c a7cVar2 = new a7c();
                        m3eVar2.stickerset = a7cVar2;
                        rzc rzcVar2 = this.r.set;
                        a7cVar2.id = rzcVar2.id;
                        a7cVar2.access_hash = rzcVar2.access_hash;
                        m3eVar = m3eVar2;
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(m3eVar, new zg5(this, (byte) 0));
            }
        }
    }

    public final void p0(dpd dpdVar) {
        int i = this.n;
        if (dpdVar == null) {
            if (this.r != null) {
                os2.v(null, 2131749020, j41.b0(this), R.raw.done, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = dpdVar;
            this.s = false;
            os2.v(null, 2131749020, j41.b0(this), R.raw.done, 36);
        }
        t0();
        r0(this.r, false);
        if (i != -1) {
            if (!this.Q) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.W(childAt).b() == this.I + i) {
                        ((j6b) childAt).b(false, true);
                        break;
                    }
                }
            }
            this.e.g(this.I + i);
        }
        if (this.n != -1) {
            if (!this.Q) {
                for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                    View childAt2 = this.d.getChildAt(i3);
                    if (this.d.W(childAt2).b() == this.I + this.n) {
                        ((j6b) childAt2).b(true, true);
                        return;
                    }
                }
            }
            this.e.g(this.I + this.n);
        }
    }

    public final void q0(lqb lqbVar) {
        this.w = lqbVar;
        if (k0(lqbVar) != null) {
            this.r = cw6.e0(this.currentAccount).b0(k0(this.w));
        }
    }

    public final void r0(dpd dpdVar, boolean z) {
        if (this.R) {
            int i = this.N;
            if (dpdVar == null) {
                boolean z2 = i > 0;
                this.r = null;
                if (z2) {
                    this.e.s(i);
                    if (z) {
                        this.e.g(this.M);
                    }
                }
                s0(false);
                ah5 ah5Var = this.S;
                ah5Var.b = false;
                ah5Var.invalidate();
                return;
            }
            boolean z3 = i == -1;
            this.r = dpdVar;
            s0(false);
            st stVar = this.e;
            int i2 = this.N;
            if (z3) {
                stVar.i(i2);
            } else {
                stVar.g(i2);
            }
            if (z) {
                this.e.g(this.M);
            }
            ah5 ah5Var2 = this.S;
            ah5Var2.b = true;
            ah5Var2.invalidate();
        }
    }

    public final void s0(boolean z) {
        st stVar;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.K = 0;
        if (this.R) {
            this.L = 0;
            int i = 2;
            this.K = 2;
            this.M = 1;
            if (this.r != null) {
                this.K = 3;
                this.N = 2;
                i = 3;
            }
            this.K = i + 1;
            this.O = i;
        }
        ArrayList u0 = cw6.e0(this.currentAccount).u0(l0());
        if (u0.isEmpty()) {
            this.H = -1;
            this.I = -1;
            this.J = -1;
        } else {
            int i2 = this.K;
            int i3 = i2 + 1;
            this.K = i3;
            this.H = i2;
            this.I = i3;
            this.J = u0.size() + i3;
            this.K = u0.size() + this.K;
        }
        int i4 = this.K;
        this.K = i4 + 1;
        this.y = i4;
        t0();
        if (!z || (stVar = this.e) == null) {
            return;
        }
        stVar.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0() {
        long j;
        ArrayList u0 = cw6.e0(this.currentAccount).u0(l0());
        this.n = -1;
        if (!this.s) {
            dpd dpdVar = this.r;
            if (dpdVar != null) {
                j = dpdVar.set.id;
            } else if (k0(this.w) != null) {
                j = k0(this.w).id;
            }
            if (j == 0) {
                for (int i = 0; i < u0.size(); i++) {
                    if (((dpd) u0.get(i)).set.id == j) {
                        this.n = i;
                        return;
                    }
                }
                return;
            }
            return;
        }
        j = 0;
        if (j == 0) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public ch5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
