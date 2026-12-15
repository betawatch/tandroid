// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class tj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ tj6(zj6 zj6Var, Integer num, byte b) {
        this.a = b;
        this.b = zj6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        zj6 zj6Var = this.b;
        switch (b) {
            case 0:
                if (!zj6Var.b.isEmpty()) {
                    bm.f3(new tj6(zj6Var, num, b2));
                    break;
                }
                break;
            default:
                zj6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
