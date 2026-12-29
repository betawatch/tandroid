// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class io6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ io6(po6 po6Var, int i, byte b) {
        this.a = b;
        this.b = po6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new io6(po6Var, i, (byte) 1));
                break;
            case 1:
                po6Var.A(i);
                break;
            default:
                po6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
