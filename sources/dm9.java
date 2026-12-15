// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hm9 b;

    public /* synthetic */ dm9(hm9 hm9Var, byte b) {
        this.a = b;
        this.b = hm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hm9 hm9Var = this.b;
        switch (b) {
            case 0:
                hm9Var.T0();
                break;
            default:
                hm9Var.d2.O(true);
                bm.g3(new dm9(hm9Var, (byte) 0), 150L);
                break;
        }
    }
}
