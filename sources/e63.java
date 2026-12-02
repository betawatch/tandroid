// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k63 b;

    public /* synthetic */ e63(k63 k63Var, byte b) {
        this.a = b;
        this.b = k63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k63 k63Var = this.b;
        switch (b) {
            case 0:
                k63Var.a.invalidate();
                break;
            default:
                rt rtVar = k63Var.c;
                if (rtVar.getParent() != null) {
                    if (k63Var.d) {
                        gl.C2(rtVar);
                    } else {
                        try {
                            k63Var.b.removeView(rtVar);
                        } catch (Exception unused) {
                        }
                    }
                    bj8 bj8Var = k63Var.q;
                    if (bj8Var != null) {
                        bj8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
