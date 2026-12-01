// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p52 b;
    public final /* synthetic */ ym5 c;

    public /* synthetic */ h52(p52 p52Var, ym5 ym5Var, byte b) {
        this.a = b;
        this.b = p52Var;
        this.c = ym5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ym5 ym5Var = this.c;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((dn2) ym5Var).t();
                } catch (Exception unused) {
                }
                gl.d3(new h52(p52Var, ym5Var, (byte) 1));
                break;
            default:
                p52Var.i0(ym5Var);
                break;
        }
    }
}
