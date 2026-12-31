// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                    pm.h3(new ch6(ih6Var, num, b2));
                    break;
                }
                break;
            default:
                ih6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
