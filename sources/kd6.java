// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ou5 b;
    public final /* synthetic */ td6 c;

    public /* synthetic */ kd6(ou5 ou5Var, td6 td6Var, byte b) {
        this.a = b;
        this.b = ou5Var;
        this.c = td6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        td6 td6Var = this.c;
        ou5 ou5Var = this.b;
        switch (b) {
            case 0:
                ou5Var.run();
                td6Var.a();
                break;
            default:
                ou5Var.run();
                td6Var.a();
                break;
        }
    }
}
