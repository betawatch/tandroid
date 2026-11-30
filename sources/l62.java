// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h72 b;
    public final /* synthetic */ int c;

    public /* synthetic */ l62(h72 h72Var, int i, byte b) {
        this.a = b;
        this.b = h72Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        h72 h72Var = this.b;
        switch (b) {
            case 0:
                h72Var.h0(i, null);
                break;
            case 1:
                h72Var.d0(i);
                break;
            default:
                h72Var.h0(i, null);
                break;
        }
    }
}
