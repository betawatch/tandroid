// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi9 b;

    public /* synthetic */ ui9(xi9 xi9Var, byte b) {
        this.a = b;
        this.b = xi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xi9 xi9Var = this.b;
        switch (b) {
            case 0:
                xi9Var.T0();
                break;
            default:
                xi9Var.Z1.O(true);
                pl.f3(new ui9(xi9Var, (byte) 0), 150L);
                break;
        }
    }
}
