// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
