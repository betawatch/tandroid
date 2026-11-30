// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg4 b;

    public /* synthetic */ ig4(kg4 kg4Var, byte b) {
        this.a = b;
        this.b = kg4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kg4 kg4Var = this.b;
        switch (b) {
            case 0:
                kg4Var.d();
                break;
            case 1:
                kg4Var.a();
                break;
            default:
                kg4Var.b(kg4Var.E);
                break;
        }
    }
}
