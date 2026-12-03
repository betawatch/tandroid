// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class gt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt9 b;

    public /* synthetic */ gt9(jt9 jt9Var, byte b) {
        this.a = b;
        this.b = jt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jt9 jt9Var = this.b;
        switch (b) {
            case 0:
                if (jt9Var.W != 0) {
                    jt9Var.V = true;
                    break;
                }
                break;
            default:
                jt9Var.c();
                break;
        }
    }
}
