// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class nq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq9 b;

    public /* synthetic */ nq9(pq9 pq9Var, byte b) {
        this.a = b;
        this.b = pq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pq9 pq9Var = this.b;
        switch (b) {
            case 0:
                pq9Var.g(false);
                break;
            default:
                ws7.f(pq9Var.c).k(ws7.n5, new Object[0]);
                break;
        }
    }
}
