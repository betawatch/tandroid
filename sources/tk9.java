// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ em9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tk9(em9 em9Var, int i, byte b) {
        this.a = b;
        this.b = em9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        em9 em9Var = this.b;
        switch (b) {
            case 0:
                em9Var.h4(i);
                break;
            case 1:
                em9Var.g4(i);
                break;
            case 2:
                em9Var.i4(i);
                break;
            default:
                em9Var.scrollBy(0, i);
                break;
        }
    }
}
