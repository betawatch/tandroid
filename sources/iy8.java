// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy8 b;

    public /* synthetic */ iy8(sy8 sy8Var, byte b) {
        this.a = b;
        this.b = sy8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sy8 sy8Var = this.b;
        switch (b) {
            case 0:
                sy8Var.b();
                break;
            case 1:
                sy8Var.c();
                break;
            case 2:
                sy8Var.f(false);
                break;
            default:
                sy8Var.d();
                break;
        }
    }
}
