// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class in6 extends sla {
    public final /* synthetic */ jn6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in6(jn6 jn6Var, Context context, long j, kla klaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, jn6 jn6Var2, hn6 hn6Var, kqb kqbVar, ll0 ll0Var) {
        super(context, j, klaVar, 0, null, chatFull, userFull, i, 0, jn6Var2, hn6Var, 0, kqbVar, ll0Var);
        this.x2 = jn6Var;
    }

    @Override // sla
    public final boolean H() {
        jn6 jn6Var = this.x2;
        return jn6Var.b0() || jn6Var.a == 3;
    }

    @Override // sla
    public final void J0(SparseArray sparseArray) {
        int size = sparseArray.size();
        jn6 jn6Var = this.x2;
        jn6Var.w = sparseArray;
        d51 d51Var = jn6Var.O;
        if (d51Var != null) {
            d51Var.setEnabled(size > 0);
            jn6Var.O.c(size, true);
            if (jn6Var.S.getClosestTab() == 8) {
                jn6Var.O.i(sc6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // sla
    public final void R0(boolean z) {
        int i;
        jn6 jn6Var = this.x2;
        Activity parentActivity = jn6Var.getParentActivity();
        i = ((e) jn6Var).classGuid;
        gl.z2(parentActivity, i);
    }

    @Override // sla
    public final void S0() {
        super.S0();
        this.x2.d0();
    }

    @Override // sla
    public final void T0(float f) {
        jn6 jn6Var = this.x2;
        if (jn6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        mk6 mk6Var = jn6Var.K;
        if (mk6Var != null && jn6Var.M != i) {
            jn6Var.M = i;
            mk6Var.r(jn6Var.L[i], true);
        }
        jn6Var.e0(true);
    }

    @Override // sla
    public final int getInitialTab() {
        return this.x2.T;
    }

    @Override // sla
    public final String getStoriesHashtag() {
        return this.x2.h;
    }

    @Override // sla
    public final String getStoriesHashtagUsername() {
        return this.x2.n;
    }

    @Override // sla
    public final boolean h0() {
        jn6 jn6Var = this.x2;
        return jn6Var.a == 0 && jn6Var.e == jn6Var.getUserConfig().e() && jn6Var.f == 0;
    }

    @Override // sla
    public final boolean i0() {
        return this.x2.b0();
    }

    @Override // sla
    public final boolean k0() {
        return this.x2.a == 2;
    }

    @Override // sla
    public final void l1(boolean z) {
        if (this.F1 != z) {
            super.l1(z);
            jn6 jn6Var = this.x2;
            if (jn6Var.b0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            fm0 fm0Var = jn6Var.P;
            if (fm0Var != null) {
                fm0Var.a(z, true);
            }
        }
    }

    @Override // sla
    public final boolean q() {
        return !this.x2.b0();
    }

    @Override // sla
    public final boolean s0() {
        return this.x2.b0();
    }
}
