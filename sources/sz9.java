// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sz9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k59 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ sz9(k59 k59Var, Exception exc, byte b) {
        this.a = b;
        this.b = k59Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        k59 k59Var = this.b;
        switch (b) {
            case 0:
                ((c0a) k59Var.b).h(exc);
                break;
            default:
                c0a c0aVar = (c0a) k59Var.b;
                c0aVar.m.a("recording segment interrupted in state=".concat(nu9.A(c0aVar.b0)), exc);
                int i = c0aVar.b0;
                if (i != 3) {
                    if (i == 2) {
                        c0aVar.E = true;
                        break;
                    }
                } else {
                    c0aVar.q();
                    break;
                }
                break;
        }
    }
}
