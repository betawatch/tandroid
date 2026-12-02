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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class mg5 extends e implements kr7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public sqa M;
    public boolean N;
    public final boolean O;
    public jg5 P;
    public FrameLayout a;
    public a8b b;
    public rm4 c;
    public ub9 d;
    public kg5 e;
    public lg5 f;
    public a86 h;
    public int n;
    public TLRPC.TL_messages_stickerSet r;
    public boolean s;
    public TLRPC.ChatFull w;
    public final long x;
    public int y;

    public mg5(long j, int i) {
        super(null);
        this.n = -1;
        this.x = j;
        this.O = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.Li));
        hashSet.add(Integer.valueOf(etb.Mi));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.I6));
        hashSet.add(Integer.valueOf(etb.J6));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ue6.M0(this.O ? 2131749189 : 2131749143, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 26));
        sqa a = this.simpleActionBar.F().a(0, R.drawable.outline_header_search);
        this.M = a;
        a.N();
        a.E0 = new b20(this, (byte) 12);
        this.M.setSearchFieldHint(ue6.M0(2131745551, null));
        this.e = new kg5(this, context);
        this.f = new lg5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ub9 ub9Var = new ub9(context, null);
        this.d = ub9Var;
        ub9Var.x1();
        this.d.setSectionsDrawBackground(true);
        fd3 fd3Var = new fd3();
        fd3Var.n(200L);
        fd3Var.m = true;
        this.d.setItemAnimator(fd3Var);
        a86 a86Var = new a86();
        this.h = a86Var;
        a86Var.i1(1);
        this.d.setLayoutManager(this.h);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.a = frameLayout2;
        cub.h(etb.d6, null, frameLayout2);
        rm4 rm4Var = new rm4(context, getResourceProvider());
        this.c = rm4Var;
        rm4Var.setViewType(19);
        this.c.setIsSingleCell(true);
        this.c.setItemsCount((int) Math.ceil(gl.q.y / gl.O(58.0f)));
        this.a.addView(this.c, vxe.c(-1.0f, -1));
        a8b a8bVar = new a8b(context, this.c, 1, null);
        this.b = a8bVar;
        is9.b(a8bVar);
        this.a.addView(this.b);
        this.a.setVisibility(8);
        this.d.setEmptyView(this.a);
        frameLayout.addView(this.d, vxe.c(-1.0f, -1));
        frameLayout.addView(this.a);
        this.d.setAdapter(this.e);
        this.d.setOnItemClickListener(new aj4(this, (byte) 4));
        this.d.setOnScrollListener(new tp2(this, (byte) 20));
        return this.fragmentView;
    }

    public final TLRPC.StickerSet d0(TLRPC.ChatFull chatFull) {
        if (chatFull == null) {
            return null;
        }
        return this.O ? chatFull.emojiset : chatFull.stickerset;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.x0) {
            if (((Integer) objArr[0]).intValue() == e0()) {
                l0(true);
                return;
            }
            return;
        }
        if (i != or7.T) {
            if (i == or7.B0) {
                long longValue = ((Long) objArr[0]).longValue();
                if (d0(this.w) == null || d0(this.w).id != longValue) {
                    return;
                }
                l0(true);
                return;
            }
            return;
        }
        TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
        if (chatFull.id == this.x) {
            if (this.w == null && d0(chatFull) != null) {
                this.r = nv6.d0(this.currentAccount).a0(d0(chatFull));
            }
            this.w = chatFull;
            l0(true);
        }
    }

    public final int e0() {
        return this.O ? 5 : 0;
    }

    public final /* synthetic */ void f0(int i, View view) {
        if (getParentActivity() != null) {
            if (!this.N) {
                if (i >= this.F && i < this.G) {
                    h0((TLRPC.TL_messages_stickerSet) nv6.d0(this.currentAccount).t0(e0()).get(i - this.F), ((r8b) view).a(), false);
                }
                if (i == this.K) {
                    h0(this.r, true, false);
                    return;
                }
                return;
            }
            if (i > this.f.d.size()) {
                boolean a = ((r8b) view).a();
                lg5 lg5Var = this.f;
                h0((TLRPC.TL_messages_stickerSet) lg5Var.e.get((i - lg5Var.d.size()) - 1), a, false);
            } else if (i != this.f.d.size()) {
                h0((TLRPC.TL_messages_stickerSet) this.f.d.get(i), ((r8b) view).a(), true);
            }
        }
    }

    public final void g0(TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (getParentActivity() != null) {
                Toast.makeText(getParentActivity(), ue6.M0(2131751062, null) + "\n" + tL_error.text, 0).show();
                return;
            }
            return;
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.r;
        boolean z = this.O;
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
            nv6 d0 = nv6.d0(this.currentAccount);
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.r;
            d0.N.k(tL_messages_stickerSet2.set.id, tL_messages_stickerSet2);
        }
        m0();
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
        vi7.a0(this.currentAccount).P1(this.w, false);
        or7.f(this.currentAccount).k(or7.T, this.w, 0, Boolean.TRUE, Boolean.FALSE);
        or7.f(this.currentAccount).k(or7.r3, Long.valueOf(this.w.id), Boolean.valueOf(z));
        finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z, boolean z2) {
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName;
        if (z2) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName2 = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName2.short_name = tL_messages_stickerSet.set.short_name;
            tL_inputStickerSetShortName = tL_inputStickerSetShortName2;
        } else {
            tL_inputStickerSetShortName = null;
        }
        u9b u9bVar = new u9b(getParentActivity(), this, tL_inputStickerSetShortName, !z2 ? tL_messages_stickerSet : null, null, null);
        u9bVar.T1 = new hg5(this, z, tL_messages_stickerSet);
        u9bVar.O0();
        gl.u1(getParentActivity().getCurrentFocus());
        u9bVar.show();
    }

    public final void i0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        int i = this.n;
        if (tL_messages_stickerSet == null) {
            if (this.r != null) {
                et2.u(null, 2131749124, p31.b0(this), R.raw.done, 36);
            }
            this.r = null;
            this.s = true;
        } else {
            this.r = tL_messages_stickerSet;
            this.s = false;
            et2.u(null, 2131749124, p31.b0(this), R.raw.done, 36);
        }
        m0();
        k0(this.r, false);
        if (i != -1) {
            if (!this.N) {
                for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                    View childAt = this.d.getChildAt(i2);
                    if (this.d.U(childAt).b() == this.F + i) {
                        ((r8b) childAt).b(false, true);
                        break;
                    }
                }
            }
            this.e.g(this.F + i);
        }
        if (this.n != -1) {
            if (!this.N) {
                for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
                    View childAt2 = this.d.getChildAt(i3);
                    if (this.d.U(childAt2).b() == this.F + this.n) {
                        ((r8b) childAt2).b(true, true);
                        return;
                    }
                }
            }
            this.e.g(this.F + this.n);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLRPC.ChatFull chatFull) {
        this.w = chatFull;
        if (d0(chatFull) != null) {
            this.r = nv6.d0(this.currentAccount).a0(d0(this.w));
        }
    }

    public final void k0(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, boolean z) {
        if (this.O) {
            int i = this.K;
            if (tL_messages_stickerSet == null) {
                boolean z2 = i > 0;
                this.r = null;
                if (z2) {
                    this.e.s(i);
                    if (z) {
                        this.e.g(this.J);
                    }
                }
                l0(false);
                jg5 jg5Var = this.P;
                jg5Var.b = false;
                jg5Var.invalidate();
                return;
            }
            boolean z3 = i == -1;
            this.r = tL_messages_stickerSet;
            l0(false);
            kg5 kg5Var = this.e;
            int i2 = this.K;
            if (z3) {
                kg5Var.i(i2);
            } else {
                kg5Var.g(i2);
            }
            if (z) {
                this.e.g(this.J);
            }
            jg5 jg5Var2 = this.P;
            jg5Var2.b = true;
            jg5Var2.invalidate();
        }
    }

    public final void l0(boolean z) {
        kg5 kg5Var;
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.H = 0;
        if (this.O) {
            this.I = 0;
            int i = 2;
            this.H = 2;
            this.J = 1;
            if (this.r != null) {
                this.H = 3;
                this.K = 2;
                i = 3;
            }
            this.H = i + 1;
            this.L = i;
        }
        ArrayList t0 = nv6.d0(this.currentAccount).t0(e0());
        if (t0.isEmpty()) {
            this.E = -1;
            this.F = -1;
            this.G = -1;
        } else {
            int i2 = this.H;
            int i3 = i2 + 1;
            this.H = i3;
            this.E = i2;
            this.F = i3;
            this.G = t0.size() + i3;
            this.H = t0.size() + this.H;
        }
        int i4 = this.H;
        this.H = i4 + 1;
        this.y = i4;
        m0();
        if (!z || (kg5Var = this.e) == null) {
            return;
        }
        kg5Var.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m0() {
        long j;
        ArrayList t0 = nv6.d0(this.currentAccount).t0(e0());
        this.n = -1;
        if (!this.s) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.r;
            if (tL_messages_stickerSet != null) {
                j = tL_messages_stickerSet.set.id;
            } else if (d0(this.w) != null) {
                j = d0(this.w).id;
            }
            if (j == 0) {
                for (int i = 0; i < t0.size(); i++) {
                    if (((TLRPC.TL_messages_stickerSet) t0.get(i)).set.id == j) {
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
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        nv6.d0(this.currentAccount).D(e0());
        or7.f(this.currentAccount).b(this, or7.x0);
        or7.f(this.currentAccount).b(this, or7.T);
        or7.f(this.currentAccount).b(this, or7.B0);
        l0(true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        TLRPC.ChatFull chatFull;
        TLRPC.TL_channels_setStickers tL_channels_setStickers;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, or7.x0);
        or7.f(this.currentAccount).n(this, or7.T);
        or7.f(this.currentAccount).n(this, or7.B0);
        if ((this.r != null || this.s) && (chatFull = this.w) != null) {
            if (d0(chatFull) == null || (tL_messages_stickerSet = this.r) == null || tL_messages_stickerSet.set.id != d0(this.w).id) {
                if (d0(this.w) == null && this.r == null) {
                    return;
                }
                boolean z = this.O;
                long j = this.x;
                if (z) {
                    TLRPC.TL_channels_setEmojiStickers tL_channels_setEmojiStickers = new TLRPC.TL_channels_setEmojiStickers();
                    tL_channels_setEmojiStickers.channel = fg7.s1(this.currentAccount).h1(j);
                    if (this.s) {
                        tL_channels_setEmojiStickers.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                        tL_channels_setStickers = tL_channels_setEmojiStickers;
                    } else {
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                        tL_channels_setEmojiStickers.stickerset = tL_inputStickerSetID;
                        TLRPC.StickerSet stickerSet = this.r.set;
                        tL_inputStickerSetID.id = stickerSet.id;
                        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                        tL_channels_setStickers = tL_channels_setEmojiStickers;
                    }
                } else {
                    TLRPC.TL_channels_setStickers tL_channels_setStickers2 = new TLRPC.TL_channels_setStickers();
                    tL_channels_setStickers2.channel = fg7.s1(this.currentAccount).h1(j);
                    if (this.s) {
                        tL_channels_setStickers2.stickerset = new TLRPC.TL_inputStickerSetEmpty();
                        tL_channels_setStickers = tL_channels_setStickers2;
                    } else {
                        fg7.s1(this.currentAccount).Z3.edit().remove("group_hide_stickers_" + this.w.id).apply();
                        TLRPC.TL_inputStickerSetID tL_inputStickerSetID2 = new TLRPC.TL_inputStickerSetID();
                        tL_channels_setStickers2.stickerset = tL_inputStickerSetID2;
                        TLRPC.StickerSet stickerSet2 = this.r.set;
                        tL_inputStickerSetID2.id = stickerSet2.id;
                        tL_inputStickerSetID2.access_hash = stickerSet2.access_hash;
                        tL_channels_setStickers = tL_channels_setStickers2;
                    }
                }
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_setStickers, new l45(this, (byte) 3));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public mg5(long j) {
        super(null);
        this.n = -1;
        this.x = j;
    }
}
