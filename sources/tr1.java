// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tr1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ qx1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tr1(int i, qx1 qx1Var, boolean z) {
        this.b = i;
        this.c = qx1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        qx1 qx1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                qx1Var.zd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    qx1Var.ua();
                    qx1Var.Tc();
                }
                qt2.f(w51.b0(qx1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tr1(qx1 qx1Var, boolean z, int i) {
        this.c = qx1Var;
        this.d = z;
        this.b = i;
    }
}
