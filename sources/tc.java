// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc implements hl6, ny2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ tc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // ny2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        px8 px8Var = (px8) obj;
        switch (b) {
            case 3:
                px8Var.e(f);
                break;
            default:
                px8Var.R(f);
                break;
        }
    }

    @Override // hl6
    public final void invoke(Object obj) {
        ((cx8) obj).r(this.b);
    }
}
