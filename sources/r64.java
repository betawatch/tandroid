// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class r64 implements e96, xt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ r64(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // xt2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        qi8 qi8Var = (qi8) obj;
        switch (b) {
            case 1:
                qi8Var.d(f);
                break;
            default:
                qi8Var.R(f);
                break;
        }
    }

    @Override // e96
    public final void invoke(Object obj) {
        ((di8) obj).q(this.b);
    }
}
