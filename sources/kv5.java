// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv5 b;

    public /* synthetic */ kv5(nv5 nv5Var, byte b) {
        this.a = b;
        this.b = nv5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nv5 nv5Var = this.b;
        switch (b) {
            case 0:
                e21 e21Var = nv5Var.A;
                if (e21Var != null) {
                    nv5Var.a.g(e21Var);
                    nv5Var.A = null;
                    break;
                }
                break;
            default:
                nv5Var.a(null, true, null);
                break;
        }
    }
}
