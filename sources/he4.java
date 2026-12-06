// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class he4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me4 b;

    public /* synthetic */ he4(me4 me4Var, byte b) {
        this.a = b;
        this.b = me4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        me4 me4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = me4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = me4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
