// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf6 implements ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi6 b;

    public /* synthetic */ pf6(vi6 vi6Var, byte b) {
        this.a = b;
        this.b = vi6Var;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                vi6Var.b[vi6Var.a].d();
                vi6Var.x1(true, true);
                break;
            default:
                vi6Var.m0 = true;
                if (vi6Var.a != 0) {
                    vi6Var.I1(0, true, null, true);
                    break;
                }
                break;
        }
    }
}
