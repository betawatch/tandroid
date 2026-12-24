// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk7 b;

    public /* synthetic */ pj7(fk7 fk7Var, byte b) {
        this.a = b;
        this.b = fk7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        fk7 fk7Var = this.b;
        switch (b) {
            case 0:
                fk7Var.l();
                break;
            case 1:
                fk7Var.getClass();
                x8b.f(false);
                x8b x8bVar = fk7Var.l0;
                if (x8bVar != null) {
                    x8bVar.b(fk7Var.I);
                }
                cn.g3(new pj7(fk7Var, b2));
                break;
            case 2:
                x8b.f(false);
                x8b x8bVar2 = fk7Var.l0;
                if (x8bVar2 != null) {
                    x8bVar2.b(fk7Var.I);
                }
                cn.g3(new pj7(fk7Var, (byte) 3));
                break;
            default:
                fk7Var.k();
                break;
        }
    }
}
