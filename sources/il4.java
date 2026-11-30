// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class il4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nl4 b;
    public final /* synthetic */ ak9 c;

    public /* synthetic */ il4(nl4 nl4Var, ak9 ak9Var, byte b) {
        this.a = b;
        this.b = nl4Var;
        this.c = ak9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ak9 ak9Var = this.c;
        nl4 nl4Var = this.b;
        nl4Var.getClass();
        switch (b) {
            case 0:
                gl.e3(new il4(nl4Var, ak9Var, (byte) 1), 320L);
                break;
            default:
                ak9Var.a(new ik3(nl4Var, (byte) 9));
                break;
        }
    }
}
