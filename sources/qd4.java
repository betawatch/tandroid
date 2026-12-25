// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class qd4 implements fl6, jc7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qd4(int i, dw8 dw8Var, dw8 dw8Var2) {
        this.a = i;
        this.b = dw8Var;
        this.c = dw8Var2;
    }

    @Override // jc7
    public final void a(s97 s97Var, int i) {
        ((nc7) this.b).S(s97Var, i, this.a, (kc7) this.c);
    }

    @Override // fl6
    public final void invoke(Object obj) {
        dw8 dw8Var = (dw8) this.b;
        dw8 dw8Var2 = (dw8) this.c;
        cw8 cw8Var = (cw8) obj;
        byte b = this.a;
        cw8Var.f(b);
        cw8Var.B(b, dw8Var, dw8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qd4(nc7 nc7Var, int i, kc7 kc7Var) {
        this.b = nc7Var;
        this.a = i;
        this.c = kc7Var;
    }
}
