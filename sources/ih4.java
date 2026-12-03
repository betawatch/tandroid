// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi4 b;

    public /* synthetic */ ih4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                hi4Var.p0();
                break;
            default:
                hi4Var.o0();
                break;
        }
    }
}
