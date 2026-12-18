// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u25 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tf0(u25 u25Var, Object obj, byte b) {
        this.a = b;
        this.b = u25Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        u25 u25Var = this.b;
        switch (b) {
            case 0:
                if (u25Var.a == 0) {
                    u25Var.t(obj);
                    break;
                }
                break;
            default:
                int i = u25Var.a - 1;
                u25Var.a = i;
                if (i == 0) {
                    u25Var.t(obj);
                    break;
                }
                break;
        }
    }
}
