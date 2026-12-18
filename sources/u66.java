// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u66 extends gyb implements l05 {
    public /* synthetic */ Object a;
    public final /* synthetic */ nz8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u66(nz8 nz8Var, Long l, v03 v03Var) {
        super(2, v03Var);
        this.b = nz8Var;
        this.c = l;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        u66 u66Var = new u66(this.b, this.c, v03Var);
        u66Var.a = obj;
        return u66Var;
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        u66 u66Var = (u66) create((fw7) obj, (v03) obj2);
        fsc fscVar = fsc.a;
        u66Var.invokeSuspend(fscVar);
        return fscVar;
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        wjf.b(obj);
        fw7 fw7Var = (fw7) this.a;
        fw7Var.getClass();
        fw7Var.d(this.b, this.c);
        return fsc.a;
    }
}
