// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dq1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ zv1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dq1(int i, zv1 zv1Var, boolean z) {
        this.b = i;
        this.c = zv1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        zv1 zv1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                zv1Var.ld(b2, z);
                break;
            default:
                if (b2 != 2) {
                    zv1Var.ia();
                    zv1Var.Gc();
                }
                pr2.f(j41.b0(zv1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dq1(zv1 zv1Var, boolean z, int i) {
        this.c = zv1Var;
        this.d = z;
        this.b = i;
    }
}
