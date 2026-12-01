// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class dt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ dt6(ov6 ov6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = ov6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        ov6 ov6Var = this.b;
        switch (b) {
            case 0:
                ov6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                ov6Var.x0[z ? 1 : 0] = false;
                ov6Var.y0[z ? 1 : 0] = true;
                ov6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
