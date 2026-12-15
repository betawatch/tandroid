// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i7b implements qb4, eua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k9b b;

    public /* synthetic */ i7b(k9b k9bVar, byte b) {
        this.a = b;
        this.b = k9bVar;
    }

    @Override // qb4
    public final void E(float f, int i) {
        byte b = this.a;
    }

    @Override // eua
    public final int b() {
        return this.b.b0;
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        byte b = this.a;
        k9b k9bVar = this.b;
        switch (b) {
            case 0:
                k9bVar.t1();
                break;
            case 1:
                k9bVar.t1();
                break;
            default:
                k9bVar.X.setAlpha(f);
                break;
        }
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
