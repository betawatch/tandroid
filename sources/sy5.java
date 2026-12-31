// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sy5 extends ajb implements vu4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ hp8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sy5(hp8 hp8Var, Long l, hx2 hx2Var) {
        super(2, hx2Var);
        this.b = hp8Var;
        this.c = l;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        sy5 sy5Var = new sy5(this.b, this.c, hx2Var);
        sy5Var.a = obj;
        return sy5Var;
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        sy5 sy5Var = (sy5) create((in7) obj, (hx2) obj2);
        fgf fgfVar = fgf.a;
        sy5Var.invokeSuspend(fgfVar);
        return fgfVar;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        x7i.b(obj);
        in7 in7Var = (in7) this.a;
        in7Var.getClass();
        in7Var.d(this.b, this.c);
        return fgf.a;
    }
}
