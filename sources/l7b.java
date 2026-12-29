// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class l7b implements lc4, bua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l9b b;

    public /* synthetic */ l7b(l9b l9bVar, byte b) {
        this.a = b;
        this.b = l9bVar;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        byte b = this.a;
        l9b l9bVar = this.b;
        switch (b) {
            case 0:
                l9bVar.A1();
                break;
            case 1:
                l9bVar.A1();
                break;
            default:
                l9bVar.a0.setAlpha(f);
                break;
        }
    }

    @Override // lc4
    public final void V(float f, int i) {
        byte b = this.a;
    }

    @Override // bua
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
