// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class m28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v28 b;

    public /* synthetic */ m28(v28 v28Var, byte b) {
        this.a = b;
        this.b = v28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v28 v28Var = this.b;
        switch (b) {
            case 0:
            case 2:
                v28Var.c();
                break;
            case 1:
                v28Var.getClass();
                v28Var.i = new m28(v28Var, (byte) 2);
                break;
            default:
                v28Var.o();
                break;
        }
    }
}
