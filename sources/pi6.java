// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ sl6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pi6(sl6 sl6Var, int i, boolean z, boolean z2) {
        this.b = sl6Var;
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
        sl6 sl6Var = this.b;
        switch (b) {
            case 0:
                sl6Var.L1(z3, z2, z);
                break;
            default:
                boolean z4 = sl6Var.K;
                sl6Var.K = z3;
                sl6Var.L1(z2, z, true);
                sl6Var.K = z4;
                break;
        }
    }

    public /* synthetic */ pi6(sl6 sl6Var, boolean z, boolean z2, boolean z3) {
        this.b = sl6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
