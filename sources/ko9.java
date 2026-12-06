// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ko9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op9 b;
    public final /* synthetic */ ne9 c;

    public /* synthetic */ ko9(op9 op9Var, ne9 ne9Var, byte b) {
        this.a = b;
        this.b = op9Var;
        this.c = ne9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ne9 ne9Var = this.c;
        op9 op9Var = this.b;
        switch (b) {
            case 0:
                op9Var.setItemAnimator(ne9Var);
                break;
            case 1:
                op9Var.setItemAnimator(ne9Var);
                break;
            default:
                op9Var.setItemAnimator(ne9Var);
                break;
        }
    }
}
