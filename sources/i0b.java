// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i0b implements v94, nna {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h2b b;

    public /* synthetic */ i0b(h2b h2bVar, byte b) {
        this.a = b;
        this.b = h2bVar;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        byte b = this.a;
        h2b h2bVar = this.b;
        switch (b) {
            case 0:
                h2bVar.s1();
                break;
            case 1:
                h2bVar.s1();
                break;
            default:
                h2bVar.X.setAlpha(f);
                break;
        }
    }

    @Override // v94
    public final void X(float f, int i) {
        byte b = this.a;
    }

    @Override // nna
    public final int b() {
        return this.b.b0;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
