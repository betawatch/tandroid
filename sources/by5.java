// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class by5 extends blb implements gu4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ qo8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by5(qo8 qo8Var, Long l, dy2 dy2Var) {
        super(2, dy2Var);
        this.b = qo8Var;
        this.c = l;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        by5 by5Var = new by5(this.b, this.c, dy2Var);
        by5Var.a = obj;
        return by5Var;
    }

    @Override // gu4
    public final Object invoke(Object obj, Object obj2) {
        by5 by5Var = (by5) create((dn7) obj, (dy2) obj2);
        lec lecVar = lec.a;
        by5Var.invokeSuspend(lecVar);
        return lecVar;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        m3f.b(obj);
        dn7 dn7Var = (dn7) this.a;
        dn7Var.getClass();
        dn7Var.d(this.b, this.c);
        return lec.a;
    }
}
