// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class eo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ eo9(op9 op9Var, int i, byte b) {
        this.a = b;
        this.b = op9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        op9 op9Var = this.b;
        switch (b) {
            case 0:
                op9Var.l4(i);
                break;
            case 1:
                op9Var.k4(i);
                break;
            case 2:
                op9Var.m4(i);
                break;
            default:
                op9Var.scrollBy(0, i);
                break;
        }
    }
}
