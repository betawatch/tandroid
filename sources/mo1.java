// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g16 b;

    public /* synthetic */ mo1(g16 g16Var, byte b) {
        this.a = b;
        this.b = g16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g16 g16Var = this.b;
        switch (b) {
            case 0:
                g16Var.s();
                break;
            case 1:
                g16Var.s();
                break;
            case 2:
                g16Var.s();
                break;
            case 3:
                z06 z06Var = g16Var.m;
                if (z06Var != null) {
                    bm.x1(z06Var.getContentView());
                    break;
                }
                break;
            case 4:
                z06 z06Var2 = g16Var.m;
                if (z06Var2 != null) {
                    bm.x1(z06Var2.getContentView());
                    break;
                }
                break;
            case 5:
                z06 z06Var3 = g16Var.m;
                if (z06Var3 != null) {
                    bm.x1(z06Var3.getContentView());
                    break;
                }
                break;
            case 6:
                g16Var.s();
                break;
            case 7:
                g16Var.s();
                break;
            default:
                g16Var.v();
                break;
        }
    }
}
