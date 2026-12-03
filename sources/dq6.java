// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dq6 extends uoa {
    public final /* synthetic */ eq6 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq6(eq6 eq6Var, Context context, long j, moa moaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, eq6 eq6Var2, cq6 cq6Var, stb stbVar, jm0 jm0Var) {
        super(context, j, moaVar, 0, null, chatFull, userFull, i, 0, eq6Var2, cq6Var, 0, stbVar, jm0Var);
        this.z2 = eq6Var;
    }

    @Override // uoa
    public final boolean I() {
        eq6 eq6Var = this.z2;
        return eq6Var.d0() || eq6Var.a == 3;
    }

    @Override // uoa
    public final void N0(SparseArray sparseArray) {
        int size = sparseArray.size();
        eq6 eq6Var = this.z2;
        eq6Var.w = sparseArray;
        b61 b61Var = eq6Var.O;
        if (b61Var != null) {
            b61Var.setEnabled(size > 0);
            eq6Var.O.c(size, true);
            if (eq6Var.S.getClosestTab() == 8) {
                eq6Var.O.i(qf6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // uoa
    public final void V0(boolean z) {
        int i;
        eq6 eq6Var = this.z2;
        Activity parentActivity = eq6Var.getParentActivity();
        i = ((e) eq6Var).classGuid;
        pl.A2(parentActivity, i);
    }

    @Override // uoa
    public final void W0() {
        super.W0();
        this.z2.f0();
    }

    @Override // uoa
    public final void X0(float f) {
        eq6 eq6Var = this.z2;
        if (eq6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        in6 in6Var = eq6Var.K;
        if (in6Var != null && eq6Var.M != i) {
            eq6Var.M = i;
            in6Var.r(eq6Var.L[i], true);
        }
        eq6Var.g0(true);
    }

    @Override // uoa
    public final int getInitialTab() {
        return this.z2.T;
    }

    @Override // uoa
    public final String getStoriesHashtag() {
        return this.z2.h;
    }

    @Override // uoa
    public final String getStoriesHashtagUsername() {
        return this.z2.n;
    }

    @Override // uoa
    public final boolean k0() {
        eq6 eq6Var = this.z2;
        return eq6Var.a == 0 && eq6Var.e == eq6Var.getUserConfig().e() && eq6Var.f == 0;
    }

    @Override // uoa
    public final boolean l0() {
        return this.z2.d0();
    }

    @Override // uoa
    public final boolean n0() {
        return this.z2.a == 2;
    }

    @Override // uoa
    public final void p1(boolean z) {
        if (this.F1 != z) {
            super.p1(z);
            eq6 eq6Var = this.z2;
            if (eq6Var.d0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            dn0 dn0Var = eq6Var.P;
            if (dn0Var != null) {
                dn0Var.a(z, true);
            }
        }
    }

    @Override // uoa
    public final boolean s() {
        return !this.z2.d0();
    }

    @Override // uoa
    public final boolean w0() {
        return this.z2.d0();
    }
}
