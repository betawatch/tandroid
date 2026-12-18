// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ty6 extends m0b {
    public final /* synthetic */ uy6 m2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty6(uy6 uy6Var, Context context, long j, e0b e0bVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, uy6 uy6Var2, sy6 sy6Var, f6c f6cVar, jn0 jn0Var) {
        super(context, j, e0bVar, 0, null, chatFull, userFull, i, 0, uy6Var2, sy6Var, 0, f6cVar, jn0Var);
        this.m2 = uy6Var;
    }

    @Override // m0b
    public final boolean H() {
        uy6 uy6Var = this.m2;
        return uy6Var.k0() || uy6Var.a == 3;
    }

    @Override // m0b
    public final void O0(SparseArray sparseArray) {
        int size = sparseArray.size();
        uy6 uy6Var = this.m2;
        uy6Var.w = sparseArray;
        f71 f71Var = uy6Var.R;
        if (f71Var != null) {
            f71Var.setEnabled(size > 0);
            uy6Var.R.c(size, true);
            if (uy6Var.V.getClosestTab() == 8) {
                uy6Var.R.i(on6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // m0b
    public final void W0(boolean z) {
        int i;
        uy6 uy6Var = this.m2;
        Activity parentActivity = uy6Var.getParentActivity();
        i = ((e) uy6Var).classGuid;
        cm.B2(parentActivity, i);
    }

    @Override // m0b
    public final void X0() {
        super.X0();
        this.m2.m0();
    }

    @Override // m0b
    public final void Y0(float f) {
        uy6 uy6Var = this.m2;
        if (uy6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        kv6 kv6Var = uy6Var.N;
        if (kv6Var != null && uy6Var.P != i) {
            uy6Var.P = i;
            kv6Var.r(uy6Var.O[i], true);
        }
        uy6Var.n0(true);
    }

    @Override // m0b
    public final int getInitialTab() {
        return this.m2.W;
    }

    @Override // m0b
    public final String getStoriesHashtag() {
        return this.m2.h;
    }

    @Override // m0b
    public final String getStoriesHashtagUsername() {
        return this.m2.n;
    }

    @Override // m0b
    public final boolean j0() {
        uy6 uy6Var = this.m2;
        return uy6Var.a == 0 && uy6Var.e == uy6Var.getUserConfig().e() && uy6Var.f == 0;
    }

    @Override // m0b
    public final boolean k0() {
        return this.m2.k0();
    }

    @Override // m0b
    public final boolean m0() {
        return this.m2.a == 2;
    }

    @Override // m0b
    public final boolean q() {
        return !this.m2.k0();
    }

    @Override // m0b
    public final void q1(boolean z) {
        if (this.p1 != z) {
            super.q1(z);
            uy6 uy6Var = this.m2;
            if (uy6Var.k0()) {
                if (z) {
                    w1(null);
                }
                this.A1 = z;
            }
            fo0 fo0Var = uy6Var.S;
            if (fo0Var != null) {
                fo0Var.a(z, true);
            }
        }
    }

    @Override // m0b
    public final boolean x0() {
        return this.m2.k0();
    }
}
