// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class t52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b62 b;
    public final /* synthetic */ mq5 c;

    public /* synthetic */ t52(b62 b62Var, mq5 mq5Var, byte b) {
        this.a = b;
        this.b = b62Var;
        this.c = mq5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mq5 mq5Var = this.c;
        b62 b62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((vn2) mq5Var).z();
                } catch (Exception unused) {
                }
                nm.h3(new t52(b62Var, mq5Var, (byte) 1));
                break;
            default:
                b62Var.j0(mq5Var);
                break;
        }
    }
}
