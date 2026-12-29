// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class f69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l69 b;

    public /* synthetic */ f69(l69 l69Var, byte b) {
        this.a = b;
        this.b = l69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l69 l69Var = this.b;
        switch (b) {
            case 0:
                l69Var.h0 = true;
                break;
            case 1:
                l69Var.w();
                break;
            default:
                if (!l69Var.n0) {
                    l17 l17Var = l69Var.M;
                    l17Var.getClass();
                    l17Var.p(l69Var);
                    break;
                }
                break;
        }
    }
}
