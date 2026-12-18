// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pf9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ g5a(pf9 pf9Var, Exception exc, byte b) {
        this.a = b;
        this.b = pf9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        pf9 pf9Var = this.b;
        switch (b) {
            case 0:
                ((r5a) pf9Var.b).k(exc);
                break;
            default:
                r5a r5aVar = (r5a) pf9Var.b;
                r5aVar.o.a("recording segment interrupted in state=".concat(le9.B(r5aVar.k0)), exc);
                int i = r5aVar.k0;
                if (i != 3) {
                    if (i == 2) {
                        r5aVar.I = true;
                        break;
                    }
                } else {
                    r5aVar.w();
                    break;
                }
                break;
        }
    }
}
