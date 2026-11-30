// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class db0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob0 b;

    public /* synthetic */ db0(ob0 ob0Var, byte b) {
        this.a = b;
        this.b = ob0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        ob0 ob0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ob0Var.g0();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ob0Var.g0();
                }
                if (i == 1) {
                    ob0Var.i0();
                    break;
                }
                break;
        }
    }
}
