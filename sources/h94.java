// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h94 implements se6, ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ h94(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        jp8 jp8Var = (jp8) obj;
        switch (b) {
            case 1:
                jp8Var.c(f);
                break;
            default:
                jp8Var.R(f);
                break;
        }
    }

    @Override // se6
    public final void invoke(Object obj) {
        ((wo8) obj).q(this.b);
    }
}
