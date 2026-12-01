// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm8 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ tt9(xm8 xm8Var, Exception exc, byte b) {
        this.a = b;
        this.b = xm8Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        xm8 xm8Var = this.b;
        switch (b) {
            case 0:
                ((du9) xm8Var.b).h(exc);
                break;
            default:
                du9 du9Var = (du9) xm8Var.b;
                du9Var.m.a("recording segment interrupted in state=".concat(nm9.A(du9Var.b0)), exc);
                int i = du9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        du9Var.E = true;
                        break;
                    }
                } else {
                    du9Var.q();
                    break;
                }
                break;
        }
    }
}
