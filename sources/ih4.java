// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh4 b;

    public /* synthetic */ ih4(vh4 vh4Var, byte b) {
        this.a = b;
        this.b = vh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vh4 vh4Var = this.b;
        switch (b) {
            case 0:
                vh4Var.C();
                break;
            default:
                vh4Var.requestLayout();
                break;
        }
    }
}
