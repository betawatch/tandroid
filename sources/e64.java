// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class e64 implements j96, w07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ e64(int i, si8 si8Var, si8 si8Var2) {
        this.a = i;
        this.b = si8Var;
        this.c = si8Var2;
    }

    @Override // w07
    public final void a(ey6 ey6Var, int i) {
        ((a17) this.b).S(ey6Var, i, this.a, (x07) this.c);
    }

    @Override // j96
    public final void invoke(Object obj) {
        si8 si8Var = (si8) this.b;
        si8 si8Var2 = (si8) this.c;
        ri8 ri8Var = (ri8) obj;
        byte b = this.a;
        ri8Var.m(b);
        ri8Var.A(b, si8Var, si8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ e64(a17 a17Var, int i, x07 x07Var) {
        this.b = a17Var;
        this.a = i;
        this.c = x07Var;
    }
}
