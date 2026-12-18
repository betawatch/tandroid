// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ax0 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lz3 b;

    public /* synthetic */ ax0(lz3 lz3Var, byte b) {
        this.a = b;
        this.b = lz3Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        lz3 lz3Var = this.b;
        switch (b) {
            case 0:
                cm.w1(lz3Var);
                cm.g3((Runnable) obj, 80L);
                break;
            default:
                lz3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
