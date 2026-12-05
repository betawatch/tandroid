// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class oh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ oh6(uh6 uh6Var, Integer num, byte b) {
        this.a = b;
        this.b = uh6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        uh6 uh6Var = this.b;
        switch (b) {
            case 0:
                if (!uh6Var.b.isEmpty()) {
                    pl.e3(new oh6(uh6Var, num, b2));
                    break;
                }
                break;
            default:
                uh6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
