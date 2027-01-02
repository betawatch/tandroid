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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gf5 extends e implements fq7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public zja P;
    public boolean Q;
    public final boolean R;
    public ef5 S;
    public FrameLayout a;
    public r0b b;
    public fl4 c;
    public a89 d;
    public st e;
    public ff5 f;
    public h66 h;
    public int n;
    public jpd r;
    public boolean s;
    public nlb w;
    public final long x;
    public int y;

    public gf5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.R = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.Di));
        hashSet.add(Integer.valueOf(eve.Ei));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.V6));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.D6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.c6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(md6.M0(this.R ? 2131749085 : 2131749039, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 28));
        zja a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        this.P = a;
        a.O();
        a.H0 = new m30(this, (byte) 12);
        this.P.setSearchFieldHint(md6.M0(2131745365, null));
        this.e = new st((byte) 11, context, (Object) this);
        this.f = new ff5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a89 a89Var = new a89(context, null);
        this.d = a89Var;
        a89Var.z1();
        this.d.setSectionsDrawBackground(true);
        wb3 wb3Var = new wb3();
        wb3Var.n(200L);
        wb3Var.m = true;
        this.d.setItemAnimator(wb3Var);
        h66 h66Var = new h66();
        this.h = h66Var;
        h66Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        fwe.h(eve.X5, null, frameLayout2);
        fl4 fl4Var = new fl4(context, getResourceProvider());
        this.c = fl4Var;
        fl4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(pm.q.y / pm.O(58.0f)));
        this.a.addView(this.c, f2i.c(-1.0f, -1));
        r0b r0bVar = new r0b(context, this.c, 1, null);
        this.b = r0bVar;
        mlf.b(r0bVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, f2i.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new ah4(this, (byte) 6));
        this.d.setOnScrollListener(new un2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.z0) {
            if (((Integer) objArr[0]).intValue() == k0()) {
                t0(true);
                return;
            }
            return;
        }
        if (i != jq7.V) {
            if (i == jq7.D0) {
                long longValue = ((Long) objArr[0]).longValue();
                if (j0(this.w) == null || j0(this.w).id != longValue) {
                    return;
                }
                t0(true);
                return;
            }
            return;
        }
        nlb nlbVar = (nlb) objArr[0];
        if (nlbVar.id == this.x) {
            if (this.w == null && j0(nlbVar) != null) {
                this.r = ut6.e0(this.currentAccount).b0(j0(nlbVar));
            }
            this.w = nlbVar;
            t0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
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

    public final uzc j0(nlb nlbVar) {
        if (nlbVar == null) {
            return null;
        }
        return this.R ? nlbVar.emojiset : nlbVar.stickerset;
    }

    public final int k0() {
        return this.R ? 5 : 0;
    }

    public final /* synthetic */ void l0(int i, View view) {
        if (getParentActivity() != null) {
            if (!this.Q) {
                if (i >= this.I && i < this.J) {
                    n0((jpd) ut6.e0(this.currentAccount).u0(k0()).get(i - this.I), ((j1b) view).a(), false);
                }
                if (i == this.N) {
                    n0(this.r, true, false);
                    return;
                }
                return;
            }
            if (i > this.f.d.size()) {
                boolean a = ((j1b) view).a();
                ff5 ff5Var = this.f;
                n0((jpd) ff5Var.e.get((i - ff5Var.d.size()) - 1), a, false);
            } else if (i != this.f.d.size()) {
                n0((jpd) this.f.d.get(i), ((j1b) view).a(), true);
            }
        }
    }

    public final void m0(bvb bvbVar) {
        if (bvbVar != null) {
            if (getParentActivity() != null) {
                Toast.makeText(getParentActivity(), md6.M0(2131751028, null) + "\n" + bvbVar.text, 0).show();
                return;
            }
            return;
        }
        jpd jpdVar = this.r;
        boolean z = this.R;
        if (jpdVar == null) {
            nlb nlbVar = this.w;
            if (z) {
                nlbVar.emojiset = null;
            } else {
                nlbVar.stickerset = null;
            }
        } else {
            uzc uzcVar = jpdVar.set;
            nlb nlbVar2 = this.w;
            if (z) {
                nlbVar2.emojiset = uzcVar;
            } else {
                nlbVar2.stickerset = uzcVar;
            }
            ut6 e0 = ut6.e0(this.currentAccount);
            jpd jpdVar2 = this.r;
            e0.Q.k(jpdVar2.set.id, jpdVar2);
        }
        u0();
        nlb nlbVar3 = this.w;
        if (z) {
            uzc uzcVar2 = nlbVar3.emojiset;
            int i = nlbVar3.flags2;
            if (uzcVar2 != null) {
                nlbVar3.flags2 = i | 1024;
            } else {
                nlbVar3.flags2 = i & (-1025);
            }
        } else {
            uzc uzcVar3 = nlbVar3.stickerset;
            int i2 = nlbVar3.flags;
            if (uzcVar3 == null) {
                nlbVar3.flags = i2 | 256;
            } else {
                nlbVar3.flags = i2 & (-257);
            }
        }
        hg7.c0(this.currentAccount).U1(this.w, false);
        jq7.f(this.currentAccount).k(jq7.V, this.w, 0, Boolean.TRUE, Boolean.FALSE);
        jq7.f(this.currentAccount).k(jq7.w3, Long.valueOf(this.w.id), Boolean.valueOf(z));
        finishFragment();
    }

    public final void n0(jpd jpdVar, boolean z, boolean z2) {
        m5c m5cVar;
        if (z2) {
            m5c m5cVar2 = new m5c();
            m5cVar2.short_name = jpdVar.set.short_name;
            m5cVar = m5cVar2;
        } else {
            m5cVar = null;
        }
        i2b i2bVar = new i2b(getParentActivity(), this, m5cVar, !z2 ? jpdVar : null, null, null);
        i2bVar.W1 = new xy(this, z, jpdVar);
        i2bVar.P0();
        pm.x1(getParentActivity().getCurrentFocus());
        i2bVar.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ut6.e0(this.currentAccount).E(k0());
        jq7.f(this.currentAccount).b(this, jq7.z0);
        jq7.f(this.currentAccount).b(this, jq7.V);
        jq7.f(this.currentAccount).b(this, jq7.D0);
        t0(true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        nlb nlbVar;
        r3e r3eVar;
        jpd jpdVar;
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, jq7.z0);
        jq7.f(this.currentAccount).n(this, jq7.V);
        jq7.f(this.currentAccount).n(this, jq7.D0);
        if ((this.r != null || this.s) && (nlbVar = this.w) != null) {
            if (j0(nlbVar) == null || (jpdVar = this.r) == null || jpdVar.set.id != j0(this.w).id) {
                if (j0(this.w) == null && this.r == null) {
                    return;
                }
                boolean z = this.R;
                long j = this.x;
                if (z) {
                    p3e p3eVar = new p3e();
                    p3eVar.channel = rd7.w1(this.currentAccount).j1(j);
                    if (this.s) {
                        p3eVar.stickerset = new j5c();
                        r3eVar = p3eVar;
                    } else {
                        k5c k5cVar = new k5c();
                        p3eVar.stickerset = k5cVar;
                        uzc uzcVar = this.r.set;
                        k5cVar.id = uzcVar.id;
                        k5cVar.access_hash = uzcVar.access_hash;
                        r3eVar = p3eVar;
                    }
                } else {
                    r3e r3eVar2 = new r3e();
                    r3eVar2.channel = rd7.w1(this.currentAccount).j1(j);
                    if (this.s) {
                        r3eVar2.stickerset = new j5c();
                        r3eVar = r3eVar2;
                    } else {
                        rd7.w1(this.currentAccount).e4.edit().remove("group_hide_stickers_" + this.w.id).apply();
                        k5c k5cVar2 = new k5c();
                        r3eVar2.stickerset = k5cVar2;
                        uzc uzcVar2 = this.r.set;
                        k5cVar2.id = uzcVar2.id;
                        k5cVar2.access_hash = uzcVar2.access_hash;
                        r3eVar = r3eVar2;
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(r3eVar, new df5(this, (byte) 0));
            }
        }
    }

    public final void p0(jpd jpdVar) {
        int i = this.n;
        if (jpdVar == null) {
            if (this.r != null) {
                sr2.u(null, 2131749020, d41.b0(this), R.raw.done, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = jpdVar;
            this.s = false;
            sr2.u(null, 2131749020, d41.b0(this), R.raw.done, 36);
        }
        u0();
        s0(this.r, false);
        if (i != -1) {
            if (!this.Q) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.W(childAt).b() == this.I + i) {
                        ((j1b) childAt).b(false, true);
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
                        ((j1b) childAt2).b(true, true);
                        return;
                    }
                }
            }
            this.e.g(this.I + this.n);
        }
    }

    public final void r0(nlb nlbVar) {
        this.w = nlbVar;
        if (j0(nlbVar) != null) {
            this.r = ut6.e0(this.currentAccount).b0(j0(this.w));
        }
    }

    public final void s0(jpd jpdVar, boolean z) {
        if (this.R) {
            int i = this.N;
            if (jpdVar == null) {
                boolean z2 = i > 0;
                this.r = null;
                if (z2) {
                    this.e.s(i);
                    if (z) {
                        this.e.g(this.M);
                    }
                }
                t0(false);
                ef5 ef5Var = this.S;
                ef5Var.b = false;
                ef5Var.invalidate();
                return;
            }
            boolean z3 = i == -1;
            this.r = jpdVar;
            t0(false);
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
            ef5 ef5Var2 = this.S;
            ef5Var2.b = true;
            ef5Var2.invalidate();
        }
    }

    public final void t0(boolean z) {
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
        ArrayList u0 = ut6.e0(this.currentAccount).u0(k0());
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
        u0();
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
    public final void u0() {
        long j;
        ArrayList u0 = ut6.e0(this.currentAccount).u0(k0());
        this.n = -1;
        if (!this.s) {
            jpd jpdVar = this.r;
            if (jpdVar != null) {
                j = jpdVar.set.id;
            } else if (j0(this.w) != null) {
                j = j0(this.w).id;
            }
            if (j == 0) {
                for (int i = 0; i < u0.size(); i++) {
                    if (((jpd) u0.get(i)).set.id == j) {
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

    public gf5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
