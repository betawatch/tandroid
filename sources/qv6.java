// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class qv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sv6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qv6(sv6 sv6Var, int i, byte b) {
        this.a = b;
        this.b = sv6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        sv6 sv6Var = this.b;
        switch (b) {
            case 0:
                try {
                    sv6Var.b.o(i);
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                try {
                    sv6Var.b.o(i);
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    sv6Var.b.o(i);
                    break;
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    return;
                }
            default:
                try {
                    sv6Var.b.o(i);
                    break;
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
        }
    }
}
