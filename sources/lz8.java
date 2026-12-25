// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oz8 b;

    public /* synthetic */ lz8(oz8 oz8Var, byte b) {
        this.a = b;
        this.b = oz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oz8 oz8Var = this.b;
        switch (b) {
            case 0:
                oz8Var.a(true);
                break;
            default:
                oz8Var.d();
                break;
        }
    }
}
