// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class si0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bj0 b;

    public /* synthetic */ si0(bj0 bj0Var, byte b) {
        this.a = b;
        this.b = bj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bj0 bj0Var = this.b;
        switch (b) {
            case 0:
                mj0 mj0Var = bj0Var.m0;
                mxd mxdVar = mj0Var.c;
                if (mxdVar == null) {
                    mxdVar = new jj0();
                    mj0Var.c = mxdVar;
                }
                mxdVar.b();
                break;
            default:
                bj0Var.m0.u = false;
                break;
        }
    }
}
