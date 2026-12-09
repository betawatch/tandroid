// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ il9 b;

    public /* synthetic */ fl9(il9 il9Var, byte b) {
        this.a = b;
        this.b = il9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        il9 il9Var = this.b;
        switch (b) {
            case 0:
                il9Var.T0();
                break;
            default:
                il9Var.Z1.O(true);
                bm.g3(new fl9(il9Var, (byte) 0), 150L);
                break;
        }
    }
}
