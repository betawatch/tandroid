// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp0 b;

    public /* synthetic */ mo0(bp0 bp0Var, byte b) {
        this.a = b;
        this.b = bp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bp0 bp0Var = this.b;
        switch (b) {
            case 0:
                bp0Var.a(null);
                break;
            default:
                bm.f3(new mo0(bp0Var, (byte) 0));
                break;
        }
    }
}
