// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class p16 extends fqb implements jw4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ ws8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p16(ws8 ws8Var, Long l, qz2 qz2Var) {
        super(2, qz2Var);
        this.b = ws8Var;
        this.c = l;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        p16 p16Var = new p16(this.b, this.c, qz2Var);
        p16Var.a = obj;
        return p16Var;
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        p16 p16Var = (p16) create((gq7) obj, (qz2) obj2);
        qjc qjcVar = qjc.a;
        p16Var.invokeSuspend(qjcVar);
        return qjcVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        e9f.b(obj);
        gq7 gq7Var = (gq7) this.a;
        gq7Var.getClass();
        gq7Var.d(this.b, this.c);
        return qjc.a;
    }
}
