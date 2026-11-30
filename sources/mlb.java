// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mlb implements loa, d94 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qlb b;

    public /* synthetic */ mlb(qlb qlbVar, byte b) {
        this.a = b;
        this.b = qlbVar;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        byte b = this.a;
        qlb qlbVar = this.b;
        switch (b) {
            case 1:
                qlbVar.G0();
                break;
            case 2:
                qlbVar.G0();
                break;
            default:
                qlbVar.X.setAlpha(f);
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
