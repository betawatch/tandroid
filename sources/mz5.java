// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mz5 extends pnb implements ov4 {
    public /* synthetic */ Object a;
    public final /* synthetic */ vq8 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz5(vq8 vq8Var, Long l, bz2 bz2Var) {
        super(2, bz2Var);
        this.b = vq8Var;
        this.c = l;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        mz5 mz5Var = new mz5(this.b, this.c, bz2Var);
        mz5Var.a = obj;
        return mz5Var;
    }

    @Override // ov4
    public final Object invoke(Object obj, Object obj2) {
        mz5 mz5Var = (mz5) create((ko7) obj, (bz2) obj2);
        chc chcVar = chc.a;
        mz5Var.invokeSuspend(chcVar);
        return chcVar;
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        i6f.b(obj);
        ko7 ko7Var = (ko7) this.a;
        ko7Var.getClass();
        ko7Var.d(this.b, this.c);
        return chc.a;
    }
}
