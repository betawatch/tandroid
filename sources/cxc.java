// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cxc implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ixc b;

    public /* synthetic */ cxc(ixc ixcVar, byte b) {
        this.a = b;
        this.b = ixcVar;
    }

    @Override // zt3
    public final void a(tua tuaVar, float f, float f2) {
        byte b = this.a;
        ixc ixcVar = this.b;
        switch (b) {
            case 0:
                ixcVar.c.setScaleX(f);
                ixcVar.c.setScaleY(f);
                break;
            default:
                ixcVar.Q = f2;
                break;
        }
    }
}
