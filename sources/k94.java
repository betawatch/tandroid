// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class k94 implements ue6, v57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k94(int i, zo8 zo8Var, zo8 zo8Var2) {
        this.a = i;
        this.b = zo8Var;
        this.c = zo8Var2;
    }

    @Override // v57
    public final void a(d37 d37Var, int i) {
        ((z57) this.b).S(d37Var, i, this.a, (w57) this.c);
    }

    @Override // ue6
    public final void invoke(Object obj) {
        zo8 zo8Var = (zo8) this.b;
        zo8 zo8Var2 = (zo8) this.c;
        yo8 yo8Var = (yo8) obj;
        byte b = this.a;
        yo8Var.h(b);
        yo8Var.A(b, zo8Var, zo8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k94(z57 z57Var, int i, w57 w57Var) {
        this.b = z57Var;
        this.a = i;
        this.c = w57Var;
    }
}
