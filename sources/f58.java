// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i58 b;

    public /* synthetic */ f58(i58 i58Var, byte b) {
        this.a = b;
        this.b = i58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i58 i58Var = this.b;
        switch (b) {
            case 0:
                i58Var.c = null;
                tm4 tm4Var = i58Var.a;
                if (tm4Var != null) {
                    tm4Var.O();
                    break;
                }
                break;
            default:
                i58Var.b();
                break;
        }
    }
}
