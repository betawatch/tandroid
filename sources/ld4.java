// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ld4 implements bl6, qc7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ld4(int i, yw8 yw8Var, yw8 yw8Var2) {
        this.a = i;
        this.b = yw8Var;
        this.c = yw8Var2;
    }

    @Override // qc7
    public final void a(z97 z97Var, int i) {
        ((uc7) this.b).S(z97Var, i, this.a, (rc7) this.c);
    }

    @Override // bl6
    public final void invoke(Object obj) {
        yw8 yw8Var = (yw8) this.b;
        yw8 yw8Var2 = (yw8) this.c;
        xw8 xw8Var = (xw8) obj;
        byte b = this.a;
        xw8Var.f(b);
        xw8Var.B(b, yw8Var, yw8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ld4(uc7 uc7Var, int i, rc7 rc7Var) {
        this.b = uc7Var;
        this.a = i;
        this.c = rc7Var;
    }
}
