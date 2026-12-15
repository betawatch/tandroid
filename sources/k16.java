// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class k16 extends spb implements ew4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ qs8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k16(qs8 qs8Var, Long l, qz2 qz2Var) {
        super(2, qz2Var);
        this.b = qs8Var;
        this.c = l;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        k16 k16Var = new k16(this.b, this.c, qz2Var);
        k16Var.a = obj;
        return k16Var;
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        k16 k16Var = (k16) create((aq7) obj, (qz2) obj2);
        fjc fjcVar = fjc.a;
        k16Var.invokeSuspend(fjcVar);
        return fjcVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        q8f.b(obj);
        aq7 aq7Var = (aq7) this.a;
        aq7Var.getClass();
        aq7Var.d(this.b, this.c);
        return fjc.a;
    }
}
