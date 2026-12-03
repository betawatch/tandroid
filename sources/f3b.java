// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f3b implements sa4, iqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e5b b;

    public /* synthetic */ f3b(e5b e5bVar, byte b) {
        this.a = b;
        this.b = e5bVar;
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        byte b = this.a;
        e5b e5bVar = this.b;
        switch (b) {
            case 0:
                e5bVar.s1();
                break;
            case 1:
                e5bVar.s1();
                break;
            default:
                e5bVar.X.setAlpha(f);
                break;
        }
    }

    @Override // sa4
    public final void G(float f, int i) {
        byte b = this.a;
    }

    @Override // iqa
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
