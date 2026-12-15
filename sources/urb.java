// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class urb implements eua, qb4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yrb b;

    public /* synthetic */ urb(yrb yrbVar, byte b) {
        this.a = b;
        this.b = yrbVar;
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
        yrb yrbVar = this.b;
        switch (b) {
            case 1:
                yrbVar.I0();
                break;
            case 2:
                yrbVar.I0();
                break;
            default:
                yrbVar.X.setAlpha(f);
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
