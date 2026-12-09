// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc4 b;

    public /* synthetic */ dc4(qc4 qc4Var, byte b) {
        this.a = b;
        this.b = qc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qc4 qc4Var = this.b;
        switch (b) {
            case 0:
                qc4Var.C();
                break;
            default:
                qc4Var.requestLayout();
                break;
        }
    }
}
