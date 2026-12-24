// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty9 b;

    public /* synthetic */ qy9(ty9 ty9Var, byte b) {
        this.a = b;
        this.b = ty9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ty9 ty9Var = this.b;
        switch (b) {
            case 0:
                if (ty9Var.W != 0) {
                    ty9Var.V = true;
                    break;
                }
                break;
            default:
                ty9Var.c();
                break;
        }
    }
}
