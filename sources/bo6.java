// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bo6 extends zla {
    public final /* synthetic */ co6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo6(co6 co6Var, Context context, long j, rla rlaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, co6 co6Var2, ao6 ao6Var, wqb wqbVar, lm0 lm0Var) {
        super(context, j, rlaVar, 0, null, chatFull, userFull, i, 0, co6Var2, ao6Var, 0, wqbVar, lm0Var);
        this.x2 = co6Var;
    }

    @Override // zla
    public final boolean H() {
        co6 co6Var = this.x2;
        return co6Var.d0() || co6Var.a == 3;
    }

    @Override // zla
    public final void J0(SparseArray sparseArray) {
        int size = sparseArray.size();
        co6 co6Var = this.x2;
        co6Var.w = sparseArray;
        c61 c61Var = co6Var.O;
        if (c61Var != null) {
            c61Var.setEnabled(size > 0);
            co6Var.O.c(size, true);
            if (co6Var.S.getClosestTab() == 8) {
                co6Var.O.i(nd6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // zla
    public final void R0(boolean z) {
        int i;
        co6 co6Var = this.x2;
        Activity parentActivity = co6Var.getParentActivity();
        i = ((e) co6Var).classGuid;
        hm.y2(parentActivity, i);
    }

    @Override // zla
    public final void S0() {
        super.S0();
        this.x2.f0();
    }

    @Override // zla
    public final void T0(float f) {
        co6 co6Var = this.x2;
        if (co6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        hl6 hl6Var = co6Var.K;
        if (hl6Var != null && co6Var.M != i) {
            co6Var.M = i;
            hl6Var.r(co6Var.L[i], true);
        }
        co6Var.g0(true);
    }

    @Override // zla
    public final int getInitialTab() {
        return this.x2.T;
    }

    @Override // zla
    public final String getStoriesHashtag() {
        return this.x2.h;
    }

    @Override // zla
    public final String getStoriesHashtagUsername() {
        return this.x2.n;
    }

    @Override // zla
    public final boolean h0() {
        co6 co6Var = this.x2;
        return co6Var.a == 0 && co6Var.e == co6Var.getUserConfig().e() && co6Var.f == 0;
    }

    @Override // zla
    public final boolean i0() {
        return this.x2.d0();
    }

    @Override // zla
    public final boolean k0() {
        return this.x2.a == 2;
    }

    @Override // zla
    public final void l1(boolean z) {
        if (this.F1 != z) {
            super.l1(z);
            co6 co6Var = this.x2;
            if (co6Var.d0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            fn0 fn0Var = co6Var.P;
            if (fn0Var != null) {
                fn0Var.a(z, true);
            }
        }
    }

    @Override // zla
    public final boolean q() {
        return !this.x2.d0();
    }

    @Override // zla
    public final boolean s0() {
        return this.x2.d0();
    }
}
