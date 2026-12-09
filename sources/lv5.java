// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lv5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov5 b;

    public /* synthetic */ lv5(ov5 ov5Var, byte b) {
        this.a = b;
        this.b = ov5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ov5 ov5Var = this.b;
        switch (b) {
            case 0:
                e21 e21Var = ov5Var.A;
                if (e21Var != null) {
                    ov5Var.a.g(e21Var);
                    ov5Var.A = null;
                    break;
                }
                break;
            default:
                ov5Var.a(null, true, null);
                break;
        }
    }
}
