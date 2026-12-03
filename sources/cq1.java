// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ cw1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cq1(int i, cw1 cw1Var, boolean z) {
        this.b = i;
        this.c = cw1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        cw1 cw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                cw1Var.gd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    cw1Var.ja();
                    cw1Var.Cc();
                }
                xq2.f(c41.b0(cw1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cq1(cw1 cw1Var, boolean z, int i) {
        this.c = cw1Var;
        this.d = z;
        this.b = i;
    }
}
