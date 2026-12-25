// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pz6 extends a1b {
    public final /* synthetic */ qz6 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz6(qz6 qz6Var, Context context, long j, s0b s0bVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, qz6 qz6Var2, oz6 oz6Var, z6c z6cVar, jo0 jo0Var) {
        super(context, j, s0bVar, 0, null, chatFull, userFull, i, 0, qz6Var2, oz6Var, 0, z6cVar, jo0Var);
        this.n2 = qz6Var;
    }

    @Override // a1b
    public final boolean I() {
        qz6 qz6Var = this.n2;
        return qz6Var.k0() || qz6Var.a == 3;
    }

    @Override // a1b
    public final void P0(SparseArray sparseArray) {
        int size = sparseArray.size();
        qz6 qz6Var = this.n2;
        qz6Var.w = sparseArray;
        d81 d81Var = qz6Var.R;
        if (d81Var != null) {
            d81Var.setEnabled(size > 0);
            qz6Var.R.c(size, true);
            if (qz6Var.V.getClosestTab() == 8) {
                qz6Var.R.i(uo6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // a1b
    public final void X0(boolean z) {
        int i;
        qz6 qz6Var = this.n2;
        Activity parentActivity = qz6Var.getParentActivity();
        i = ((e) qz6Var).classGuid;
        cn.C2(parentActivity, i);
    }

    @Override // a1b
    public final void Y0() {
        super.Y0();
        this.n2.m0();
    }

    @Override // a1b
    public final void Z0(float f) {
        qz6 qz6Var = this.n2;
        if (qz6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        rw6 rw6Var = qz6Var.N;
        if (rw6Var != null && qz6Var.P != i) {
            qz6Var.P = i;
            rw6Var.r(qz6Var.O[i], true);
        }
        qz6Var.n0(true);
    }

    @Override // a1b
    public final int getInitialTab() {
        return this.n2.W;
    }

    @Override // a1b
    public final String getStoriesHashtag() {
        return this.n2.h;
    }

    @Override // a1b
    public final String getStoriesHashtagUsername() {
        return this.n2.n;
    }

    @Override // a1b
    public final boolean k0() {
        qz6 qz6Var = this.n2;
        return qz6Var.a == 0 && qz6Var.e == qz6Var.getUserConfig().e() && qz6Var.f == 0;
    }

    @Override // a1b
    public final boolean l0() {
        return this.n2.k0();
    }

    @Override // a1b
    public final boolean n0() {
        return this.n2.a == 2;
    }

    @Override // a1b
    public final boolean q() {
        return !this.n2.k0();
    }

    @Override // a1b
    public final void r1(boolean z) {
        if (this.r1 != z) {
            super.r1(z);
            qz6 qz6Var = this.n2;
            if (qz6Var.k0()) {
                if (z) {
                    x1(null);
                }
                this.C1 = z;
            }
            ep0 ep0Var = qz6Var.S;
            if (ep0Var != null) {
                ep0Var.a(z, true);
            }
        }
    }

    @Override // a1b
    public final boolean y0() {
        return this.n2.k0();
    }
}
