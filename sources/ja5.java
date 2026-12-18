// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ja5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k44 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ja5(k44 k44Var, int i, byte b) {
        this.a = b;
        this.b = k44Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        k44 k44Var = this.b;
        switch (b) {
            case 0:
                h87 h87Var = ((la5) ((re3) k44Var.f).d).d;
                if (h87Var != null) {
                    h87Var.j(i);
                    break;
                }
                break;
            default:
                h87 h87Var2 = ((la5) ((re3) k44Var.f).d).d;
                if (h87Var2 != null) {
                    h87Var2.k(i);
                    break;
                }
                break;
        }
    }
}
