// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class f43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l33 b;
    public final /* synthetic */ mx4 c;

    public /* synthetic */ f43(l33 l33Var, mx4 mx4Var, byte b) {
        this.a = b;
        this.b = l33Var;
        this.c = mx4Var;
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
                    obj = new lx4("No provider data returned", (byte) 2);
                }
                l33Var.a(obj);
                break;
            default:
                l33Var.a(obj);
                break;
        }
    }
}
