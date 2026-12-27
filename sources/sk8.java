// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sk8 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm8 b;

    public /* synthetic */ sk8(fm8 fm8Var, byte b) {
        this.a = b;
        this.b = fm8Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        fm8 fm8Var = this.b;
        switch (b) {
            case 0:
                fm8Var.getClass();
                fm8Var.o3 = ((Long) obj).longValue();
                yk8 yk8Var = fm8Var.F1;
                if (yk8Var != null) {
                    yk8Var.R(true);
                    fm8Var.F1.Q2();
                }
                fm8Var.b0(true);
                break;
            default:
                goc gocVar = (goc) obj;
                if (gocVar != null) {
                    fm8Var.m3 = gocVar;
                    wp7.w1(fm8Var.g2).I0().b(fm8Var.f1, gocVar, new de5(fm8Var, gocVar, (byte) 23));
                    break;
                } else {
                    gvb gvbVar = fm8Var.n0;
                    if (gvbVar != null) {
                        gvbVar.n1 = false;
                        gvbVar.U();
                        break;
                    }
                }
                break;
        }
    }
}
