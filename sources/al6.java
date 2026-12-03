// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class al6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl3 b;

    public /* synthetic */ al6(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new al6(xl3Var, (byte) 1));
                break;
            default:
                xl3Var.a("CANCELLED");
                break;
        }
    }
}
