// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class b5b implements wa4, csa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c7b b;

    public /* synthetic */ b5b(c7b c7bVar, byte b) {
        this.a = b;
        this.b = c7bVar;
    }

    @Override // wa4
    public final void J(float f, int i) {
        byte b = this.a;
    }

    @Override // csa
    public final int d() {
        return this.b.b0;
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        byte b = this.a;
        c7b c7bVar = this.b;
        switch (b) {
            case 0:
                c7bVar.s1();
                break;
            case 1:
                c7bVar.s1();
                break;
            default:
                c7bVar.X.setAlpha(f);
                break;
        }
    }

    private final void a(float f, int i) {
    }

    private final void b(float f, int i) {
    }

    private final void c(float f, int i) {
    }
}
