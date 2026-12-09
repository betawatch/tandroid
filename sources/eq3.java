// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mq3 b;

    public /* synthetic */ eq3(mq3 mq3Var, byte b) {
        this.a = b;
        this.b = mq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mq3 mq3Var = this.b;
        switch (b) {
            case 0:
                mq3Var.h = true;
                mq3Var.d(null);
                break;
            case 1:
                mq3Var.d(null);
                break;
            case 2:
                mq3Var.d(null);
                break;
            default:
                mq3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
