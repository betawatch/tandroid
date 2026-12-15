// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class sh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz5 b;
    public final /* synthetic */ bi6 c;

    public /* synthetic */ sh6(pz5 pz5Var, bi6 bi6Var, byte b) {
        this.a = b;
        this.b = pz5Var;
        this.c = bi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bi6 bi6Var = this.c;
        pz5 pz5Var = this.b;
        switch (b) {
            case 0:
                pz5Var.run();
                bi6Var.a();
                break;
            default:
                pz5Var.run();
                bi6Var.a();
                break;
        }
    }
}
