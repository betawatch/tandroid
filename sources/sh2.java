// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sh2 implements x8c {
    public final /* synthetic */ yh2 a;

    public sh2(yh2 yh2Var) {
        this.a = yh2Var;
    }

    @Override // x8c
    public final boolean a() {
        return this.a.F1;
    }

    @Override // x8c
    public final boolean i() {
        return true;
    }

    @Override // x8c
    public final void m(boolean z) {
        yh2 yh2Var = this.a;
        zw1 zw1Var = yh2Var.t1;
        yh2Var.F1 = !yh2Var.F1;
        if (yh2Var.E1 != null) {
            yh2Var.H1 = true;
            zw1Var.z7 = true;
            TLRPC.WallPaper wallPaper = yh2Var.E0() ? null : yh2Var.q1.g;
            a54 a54Var = yh2Var.E1.a;
            boolean z2 = a54Var.a;
            xw1 xw1Var = yh2Var.q1;
            if (z2) {
                xw1Var.r(null, wallPaper, z, Boolean.valueOf(yh2Var.F1), false);
            } else {
                xw1Var.r(a54Var, wallPaper, z, Boolean.valueOf(yh2Var.F1), false);
            }
            zw1Var.z7 = false;
        }
    }
}
