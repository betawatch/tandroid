// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class mq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ mq6(sq6 sq6Var, Integer num, byte b) {
        this.a = b;
        this.b = sq6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        sq6 sq6Var = this.b;
        switch (b) {
            case 0:
                if (!sq6Var.b.isEmpty()) {
                    cn.g3(new mq6(sq6Var, num, b2));
                    break;
                }
                break;
            default:
                sq6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
