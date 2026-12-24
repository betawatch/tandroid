// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class j57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z57 b;

    public /* synthetic */ j57(z57 z57Var, byte b) {
        this.a = b;
        this.b = z57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z57 z57Var = this.b;
        switch (b) {
            case 0:
                z57Var.m0(new j57(z57Var, (byte) 1));
                break;
            default:
                z57Var.p0();
                break;
        }
    }
}
