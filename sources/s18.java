// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v18 b;

    public /* synthetic */ s18(v18 v18Var, byte b) {
        this.a = b;
        this.b = v18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v18 v18Var = this.b;
        switch (b) {
            case 0:
                v18Var.c = null;
                ic9 ic9Var = v18Var.a;
                if (ic9Var != null) {
                    ic9Var.f0();
                    break;
                }
                break;
            default:
                v18Var.b();
                break;
        }
    }
}
