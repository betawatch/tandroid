// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nx5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox5 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ nx5(ox5 ox5Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = ox5Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        ox5 ox5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new nx5(ox5Var, z2, z, (byte) 1));
                break;
            default:
                ox5Var.setJoinRequest(z2);
                ox5Var.setJoinToSend(z);
                break;
        }
    }
}
