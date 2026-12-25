// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ua7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb7 b;

    public /* synthetic */ ua7(lb7 lb7Var, byte b) {
        this.a = b;
        this.b = lb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                lb7Var.m0(new ua7(lb7Var, (byte) 1));
                break;
            default:
                lb7Var.p0();
                break;
        }
    }
}
