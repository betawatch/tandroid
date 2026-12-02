// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class r74 implements fb6, r27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r74(int i, sk8 sk8Var, sk8 sk8Var2) {
        this.a = i;
        this.b = sk8Var;
        this.c = sk8Var2;
    }

    @Override // r27
    public final void a(a07 a07Var, int i) {
        ((v27) this.b).S(a07Var, i, this.a, (s27) this.c);
    }

    @Override // fb6
    public final void invoke(Object obj) {
        sk8 sk8Var = (sk8) this.b;
        sk8 sk8Var2 = (sk8) this.c;
        rk8 rk8Var = (rk8) obj;
        byte b = this.a;
        rk8Var.e(b);
        rk8Var.A(b, sk8Var, sk8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r74(v27 v27Var, int i, s27 s27Var) {
        this.b = v27Var;
        this.a = i;
        this.c = s27Var;
    }
}
