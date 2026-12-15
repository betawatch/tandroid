// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jrb implements aua, nb4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nrb b;

    public /* synthetic */ jrb(nrb nrbVar, byte b) {
        this.a = b;
        this.b = nrbVar;
    }

    @Override // nb4
    public final void F(float f, int i) {
        byte b = this.a;
    }

    @Override // aua
    public final int b() {
        return this.b.b0;
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        byte b = this.a;
        nrb nrbVar = this.b;
        switch (b) {
            case 1:
                nrbVar.I0();
                break;
            case 2:
                nrbVar.I0();
                break;
            default:
                nrbVar.X.setAlpha(f);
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
