// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i58 b;
    public final /* synthetic */ oy c;

    public /* synthetic */ g58(i58 i58Var, oy oyVar, byte b) {
        this.a = b;
        this.b = i58Var;
        this.c = oyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oy oyVar = this.c;
        i58 i58Var = this.b;
        switch (b) {
            case 0:
                i58Var.p(oyVar, true);
                break;
            default:
                i58Var.f.f(new g58(i58Var, oyVar, (byte) 0));
                break;
        }
    }
}
