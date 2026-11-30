// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class i33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q23 b;
    public final /* synthetic */ vv4 c;

    public /* synthetic */ i33(q23 q23Var, vv4 vv4Var, byte b) {
        this.a = b;
        this.b = q23Var;
        this.c = vv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        q23 q23Var = this.b;
        switch (b) {
            case 0:
                q23Var.B(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new uv4("No provider data returned", (byte) 2);
                }
                q23Var.B(obj);
                break;
            default:
                q23Var.B(obj);
                break;
        }
    }
}
