// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class a41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g31 b;

    public /* synthetic */ a41(g31 g31Var, byte b) {
        this.a = b;
        this.b = g31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g31 g31Var = this.b;
        switch (b) {
            case 0:
                g31Var.performHapticFeedback(3, 2);
                break;
            default:
                g31Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
