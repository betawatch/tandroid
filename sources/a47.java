// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j47 b;

    public /* synthetic */ a47(j47 j47Var, byte b) {
        this.a = b;
        this.b = j47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j47 j47Var = this.b;
        switch (b) {
            case 0:
                j47Var.e();
                break;
            case 1:
                j47.k(j47Var.q, true, true);
                break;
            default:
                j47Var.e();
                break;
        }
    }
}
