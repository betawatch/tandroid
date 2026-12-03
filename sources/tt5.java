// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt5 b;
    public final /* synthetic */ j68 c;

    public /* synthetic */ tt5(vt5 vt5Var, j68 j68Var, byte b) {
        this.a = b;
        this.b = vt5Var;
        this.c = j68Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j68 j68Var = this.c;
        vt5 vt5Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new tt5(vt5Var, j68Var, (byte) 1));
                break;
            default:
                vt5Var.i = j68Var.a;
                break;
        }
    }
}
