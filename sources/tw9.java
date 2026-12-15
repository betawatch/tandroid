// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ww9 b;

    public /* synthetic */ tw9(ww9 ww9Var, byte b) {
        this.a = b;
        this.b = ww9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ww9 ww9Var = this.b;
        switch (b) {
            case 0:
                if (ww9Var.W != 0) {
                    ww9Var.V = true;
                    break;
                }
                break;
            default:
                ww9Var.c();
                break;
        }
    }
}
