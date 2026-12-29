// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw5 b;
    public final /* synthetic */ ub8 c;

    public /* synthetic */ rw5(tw5 tw5Var, ub8 ub8Var, byte b) {
        this.a = b;
        this.b = tw5Var;
        this.c = ub8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ub8 ub8Var = this.c;
        tw5 tw5Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new rw5(tw5Var, ub8Var, (byte) 1));
                break;
            default:
                tw5Var.i = ub8Var.a;
                break;
        }
    }
}
