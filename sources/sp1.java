// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class sp1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ wu1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sp1(int i, wu1 wu1Var, boolean z) {
        this.b = i;
        this.c = wu1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        wu1 wu1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                wu1Var.Bd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    wu1Var.ua();
                    wu1Var.Vc();
                }
                qoh.f(j41.b0(wu1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ sp1(wu1 wu1Var, boolean z, int i) {
        this.c = wu1Var;
        this.d = z;
        this.b = i;
    }
}
