// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob9 b;

    public /* synthetic */ eb9(ob9 ob9Var, byte b) {
        this.a = b;
        this.b = ob9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ob9 ob9Var = this.b;
        switch (b) {
            case 0:
                ob9Var.c();
                break;
            case 1:
                ob9Var.d();
                break;
            case 2:
                ob9Var.g(false);
                break;
            default:
                ob9Var.e();
                break;
        }
    }
}
