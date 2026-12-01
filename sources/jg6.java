// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class jg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ jg6(pg6 pg6Var, Integer num, byte b) {
        this.a = b;
        this.b = pg6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                if (!pg6Var.b.isEmpty()) {
                    gl.d3(new jg6(pg6Var, num, b2));
                    break;
                }
                break;
            default:
                pg6Var.getNotificationCenter().k(77, num);
                break;
        }
    }
}
