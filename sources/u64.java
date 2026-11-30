// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class u64 implements e96, s07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u64(int i, ei8 ei8Var, ei8 ei8Var2) {
        this.a = i;
        this.b = ei8Var;
        this.c = ei8Var2;
    }

    @Override // s07
    public final void a(by6 by6Var, int i) {
        ((w07) this.b).S(by6Var, i, this.a, (t07) this.c);
    }

    @Override // e96
    public final void invoke(Object obj) {
        ei8 ei8Var = (ei8) this.b;
        ei8 ei8Var2 = (ei8) this.c;
        di8 di8Var = (di8) obj;
        byte b = this.a;
        di8Var.f(b);
        di8Var.A(b, ei8Var, ei8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u64(w07 w07Var, int i, t07 t07Var) {
        this.b = w07Var;
        this.a = i;
        this.c = t07Var;
    }
}
