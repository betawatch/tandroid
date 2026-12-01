// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class s74 implements fb6, s27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s74(int i, qk8 qk8Var, qk8 qk8Var2) {
        this.a = i;
        this.b = qk8Var;
        this.c = qk8Var2;
    }

    @Override // s27
    public final void a(b07 b07Var, int i) {
        ((w27) this.b).S(b07Var, i, this.a, (t27) this.c);
    }

    @Override // fb6
    public final void invoke(Object obj) {
        qk8 qk8Var = (qk8) this.b;
        qk8 qk8Var2 = (qk8) this.c;
        pk8 pk8Var = (pk8) obj;
        byte b = this.a;
        pk8Var.e(b);
        pk8Var.A(b, qk8Var, qk8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s74(w27 w27Var, int i, t27 t27Var) {
        this.b = w27Var;
        this.a = i;
        this.c = t27Var;
    }
}
