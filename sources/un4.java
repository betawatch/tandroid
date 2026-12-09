// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class un4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn4 b;
    public final /* synthetic */ xx9 c;

    public /* synthetic */ un4(zn4 zn4Var, xx9 xx9Var, byte b) {
        this.a = b;
        this.b = zn4Var;
        this.c = xx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xx9 xx9Var = this.c;
        zn4 zn4Var = this.b;
        zn4Var.getClass();
        switch (b) {
            case 0:
                bm.g3(new un4(zn4Var, xx9Var, (byte) 1), 320L);
                break;
            default:
                xx9Var.a(new gm3(zn4Var, (byte) 9));
                break;
        }
    }
}
