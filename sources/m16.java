// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class m16 extends zpb implements gw4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ ts8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m16(ts8 ts8Var, Long l, qz2 qz2Var) {
        super(2, qz2Var);
        this.b = ts8Var;
        this.c = l;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        m16 m16Var = new m16(this.b, this.c, qz2Var);
        m16Var.a = obj;
        return m16Var;
    }

    @Override // gw4
    public final Object invoke(Object obj, Object obj2) {
        m16 m16Var = (m16) create((dq7) obj, (qz2) obj2);
        mjc mjcVar = mjc.a;
        m16Var.invokeSuspend(mjcVar);
        return mjcVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        a9f.b(obj);
        dq7 dq7Var = (dq7) this.a;
        dq7Var.getClass();
        dq7Var.d(this.b, this.c);
        return mjc.a;
    }
}
