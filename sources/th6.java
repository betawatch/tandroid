// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class th6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ th6(zh6 zh6Var, Integer num, byte b) {
        this.a = b;
        this.b = zh6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        zh6 zh6Var = this.b;
        switch (b) {
            case 0:
                if (!zh6Var.b.isEmpty()) {
                    ul.e3(new th6(zh6Var, num, b2));
                    break;
                }
                break;
            default:
                zh6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
