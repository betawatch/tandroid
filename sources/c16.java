// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c16 implements su2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg8 b;

    public /* synthetic */ c16(tg8 tg8Var, byte b) {
        this.a = b;
        this.b = tg8Var;
    }

    @Override // su2
    public final void accept(Object obj) {
        byte b = this.a;
        tg8 tg8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                tg8Var.n0(num);
                break;
            default:
                tg8Var.m0(num);
                break;
        }
    }
}
