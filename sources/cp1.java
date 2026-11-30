// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ cv1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cp1(int i, cv1 cv1Var, boolean z) {
        this.b = i;
        this.c = cv1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        cv1 cv1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                cv1Var.fd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    cv1Var.ia();
                    cv1Var.Cc();
                }
                qp2.f(e31.b0(cv1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cp1(cv1 cv1Var, boolean z, int i) {
        this.c = cv1Var;
        this.d = z;
        this.b = i;
    }
}
