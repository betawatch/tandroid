// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class qc implements we6, nv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ qc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // nv2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        ap8 ap8Var = (ap8) obj;
        switch (b) {
            case 3:
                ap8Var.e(f);
                break;
            default:
                ap8Var.R(f);
                break;
        }
    }

    @Override // we6
    public final void invoke(Object obj) {
        ((no8) obj).q(this.b);
    }
}
