// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw0 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yw3 b;

    public /* synthetic */ mw0(yw3 yw3Var, byte b) {
        this.a = b;
        this.b = yw3Var;
    }

    @Override // cnc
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
