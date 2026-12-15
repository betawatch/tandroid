// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd4 b;

    public /* synthetic */ tc4(fd4 fd4Var, byte b) {
        this.a = b;
        this.b = fd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fd4 fd4Var = this.b;
        switch (b) {
            case 0:
                fd4Var.C();
                break;
            default:
                fd4Var.requestLayout();
                break;
        }
    }
}
