// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class d17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u17 b;

    public /* synthetic */ d17(u17 u17Var, byte b) {
        this.a = b;
        this.b = u17Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                u17Var.m0(new d17(u17Var, (byte) 1));
                break;
            default:
                u17Var.p0();
                break;
        }
    }
}
