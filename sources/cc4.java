// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc4 b;
    public final /* synthetic */ ic4 c;

    public /* synthetic */ cc4(jc4 jc4Var, ic4 ic4Var, byte b) {
        this.a = b;
        this.b = jc4Var;
        this.c = ic4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ic4 ic4Var = this.c;
        jc4 jc4Var = this.b;
        switch (b) {
            case 0:
                jc4Var.k(ic4Var, null);
                ic4Var.f.freeResources();
                break;
            default:
                ic4Var.l = null;
                jc4Var.H0.remove(ic4Var);
                ic4Var.k = true;
                break;
        }
    }
}
