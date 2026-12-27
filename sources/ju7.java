// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ju7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu7 b;

    public /* synthetic */ ju7(lu7 lu7Var, byte b) {
        this.a = b;
        this.b = lu7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lu7 lu7Var = this.b;
        switch (b) {
            case 0:
                lu7Var.A();
                break;
            case 1:
                lu7Var.a();
                break;
            default:
                lu7Var.p(true);
                break;
        }
    }
}
