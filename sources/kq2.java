// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class kq2 extends mq2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ oq2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kq2(oq2 oq2Var, byte b) {
        super(oq2Var);
        this.f = b;
        this.h = oq2Var;
    }

    @Override // mq2
    public final Object a(int i) {
        byte b = this.f;
        oq2 oq2Var = this.h;
        switch (b) {
            case 0:
                return oq2Var.g(i);
            case 1:
                return new nq2(oq2Var, i);
            default:
                return oq2Var.l(i);
        }
    }
}
