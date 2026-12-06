// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk9 b;

    public /* synthetic */ dj9(pk9 pk9Var, byte b) {
        this.a = b;
        this.b = pk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pk9 pk9Var = this.b;
        switch (b) {
            case 0:
                gk9 gk9Var = pk9Var.e;
                if (gk9Var != null) {
                    gk9Var.s(pk9Var.K);
                    break;
                }
                break;
            case 1:
                pk9Var.e.t(fk9.a);
                break;
            case 2:
                pk9Var.e.t(fk9.b);
                break;
            default:
                pk9Var.e.t(fk9.c);
                break;
        }
    }
}
