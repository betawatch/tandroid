// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class he6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv5 b;
    public final /* synthetic */ qe6 c;

    public /* synthetic */ he6(uv5 uv5Var, qe6 qe6Var, byte b) {
        this.a = b;
        this.b = uv5Var;
        this.c = qe6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qe6 qe6Var = this.c;
        uv5 uv5Var = this.b;
        switch (b) {
            case 0:
                uv5Var.run();
                qe6Var.a();
                break;
            default:
                uv5Var.run();
                qe6Var.a();
                break;
        }
    }
}
