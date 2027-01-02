// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class co6 extends yga {
    public final /* synthetic */ do6 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co6(do6 do6Var, Context context, long j, sga sgaVar, nlb nlbVar, x8d x8dVar, int i, do6 do6Var2, ya3 ya3Var, ave aveVar, bn0 bn0Var) {
        super(context, j, sgaVar, 0, null, nlbVar, x8dVar, i, 0, do6Var2, ya3Var, 0, aveVar, bn0Var);
        this.n2 = do6Var;
    }

    @Override // yga
    public final boolean I() {
        do6 do6Var = this.n2;
        return do6Var.j0() || do6Var.a == 3;
    }

    @Override // yga
    public final void Q0(SparseArray sparseArray) {
        int size = sparseArray.size();
        do6 do6Var = this.n2;
        do6Var.w = sparseArray;
        e61 e61Var = do6Var.R;
        if (e61Var != null) {
            e61Var.setEnabled(size > 0);
            do6Var.R.c(size, true);
            if (do6Var.V.getClosestTab() == 8) {
                do6Var.R.i(md6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // yga
    public final void Y0(boolean z) {
        int i;
        do6 do6Var = this.n2;
        Activity parentActivity = do6Var.getParentActivity();
        i = ((e) do6Var).classGuid;
        pm.C2(parentActivity, i);
    }

    @Override // yga
    public final void Z0() {
        super.Z0();
        this.n2.l0();
    }

    @Override // yga
    public final void a1(float f) {
        do6 do6Var = this.n2;
        if (do6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        el6 el6Var = do6Var.N;
        if (el6Var != null && do6Var.P != i) {
            do6Var.P = i;
            el6Var.r(do6Var.O[i], true);
        }
        do6Var.m0(true);
    }

    @Override // yga
    public final int getInitialTab() {
        return this.n2.W;
    }

    @Override // yga
    public final String getStoriesHashtag() {
        return this.n2.h;
    }

    @Override // yga
    public final String getStoriesHashtagUsername() {
        return this.n2.n;
    }

    @Override // yga
    public final boolean l0() {
        do6 do6Var = this.n2;
        return do6Var.a == 0 && do6Var.e == do6Var.getUserConfig().e() && do6Var.f == 0;
    }

    @Override // yga
    public final boolean m0() {
        return this.n2.j0();
    }

    @Override // yga
    public final boolean o0() {
        return this.n2.a == 2;
    }

    @Override // yga
    public final boolean q() {
        return !this.n2.j0();
    }

    @Override // yga
    public final void s1(boolean z) {
        if (this.r1 != z) {
            super.s1(z);
            do6 do6Var = this.n2;
            if (do6Var.j0()) {
                if (z) {
                    y1(null);
                }
                this.C1 = z;
            }
            wn0 wn0Var = do6Var.S;
            if (wn0Var != null) {
                wn0Var.a(z, true);
            }
        }
    }

    @Override // yga
    public final boolean z0() {
        return this.n2.j0();
    }
}
