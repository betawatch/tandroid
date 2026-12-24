// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class fi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dw2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fi7(dw2 dw2Var, int i, byte b) {
        this.a = b;
        this.b = dw2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dw2 dw2Var = this.b;
        switch (b) {
            case 0:
                dw2Var.accept(Integer.valueOf(i));
                break;
            default:
                dw2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
