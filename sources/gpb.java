// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class gpb implements csa, wa4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kpb b;

    public /* synthetic */ gpb(kpb kpbVar, byte b) {
        this.a = b;
        this.b = kpbVar;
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
        kpb kpbVar = this.b;
        switch (b) {
            case 1:
                kpbVar.H0();
                break;
            case 2:
                kpbVar.H0();
                break;
            default:
                kpbVar.X.setAlpha(f);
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
