// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class pd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd4 b;
    public final /* synthetic */ vd4 c;

    public /* synthetic */ pd4(wd4 wd4Var, vd4 vd4Var, byte b) {
        this.a = b;
        this.b = wd4Var;
        this.c = vd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vd4 vd4Var = this.c;
        wd4 wd4Var = this.b;
        switch (b) {
            case 0:
                wd4Var.n(vd4Var, null);
                vd4Var.f.freeResources();
                break;
            default:
                vd4Var.m = null;
                wd4Var.E0.remove(vd4Var);
                vd4Var.l = true;
                break;
        }
    }
}
