// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class mg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mg7(vv2 vv2Var, int i, byte b) {
        this.a = b;
        this.b = vv2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vv2 vv2Var = this.b;
        switch (b) {
            case 0:
                vv2Var.accept(Integer.valueOf(i));
                break;
            default:
                vv2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
