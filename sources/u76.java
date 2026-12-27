// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class u76 extends b0c implements k15 {
    public /* synthetic */ Object a;
    public final /* synthetic */ x09 b;
    public final /* synthetic */ Long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u76(x09 x09Var, Long l, p13 p13Var) {
        super(2, p13Var);
        this.b = x09Var;
        this.c = l;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        u76 u76Var = new u76(this.b, this.c, p13Var);
        u76Var.a = obj;
        return u76Var;
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        u76 u76Var = (u76) create((mx7) obj, (p13) obj2);
        rde rdeVar = rde.a;
        u76Var.invokeSuspend(rdeVar);
        return rdeVar;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        q5h.b(obj);
        mx7 mx7Var = (mx7) this.a;
        mx7Var.getClass();
        mx7Var.d(this.b, this.c);
        return rde.a;
    }
}
