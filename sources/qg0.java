// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t35 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qg0(t35 t35Var, Object obj, byte b) {
        this.a = b;
        this.b = t35Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        t35 t35Var = this.b;
        switch (b) {
            case 0:
                if (t35Var.a == 0) {
                    t35Var.t(obj);
                    break;
                }
                break;
            default:
                int i = t35Var.a - 1;
                t35Var.a = i;
                if (i == 0) {
                    t35Var.t(obj);
                    break;
                }
                break;
        }
    }
}
