// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl3 b;

    public /* synthetic */ fk6(dl3 dl3Var, byte b) {
        this.a = b;
        this.b = dl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dl3 dl3Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new fk6(dl3Var, (byte) 1));
                break;
            default:
                dl3Var.a("CANCELLED");
                break;
        }
    }
}
