// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ip6 extends foa {
    public final /* synthetic */ jp6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip6(jp6 jp6Var, Context context, long j, xna xnaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, jp6 jp6Var2, hp6 hp6Var, atb atbVar, wl0 wl0Var) {
        super(context, j, xnaVar, 0, null, chatFull, userFull, i, 0, jp6Var2, hp6Var, 0, atbVar, wl0Var);
        this.x2 = jp6Var;
    }

    @Override // foa
    public final boolean H() {
        jp6 jp6Var = this.x2;
        return jp6Var.d0() || jp6Var.a == 3;
    }

    @Override // foa
    public final void J0(SparseArray sparseArray) {
        int size = sparseArray.size();
        jp6 jp6Var = this.x2;
        jp6Var.w = sparseArray;
        o51 o51Var = jp6Var.O;
        if (o51Var != null) {
            o51Var.setEnabled(size > 0);
            jp6Var.O.c(size, true);
            if (jp6Var.S.getClosestTab() == 8) {
                jp6Var.O.i(ue6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // foa
    public final void R0(boolean z) {
        int i;
        jp6 jp6Var = this.x2;
        Activity parentActivity = jp6Var.getParentActivity();
        i = ((e) jp6Var).classGuid;
        gl.z2(parentActivity, i);
    }

    @Override // foa
    public final void S0() {
        super.S0();
        this.x2.f0();
    }

    @Override // foa
    public final void T0(float f) {
        jp6 jp6Var = this.x2;
        if (jp6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        nm6 nm6Var = jp6Var.K;
        if (nm6Var != null && jp6Var.M != i) {
            jp6Var.M = i;
            nm6Var.r(jp6Var.L[i], true);
        }
        jp6Var.g0(true);
    }

    @Override // foa
    public final int getInitialTab() {
        return this.x2.T;
    }

    @Override // foa
    public final String getStoriesHashtag() {
        return this.x2.h;
    }

    @Override // foa
    public final String getStoriesHashtagUsername() {
        return this.x2.n;
    }

    @Override // foa
    public final boolean h0() {
        jp6 jp6Var = this.x2;
        return jp6Var.a == 0 && jp6Var.e == jp6Var.getUserConfig().e() && jp6Var.f == 0;
    }

    @Override // foa
    public final boolean i0() {
        return this.x2.d0();
    }

    @Override // foa
    public final boolean k0() {
        return this.x2.a == 2;
    }

    @Override // foa
    public final void l1(boolean z) {
        if (this.F1 != z) {
            super.l1(z);
            jp6 jp6Var = this.x2;
            if (jp6Var.d0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            qm0 qm0Var = jp6Var.P;
            if (qm0Var != null) {
                qm0Var.a(z, true);
            }
        }
    }

    @Override // foa
    public final boolean q() {
        return !this.x2.d0();
    }

    @Override // foa
    public final boolean s0() {
        return this.x2.d0();
    }
}
