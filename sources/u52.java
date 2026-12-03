// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;
    public final /* synthetic */ rn5 c;

    public /* synthetic */ u52(c62 c62Var, rn5 rn5Var, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = rn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rn5 rn5Var = this.c;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((rn2) rn5Var).w();
                } catch (Exception unused) {
                }
                ol.d3(new u52(c62Var, rn5Var, (byte) 1));
                break;
            default:
                c62Var.i0(rn5Var);
                break;
        }
    }
}
