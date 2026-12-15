// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class sr2 extends ur2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ wr2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sr2(wr2 wr2Var, byte b) {
        super(wr2Var);
        this.f = b;
        this.h = wr2Var;
    }

    @Override // ur2
    public final Object a(int i) {
        byte b = this.f;
        wr2 wr2Var = this.h;
        switch (b) {
            case 0:
                return wr2Var.g(i);
            case 1:
                return new vr2(wr2Var, i);
            default:
                return wr2Var.l(i);
        }
    }
}
