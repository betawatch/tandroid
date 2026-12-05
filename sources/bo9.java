// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dp9 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ bo9(dp9 dp9Var, int i, int i2, byte b) {
        this.a = b;
        this.b = dp9Var;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.a2(this.c, this.d);
                break;
            default:
                this.b.m4(this.c, this.d);
                break;
        }
    }
}
