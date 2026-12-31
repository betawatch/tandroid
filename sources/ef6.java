// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ef6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv5 b;
    public final /* synthetic */ nf6 c;

    public /* synthetic */ ef6(vv5 vv5Var, nf6 nf6Var, byte b) {
        this.a = b;
        this.b = vv5Var;
        this.c = nf6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nf6 nf6Var = this.c;
        vv5 vv5Var = this.b;
        switch (b) {
            case 0:
                vv5Var.run();
                nf6Var.a();
                break;
            default:
                vv5Var.run();
                nf6Var.a();
                break;
        }
    }
}
