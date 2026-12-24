// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class px9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx9 b;

    public /* synthetic */ px9(rx9 rx9Var, byte b) {
        this.a = b;
        this.b = rx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rx9 rx9Var = this.b;
        switch (b) {
            case 0:
                rx9Var.g(false);
                break;
            default:
                xw7.f(rx9Var.c).k(xw7.m5, new Object[0]);
                break;
        }
    }
}
