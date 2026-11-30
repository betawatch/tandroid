// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                    cv1Var.ja();
                    cv1Var.Cc();
                }
                pp2.f(e31.b0(cv1Var), b2, z);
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
