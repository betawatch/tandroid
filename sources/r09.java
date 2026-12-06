// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class r09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b19 b;

    public /* synthetic */ r09(b19 b19Var, byte b) {
        this.a = b;
        this.b = b19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b19 b19Var = this.b;
        switch (b) {
            case 0:
                b19Var.c();
                break;
            case 1:
                b19Var.d();
                break;
            case 2:
                b19Var.g(false);
                break;
            default:
                b19Var.e();
                break;
        }
    }
}
