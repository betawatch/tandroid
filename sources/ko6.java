// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class ko6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k56 b;
    public final /* synthetic */ to6 c;

    public /* synthetic */ ko6(k56 k56Var, to6 to6Var, byte b) {
        this.a = b;
        this.b = k56Var;
        this.c = to6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        to6 to6Var = this.c;
        k56 k56Var = this.b;
        switch (b) {
            case 0:
                k56Var.run();
                to6Var.a();
                break;
            default:
                k56Var.run();
                to6Var.a();
                break;
        }
    }
}
