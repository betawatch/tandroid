// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class tn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tn7(my2 my2Var, int i, byte b) {
        this.a = b;
        this.b = my2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        my2 my2Var = this.b;
        switch (b) {
            case 0:
                my2Var.accept(Integer.valueOf(i));
                break;
            default:
                my2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
