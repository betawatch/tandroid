// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ bw1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bq1(int i, bw1 bw1Var, boolean z) {
        this.b = i;
        this.c = bw1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        bw1 bw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                bw1Var.gd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    bw1Var.ja();
                    bw1Var.Dc();
                }
                wq2.f(b41.b0(bw1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bq1(bw1 bw1Var, boolean z, int i) {
        this.c = bw1Var;
        this.d = z;
        this.b = i;
    }
}
