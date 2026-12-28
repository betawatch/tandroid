// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mq9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ lp9(mq9 mq9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = mq9Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.d2(this.c, this.d);
                break;
            default:
                this.b.p4(this.c, this.d);
                break;
        }
    }
}
