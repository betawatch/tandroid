// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu8 b;

    public /* synthetic */ uu8(zu8 zu8Var, byte b) {
        this.a = b;
        this.b = zu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zu8 zu8Var = this.b;
        switch (b) {
            case 0:
                cm2 cm2Var = zu8Var.h;
                if (cm2Var != null) {
                    cm2Var.close();
                    break;
                }
                break;
            default:
                zu8Var.a();
                break;
        }
    }
}
