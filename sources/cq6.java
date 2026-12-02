// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class cq6 extends uoa {
    public final /* synthetic */ dq6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq6(dq6 dq6Var, Context context, long j, moa moaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, dq6 dq6Var2, bq6 bq6Var, stb stbVar, im0 im0Var) {
        super(context, j, moaVar, 0, null, chatFull, userFull, i, 0, dq6Var2, bq6Var, 0, stbVar, im0Var);
        this.x2 = dq6Var;
    }

    @Override // uoa
    public final boolean H() {
        dq6 dq6Var = this.x2;
        return dq6Var.d0() || dq6Var.a == 3;
    }

    @Override // uoa
    public final void J0(SparseArray sparseArray) {
        int size = sparseArray.size();
        dq6 dq6Var = this.x2;
        dq6Var.w = sparseArray;
        a61 a61Var = dq6Var.O;
        if (a61Var != null) {
            a61Var.setEnabled(size > 0);
            dq6Var.O.c(size, true);
            if (dq6Var.S.getClosestTab() == 8) {
                dq6Var.O.i(pf6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // uoa
    public final void R0(boolean z) {
        int i;
        dq6 dq6Var = this.x2;
        Activity parentActivity = dq6Var.getParentActivity();
        i = ((e) dq6Var).classGuid;
        ol.z2(parentActivity, i);
    }

    @Override // uoa
    public final void S0() {
        super.S0();
        this.x2.f0();
    }

    @Override // uoa
    public final void T0(float f) {
        dq6 dq6Var = this.x2;
        if (dq6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        hn6 hn6Var = dq6Var.K;
        if (hn6Var != null && dq6Var.M != i) {
            dq6Var.M = i;
            hn6Var.r(dq6Var.L[i], true);
        }
        dq6Var.g0(true);
    }

    @Override // uoa
    public final int getInitialTab() {
        return this.x2.T;
    }

    @Override // uoa
    public final String getStoriesHashtag() {
        return this.x2.h;
    }

    @Override // uoa
    public final String getStoriesHashtagUsername() {
        return this.x2.n;
    }

    @Override // uoa
    public final boolean h0() {
        dq6 dq6Var = this.x2;
        return dq6Var.a == 0 && dq6Var.e == dq6Var.getUserConfig().e() && dq6Var.f == 0;
    }

    @Override // uoa
    public final boolean i0() {
        return this.x2.d0();
    }

    @Override // uoa
    public final boolean k0() {
        return this.x2.a == 2;
    }

    @Override // uoa
    public final void l1(boolean z) {
        if (this.F1 != z) {
            super.l1(z);
            dq6 dq6Var = this.x2;
            if (dq6Var.d0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            cn0 cn0Var = dq6Var.P;
            if (cn0Var != null) {
                cn0Var.a(z, true);
            }
        }
    }

    @Override // uoa
    public final boolean q() {
        return !this.x2.d0();
    }

    @Override // uoa
    public final boolean s0() {
        return this.x2.d0();
    }
}
