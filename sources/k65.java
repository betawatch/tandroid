// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t65 b;

    public /* synthetic */ k65(t65 t65Var, byte b) {
        this.a = b;
        this.b = t65Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t65 t65Var = this.b;
        switch (b) {
            case 0:
                t65Var.n.setVisibility(8);
                break;
            case 1:
                if (!t65Var.B) {
                    t65Var.o.setVisibility(8);
                    break;
                }
                break;
            case 2:
                t65Var.b.presentFragment(new djb());
                break;
            case 3:
                t65Var.b.presentFragment(new d2c());
                break;
            case 4:
                if (!t65Var.A) {
                    t65Var.i.setVisibility(8);
                }
                t65Var.f.a.J0();
                break;
            default:
                t65Var.f();
                break;
        }
    }
}
