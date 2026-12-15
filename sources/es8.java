// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class es8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs8 b;

    public /* synthetic */ es8(hs8 hs8Var, byte b) {
        this.a = b;
        this.b = hs8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hs8 hs8Var = this.b;
        switch (b) {
            case 0:
                hs8Var.a(true);
                break;
            default:
                hs8Var.d();
                break;
        }
    }
}
