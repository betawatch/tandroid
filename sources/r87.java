// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s87 b;

    public /* synthetic */ r87(s87 s87Var, byte b) {
        this.a = b;
        this.b = s87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s87 s87Var = this.b;
        switch (b) {
            case 0:
                if (s87Var.W != -1) {
                    nr7.f(s87Var.Y.d0.x).j(s87Var.W);
                    s87Var.W = -1;
                    break;
                }
                break;
            case 1:
                s87Var.Y.i();
                break;
            default:
                if (s87Var.W != -1) {
                    nr7.f(s87Var.Y.d0.x).j(s87Var.W);
                    s87Var.W = -1;
                    break;
                }
                break;
        }
    }
}
