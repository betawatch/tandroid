// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wa1 b;

    public /* synthetic */ aa1(wa1 wa1Var, byte b) {
        this.a = b;
        this.b = wa1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wa1 wa1Var = this.b;
        switch (b) {
            case 0:
                wa1Var.m0(false);
                break;
            default:
                wa1Var.d0();
                break;
        }
    }
}
