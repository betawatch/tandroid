// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mj9(xk9 xk9Var, int i, byte b) {
        this.a = b;
        this.b = xk9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                xk9Var.h4(i);
                break;
            case 1:
                xk9Var.g4(i);
                break;
            case 2:
                xk9Var.i4(i);
                break;
            default:
                xk9Var.scrollBy(0, i);
                break;
        }
    }
}
