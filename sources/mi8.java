// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mi8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oi8 b;

    public /* synthetic */ mi8(oi8 oi8Var, byte b) {
        this.a = b;
        this.b = oi8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oi8 oi8Var = this.b;
        switch (b) {
            case 0:
                oi8Var.d.a(false);
                break;
            default:
                Runnable runnable = oi8Var.I;
                oi8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = oi8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
