// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uq6 extends oqa {
    public final /* synthetic */ vq6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq6(vq6 vq6Var, Context context, long j, gqa gqaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, vq6 vq6Var2, tq6 tq6Var, nvb nvbVar, nm0 nm0Var) {
        super(context, j, gqaVar, 0, null, chatFull, userFull, i, 0, vq6Var2, tq6Var, 0, nvbVar, nm0Var);
        this.C2 = vq6Var;
    }

    @Override // oqa
    public final boolean I() {
        vq6 vq6Var = this.C2;
        return vq6Var.d0() || vq6Var.a == 3;
    }

    @Override // oqa
    public final void N0(SparseArray sparseArray) {
        int size = sparseArray.size();
        vq6 vq6Var = this.C2;
        vq6Var.w = sparseArray;
        g61 g61Var = vq6Var.O;
        if (g61Var != null) {
            g61Var.setEnabled(size > 0);
            vq6Var.O.c(size, true);
            if (vq6Var.S.getClosestTab() == 8) {
                vq6Var.O.i(fg6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // oqa
    public final void V0(boolean z) {
        int i;
        vq6 vq6Var = this.C2;
        Activity parentActivity = vq6Var.getParentActivity();
        i = ((e) vq6Var).classGuid;
        ul.A2(parentActivity, i);
    }

    @Override // oqa
    public final void W0() {
        super.W0();
        this.C2.f0();
    }

    @Override // oqa
    public final void X0(float f) {
        vq6 vq6Var = this.C2;
        if (vq6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        yn6 yn6Var = vq6Var.K;
        if (yn6Var != null && vq6Var.M != i) {
            vq6Var.M = i;
            yn6Var.r(vq6Var.L[i], true);
        }
        vq6Var.g0(true);
    }

    @Override // oqa
    public final int getInitialTab() {
        return this.C2.T;
    }

    @Override // oqa
    public final String getStoriesHashtag() {
        return this.C2.h;
    }

    @Override // oqa
    public final String getStoriesHashtagUsername() {
        return this.C2.n;
    }

    @Override // oqa
    public final boolean k0() {
        vq6 vq6Var = this.C2;
        return vq6Var.a == 0 && vq6Var.e == vq6Var.getUserConfig().e() && vq6Var.f == 0;
    }

    @Override // oqa
    public final boolean l0() {
        return this.C2.d0();
    }

    @Override // oqa
    public final boolean n0() {
        return this.C2.a == 2;
    }

    @Override // oqa
    public final void p1(boolean z) {
        if (this.F1 != z) {
            super.p1(z);
            vq6 vq6Var = this.C2;
            if (vq6Var.d0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            in0 in0Var = vq6Var.P;
            if (in0Var != null) {
                in0Var.a(z, true);
            }
        }
    }

    @Override // oqa
    public final boolean r() {
        return !this.C2.d0();
    }

    @Override // oqa
    public final boolean w0() {
        return this.C2.d0();
    }
}
