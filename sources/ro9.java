// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ro9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk8 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ ro9(dk8 dk8Var, Exception exc, byte b) {
        this.a = b;
        this.b = dk8Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        dk8 dk8Var = this.b;
        switch (b) {
            case 0:
                bp9 bp9Var = (bp9) dk8Var.b;
                fn9 fn9Var = bp9Var.o;
                int i = bp9Var.l0;
                if (i != 3) {
                    if (i == 2 && bp9Var.N > 0) {
                        fn9Var.a("resumed segment failed to start", exc);
                        bp9Var.i0 = true;
                        bp9Var.I = false;
                        bp9Var.F(4);
                        boolean b0 = bp9Var.l.b0();
                        bp9Var.J = b0;
                        if (!b0) {
                            bp9Var.f();
                            break;
                        }
                    } else if (i != 4 || !bp9Var.i0) {
                        bp9Var.l(exc);
                        break;
                    } else {
                        fn9Var.a("error while the failed segment stops", exc);
                        break;
                    }
                } else {
                    fn9Var.a("recording segment failed", exc);
                    bp9Var.i0 = true;
                    bp9Var.x();
                    break;
                }
                break;
            default:
                bp9 bp9Var2 = (bp9) dk8Var.b;
                bp9Var2.o.a("recording segment interrupted in state=".concat(s98.A(bp9Var2.l0)), exc);
                int i2 = bp9Var2.l0;
                if (i2 != 3) {
                    if (i2 == 2) {
                        bp9Var2.I = true;
                        break;
                    }
                } else {
                    bp9Var2.x();
                    break;
                }
                break;
        }
    }
}
