// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class gc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt5 b;
    public final /* synthetic */ pc6 c;

    public /* synthetic */ gc6(lt5 lt5Var, pc6 pc6Var, byte b) {
        this.a = b;
        this.b = lt5Var;
        this.c = pc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pc6 pc6Var = this.c;
        lt5 lt5Var = this.b;
        switch (b) {
            case 0:
                lt5Var.run();
                pc6Var.a();
                break;
            default:
                lt5Var.run();
                pc6Var.a();
                break;
        }
    }
}
