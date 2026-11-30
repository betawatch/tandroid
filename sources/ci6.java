// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik3 b;

    public /* synthetic */ ci6(ik3 ik3Var, byte b) {
        this.a = b;
        this.b = ik3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ik3 ik3Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ci6(ik3Var, (byte) 1));
                break;
            default:
                ik3Var.a("CANCELLED");
                break;
        }
    }
}
