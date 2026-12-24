// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class kk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ kk6(qk6 qk6Var, Integer num, byte b) {
        this.a = b;
        this.b = qk6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        qk6 qk6Var = this.b;
        switch (b) {
            case 0:
                if (!qk6Var.b.isEmpty()) {
                    bm.g3(new kk6(qk6Var, num, b2));
                    break;
                }
                break;
            default:
                qk6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
