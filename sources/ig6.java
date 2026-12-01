// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class ig6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ ig6(og6 og6Var, Integer num, byte b) {
        this.a = b;
        this.b = og6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        og6 og6Var = this.b;
        switch (b) {
            case 0:
                if (!og6Var.b.isEmpty()) {
                    gl.d3(new ig6(og6Var, num, b2));
                    break;
                }
                break;
            default:
                og6Var.getNotificationCenter().k(77, num);
                break;
        }
    }
}
