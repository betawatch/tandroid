// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class du4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu4 b;

    public /* synthetic */ du4(eu4 eu4Var, byte b) {
        this.a = b;
        this.b = eu4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eu4 eu4Var = this.b;
        switch (b) {
            case 0:
                if (eu4Var.d.K == eu4Var) {
                    eu4Var.d.a0 = false;
                    eu4Var.d.b0 = null;
                    eu4Var.d.h();
                    break;
                }
                break;
            default:
                if (eu4Var.d.K == eu4Var && !eu4Var.b) {
                    eu4Var.d.a0 = true;
                    Runnable runnable = eu4Var.d.b0;
                    eu4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
