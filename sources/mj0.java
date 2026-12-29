// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class mj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj0 b;

    public /* synthetic */ mj0(oj0 oj0Var, byte b) {
        this.a = b;
        this.b = oj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oj0 oj0Var = this.b;
        switch (b) {
            case 0:
                oj0Var.a(null, false);
                break;
            default:
                oj0Var.b(true);
                break;
        }
    }
}
