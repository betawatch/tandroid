// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci2 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti2 b;

    public /* synthetic */ ci2(ti2 ti2Var, byte b) {
        this.a = b;
        this.b = ti2Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        ti2 ti2Var = this.b;
        switch (b) {
            case 0:
                ti2Var.X1 = (opc) obj;
                ti2Var.W1 = true;
                ti2Var.Q0(true);
                ti2Var.V1 = false;
                break;
            default:
                uj1 uj1Var = (uj1) obj;
                if (ti2Var.getContext() != null) {
                    rx1 rx1Var = ti2Var.t1;
                    kh6 kh6Var = new kh6(22, ti2Var.a, ti2Var.K0, ti2Var.getContext(), rx1Var);
                    kh6Var.n1(uj1Var);
                    kh6Var.m1(ti2Var.X1, true);
                    kh6Var.o1(ti2Var.t1.a());
                    kh6Var.K2 = new bi2(ti2Var, (byte) 2);
                    kh6Var.show();
                    break;
                }
                break;
        }
    }
}
