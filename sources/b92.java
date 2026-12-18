// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y92 b;
    public final /* synthetic */ int c;

    public /* synthetic */ b92(y92 y92Var, int i, byte b) {
        this.a = b;
        this.b = y92Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        y92 y92Var = this.b;
        switch (b) {
            case 0:
                y92Var.v0(i, null);
                break;
            case 1:
                y92Var.r0(i);
                break;
            default:
                y92Var.v0(i, null);
                break;
        }
    }
}
