// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi2 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si2 b;

    public /* synthetic */ bi2(si2 si2Var, byte b) {
        this.a = b;
        this.b = si2Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        si2 si2Var = this.b;
        switch (b) {
            case 0:
                si2Var.X1 = (goc) obj;
                si2Var.W1 = true;
                si2Var.Q0(true);
                si2Var.V1 = false;
                break;
            default:
                tj1 tj1Var = (tj1) obj;
                if (si2Var.getContext() != null) {
                    qx1 qx1Var = si2Var.t1;
                    ih6 ih6Var = new ih6(22, si2Var.a, si2Var.K0, si2Var.getContext(), qx1Var);
                    ih6Var.n1(tj1Var);
                    ih6Var.m1(si2Var.X1, true);
                    ih6Var.o1(si2Var.t1.a());
                    ih6Var.K2 = new ai2(si2Var, (byte) 2);
                    ih6Var.show();
                    break;
                }
                break;
        }
    }
}
