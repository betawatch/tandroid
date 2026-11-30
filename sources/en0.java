// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tn0 b;

    public /* synthetic */ en0(tn0 tn0Var, byte b) {
        this.a = b;
        this.b = tn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tn0 tn0Var = this.b;
        switch (b) {
            case 0:
                tn0Var.a(null);
                break;
            default:
                gl.d3(new en0(tn0Var, (byte) 0));
                break;
        }
    }
}
