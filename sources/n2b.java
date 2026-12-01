// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n2b implements y94, tpa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m4b b;

    public /* synthetic */ n2b(m4b m4bVar, byte b) {
        this.a = b;
        this.b = m4bVar;
    }

    @Override // y94
    public final void D(float f, int i) {
        byte b = this.a;
    }

    @Override // tpa
    public final int c() {
        return this.b.b0;
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        byte b = this.a;
        m4b m4bVar = this.b;
        switch (b) {
            case 0:
                m4bVar.s1();
                break;
            case 1:
                m4bVar.s1();
                break;
            default:
                m4bVar.X.setAlpha(f);
                break;
        }
    }

    private final void a(float f, int i) {
    }

    private final void b(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
