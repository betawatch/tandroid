// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj4 b;

    public /* synthetic */ pi4(nj4 nj4Var, byte b) {
        this.a = b;
        this.b = nj4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nj4 nj4Var = this.b;
        switch (b) {
            case 0:
                nj4Var.q0();
                break;
            default:
                nj4Var.p0();
                break;
        }
    }
}
