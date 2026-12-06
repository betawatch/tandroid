// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ gw1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fq1(int i, gw1 gw1Var, boolean z) {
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
                gw1Var.id(b2, z);
                break;
            default:
                if (b2 != 2) {
                    gw1Var.ja();
                    gw1Var.Ec();
                }
                br2.f(h41.b0(gw1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fq1(gw1 gw1Var, boolean z, int i) {
        this.c = gw1Var;
        this.d = z;
        this.b = i;
    }
}
