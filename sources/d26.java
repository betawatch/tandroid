// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d26 extends lqb implements lx4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ eu8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d26(eu8 eu8Var, Long l, wy2 wy2Var) {
        super(2, wy2Var);
        this.b = eu8Var;
        this.c = l;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        d26 d26Var = new d26(this.b, this.c, wy2Var);
        d26Var.a = obj;
        return d26Var;
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        d26 d26Var = (d26) create((nr7) obj, (wy2) obj2);
        a8f a8fVar = a8f.a;
        d26Var.invokeSuspend(a8fVar);
        return a8fVar;
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        wzh.b(obj);
        nr7 nr7Var = (nr7) this.a;
        nr7Var.getClass();
        nr7Var.d(this.b, this.c);
        return a8f.a;
    }
}
