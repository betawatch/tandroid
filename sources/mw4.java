// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw4 b;

    public /* synthetic */ mw4(nw4 nw4Var, byte b) {
        this.a = b;
        this.b = nw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nw4 nw4Var = this.b;
        switch (b) {
            case 0:
                if (nw4Var.d.K == nw4Var) {
                    nw4Var.d.a0 = false;
                    nw4Var.d.b0 = null;
                    nw4Var.d.h();
                    break;
                }
                break;
            default:
                if (nw4Var.d.K == nw4Var && !nw4Var.b) {
                    nw4Var.d.a0 = true;
                    Runnable runnable = nw4Var.d.b0;
                    nw4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
