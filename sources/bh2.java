// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ai2 b;

    public /* synthetic */ bh2(ai2 ai2Var, byte b) {
        this.a = b;
        this.b = ai2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ai2 ai2Var = this.b;
        switch (b) {
            case 0:
                ai2Var.u0();
                break;
            default:
                ai2Var.getMessagesController().e3(0, ai2Var.N, true);
                break;
        }
    }
}
