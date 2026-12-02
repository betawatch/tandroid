// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
