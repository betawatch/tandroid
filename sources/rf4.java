// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg4 b;

    public /* synthetic */ rf4(qg4 qg4Var, byte b) {
        this.a = b;
        this.b = qg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qg4 qg4Var = this.b;
        switch (b) {
            case 0:
                qg4Var.o0();
                break;
            default:
                qg4Var.n0();
                break;
        }
    }
}
