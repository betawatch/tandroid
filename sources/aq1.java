// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class aq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p00 b;

    public /* synthetic */ aq1(p00 p00Var, byte b) {
        this.a = b;
        this.b = p00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p00 p00Var = this.b;
        switch (b) {
            case 0:
                nm.J3(p00Var);
                break;
            default:
                br8 br8Var = (br8) p00Var.j2;
                pd2 pd2Var = br8Var.n;
                if (pd2Var != null && pd2Var.getDelegate() != null) {
                    br8Var.n.getDelegate().s1(br8Var.n, false);
                    break;
                }
                break;
        }
    }
}
