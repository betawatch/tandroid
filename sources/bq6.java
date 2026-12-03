// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bq6 extends toa {
    public final /* synthetic */ cq6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq6(cq6 cq6Var, Context context, long j, loa loaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, cq6 cq6Var2, aq6 aq6Var, rtb rtbVar, im0 im0Var) {
        super(context, j, loaVar, 0, null, chatFull, userFull, i, 0, cq6Var2, aq6Var, 0, rtbVar, im0Var);
        this.x2 = cq6Var;
    }

    @Override // toa
    public final boolean H() {
        cq6 cq6Var = this.x2;
        return cq6Var.d0() || cq6Var.a == 3;
    }

    @Override // toa
    public final void J0(SparseArray sparseArray) {
        int size = sparseArray.size();
        cq6 cq6Var = this.x2;
        cq6Var.w = sparseArray;
        a61 a61Var = cq6Var.O;
        if (a61Var != null) {
            a61Var.setEnabled(size > 0);
            cq6Var.O.c(size, true);
            if (cq6Var.S.getClosestTab() == 8) {
                cq6Var.O.i(of6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // toa
    public final void R0(boolean z) {
        int i;
        cq6 cq6Var = this.x2;
        Activity parentActivity = cq6Var.getParentActivity();
        i = ((e) cq6Var).classGuid;
        ol.z2(parentActivity, i);
    }

    @Override // toa
    public final void S0() {
        super.S0();
        this.x2.f0();
    }

    @Override // toa
    public final void T0(float f) {
        cq6 cq6Var = this.x2;
        if (cq6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        gn6 gn6Var = cq6Var.K;
        if (gn6Var != null && cq6Var.M != i) {
            cq6Var.M = i;
            gn6Var.r(cq6Var.L[i], true);
        }
        cq6Var.g0(true);
    }

    @Override // toa
    public final int getInitialTab() {
        return this.x2.T;
    }

    @Override // toa
    public final String getStoriesHashtag() {
        return this.x2.h;
    }

    @Override // toa
    public final String getStoriesHashtagUsername() {
        return this.x2.n;
    }

    @Override // toa
    public final boolean h0() {
        cq6 cq6Var = this.x2;
        return cq6Var.a == 0 && cq6Var.e == cq6Var.getUserConfig().e() && cq6Var.f == 0;
    }

    @Override // toa
    public final boolean i0() {
        return this.x2.d0();
    }

    @Override // toa
    public final boolean k0() {
        return this.x2.a == 2;
    }

    @Override // toa
    public final void l1(boolean z) {
        if (this.F1 != z) {
            super.l1(z);
            cq6 cq6Var = this.x2;
            if (cq6Var.d0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            cn0 cn0Var = cq6Var.P;
            if (cn0Var != null) {
                cn0Var.a(z, true);
            }
        }
    }

    @Override // toa
    public final boolean q() {
        return !this.x2.d0();
    }

    @Override // toa
    public final boolean s0() {
        return this.x2.d0();
    }
}
