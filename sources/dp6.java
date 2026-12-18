// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ dp6(jp6 jp6Var, Integer num, byte b) {
        this.a = b;
        this.b = jp6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                if (!jp6Var.b.isEmpty()) {
                    cm.f3(new dp6(jp6Var, num, b2));
                    break;
                }
                break;
            default:
                jp6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
