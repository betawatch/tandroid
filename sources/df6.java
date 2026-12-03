// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class df6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qw5 b;
    public final /* synthetic */ mf6 c;

    public /* synthetic */ df6(qw5 qw5Var, mf6 mf6Var, byte b) {
        this.a = b;
        this.b = qw5Var;
        this.c = mf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mf6 mf6Var = this.c;
        qw5 qw5Var = this.b;
        switch (b) {
            case 0:
                qw5Var.run();
                mf6Var.a();
                break;
            default:
                qw5Var.run();
                mf6Var.a();
                break;
        }
    }
}
