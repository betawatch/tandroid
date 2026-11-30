// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class nm4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um4 b;

    public /* synthetic */ nm4(um4 um4Var, byte b) {
        this.a = b;
        this.b = um4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        um4 um4Var = this.b;
        switch (b) {
            case 0:
                um4Var.t();
                if (um4Var.b.i()) {
                    gl.e3(this, 500L);
                    break;
                }
                break;
            default:
                if (!um4Var.b.H()) {
                    um4Var.x = false;
                    um4Var.q(false);
                    um4Var.z = false;
                    break;
                } else {
                    gl.e3(this, 1500L);
                    break;
                }
        }
    }
}
