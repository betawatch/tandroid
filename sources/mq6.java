// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq6 implements wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;

    public /* synthetic */ mq6(ut6 ut6Var, byte b) {
        this.a = b;
        this.b = ut6Var;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6Var.b[ut6Var.a].d();
                ut6Var.G1(true, true);
                break;
            default:
                ut6Var.r0 = true;
                if (ut6Var.a != 0) {
                    ut6Var.S1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
