// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ km8 b;

    public /* synthetic */ gm8(km8 km8Var, byte b) {
        this.a = b;
        this.b = km8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        km8 km8Var = this.b;
        switch (b) {
            case 0:
                km8Var.d();
                break;
            default:
                km8Var.f();
                break;
        }
    }
}
