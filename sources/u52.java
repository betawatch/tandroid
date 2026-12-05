// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;
    public final /* synthetic */ ao5 c;

    public /* synthetic */ u52(c62 c62Var, ao5 ao5Var, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = ao5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ao5 ao5Var = this.c;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((rn2) ao5Var).v();
                } catch (Exception unused) {
                }
                pl.e3(new u52(c62Var, ao5Var, (byte) 1));
                break;
            default:
                c62Var.i0(ao5Var);
                break;
        }
    }
}
