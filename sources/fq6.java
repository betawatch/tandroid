// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ fq6(lq6 lq6Var, Integer num, byte b) {
        this.a = b;
        this.b = lq6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                if (!lq6Var.b.isEmpty()) {
                    an.h3(new fq6(lq6Var, num, b2));
                    break;
                }
                break;
            default:
                lq6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
