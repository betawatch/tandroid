// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc1 b;

    public /* synthetic */ ob1(kc1 kc1Var, byte b) {
        this.a = b;
        this.b = kc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kc1 kc1Var = this.b;
        switch (b) {
            case 0:
                kc1Var.s0(false);
                break;
            default:
                kc1Var.j0();
                break;
        }
    }
}
