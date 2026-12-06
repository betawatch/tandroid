// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ im6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fj6(im6 im6Var, int i, boolean z, boolean z2) {
        this.b = im6Var;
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
        im6 im6Var = this.b;
        switch (b) {
            case 0:
                im6Var.L1(z3, z2, z);
                break;
            default:
                boolean z4 = im6Var.K;
                im6Var.K = z3;
                im6Var.L1(z2, z, true);
                im6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ fj6(im6 im6Var, boolean z, boolean z2, boolean z3) {
        this.b = im6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
