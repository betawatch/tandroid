// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class dh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ dh6(jh6 jh6Var, Integer num, byte b) {
        this.a = b;
        this.b = jh6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                if (!jh6Var.b.isEmpty()) {
                    ol.d3(new dh6(jh6Var, num, b2));
                    break;
                }
                break;
            default:
                jh6Var.getNotificationCenter().k(77, num);
                break;
        }
    }
}
