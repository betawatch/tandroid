// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc4 b;

    public /* synthetic */ ic4(nc4 nc4Var, byte b) {
        this.a = b;
        this.b = nc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        nc4 nc4Var = this.b;
        switch (b) {
            case 0:
                nc4Var.U = false;
                nc4Var.T = true;
                nc4Var.g();
                break;
            default:
                nc4Var.post(new ic4(nc4Var, b2));
                break;
        }
    }
}
