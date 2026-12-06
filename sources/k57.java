// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t57 b;

    public /* synthetic */ k57(t57 t57Var, byte b) {
        this.a = b;
        this.b = t57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t57 t57Var = this.b;
        switch (b) {
            case 0:
                t57Var.e();
                break;
            case 1:
                t57.k(t57Var.q, true, true);
                break;
            default:
                t57Var.e();
                break;
        }
    }
}
