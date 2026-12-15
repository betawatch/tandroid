// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp0 b;

    public /* synthetic */ no0(cp0 cp0Var, byte b) {
        this.a = b;
        this.b = cp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cp0 cp0Var = this.b;
        switch (b) {
            case 0:
                cp0Var.a(null);
                break;
            default:
                bm.f3(new no0(cp0Var, (byte) 0));
                break;
        }
    }
}
