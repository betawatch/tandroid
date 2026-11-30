// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k86 b;

    public /* synthetic */ g86(k86 k86Var, byte b) {
        this.a = b;
        this.b = k86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k86 k86Var = this.b;
        switch (b) {
            case 0:
                k86Var.b();
                break;
            default:
                k86Var.c();
                break;
        }
    }
}
