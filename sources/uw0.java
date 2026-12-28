// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw0 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx3 b;

    public /* synthetic */ uw0(nx3 nx3Var, byte b) {
        this.a = b;
        this.b = nx3Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        nx3 nx3Var = this.b;
        switch (b) {
            case 0:
                nm.x1(nx3Var);
                nm.i3((Runnable) obj, 80L);
                break;
            default:
                nx3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
