// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ge6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ ge6(me6 me6Var, Integer num, byte b) {
        this.a = b;
        this.b = me6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        me6 me6Var = this.b;
        switch (b) {
            case 0:
                if (!me6Var.b.isEmpty()) {
                    gl.d3(new ge6(me6Var, num, b2));
                    break;
                }
                break;
            default:
                me6Var.getNotificationCenter().k(77, num);
                break;
        }
    }
}
