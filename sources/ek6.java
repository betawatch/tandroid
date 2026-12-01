// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl3 b;

    public /* synthetic */ ek6(dl3 dl3Var, byte b) {
        this.a = b;
        this.b = dl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dl3 dl3Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ek6(dl3Var, (byte) 1));
                break;
            default:
                dl3Var.a("CANCELLED");
                break;
        }
    }
}
