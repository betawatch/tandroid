// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s4b implements sa4, pra {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t6b b;

    public /* synthetic */ s4b(t6b t6bVar, byte b) {
        this.a = b;
        this.b = t6bVar;
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        byte b = this.a;
        t6b t6bVar = this.b;
        switch (b) {
            case 0:
                t6bVar.s1();
                break;
            case 1:
                t6bVar.s1();
                break;
            default:
                t6bVar.X.setAlpha(f);
                break;
        }
    }

    @Override // sa4
    public final void J(float f, int i) {
        byte b = this.a;
    }

    @Override // pra
    public final int c() {
        return this.b.b0;
    }

    private final void a(float f, int i) {
    }

    private final void b(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
