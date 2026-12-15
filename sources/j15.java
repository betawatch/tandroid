// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j15 implements ov3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m15 b;

    public /* synthetic */ j15(m15 m15Var, byte b) {
        this.a = b;
        this.b = m15Var;
    }

    @Override // ov3
    public final void a(jza jzaVar, float f, float f2) {
        byte b = this.a;
        m15 m15Var = this.b;
        switch (b) {
            case 0:
                m15Var.b(f / 1000.0f);
                break;
            default:
                m15Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
