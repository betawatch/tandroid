// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class hi7 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;

    public /* synthetic */ hi7(mk7 mk7Var, byte b) {
        this.a = b;
        this.b = mk7Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                wcd wcdVar = (wcd) obj;
                if (mk7Var.f5 != wcdVar) {
                    mk7Var.f5 = wcdVar;
                    if (wcdVar != null) {
                        cn.g(mk7Var.currentAccount).f(mk7Var.f5.documents);
                    }
                    mk7Var.getNotificationCenter().k(ex7.A3, new Object[0]);
                }
                mk7Var.e5 = false;
                break;
            case 1:
                nm.h3(new y57(mk7Var, (fbd) obj, (byte) 16));
                break;
            default:
                nm.h3(new yf7(mk7Var, (p7d) obj, (byte) 1));
                break;
        }
    }
}
