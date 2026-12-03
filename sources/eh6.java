// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class eh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ eh6(kh6 kh6Var, Integer num, byte b) {
        this.a = b;
        this.b = kh6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                if (!kh6Var.b.isEmpty()) {
                    pl.e3(new eh6(kh6Var, num, b2));
                    break;
                }
                break;
            default:
                kh6Var.getNotificationCenter().k(77, num);
                break;
        }
    }
}
