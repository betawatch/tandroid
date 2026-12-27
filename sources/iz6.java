// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class iz6 extends t0b {
    public final /* synthetic */ jz6 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz6(jz6 jz6Var, Context context, long j, l0b l0bVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, jz6 jz6Var2, hz6 hz6Var, bqd bqdVar, go0 go0Var) {
        super(context, j, l0bVar, 0, null, chatFull, userFull, i, 0, jz6Var2, hz6Var, 0, bqdVar, go0Var);
        this.n2 = jz6Var;
    }

    @Override // t0b
    public final boolean I() {
        jz6 jz6Var = this.n2;
        return jz6Var.l0() || jz6Var.a == 3;
    }

    @Override // t0b
    public final void P0(SparseArray sparseArray) {
        int size = sparseArray.size();
        jz6 jz6Var = this.n2;
        jz6Var.w = sparseArray;
        y71 y71Var = jz6Var.R;
        if (y71Var != null) {
            y71Var.setEnabled(size > 0);
            jz6Var.R.c(size, true);
            if (jz6Var.V.getClosestTab() == 8) {
                jz6Var.R.i(oo6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // t0b
    public final void X0(boolean z) {
        int i;
        jz6 jz6Var = this.n2;
        Activity parentActivity = jz6Var.getParentActivity();
        i = ((e) jz6Var).classGuid;
        an.C2(parentActivity, i);
    }

    @Override // t0b
    public final void Y0() {
        super.Y0();
        this.n2.n0();
    }

    @Override // t0b
    public final void Z0(float f) {
        jz6 jz6Var = this.n2;
        if (jz6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        lw6 lw6Var = jz6Var.N;
        if (lw6Var != null && jz6Var.P != i) {
            jz6Var.P = i;
            lw6Var.r(jz6Var.O[i], true);
        }
        jz6Var.o0(true);
    }

    @Override // t0b
    public final int getInitialTab() {
        return this.n2.W;
    }

    @Override // t0b
    public final String getStoriesHashtag() {
        return this.n2.h;
    }

    @Override // t0b
    public final String getStoriesHashtagUsername() {
        return this.n2.n;
    }

    @Override // t0b
    public final boolean k0() {
        jz6 jz6Var = this.n2;
        return jz6Var.a == 0 && jz6Var.e == jz6Var.getUserConfig().e() && jz6Var.f == 0;
    }

    @Override // t0b
    public final boolean l0() {
        return this.n2.l0();
    }

    @Override // t0b
    public final boolean n0() {
        return this.n2.a == 2;
    }

    @Override // t0b
    public final boolean q() {
        return !this.n2.l0();
    }

    @Override // t0b
    public final void r1(boolean z) {
        if (this.r1 != z) {
            super.r1(z);
            jz6 jz6Var = this.n2;
            if (jz6Var.l0()) {
                if (z) {
                    x1(null);
                }
                this.C1 = z;
            }
            bp0 bp0Var = jz6Var.S;
            if (bp0Var != null) {
                bp0Var.a(z, true);
            }
        }
    }

    @Override // t0b
    public final boolean y0() {
        return this.n2.l0();
    }
}
