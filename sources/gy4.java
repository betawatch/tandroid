// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jy4 b;

    public /* synthetic */ gy4(jy4 jy4Var, byte b) {
        this.a = b;
        this.b = jy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jy4 jy4Var = this.b;
        switch (b) {
            case 0:
                jy4Var.dismiss();
                break;
            default:
                jy4Var.z0();
                break;
        }
    }
}
