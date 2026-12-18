// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ zw1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cr1(int i, zw1 zw1Var, boolean z) {
        this.b = i;
        this.c = zw1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        zw1 zw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                zw1Var.od(b2, z);
                break;
            default:
                if (b2 != 2) {
                    zw1Var.na();
                    zw1Var.Jc();
                }
                ws2.f(d51.b0(zw1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cr1(zw1 zw1Var, boolean z, int i) {
        this.c = zw1Var;
        this.d = z;
        this.b = i;
    }
}
