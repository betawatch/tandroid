// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ae7 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;

    public /* synthetic */ ae7(gg7 gg7Var, byte b) {
        this.a = b;
        this.b = gg7Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                cld cldVar = (cld) obj;
                if (gg7Var.f5 != cldVar) {
                    gg7Var.f5 = cldVar;
                    if (cldVar != null) {
                        en.g(gg7Var.currentAccount).f(gg7Var.f5.documents);
                    }
                    gg7Var.getNotificationCenter().k(ws7.A3, new Object[0]);
                }
                gg7Var.e5 = false;
                break;
            case 1:
                pm.h3(new a27(gg7Var, (ijd) obj, (byte) 15));
                break;
            default:
                pm.h3(new tb7(gg7Var, (rfd) obj, (byte) 1));
                break;
        }
    }
}
