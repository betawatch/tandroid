// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eld implements g3b, ag4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ild b;

    public /* synthetic */ eld(ild ildVar, byte b) {
        this.a = b;
        this.b = ildVar;
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        byte b = this.a;
        ild ildVar = this.b;
        switch (b) {
            case 1:
                ildVar.P0();
                break;
            case 2:
                ildVar.P0();
                break;
            default:
                ildVar.a0.setAlpha(f);
                break;
        }
    }

    @Override // g3b
    public final int b() {
        return this.b.e0;
    }

    @Override // ag4
    public final void e0(float f, int i) {
        byte b = this.a;
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    private final void d(float f, int i) {
    }
}
