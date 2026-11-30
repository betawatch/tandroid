// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z58 b;

    public /* synthetic */ o58(z58 z58Var, byte b) {
        this.a = b;
        this.b = z58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z58 z58Var = this.b;
        switch (b) {
            case 0:
                if (z58Var.H) {
                    z58Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                z58Var.h();
                break;
            default:
                int i = z58.r0;
                z58Var.h();
                break;
        }
    }
}
