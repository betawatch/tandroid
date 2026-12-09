// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class r37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i47 b;

    public /* synthetic */ r37(i47 i47Var, byte b) {
        this.a = b;
        this.b = i47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                i47Var.m0(new r37(i47Var, (byte) 1));
                break;
            default:
                i47Var.p0();
                break;
        }
    }
}
