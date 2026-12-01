// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class f43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l33 b;
    public final /* synthetic */ nx4 c;

    public /* synthetic */ f43(l33 l33Var, nx4 nx4Var, byte b) {
        this.a = b;
        this.b = l33Var;
        this.c = nx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        l33 l33Var = this.b;
        switch (b) {
            case 0:
                l33Var.a(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new mx4("No provider data returned", (byte) 2);
                }
                l33Var.a(obj);
                break;
            default:
                l33Var.a(obj);
                break;
        }
    }
}
