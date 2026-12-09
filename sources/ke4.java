// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ke4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re4 b;
    public final /* synthetic */ qe4 c;

    public /* synthetic */ ke4(re4 re4Var, qe4 qe4Var, byte b) {
        this.a = b;
        this.b = re4Var;
        this.c = qe4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qe4 qe4Var = this.c;
        re4 re4Var = this.b;
        switch (b) {
            case 0:
                re4Var.k(qe4Var, null);
                qe4Var.f.freeResources();
                break;
            default:
                qe4Var.l = null;
                re4Var.H0.remove(qe4Var);
                qe4Var.k = true;
                break;
        }
    }
}
