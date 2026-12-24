// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class lh1 implements z0d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t95 b;

    public /* synthetic */ lh1(t95 t95Var, byte b) {
        this.a = b;
        this.b = t95Var;
    }

    @Override // z0d
    public final void run() {
        byte b = this.a;
        t95 t95Var = this.b;
        switch (b) {
            case 0:
                t95Var.flush();
                break;
            default:
                t95Var.b();
                break;
        }
    }
}
