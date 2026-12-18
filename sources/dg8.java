// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg8 implements wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg8 b;

    public /* synthetic */ dg8(hg8 hg8Var, byte b) {
        this.a = b;
        this.b = hg8Var;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        hg8 hg8Var = this.b;
        switch (b) {
            case 0:
                hg8Var.c(true);
                hg8Var.U.V1(null, 0, true);
                break;
            default:
                hg8Var.c(true);
                hg8Var.U.finishFragment();
                break;
        }
    }
}
