// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo0 b;
    public final /* synthetic */ u69 c;

    public /* synthetic */ e79(uo0 uo0Var, u69 u69Var, byte b) {
        this.a = b;
        this.b = uo0Var;
        this.c = u69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u69 u69Var = this.c;
        uo0 uo0Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new e79(uo0Var, u69Var, (byte) 1));
                break;
            default:
                uo0Var.removeView(u69Var);
                break;
        }
    }
}
