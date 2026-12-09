// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ll8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pl8 b;

    public /* synthetic */ ll8(pl8 pl8Var, byte b) {
        this.a = b;
        this.b = pl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pl8 pl8Var = this.b;
        switch (b) {
            case 0:
                pl8Var.d();
                break;
            default:
                pl8Var.f();
                break;
        }
    }
}
