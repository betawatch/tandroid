// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ tl6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qi6(tl6 tl6Var, int i, boolean z, boolean z2) {
        this.b = tl6Var;
        this.c = i;
        this.d = z;
        this.e = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        boolean z2 = this.d;
        boolean z3 = this.c;
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                tl6Var.L1(z3, z2, z);
                break;
            default:
                boolean z4 = tl6Var.K;
                tl6Var.K = z3;
                tl6Var.L1(z2, z, true);
                tl6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ qi6(tl6 tl6Var, boolean z, boolean z2, boolean z3) {
        this.b = tl6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
