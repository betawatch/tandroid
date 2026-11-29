// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class rj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ bk0 d;

    public /* synthetic */ rj0(bk0 bk0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = bk0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        bk0 bk0Var = this.d;
        switch (b) {
            case 0:
                mk0 mk0Var = bk0Var.m0;
                fwd fwdVar = mk0Var.c;
                if (fwdVar == null) {
                    fwdVar = new jk0();
                    mk0Var.c = fwdVar;
                }
                fwdVar.a(i, charSequence);
                break;
            default:
                bk0Var.U(i, charSequence);
                break;
        }
    }
}
