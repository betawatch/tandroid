// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ex9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p77 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ ex9(p77 p77Var, Exception exc, byte b) {
        this.a = b;
        this.b = p77Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        p77 p77Var = this.b;
        switch (b) {
            case 0:
                ox9 ox9Var = (ox9) p77Var.b;
                rv9 rv9Var = ox9Var.o;
                int i = ox9Var.l0;
                if (i != 3) {
                    if (i == 2 && ox9Var.N > 0) {
                        rv9Var.a("resumed segment failed to start", exc);
                        ox9Var.i0 = true;
                        ox9Var.I = false;
                        ox9Var.F(4);
                        boolean b0 = ox9Var.l.b0();
                        ox9Var.J = b0;
                        if (!b0) {
                            ox9Var.f();
                            break;
                        }
                    } else if (i != 4 || !ox9Var.i0) {
                        ox9Var.l(exc);
                        break;
                    } else {
                        rv9Var.a("error while the failed segment stops", exc);
                        break;
                    }
                } else {
                    rv9Var.a("recording segment failed", exc);
                    ox9Var.i0 = true;
                    ox9Var.x();
                    break;
                }
                break;
            default:
                ox9 ox9Var2 = (ox9) p77Var.b;
                ox9Var2.o.a("recording segment interrupted in state=".concat(g59.B(ox9Var2.l0)), exc);
                int i2 = ox9Var2.l0;
                if (i2 != 3) {
                    if (i2 == 2) {
                        ox9Var2.I = true;
                        break;
                    }
                } else {
                    ox9Var2.x();
                    break;
                }
                break;
        }
    }
}
