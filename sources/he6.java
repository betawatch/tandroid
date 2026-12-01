// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
