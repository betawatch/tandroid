// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class er2 extends gr2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ ir2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ er2(ir2 ir2Var, byte b) {
        super(ir2Var);
        this.f = b;
        this.h = ir2Var;
    }

    @Override // gr2
    public final Object a(int i) {
        byte b = this.f;
        ir2 ir2Var = this.h;
        switch (b) {
            case 0:
                return ir2Var.g(i);
            case 1:
                return new hr2(ir2Var, i);
            default:
                return ir2Var.l(i);
        }
    }
}
