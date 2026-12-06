// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku5 b;

    public /* synthetic */ hu5(ku5 ku5Var, byte b) {
        this.a = b;
        this.b = ku5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ku5 ku5Var = this.b;
        switch (b) {
            case 0:
                z11 z11Var = ku5Var.A;
                if (z11Var != null) {
                    ku5Var.a.g(z11Var);
                    ku5Var.A = null;
                    break;
                }
                break;
            default:
                ku5Var.a(null, true, null);
                break;
        }
    }
}
