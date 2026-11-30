// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h76 b;

    public /* synthetic */ d76(h76 h76Var, byte b) {
        this.a = b;
        this.b = h76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h76 h76Var = this.b;
        switch (b) {
            case 0:
                h76Var.b();
                break;
            default:
                h76Var.c();
                break;
        }
    }
}
