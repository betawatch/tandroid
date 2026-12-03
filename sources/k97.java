// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
