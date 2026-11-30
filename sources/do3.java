// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo3 b;

    public /* synthetic */ do3(mo3 mo3Var, byte b) {
        this.a = b;
        this.b = mo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mo3 mo3Var = this.b;
        switch (b) {
            case 0:
                mo3Var.d(null);
                break;
            case 1:
                mo3Var.g = true;
                mo3Var.d(null);
                break;
            case 2:
                mo3Var.d(null);
                break;
            default:
                mo3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
