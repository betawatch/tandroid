// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class pj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj4 b;
    public final /* synthetic */ vj4 c;

    public /* synthetic */ pj4(wj4 wj4Var, vj4 vj4Var, byte b) {
        this.a = b;
        this.b = wj4Var;
        this.c = vj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vj4 vj4Var = this.c;
        wj4 wj4Var = this.b;
        switch (b) {
            case 0:
                wj4Var.k(vj4Var, null);
                vj4Var.f.freeResources();
                break;
            default:
                vj4Var.l = null;
                wj4Var.I0.remove(vj4Var);
                vj4Var.k = true;
                break;
        }
    }
}
