// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class q06 extends lob implements tv4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ as8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q06(as8 as8Var, Long l, gz2 gz2Var) {
        super(2, gz2Var);
        this.b = as8Var;
        this.c = l;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        q06 q06Var = new q06(this.b, this.c, gz2Var);
        q06Var.a = obj;
        return q06Var;
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        q06 q06Var = (q06) create((rp7) obj, (gz2) obj2);
        whc whcVar = whc.a;
        q06Var.invokeSuspend(whcVar);
        return whcVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        f7f.b(obj);
        rp7 rp7Var = (rp7) this.a;
        rp7Var.getClass();
        rp7Var.d(this.b, this.c);
        return whc.a;
    }
}
