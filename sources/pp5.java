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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pp5 extends e implements a38 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public u4b P;
    public boolean Q;
    public final boolean R;
    public mp5 S;
    public FrameLayout a;
    public hmb b;
    public it4 c;
    public oo9 d;
    public np5 e;
    public op5 f;
    public xh6 h;
    public int n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public TLRPC.ChatFull w;
    public final long x;
    public int y;

    public pp5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.R = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.Di));
        hashSet.add(Integer.valueOf(ord.Ei));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.D6));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(qo6.M0(this.R ? 2131749085 : 2131749039, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sk2(this, (byte) 27));
        u4b a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
        this.P = a;
        a.N();
        a.H0 = new h40(this, (byte) 12);
        this.P.setSearchFieldHint(qo6.M0(2131745398, null));
        this.e = new np5(this, context);
        this.f = new op5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.d = oo9Var;
        oo9Var.z1();
        this.d.setSectionsDrawBackground(true);
        lh3 lh3Var = new lh3();
        lh3Var.n(200L);
        lh3Var.m = true;
        this.d.setItemAnimator(lh3Var);
        xh6 xh6Var = new xh6();
        this.h = xh6Var;
        xh6Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        qsd.h(ord.X5, null, frameLayout2);
        it4 it4Var = new it4(context, getResourceProvider());
        this.c = it4Var;
        it4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(an.q.y / an.O(58.0f)));
        this.a.addView(this.c, tzg.c(-1.0f, -1));
        hmb hmbVar = new hmb(context, this.c, 1, null);
        this.b = hmbVar;
        sh8.o(hmbVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, tzg.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new uo4(this, (byte) 6));
        this.d.setOnScrollListener(new ts2(this, (byte) 22));
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.z0) {
            if (((Integer) objArr[0]).intValue() == m0()) {
                t0(true);
                return;
            }
            return;
        }
        if (i != e38.V) {
            if (i == e38.D0) {
                long longValue = ((Long) objArr[0]).longValue();
                if (l0(this.w) == null || l0(this.w).id != longValue) {
                    return;
                }
                t0(true);
                return;
            }
            return;
        }
        TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
        if (chatFull.id == this.x) {
            if (this.w == null && l0(chatFull) != null) {
                this.r = q57.e0(this.currentAccount).b0(l0(chatFull));
            }
            this.w = chatFull;
            t0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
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

    public final TLRPC.StickerSet l0(TLRPC.ChatFull chatFull) {
        if (chatFull == null) {
            return null;
        }
        return this.R ? chatFull.emojiset : chatFull.stickerset;
    }

    public final int m0() {
        return this.R ? 5 : 0;
    }

    public final /* synthetic */ void n0(int i, View view) {
        if (getParentActivity() != null) {
            if (!this.Q) {
                if (i >= this.I && i < this.J) {
                    p0((TLRPC.TL_messages_stickerSet) q57.e0(this.currentAccount).u0(m0()).get(i - this.I), ((zmb) view).a(), false);
                }
                if (i == this.N) {
                    p0(this.r, true, false);
                    return;
                }
                return;
            }
            if (i > this.f.d.size()) {
                boolean a = ((zmb) view).a();
                op5 op5Var = this.f;
                p0((TLRPC.TL_messages_stickerSet) op5Var.e.get((i - op5Var.d.size()) - 1), a, false);
            } else if (i != this.f.d.size()) {
                p0((TLRPC.TL_messages_stickerSet) this.f.d.get(i), ((zmb) view).a(), true);
            }
        }
    }

    public final void o0(TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (getParentActivity() != null) {
                Toast.makeText(getParentActivity(), qo6.M0(2131751028, null) + "\n" + tL_error.text, 0).show();
                return;
            }
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.r;
        boolean z = this.R;
        if (tL_messages_stickerSet == null) {
            TLRPC.ChatFull chatFull = this.w;
            if (z) {
                chatFull.emojiset = null;
            } else {
                chatFull.stickerset = null;
            }
        } else {
            TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
            TLRPC.ChatFull chatFull2 = this.w;
            if (z) {
                chatFull2.emojiset = stickerSet;
            } else {
                chatFull2.stickerset = stickerSet;
            }
            q57 e0 = q57.e0(this.currentAccount);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.r;
            e0.Q.k(tL_messages_stickerSet2.set.id, tL_messages_stickerSet2);
        }
        u0();
        TLRPC.ChatFull chatFull3 = this.w;
        if (z) {
            TLRPC.StickerSet stickerSet2 = chatFull3.emojiset;
            int i = chatFull3.flags2;
            if (stickerSet2 != null) {
                chatFull3.flags2 = i | 1024;
            } else {
                chatFull3.flags2 = i & (-1025);
            }
        } else {
            TLRPC.StickerSet stickerSet3 = chatFull3.stickerset;
            int i2 = chatFull3.flags;
            if (stickerSet3 == null) {
                chatFull3.flags = i2 | 256;
            } else {
                chatFull3.flags = i2 & (-257);
            }
        }
        at7.b0(this.currentAccount).T1(this.w, false);
        e38.f(this.currentAccount).k(e38.V, this.w, 0, Boolean.TRUE, Boolean.FALSE);
        e38.f(this.currentAccount).k(e38.w3, Long.valueOf(this.w.id), Boolean.valueOf(z));
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        q57.e0(this.currentAccount).E(m0());
        e38.f(this.currentAccount).b(this, e38.z0);
        e38.f(this.currentAccount).b(this, e38.V);
        e38.f(this.currentAccount).b(this, e38.D0);
        t0(true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        TLRPC.ChatFull chatFull;
        mzc mzcVar;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.z0);
        e38.f(this.currentAccount).n(this, e38.V);
        e38.f(this.currentAccount).n(this, e38.D0);
        if ((this.r != null || this.s) && (chatFull = this.w) != null) {
            if (l0(chatFull) == null || (tL_messages_stickerSet = this.r) == null || tL_messages_stickerSet.set.id != l0(this.w).id) {
                if (l0(this.w) == null && this.r == null) {
                    return;
                }
                boolean z = this.R;
                long j = this.x;
                if (z) {
                    kzc kzcVar = new kzc();
                    kzcVar.channel = kq7.w1(this.currentAccount).j1(j);
                    if (this.s) {
                        kzcVar.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                        mzcVar = kzcVar;
                    } else {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        kzcVar.stickerset = tL_inputStickerSetID;
                        TLRPC.StickerSet stickerSet = this.r.set;
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        mzcVar = kzcVar;
                    }
                } else {
                    mzc mzcVar2 = new mzc();
                    mzcVar2.channel = kq7.w1(this.currentAccount).j1(j);
                    if (this.s) {
                        mzcVar2.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                        mzcVar = mzcVar2;
                    } else {
                        kq7.w1(this.currentAccount).e4.edit().remove("group_hide_stickers_" + this.w.id).apply();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        mzcVar2.stickerset = tL_inputStickerSetID2;
                        TLRPC.StickerSet stickerSet2 = this.r.set;
                        tL_inputStickerSetID2.id = stickerSet2.id;
                        tL_inputStickerSetID2.access_hash = stickerSet2.access_hash;
                        mzcVar = mzcVar2;
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(mzcVar, new lk5(this, (byte) 1));
            }
        }
    }

    public final void p0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName;
        if (z2) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName2 = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName2.short_name = tL_messages_stickerSet.set.short_name;
            tL_inputStickerSetShortName = tL_inputStickerSetShortName2;
        } else {
            tL_inputStickerSetShortName = null;
        }
        bob bobVar = new bob(getParentActivity(), this, tL_inputStickerSetShortName, !z2 ? tL_messages_stickerSet : null, null, null);
        bobVar.W1 = new kp5(this, z, tL_messages_stickerSet);
        bobVar.P0();
        an.x1(getParentActivity().getCurrentFocus());
        bobVar.show();
    }

    public final void q0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i = this.n;
        if (tL_messages_stickerSet == null) {
            if (this.r != null) {
                sw2.v(null, 2131749020, x51.b0(this), R.raw.done, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = tL_messages_stickerSet;
            this.s = false;
            sw2.v(null, 2131749020, x51.b0(this), R.raw.done, 36);
        }
        u0();
        s0(this.r, false);
        if (i != -1) {
            if (!this.Q) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.W(childAt).b() == this.I + i) {
                        ((zmb) childAt).b(false, true);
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
                        ((zmb) childAt2).b(true, true);
                        return;
                    }
                }
            }
            this.e.g(this.I + this.n);
        }
    }

    public final void r0(TLRPC.ChatFull chatFull) {
        this.w = chatFull;
        if (l0(chatFull) != null) {
            this.r = q57.e0(this.currentAccount).b0(l0(this.w));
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
                mp5 mp5Var = this.S;
                mp5Var.b = false;
                mp5Var.invalidate();
                return;
            }
            boolean z3 = i == -1;
            this.r = tL_messages_stickerSet;
            t0(false);
            np5 np5Var = this.e;
            int i2 = this.N;
            if (z3) {
                np5Var.i(i2);
            } else {
                np5Var.g(i2);
            }
            if (z) {
                this.e.g(this.M);
            }
            mp5 mp5Var2 = this.S;
            mp5Var2.b = true;
            mp5Var2.invalidate();
        }
    }

    public final void t0(boolean z) {
        np5 np5Var;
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
        ArrayList u0 = q57.e0(this.currentAccount).u0(m0());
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
        if (!z || (np5Var = this.e) == null) {
            return;
        }
        np5Var.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u0() {
        long j;
        ArrayList u0 = q57.e0(this.currentAccount).u0(m0());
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

    public pp5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
