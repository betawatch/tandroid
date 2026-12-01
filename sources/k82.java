// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iv3 b;

    public /* synthetic */ k82(iv3 iv3Var, byte b) {
        this.a = b;
        this.b = iv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iv3 iv3Var = this.b;
        switch (b) {
            case 0:
                hv3 hv3Var = iv3Var.d;
                hv3Var.requestFocus();
                gl.F3(hv3Var);
                break;
            default:
                gl.u1(iv3Var.d);
                break;
        }
    }
}
