// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py b;

    public /* synthetic */ no1(py pyVar, byte b) {
        this.a = b;
        this.b = pyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        py pyVar = this.b;
        switch (b) {
            case 0:
                gl.F3(pyVar);
                break;
            default:
                zi8 zi8Var = (zi8) pyVar.g2;
                ec2 ec2Var = zi8Var.n;
                if (ec2Var != null && ec2Var.getDelegate() != null) {
                    zi8Var.n.getDelegate().l1(zi8Var.n, false);
                    break;
                }
                break;
        }
    }
}
