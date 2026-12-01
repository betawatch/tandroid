// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class p74 implements fb6, ru2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ p74(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // ru2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        cl8 cl8Var = (cl8) obj;
        switch (b) {
            case 1:
                cl8Var.e(f);
                break;
            default:
                cl8Var.R(f);
                break;
        }
    }

    @Override // fb6
    public final void invoke(Object obj) {
        ((pk8) obj).q(this.b);
    }
}
