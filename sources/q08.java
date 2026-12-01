// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l18 b;
    public final /* synthetic */ iu9 c;

    public /* synthetic */ q08(l18 l18Var, iu9 iu9Var, byte b) {
        this.a = b;
        this.b = l18Var;
        this.c = iu9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iu9 iu9Var = this.c;
        l18 l18Var = this.b;
        switch (b) {
            case 0:
                l18Var.C0(iu9Var, true);
                break;
            default:
                l18Var.B0(iu9Var);
                break;
        }
    }
}
