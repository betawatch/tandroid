// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ts6 extends nsa {
    public final /* synthetic */ us6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts6(us6 us6Var, Context context, long j, fsa fsaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, us6 us6Var2, ss6 ss6Var, rxb rxbVar, tm0 tm0Var) {
        super(context, j, fsaVar, 0, null, chatFull, userFull, i, 0, us6Var2, ss6Var, 0, rxbVar, tm0Var);
        this.C2 = us6Var;
    }

    @Override // nsa
    public final boolean I() {
        us6 us6Var = this.C2;
        return us6Var.e0() || us6Var.a == 3;
    }

    @Override // nsa
    public final void N0(SparseArray sparseArray) {
        int size = sparseArray.size();
        us6 us6Var = this.C2;
        us6Var.w = sparseArray;
        o61 o61Var = us6Var.O;
        if (o61Var != null) {
            o61Var.setEnabled(size > 0);
            us6Var.O.c(size, true);
            if (us6Var.S.getClosestTab() == 8) {
                us6Var.O.i(fi6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // nsa
    public final void V0(boolean z) {
        int i;
        us6 us6Var = this.C2;
        Activity parentActivity = us6Var.getParentActivity();
        i = ((e) us6Var).classGuid;
        bm.B2(parentActivity, i);
    }

    @Override // nsa
    public final void W0() {
        super.W0();
        this.C2.g0();
    }

    @Override // nsa
    public final void X0(float f) {
        us6 us6Var = this.C2;
        if (us6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        yp6 yp6Var = us6Var.K;
        if (yp6Var != null && us6Var.M != i) {
            us6Var.M = i;
            yp6Var.r(us6Var.L[i], true);
        }
        us6Var.h0(true);
    }

    @Override // nsa
    public final int getInitialTab() {
        return this.C2.T;
    }

    @Override // nsa
    public final String getStoriesHashtag() {
        return this.C2.h;
    }

    @Override // nsa
    public final String getStoriesHashtagUsername() {
        return this.C2.n;
    }

    @Override // nsa
    public final boolean k0() {
        us6 us6Var = this.C2;
        return us6Var.a == 0 && us6Var.e == us6Var.getUserConfig().e() && us6Var.f == 0;
    }

    @Override // nsa
    public final boolean l0() {
        return this.C2.e0();
    }

    @Override // nsa
    public final boolean n0() {
        return this.C2.a == 2;
    }

    @Override // nsa
    public final void p1(boolean z) {
        if (this.F1 != z) {
            super.p1(z);
            us6 us6Var = this.C2;
            if (us6Var.e0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            on0 on0Var = us6Var.P;
            if (on0Var != null) {
                on0Var.a(z, true);
            }
        }
    }

    @Override // nsa
    public final boolean s() {
        return !this.C2.e0();
    }

    @Override // nsa
    public final boolean w0() {
        return this.C2.e0();
    }
}
