// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lx2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qm7(lx2 lx2Var, int i, byte b) {
        this.a = b;
        this.b = lx2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lx2 lx2Var = this.b;
        switch (b) {
            case 0:
                lx2Var.accept(Integer.valueOf(i));
                break;
            default:
                lx2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
