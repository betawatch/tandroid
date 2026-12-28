// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vq8 b;

    public /* synthetic */ nq8(vq8 vq8Var, boolean z) {
        this.a = (byte) 0;
        this.b = vq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vq8 vq8Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new nq8(vq8Var, (byte) 3));
                od2 od2Var = vq8Var.P;
                if (od2Var != null) {
                    od2Var.setVisibility(0);
                    od2 od2Var2 = vq8Var.P;
                    od2Var2.j6 = null;
                    od2Var2.invalidate();
                }
                uu1 uu1Var = vq8Var.i0;
                if (uu1Var != null) {
                    nm.h3(uu1Var);
                    vq8Var.i0 = null;
                    break;
                }
                break;
            case 1:
                vq8Var.b(false);
                break;
            case 2:
                vq8Var.b(false);
                break;
            default:
                vq8Var.c();
                break;
        }
    }

    public /* synthetic */ nq8(vq8 vq8Var, byte b) {
        this.a = b;
        this.b = vq8Var;
    }
}
