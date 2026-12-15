// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k35 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ i35(k35 k35Var, boolean z, byte b) {
        this.a = b;
        this.b = k35Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        k35 k35Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    k35Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    k35Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
