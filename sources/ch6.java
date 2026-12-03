// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ch6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ ch6(ih6 ih6Var, Integer num, byte b) {
        this.a = b;
        this.b = ih6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                if (!ih6Var.b.isEmpty()) {
                    ol.d3(new ch6(ih6Var, num, b2));
                    break;
                }
                break;
            default:
                ih6Var.getNotificationCenter().k(77, num);
                break;
        }
    }
}
