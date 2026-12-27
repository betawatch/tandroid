// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class fk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk0 b;

    public /* synthetic */ fk0(hk0 hk0Var, byte b) {
        this.a = b;
        this.b = hk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hk0 hk0Var = this.b;
        switch (b) {
            case 0:
                hk0Var.a(null, false);
                break;
            default:
                hk0Var.b(true);
                break;
        }
    }
}
