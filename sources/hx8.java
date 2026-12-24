// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx8 b;

    public /* synthetic */ hx8(mx8 mx8Var, byte b) {
        this.a = b;
        this.b = mx8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mx8 mx8Var = this.b;
        switch (b) {
            case 0:
                nm2 nm2Var = mx8Var.h;
                if (nm2Var != null) {
                    nm2Var.close();
                    break;
                }
                break;
            default:
                mx8Var.a();
                break;
        }
    }
}
