// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ub8 b;

    public /* synthetic */ jb8(ub8 ub8Var, byte b) {
        this.a = b;
        this.b = ub8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ub8 ub8Var = this.b;
        switch (b) {
            case 0:
                if (ub8Var.H) {
                    ub8Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                ub8Var.h();
                break;
            default:
                int i = ub8.r0;
                ub8Var.h();
                break;
        }
    }
}
