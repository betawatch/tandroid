// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kj8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj8 b;

    public /* synthetic */ kj8(vj8 vj8Var, byte b) {
        this.a = b;
        this.b = vj8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vj8 vj8Var = this.b;
        switch (b) {
            case 0:
                if (vj8Var.K) {
                    vj8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                vj8Var.h();
                break;
            default:
                int i = vj8.u0;
                vj8Var.h();
                break;
        }
    }
}
