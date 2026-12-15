// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw0 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yw3 b;

    public /* synthetic */ mw0(yw3 yw3Var, byte b) {
        this.a = b;
        this.b = yw3Var;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        yw3 yw3Var = this.b;
        switch (b) {
            case 0:
                bm.w1(yw3Var);
                bm.g3((Runnable) obj, 80L);
                break;
            default:
                yw3Var.I(((Integer) obj).intValue());
                break;
        }
    }
}
