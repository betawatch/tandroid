// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class u53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a53 b;
    public final /* synthetic */ pz4 c;

    public /* synthetic */ u53(a53 a53Var, pz4 pz4Var, byte b) {
        this.a = b;
        this.b = a53Var;
        this.c = pz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        a53 a53Var = this.b;
        switch (b) {
            case 0:
                a53Var.M(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new oz4("No provider data returned", (byte) 2);
                }
                a53Var.M(obj);
                break;
            default:
                a53Var.M(obj);
                break;
        }
    }
}
