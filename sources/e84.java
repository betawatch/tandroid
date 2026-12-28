// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e84 implements l59 {
    public final /* synthetic */ byte a;
    public final yd3 b;

    public /* synthetic */ e84(yd3 yd3Var, byte b) {
        this.a = b;
        this.b = yd3Var;
    }

    @Override // m59
    public final Object get() {
        byte b = this.a;
        yd3 yd3Var = this.b;
        switch (b) {
            case 0:
                return new d84((n59) yd3Var.b);
            default:
                dn4 dn4Var = (dn4) yd3Var.b;
                dn4Var.getClass();
                bia biaVar = bia.a;
                return bia.a(dn4Var);
        }
    }
}
