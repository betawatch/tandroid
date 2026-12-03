// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s58 implements nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x58 b;

    public /* synthetic */ s58(x58 x58Var, byte b) {
        this.a = b;
        this.b = x58Var;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        x58 x58Var = this.b;
        switch (b) {
            case 0:
                x58Var.c(true);
                x58Var.R.N1(null, 0, true);
                break;
            default:
                x58Var.c(true);
                x58Var.R.finishFragment();
                break;
        }
    }
}
