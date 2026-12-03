// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cw0 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv3 b;

    public /* synthetic */ cw0(zv3 zv3Var, byte b) {
        this.a = b;
        this.b = zv3Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        zv3 zv3Var = this.b;
        switch (b) {
            case 0:
                ol.u1(zv3Var);
                ol.e3((Runnable) obj, 80L);
                break;
            default:
                zv3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
