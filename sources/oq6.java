// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oq6 extends bqa {
    public final /* synthetic */ pq6 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq6(pq6 pq6Var, Context context, long j, tpa tpaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, pq6 pq6Var2, nq6 nq6Var, hvb hvbVar, jm0 jm0Var) {
        super(context, j, tpaVar, 0, null, chatFull, userFull, i, 0, pq6Var2, nq6Var, 0, hvbVar, jm0Var);
        this.z2 = pq6Var;
    }

    @Override // bqa
    public final boolean I() {
        pq6 pq6Var = this.z2;
        return pq6Var.d0() || pq6Var.a == 3;
    }

    @Override // bqa
    public final void N0(SparseArray sparseArray) {
        int size = sparseArray.size();
        pq6 pq6Var = this.z2;
        pq6Var.w = sparseArray;
        b61 b61Var = pq6Var.O;
        if (b61Var != null) {
            b61Var.setEnabled(size > 0);
            pq6Var.O.c(size, true);
            if (pq6Var.S.getClosestTab() == 8) {
                pq6Var.O.i(ag6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // bqa
    public final void V0(boolean z) {
        int i;
        pq6 pq6Var = this.z2;
        Activity parentActivity = pq6Var.getParentActivity();
        i = ((e) pq6Var).classGuid;
        pl.A2(parentActivity, i);
    }

    @Override // bqa
    public final void W0() {
        super.W0();
        this.z2.f0();
    }

    @Override // bqa
    public final void X0(float f) {
        pq6 pq6Var = this.z2;
        if (pq6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        sn6 sn6Var = pq6Var.K;
        if (sn6Var != null && pq6Var.M != i) {
            pq6Var.M = i;
            sn6Var.r(pq6Var.L[i], true);
        }
        pq6Var.g0(true);
    }

    @Override // bqa
    public final int getInitialTab() {
        return this.z2.T;
    }

    @Override // bqa
    public final String getStoriesHashtag() {
        return this.z2.h;
    }

    @Override // bqa
    public final String getStoriesHashtagUsername() {
        return this.z2.n;
    }

    @Override // bqa
    public final boolean k0() {
        pq6 pq6Var = this.z2;
        return pq6Var.a == 0 && pq6Var.e == pq6Var.getUserConfig().e() && pq6Var.f == 0;
    }

    @Override // bqa
    public final boolean l0() {
        return this.z2.d0();
    }

    @Override // bqa
    public final boolean n0() {
        return this.z2.a == 2;
    }

    @Override // bqa
    public final void p1(boolean z) {
        if (this.F1 != z) {
            super.p1(z);
            pq6 pq6Var = this.z2;
            if (pq6Var.d0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            dn0 dn0Var = pq6Var.P;
            if (dn0Var != null) {
                dn0Var.a(z, true);
            }
        }
    }

    @Override // bqa
    public final boolean s() {
        return !this.z2.d0();
    }

    @Override // bqa
    public final boolean w0() {
        return this.z2.d0();
    }
}
