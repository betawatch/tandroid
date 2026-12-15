// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o15 implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r15 b;

    public /* synthetic */ o15(r15 r15Var, byte b) {
        this.a = b;
        this.b = r15Var;
    }

    @Override // rv3
    public final void a(pza pzaVar, float f, float f2) {
        byte b = this.a;
        r15 r15Var = this.b;
        switch (b) {
            case 0:
                r15Var.b(f / 1000.0f);
                break;
            default:
                r15Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
