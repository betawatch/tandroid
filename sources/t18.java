// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w18 b;

    public /* synthetic */ t18(w18 w18Var, byte b) {
        this.a = b;
        this.b = w18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w18 w18Var = this.b;
        switch (b) {
            case 0:
                w18Var.c = null;
                jc9 jc9Var = w18Var.a;
                if (jc9Var != null) {
                    jc9Var.f0();
                    break;
                }
                break;
            default:
                w18Var.b();
                break;
        }
    }
}
