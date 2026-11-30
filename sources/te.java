// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class te implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg7 b;

    public /* synthetic */ te(jg7 jg7Var, byte b) {
        this.a = b;
        this.b = jg7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jg7 jg7Var = this.b;
        switch (b) {
            case 0:
                jg7Var.A(false);
                break;
            case 1:
                jg7Var.A(false);
                break;
            default:
                jg7Var.A(true);
                break;
        }
    }
}
