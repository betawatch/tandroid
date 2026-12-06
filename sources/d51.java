// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class d51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k51 b;

    public /* synthetic */ d51(k51 k51Var, byte b) {
        this.a = b;
        this.b = k51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k51 k51Var = this.b;
        switch (b) {
            case 0:
                k51Var.j0();
                break;
            case 1:
                k51Var.n0();
                break;
            default:
                d51 d51Var = k51Var.e;
                ul.r(d51Var);
                ul.f3(d51Var, 5000L);
                break;
        }
    }
}
