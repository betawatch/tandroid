// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g72 b;
    public final /* synthetic */ int c;

    public /* synthetic */ k62(g72 g72Var, int i, byte b) {
        this.a = b;
        this.b = g72Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        g72 g72Var = this.b;
        switch (b) {
            case 0:
                g72Var.g0(i, null);
                break;
            case 1:
                g72Var.c0(i);
                break;
            default:
                g72Var.g0(i, null);
                break;
        }
    }
}
