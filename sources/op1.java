// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class op1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ ov1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ op1(int i, ov1 ov1Var, boolean z) {
        this.b = i;
        this.c = ov1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        ov1 ov1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                ov1Var.fd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    ov1Var.ja();
                    ov1Var.Cc();
                }
                jq2.f(p31.b0(ov1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ op1(ov1 ov1Var, boolean z, int i) {
        this.c = ov1Var;
        this.d = z;
        this.b = i;
    }
}
