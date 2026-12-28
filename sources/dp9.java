// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mq9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ dp9(mq9 mq9Var, int i, byte b) {
        this.a = b;
        this.b = mq9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mq9 mq9Var = this.b;
        switch (b) {
            case 0:
                mq9Var.n4(i);
                break;
            case 1:
                mq9Var.m4(i);
                break;
            case 2:
                mq9Var.o4(i);
                break;
            default:
                mq9Var.scrollBy(0, i);
                break;
        }
    }
}
