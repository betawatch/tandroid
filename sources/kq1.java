// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ kw1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kq1(int i, kw1 kw1Var, boolean z) {
        this.b = i;
        this.c = kw1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        kw1 kw1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                kw1Var.id(b2, z);
                break;
            default:
                if (b2 != 2) {
                    kw1Var.ja();
                    kw1Var.Ec();
                }
                gr2.f(m41.b0(kw1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kq1(kw1 kw1Var, boolean z, int i) {
        this.c = kw1Var;
        this.d = z;
        this.b = i;
    }
}
