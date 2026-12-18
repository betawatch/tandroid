// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ on6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ dn6(on6 on6Var, int i, byte b) {
        this.a = b;
        this.b = on6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        on6 on6Var = this.b;
        switch (b) {
            case 0:
                on6Var.P = false;
                on6Var.j(i);
                break;
            case 1:
                on6Var.P = false;
                on6Var.j(i);
                break;
            case 2:
                on6Var.Z0(i, null, true, null);
                break;
            default:
                on6Var.Z0(i, null, true, null);
                break;
        }
    }
}
