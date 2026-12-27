// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class n5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qr8 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ n5a(qr8 qr8Var, Exception exc, byte b) {
        this.a = b;
        this.b = qr8Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        qr8 qr8Var = this.b;
        switch (b) {
            case 0:
                y5a y5aVar = (y5a) qr8Var.b;
                a4a a4aVar = y5aVar.o;
                int i = y5aVar.l0;
                if (i != 3) {
                    if (i == 2 && y5aVar.N > 0) {
                        a4aVar.a("resumed segment failed to start", exc);
                        y5aVar.i0 = true;
                        y5aVar.I = false;
                        y5aVar.F(4);
                        boolean b0 = y5aVar.l.b0();
                        y5aVar.J = b0;
                        if (!b0) {
                            y5aVar.f();
                            break;
                        }
                    } else if (i != 4 || !y5aVar.i0) {
                        y5aVar.l(exc);
                        break;
                    } else {
                        a4aVar.a("error while the failed segment stops", exc);
                        break;
                    }
                } else {
                    a4aVar.a("recording segment failed", exc);
                    y5aVar.i0 = true;
                    y5aVar.x();
                    break;
                }
                break;
            default:
                y5a y5aVar2 = (y5a) qr8Var.b;
                y5aVar2.o.a("recording segment interrupted in state=".concat(dd9.B(y5aVar2.l0)), exc);
                int i2 = y5aVar2.l0;
                if (i2 != 3) {
                    if (i2 == 2) {
                        y5aVar2.I = true;
                        break;
                    }
                } else {
                    y5aVar2.x();
                    break;
                }
                break;
        }
    }
}
