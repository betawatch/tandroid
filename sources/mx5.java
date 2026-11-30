// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mx5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox5 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ mx5(ox5 ox5Var, boolean z, byte b) {
        this.a = b;
        this.b = ox5Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ox5 ox5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new mx5(ox5Var, z, (byte) 1));
                break;
            default:
                ox5Var.setJoinRequest(z);
                break;
        }
    }
}
