// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g10 b;

    public /* synthetic */ pr1(g10 g10Var, byte b) {
        this.a = b;
        this.b = g10Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g10 g10Var = this.b;
        switch (b) {
            case 0:
                cn.I3(g10Var);
                break;
            default:
                yx8 yx8Var = (yx8) g10Var.j2;
                eg2 eg2Var = yx8Var.n;
                if (eg2Var != null && eg2Var.getDelegate() != null) {
                    yx8Var.n.getDelegate().h1(yx8Var.n, false);
                    break;
                }
                break;
        }
    }
}
