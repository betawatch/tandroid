// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cy5 extends alb implements hu4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ po8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cy5(po8 po8Var, Long l, dy2 dy2Var) {
        super(2, dy2Var);
        this.b = po8Var;
        this.c = l;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        cy5 cy5Var = new cy5(this.b, this.c, dy2Var);
        cy5Var.a = obj;
        return cy5Var;
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        cy5 cy5Var = (cy5) create((dn7) obj, (dy2) obj2);
        jec jecVar = jec.a;
        cy5Var.invokeSuspend(jecVar);
        return jecVar;
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        l3f.b(obj);
        dn7 dn7Var = (dn7) this.a;
        dn7Var.getClass();
        dn7Var.d(this.b, this.c);
        return jec.a;
    }
}
