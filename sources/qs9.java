// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qs9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc9 b;

    public /* synthetic */ qs9(xc9 xc9Var, byte b) {
        this.a = b;
        this.b = xc9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        xc9 xc9Var = this.b;
        switch (b) {
            case 0:
                ((su9) xc9Var.b).i.post(new iu9(xc9Var, exc, (byte) 0));
                break;
            default:
                ((su9) xc9Var.b).i.post(new iu9(xc9Var, exc, (byte) 1));
                break;
        }
    }
}
