// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l97 b;

    public /* synthetic */ k97(l97 l97Var, byte b) {
        this.a = b;
        this.b = l97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l97 l97Var = this.b;
        switch (b) {
            case 0:
                if (l97Var.W != -1) {
                    es7.f(l97Var.Y.d0.x).j(l97Var.W);
                    l97Var.W = -1;
                    break;
                }
                break;
            case 1:
                l97Var.Y.i();
                break;
            default:
                if (l97Var.W != -1) {
                    es7.f(l97Var.Y.d0.x).j(l97Var.W);
                    l97Var.W = -1;
                    break;
                }
                break;
        }
    }
}
