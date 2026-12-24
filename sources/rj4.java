// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class rj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yj4 b;
    public final /* synthetic */ xj4 c;

    public /* synthetic */ rj4(yj4 yj4Var, xj4 xj4Var, byte b) {
        this.a = b;
        this.b = yj4Var;
        this.c = xj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xj4 xj4Var = this.c;
        yj4 yj4Var = this.b;
        switch (b) {
            case 0:
                yj4Var.k(xj4Var, null);
                xj4Var.f.freeResources();
                break;
            default:
                xj4Var.l = null;
                yj4Var.I0.remove(xj4Var);
                xj4Var.k = true;
                break;
        }
    }
}
