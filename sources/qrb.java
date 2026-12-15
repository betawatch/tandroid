// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qrb implements dua, pb4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ urb b;

    public /* synthetic */ qrb(urb urbVar, byte b) {
        this.a = b;
        this.b = urbVar;
    }

    @Override // pb4
    public final void E(float f, int i) {
        byte b = this.a;
    }

    @Override // dua
    public final int b() {
        return this.b.b0;
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        byte b = this.a;
        urb urbVar = this.b;
        switch (b) {
            case 1:
                urbVar.I0();
                break;
            case 2:
                urbVar.I0();
                break;
            default:
                urbVar.X.setAlpha(f);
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
