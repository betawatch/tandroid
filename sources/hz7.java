// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz7 b;

    public /* synthetic */ hz7(kz7 kz7Var, byte b) {
        this.a = b;
        this.b = kz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kz7 kz7Var = this.b;
        switch (b) {
            case 0:
                kz7Var.c = null;
                ui4 ui4Var = kz7Var.a;
                if (ui4Var != null) {
                    ui4Var.v();
                    break;
                }
                break;
            default:
                kz7Var.b();
                break;
        }
    }
}
