// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk0 b;

    public /* synthetic */ sj0(bk0 bk0Var, byte b) {
        this.a = b;
        this.b = bk0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bk0 bk0Var = this.b;
        switch (b) {
            case 0:
                mk0 mk0Var = bk0Var.m0;
                fwd fwdVar = mk0Var.c;
                if (fwdVar == null) {
                    fwdVar = new jk0();
                    mk0Var.c = fwdVar;
                }
                fwdVar.b();
                break;
            default:
                bk0Var.m0.u = false;
                break;
        }
    }
}
