// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i1b implements d94, loa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3b b;

    public /* synthetic */ i1b(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        byte b = this.a;
        h3b h3bVar = this.b;
        switch (b) {
            case 0:
                h3bVar.r1();
                break;
            case 1:
                h3bVar.r1();
                break;
            default:
                h3bVar.X.setAlpha(f);
                break;
        }
    }

    @Override // d94
    public final void X(float f, int i) {
        byte b = this.a;
    }

    @Override // loa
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
