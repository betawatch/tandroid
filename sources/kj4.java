// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class kj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rj4 b;
    public final /* synthetic */ qj4 c;

    public /* synthetic */ kj4(rj4 rj4Var, qj4 qj4Var, byte b) {
        this.a = b;
        this.b = rj4Var;
        this.c = qj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qj4 qj4Var = this.c;
        rj4 rj4Var = this.b;
        switch (b) {
            case 0:
                rj4Var.k(qj4Var, null);
                qj4Var.f.freeResources();
                break;
            default:
                qj4Var.l = null;
                rj4Var.I0.remove(qj4Var);
                qj4Var.k = true;
                break;
        }
    }
}
