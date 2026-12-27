// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc1 b;

    public /* synthetic */ jb1(fc1 fc1Var, byte b) {
        this.a = b;
        this.b = fc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fc1 fc1Var = this.b;
        switch (b) {
            case 0:
                fc1Var.t0(false);
                break;
            default:
                fc1Var.k0();
                break;
        }
    }
}
