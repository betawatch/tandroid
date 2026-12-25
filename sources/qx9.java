// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class qx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ az9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qx9(az9 az9Var, int i, byte b) {
        this.a = b;
        this.b = az9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        az9 az9Var = this.b;
        switch (b) {
            case 0:
                az9Var.n4(i);
                break;
            case 1:
                az9Var.m4(i);
                break;
            case 2:
                az9Var.o4(i);
                break;
            default:
                az9Var.scrollBy(0, i);
                break;
        }
    }
}
