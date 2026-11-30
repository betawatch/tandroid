// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm8 b;

    public /* synthetic */ um8(xm8 xm8Var, byte b) {
        this.a = b;
        this.b = xm8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xm8 xm8Var = this.b;
        switch (b) {
            case 0:
                xm8Var.a(true);
                break;
            default:
                xm8Var.d();
                break;
        }
    }
}
