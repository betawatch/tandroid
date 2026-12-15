// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h7b implements pb4, dua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j9b b;

    public /* synthetic */ h7b(j9b j9bVar, byte b) {
        this.a = b;
        this.b = j9bVar;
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
        j9b j9bVar = this.b;
        switch (b) {
            case 0:
                j9bVar.t1();
                break;
            case 1:
                j9bVar.t1();
                break;
            default:
                j9bVar.X.setAlpha(f);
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
