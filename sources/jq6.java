// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class jq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ jq6(pq6 pq6Var, Integer num, byte b) {
        this.a = b;
        this.b = pq6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        pq6 pq6Var = this.b;
        switch (b) {
            case 0:
                if (!pq6Var.b.isEmpty()) {
                    cn.g3(new jq6(pq6Var, num, b2));
                    break;
                }
                break;
            default:
                pq6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
