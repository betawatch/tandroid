// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ir8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nr8 b;

    public /* synthetic */ ir8(nr8 nr8Var, byte b) {
        this.a = b;
        this.b = nr8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nr8 nr8Var = this.b;
        switch (b) {
            case 0:
                gl2 gl2Var = nr8Var.h;
                if (gl2Var != null) {
                    gl2Var.close();
                    break;
                }
                break;
            default:
                nr8Var.a();
                break;
        }
    }
}
