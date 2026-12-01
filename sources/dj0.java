// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj0 b;

    public /* synthetic */ dj0(mj0 mj0Var, byte b) {
        this.a = b;
        this.b = mj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mj0 mj0Var = this.b;
        switch (b) {
            case 0:
                xj0 xj0Var = mj0Var.m0;
                vyd vydVar = xj0Var.c;
                if (vydVar == null) {
                    vydVar = new uj0();
                    xj0Var.c = vydVar;
                }
                vydVar.b();
                break;
            default:
                mj0Var.m0.u = false;
                break;
        }
    }
}
