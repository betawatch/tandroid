// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vz7 b;

    public /* synthetic */ pz7(vz7 vz7Var, byte b) {
        this.a = b;
        this.b = vz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vz7 vz7Var = this.b;
        switch (b) {
            case 0:
                cn.x1(vz7Var.k1);
                break;
            default:
                cn.I3(vz7Var.l1.getEditText());
                break;
        }
    }
}
