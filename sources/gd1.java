// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ gd1(hd1 hd1Var, boolean z, byte b) {
        this.a = b;
        this.b = hd1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        hd1 hd1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    hd1Var.V0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    hd1Var.Z0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
