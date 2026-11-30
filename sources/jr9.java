// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class jr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ us8 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ jr9(us8 us8Var, Exception exc, byte b) {
        this.a = b;
        this.b = us8Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        us8 us8Var = this.b;
        switch (b) {
            case 0:
                ((tr9) us8Var.b).h(exc);
                break;
            default:
                tr9 tr9Var = (tr9) us8Var.b;
                tr9Var.m.a("recording segment interrupted in state=".concat(ck9.A(tr9Var.b0)), exc);
                int i = tr9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        tr9Var.E = true;
                        break;
                    }
                } else {
                    tr9Var.q();
                    break;
                }
                break;
        }
    }
}
