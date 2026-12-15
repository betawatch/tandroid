// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi3 b;

    public /* synthetic */ tn6(bi3 bi3Var, byte b) {
        this.a = b;
        this.b = bi3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bi3 bi3Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new tn6(bi3Var, (byte) 1));
                break;
            default:
                bi3Var.a("CANCELLED");
                break;
        }
    }
}
