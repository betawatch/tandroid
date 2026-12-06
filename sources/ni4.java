// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pi4 b;

    public /* synthetic */ ni4(pi4 pi4Var, byte b) {
        this.a = b;
        this.b = pi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pi4 pi4Var = this.b;
        switch (b) {
            case 0:
                pi4Var.d();
                break;
            case 1:
                pi4Var.a();
                break;
            default:
                pi4Var.b(pi4Var.E);
                break;
        }
    }
}
