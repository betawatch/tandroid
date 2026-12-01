// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h05 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ f05(h05 h05Var, boolean z, byte b) {
        this.a = b;
        this.b = h05Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        h05 h05Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    h05Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    h05Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
