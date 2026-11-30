// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k91 b;

    public /* synthetic */ n81(k91 k91Var, byte b) {
        this.a = b;
        this.b = k91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k91 k91Var = this.b;
        switch (b) {
            case 0:
                k91Var.j0(false);
                break;
            default:
                k91Var.a0();
                break;
        }
    }
}
