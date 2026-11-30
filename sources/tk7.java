// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl7 b;

    public /* synthetic */ tk7(bl7 bl7Var, byte b) {
        this.a = b;
        this.b = bl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bl7 bl7Var = this.b;
        switch (b) {
            case 0:
                bl7Var.dismiss();
                break;
            case 1:
                bl7Var.c1(true, false);
                break;
            default:
                bl7Var.c1(true, false);
                break;
        }
    }
}
