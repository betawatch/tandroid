// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ho6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h56 b;
    public final /* synthetic */ qo6 c;

    public /* synthetic */ ho6(h56 h56Var, qo6 qo6Var, byte b) {
        this.a = b;
        this.b = h56Var;
        this.c = qo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qo6 qo6Var = this.c;
        h56 h56Var = this.b;
        switch (b) {
            case 0:
                h56Var.run();
                qo6Var.a();
                break;
            default:
                h56Var.run();
                qo6Var.a();
                break;
        }
    }
}
