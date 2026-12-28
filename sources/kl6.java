// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ po6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kl6(po6 po6Var, int i, boolean z, boolean z2) {
        this.b = po6Var;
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
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                po6Var.c2(z3, z2, z);
                break;
            default:
                boolean z4 = po6Var.N;
                po6Var.N = z3;
                po6Var.c2(z2, z, true);
                po6Var.N = z4;
                break;
        }
    }

    public /* synthetic */ kl6(po6 po6Var, boolean z, boolean z2, boolean z3) {
        this.b = po6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
