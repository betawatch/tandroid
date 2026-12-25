// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class qj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj4 b;

    public /* synthetic */ qj4(vj4 vj4Var, byte b) {
        this.a = b;
        this.b = vj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vj4 vj4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = vj4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = vj4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
