// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class po8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ so8 b;

    public /* synthetic */ po8(so8 so8Var, byte b) {
        this.a = b;
        this.b = so8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        so8 so8Var = this.b;
        switch (b) {
            case 0:
                so8Var.a(true);
                break;
            default:
                so8Var.d();
                break;
        }
    }
}
