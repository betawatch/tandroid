// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class i87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q87 b;

    public /* synthetic */ i87(q87 q87Var, byte b) {
        this.a = b;
        this.b = q87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q87 q87Var = this.b;
        switch (b) {
            case 0:
                q87Var.e();
                break;
            case 1:
                q87.k(q87Var.q, true, true);
                break;
            default:
                q87Var.e();
                break;
        }
    }
}
