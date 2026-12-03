// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ CharSequence c;
    public final /* synthetic */ ak0 d;

    public /* synthetic */ qj0(ak0 ak0Var, int i, CharSequence charSequence, byte b) {
        this.a = b;
        this.d = ak0Var;
        this.b = i;
        this.c = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CharSequence charSequence = this.c;
        int i = this.b;
        ak0 ak0Var = this.d;
        switch (b) {
            case 0:
                lk0 lk0Var = ak0Var.m0;
                vzd vzdVar = lk0Var.c;
                if (vzdVar == null) {
                    vzdVar = new ik0();
                    lk0Var.c = vzdVar;
                }
                vzdVar.a(i, charSequence);
                break;
            default:
                ak0Var.U(i, charSequence);
                break;
        }
    }
}
