// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o22 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ g12(o22 o22Var, boolean z, byte b) {
        this.a = b;
        this.b = o22Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        o22 o22Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    o22Var.Z2.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    o22Var.v1.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (!z) {
                    o22Var.x1.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    o22Var.getClass();
                    break;
                } else {
                    o22Var.u3.setVisibility(4);
                    break;
                }
        }
    }
}
