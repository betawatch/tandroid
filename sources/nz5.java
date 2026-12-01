// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz5 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ nz5(pz5 pz5Var, boolean z, byte b) {
        this.a = b;
        this.b = pz5Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        pz5 pz5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new nz5(pz5Var, z, (byte) 1));
                break;
            default:
                pz5Var.setJoinRequest(z);
                break;
        }
    }
}
