// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class u55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p14 b;
    public final /* synthetic */ int c;

    public /* synthetic */ u55(p14 p14Var, int i, byte b) {
        this.a = b;
        this.b = p14Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p14 p14Var = this.b;
        switch (b) {
            case 0:
                n27 n27Var = ((w55) ((lp3) p14Var.f).d).d;
                if (n27Var != null) {
                    n27Var.j(i);
                    break;
                }
                break;
            default:
                n27 n27Var2 = ((w55) ((lp3) p14Var.f).d).d;
                if (n27Var2 != null) {
                    n27Var2.k(i);
                    break;
                }
                break;
        }
    }
}
