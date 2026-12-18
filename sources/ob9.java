// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ob9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb9 b;

    public /* synthetic */ ob9(sb9 sb9Var, byte b) {
        this.a = b;
        this.b = sb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sb9 sb9Var = this.b;
        switch (b) {
            case 0:
                if (!sb9Var.W && !sb9Var.V) {
                    sb9Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!sb9Var.W && !sb9Var.V) {
                    um0.d(sb9Var.I, sb9Var.h);
                    sb9Var.J.d();
                    hcd hcdVar = sb9Var.r;
                    ob9 ob9Var = new ob9(sb9Var, (byte) 0);
                    bcd bcdVar = hcdVar.H;
                    if (bcdVar == null) {
                        ob9Var.run();
                        break;
                    } else if (bcdVar.b == null) {
                        bcdVar.d = ob9Var;
                        break;
                    } else {
                        ob9Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
