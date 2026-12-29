// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class r51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y51 b;

    public /* synthetic */ r51(y51 y51Var, byte b) {
        this.a = b;
        this.b = y51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y51 y51Var = this.b;
        switch (b) {
            case 0:
                y51Var.r0();
                break;
            case 1:
                y51Var.v0();
                break;
            default:
                r51 r51Var = y51Var.e;
                nm.r(r51Var);
                nm.i3(r51Var, 5000L);
                break;
        }
    }
}
