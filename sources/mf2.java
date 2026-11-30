// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lg2 b;

    public /* synthetic */ mf2(lg2 lg2Var, byte b) {
        this.a = b;
        this.b = lg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lg2 lg2Var = this.b;
        switch (b) {
            case 0:
                lg2Var.t0();
                break;
            default:
                lg2Var.getMessagesController().e3(0, lg2Var.N, true);
                break;
        }
    }
}
