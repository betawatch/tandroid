// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tk8 b;

    public /* synthetic */ rk8(tk8 tk8Var, byte b) {
        this.a = b;
        this.b = tk8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tk8 tk8Var = this.b;
        switch (b) {
            case 0:
                tk8Var.d.a(false);
                break;
            default:
                Runnable runnable = tk8Var.I;
                tk8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = tk8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
