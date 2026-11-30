// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class gr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tr9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ gr9(tr9 tr9Var, Exception exc, byte b) {
        this.a = b;
        this.b = tr9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        tr9 tr9Var = this.b;
        switch (b) {
            case 0:
                tr9Var.h(exc);
                break;
            case 1:
                tr9Var.h(exc);
                break;
            case 2:
                tr9Var.h(exc);
                break;
            default:
                tr9Var.h(exc);
                break;
        }
    }
}
