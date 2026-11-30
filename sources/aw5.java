// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class aw5 extends oib implements ft4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ bm8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw5(bm8 bm8Var, Long l, ix2 ix2Var) {
        super(2, ix2Var);
        this.b = bm8Var;
        this.c = l;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        aw5 aw5Var = new aw5(this.b, this.c, ix2Var);
        aw5Var.a = obj;
        return aw5Var;
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        aw5 aw5Var = (aw5) create((bl7) obj, (ix2) obj2);
        xbc xbcVar = xbc.a;
        aw5Var.invokeSuspend(xbcVar);
        return xbcVar;
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        k0f.b(obj);
        bl7 bl7Var = (bl7) this.a;
        bl7Var.getClass();
        bl7Var.d(this.b, this.c);
        return xbc.a;
    }
}
