// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l15 implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o15 b;

    public /* synthetic */ l15(o15 o15Var, byte b) {
        this.a = b;
        this.b = o15Var;
    }

    @Override // qv3
    public final void a(mza mzaVar, float f, float f2) {
        byte b = this.a;
        o15 o15Var = this.b;
        switch (b) {
            case 0:
                o15Var.b(f / 1000.0f);
                break;
            default:
                o15Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
