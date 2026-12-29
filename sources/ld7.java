// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ be7 b;

    public /* synthetic */ ld7(be7 be7Var, byte b) {
        this.a = b;
        this.b = be7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        be7 be7Var = this.b;
        switch (b) {
            case 0:
                be7Var.l();
                break;
            case 1:
                be7Var.getClass();
                jza.f(false);
                jza jzaVar = be7Var.l0;
                if (jzaVar != null) {
                    jzaVar.b(be7Var.I);
                }
                nm.h3(new ld7(be7Var, b2));
                break;
            case 2:
                jza.f(false);
                jza jzaVar2 = be7Var.l0;
                if (jzaVar2 != null) {
                    jzaVar2.b(be7Var.I);
                }
                nm.h3(new ld7(be7Var, (byte) 3));
                break;
            default:
                be7Var.k();
                break;
        }
    }
}
