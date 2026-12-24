// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class c86 extends i0c implements q15 {
    public /* synthetic */ Object a;
    public final /* synthetic */ a19 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c86(a19 a19Var, Long l, x13 x13Var) {
        super(2, x13Var);
        this.b = a19Var;
        this.c = l;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        c86 c86Var = new c86(this.b, this.c, x13Var);
        c86Var.a = obj;
        return c86Var;
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        c86 c86Var = (c86) create((qx7) obj, (x13) obj2);
        nuc nucVar = nuc.a;
        c86Var.invokeSuspend(nucVar);
        return nucVar;
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        jmf.b(obj);
        qx7 qx7Var = (qx7) this.a;
        qx7Var.getClass();
        qx7Var.d(this.b, this.c);
        return nuc.a;
    }
}
