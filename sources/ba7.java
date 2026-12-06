// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca7 b;

    public /* synthetic */ ba7(ca7 ca7Var, byte b) {
        this.a = b;
        this.b = ca7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ca7 ca7Var = this.b;
        switch (b) {
            case 0:
                if (ca7Var.W != -1) {
                    yt7.f(ca7Var.Y.d0.x).j(ca7Var.W);
                    ca7Var.W = -1;
                    break;
                }
                break;
            case 1:
                ca7Var.Y.i();
                break;
            default:
                if (ca7Var.W != -1) {
                    yt7.f(ca7Var.Y.d0.x).j(ca7Var.W);
                    ca7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
