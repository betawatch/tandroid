// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he5 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ he5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        ezc ezcVar = (ezc) obj;
        switch (b) {
            case 0:
                if (ezcVar != null) {
                    gj7.w1(mg5Var.m1.a).f4(ezcVar, false);
                } else {
                    mg5Var.getClass();
                }
                nm.h3(new ae5(mg5Var, (byte) 10));
                break;
            default:
                if (ezcVar != null) {
                    gj7.w1(mg5Var.m1.a).f4(ezcVar, false);
                    break;
                }
                break;
        }
    }
}
