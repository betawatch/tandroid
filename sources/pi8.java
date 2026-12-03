// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti8 b;

    public /* synthetic */ pi8(ti8 ti8Var, byte b) {
        this.a = b;
        this.b = ti8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ti8 ti8Var = this.b;
        switch (b) {
            case 0:
                ti8Var.d();
                break;
            default:
                ti8Var.f();
                break;
        }
    }
}
