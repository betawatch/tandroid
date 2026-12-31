// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class gf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gf6(rf6 rf6Var, int i, byte b) {
        this.a = b;
        this.b = rf6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                rf6Var.P = false;
                rf6Var.j(i);
                break;
            case 1:
                rf6Var.P = false;
                rf6Var.j(i);
                break;
            case 2:
                rf6Var.Z0(i, null, true, null);
                break;
            default:
                rf6Var.Z0(i, null, true, null);
                break;
        }
    }
}
