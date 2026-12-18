// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a92 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y92 b;
    public final /* synthetic */ int c;

    public /* synthetic */ a92(y92 y92Var, int i, byte b) {
        this.a = b;
        this.b = y92Var;
        this.c = i;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        y92 y92Var = this.b;
        switch (b) {
            case 0:
                y92Var.v0(i, (nw8) obj);
                break;
            default:
                y92Var.v0(i, new sw8((String) obj));
                break;
        }
    }
}
