// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p52 b;
    public final /* synthetic */ xm5 c;

    public /* synthetic */ h52(p52 p52Var, xm5 xm5Var, byte b) {
        this.a = b;
        this.b = p52Var;
        this.c = xm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xm5 xm5Var = this.c;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((dn2) xm5Var).t();
                } catch (Exception unused) {
                }
                gl.d3(new h52(p52Var, xm5Var, (byte) 1));
                break;
            default:
                p52Var.i0(xm5Var);
                break;
        }
    }
}
