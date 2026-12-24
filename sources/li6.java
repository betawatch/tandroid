// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class li6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ li6(wi6 wi6Var, int i, byte b) {
        this.a = b;
        this.b = wi6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wi6 wi6Var = this.b;
        switch (b) {
            case 0:
                wi6Var.P = false;
                wi6Var.j(i);
                break;
            case 1:
                wi6Var.P = false;
                wi6Var.j(i);
                break;
            case 2:
                wi6Var.Z0(i, null, true, null);
                break;
            default:
                wi6Var.Z0(i, null, true, null);
                break;
        }
    }
}
