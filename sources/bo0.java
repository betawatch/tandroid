// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qo0 b;

    public /* synthetic */ bo0(qo0 qo0Var, byte b) {
        this.a = b;
        this.b = qo0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qo0 qo0Var = this.b;
        switch (b) {
            case 0:
                qo0Var.a(null);
                break;
            default:
                ol.d3(new bo0(qo0Var, (byte) 0));
                break;
        }
    }
}
