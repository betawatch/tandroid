// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k36 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ i36(k36 k36Var, boolean z, byte b) {
        this.a = b;
        this.b = k36Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        k36 k36Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new i36(k36Var, z, (byte) 1));
                break;
            default:
                k36Var.setJoinRequest(z);
                break;
        }
    }
}
