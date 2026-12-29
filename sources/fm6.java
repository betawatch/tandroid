// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ kp6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fm6(kp6 kp6Var, int i, boolean z, boolean z2) {
        this.b = kp6Var;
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
        kp6 kp6Var = this.b;
        switch (b) {
            case 0:
                kp6Var.c2(z3, z2, z);
                break;
            default:
                boolean z4 = kp6Var.N;
                kp6Var.N = z3;
                kp6Var.c2(z2, z, true);
                kp6Var.N = z4;
                break;
        }
    }

    public /* synthetic */ fm6(kp6 kp6Var, boolean z, boolean z2, boolean z3) {
        this.b = kp6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
