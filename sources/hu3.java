// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu3 b;

    public /* synthetic */ hu3(qu3 qu3Var, byte b) {
        this.a = b;
        this.b = qu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qu3 qu3Var = this.b;
        switch (b) {
            case 0:
                qu3Var.h = true;
                qu3Var.d(null);
                break;
            case 1:
                qu3Var.d(null);
                break;
            case 2:
                qu3Var.d(null);
                break;
            default:
                qu3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
