// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ng1 implements oyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k85 b;

    public /* synthetic */ ng1(k85 k85Var, byte b) {
        this.a = b;
        this.b = k85Var;
    }

    @Override // oyc
    public final void run() {
        byte b = this.a;
        k85 k85Var = this.b;
        switch (b) {
            case 0:
                k85Var.flush();
                break;
            default:
                k85Var.b();
                break;
        }
    }
}
