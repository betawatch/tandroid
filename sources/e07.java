// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e07 extends a2b {
    public final /* synthetic */ f07 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e07(f07 f07Var, Context context, long j, s1b s1bVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, f07 f07Var2, d07 d07Var, h8c h8cVar, ko0 ko0Var) {
        super(context, j, s1bVar, 0, null, chatFull, userFull, i, 0, f07Var2, d07Var, 0, h8cVar, ko0Var);
        this.n2 = f07Var;
    }

    @Override // a2b
    public final boolean I() {
        f07 f07Var = this.n2;
        return f07Var.k0() || f07Var.a == 3;
    }

    @Override // a2b
    public final void P0(SparseArray sparseArray) {
        int size = sparseArray.size();
        f07 f07Var = this.n2;
        f07Var.w = sparseArray;
        f81 f81Var = f07Var.R;
        if (f81Var != null) {
            f81Var.setEnabled(size > 0);
            f07Var.R.c(size, true);
            if (f07Var.V.getClosestTab() == 8) {
                f07Var.R.i(xo6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // a2b
    public final void X0(boolean z) {
        int i;
        f07 f07Var = this.n2;
        Activity parentActivity = f07Var.getParentActivity();
        i = ((e) f07Var).classGuid;
        cn.C2(parentActivity, i);
    }

    @Override // a2b
    public final void Y0() {
        super.Y0();
        this.n2.m0();
    }

    @Override // a2b
    public final void Z0(float f) {
        f07 f07Var = this.n2;
        if (f07Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        uw6 uw6Var = f07Var.N;
        if (uw6Var != null && f07Var.P != i) {
            f07Var.P = i;
            uw6Var.r(f07Var.O[i], true);
        }
        f07Var.n0(true);
    }

    @Override // a2b
    public final int getInitialTab() {
        return this.n2.W;
    }

    @Override // a2b
    public final String getStoriesHashtag() {
        return this.n2.h;
    }

    @Override // a2b
    public final String getStoriesHashtagUsername() {
        return this.n2.n;
    }

    @Override // a2b
    public final boolean k0() {
        f07 f07Var = this.n2;
        return f07Var.a == 0 && f07Var.e == f07Var.getUserConfig().e() && f07Var.f == 0;
    }

    @Override // a2b
    public final boolean l0() {
        return this.n2.k0();
    }

    @Override // a2b
    public final boolean n0() {
        return this.n2.a == 2;
    }

    @Override // a2b
    public final boolean q() {
        return !this.n2.k0();
    }

    @Override // a2b
    public final void r1(boolean z) {
        if (this.r1 != z) {
            super.r1(z);
            f07 f07Var = this.n2;
            if (f07Var.k0()) {
                if (z) {
                    x1(null);
                }
                this.C1 = z;
            }
            fp0 fp0Var = f07Var.S;
            if (fp0Var != null) {
                fp0Var.a(z, true);
            }
        }
    }

    @Override // a2b
    public final boolean y0() {
        return this.n2.k0();
    }
}
