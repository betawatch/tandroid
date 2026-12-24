// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;
    public final /* synthetic */ uq5 c;

    public /* synthetic */ u52(c62 c62Var, uq5 uq5Var, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = uq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uq5 uq5Var = this.c;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((ko2) uq5Var).w();
                } catch (Exception unused) {
                }
                bm.g3(new u52(c62Var, uq5Var, (byte) 1));
                break;
            default:
                c62Var.i0(uq5Var);
                break;
        }
    }
}
