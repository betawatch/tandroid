// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class knb implements iqa, sa4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ onb b;

    public /* synthetic */ knb(onb onbVar, byte b) {
        this.a = b;
        this.b = onbVar;
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        byte b = this.a;
        onb onbVar = this.b;
        switch (b) {
            case 1:
                onbVar.H0();
                break;
            case 2:
                onbVar.H0();
                break;
            default:
                onbVar.X.setAlpha(f);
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
