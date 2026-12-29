// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ck4 b;

    public /* synthetic */ bk4(ck4 ck4Var, byte b) {
        this.a = b;
        this.b = ck4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ck4 ck4Var = this.b;
        switch (b) {
            case 0:
                ck4Var.d();
                break;
            case 1:
                ck4Var.a();
                break;
            default:
                ck4Var.b(ck4Var.H);
                break;
        }
    }
}
