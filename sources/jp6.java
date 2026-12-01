// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jp6 extends eoa {
    public final /* synthetic */ kp6 x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp6(kp6 kp6Var, Context context, long j, wna wnaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, kp6 kp6Var2, ip6 ip6Var, ysb ysbVar, wl0 wl0Var) {
        super(context, j, wnaVar, 0, null, chatFull, userFull, i, 0, kp6Var2, ip6Var, 0, ysbVar, wl0Var);
        this.x2 = kp6Var;
    }

    @Override // eoa
    public final boolean H() {
        kp6 kp6Var = this.x2;
        return kp6Var.c0() || kp6Var.a == 3;
    }

    @Override // eoa
    public final void J0(SparseArray sparseArray) {
        int size = sparseArray.size();
        kp6 kp6Var = this.x2;
        kp6Var.w = sparseArray;
        o51 o51Var = kp6Var.O;
        if (o51Var != null) {
            o51Var.setEnabled(size > 0);
            kp6Var.O.c(size, true);
            if (kp6Var.S.getClosestTab() == 8) {
                kp6Var.O.i(ve6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // eoa
    public final void R0(boolean z) {
        int i;
        kp6 kp6Var = this.x2;
        Activity parentActivity = kp6Var.getParentActivity();
        i = ((e) kp6Var).classGuid;
        gl.z2(parentActivity, i);
    }

    @Override // eoa
    public final void S0() {
        super.S0();
        this.x2.e0();
    }

    @Override // eoa
    public final void T0(float f) {
        kp6 kp6Var = this.x2;
        if (kp6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        om6 om6Var = kp6Var.K;
        if (om6Var != null && kp6Var.M != i) {
            kp6Var.M = i;
            om6Var.r(kp6Var.L[i], true);
        }
        kp6Var.f0(true);
    }

    @Override // eoa
    public final int getInitialTab() {
        return this.x2.T;
    }

    @Override // eoa
    public final String getStoriesHashtag() {
        return this.x2.h;
    }

    @Override // eoa
    public final String getStoriesHashtagUsername() {
        return this.x2.n;
    }

    @Override // eoa
    public final boolean h0() {
        kp6 kp6Var = this.x2;
        return kp6Var.a == 0 && kp6Var.e == kp6Var.getUserConfig().e() && kp6Var.f == 0;
    }

    @Override // eoa
    public final boolean i0() {
        return this.x2.c0();
    }

    @Override // eoa
    public final boolean k0() {
        return this.x2.a == 2;
    }

    @Override // eoa
    public final void l1(boolean z) {
        if (this.F1 != z) {
            super.l1(z);
            kp6 kp6Var = this.x2;
            if (kp6Var.c0()) {
                if (z) {
                    r1(null);
                }
                this.P1 = z;
            }
            qm0 qm0Var = kp6Var.P;
            if (qm0Var != null) {
                qm0Var.a(z, true);
            }
        }
    }

    @Override // eoa
    public final boolean q() {
        return !this.x2.c0();
    }

    @Override // eoa
    public final boolean s0() {
        return this.x2.c0();
    }
}
