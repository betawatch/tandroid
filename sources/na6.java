// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class na6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa6 b;

    public /* synthetic */ na6(sa6 sa6Var, byte b) {
        this.a = b;
        this.b = sa6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sa6 sa6Var = this.b;
        switch (b) {
            case 0:
                sa6Var.b();
                break;
            default:
                sa6Var.c();
                break;
        }
    }
}
