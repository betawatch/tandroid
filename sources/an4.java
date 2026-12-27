// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn4 b;

    public /* synthetic */ an4(yn4 yn4Var, byte b) {
        this.a = b;
        this.b = yn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yn4 yn4Var = this.b;
        switch (b) {
            case 0:
                yn4Var.x0();
                break;
            default:
                yn4Var.w0();
                break;
        }
    }
}
