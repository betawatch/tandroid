// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class to6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn3 b;

    public /* synthetic */ to6(fn3 fn3Var, byte b) {
        this.a = b;
        this.b = fn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fn3 fn3Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new to6(fn3Var, (byte) 1));
                break;
            default:
                fn3Var.a("CANCELLED");
                break;
        }
    }
}
