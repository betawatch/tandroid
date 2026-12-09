// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mv5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov5 b;
    public final /* synthetic */ e98 c;

    public /* synthetic */ mv5(ov5 ov5Var, e98 e98Var, byte b) {
        this.a = b;
        this.b = ov5Var;
        this.c = e98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e98 e98Var = this.c;
        ov5 ov5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new mv5(ov5Var, e98Var, (byte) 1));
                break;
            default:
                ov5Var.i = e98Var.a;
                break;
        }
    }
}
