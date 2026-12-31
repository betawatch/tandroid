// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class p0b implements ka4, jna {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n2b b;

    public /* synthetic */ p0b(n2b n2bVar, byte b) {
        this.a = b;
        this.b = n2bVar;
    }

    @Override // ka4
    public final void G0(float f, int i) {
        byte b = this.a;
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        byte b = this.a;
        n2b n2bVar = this.b;
        switch (b) {
            case 0:
                n2bVar.A1();
                break;
            case 1:
                n2bVar.A1();
                break;
            default:
                n2bVar.a0.setAlpha(f);
                break;
        }
    }

    @Override // jna
    public final int b() {
        return this.b.e0;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
