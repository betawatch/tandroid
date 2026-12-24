// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn3 b;

    public /* synthetic */ bn3(fn3 fn3Var, byte b) {
        this.a = b;
        this.b = fn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fn3 fn3Var = this.b;
        switch (b) {
            case 0:
                fn3Var.X(false);
                break;
            default:
                fn3Var.O(true);
                break;
        }
    }
}
