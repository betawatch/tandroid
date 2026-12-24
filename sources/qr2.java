// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qr2 extends sr2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ur2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qr2(ur2 ur2Var, byte b) {
        super(ur2Var);
        this.f = b;
        this.h = ur2Var;
    }

    @Override // sr2
    public final Object a(int i) {
        byte b = this.f;
        ur2 ur2Var = this.h;
        switch (b) {
            case 0:
                return ur2Var.g(i);
            case 1:
                return new tr2(ur2Var, i);
            default:
                return ur2Var.l(i);
        }
    }
}
