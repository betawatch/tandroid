// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class jj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj4 b;
    public final /* synthetic */ pj4 c;

    public /* synthetic */ jj4(qj4 qj4Var, pj4 pj4Var, byte b) {
        this.a = b;
        this.b = qj4Var;
        this.c = pj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pj4 pj4Var = this.c;
        qj4 qj4Var = this.b;
        switch (b) {
            case 0:
                qj4Var.k(pj4Var, null);
                pj4Var.f.freeResources();
                break;
            default:
                pj4Var.l = null;
                qj4Var.I0.remove(pj4Var);
                pj4Var.k = true;
                break;
        }
    }
}
