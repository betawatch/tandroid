// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd8 b;

    public /* synthetic */ ed8(hd8 hd8Var, byte b) {
        this.a = b;
        this.b = hd8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hd8 hd8Var = this.b;
        switch (b) {
            case 0:
                hd8Var.c = null;
                dv8 dv8Var = hd8Var.a;
                if (dv8Var != null) {
                    dv8Var.k2();
                    break;
                }
                break;
            default:
                hd8Var.b();
                break;
        }
    }
}
