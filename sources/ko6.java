// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ko6 extends yma {
    public final /* synthetic */ lo6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko6(lo6 lo6Var, Context context, long j, qma qmaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, lo6 lo6Var2, jo6 jo6Var, trb trbVar, ll0 ll0Var) {
        super(context, j, qmaVar, 0, null, chatFull, userFull, i, 0, lo6Var2, jo6Var, 0, trbVar, ll0Var);
        this.x2 = lo6Var;
    }

    @Override // yma
    public final boolean H() {
        lo6 lo6Var = this.x2;
        return lo6Var.c0() || lo6Var.a == 3;
    }

    @Override // yma
    public final void J0(SparseArray sparseArray) {
        int size = sparseArray.size();
        lo6 lo6Var = this.x2;
        lo6Var.w = sparseArray;
        d51 d51Var = lo6Var.O;
        if (d51Var != null) {
            d51Var.setEnabled(size > 0);
            lo6Var.O.c(size, true);
            if (lo6Var.S.getClosestTab() == 8) {
                lo6Var.O.i(xd6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // yma
    public final void R0(boolean z) {
        int i;
        lo6 lo6Var = this.x2;
        Activity parentActivity = lo6Var.getParentActivity();
        i = ((e) lo6Var).classGuid;
        hl.z2(parentActivity, i);
    }

    @Override // yma
    public final void S0() {
        super.S0();
        this.x2.e0();
    }

    @Override // yma
    public final void T0(float f) {
        lo6 lo6Var = this.x2;
        if (lo6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        ql6 ql6Var = lo6Var.K;
        if (ql6Var != null && lo6Var.M != i) {
            lo6Var.M = i;
            ql6Var.r(lo6Var.L[i], true);
        }
        lo6Var.f0(true);
    }

    @Override // yma
    public final int getInitialTab() {
        return this.x2.T;
    }

    @Override // yma
    public final String getStoriesHashtag() {
        return this.x2.h;
    }

    @Override // yma
    public final String getStoriesHashtagUsername() {
        return this.x2.n;
    }

    @Override // yma
    public final boolean h0() {
        lo6 lo6Var = this.x2;
        return lo6Var.a == 0 && lo6Var.e == lo6Var.getUserConfig().e() && lo6Var.f == 0;
    }

    @Override // yma
    public final boolean i0() {
        return this.x2.c0();
    }

    @Override // yma
    public final boolean k0() {
        return this.x2.a == 2;
    }

    @Override // yma
    public final void l1(boolean z) {
        if (this.F1 != z) {
            super.l1(z);
            lo6 lo6Var = this.x2;
            if (lo6Var.c0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            fm0 fm0Var = lo6Var.P;
            if (fm0Var != null) {
                fm0Var.a(z, true);
            }
        }
    }

    @Override // yma
    public final boolean q() {
        return !this.x2.c0();
    }

    @Override // yma
    public final boolean s0() {
        return this.x2.c0();
    }
}
