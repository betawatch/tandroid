// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi6 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ tl6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oi6(tl6 tl6Var, int i, boolean z, boolean z2) {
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
                tl6Var.c2(z3, z2, z);
                break;
            default:
                boolean z4 = tl6Var.N;
                tl6Var.N = z3;
                tl6Var.c2(z2, z, true);
                tl6Var.N = z4;
                break;
        }
    }

    public /* synthetic */ oi6(tl6 tl6Var, boolean z, boolean z2, boolean z3) {
        this.b = tl6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
