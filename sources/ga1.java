// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ab1 b;

    public /* synthetic */ ga1(ab1 ab1Var, byte b) {
        this.a = b;
        this.b = ab1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ab1 ab1Var = this.b;
        switch (b) {
            case 0:
                ab1Var.t0(false);
                break;
            default:
                ab1Var.k0();
                break;
        }
    }
}
