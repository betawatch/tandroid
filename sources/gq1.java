// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gq1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ gw1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gq1(int i, gw1 gw1Var, boolean z) {
        this.b = i;
        this.c = gw1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        gw1 gw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                gw1Var.hd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    gw1Var.ga();
                    gw1Var.Cc();
                }
                rr2.f(m41.b0(gw1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gq1(gw1 gw1Var, boolean z, int i) {
        this.c = gw1Var;
        this.d = z;
        this.b = i;
    }
}
