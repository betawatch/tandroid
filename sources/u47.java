// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d57 b;

    public /* synthetic */ u47(d57 d57Var, byte b) {
        this.a = b;
        this.b = d57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d57 d57Var = this.b;
        switch (b) {
            case 0:
                d57Var.e();
                break;
            case 1:
                d57.k(d57Var.q, true, true);
                break;
            default:
                d57Var.e();
                break;
        }
    }
}
