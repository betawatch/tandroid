// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ lf6(rf6 rf6Var, Integer num, byte b) {
        this.a = b;
        this.b = rf6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                if (!rf6Var.b.isEmpty()) {
                    hl.d3(new lf6(rf6Var, num, b2));
                    break;
                }
                break;
            default:
                rf6Var.getNotificationCenter().k(77, num);
                break;
        }
    }
}
