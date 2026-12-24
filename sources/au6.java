// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class au6 extends kua {
    public final /* synthetic */ bu6 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au6(bu6 bu6Var, Context context, long j, cua cuaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, bu6 bu6Var2, zt6 zt6Var, k0c k0cVar, sm0 sm0Var) {
        super(context, j, cuaVar, 0, null, chatFull, userFull, i, 0, bu6Var2, zt6Var, 0, k0cVar, sm0Var);
        this.k2 = bu6Var;
    }

    @Override // kua
    public final boolean I() {
        bu6 bu6Var = this.k2;
        return bu6Var.d0() || bu6Var.a == 3;
    }

    @Override // kua
    public final void P0(SparseArray sparseArray) {
        int size = sparseArray.size();
        bu6 bu6Var = this.k2;
        bu6Var.w = sparseArray;
        l61 l61Var = bu6Var.O;
        if (l61Var != null) {
            l61Var.setEnabled(size > 0);
            bu6Var.O.c(size, true);
            if (bu6Var.S.getClosestTab() == 8) {
                bu6Var.O.i(wi6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // kua
    public final void X0(boolean z) {
        int i;
        bu6 bu6Var = this.k2;
        Activity parentActivity = bu6Var.getParentActivity();
        i = ((e) bu6Var).classGuid;
        bm.C2(parentActivity, i);
    }

    @Override // kua
    public final void Y0() {
        super.Y0();
        this.k2.f0();
    }

    @Override // kua
    public final void Z0(float f) {
        bu6 bu6Var = this.k2;
        if (bu6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        tq6 tq6Var = bu6Var.K;
        if (tq6Var != null && bu6Var.M != i) {
            bu6Var.M = i;
            tq6Var.r(bu6Var.L[i], true);
        }
        bu6Var.g0(true);
    }

    @Override // kua
    public final int getInitialTab() {
        return this.k2.T;
    }

    @Override // kua
    public final String getStoriesHashtag() {
        return this.k2.h;
    }

    @Override // kua
    public final String getStoriesHashtagUsername() {
        return this.k2.n;
    }

    @Override // kua
    public final boolean k0() {
        bu6 bu6Var = this.k2;
        return bu6Var.a == 0 && bu6Var.e == bu6Var.getUserConfig().e() && bu6Var.f == 0;
    }

    @Override // kua
    public final boolean l0() {
        return this.k2.d0();
    }

    @Override // kua
    public final boolean n0() {
        return this.k2.a == 2;
    }

    @Override // kua
    public final boolean q() {
        return !this.k2.d0();
    }

    @Override // kua
    public final void r1(boolean z) {
        if (this.o1 != z) {
            super.r1(z);
            bu6 bu6Var = this.k2;
            if (bu6Var.d0()) {
                if (z) {
                    x1(null);
                }
                this.z1 = z;
            }
            mn0 mn0Var = bu6Var.P;
            if (mn0Var != null) {
                mn0Var.a(z, true);
            }
        }
    }

    @Override // kua
    public final boolean y0() {
        return this.k2.d0();
    }
}
