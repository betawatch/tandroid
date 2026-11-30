// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq7 b;

    public /* synthetic */ cq7(lq7 lq7Var, byte b) {
        this.a = b;
        this.b = lq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lq7 lq7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                lq7Var.c();
                break;
            case 1:
                lq7Var.getClass();
                lq7Var.i = new cq7(lq7Var, (byte) 2);
                break;
            default:
                lq7Var.o();
                break;
        }
    }
}
