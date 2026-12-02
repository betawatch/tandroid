// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo0 b;
    public final /* synthetic */ w69 c;

    public /* synthetic */ g79(uo0 uo0Var, w69 w69Var, byte b) {
        this.a = b;
        this.b = uo0Var;
        this.c = w69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w69 w69Var = this.c;
        uo0 uo0Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new g79(uo0Var, w69Var, (byte) 1));
                break;
            default:
                uo0Var.removeView(w69Var);
                break;
        }
    }
}
