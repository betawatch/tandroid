// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw5 b;

    public /* synthetic */ qw5(tw5 tw5Var, byte b) {
        this.a = b;
        this.b = tw5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tw5 tw5Var = this.b;
        switch (b) {
            case 0:
                o21 o21Var = tw5Var.A;
                if (o21Var != null) {
                    tw5Var.a.g(o21Var);
                    tw5Var.A = null;
                    break;
                }
                break;
            default:
                tw5Var.a(null, true, null);
                break;
        }
    }
}
