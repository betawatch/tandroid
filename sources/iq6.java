// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iq6 extends tla {
    public final /* synthetic */ jq6 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq6(jq6 jq6Var, Context context, long j, nla nlaVar, lqb lqbVar, t8d t8dVar, int i, jq6 jq6Var2, bn3 bn3Var, wue wueVar, en0 en0Var) {
        super(context, j, nlaVar, 0, null, lqbVar, t8dVar, i, 0, jq6Var2, bn3Var, 0, wueVar, en0Var);
        this.n2 = jq6Var;
    }

    @Override // tla
    public final boolean I() {
        jq6 jq6Var = this.n2;
        return jq6Var.k0() || jq6Var.a == 3;
    }

    @Override // tla
    public final void Q0(SparseArray sparseArray) {
        int size = sparseArray.size();
        jq6 jq6Var = this.n2;
        jq6Var.w = sparseArray;
        k61 k61Var = jq6Var.R;
        if (k61Var != null) {
            k61Var.setEnabled(size > 0);
            jq6Var.R.c(size, true);
            if (jq6Var.V.getClosestTab() == 8) {
                jq6Var.R.i(rf6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // tla
    public final void Y0(boolean z) {
        int i;
        jq6 jq6Var = this.n2;
        Activity parentActivity = jq6Var.getParentActivity();
        i = ((e) jq6Var).classGuid;
        pm.C2(parentActivity, i);
    }

    @Override // tla
    public final void Z0() {
        super.Z0();
        this.n2.m0();
    }

    @Override // tla
    public final void a1(float f) {
        jq6 jq6Var = this.n2;
        if (jq6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        jn6 jn6Var = jq6Var.N;
        if (jn6Var != null && jq6Var.P != i) {
            jq6Var.P = i;
            jn6Var.r(jq6Var.O[i], true);
        }
        jq6Var.n0(true);
    }

    @Override // tla
    public final int getInitialTab() {
        return this.n2.W;
    }

    @Override // tla
    public final String getStoriesHashtag() {
        return this.n2.h;
    }

    @Override // tla
    public final String getStoriesHashtagUsername() {
        return this.n2.n;
    }

    @Override // tla
    public final boolean l0() {
        jq6 jq6Var = this.n2;
        return jq6Var.a == 0 && jq6Var.e == jq6Var.getUserConfig().e() && jq6Var.f == 0;
    }

    @Override // tla
    public final boolean m0() {
        return this.n2.k0();
    }

    @Override // tla
    public final boolean o0() {
        return this.n2.a == 2;
    }

    @Override // tla
    public final boolean q() {
        return !this.n2.k0();
    }

    @Override // tla
    public final void s1(boolean z) {
        if (this.r1 != z) {
            super.s1(z);
            jq6 jq6Var = this.n2;
            if (jq6Var.k0()) {
                if (z) {
                    y1(null);
                }
                this.C1 = z;
            }
            zn0 zn0Var = jq6Var.S;
            if (zn0Var != null) {
                zn0Var.a(z, true);
            }
        }
    }

    @Override // tla
    public final boolean z0() {
        return this.n2.k0();
    }
}
