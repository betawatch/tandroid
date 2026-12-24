// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g10 b;

    public /* synthetic */ lja(g10 g10Var, byte b) {
        this.a = b;
        this.b = g10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g10 g10Var = this.b;
        switch (b) {
            case 0:
                cn.I3(((pia) g10Var.j2).h);
                break;
            default:
                g10Var.requestFocus();
                break;
        }
    }
}
