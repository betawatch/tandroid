// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kl6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ no6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kl6(no6 no6Var, int i, boolean z, boolean z2) {
        this.b = no6Var;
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
        no6 no6Var = this.b;
        switch (b) {
            case 0:
                no6Var.N1(z3, z2, z);
                break;
            default:
                boolean z4 = no6Var.K;
                no6Var.K = z3;
                no6Var.N1(z2, z, true);
                no6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ kl6(no6 no6Var, boolean z, boolean z2, boolean z3) {
        this.b = no6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
