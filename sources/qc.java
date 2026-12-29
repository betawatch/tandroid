// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class qc implements af6, ov2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ qc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        sq8 sq8Var = (sq8) obj;
        switch (b) {
            case 3:
                sq8Var.e(f);
                break;
            default:
                sq8Var.R(f);
                break;
        }
    }

    @Override // af6
    public final void invoke(Object obj) {
        ((fq8) obj).q(this.b);
    }
}
