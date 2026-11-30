// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz7 b;
    public final /* synthetic */ qx c;

    public /* synthetic */ iz7(kz7 kz7Var, qx qxVar, byte b) {
        this.a = b;
        this.b = kz7Var;
        this.c = qxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qx qxVar = this.c;
        kz7 kz7Var = this.b;
        switch (b) {
            case 0:
                kz7Var.p(qxVar, true);
                break;
            default:
                kz7Var.f.f(new iz7(kz7Var, qxVar, (byte) 0));
                break;
        }
    }
}
