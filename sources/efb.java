// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class efb implements df4, a2b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fhb b;

    public /* synthetic */ efb(fhb fhbVar, byte b) {
        this.a = b;
        this.b = fhbVar;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        byte b = this.a;
        fhb fhbVar = this.b;
        switch (b) {
            case 0:
                fhbVar.A1();
                break;
            case 1:
                fhbVar.A1();
                break;
            default:
                fhbVar.a0.setAlpha(f);
                break;
        }
    }

    @Override // a2b
    public final int b() {
        return this.b.e0;
    }

    @Override // df4
    public final void z0(float f, int i) {
        byte b = this.a;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
