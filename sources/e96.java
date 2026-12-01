// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i96 b;

    public /* synthetic */ e96(i96 i96Var, byte b) {
        this.a = b;
        this.b = i96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                i96Var.b();
                break;
            default:
                i96Var.c();
                break;
        }
    }
}
