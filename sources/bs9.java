// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bs9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xm8 b;

    public /* synthetic */ bs9(xm8 xm8Var, byte b) {
        this.a = b;
        this.b = xm8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        xm8 xm8Var = this.b;
        switch (b) {
            case 0:
                ((du9) xm8Var.b).i.post(new tt9(xm8Var, exc, (byte) 0));
                break;
            default:
                ((du9) xm8Var.b).i.post(new tt9(xm8Var, exc, (byte) 1));
                break;
        }
    }
}
