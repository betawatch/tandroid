// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dw0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aw3 b;

    public /* synthetic */ dw0(aw3 aw3Var, byte b) {
        this.a = b;
        this.b = aw3Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        aw3 aw3Var = this.b;
        switch (b) {
            case 0:
                pl.v1(aw3Var);
                pl.f3((Runnable) obj, 80L);
                break;
            default:
                aw3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
