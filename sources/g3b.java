// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g3b implements ta4, jqa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f5b b;

    public /* synthetic */ g3b(f5b f5bVar, byte b) {
        this.a = b;
        this.b = f5bVar;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        byte b = this.a;
        f5b f5bVar = this.b;
        switch (b) {
            case 0:
                f5bVar.s1();
                break;
            case 1:
                f5bVar.s1();
                break;
            default:
                f5bVar.X.setAlpha(f);
                break;
        }
    }

    @Override // ta4
    public final void G(float f, int i) {
        byte b = this.a;
    }

    @Override // jqa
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
