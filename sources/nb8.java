// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic8 b;
    public final /* synthetic */ d6a c;

    public /* synthetic */ nb8(ic8 ic8Var, d6a d6aVar, byte b) {
        this.a = b;
        this.b = ic8Var;
        this.c = d6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d6a d6aVar = this.c;
        ic8 ic8Var = this.b;
        switch (b) {
            case 0:
                ic8Var.x0(d6aVar, true);
                break;
            default:
                ic8Var.v0(d6aVar);
                break;
        }
    }
}
