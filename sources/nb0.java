// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nb0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yb0 b;

    public /* synthetic */ nb0(yb0 yb0Var, byte b) {
        this.a = b;
        this.b = yb0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        yb0 yb0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    yb0Var.h0();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    yb0Var.h0();
                }
                if (i == 1) {
                    yb0Var.j0();
                    break;
                }
                break;
        }
    }
}
