// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds7 b;

    public /* synthetic */ pg(ds7 ds7Var, byte b) {
        this.a = b;
        this.b = ds7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ds7 ds7Var = this.b;
        switch (b) {
            case 0:
                ds7Var.p(false);
                break;
            case 1:
                ds7Var.p(false);
                break;
            default:
                ds7Var.p(true);
                break;
        }
    }
}
