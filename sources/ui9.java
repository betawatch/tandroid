// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                ol.e3(new ui9(xi9Var, (byte) 0), 150L);
                break;
        }
    }
}
