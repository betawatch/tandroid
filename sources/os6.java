// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class os6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ os6(ys6 ys6Var, int i, byte b) {
        this.a = b;
        this.b = ys6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new os6(ys6Var, i, (byte) 1));
                break;
            case 1:
                ys6Var.y(i);
                break;
            default:
                ys6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
