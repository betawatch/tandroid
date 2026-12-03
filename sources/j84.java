// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class j84 implements yb6, kv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ j84(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // kv2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        tl8 tl8Var = (tl8) obj;
        switch (b) {
            case 1:
                tl8Var.e(f);
                break;
            default:
                tl8Var.R(f);
                break;
        }
    }

    @Override // yb6
    public final void invoke(Object obj) {
        ((gl8) obj).q(this.b);
    }
}
