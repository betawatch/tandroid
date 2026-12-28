// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ck5 extends e implements uv7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public tta P;
    public boolean Q;
    public final boolean R;
    public zj5 S;
    public FrameLayout a;
    public zab b;
    public kp4 c;
    public kf9 d;
    public ak5 e;
    public bk5 f;
    public tb6 h;
    public int n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public vub w;
    public final long x;
    public int y;

    public ck5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.R = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.Di));
        hashSet.add(Integer.valueOf(aje.Ei));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(this.R ? 2131749085 : 2131749039, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 27));
        tta a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        this.P = a;
        a.N();
        a.H0 = new s30(this, (byte) 12);
        this.P.setSearchFieldHint(ki6.M0(2131745398, null));
        this.e = new ak5(this, context);
        this.f = new bk5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.d = kf9Var;
        kf9Var.z1();
        this.d.setSectionsDrawBackground(true);
        qe3 qe3Var = new qe3();
        qe3Var.n(200L);
        qe3Var.m = true;
        this.d.setItemAnimator(qe3Var);
        tb6 tb6Var = new tb6();
        this.h = tb6Var;
        tb6Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        cke.h(aje.X5, null, frameLayout2);
        kp4 kp4Var = new kp4(context, getResourceProvider());
        this.c = kp4Var;
        kp4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(nm.q.y / nm.O(58.0f)));
        this.a.addView(this.c, nqh.c(-1.0f, -1));
        zab zabVar = new zab(context, this.c, 1, null);
        this.b = zabVar;
        wa7.b(zabVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, nqh.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new dl4(this, (byte) 6));
        this.d.setOnScrollListener(new eq2(this, (byte) 22));
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.z0) {
            if (((Integer) objArr[0]).intValue() == m0()) {
                t0(true);
                return;
            }
            return;
        }
        if (i != yv7.V) {
            if (i == yv7.D0) {
                long longValue = ((Long) objArr[0]).longValue();
                if (l0(this.w) == null || l0(this.w).id != longValue) {
                    return;
                }
                t0(true);
                return;
            }
            return;
        }
        vub vubVar = (vub) objArr[0];
        if (vubVar.id == this.x) {
            if (this.w == null && l0(vubVar) != null) {
                this.r = sy6.e0(this.currentAccount).b0(l0(vubVar));
            }
            this.w = vubVar;
            t0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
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

    public final TLRPC.StickerSet l0(vub vubVar) {
        if (vubVar == null) {
            return null;
        }
        return this.R ? vubVar.emojiset : vubVar.stickerset;
    }

    public final int m0() {
        return this.R ? 5 : 0;
    }

    public final /* synthetic */ void n0(int i, View view) {
        if (getParentActivity() != null) {
            if (!this.Q) {
                if (i >= this.I && i < this.J) {
                    p0((TLRPC.TL_messages_stickerSet) sy6.e0(this.currentAccount).u0(m0()).get(i - this.I), ((rbb) view).a(), false);
                }
                if (i == this.N) {
                    p0(this.r, true, false);
                    return;
                }
                return;
            }
            if (i > this.f.d.size()) {
                boolean a = ((rbb) view).a();
                bk5 bk5Var = this.f;
                p0((TLRPC.TL_messages_stickerSet) bk5Var.e.get((i - bk5Var.d.size()) - 1), a, false);
            } else if (i != this.f.d.size()) {
                p0((TLRPC.TL_messages_stickerSet) this.f.d.get(i), ((rbb) view).a(), true);
            }
        }
    }

    public final void o0(TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (getParentActivity() != null) {
                Toast.makeText(getParentActivity(), ki6.M0(2131751028, null) + "\n" + tL_error.text, 0).show();
                return;
            }
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.r;
        boolean z = this.R;
        if (tL_messages_stickerSet == null) {
            vub vubVar = this.w;
            if (z) {
                vubVar.emojiset = null;
            } else {
                vubVar.stickerset = null;
            }
        } else {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            vub vubVar2 = this.w;
            if (z) {
                vubVar2.emojiset = stickerSet;
            } else {
                vubVar2.stickerset = stickerSet;
            }
            sy6 e0 = sy6.e0(this.currentAccount);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.r;
            e0.Q.k(tL_messages_stickerSet2.set.id, tL_messages_stickerSet2);
        }
        u0();
        vub vubVar3 = this.w;
        if (z) {
            TLRPC.StickerSet stickerSet2 = vubVar3.emojiset;
            int i = vubVar3.flags2;
            if (stickerSet2 != null) {
                vubVar3.flags2 = i | 1024;
            } else {
                vubVar3.flags2 = i & (-1025);
            }
        } else {
            TLRPC.StickerSet stickerSet3 = vubVar3.stickerset;
            int i2 = vubVar3.flags;
            if (stickerSet3 == null) {
                vubVar3.flags = i2 | 256;
            } else {
                vubVar3.flags = i2 & (-257);
            }
        }
        xl7.b0(this.currentAccount).T1(this.w, false);
        yv7.f(this.currentAccount).k(yv7.V, this.w, 0, Boolean.TRUE, Boolean.FALSE);
        yv7.f(this.currentAccount).k(yv7.w3, Long.valueOf(this.w.id), Boolean.valueOf(z));
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        sy6.e0(this.currentAccount).E(m0());
        yv7.f(this.currentAccount).b(this, yv7.z0);
        yv7.f(this.currentAccount).b(this, yv7.V);
        yv7.f(this.currentAccount).b(this, yv7.D0);
        t0(true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        vub vubVar;
        prd prdVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.z0);
        yv7.f(this.currentAccount).n(this, yv7.V);
        yv7.f(this.currentAccount).n(this, yv7.D0);
        if ((this.r != null || this.s) && (vubVar = this.w) != null) {
            if (l0(vubVar) == null || (tL_messages_stickerSet = this.r) == null || tL_messages_stickerSet.set.id != l0(this.w).id) {
                if (l0(this.w) == null && this.r == null) {
                    return;
                }
                boolean z = this.R;
                long j = this.x;
                if (z) {
                    nrd nrdVar = new nrd();
                    nrdVar.channel = gj7.w1(this.currentAccount).j1(j);
                    if (this.s) {
                        nrdVar.stickerset = new e8c();
                        prdVar = nrdVar;
                    } else {
                        f8c f8cVar = new f8c();
                        nrdVar.stickerset = f8cVar;
                        TLRPC.StickerSet stickerSet = this.r.set;
                        f8cVar.id = stickerSet.id;
                        f8cVar.access_hash = stickerSet.access_hash;
                        prdVar = nrdVar;
                    }
                } else {
                    prd prdVar2 = new prd();
                    prdVar2.channel = gj7.w1(this.currentAccount).j1(j);
                    if (this.s) {
                        prdVar2.stickerset = new e8c();
                        prdVar = prdVar2;
                    } else {
                        gj7.w1(this.currentAccount).e4.edit().remove("group_hide_stickers_" + this.w.id).apply();
                        f8c f8cVar2 = new f8c();
                        prdVar2.stickerset = f8cVar2;
                        TLRPC.StickerSet stickerSet2 = this.r.set;
                        f8cVar2.id = stickerSet2.id;
                        f8cVar2.access_hash = stickerSet2.access_hash;
                        prdVar = prdVar2;
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(prdVar, new wj5(this, (byte) 0));
            }
        }
    }

    public final void p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
        h8c h8cVar;
        if (z2) {
            h8c h8cVar2 = new h8c();
            h8cVar2.short_name = tL_messages_stickerSet.set.short_name;
            h8cVar = h8cVar2;
        } else {
            h8cVar = null;
        }
        tcb tcbVar = new tcb(getParentActivity(), this, h8cVar, !z2 ? tL_messages_stickerSet : null, null, null);
        tcbVar.W1 = new xj5(this, z, tL_messages_stickerSet);
        tcbVar.P0();
        nm.x1(getParentActivity().getCurrentFocus());
        tcbVar.show();
    }

    public final void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i = this.n;
        if (tL_messages_stickerSet == null) {
            if (this.r != null) {
                du2.v(null, 2131749020, u41.b0(this), R.raw.done, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = tL_messages_stickerSet;
            this.s = false;
            du2.v(null, 2131749020, u41.b0(this), R.raw.done, 36);
        }
        u0();
        s0(this.r, false);
        if (i != -1) {
            if (!this.Q) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.W(childAt).b() == this.I + i) {
                        ((rbb) childAt).b(false, true);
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
                        ((rbb) childAt2).b(true, true);
                        return;
                    }
                }
            }
            this.e.g(this.I + this.n);
        }
    }

    public final void r0(vub vubVar) {
        this.w = vubVar;
        if (l0(vubVar) != null) {
            this.r = sy6.e0(this.currentAccount).b0(l0(this.w));
        }
    }

    public final void s0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
        if (this.R) {
            int i = this.N;
            if (tL_messages_stickerSet == null) {
                boolean z2 = i > 0;
                this.r = null;
                if (z2) {
                    this.e.s(i);
                    if (z) {
                        this.e.g(this.M);
                    }
                }
                t0(false);
                zj5 zj5Var = this.S;
                zj5Var.b = false;
                zj5Var.invalidate();
                return;
            }
            boolean z3 = i == -1;
            this.r = tL_messages_stickerSet;
            t0(false);
            ak5 ak5Var = this.e;
            int i2 = this.N;
            if (z3) {
                ak5Var.i(i2);
            } else {
                ak5Var.g(i2);
            }
            if (z) {
                this.e.g(this.M);
            }
            zj5 zj5Var2 = this.S;
            zj5Var2.b = true;
            zj5Var2.invalidate();
        }
    }

    public final void t0(boolean z) {
        ak5 ak5Var;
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
        ArrayList u0 = sy6.e0(this.currentAccount).u0(m0());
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
        if (!z || (ak5Var = this.e) == null) {
            return;
        }
        ak5Var.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u0() {
        long j;
        ArrayList u0 = sy6.e0(this.currentAccount).u0(m0());
        this.n = -1;
        if (!this.s) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.r;
            if (tL_messages_stickerSet != null) {
                j = tL_messages_stickerSet.set.id;
            } else if (l0(this.w) != null) {
                j = l0(this.w).id;
            }
            if (j == 0) {
                for (int i = 0; i < u0.size(); i++) {
                    if (((TLRPC.TL_messages_stickerSet) u0.get(i)).set.id == j) {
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

    public ck5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
