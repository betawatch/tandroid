// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k77 b;

    public /* synthetic */ b77(k77 k77Var, byte b) {
        this.a = b;
        this.b = k77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k77 k77Var = this.b;
        switch (b) {
            case 0:
                k77Var.e();
                break;
            case 1:
                k77.k(k77Var.q, true, true);
                break;
            default:
                k77Var.e();
                break;
        }
    }
}
