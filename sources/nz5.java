// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
