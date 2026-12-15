// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cl6 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io6 b;

    public /* synthetic */ cl6(io6 io6Var, byte b) {
        this.a = b;
        this.b = io6Var;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        io6 io6Var = this.b;
        switch (b) {
            case 0:
                io6Var.b[io6Var.a].d();
                io6Var.z1(true, true);
                break;
            default:
                io6Var.o0 = true;
                if (io6Var.a != 0) {
                    io6Var.L1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
