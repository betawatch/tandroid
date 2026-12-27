// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mi2 implements bud {
    public final /* synthetic */ ti2 a;

    public mi2(ti2 ti2Var) {
        this.a = ti2Var;
    }

    @Override // bud
    public final void N0(boolean z) {
        ti2 ti2Var = this.a;
        rx1 rx1Var = ti2Var.t1;
        ti2Var.F1 = !ti2Var.F1;
        if (ti2Var.E1 != null) {
            ti2Var.H1 = true;
            rx1Var.B7 = true;
            TLRPC.WallPaper wallPaper = ti2Var.F0() ? null : ti2Var.q1.g;
            b64 b64Var = ti2Var.E1.a;
            boolean z2 = b64Var.a;
            px1 px1Var = ti2Var.q1;
            if (z2) {
                px1Var.s(null, wallPaper, z, Boolean.valueOf(ti2Var.F1), false);
            } else {
                px1Var.s(b64Var, wallPaper, z, Boolean.valueOf(ti2Var.F1), false);
            }
            rx1Var.B7 = false;
        }
    }

    @Override // bud
    public final boolean a() {
        return this.a.F1;
    }

    @Override // bud
    public final boolean c0() {
        return true;
    }
}
