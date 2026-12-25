// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class jo6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ jo6(uo6 uo6Var, int i, byte b) {
        this.a = b;
        this.b = uo6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uo6 uo6Var = this.b;
        switch (b) {
            case 0:
                uo6Var.P = false;
                uo6Var.j(i);
                break;
            case 1:
                uo6Var.P = false;
                uo6Var.j(i);
                break;
            case 2:
                uo6Var.Z0(i, null, true, null);
                break;
            default:
                uo6Var.Z0(i, null, true, null);
                break;
        }
    }
}
