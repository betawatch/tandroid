// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc implements zk6, ey2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ tc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // ey2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        kw8 kw8Var = (kw8) obj;
        switch (b) {
            case 3:
                kw8Var.e(f);
                break;
            default:
                kw8Var.R(f);
                break;
        }
    }

    @Override // zk6
    public final void invoke(Object obj) {
        ((xv8) obj).r(this.b);
    }
}
